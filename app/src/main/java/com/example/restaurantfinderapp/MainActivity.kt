package com.example.restaurantfinderapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone // 引入 TimeZone

class MainActivity : AppCompatActivity() {

    // ----------------------------------------------------
    // 新增: 定義台灣時區
    private val TAIWAN_TIME_ZONE = TimeZone.getTimeZone("Asia/Taipei")
    // ----------------------------------------------------

    private lateinit var tvMealPeriod: TextView
    private lateinit var tvCurrentTime: TextView
    private lateinit var spinnerPeriod: Spinner
    private lateinit var btnViewMenu: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 綁定 UI 元素
        tvMealPeriod = findViewById(R.id.tv_meal_period)
        tvCurrentTime = findViewById(R.id.tv_current_time)
        spinnerPeriod = findViewById(R.id.spinner_period_select)
        btnViewMenu = findViewById(R.id.btn_view_menu)

        // 1. 實現時段判斷與顯示
        displayCurrentTimeAndPeriod()

        // 2. 實作手動選擇時段 (Spinner)
        setupPeriodSpinner()

        // 3. 設置按鈕事件
        btnViewMenu.setOnClickListener {

            val selectedItem = spinnerPeriod.selectedItem?.toString()
            val finalPeriod = when (selectedItem) {
                "自動判斷" -> getCurrentMealPeriod()
                "早餐" -> "Breakfast"
                "午餐" -> "Lunch"
                "晚餐" -> "Dinner"
                else -> getCurrentMealPeriod()
            }

            // 跳轉到 MenuActivity
            val intent = Intent(this, MenuActivity::class.java)
            intent.putExtra("MEAL_PERIOD", finalPeriod)
            startActivity(intent)
        }
    }

    // --- 修正後的時段判斷核心邏輯 (強制台灣時區) ---

    private fun getCurrentMealPeriod(): String {
        // 使用明確定義的台灣時區
        val calendar = Calendar.getInstance(TAIWAN_TIME_ZONE)
        val hour = calendar.get(Calendar.HOUR_OF_DAY)

        // 時段定義: 早餐(6-10), 午餐(11-14), 晚餐(17-21)
        return when (hour) {
            in 6..10 -> "Breakfast"
            in 11..14 -> "Lunch"
            in 17..21 -> "Dinner"
            else -> "Default"
        }
    }

    private fun displayCurrentTimeAndPeriod() {
        // 使用明確定義的台灣時區
        val calendar = Calendar.getInstance(TAIWAN_TIME_ZONE)
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        val currentTime = String.format(Locale.getDefault(), "%02d:%02d", hour, minute)
        tvCurrentTime.text = "目前手機時間: $currentTime"

        val period = getCurrentMealPeriod()
        val periodText = when(period) {
            "Breakfast" -> "早餐"
            "Lunch" -> "午餐"
            "Dinner" -> "晚餐"
            else -> "非用餐時段"
        }
        tvMealPeriod.text = "目前時段: $periodText"
    }

    private fun setupPeriodSpinner() {
        val periods = arrayOf("自動判斷", "早餐", "午餐", "晚餐")
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            periods
        )
        spinnerPeriod.adapter = adapter
    }
}