package com.example.spaceclicker

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpaceClickerScreen()
        }
    }
}

@Composable
fun SpaceClickerScreen() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("game", Context.MODE_PRIVATE) }

    var score by remember { mutableLongStateOf(prefs.getLong("score", 0L)) }
    var clickPower by remember { mutableLongStateOf(prefs.getLong("power", 1L)) }
    var upgradeCost by remember { mutableLongStateOf(prefs.getLong("cost", 10L)) }

    // Сохраняем при каждом изменении
    LaunchedEffect(score, clickPower, upgradeCost) {
        prefs.edit()
            .putLong("score", score)
            .putLong("power", clickPower)
            .putLong("cost", upgradeCost)
            .apply()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF0B0B2B), Color(0xFF1B1B4B), Color(0xFF2B1B5B))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "⭐ Очки: $score",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "+$clickPower за клик",
                color = Color(0xFF9FE8FF),
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Планета
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(Color(0xFF7B5CFF), Color(0xFF3A1F9E), Color(0xFF1A0F4E))
                        )
                    )
                    .clickable {
                        score += clickPower
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(text = "🪐", fontSize = 80.sp)
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = {
                    if (score >= upgradeCost) {
                        score -= upgradeCost
                        clickPower += 1
                        upgradeCost = (upgradeCost * 1.5).toLong()
                    }
                },
                enabled = score >= upgradeCost,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7B5CFF),
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFF3A3A5A),
                    disabledContentColor = Color(0xFF8A8AA0)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = if (score >= upgradeCost) "⚡ Апгрейд +1 за $upgradeCost"
                    else "⚡ Нужно $upgradeCost очков",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
