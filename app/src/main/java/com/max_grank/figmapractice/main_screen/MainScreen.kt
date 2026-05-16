package com.max_grank.figmapractice.main_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.max_grank.figmapractice.components.BottomBar
import com.max_grank.figmapractice.R

@Composable

fun MainScreen() {
    Scaffold(
        bottomBar = {
            BottomBar()
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.rectangle),
                    contentDescription = null,
                    modifier = Modifier
                        .size(400.dp)
                )
                Box(
                    modifier = Modifier
                        .size(45.dp)
                        .offset(30.dp, 60.dp),
                    contentAlignment = Alignment.TopStart
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = null,
                        modifier = Modifier
                            .size(40.dp),
                        tint = Color.White
                    )
                }

                Box(
                    modifier = Modifier
                        .size(400.dp),
                    contentAlignment = Alignment.BottomEnd
                ) {
                    Image(
                        painter = painterResource(R.drawable.vector),
                        contentDescription = null,
                        modifier = Modifier
                            .size(305.dp)
                    )
                    Image(
                        painter = painterResource(R.drawable.vector2x),
                        contentDescription = null,
                        modifier = Modifier
                            .size(305.dp)
                            .offset(x = (-10).dp, y = (-10).dp)
                    )
                    Image(
                        painter = painterResource(R.drawable.globe),
                        contentDescription = null,
                        modifier = Modifier
                            .size(305.dp)
                            .offset(x = 10.dp, y = 10.dp)
                    )
                }

            }
            MainCard()
        }
    }
}