package com.example.ciudadalerta.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceIn
import androidx.compose.ui.unit.dp
import com.example.ciudadalerta.R

// Mismos cortes que WindowSizeClass de Material: < 600dp, 600-839dp, >= 840dp
enum class TamanoPantalla { COMPACTA, MEDIANA, EXPANDIDA }

@Composable
fun rememberTamanoPantalla(): TamanoPantalla {
    val ancho = LocalConfiguration.current.screenWidthDp
    return when {
        ancho < 600 -> TamanoPantalla.COMPACTA
        ancho < 840 -> TamanoPantalla.MEDIANA
        else -> TamanoPantalla.EXPANDIDA
    }
}

// Pantalla con poco alto (por ejemplo un celular en horizontal): ahí no caben todos los botones
// de un menú lateral, así que se queda la barra inferior.
@Composable
fun rememberAltoCompacto(): Boolean = LocalConfiguration.current.screenHeightDp < 480

// Ancho mínimo para ver la lista y el detalle a la vez (menú lateral ~80dp + lista ~320dp + detalle ~320dp)
private const val ANCHO_MINIMO_DOS_PANELES = 720

@Composable
fun rememberDosPaneles(): Boolean =
    LocalConfiguration.current.screenWidthDp >= ANCHO_MINIMO_DOS_PANELES

// Centra el contenido con un ancho máximo para que no se estire en pantallas grandes
@Composable
fun ContenidoCentrado(
    anchoMaximo: Dp = 640.dp,
    contenido: @Composable () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Box(
            modifier = Modifier
                .widthIn(max = anchoMaximo)
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            contenido()
        }
    }
}

// Lista a la izquierda y detalle a la derecha (como el correo en una tablet).
// La lista ocupa ~40% del ancho, pero siempre entre 320dp y 440dp: así no se estira en
// pantallas muy anchas y el detalle recibe todo el espacio que sobra.
@Composable
fun DosPaneles(
    izquierda: @Composable () -> Unit,
    derecha: @Composable () -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val anchoLista = (maxWidth * 0.4f).coerceIn(320.dp, 440.dp)
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .width(anchoLista)
                    .fillMaxHeight()
            ) { izquierda() }
            VerticalDivider()
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) { derecha() }
        }
    }
}

// Panel derecho cuando todavía no se elige un reporte
@Composable
fun PanelSinSeleccion() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Outlined.Description,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(56.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.msg_selecciona_reporte),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}