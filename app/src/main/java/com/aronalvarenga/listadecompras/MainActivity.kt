package com.aronalvarenga.listadecompras

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aronalvarenga.listadecompras.ui.screen.ShoppingListScreen
import com.aronalvarenga.listadecompras.ui.theme.ListaDeComprasTheme
import com.aronalvarenga.listadecompras.ui.viewmodel.ShoppingListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListaDeComprasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel: ShoppingListViewModel = viewModel()
                    ShoppingListScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShoppingListPreview() {
    ListaDeComprasTheme {
        // No Preview, criamos uma instância manual do ViewModel
        val viewModel = ShoppingListViewModel()
        ShoppingListScreen(viewModel = viewModel)
    }
}