package my.celium.org.essentialsgg.compat;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.CommandNode;

import my.celium.org.essentialsgg.platform.Perms;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionProviderCheck;

/**
 * Permission gates on command nodes (this copy: 26.4). 26.4 only accepts its own permission checks
 * as node requirements, and those cannot see which player asks, so a gated node is let through the
 * tree and the check moves to running: {@link #enforce} wraps every command at or below a gated
 * node. A player without the permission gets vanilla's "unknown command" error, as before; the
 * difference is that tab completion now shows the gated parts to everyone.
 */
public final class Gates {
    /** Each gate is its own (always passing) check object, so the tree walk can tell them apart. */
    private static final Map<Predicate<?>, String> NODES = Collections.synchronizedMap(new IdentityHashMap<>());
    private static Field commandField;

    private Gates() {
    }

    /** A requirement: the source holds {@code node} (checked when the command runs, see {@link #enforce}). */
    public static Predicate<CommandSourceStack> perm(String node) {
        PermissionProviderCheck<CommandSourceStack> check = new PermissionProviderCheck<>(PermissionCheck.AlwaysPass.INSTANCE);
        NODES.put(check, node);
        return check;
    }

    /** Wraps the commands under gated nodes; call once after every Essentials GG command is registered. */
    public static void enforce(CommandDispatcher<CommandSourceStack> dispatcher) {
        walk(dispatcher.getRoot(), List.of(), Collections.newSetFromMap(new IdentityHashMap<>()));
    }

    private static void walk(CommandNode<CommandSourceStack> node, List<String> above, Set<CommandNode<?>> seen) {
        if (!seen.add(node)) {
            return;
        }
        List<String> perms = above;
        String own = NODES.get(node.getRequirement());
        if (own != null) {
            perms = new ArrayList<>(above);
            perms.add(own);
        }
        Command<CommandSourceStack> command = node.getCommand();
        if (command != null && !perms.isEmpty() && !(command instanceof Gated)) {
            setCommand(node, new Gated(List.copyOf(perms), command));
        }
        for (CommandNode<CommandSourceStack> child : node.getChildren()) {
            walk(child, perms, seen);
        }
    }

    private static void setCommand(CommandNode<CommandSourceStack> node, Command<CommandSourceStack> command) {
        try {
            if (commandField == null) {
                Field field = CommandNode.class.getDeclaredField("command");
                field.setAccessible(true);
                commandField = field;
            }
            commandField.set(node, command);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Essentials GG cannot guard /" + node.getName() + " on this Minecraft version", e);
        }
    }

    private record Gated(List<String> perms, Command<CommandSourceStack> body) implements Command<CommandSourceStack> {
        @Override
        public int run(com.mojang.brigadier.context.CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
            for (String perm : perms) {
                if (!Perms.has(context.getSource(), perm)) {
                    throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownCommand().create();
                }
            }
            return body.run(context);
        }
    }
}
