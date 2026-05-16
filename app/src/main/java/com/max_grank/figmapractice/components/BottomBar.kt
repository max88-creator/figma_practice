package com.max_grank.figmapractice.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.max_grank.figmapractice.components.BottomBarItem

@Composable
fun BottomBar() {
    val listItem = listOf(
        BottomBarItem.Home,
        BottomBarItem.Note,
        BottomBarItem.Message,
        BottomBarItem.Person
    )
    NavigationBar(
        modifier = Modifier,
        containerColor = Color.White,
        contentColor = Color.Gray
    ) {
        listItem.forEach { item ->
            NavigationBarItem(
                selected = false,
                onClick = {},
                icon = {
                    Icon(
                        painterResource(item.icon),
                        contentDescription = "icon"
                    )
                }
            )
        }
    }
}