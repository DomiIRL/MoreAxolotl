import org.gradle.language.jvm.tasks.ProcessResources

// The resources are written for the newest Minecraft; this drops what an older node cannot read.
// `before` compares the node's Minecraft version, e.g. before("26.1").
fun ProcessResources.modData(before: (String) -> Boolean) {
    // Villager trades are data from 26.1; older nodes add the catalog trade in code
    if (before("26.1")) {
        exclude("data/*/villager_trade/**", "data/minecraft/tags/villager_trade/**")
    }
    // Item model definitions only exist from 1.21.4
    if (before("1.21.4")) {
        exclude("assets/*/items/**")
    }
}
