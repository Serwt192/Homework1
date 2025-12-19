package com.example.restaurantfinderapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.IOException

class MenuActivity : AppCompatActivity() {

    private lateinit var rvMealList: RecyclerView
    private lateinit var tvMenuHeader: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 載入新的佈局 activity_menu.xml
        setContentView(R.layout.activity_menu)

        rvMealList = findViewById(R.id.rv_meal_list)
        tvMenuHeader = findViewById(R.id.tv_menu_header)

        // 1. 獲取時段參數
        val currentPeriodKey = intent.getStringExtra("MEAL_PERIOD") ?: "Default"
        val periodChineseName = when(currentPeriodKey) {
            "Breakfast" -> "早餐"
            "Lunch" -> "午餐"
            "Dinner" -> "晚餐"
            else -> "全日"
        }

        tvMenuHeader.text = "正在顯示 ${periodChineseName} 推薦菜單"

        // 2. 讀取數據
        val meals = getAllMealsForPeriod(currentPeriodKey)

        // 3. 設置列表顯示
        if (meals.isNotEmpty()) {
            val adapter = MealAdapter(meals)
            // 設置 RecyclerView 為垂直列表佈局
            rvMealList.layoutManager = LinearLayoutManager(this)
            rvMealList.adapter = adapter
        } else {
            // 如果列表為空，則顯示錯誤提示
            tvMenuHeader.text = "時段: ${periodChineseName}。目前沒有菜單數據。"
        }
    }

    // (onOptionsItemSelected 函式已被移除，因為您不需要程式碼處理返回鍵)

    private fun loadJsonFromAsset(fileName: String): String? {
        return try {
            assets.open(fileName).bufferedReader().use { it.readText() }
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }

    private fun getAllMealsForPeriod(period: String): List<Meal> {
        val jsonString = loadJsonFromAsset("menu_data.json") ?: return emptyList()
        val gson = Gson()
        val type = object : TypeToken<Map<String, List<Meal>>>() {}.type
        val menuMap: Map<String, List<Meal>> = gson.fromJson(jsonString, type)

        return menuMap[period] ?: emptyList()
    }
}