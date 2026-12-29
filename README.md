<p align="center">
  <img src="docs/images/bifrost-logo.png" alt="Bifröst Converter" width="140" height="140" />
</p>

<h1 align="center">Bifröst Converter</h1>

<p align="center">
  <strong>Calculadora y conversor de sistemas numéricos multiplataforma</strong><br/>
  Android · iOS · Windows · macOS · Linux · Web
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Estado-Concluido-success?style=for-the-badge" alt="Estado: Concluido" />
  <img src="https://img.shields.io/badge/%C3%9Altima%20versi%C3%B3n-v1.0.0%20Final-7F52FF?style=for-the-badge" alt="Última versión: v1.0.0 Final" />
  <a href="LICENSE"><img src="https://img.shields.io/badge/Licencia-MIT-green?style=for-the-badge" alt="Licencia MIT" /></a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin 2.5.0" />
  <img src="https://img.shields.io/badge/Compose%20Multiplatform-1.13.0-4285F4?style=flat-square" alt="Compose Multiplatform 1.13.0" />
  <img src="https://img.shields.io/badge/Gradle-9.8.1-02303A?style=flat-square&logo=gradle&logoColor=white" alt="Gradle 9.8.1" />
  <img src="https://img.shields.io/badge/Arquitectura-Clean%20%2B%20MVI-FF6B6B?style=flat-square" alt="Clean Architecture + MVI" />
  <img src="https://img.shields.io/badge/UI-Material%203%20Expressive-6750A4?style=flat-square" alt="Material 3 Expressive" />
</p>

> [!IMPORTANT]
> **Proyecto concluido.** La versión **v1.0.0** es la **última versión estable y final** de Bifröst Converter. El desarrollo activo ha finalizado y no se planean nuevas funcionalidades.

---

## Vista previa

<p align="center">
  <img src="docs/images/calculator-preview.png" alt="Calculadora de Bifröst Converter con Material 3 Expressive" width="420" />
</p>

<p align="center">
  <em>Calculadora con Material 3 Expressive: Material Shapes, morphing y MotionScheme expresivo.</em>
</p>

---

## Descripción

**Bifröst Converter** es una aplicación multiplataforma construida con **Kotlin Multiplatform** y **Compose Multiplatform** que reúne una calculadora y un conversor de sistemas numéricos con precisión arbitraria.

El nombre **Bifröst** hace referencia al puente de la mitología nórdica que conecta mundos: la aplicación conecta los sistemas **binario, octal, decimal y hexadecimal** sobre una única base de código compartida.

## Versiones y descargas

### Última versión: `v1.0.0` (Final)

| Plataforma | Distribución | Descarga |
| :--- | :--- | :---: |
| Windows | Instalador `.msi` | [Descargar](https://github.com/christopher-two/BifrostConverter/releases) |
| macOS | Imagen `.dmg` | [Descargar](https://github.com/christopher-two/BifrostConverter/releases) |
| Linux | Paquete `.deb` | [Descargar](https://github.com/christopher-two/BifrostConverter/releases) |
| Android | APK | [Descargar](https://github.com/christopher-two/BifrostConverter/releases) |
| iOS | Proyecto Xcode / Framework | [Ver en GitHub](https://github.com/christopher-two/BifrostConverter/tree/release/v1.0.0/iosApp) |
| Web | Kotlin/Wasm | [Ver en GitHub](https://github.com/christopher-two/BifrostConverter/tree/release/v1.0.0/webApp) |

<p align="center">
  <a href="https://github.com/christopher-two/BifrostConverter/releases">
    <img src="https://img.shields.io/badge/Descargar%20v1.0.0-Final-7F52FF?style=for-the-badge&logo=github&logoColor=white" alt="Descargar v1.0.0" />
  </a>
</p>

### Historial de versiones

| Versión | Estado | Notas |
| :--- | :--- | :--- |
| **v1.0.0** | ✅ **Última versión · Final** | Arquitectura multiplataforma completa, Clean Architecture + MVI, Material 3 Expressive y dependencias actualizadas. |
| Versiones previas | Histórico | No hubo releases públicas anteriores a `v1.0.0`. |

---

## Características

- **Conversión entre bases numéricas:** binario (base 2), octal (base 8), decimal (base 10) y hexadecimal (base 16).
- **Aritmética de precisión arbitraria:** suma, resta, multiplicación, división y módulo con `BigInteger` multiplataforma.
- **Teclado adaptativo:** los dígitos disponibles se habilitan según el sistema numérico seleccionado.
- **Diseño Material 3 Expressive:** Material Shapes, morphing de shapes, `MotionScheme.expressive()` y paleta dinámica con MaterialKolor.
- **Multiplataforma real:** mismo código de dominio y UI para Android, iOS, escritorio JVM y Web con Kotlin/Wasm.
- **Arquitectura escalable:** Clean Architecture + MVI por features, con casos de uso, repositorios e inyección de dependencias con Koin.

## Stack Tecnológico

| Área | Tecnología |
| :--- | :--- |
| Lenguaje | Kotlin `2.5.0` |
| Multiplataforma | Kotlin Multiplatform |
| UI | Compose Multiplatform `1.13.0` + Material 3 Expressive |
| Tema dinámico | MaterialKolor `6.1.0` |
| Navegación | Navigation Compose `2.10.0` |
| Ciclo de vida | Lifecycle `2.11.0` |
| Inyección de dependencias | Koin `4.2.2` |
| Precisión arbitraria | BigNum `0.4.0` |
| Corrutinas | kotlinx-coroutines `1.11.0` |
| Build | Gradle `9.8.1` + AGP `9.4.1` |
| Android | Compose Activity `1.13.1`, compileSdk `37.1`, minSdk `24` |
| Escritorio | Compose for Desktop (Windows, macOS, Linux) |
| Web | Kotlin/Wasm |
| iOS | Framework `Shared` + Xcode |

---

## Arquitectura

El proyecto sigue **Clean Architecture** y **MVI** organizados por **features**. Cada feature separa sus responsabilidades en `data`, `domain` y `presentation`; los ViewModels dependen únicamente de casos de uso, nunca directamente de repositorios.

```text
BifrostConverter/
├── shared/                         # Código y UI compartidos (KMP)
│   └── src/commonMain/kotlin/org/christophertwo/bifrost/
│       ├── features/
│       │   ├── calculator/
│       │   │   ├── data/repository/
│       │   │   ├── domain/
│       │   │   │   ├── model/
│       │   │   │   ├── repository/
│       │   │   │   └── usecase/
│       │   │   └── presentation/calculator/
│       │   │       ├── state/
│       │   │       ├── intent/
│       │   │       ├── effect/
│       │   │       └── components/
│       │   └── start/
│       │       ├── data/
│       │       ├── domain/
│       │       └── presentation/start/
│       ├── navigation/
│       ├── di/
│       └── ui/theme/
├── androidApp/                     # Aplicación Android
├── desktopApp/                     # Aplicación JVM (Windows, macOS, Linux)
├── webApp/                         # Aplicación Web (Kotlin/Wasm)
├── iosApp/                         # Proyecto Xcode
├── gradle/libs.versions.toml       # Catálogo de versiones
└── LICENSE
```

### Flujo MVI

```text
UI ──Intent──▶ ViewModel ──▶ Caso de uso ──▶ Repositorio
▲                    │
└──── State ◀────────┘
```

---

## Cómo ejecutar el proyecto

### Requisitos

- JDK 21+
- Android SDK para compilar Android
- Xcode en macOS para iOS

### Escritorio (Windows, macOS y Linux)

```bash
./gradlew :desktopApp:run
```

Generar instalador nativo de la plataforma actual:

```bash
./gradlew :desktopApp:packageDistributionForCurrentOS
```

### Android

```bash
./gradlew :androidApp:assembleDebug
```

Instalar en dispositivo/emulador conectado:

```bash
./gradlew :androidApp:installDebug
```

### Web (Kotlin/Wasm)

```bash
./gradlew :webApp:wasmJsBrowserDevelopmentRun
```

Generar distribución de producción:

```bash
./gradlew :webApp:wasmJsBrowserDistribution
```

El resultado queda en `webApp/build/dist/wasmJs/productionExecutable`.

### iOS

1. Configura tu `TEAM_ID` en `iosApp/Configuration/Config.xcconfig`.
2. Abre `iosApp/iosApp.xcodeproj` en Xcode.
3. Ejecuta el esquema `iosApp` (requiere macOS con Xcode).

### Tests

```bash
./gradlew :shared:jvmTest
```

---

## Licencia

Este proyecto está distribuido bajo la licencia **MIT**. Consulta el archivo [LICENSE](LICENSE) para más información.

```text
Copyright (c) 2025-2026 Christopher Two
```

<p align="center">
  Hecho con 💜 y Kotlin Multiplatform · <strong>v1.0.0 — Proyecto concluido</strong>
</p>
