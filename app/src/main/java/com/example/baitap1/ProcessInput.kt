package com.example.baitap1
import android.content.Context
import android.util.Log
import android.widget.Toast

/**
 * Xử lý chuỗi nhập vào và in ra Log.d số chẵn/lẻ
 */
fun processInputAndLog(input: String, context: Context) {
    // Tách chuỗi theo dấu phẩy, loại bỏ khoảng trắng
    val numbers = input
        .split(",")
        .map { it.trim() }
        .mapNotNull { it.toIntOrNull() } // Chỉ lấy số hợp lệ
        .toCollection(ArrayList())

    if (numbers.isEmpty()) {
        Toast.makeText(context, "Vui lòng nhập ít nhất 1 số hợp lệ!", Toast.LENGTH_SHORT).show()
        return
    }

    // Phân loại chẵn/lẻ
    val odd = numbers.filter { it % 2 != 0 }
    val even = numbers.filter { it % 2 == 0 }

    // In ra Log.d
    Log.d("NumberInput", "=== NHẬP VÀO: $input ===")
    Log.d("NumberInput", "Số chẵn (${even.size}): ${even.joinToString(", ")}")
    Log.d("NumberInput", "Số lẻ (${odd.size}): ${odd.joinToString(", ")}")

    // Thông báo thành công
    Toast.makeText(context, "Số chẵn (${even.size}),Số lẻ (${odd.size})", Toast.LENGTH_SHORT).show()
}