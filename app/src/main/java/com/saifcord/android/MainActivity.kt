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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.CompositionLocalProvider
import com.saifcord.android.plugins.runtime.AndroidPluginCatalog
import com.saifcord.android.plugins.runtime.PluginManager

private val DiscordBackground = Color(0xFF313338)
private val DiscordSidebar = Color(0xFF2B2D31)
private val DiscordPanel = Color(0xFF1E1F22)
private val DiscordElevated = Color(0xFF383A40)
private val DiscordBlue = Color(0xFF5865F2)
private val DiscordText = Color(0xFFF2F3F5)
private val DiscordMuted = Color(0xFFB5BAC1)
private val DiscordGreen = Color(0xFF23A559)
private val DiscordLine = Color(0xFF3F4147)

private enum class AppTab(val title: String, val symbol: String) {
    HOME("الرئيسية", "⌂"),
    PLUGINS("الإضافات", "✣"),
    SETTINGS("الإعدادات", "⚙")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(43, 45, 49)
        window.navigationBarColor = android.graphics.Color.rgb(30, 31, 34)
        window.setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)

        setContent {
            SaifCordTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    SaifCordManager()
                }
            }
        }
    }
}

@Composable
private fun SaifCordTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = DiscordBlue,
            background = DiscordBackground,
            surface = DiscordPanel,
            onPrimary = Color.White,
            onBackground = DiscordText,
            onSurface = DiscordText
        ),
        content = content
    )
}

@Composable
private fun SaifCordManager() {
    var selectedTab by remember { mutableStateOf(AppTab.HOME) }
    var notice by remember { mutableStateOf("مدير SaifCord جاهز للتطوير") }
    val context = LocalContext.current
    val pluginManager = remember { PluginManager(context, AndroidPluginCatalog.registry) }
    var pluginRefresh by remember { mutableStateOf(0) }

    Surface(modifier = Modifier.fillMaxSize(), color = DiscordBackground) {
        Column(modifier = Modifier.fillMaxSize()) {
            HeaderBar()

            Box(modifier = Modifier.weight(1f)) {
                when (selectedTab) {
                    AppTab.HOME -> HomeScreen(
                        notice = notice,
                        onOpenPlugins = { selectedTab = AppTab.PLUGINS },
                        onCheckUpdates = {
                            notice = "لم يتم ربط مصدر الإصدارات بعد"
                        },
                        onInstall = {
                            notice = "نظام التثبيت ما زال قيد التطوير"
                        }
                    )
                    AppTab.PLUGINS -> PluginsScreen(pluginManager, pluginRefresh) { pluginRefresh++ }
                    AppTab.SETTINGS -> SettingsScreen()
                }
            }

            BottomNavigation(
                selected = selectedTab,
                onSelect = { selectedTab = it }
            )
        }
    }
}

@Composable
private fun HeaderBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DiscordSidebar)
            .statusBarsPadding()
            .padding(horizontal = 18.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(DiscordBlue, RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("SC", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.width(11.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("SaifCord", color = DiscordText, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text("مدير نسخة Android", color = DiscordMuted, fontSize = 11.sp)
        }
        Box(
            modifier = Modifier
                .background(DiscordElevated, CircleShape)
                .padding(horizontal = 10.dp, vertical = 6.dp)
        ) {
            Text("BETA", color = DiscordText, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        }
    }
}

@Composable
private fun HomeScreen(
    notice: String,
    onOpenPlugins: () -> Unit,
    onCheckUpdates: () -> Unit,
    onInstall: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("مرحبًا بك في SaifCord", color = DiscordText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("كل أدوات نسختك العربية في مكان واحد.", color = DiscordMuted, fontSize = 14.sp)
        }

        StatusCard()

        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
            SectionHeading("إدارة SaifCord", "تحكم في نسخة Android")
            ActionCard(
                symbol = "⬇",
                title = "التثبيت والتحديث",
                description = "تجهيز النسخة ومتابعة تحديثاتها",
                onClick = onInstall
            )
            ActionCard(
                symbol = "✣",
                title = "الإضافات",
                description = "استعراض إضافات SaifCord المتوافقة مع Android",
                onClick = onOpenPlugins
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
            SectionHeading("مركز التحديثات", "ابقَ على اطلاع بالإصدارات")
            Surface(
                color = DiscordPanel,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("آخر إصدار", color = DiscordMuted, fontSize = 12.sp, modifier = Modifier.weight(1f))
                        Text("غير متصل", color = DiscordMuted, fontSize = 11.sp)
                    }
                    Text("لم يتم ربط مستودع الإصدارات بعد", color = DiscordText, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    Text(notice, color = DiscordMuted, fontSize = 12.sp)
                    Button(
                        onClick = onCheckUpdates,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DiscordBlue)
                    ) {
                        Text("التحقق من التحديثات", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Text(
            "SaifCord مشروع مستقل غير تابع لـ Discord.",
            color = Color(0xFF949BA4),
            fontSize = 11.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(top = 3.dp, bottom = 6.dp)
        )
    }
}

@Composable
private fun StatusCard() {
    Surface(
        color = DiscordPanel,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("حالة التطبيق", color = DiscordMuted, fontSize = 12.sp)
                    Text("SaifCord Android", color = DiscordText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                Box(
                    modifier = Modifier
                        .background(Color(0xFF3B3022), CircleShape)
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text("غير مثبت", color = Color(0xFFF0B232), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
            Box(Modifier.fillMaxWidth().height(1.dp).background(DiscordLine))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                InfoPill("الإصدار", "0.1.0", Modifier.weight(1f))
                InfoPill("المنصة", "Android", Modifier.weight(1f))
                InfoPill("اللغة", "العربية", Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun InfoPill(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(DiscordElevated, RoundedCornerShape(9.dp))
            .padding(horizontal = 9.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(label, color = DiscordMuted, fontSize = 10.sp)
        Text(value, color = DiscordText, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun SectionHeading(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(title, color = DiscordText, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = DiscordMuted, fontSize = 11.sp)
    }
}

@Composable
private fun ActionCard(
    symbol: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DiscordPanel, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(Color(0xFF2B2D52), RoundedCornerShape(11.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(symbol, color = Color(0xFFB9C0FF), fontSize = 21.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, color = DiscordText, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(description, color = DiscordMuted, fontSize = 11.sp)
        }
        Text("‹", color = DiscordMuted, fontSize = 25.sp)
    }
}

@Composable
private fun PluginsScreen(pluginManager: PluginManager, refreshKey: Int, onPluginStateChanged: () -> Unit) {
    val plugins = remember(refreshKey) { pluginManager.installedPlugins() }
    var statusMessage by remember { mutableStateOf<String?>(null) }
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("الإضافات", color = DiscordText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("نظام إضافات مستقل مبني خصيصًا لإصدار SaifCord على Android.", color = DiscordMuted, fontSize = 13.sp, lineHeight = 19.sp)
        Surface(color = DiscordPanel, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("محرك الإضافات", color = DiscordText, fontSize = 15.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("API ${PluginManager.HOST_API_VERSION}", color = Color(0xFFB9C0FF), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Text("الإضافات لها واجهة برمجية ومعرّفات وإصدارات وصلاحيات خاصة بها. إضافات Windows غير متوافقة تلقائيًا.", color = DiscordMuted, fontSize = 12.sp, lineHeight = 18.sp)
            }
        }
        SectionHeading("الإضافات المثبتة", "${plugins.size} إضافة مسجلة")
        if (plugins.isEmpty()) {
            Surface(color = DiscordPanel, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    Box(modifier = Modifier.size(48.dp).background(Color(0xFF2B2D52), CircleShape), contentAlignment = Alignment.Center) {
                        Text("✣", color = Color(0xFFB9C0FF), fontSize = 25.sp)
                    }
                    Text("ما فيه إضافات مثبتة", color = DiscordText, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Text("المحرك الأساسي جاهز، لكن ما سجلنا إضافات Android بعد. الإضافة لازم تُبنى باستخدام SaifCord Android Plugin API.", color = DiscordMuted, fontSize = 12.sp, lineHeight = 19.sp, textAlign = TextAlign.Center)
                }
            }
        } else {
            plugins.forEach { plugin ->
                val enabled = pluginManager.isEnabled(plugin.id)
                Surface(color = DiscordPanel, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(plugin.name, color = DiscordText, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Text("${plugin.author} · v${plugin.version}", color = DiscordMuted, fontSize = 10.sp)
                            }
                            Switch(checked = enabled, onCheckedChange = { checked ->
                                statusMessage = pluginManager.setEnabled(plugin.id, checked)
                                onPluginStateChanged()
                            })
                        }
                        Text(plugin.description, color = DiscordMuted, fontSize = 12.sp, lineHeight = 18.sp)
                        Text("المعرّف: ${plugin.id} · يتطلب API ${plugin.minHostApi}", color = Color(0xFF949BA4), fontSize = 10.sp)
                    }
                }
            }
        }
        statusMessage?.let { Text(it, color = Color(0xFFF0B232), fontSize = 11.sp) }
        Text("لأمانك: هذا الإصدار لا يشغّل ملفات APK أو DEX أو سكربتات مجهولة يتم تنزيلها من الإنترنت.", color = Color(0xFFF0B232), fontSize = 11.sp, lineHeight = 17.sp)
    }
}

@Composable
private fun SettingsScreen() {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("الإعدادات", color = DiscordText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Surface(color = DiscordPanel, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SettingRow("اللغة", "العربية")
                Box(Modifier.fillMaxWidth().height(1.dp).background(DiscordLine))
                SettingRow("اتجاه الواجهة", "من اليمين إلى اليسار")
                Box(Modifier.fillMaxWidth().height(1.dp).background(DiscordLine))
                SettingRow("الإصدار", "0.1.0 (Beta)")
                Box(Modifier.fillMaxWidth().height(1.dp).background(DiscordLine))
                SettingRow("الترخيص", "GPL-3.0-or-later")
            }
        }
        Text("SaifCord Android مستقل وغير تابع أو معتمد من Discord Inc.", color = DiscordMuted, fontSize = 11.sp, lineHeight = 17.sp)
    }
}

@Composable
private fun SettingRow(label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = DiscordMuted, fontSize = 13.sp, modifier = Modifier.weight(1f))
        Text(value, color = DiscordText, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun BottomNavigation(selected: AppTab, onSelect: (AppTab) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DiscordSidebar)
            .navigationBarsPadding()
            .padding(horizontal = 12.dp, vertical = 9.dp),
        horizontalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        AppTab.entries.forEach { tab ->
            val active = selected == tab
            Column(
                modifier = Modifier
                    .weight(1f)
                    .background(if (active) Color(0xFF393C65) else Color.Transparent, RoundedCornerShape(10.dp))
                    .clickable { onSelect(tab) }
                    .padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(tab.symbol, color = if (active) Color.White else DiscordMuted, fontSize = 19.sp)
                Text(tab.title, color = if (active) Color.White else DiscordMuted, fontSize = 10.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal)
            }
        }
    }
}
