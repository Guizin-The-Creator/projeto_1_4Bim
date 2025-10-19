
package com.example.projeto1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.projeto1.ui.theme.Projeto1Theme
import androidx.compose.ui.unit.dp



@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Projeto1Theme {
                Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
                    TopAppBar(title = { Text("TaskFlow — Projeto1") })
                }) { innerPadding ->
                    TaskFlowScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// ------------------ TaskFlow Screen (starter) ------------------
@Composable
fun TaskFlowScreen(modifier: Modifier = Modifier) {

    val tasks = remember { mutableStateListOf(
        TaskItem("Comprar presente", false, 1),
        TaskItem("Estudar Jetpack Compose", true, 0),
        TaskItem("Enviar relatório", false, 2)
    ) }

    Column(modifier = modifier.fillMaxSize().padding(12.dp)) {
        LazyColumn {
            items(tasks) { t ->
                TaskRow(t, onToggle = { t.completed = !t.completed }, onRemove = { tasks.remove(t) })
            }
        }
        Button(onClick = { tasks.add(TaskItem("Nova tarefa", false, tasks.size % 3)) }, modifier = Modifier.padding(top = 8.dp)) {
            Text("Adicionar tarefa")
        }
    }
}

data class TaskItem(var title: String, var completed: Boolean, var priority: Int)

@Composable
fun TaskRow(task: TaskItem, onToggle: () -> Unit, onRemove: () -> Unit) {
    Card(modifier = Modifier.padding(vertical = 6.dp)) {
        androidx.compose.foundation.layout.Row(modifier = Modifier.padding(12.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(checked = task.completed, onCheckedChange = { onToggle() })
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(6.dp))
            androidx.compose.material3.Text(task.title, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            IconButton(onClick = onRemove) { Icon(Icons.Default.Delete, contentDescription = "Remover") }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Projeto1Theme {
        Greeting("Android")
    }
}


