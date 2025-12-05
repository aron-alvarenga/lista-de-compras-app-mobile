package com.aronalvarenga.listadecompras.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aronalvarenga.listadecompras.data.ShoppingItem
import com.aronalvarenga.listadecompras.ui.components.AddItemForm
import com.aronalvarenga.listadecompras.ui.components.EditItemDialog
import com.aronalvarenga.listadecompras.ui.components.ShoppingItemRow
import com.aronalvarenga.listadecompras.ui.components.SummaryCard
import com.aronalvarenga.listadecompras.ui.viewmodel.ShoppingListViewModel

@Composable
fun ShoppingListScreen(
    viewModel: ShoppingListViewModel,
    modifier: Modifier = Modifier
) {
    val items by viewModel.items.collectAsState()
    var itemToEdit by remember { mutableStateOf<ShoppingItem?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AddItemForm(
            onAddItem = { name, quantity, price ->
                viewModel.addItem(name, quantity, price)
            }
        )

        if (items.isEmpty()) {
            androidx.compose.material3.Text(
                text = "Nenhum item adicionado ainda",
                modifier = Modifier.padding(16.dp),
                style = androidx.compose.material3.MaterialTheme.typography.bodyLarge
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(items) { item ->
                    ShoppingItemRow(
                        item = item,
                        onTogglePurchased = { itemId ->
                            viewModel.togglePurchased(itemId)
                        },
                        onEdit = { item ->
                            itemToEdit = item
                        },
                        onDelete = { itemId ->
                            viewModel.removeItem(itemId)
                        }
                    )
                }
            }
        }

        SummaryCard(
            totalValue = viewModel.totalValue,
            spentValue = viewModel.spentValue
        )
    }

    // Diálogo de edição
    EditItemDialog(
        item = itemToEdit,
        onDismiss = { itemToEdit = null },
        onConfirm = { name, quantity, price ->
            itemToEdit?.let { item ->
                viewModel.updateItem(item.id, name, quantity, price)
            }
        }
    )
}

