# Android AI Rules

Architecture

- Clean Architecture
- MVI
- Multi Module

Language

- Kotlin only

UI

- Jetpack Compose

Async

- Coroutines
- StateFlow

Dependency Injection

- Hilt

Navigation

- Navigation3

Forbidden

- LiveData
- GlobalScope
- Business Logic inside ViewModel
- Duplicate Code

Every Feature must contain

Intent

State

Effect

ViewModel

UseCase

Repository

Mapper

DI

Tests

KDoc

Always

Follow existing style.

Never rename unrelated code.

Never remove comments without reason.

Build after modifications.

Generate production ready code.