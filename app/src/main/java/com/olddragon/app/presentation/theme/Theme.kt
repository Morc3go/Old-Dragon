package com.olddragon.app.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EsquemaCoresEscuro = darkColorScheme(
    primary = AzulProfundo,
    secondary = RosaSuave,
    tertiary = VerdeMenta,
    background = FundoNoite,
    onPrimary = BrancoNeve,
    onSecondary = CinzaMuitoEscuro,
    onTertiary = CinzaMuitoEscuro,
    onBackground = BrancoNeve,
    surface = SuperficieNoturna,
    onSurface = BrancoNeve,
    surfaceVariant = VarianteNoturna,
    onSurfaceVariant = CinzaClaro
)

private val EsquemaCoresClaro = lightColorScheme(
    primary = AzulReal,
    secondary = Lavanda,
    tertiary = Pessego,
    background = FundoNuvem,
    onPrimary = BrancoNeve,
    onSecondary = CinzaMuitoEscuro,
    onTertiary = CinzaMuitoEscuro,
    onBackground = CinzaMuitoEscuro,
    surface = BrancoNeve,
    onSurface = CinzaMuitoEscuro,
    surfaceVariant = LavandaClaro,
    onSurfaceVariant = CinzaEscuro
)

@Composable
fun OldDragonTheme(
    temaEscuro: Boolean = isSystemInDarkTheme(),
    conteudo: @Composable () -> Unit
) {
    val esquemaCores = if (temaEscuro) EsquemaCoresEscuro else EsquemaCoresClaro

    MaterialTheme(
        colorScheme = esquemaCores,
        content = conteudo
    )
}
