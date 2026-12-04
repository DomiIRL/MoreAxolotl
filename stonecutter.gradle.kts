plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.3-fabric"

stonecutter parameters {
    val (_, loader) = current.project.split('-', limit = 2)
    properties {
        tags(current.version, loader)
    }
    val mavapi = properties.get<String>("deps.mavapi")

    constants {
        match(loader, "fabric", "neoforge", "forge")
        // MavAPI 2 keeps variants in a datapack registry, MavAPI 1 extends the vanilla Axolotl.Variant enum
        put("mav2", mavapi.startsWith("2."))
        // MavAPI 1.0 has no legacy index for worlds saved before it
        put("mavindex", !mavapi.startsWith("1.0"))
    }

    // Classes Mojang only renamed or moved. The sources use the newest name; older nodes get theirs here
    // instead of an //? if at every use. Each spec covers import paths and mixin descriptors alike.
    replacements {
        // MavAPI 1.0 and 1.1 jars carry their Fabric and Forge classes under a loader package prefix
        val mavPackage = properties.getOrNull<String>("deps.mavapi_package")
        regex(mavPackage != null) {
            replace(
                "(?<![\\w.])io([./])github\\1akashiikun\\1mavapi\\1v1\\b", "$mavPackage$1io$1github$1akashiikun$1mavapi$1v1",
                "(?<![\\w.])$mavPackage([./])io\\1github\\1akashiikun\\1mavapi\\1v1\\b", "io$1github$1akashiikun$1mavapi$1v1",
            )
        }

        val before26 = current.parsed < "26.1"
        val before1_20 = current.parsed < "1.20"
        regex(before26 && !before1_20) {
            replace("(?<![./\\w])GuiGraphicsExtractor\\b", "GuiGraphics", "(?<![./\\w])GuiGraphics\\b", "GuiGraphicsExtractor")
        }
        regex(before26 && !before1_20) {
            replace("gui([./])GuiGraphicsExtractor\\b", "gui$1GuiGraphics", "gui([./])GuiGraphics\\b", "gui$1GuiGraphicsExtractor")
        }

        val before1_21_11 = current.parsed < "1.21.11"
        regex(before1_21_11) {
            replace("\\bIdentifier\\b", "ResourceLocation", "\\bResourceLocation\\b", "Identifier")
        }

        // GuiGraphics arrived in 1.20; before it the catalog draws through a LegacyGraphics around the PoseStack.
        // A replacement is undone on the other side of its condition, so the old name has to be unique.
        regex(before1_20) {
            replace("(?<![./\\w])GuiGraphicsExtractor\\b", "LegacyGraphics", "(?<![./\\w])LegacyGraphics\\b", "GuiGraphicsExtractor")
        }
        regex(before1_20) {
            replace(
                "net([./])minecraft\\1client\\1gui\\1GuiGraphicsExtractor\\b", "de$1kxmischesdomi$1more_axolotl$1client$1screen$1LegacyGraphics",
                "de([./])kxmischesdomi\\1more_axolotl\\1client\\1screen\\1LegacyGraphics\\b", "net$1minecraft$1client$1gui$1GuiGraphicsExtractor",
            )
        }

        regex(before1_21_11) {
            replace(
                "entity([./])npc\\1villager\\1VillagerProfession\\b", "entity$1npc$1VillagerProfession",
                "entity([./])npc\\1VillagerProfession\\b", "entity$1npc$1villager$1VillagerProfession",
            )
        }

        // Level.isClientSide was a public field until 1.21.9
        regex(current.parsed < "1.21.9") {
            replace("\\.isClientSide\\(\\)", ".isClientSide", "\\.isClientSide\\b(?!\\()", ".isClientSide()")
        }

        // 1.20 turned entity.level into a method
        regex(before1_20) {
            replace("\\b(entity|this|player)\\.level\\(\\)", "$1.getLevel()", "\\b(entity|this|player)\\.getLevel\\(\\)", "$1.level()")
        }

        // The static registries lived on Registry until 1.19.3
        regex(current.parsed < "1.19.3") {
            replace("\\bBuiltInRegistries\\.ITEM\\b", "Registry.ITEM", "\\bRegistry\\.ITEM\\b", "BuiltInRegistries.ITEM")
        }

        // Components were constructed directly and RandomSource was java.util.Random before 1.19
        val before1_19 = current.parsed < "1.19"
        regex(before1_19) {
            replace("\\bComponent\\.translatable\\(", "new net.minecraft.network.chat.TranslatableComponent(", "\\bnew net\\.minecraft\\.network\\.chat\\.TranslatableComponent\\(", "Component.translatable(")
        }
        regex(before1_19) {
            replace("\\bComponent\\.literal\\(", "new net.minecraft.network.chat.TextComponent(", "\\bnew net\\.minecraft\\.network\\.chat\\.TextComponent\\(", "Component.literal(")
        }
        regex(before1_19) {
            replace("\\bComponent\\.empty\\(\\)", "net.minecraft.network.chat.TextComponent.EMPTY", "\\bnet\\.minecraft\\.network\\.chat\\.TextComponent\\.EMPTY\\b", "Component.empty()")
        }
        regex(before1_19) {
            replace("net([./])minecraft\\1util\\1RandomSource\\b", "java$1util$1Random", "java([./])util\\1Random\\b", "net$1minecraft$1util$1RandomSource")
        }
        regex(before1_19) {
            replace("(?<![./\\w])RandomSource\\b", "Random", "(?<![./\\w])Random\\b", "RandomSource")
        }
    }
}
