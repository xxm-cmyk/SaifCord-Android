package com.saifcord.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection

private val Bg = Color(0xFF1E1F22)
private val Panel = Color(0xFF2B2D31)
private val Raised = Color(0xFF383A40)
private val Blue = Color(0xFF5865F2)
private val Txt = Color(0xFFF2F3F5)
private val Muted = Color(0xFFB5BAC1)
private val Green = Color(0xFF23A559)

private enum class Tab(val label: String, val icon: String) {
    CHAT("الدردشة", "▤"), DMS("الرسائل", "✉"), FRIENDS("الأصدقاء", "♙"),
    PLUGINS("الإضافات", "✣"), SETTINGS("الإعدادات", "⚙")
}
private data class ChatMessage(val author: String, val body: String, val time: String, val mine: Boolean = false)
private val servers = listOf("مجتمع SaifCord", "الألعاب", "المطورون")
private val channels = listOf("عام", "الإعلانات", "الدعم", "مشاركة المشاريع")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(30, 31, 34)
        window.navigationBarColor = android.graphics.Color.rgb(30, 31, 34)
        window.setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(primary = Blue, background = Bg, surface = Panel)) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) { SaifCordApp() }
            }
        }
    }
}

@Composable
private fun SaifCordApp() {
    var tab by remember { mutableStateOf(Tab.CHAT) }
    var server by remember { mutableStateOf(servers.first()) }
    var channel by remember { mutableStateOf("عام") }
    var draft by remember { mutableStateOf("") }
    var friendName by remember { mutableStateOf("") }
    var onlineOnly by remember { mutableStateOf(false) }
    var compact by remember { mutableStateOf(false) }
    val messages = remember {
        mutableStateListOf(
            ChatMessage("SaifCord", "مرحبًا بك في مساحة SaifCord التجريبية 👋", "10:20 ص"),
            ChatMessage("مطور", "هنا نجرب شكل القنوات والرسائل قبل ربط الخدمات.", "10:22 ص"),
            ChatMessage("عضو", "واجهة الجوال تحتاج تكون بسيطة وسريعة.", "10:24 ص"),
            ChatMessage("أنت", "متفقين، نبدأ بالأساسيات أولًا.", "10:25 ص", true)
        )
    }
    Surface(Modifier.fillMaxSize(), color = Bg) {
        Column(Modifier.fillMaxSize()) {
            Header()
            Row(Modifier.fillMaxWidth().background(Color(0xFF332B1D)).padding(9.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("ⓘ  معاينة محلية: السيرفرات والرسائل تجريبية وليست متصلة بديسكورد.", color = Color(0xFFE7C98A), fontSize = 10.sp)
            }
            Box(Modifier.weight(1f)) {
                when (tab) {
                    Tab.CHAT -> ChatScreen(server, channel, { server = it }, { channel = it }, messages, draft, { draft = it }) {
                        val text = draft.trim()
                        if (text.isNotEmpty()) {
                            messages.add(ChatMessage("أنت", text, "الآن", true))
                            draft = ""
                        }
                    }
                    Tab.DMS -> DirectMessages()
                    Tab.FRIENDS -> Friends(friendName, { friendName = it }) { friendName = "" }
                    Tab.PLUGINS -> Plugins()
                    Tab.SETTINGS -> Settings(onlineOnly, { onlineOnly = it }, compact, { compact = it })
                }
            }
            BottomBar(tab) { tab = it }
        }
    }
}

@Composable
private fun Header() {
    Row(
        Modifier.fillMaxWidth().background(Panel).statusBarsPadding().padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(40.dp).background(Blue, RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
            Text("SC", color = Color.White, fontWeight = FontWeight.Black, fontSize = 14.sp)
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text("SaifCord", color = Txt, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("عميل Android مستقل", color = Muted, fontSize = 10.sp)
        }
        Text("PREVIEW", color = Color(0xFFF0B232), fontSize = 9.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.background(Color(0xFF3B3022), CircleShape).padding(horizontal = 9.dp, vertical = 5.dp))
    }
}

@Composable
private fun ChatScreen(
    server: String, channel: String, onServer: (String) -> Unit, onChannel: (String) -> Unit,
    messages: List<ChatMessage>, draft: String, onDraft: (String) -> Unit, onSend: () -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxWidth().background(Panel).padding(vertical = 9.dp)) {
            Text("السيرفرات", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 13.dp))
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 9.dp, vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                servers.forEach { name ->
                    Text(name, color = Color.White, fontSize = 11.sp, fontWeight = if (server == name) FontWeight.Bold else FontWeight.Normal,
                        modifier = Modifier.background(if (server == name) Blue else Raised, RoundedCornerShape(9.dp)).clickable { onServer(name) }.padding(horizontal = 11.dp, vertical = 8.dp))
                }
            }
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 9.dp), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                channels.forEach { name ->
                    Text("# $name", color = if (channel == name) Color.White else Muted, fontSize = 10.sp,
                        modifier = Modifier.background(if (channel == name) Color(0xFF454875) else Color.Transparent, RoundedCornerShape(8.dp))
                            .clickable { onChannel(name) }.padding(horizontal = 9.dp, vertical = 7.dp))
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 15.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("# $channel", color = Txt, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Text(server, color = Muted, fontSize = 10.sp)
            }
            Text("● محلي", color = Green, fontSize = 10.sp)
        }
        Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 13.dp), verticalArrangement = Arrangement.spacedBy(11.dp)) {
            messages.forEach { Message(it) }
            Spacer(Modifier.height(2.dp))
        }
        Row(Modifier.fillMaxWidth().background(Panel).navigationBarsPadding().padding(9.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
            OutlinedTextField(
                value = draft, onValueChange = onDraft, modifier = Modifier.weight(1f),
                placeholder = { Text("اكتب رسالة تجريبية...", fontSize = 12.sp) }, maxLines = 4,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Txt, unfocusedTextColor = Txt,
                    focusedContainerColor = Raised, unfocusedContainerColor = Raised,
                    focusedBorderColor = Blue, unfocusedBorderColor = Color.Transparent,
                    cursorColor = Blue
                )
            )
            Button(onClick = onSend, enabled = draft.isNotBlank(), modifier = Modifier.height(52.dp),
                shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = Blue)) { Text("إرسال", fontSize = 11.sp) }
        }
    }
}

@Composable
private fun Message(message: ChatMessage) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (message.mine) Arrangement.Start else Arrangement.End) {
        Column(Modifier.fillMaxWidth(.88f).background(if (message.mine) Color(0xFF34395E) else Panel, RoundedCornerShape(12.dp)).padding(11.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(message.author, color = if (message.mine) Color(0xFFB9C0FF) else Txt, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(8.dp))
                Text(message.time, color = Muted, fontSize = 9.sp)
            }
            Text(message.body, color = Txt, fontSize = 13.sp, lineHeight = 19.sp)
        }
    }
}

@Composable
private fun DirectMessages() {
    val people = listOf("نواف" to "آخر رسالة: كيف وضع المشروع؟", "مطور" to "أرسلت لك ملف التصميم", "صديقك" to "نشوفك بعدين", "SaifCord Team" to "تم تحديث نسخة المعاينة")
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(11.dp)) {
        Text("الرسائل الخاصة", color = Txt, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text("محادثات تجريبية لعرض شكل القائمة.", color = Muted, fontSize = 12.sp)
        people.forEachIndexed { index, person ->
            Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Avatar(person.first.first(), if (index == 0) Blue else Raised)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(person.first, color = Txt, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text(person.second, color = Muted, fontSize = 10.sp)
                }
                Text(if (index % 2 == 0) "متصل" else "غير متصل", color = if (index % 2 == 0) Green else Muted, fontSize = 9.sp)
            }
        }
    }
}

@Composable
private fun Friends(value: String, onValue: (String) -> Unit, onAdd: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(11.dp)) {
        Text("الأصدقاء", color = Txt, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text("قائمة محلية تجريبية.", color = Muted, fontSize = 12.sp)
        Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).padding(13.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("إضافة صديق", color = Txt, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(value, onValue, Modifier.fillMaxWidth(), singleLine = true, placeholder = { Text("اسم المستخدم") })
            Button(onClick = onAdd, enabled = value.isNotBlank(), modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Blue)) { Text("إرسال طلب تجريبي") }
        }
        listOf("نواف", "مطور", "مصمم", "SaifCord Team").forEachIndexed { i, name ->
            Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(11.dp)).padding(11.dp), verticalAlignment = Alignment.CenterVertically) {
                Avatar(name.first(), Raised); Spacer(Modifier.width(10.dp))
                Text(name, color = Txt, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Text(if (i % 2 == 0) "متصل" else "غير متصل", color = if (i % 2 == 0) Green else Muted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
private fun Plugins() {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("إضافات SaifCord", color = Txt, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text("نظام إضافات Android مستقل عن إضافات Windows.", color = Muted, fontSize = 12.sp)
        Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).padding(15.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text("Android Plugin API", color = Txt, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            Text("API 1 · المحرك الأساسي", color = Color(0xFFB9C0FF), fontSize = 11.sp)
            Text("سيتم عرض الإضافات هنا بعد تجهيز حزم موثوقة والتحقق من التوقيع والصلاحيات.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        }
        EmptyState("✣", "ما فيه إضافات متاحة", "هذه مساحة الإضافات في نسخة المعاينة.")
    }
}

@Composable
private fun Settings(online: Boolean, onOnline: (Boolean) -> Unit, compact: Boolean, onCompact: (Boolean) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("الإعدادات", color = Txt, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ToggleRow("إظهار المتصلين فقط", "تفضيل عرض الأصدقاء المتصلين", online, onOnline)
            Divider(color = Raised)
            ToggleRow("الوضع المضغوط", "تقليل المسافات في القوائم", compact, onCompact)
            Divider(color = Raised)
            ValueRow("اللغة", "العربية")
            ValueRow("اتجاه الواجهة", "من اليمين إلى اليسار")
            ValueRow("الإصدار", "0.2.0 · Preview")
            ValueRow("الترخيص", "GPL-3.0-or-later")
        }
        Text("SaifCord مشروع مستقل وغير تابع أو معتمد من Discord Inc.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun ToggleRow(title: String, subtitle: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, color = Txt, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
        Switch(checked, onChange)
    }
}
@Composable
private fun ValueRow(label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = Muted, fontSize = 12.sp, modifier = Modifier.weight(1f))
        Text(value, color = Txt, fontSize = 11.sp)
    }
}
@Composable
private fun Avatar(letter: Char, color: Color) {
    Box(Modifier.size(40.dp).background(color, CircleShape), contentAlignment = Alignment.Center) {
        Text(letter.toString(), color = Color.White, fontWeight = FontWeight.Bold)
    }
}
@Composable
private fun EmptyState(icon: String, title: String, description: String) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Text(icon, color = Color(0xFFB9C0FF), fontSize = 27.sp)
        Text(title, color = Txt, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Text(description, color = Muted, fontSize = 11.sp, textAlign = TextAlign.Center)
    }
}
@Composable
private fun BottomBar(selected: Tab, onSelect: (Tab) -> Unit) {
    Row(Modifier.fillMaxWidth().background(Panel).navigationBarsPadding().padding(horizontal = 5.dp, vertical = 7.dp), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
        Tab.entries.forEach { item ->
            val active = selected == item
            Column(Modifier.weight(1f).background(if (active) Color(0xFF393C65) else Color.Transparent, RoundedCornerShape(9.dp))
                .clickable { onSelect(item) }.padding(vertical = 8.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(item.icon, color = if (active) Color.White else Muted, fontSize = 17.sp)
                Text(item.label, color = if (active) Color.White else Muted, fontSize = 9.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal)
            }
        }
    }
}
