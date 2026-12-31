# LikeB: Animated Like Button for Jetpack Compose

<p>
  <a href="https://kotlinlang.org"><img src="https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&amp;logoColor=white" alt="Kotlin"></a>
  <a href="https://developer.android.com/compose"><img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?logo=jetpackcompose&amp;logoColor=white" alt="Jetpack Compose"></a>
  <img src="https://img.shields.io/badge/min_SDK-24-3DDC84?logo=android&amp;logoColor=white" alt="Minimum SDK 24">
  <a href="LICENSE"><img src="https://img.shields.io/github/license/ardakazanci/LikeB?color=blue" alt="License"></a>
  <a href="https://github.com/sponsors/ardakazanci"><img src="https://img.shields.io/badge/Sponsor-EA4AAA?logo=githubsponsors&amp;logoColor=white" alt="Sponsor on GitHub"></a>
  <a href="https://buymeacoffee.com/ardakazanci"><img src="https://img.shields.io/badge/Buy_Me_a_Coffee-Support-FFDD00?logo=buymeacoffee&amp;logoColor=000000" alt="Support on Buy Me a Coffee"></a>
</p>

A micro-interaction like button built with Jetpack Compose.

<p align="center">
  <img src="screenshots/preview.png" width="300" alt="Like button with a heart and a counter" />
</p>

## Features

- Two-layer heart animation (coral ↔ white) with smooth crossfade
- Circle fill / drain with synced text color transition
- Directional pulse ring effect on tap
- Rolling number ticker (slide up / slide down)
- Bounce offset with spring-like keyframes
- Design system tokens (colors, dimensions)
- Draw-phase animations via `graphicsLayer` for performance

## Tech Stack

- Kotlin
- Jetpack Compose (Material 3)
- Compose Animation APIs (`Animatable`, `keyframes`, `AnimatedContent`)

## Structure

```
likeb/
├── MainActivity.kt        → Screen + AnimatedLikeButton composable
├── LikeAnimations.kt      → Like / Unlike animation orchestration
└── ui/theme/
    ├── Color.kt            → Color tokens
    ├── Dimens.kt           → Size & spacing tokens
    ├── Theme.kt            → Material 3 theme
    └── Type.kt             → Typography
```

## Run it

Clone the repository, open it in Android Studio and run the `app` configuration on a device or emulator with Android 7.0 (API 24) or later. To build from the terminal, use `./gradlew assembleDebug`.

To use the button in your own project, copy `MainActivity.kt`, `LikeAnimations.kt` and the theme tokens.

## License

[MIT](LICENSE)
