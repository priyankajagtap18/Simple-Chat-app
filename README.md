
# ChatApp

A simple Android chat app built with Jetpack Compose, Hilt DI, and Kotlin.

## Technology Stack


UI - Jetpack Compose + Material 3 |
State - StateFlow + collectAsStateWithLifecycle
DI - Hilt 
Build - Kotlin 2.0 + Kotlin DSL  + libs.versions.toml
Compiler - Compose compiler 
Navigation - Nav graph
Tests - JUnit 4 + Mockito-Kotlin + Robolectric 

## Project structure

app/src/main/java/com/chatdemo/chat/
----------------------------------------------------------------------------------------------------

````````
* ChatApplication.kt              @HiltAndroidApp entry point
* MainActivity.kt                 @AndroidEntryPoint, hosts ChatScreen
* di/
*      AppModule.kt               Hilt bindings for repository + reply generator
* model/
*     MenuItem.kt                 Data class; Menus
*     Message.kt                  Data class; Sender enum (USER / BOT)
* navigation/
*     ChatNavGrapgh.kt            Navigation controller, host and start destination implementation
*     Routes.kt                   start destination 
* repository/
*     ChatRepository.kt           Interface + ChatRepositoryImpl (StateFlow-backed)
* ui/
*     screen/MenuItemScreen.kt    Compose UI - Chat menu 
*     screen/ChatScreen.kt        Compose UI - MessageList, MessageInput
* ui/theme/ 
*     Theme.kt                    MaterialTheme wrapper
* util/
*     ChatMessageSource.kt        ChatMessageSource Interface + ChatMessageSourceImpl
* viewmodel/
*     MenuListViewModel.kt        @HiltViewModel; for menu
*     ChatViewModel.kt            @HiltViewModel; sends user message, schedules bot reply
* ````````

- ChatRepository` — verifies flow emissions 
- ChatViewModel  - verifies send/reply lifecycle using flow

----------------------------------------------------------------------------------------------------
## Building

Open in Android Studio is Panda 2 | 2025.3.2 (or newer) and run the app configuration on an emulator or device (API 24+).

