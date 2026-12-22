package com.coop.shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Product(val id: Int, val name: String, val price: Int, val stock: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoopShopApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoopShopApp() {
    var products by remember {
        mutableStateOf(
            listOf(
                Product(1, "สมุดปกแข็ง", 25, 15),
                Product(2, "ปากกาน้ำเงิน", 12, 30),
                Product(3, "น้ำดื่มขวด", 7, 20)
            )
        )
    }
    var cartTotal by remember { mutableIntStateOf(0) }
    var message by remember { mutableStateOf("พร้อมขายสินค้า") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("ร้านสหกรณ์") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("ยอดรวมตะกร้า: $cartTotal บาท", style = MaterialTheme.typography.titleMedium)
            Text(message, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(products, key = { it.id }) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(item.name, style = MaterialTheme.typography.titleSmall)
                                Text("ราคา ${item.price} บาท | คงเหลือ ${item.stock}")
                            }
                            Button(
                                enabled = item.stock > 0,
                                onClick = {
                                    products = products.map {
                                        if (it.id == item.id && it.stock > 0) {
                                            it.copy(stock = it.stock - 1)
                                        } else it
                                    }
                                    cartTotal += item.price
                                    message = "เพิ่ม ${item.name} ลงตะกร้าแล้ว"
                                }
                            ) {
                                Text(if (item.stock > 0) "ขาย" else "หมด")
                            }
                        }
                    }
                }
            }
        }
    }
}
