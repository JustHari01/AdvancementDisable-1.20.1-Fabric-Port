plugins { id("fabric-loom") version "1.10.5" }

group = "com.carlschierig.advancementdisable"
version = "1.0.1-port.2+1.20.1"
base { archivesName.set("advancementdisable-fabric-unofficial") }
repositories { mavenCentral() }
dependencies {
    minecraft("com.mojang:minecraft:1.20.1")
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:0.15.11")
    implementation("com.electronwill.night-config:toml:3.8.0")
    include("com.electronwill.night-config:toml:3.8.0")
    include("com.electronwill.night-config:core:3.8.0")
}
sourceSets.main {
    java.setSrcDirs(listOf("common/src/main/java"))
    resources.setSrcDirs(listOf("common/src/main/resources", "common/src/commonAssets/resources", "fabric/src/main/resources"))
}
tasks.processResources {
    val values = mapOf("modId" to "advancementdisable", "modVersion" to project.version.toString(),
        "modName" to "Advancement Disable (UNOFFICIAL)", "modLicense" to "LGPL-3.0-only",
        "modDescription" to "Unofficial Fabric 1.20.1 backport of Advancement Disable.")
    inputs.properties(values)
    filesMatching("fabric.mod.json") { expand(values) }
}
tasks.withType<JavaCompile>().configureEach { options.encoding = "UTF-8"; options.release.set(17) }
java { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17; withSourcesJar() }
tasks.jar { from("LICENSE", "COPYING") }
