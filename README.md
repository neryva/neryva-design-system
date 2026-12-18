# Neryva Design System

Biblioteca de tema e componentes Compose para reutilizar a identidade visual NERYVA em outros aplicativos Android. Os componentes recebem imagens e ícones por parâmetros, então o projeto consumidor mantém seus próprios recursos e navegação.

## Integrar no projeto principal

Inclua o módulo no `settings.gradle.kts` do projeto:

```kotlin
include(":designsystem")
```

Adicione a dependência no módulo Android consumidor:

```kotlin
dependencies {
    implementation(project(":designsystem"))
}
```

Envolva a interface no tema:

```kotlin
NeryvaTheme {
    // Conteúdo Compose do aplicativo
}
```

O tema escuro segue os fundamentos visuais das telas de referência. Os tokens estão em `theme/Color.kt`, `theme/Type.kt` e `theme/Shape.kt`.

## Componentes

Os componentes estão no pacote `com.example.neryva.core.designsystem.component`:

- **Controles:** `NeryvaButton`, `NeryvaFilterChip`, `NeryvaSearchField`, `NeryvaIconButton` e `NeryvaPreferenceItem`.
- **Navegação:** `NeryvaBottomNavigation`, `NeryvaMainHeader`, `NeryvaInternalHeader` e `NeryvaMenuItem`.
- **Conteúdo:** `NeryvaAnimalCard`, `NeryvaDiscoveryCard`, `NeryvaSearchResultItem`, `NeryvaNotificationItem`, `NeryvaSimulationNotice` e `NeryvaProfileIndicator`.
- **Exploração e marca:** `NeryvaOceanMap`, `NeryvaTimeline`, `NeryvaBrandMark` e `NeryvaBrandWaves`.

Imagens são recebidas como `Painter`; use os recursos do aplicativo consumidor, por exemplo `painterResource(R.drawable.atlas)`. Ícones usam slots `@Composable`, permitindo que cada projeto escolha sua biblioteca de ícones. Em `NeryvaOceanMap`, cada `Offset` da rota usa coordenadas normalizadas entre `0f` e `1f`.

```kotlin
NeryvaButton(
    label = "Aplicar filtros",
    onClick = onApplyFilters,
    modifier = Modifier.fillMaxWidth(),
    trailingContent = { Text("->") }
)

NeryvaOceanMap(
    routePoints = listOf(Offset(0.3f, 0.7f), Offset(0.43f, 0.5f), Offset(0.5f, 0.3f))
)
```
