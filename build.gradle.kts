import gg.essential.gradle.util.noServerRunConfigs

plugins {
    `kotlin-dsl`
    kotlin("jvm") version "2.2.20"
    id("gg.essential.defaults")
}

val modGroup: String by project
val modBaseName: String by project
group = modGroup
base.archivesName.set("$modBaseName-1.20.1")

loom {
    noServerRunConfigs()
}

val embed by configurations.creating
configurations.implementation.get().extendsFrom(embed)

dependencies {
    embed("gg.essential:vigilance:306")
    embed(modImplementation("gg.essential:universalcraft-1.20.1-forge:406")!!)
}

tasks.jar {
    from(embed.files.map { zipTree(it) }) {
        exclude("META-INF/MUMFREY.*")
    }

    manifest.attributes(
        mapOf(
            "ModSide" to "CLIENT"
        )
    )
}
