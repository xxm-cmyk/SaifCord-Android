package com.saifcord.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection

private val Navy = Color(0xFF080D18)
private val Panel = Color(0xFF111A2B)
private val PanelSelected = Color(0xFF142744)
private val Blue = Color(0xFF3987FF)
private val Muted = Color(0xFF9AAAC2)
private val White = Color(0xFFF4F7FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 13, 24)
        window.navigationBarColor = android.graphics.Color.rgb(8, 13, 24)

        setContent {
            SaifCordTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    SaifCordHome()
                }
            }
        }
    }
}

@Composable
private fun SaifCordTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Blue,
            background = Navy,
            surface = Panel,
            onPrimary = White,
            onBackground = White,
            onSurface = White
        ),
        content = content
    )
}

private enum class InstallMode {
    REPLACE,
    SEPARATE
}

@Composable
private fun SaifCordHome() {
    var selectedMode by remember { mutableStateOf(InstallMode.REPLACE) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Navy
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Blue, RoundedCornerShape(15.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "SC",
                        color = White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                Column {
                    Text(
                        text = "SaifCord",
                        color = White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "ANDROID",
                        color = Muted,
                        fontSize = 10.sp,
                        letterSpacing = 2.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(42.dp))

            Text(
                text = "نسختك، بطريقتك.",
                color = White,
                fontSize = 29.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(9.dp))
            Text(
                text = "اختر طريقة تثبيت SaifCord على جهازك.",
                color = Muted,
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            InstallOption(
                title = "استبدال Discord",
                description = "تثبيت SaifCord كنسخة بديلة عن تطبيق Discord الأصلي.",
                selected = selectedMode == InstallMode.REPLACE,
                onClick = { selectedMode = InstallMode.REPLACE }
            )

            Spacer(modifier = Modifier.height(14.dp))

            InstallOption(
                title = "تثبيت بجانب Discord",
                description = "الاحتفاظ بالتطبيق الأصلي وتثبيت SaifCord كتطبيق مستقل.",
                selected = selectedMode == InstallMode.SEPARATE,
                onClick = { selectedMode = InstallMode.SEPARATE }
            )

            Spacer(modifier = Modifier.weight(1f))

            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(17.dp)) {
                    Text(
                        text = "مرحلة التأسيس",
                        color = Blue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(7.dp))
                    Text(
                        text = "واجهة الاختيار جاهزة كبداية. نظام تجهيز APK والتثبيت والتحديثات سيُضاف في مراحل التطوير التالية.",
                        color = Muted,
                        fontSize = 13.sp,
                        lineHeight = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },
                enabled = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    disabledContainerColor = Color(0xFF26364D),
                    disabledContentColor = Muted
                )
            ) {
                Text(
                    text = "سيُتاح التثبيت لاحقًا",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "SaifCord Android  •  0.1.0",
                color = Color(0xFF65748B),
                fontSize = 11.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun InstallOption(
    title: String,
    description: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val background = if (selected) PanelSelected else Panel
    val outline = if (selected) Blue else Color(0xFF202C40)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, outline, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = background)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(7.dp))
                Text(
                    text = description,
                    color = Muted,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }

            Spacer(modifier = Modifier.size(12.dp))
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .border(
                        width = if (selected) 6.dp else 1.dp,
                        color = if (selected) Blue else Muted,
                        shape = RoundedCornerShape(50)
                    )
            )
        }
    }
}
