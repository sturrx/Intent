package com.example.intent

import android.app.SearchManager
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.intent.ui.theme.IntentTheme
import androidx.core.net.toUri

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val subject = Uri.encode(" 測試信 ")
    val body = Uri.encode(" 子青老師您好： \n\n 我是修習  Android App  課程的學生 ")
    Column(modifier = modifier){
        Text(text = " 這是第一個 Activity 畫面！")
        Button(
            onClick = {
                val intent = Intent(context, DetailActivity::class.java)
                context.startActivity(intent)
            }
        ) {
            Text(" 開啟 DetailActivity")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val intent = Intent().apply {
                    action = Intent.ACTION_VIEW
                    data = "https://www.pu.edu.tw".toUri()
                }
                context.startActivity(intent)
            }
        ) {
            Text(" 開啟 靜宜大學 首頁 ")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val intent = Intent().apply {
                    action = Intent.ACTION_SENDTO
                    data = "mailto:tcyang@gm.pu.edu.tw?subject=$subject&body=$body".toUri()
                }
                try {
                    context.startActivity(intent)
                } catch (_: Exception) {
                    Toast.makeText(context,
                        " 未找到支援的郵件應用程式 ",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        ) {
            Text(" 寄信給 子青老師 ")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val intent = Intent().apply {
                    action = Intent.ACTION_WEB_SEARCH
                    putExtra(SearchManager.QUERY, " 楊子青 ")
                }
                try {
                    context.startActivity(intent)
                } catch (_: Exception) {
                    Toast.makeText(context,
                        " 找不到支援搜尋的應用程式 ",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        ) {
            Text(" 查詢：楊子青 ")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val intent = Intent().apply {
                    action = Intent.ACTION_VIEW
                    data = "geo:24.2267756,120.5771591".toUri()
                }
                try {
                    context.startActivity(intent)
                } catch (_: Exception) {
                    Toast.makeText(context,
                        " 未找到支援地圖的應用程式 ",
                        Toast.LENGTH_SHORT).show()
                }
            }
        ) {
            Text(" 開啟地圖位置 ")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val intent = Intent().apply {
                    action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS
                    data = Uri.fromParts(
                        "package",
                        context.packageName,
                        null
                    )
                }
                context.startActivity(intent)
            }
        ) {
            Text(" 開啟本 App 設定頁 ")
        }
    }
}