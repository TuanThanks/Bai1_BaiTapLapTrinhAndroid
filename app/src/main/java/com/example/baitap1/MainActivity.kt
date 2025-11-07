package com.example.baitap1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardActions.Companion
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.baitap1.ui.theme.BaiTap1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        hideSystemBars()

        setContent {
            BaiTap1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // DÙNG LazyColumn ĐỂ CUỘN MƯỢT
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(24.dp), // Khoảng cách giữa các phần
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // PHẦN 1: Avatar Tuấn
                        item {
                            AvatarTuanScreen()
                        }

                        // PHẦN 2: Nhập số chẵn/lẻ
                        item {
                            NumberInputScreen()
                        }

                        // PHẦN 3: Đảo chuỗi
                        item {
                            StringReverseScreen()
                        }
                    }
                }
            }
        }
    }

    private fun hideSystemBars() {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowCompat.getInsetsController(window, window.decorView)
        controller?.let {
            it.hide(WindowInsetsCompat.Type.systemBars())
            it.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
    }
}

@Composable
fun AvatarTuanScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // ẢNH TUẤN
        Image(
            painter = painterResource(id = R.drawable.tuan),
            contentDescription = "Ảnh Trần Trọng Tuấn",
            modifier = Modifier
                .size(180.dp)
                .clip(CircleShape)
                .border(5.dp, Color.White, CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(24.dp))

        // THÔNG TIN
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Trần Trọng Tuấn",
                textAlign = TextAlign.Center
            )
            Text(
                text = "Sinh viên trường Đại Học Sư Phạm Kỹ Thuật",
                textAlign = TextAlign.Center
            )
        }
    }
}
@Composable
fun NumberInputScreen(modifier: Modifier = Modifier) {
    var inputText by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Tiêu đề
        Text(
            text = "Nhập các số (cách nhau bằng dấu phẩy)",
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Ô nhập liệu
        OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("VD: 1, 3, 5, 7, 2, 4") },
            placeholder = { Text("Nhập số ở đây...") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = false,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Nút xử lý
        Button(
            onClick = {
                processInputAndLog(inputText, context)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = inputText.isNotBlank()
        ) {
            Text("Xử lý số chẵn/lẻ")
        }
    }
}

@Composable
fun StringReverseScreen(modifier: Modifier = Modifier) {
    var inputText by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Tiêu đề
        Text(
            text = "Nhập chuỗi để đảo ngược + in hoa",
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Ô nhập liệu
        OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("Nhập chuỗi ở đây") },
            placeholder = { Text("VD: I LOVE YOU") },
            singleLine = false,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Nút xử lý
        Button(
            onClick = {
                if (inputText.trim().isEmpty()) {
                    Toast.makeText(context, "Vui lòng nhập chuỗi!", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                val reversed = reverseAndUpperCase(inputText)
                resultText = reversed

                // In ra Toast
                Toast.makeText(context, reversed, Toast.LENGTH_LONG).show()
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = inputText.isNotBlank()
        ) {
            Text("Đảo ngược & In hoa")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Kết quả hiển thị trên màn hình
        if (resultText.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Kết quả:", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = resultText,
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color(0xFF1976D2),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

/**
 * Đảo ngược chuỗi và chuyển thành in hoa
 * @param input Chuỗi người dùng nhập
 * @return Chuỗi đã xử lý
 */
fun reverseAndUpperCase(input: String): String {
    return input
        .trim()                     // Xóa khoảng trắng đầu/cuối
        .uppercase()                // Chuyển thành in hoa
        .split(" ")                 // Tách thành mảng từ
        .reversed()                 // Đảo ngược thứ tự từ
        .joinToString(" ")          // Ghép lại bằng dấu cách
}