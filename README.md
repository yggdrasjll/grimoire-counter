# Grimoire Counter

Grimoire's carry counter as a mod of its own, for Hypixel SkyBlock on Minecraft: Java Edition 26.2 and 26.3 (Fabric).
Made and owned by **Yggdrasjll**. All rights reserved: see [LICENSE.txt](LICENSE.txt).

It counts what you carry for each client, and only when Hypixel itself confirms it:

| Carry | Counts when |
| --- | --- |
| Slayer bosses (Voidgloom, Inferno, Revenant, Tarantula, Sven, Riftstalker; the Tier V bosses too: Atoned Horror, Conjoined Brood, and Wolf Slayer's Packmaster Soul) | a boss with your client's name on it dies near you, and it is the booked slayer and tier. Each boss counts once. A boss that despawns with health left (quest failed, the client died, you left) never counts. Loot share lines count nothing. |
| Dungeons (Entrance, F1–F7, M1–M7) | the run started with your client in it, on the booked floor, and the end screen says the boss was defeated. A failed run never counts. |
| Kuudra (Basic to Infernal) | the run started with your client in it, on the booked tier, and Kuudra went down. A defeat never counts. |

It is display only: it reads chat, the scoreboard, the tab list and the name tags your game already shows. It never
clicks, aims or moves for you.

## What it has

- **Counting by itself**, with the rules above (the same ones as in Grimoire).
- **Counting by hand** on its page: − and + for every carry, more or fewer ordered, remove.
- **Several carries for one client**: a T2 and a T3, a slayer and a dungeon floor - each counts only its own boss,
  tier or floor, and the count in party chat says which: `Name 1/1 T2 (Blaze) - Grimoire`. The kind of each carry
  can be changed on the page: click it for the whole list.
- **Your own bosses**: add yourself as the client and each "SLAYER QUEST COMPLETE!" in your chat counts one, if the
  quest on your scoreboard is the boss and tier being counted. A switch turns it off.
- **A price list** with a row for every carry it counts (every slayer tier, every Kuudra tier, Entrance to M7): your
  prices in millions per carry. When a client trades you coins, the carries that amount buys
  are offered in chat, one click to add them; each carry shows what it is worth.
- **Copy the count**: every 10th count of a carry, and its last one, goes to your clipboard as the party line, ready
  to paste (a carry of 9 or fewer is copied once, when it's done). Each copy's chat line has a [Copy] button that copies
  it again - handy when two clients reach a count at the same moment and the second copy replaces the first.
- **Kill time**: how long each slayer boss took - since it spawned, and since its first hit - as a line in your
  chat with each count, and floating where the boss died for a few seconds (each has its own switch).
- **Boss spawned line**: a line in your chat when a client's boss has spawned, saying whose it is.
- **Client death warning**: when a slayer client dies while their boss is up - a red line in your chat, a title and
  a sound - so you know the boss is gone and they need to spawn a new one. The line has a [count 1 anyway] button,
  and you can set your own words to be said in party chat when you press it: `your words / Name 3/10 - Grimoire`.
  A client who dies after their boss did loses nothing: it still counts, with its kill time.
- **The count in party chat** (on; it has its own switch): `Name 3/10 - Grimoire`, each time a carry counts.
- **The counter on screen**, which you can drag anywhere and size.
- A switch for each of these.

It keeps no history and sends nothing anywhere: the only thing it writes is its own settings file,
`config/grimoire-counter/counter.json` (your carries in progress, your prices, your switches).

## Using it

- Open its page with **K** (change it in Options → Controls → Grimoire Counter) or `/gcounter`.
- `/gcounter add <kind> <tier> <player> <amount>`, for example `/gcounter add voidgloom 4 Name 10`,
  `/gcounter add kuudra infernal Name 3`, `/gcounter add dungeon m5 Name 2`.
- `/gcounter plus <player>`, `/gcounter minus <player>`, `/gcounter remove <player>`.
- `/gcounter claim <player>` counts a boss that died but wasn't counted (another tier than the booked one, or no
  owner name on it); the chat note about it has a button that does the same.
- `/gcounter debug` says what the counter can see around you.

With Grimoire itself installed, Grimoire Counter stays off: Grimoire already has the counter.

## Installing

The built mod is in this repository's `release` folder, and under Releases: `[Ygg] Grimoire Counter-<version>.jar`
for Minecraft 26.2 (Release_26.2), `[Ygg] Grimoire Counter-mc26.3-<version>.jar` for 26.3 (Release_26.3).

Needs Fabric API and Java 25, and Fabric Loader 0.19.5 or newer (26.2) or 0.20.1 or newer (26.3). Put the jar for your
Minecraft in your `mods` folder.

## Building

`gradle build` makes the jar in `build/libs` (Minecraft 26.2). For 26.3, build from a folder of its own holding this
repository's files and a `gradle.properties` with `minecraft_version=26.3`, `loader_version=0.20.1` and
`fabric_api_version=0.166.2+26.3`: the names that changed in 26.3 are swapped in from `src/mc263/remap.txt`, so the
source stays one. `gradle runClient -Pselftest` runs the mod's own check of its counting rules.

## Not affiliated

Minecraft belongs to Mojang Studios and Microsoft. Hypixel and SkyBlock are trademarks of Hypixel Inc. Grimoire
Counter is unofficial and is not affiliated with or endorsed by any of them. You are responsible for following the
rules of the servers you play on.
