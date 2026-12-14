![Essentials GG](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/essentials-gg"><img src="https://img.shields.io/curseforge/dt/1772842?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/essentials-gg/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-server%20only-8E44AD?style=flat-square" alt="Server only">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/essentialsgg/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/Essentials-GG/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/Essentials-GG?style=flat-square&color=F2C14E" alt="License"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/essentialsgg/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![The menu screen leading to homes, warps, kits and random teleport](docs/img/page/menu.png)

![What it does](docs/img/page/h-what-it-does.png)

Every server needs the same basics: homes, warps, a spawn, teleport requests and a way to deal with troublemakers. Essentials GG gives you all of that in one mod for Fabric, Forge and NeoForge. Your players don't have to install anything.

![What your players get](docs/img/page/h-what-your-players-get.png)

- **Homes, warps and spawn**: save places and go back to them
- **Teleport requests**: ask a friend with `/tpa`, and use `/back` to return to where you were
- **Random teleport**: a fresh start in the Overworld, the Nether or the End
- **Kits and money**: starter kits, balances and payments between players
- **Nicknames and private messages**, with colors and gradients
- **One menu for it all**: `/menu` opens homes, warps, kits and random teleport as normal chest screens

![The homes menu, a chest screen with a player's saved homes](docs/img/page/homes.png)

![What you get as the owner](docs/img/page/h-what-you-get-as-the-owner.png)

Mute, warn, freeze and temporarily ban players, look into inventories and see who was online when. There's also a sidebar, a tab list, AFK detection and messages to your Discord server.

Everything is split into modules. Turn off what you don't need and its commands are gone too. Vanilla commands like `/msg`, `/ban` and `/tp` are never replaced.

Kits are made in a chest menu with `/kitedit`. Permissions work with LuckPerms, or with the built-in `/perm` command.

![Coming from EssentialsX](docs/img/page/h-coming-from-essentialsx.png)

`/ess migrate essentialsx` brings over homes, money, nicknames and warps. It first shows you what it found, and only imports once you confirm.

![11 languages](docs/img/page/h-11-languages.png)

Each player sees messages in their own language, or picks one with `/language`. You can also edit every message yourself.

![How to install](docs/img/page/h-how-to-install.png)

Put Essentials GG and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. On a server, only the server needs it, and players can join without any mods. It works in singleplayer too.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

![Anonymous stats](docs/img/page/h-anonymous-stats.png)

Essentials GG can send anonymous stats and errors in its own code. In your own game a screen asks you first, and nothing is sent before you agree. On servers it is on unless the owner sets `shareStats` and `shareErrors` to `false` in `config/mycel.json`. Nothing is sent on the very first start. [What is sent](https://wiki.mycelium-gg.org/privacy#stats-essentialsgg)



![Modules and commands](docs/img/page/h-modules-and-commands.png)

| Module | Commands |
|---|---|
| teleport | `/tpa`, `/tpahere`, `/tpaccept`, `/tpdeny`, `/tpacancel`, `/tptoggle`, `/back`, `/top`, `/tphere`, `/tpall` |
| menu | `/menu`: leads to the homes, warps, kits and random teleport menus |
| homes | `/home [name]`, `/sethome [name]`, `/delhome <name>`, `/homes [player]` (menu) |
| warps | `/warp [name]` (no name: menu), `/setwarp <name> [restricted]`, `/delwarp <name>` |
| spawn | `/spawn [player]`, `/setspawn [firstjoin]` |
| rtp | `/rtp` (menu: each dimension with its lock and cooldown state), `/rtp <overworld\|nether\|end>` |
| kits | `/kit [name] [player]` (no name: menu, right-click previews), `/createkit <name> [cooldown\|once]`, `/delkit <name>`; `/kitedit` (menu editor, below) |
| economy | `/balance [player]`, `/pay <player> <amount>`, `/baltop [page]`, `/eco give\|take\|set\|reset <player> [amount]` |
| moderation | `/tempban <player> <time> [reason]`, `/unban`, `/mute <player> [reason]`, `/tempmute <player> <time> [reason]`, `/unmute`, `/warn <player> <reason>`, `/warnings [player]`, `/clearwarnings`, `/freeze <player>` |
| chat | `/broadcast <message>`, `/clearchat`; chat format, colors by permission, `@mentions` with a ping, slow mode |
| messaging | `/m`, `/pm`, `/dm <player> <message>` (`/msg` stays vanilla), `/reply`, `/ignore [player]`, `/msgtoggle`, `/socialspy` |
| nicknames | `/nick <nick\|off>`, `/nick player <player> <nick>`, `/realname <nick>` |
| afk | `/afk`; automatic AFK and optional kick |
| utility | `/fly`, `/god`, `/heal`, `/feed`, `/gmc`, `/gms`, `/gma`, `/gmsp`, `/ext`, `/ping`, `/playtime`, `/getpos`, `/speed`, `/hat`, `/more`, `/repair [all]`, `/invsee`, `/enderchest`, `/near`, `/seen`, `/whois`, `/suicide`, `/day`, `/night`, `/sun`, `/storm` |
| workbenches | `/craft`, `/anvil`, `/grindstone`, `/stonecutter`, `/smithing`, `/loom`, `/cartography`, `/trash` |
| info | `/motd`, `/rules`; MOTD on join, welcome line for new players |
| sidebar | `/sidebar` toggles it per player (module off by default) |
| tablist | header, footer, nicknames, prefixes and `[AFK]` in the tab list |
| discord | webhook for joins, leaves, chat, deaths and punishments (off by default) |
| permissions | `/perm user <player> [add\|remove\|check] <node>`, `/perm user <player> group add\|remove <group>`, `/perm group <group> create\|delete\|info\|add\|remove\|prefix\|suffix\|weight`, `/perm groups`, `/perm nodes [filter]` |
| core | `/ess [help\|version\|reload\|modules\|migrate essentialsx [path] [confirm]]`, `/language [code\|auto]` |

### Kit editor

`/kitedit` lists every kit with a button to create one (the name is typed
in chat). `/kitedit <name>` opens a kit: **Contents** is a chest holding the
items (whatever is inside when you close it is the kit), **Cooldown** offers
presets from none to 30 days, once per player, or any duration typed in
chat, plus **Restricted** and **First join** toggles, **Icon** from the held
item, **Rename**, **Preview** and **Delete** (with a confirmation). The
subcommands (`/kitedit <name> cooldown 1d`, ...) still work from the console.

### Permissions with `/perm`

Nodes are granted per player or per group, with wildcards
(`essentialsgg.kit.*`, `essentialsgg.*`, `*`) and `false` to deny. The group
`default` applies to everyone. A player's own entries beat their groups,
the most specific match wins, and group `weight` breaks ties and picks the
prefix. `/perm` entries are checked first, then LuckPerms (if installed),
then the operator level. Only Essentials GG's nodes are affected.

```
/perm group vip create
/perm group vip add essentialsgg.command.fly
/perm group vip prefix <gold>[VIP] 
/perm user Steve group add vip
```

Durations: `30s`, `10m`, `2h`, `7d`, `2w`, `1mo`, `1y`, combined like `1d12h`.

![Permissions](docs/img/page/h-permissions.png)

Every node is `essentialsgg.<...>` and has a default operator level used
when no permissions mod decides: 0 for what every player gets, 2-4 for
staff.

- `essentialsgg.command.<name>`: use a command (`essentialsgg.command.home`).
- `essentialsgg.<name>.others`: use it on someone else (`fly`, `god`, `heal`, `feed`, `gmc`..., `spawn`, `homes`, `kit`, `nick`, `balance`, `enderchest`).
- `essentialsgg.homes.limit.<n>`: number of homes (tiers from `homes.limitTiers`), `essentialsgg.homes.limit.unlimited`.
- `essentialsgg.kit.<name>`, `essentialsgg.warp.<name>`: restricted kits and warps.
- `essentialsgg.chat.color`, `.hex`, `.gradient`, `.format`, `.events`: formatting in chat and private messages.
- `essentialsgg.nick.color`, `.hex`, `.gradient`, `.format`, `.impersonate`: formatting in nicknames.
- `essentialsgg.bypass.cooldown`, `essentialsgg.bypass.warmup`, `essentialsgg.tptoggle.bypass`, `essentialsgg.msg.bypass`, `essentialsgg.chat.slowmode.bypass`, `essentialsgg.clearchat.bypass`, `essentialsgg.afk.kickexempt`, `essentialsgg.afk.autoexempt`.
- `essentialsgg.notify.punish`, `essentialsgg.punish.exempt`, `essentialsgg.invsee.modify`, `essentialsgg.enderchest.modify`, `essentialsgg.whois.ip`, `essentialsgg.seen.location`, `essentialsgg.rtp.nether`, `essentialsgg.rtp.end`, `essentialsgg.admin.reload`, `essentialsgg.admin.migrate`.

Chat and tab list prefixes come from `/perm` groups, else from the LuckPerms meta keys
`essentialsgg.prefix` and `essentialsgg.suffix` (`{group_prefix}`,
`{group_suffix}`). On Forge and NeoForge, nodes for restricted kits and
warps are registered at server start; a kit restricted later needs a
restart there.

![Files](docs/img/page/h-files.png)

| File | What |
|---|---|
| `config/essentialsgg.json` | Module switches and settings (`/ess reload`, or the Mycel config screen) |
| `config/essentialsgg/commands.json` | Per command: `enabled`, `aliases`, `cooldown` (seconds) |
| `config/essentialsgg/lang/<code>.json` | Every message; missing keys fall back to the shipped text. Files you never edited update with the mod; edited ones are kept |
| `<world>/data/essentialsgg/players.json` | Players: homes, balance, nickname, mutes, warnings, settings |
| `<world>/data/essentialsgg/server.json` | Spawn, warps, kits |

The theme colors (`<text>`, `<val>`, `<ok>`, `<err>`, `<warn>`,
`<muted>`, `<accent>`, `<brand>`) are set once in `config/essentialsgg.json`
and usable in every message.

Every detail is on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/essentialsgg/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![More from MyCelium](docs/img/page/h-more-from-mycelium.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-pets"><img src="docs/img/page/b-better-pets.png" alt="Better Pets" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/improved-furnaces"><img src="docs/img/page/b-improved-furnaces.png" alt="Improved Furnaces" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/colored-nether-portal"><img src="docs/img/page/b-colored-nether-portals.png" alt="Colored Nether Portals" height="45"></a>
</p>
