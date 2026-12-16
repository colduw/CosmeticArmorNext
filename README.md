# Cosmetic Armor Next

Source is available on each individual branch, see them here:

<br>
Java 8:

| [1.12.2](https://github.com/colduw/CosmeticArmorNext/tree/1.12.2) | [1.16.5](https://github.com/colduw/CosmeticArmorNext/tree/1.16.5) |
| :-: | :-: |

<br>
Java 17:

| [1.18.2](https://github.com/colduw/CosmeticArmorNext/tree/1.18.2) | [1.19.2](https://github.com/colduw/CosmeticArmorNext/tree/1.19.2) | [1.20.1](https://github.com/colduw/CosmeticArmorNext/tree/1.20.1) |
| :-: | :-: | :-: |

<br>
Java 21:

| [1.21.1](https://github.com/colduw/CosmeticArmorNext/tree/1.21.1) | [1.21.6](https://github.com/colduw/CosmeticArmorNext/tree/1.21.6) | [1.21.7](https://github.com/colduw/CosmeticArmorNext/tree/1.21.7) | [1.21.8](https://github.com/colduw/CosmeticArmorNext/tree/1.21.8) | [1.21.9](https://github.com/colduw/CosmeticArmorNext/tree/1.21.9) | [1.21.11](https://github.com/colduw/CosmeticArmorNext/tree/1.21.11) |
| :-: | :-: | :-: | :-: | :-: | :-: |

<br>
Java 25:

| [26.1](https://github.com/colduw/CosmeticArmorNext/tree/26.1) | [26.2](https://github.com/colduw/CosmeticArmorNext/tree/26.2) | [26.3](https://github.com/colduw/CosmeticArmorNext/tree/26.3) | [26.4](https://github.com/colduw/CosmeticArmorNext/tree/26.4) |
| :-: | :-: | :-: | :-: |

![Image of Cosmetic Armor Next on 26.3](./.github/docs/CosmeticArmorNext.png)

A fork of [Cosmetic Armor Reworked](https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-reworked) for [NeoForge](https://neoforged.net/), [Forge](https://files.minecraftforge.net/net/minecraftforge/forge) and [Fabric](https://fabricmc.net/). It is almost identical to the original mod, with the only change(s) being compatibility with:

- Minecraft versions above 1.21.5
- [Corpse](https://www.curseforge.com/minecraft/mc-mods/corpse)
- [GraveStone](https://www.curseforge.com/minecraft/mc-mods/gravestone-mod)
- Mods / Resource Packs that change the inventory appearance

Corpse Compatibility:

![Corpse Compatibility](./.github/docs/corpse-compatibility.avif)

GraveStone Compatibility:

![GraveStone Compatibility](./.github/docs/gravestone-compatibility.avif)

### Verifying the Jars

Jars should have the following certificate fingerprints:

SHA1: `B4:48:87:93:28:09:E7:5B:CC:A6:64:98:B4:A6:6B:CC:F2:19:B5:A8`

SHA256: `F4:16:9C:F2:BC:9F:CB:5E:D0:7E:D2:55:92:EB:E6:6C:E8:4C:52:29:01:BA:CB:34:8E:AE:EF:64:89:EA:19:1D`

<br>

`jarsigner -verify cosmeticarmornext-[loader]-[mcversion]-[version].jar` should output

`jar verified.` (may/will have warnings about being a self-signed certificate, PKIX path building failed, and timestamps)

`keytool -printcert -jarfile cosmeticarmornext-[loader]-[mcversion]-[version].jar` should output

```
Signer #1:

Certificate #1:
Owner: CN=reallyColdUnwanted, OU=Unknown, O=Unknown, L=Unknown, ST=Unknown, C=Unknown
Issuer: CN=reallyColdUnwanted, OU=Unknown, O=Unknown, L=Unknown, ST=Unknown, C=Unknown
Serial number: c053ad2c2d9e6091
Valid from: Wed Dec 16 00:02:39 CET 2026 until: Fri Oct 24 01:02:39 CEST 2036
Certificate fingerprints:
         SHA1: B4:48:87:93:28:09:E7:5B:CC:A6:64:98:B4:A6:6B:CC:F2:19:B5:A8
         SHA256: F4:16:9C:F2:BC:9F:CB:5E:D0:7E:D2:55:92:EB:E6:6C:E8:4C:52:29:01:BA:CB:34:8E:AE:EF:64:89:EA:19:1D
Signature algorithm name: SHA384withRSA
Subject Public Key Algorithm: 4096-bit RSA key
Version: 3
```

The original [Cosmetic Armor Reworked](https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-reworked) is licensed under [MMPL](https://github.com/zlainsama/CosmeticArmorReworked/blob/master/LICENSE.txt). This project is not affiliated with, or endorsed by [LainMI](https://github.com/zlainsama).
