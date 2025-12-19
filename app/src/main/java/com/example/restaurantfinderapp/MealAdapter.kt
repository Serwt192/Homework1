package com.example.restaurantfinderapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

// 繼承 RecyclerView.Adapter，並接受一個 Meal 列表作為主要數據源
class MealAdapter(private val meals: List<Meal>) :
    RecyclerView.Adapter<MealAdapter.MealViewHolder>() {

    // 內部類別：ViewHolder，負責保存單一列表項目的 UI 參照 (對應 item_meal.xml)
    class MealViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        // 綁定 item_meal.xml 中定義的兩個 TextView
        val nameTextView: TextView = view.findViewById(R.id.tv_meal_name)
        val priceTextView: TextView = view.findViewById(R.id.tv_meal_price)
    }

    // 步驟 1: 創建新的 View Holder (載入 item_meal.xml 佈局)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_meal, parent, false)
        return MealViewHolder(view)
    }

    // 步驟 2: 綁定數據到 View Holder (設置內容)
    override fun onBindViewHolder(holder: MealViewHolder, position: Int) {
        val meal = meals[position] // 根據位置獲取 Meal 物件

        // 將 Meal 數據設置到 UI 元素上
        holder.nameTextView.text = meal.name
        holder.priceTextView.text = String.format(
            Locale.getDefault(),
            "價格：NT$%d",
            meal.price
        )
    }

    // 步驟 3: 返回列表項目的總數
    override fun getItemCount() = meals.size
}