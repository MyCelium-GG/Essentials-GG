package my.celium.org.essentialsgg.compat;

import java.util.function.Predicate;

import com.mojang.brigadier.CommandDispatcher;

import my.celium.org.essentialsgg.platform.Perms;
import net.minecraft.commands.CommandSourceStack;

/**
 * Permission gates on command nodes (this copy: 26.1 to 26.3, where a node's requirement can be
 * any predicate, so players only see the commands they may use).
 */
public final class Gates {
    private Gates() {
    }

    /** A requirement: the source holds {@code node}. */
    public static Predicate<CommandSourceStack> perm(String node) {
        return source -> Perms.has(source, node);
    }

    /** Nothing to do on these lines: the requirements already check. */
    public static void enforce(CommandDispatcher<CommandSourceStack> dispatcher) {
    }
}
