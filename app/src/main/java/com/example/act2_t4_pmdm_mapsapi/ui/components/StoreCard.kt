package com.example.act2_t4_pmdm_mapsapi.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.example.act2_t4_pmdm_mapsapi.model.Store
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
import coil.compose.AsyncImage

@Composable
fun StoreCard(
    store: Store,
    onSwipeRight: () -> Unit = {},
    onSwipeLeft: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var isDetailMode by remember { mutableStateOf(false) }
    var offsetX by remember { mutableStateOf(0f) }
    val scope = rememberCoroutineScope()
    val animatable = remember { Animatable(0f) }

    // Transition para el modo normal/detalle
    val transitionState = updateTransition(isDetailMode, label = "DetailTransition")
    val cardScale by transitionState.animateFloat(
        label = "CardScale"
    ) { detailMode ->
        if (detailMode) 1.05f else 1f
    }

    val shadowElevation by transitionState.animateDp(
        label = "ShadowElevation"
    ) { detailMode ->
        if (detailMode) 16.dp else 4.dp
    }

    // Animación infinita para ofertas
    val infiniteTransition = rememberInfiniteTransition(label = "OfferAnimation")
    val offerScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(tween(1000)),
        label = "OfferScale"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .offset { IntOffset(offsetX.roundToInt(), 0) }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        if (offsetX > 100) {
                            // Swipe right
                            scope.launch {
                                animatable.animateTo(200f, tween(300))
                                onSwipeRight()
                                animatable.animateTo(0f, tween(300))
                            }
                            offsetX = 0f
                        } else if (offsetX < -100) {
                            // Swipe left
                            scope.launch {
                                animatable.animateTo(-200f, tween(300))
                                onSwipeLeft()
                                animatable.animateTo(0f, tween(300))
                            }
                            offsetX = 0f
                        } else {
                            scope.launch {
                                animatable.animateTo(0f, tween(200))
                            }
                            offsetX = 0f
                        }
                    }
                ) { change, dragAmount ->
                    offsetX = (offsetX + dragAmount).coerceIn(-200f, 200f)
                }
            }
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .scale(if (store.oferta) cardScale * offerScale else cardScale)
                .shadow(
                    elevation = shadowElevation,
                    shape = RoundedCornerShape(12.dp),
                    ambientColor = if (isDetailMode) Color.Red.copy(alpha = 0.3f) else Color.Black.copy(alpha = 0.1f),
                    spotColor = if (isDetailMode) Color.Red.copy(alpha = 0.3f) else Color.Black.copy(alpha = 0.1f)
                ),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Foto - usar URL de Google Places si está disponible, si no usar imagen local
                    if (store.fotoUrl != null) {
                        AsyncImage(
                            model = store.fotoUrl,
                            contentDescription = store.nombre,
                            modifier = Modifier
                                .size(100.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Image(
                            painter = painterResource(id = store.foto),
                            contentDescription = store.nombre,
                            modifier = Modifier
                                .size(100.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    // Información básica
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                    ) {
                        Text(
                            text = store.nombre,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Text(
                            text = store.calle,
                            fontSize = 12.sp,
                            color = Color.Gray,
                            maxLines = 1
                        )
                        Text(
                            text = store.productoPrincipal,
                            fontSize = 12.sp,
                            color = Color.Gray,
                            maxLines = 1
                        )

                        if (store.oferta) {
                            Text(
                                text = "🎉 OFERTA ACTIVA",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Red,
                                modifier = Modifier
                                    .background(
                                        Color.Yellow.copy(alpha = 0.3f),
                                        RoundedCornerShape(4.dp)
                                    )
                                    .padding(4.dp)
                            )
                        }
                    }

                    IconButton(onClick = { isDetailMode = !isDetailMode }) {
                        Icon(
                            Icons.Filled.MoreVert,
                            contentDescription = "Toggle detail"
                        )
                    }
                }

                // Descripción detallada con animación de visibilidad
                AnimatedVisibility(
                    visible = isDetailMode,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp)
                    ) {
                        Text(
                            text = "Descripción:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = store.descripcion,
                            fontSize = 11.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

