# PandaMart UI

An Android storefront prototype with a home screen, category controls, a search bar and a food delivery grid.

## Code walkthrough

Start with `AppRouting.kt` to trace navigation between the home and delivery screens. `FoodDeliveryViewModel.kt` manages screen state. Compare the entries in `FoodData.kt` with the product cards displayed by `ProductGrid.kt`.

## Run in Android Studio

Open the repository root, sync Gradle and select the `app` configuration. Run it on a device or emulator with Android API 24 or higher.
