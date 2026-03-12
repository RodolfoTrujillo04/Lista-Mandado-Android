package com.example.a466e15listadelmercado

import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaListaFiltrada(
    productosSeleccionados: List<Producto>,
    onVolver: () -> Unit,
    onLimpiarFiltro: () -> Unit,
    onProductoComprado: (Producto) -> Unit
) {

    // fillMaxSize -> ocupa toda la pantalla
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding() // ajusta el margen superior automáticamente
            .padding(16.dp)
    ) {

        Text(
            text = "Mi Lista de Mandado",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // LazyColumn -> permite scroll automático
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f), // weight -> ocupa el espacio restante
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(productosSeleccionados) { producto ->

                Card(
                    modifier = Modifier.fillMaxWidth(), // fillMaxWidth -> se adapta al ancho
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column(
                            modifier = Modifier.weight(1f) // reparte el espacio
                        ) {

                            Text(producto.nombre)

                            Text(
                                producto.categoria,
                                style = MaterialTheme.typography.bodySmall
                            )

                        }

                        IconButton(
                            onClick = {
                                onProductoComprado(producto)
                            }
                        ) {

                            Icon(
                                Icons.Default.CheckCircle,
                                contentDescription = "Comprado"
                            )

                        }

                    }

                }

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier.weight(1f) // divide el espacio
            ) {
                Text("Seguir Comprando")
            }

            Button(
                onClick = onLimpiarFiltro,
                modifier = Modifier.weight(1f) // divide el espacio
            ) {
                Text("Limpiar Lista")
            }

        }

    }

}