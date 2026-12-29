import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeHotReload)
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(projects.shared)
    implementation(libs.compose.runtime)
    implementation(libs.compose.foundation)
    implementation(libs.compose.ui)
    implementation(libs.compose.components.resources)
    implementation(libs.kotlinx.coroutinesSwing)
}

compose.desktop {
    application {
        mainClass = "org.christophertwo.bifrost.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb) // Formatos de salida
            packageName = "bifrost"
            packageVersion = "1.0.0" // Versión de la app
            description = "App echa para estudiantes, para facilitar los sistemas numericos"
            copyright = "© 2025 Christopher Two. Todos los derechos reservados."
            vendor = "Christopher Two"

            windows {
                iconFile.set(project.file("src/main/resources/icono.ico"))
            }
            macOS {
                iconFile.set(project.file("src/main/resources/icono.icns"))
            }
            linux {
                iconFile.set(project.file("src/main/resources/icono.png"))
            }
        }
    }
}
