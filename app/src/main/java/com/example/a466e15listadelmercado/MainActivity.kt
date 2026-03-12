package com.example.a466e15listadelmercado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a466e15listadelmercado.ui.theme._466E15ListaDelMercadoTheme

data class Producto(
    val id: Int,
    val nombre: String,
    val categoria: String,
    var seleccionado: Boolean = false
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            _466E15ListaDelMercadoTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    PantallaPrincipal(
                        modifier = Modifier.padding(innerPadding)
                    )

                }

            }

        }

    }

}

@Composable
fun PantallaPrincipal(modifier: Modifier = Modifier) {

    var mostrarListaFiltrada by remember { mutableStateOf(false) }
    var categoriaSeleccionada by remember { mutableStateOf("Todos") }

    var productosGuardados by remember { mutableStateOf(listOf<Producto>()) }

    var nombreProducto by remember { mutableStateOf("") }
    var categoriaNueva by remember { mutableStateOf("") }
    var mostrarFormulario by remember { mutableStateOf(false) }

    val productos = remember {

        mutableStateListOf(

            Producto(1,"Arroz","Abarrotes"),
            Producto(2,"Frijoles","Abarrotes"),
            Producto(3,"Azúcar","Abarrotes"),
            Producto(4,"Aceite","Abarrotes"),

            Producto(5,"Jabón","Limpieza"),
            Producto(6,"Cloro","Limpieza"),
            Producto(7,"Detergente","Limpieza"),

            Producto(8,"Pechuga","Carnes"),
            Producto(9,"Carne molida","Carnes"),

            Producto(10,"Tomate","Verduras"),
            Producto(11,"Cebolla","Verduras"),

            Producto(12,"Papel higiénico","Diversos"),
            Producto(13,"Servilletas","Diversos")

        )

    }

    val categorias = remember(productos) {
        listOf("Todos") + productos.map { it.categoria }.distinct().sorted()
    }

    val productosFiltrados =
        if(categoriaSeleccionada == "Todos") productos
        else productos.filter { it.categoria == categoriaSeleccionada }

    val productosSeleccionados =
        productos.filter { it.seleccionado }

    if(mostrarListaFiltrada){

        PantallaListaFiltrada(
            productosSeleccionados = productosGuardados,
            onVolver = { mostrarListaFiltrada = false },
            onLimpiarFiltro = {
                productosGuardados = emptyList()

                productos.forEachIndexed { index, producto ->
                    productos[index] = producto.copy(seleccionado = false)
                }

                mostrarListaFiltrada = false
            },

            onProductoComprado = { productoComprado ->

                productosGuardados =
                    productosGuardados.filter { it.id != productoComprado.id }

                val index = productos.indexOfFirst { it.id == productoComprado.id }

                if (index != -1) {
                    productos[index] =
                        productos[index].copy(seleccionado = false)
                }

            }
        )

    } else {

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                text = "Lista del Mandado",
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { mostrarFormulario = !mostrarFormulario },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Agregar Producto")
            }

            if(mostrarFormulario){

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = nombreProducto,
                    onValueChange = { nombreProducto = it },
                    label = { Text("Nombre del producto") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    categorias.filter { it != "Todos" }.forEach { categoria ->

                        FilterChip(
                            selected = categoriaNueva == categoria,
                            onClick = { categoriaNueva = categoria },
                            label = { Text(categoria) }
                        )

                    }

                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {

                        if(nombreProducto.isNotBlank() && categoriaNueva.isNotBlank()){

                            val nuevoProducto = Producto(
                                id = productos.size + 1,
                                nombre = nombreProducto,
                                categoria = categoriaNueva
                            )

                            productos.add(nuevoProducto)

                            nombreProducto = ""
                            categoriaNueva = ""
                            mostrarFormulario = false

                        }

                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Guardar Producto")
                }

                Spacer(modifier = Modifier.height(16.dp))

            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                categorias.forEach { categoria ->

                    FilterChip(
                        selected = categoriaSeleccionada == categoria,
                        onClick = { categoriaSeleccionada = categoria },
                        label = { Text(categoria) }
                    )

                }

            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {

                items(productosFiltrados){ producto ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Column {

                                Text(producto.nombre)

                                Text(
                                    producto.categoria,
                                    style = MaterialTheme.typography.bodySmall
                                )

                            }

                            Checkbox(
                                checked = producto.seleccionado,
                                onCheckedChange = {

                                    val index = productos.indexOf(producto)

                                    productos[index] =
                                        producto.copy(
                                            seleccionado =
                                                !producto.seleccionado
                                        )

                                }
                            )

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
                    onClick = {
                        productosGuardados =
                            productos.filter { it.seleccionado }
                    },
                    modifier = Modifier.weight(1f),
                    enabled = productosSeleccionados.isNotEmpty()
                ) {

                    Icon(Icons.Default.Save,null)

                    Spacer(modifier = Modifier.width(8.dp))

                    Text("Guardar")

                }

                Button(
                    onClick = {

                        if(productosGuardados.isNotEmpty()){
                            mostrarListaFiltrada = true
                        }

                    },
                    modifier = Modifier.weight(1f),
                    enabled = productosGuardados.isNotEmpty()
                ) {

                    Icon(Icons.Default.FilterList,null)

                    Spacer(modifier = Modifier.width(8.dp))

                    Text("Ver Lista")

                }

            }

        }

    }

}