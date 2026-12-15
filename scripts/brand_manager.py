#!/usr/bin/env python3
from pathlib import Path
from PIL import Image, ImageOps

ROOT = Path(__file__).resolve().parents[1]
MANAGER = ROOT / "upstream" / "valenced-manager"
APP = MANAGER / "app"
LOGO = ROOT / "branding" / "SaifCord.png"

if not MANAGER.joinpath("settings.gradle.kts").is_file():
    raise SystemExit("Pinned Valenced Manager submodule is missing.")
if not LOGO.is_file():
    raise SystemExit("SaifCord logo is missing.")

gradle = APP / "build.gradle.kts"
data = gradle.read_text(encoding="utf-8")
replacements = {
    'applicationId = "app.valenced.manager"': 'applicationId = "app.saifcord.installer"',
    'buildConfigField("String", "MOD_NAME", "\\"Valenced\\"")': 'buildConfigField("String", "MOD_NAME", "\\"SaifCord\\"")',
    'buildConfigField("String", "ORG_LINK", "\\"https://github.com/Valenced\\"")': 'buildConfigField("String", "ORG_LINK", "\\"https://github.com/xxm-cmyk/SaifCord-Android\\"")',
    'buildConfigField("String", "INVITE_LINK", "\\"https://discord.com/invite/dtBTQHYSx4\\"")': 'buildConfigField("String", "INVITE_LINK", "\\"https://github.com/xxm-cmyk/SaifCord-Android\\"")',
    'buildConfigField("String", "MODDED_APP_PACKAGE_NAME", "\\"app.valenced\\"")': 'buildConfigField("String", "MODDED_APP_PACKAGE_NAME", "\\"app.saifcord\\"")',
    'buildConfigField("int", "MODDED_APP_ICON", "0xFF37EBFF")': 'buildConfigField("int", "MODDED_APP_ICON", "0xFF173D73")',
    'buildConfigField("int", "MODDED_APP_ICON_ALPHA", "0xFFFBB33C")': 'buildConfigField("int", "MODDED_APP_ICON_ALPHA", "0xFF0A1426")',
    'buildConfigField("int", "MODDED_APP_ICON_OTHER", "0xFFD3575E")': 'buildConfigField("int", "MODDED_APP_ICON_OTHER", "0xFF315C96")',
}
for old, new in replacements.items():
    if data.count(old) != 1:
        raise SystemExit(f"Expected exactly one Gradle anchor: {old}")
    data = data.replace(old, new)
gradle.write_text(data, encoding="utf-8")

strings = APP / "src/main/res/values/strings.xml"
text = strings.read_text(encoding="utf-8")
text = text.replace('<string name="app_name" translatable="false">Valenced Manager</string>',
                    '<string name="app_name" translatable="false">SaifCord</string>')
text = text.replace('Downloading Valenced</string>', 'Downloading SaifCord</string>')
text = text.replace('Customize your Valenced installation</string>', 'Customize your SaifCord installation</string>')
strings.write_text(text, encoding="utf-8")

home = APP / "src/main/java/app/valenced/manager/ui/screen/home/HomeScreen.kt"
source = home.read_text(encoding="utf-8")
source = source.replace("import androidx.compose.material3.ElevatedCard\n",
                        "import androidx.compose.material3.ElevatedCard\nimport androidx.compose.material3.FilledTonalButton\n")
source = source.replace("import androidx.compose.foundation.basicMarquee\n",
                        "import androidx.compose.foundation.Image\nimport androidx.compose.foundation.basicMarquee\n")
source = source.replace("import androidx.compose.ui.res.stringResource\n",
                        "import androidx.compose.ui.res.painterResource\nimport androidx.compose.ui.res.stringResource\n")
source = source.replace("import app.valenced.manager.ui.widgets.AppIcon\n", "")
old_logo = """                AppIcon(
                    customIcon = prefs.patchIcon,
                    releaseChannel = targetVersion?.type,
                    modifier = Modifier.size(60.dp)
                )"""
new_logo = """                Image(
                    painter = painterResource(R.drawable.saifcord_logo),
                    contentDescription = "SaifCord",
                    modifier = Modifier.size(84.dp)
                )"""
if source.count(old_logo) != 1:
    raise SystemExit("Could not find the expected home-screen logo slot.")
source = source.replace(old_logo, new_logo)

start = source.find("                Button(\n                    onClick = {")
end_marker = "\n\n                AnimatedVisibility(visible = viewModel.installManager.current != null)"
end = source.find(end_marker, start)
if start < 0 or end < 0:
    raise SystemExit("Could not find the original install button block.")
buttons = """                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = {
                            prefs.packageName = "app.saifcord"
                            prefs.appName = "SaifCord"
                            viewModel.installManager.getInstalled()
                            navigator.navigate(InstallerScreen(targetVersion!!))
                        },
                        enabled = targetVersion != null && (prefs.allowDowngrade || targetVersion >= (currentVersion ?: Constants.DUMMY_VERSION)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("تثبيت SaifCord بجانب Discord")
                    }

                    FilledTonalButton(
                        onClick = {
                            prefs.packageName = "com.discord"
                            prefs.appName = "SaifCord"
                            viewModel.installManager.getInstalled()
                            navigator.navigate(InstallerScreen(targetVersion!!))
                        },
                        enabled = targetVersion != null && (prefs.allowDowngrade || targetVersion >= (currentVersion ?: Constants.DUMMY_VERSION)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("استبدال Discord الأصلي")
                    }

                    Text(
                        text = "خيار الاستبدال يتطلب إزالة Discord الأصلي أولاً، وقد يؤدي ذلك إلى فقدان بياناته المحلية.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center
                    )
                }"""
source = source[:start] + buttons + source[end:]
home.write_text(source, encoding="utf-8")

res = APP / "src/main/res"
(res / "drawable-nodpi").mkdir(parents=True, exist_ok=True)
logo_img = Image.open(LOGO).convert("RGBA")
logo_img.save(res / "drawable-nodpi" / "saifcord_logo.png")
adaptive = Image.new("RGBA", (432, 432), (0, 0, 0, 0))
mark = ImageOps.contain(logo_img, (340, 340), Image.Resampling.LANCZOS)
adaptive.alpha_composite(mark, ((432 - mark.width)//2, (432 - mark.height)//2))
adaptive.save(res / "drawable-nodpi" / "saifcord_launcher_foreground.png")

colors = res / "values/colors.xml"
cdata = colors.read_text(encoding="utf-8")
if '<color name="saifcord_launcher_background">' not in cdata:
    cdata = cdata.replace("</resources>", '    <color name="saifcord_launcher_background">#0A1426</color>\n</resources>')
colors.write_text(cdata, encoding="utf-8")
adaptive_xml = """<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@color/saifcord_launcher_background"/>
    <foreground android:drawable="@drawable/saifcord_launcher_foreground"/>
    <monochrome android:drawable="@drawable/saifcord_launcher_foreground"/>
</adaptive-icon>
"""
mipmap = res / "mipmap-anydpi-v26"
mipmap.mkdir(parents=True, exist_ok=True)
(mipmap / "ic_launcher.xml").write_text(adaptive_xml, encoding="utf-8")
(mipmap / "ic_launcher_round.xml").write_text(adaptive_xml, encoding="utf-8")
for density, size in {"mdpi":48, "hdpi":72, "xhdpi":96, "xxhdpi":144, "xxxhdpi":192}.items():
    folder = res / f"mipmap-{density}"
    folder.mkdir(parents=True, exist_ok=True)
    canvas = Image.new("RGBA", (size, size), (10, 20, 38, 255))
    icon = ImageOps.contain(logo_img, (int(size * .76), int(size * .76)), Image.Resampling.LANCZOS)
    canvas.alpha_composite(icon, ((size-icon.width)//2, (size-icon.height)//2))
    canvas.save(folder / "ic_launcher.png")
    canvas.save(folder / "ic_launcher_round.png")

print("SaifCord branding applied.")
