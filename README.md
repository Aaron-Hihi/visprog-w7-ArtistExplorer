# Artist Explorer

A Kotlin Android app for discovering artists and browsing album information from TheAudioDB. The project uses Jetpack Compose for the interface and Retrofit for network calls.

## Run in Android Studio

Open the repository root, sync Gradle and select the `app` configuration. Run it on an emulator or device with Android API 24 or higher.

Use an internet connection and try an artist with several albums. If results are empty, check the API response and the base URL in `ArtistExplorerContainer.kt`.

## Trace a search

- `HomeScreen.kt` presents the search interface.
- `ArtistExplorerViewModel.kt` connects screen state to the repository.
- [ArtistExplorerService.kt](app/src/main/java/com/aaron/artistexplorer/data/service/ArtistExplorerService.kt) defines requests for artist search, album search, album details and tracks.
