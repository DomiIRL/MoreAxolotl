plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.3-fabric"

stonecutter parameters {
    val (_, loader) = current.project.split('-', limit = 2)
    properties {
        tags(current.version, loader)
    }
    constants {
        match(loader, "fabric", "neoforge")
    }

    // Classes Mojang only renamed or moved. The sources use the newest name; older nodes get theirs here
    // instead of an //? if at every use. Each spec covers import paths and mixin descriptors alike.
    replacements {
        val before26 = current.parsed < "26.1"
        regex(before26) {
            replace("(?<![./\\w])GuiGraphicsExtractor\\b", "GuiGraphics", "(?<![./\\w])GuiGraphics\\b", "GuiGraphicsExtractor")
        }
        regex(before26) {
            replace("gui([./])GuiGraphicsExtractor\\b", "gui$1GuiGraphics", "gui([./])GuiGraphics\\b", "gui$1GuiGraphicsExtractor")
        }

        val before1_21_11 = current.parsed < "1.21.11"
        regex(before1_21_11) {
            replace("\\bIdentifier\\b", "ResourceLocation", "\\bResourceLocation\\b", "Identifier")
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
    }
}
