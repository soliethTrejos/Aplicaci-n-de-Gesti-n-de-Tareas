package ni.edu.uam.apptest.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ni.edu.uam.apptest.model.EstadoTarea
import ni.edu.uam.apptest.viewmodel.FiltroTarea
import ni.edu.uam.apptest.viewmodel.TareasViewModel

@Composable
fun TareasScreen(
    viewModel: TareasViewModel = remember { TareasViewModel() }
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Gestión de Tareas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.tituloTarea,
            onValueChange = { viewModel.cambiarTitulo(it) },
            label = { Text("Título de la tarea") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("campoTitulo")
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.agregarTarea() },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("botonAgregar")
        ) {
            Text("Agregar tarea")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Tareas pendientes: ${viewModel.cantidadPendientes}",
            modifier = Modifier.testTag("contadorPendientes")
        )

        Text(
            text = "Completadas: ${viewModel.porcentajeCompletadas.toInt()}%",
            modifier = Modifier.testTag("porcentajeCompletadas")
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.cambiarFiltro(FiltroTarea.TODAS) }
            ) {
                Text("Todas")
            }

            Button(
                onClick = { viewModel.cambiarFiltro(FiltroTarea.PENDIENTES) }
            ) {
                Text("Pendientes")
            }

            Button(
                onClick = { viewModel.cambiarFiltro(FiltroTarea.COMPLETADAS) }
            ) {
                Text("Completadas")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = { viewModel.cambiarOrdenamiento() },
            modifier = Modifier.testTag("botonOrdenar")
        ) {
            Text("Ordenar A-Z")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .testTag("listaTareas")
        ) {
            items(
                items = viewModel.tareas,
                key = { it.id }
            ) { tarea ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Text(
                            text = tarea.titulo,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.testTag("titulo_${tarea.id}")
                        )

                        Text(
                            text = "Estado: ${tarea.estado}"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { viewModel.marcarComoCompletada(tarea.id) },
                                enabled = tarea.estado == EstadoTarea.PENDIENTE,
                                modifier = Modifier.testTag("completar_${tarea.id}")
                            ) {
                                Text("Completar")
                            }

                            OutlinedButton(
                                onClick = { viewModel.eliminarTarea(tarea.id) },
                                modifier = Modifier.testTag("eliminar_${tarea.id}")
                            ) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}