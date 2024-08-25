package com.projects.recipeapp.ui.recipe.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.projects.android8.myApp.data.source.remote.model.Category
import com.projects.android8.myApp.data.source.remote.model.CategoryList
import com.projects.recipeapp.databinding.CategoryItemsBinding

class CategoriesAdapter: RecyclerView.Adapter<CategoriesAdapter.CategoryViewHolder>() {
    private var categoriesList = ArrayList<Category>()
    fun setCategoriesList(categoriesList: CategoryList){
        this.categoriesList = categoriesList.categories as ArrayList<Category>
        notifyDataSetChanged()
    }
    inner class CategoryViewHolder(val binding:CategoryItemsBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        return CategoryViewHolder(
            CategoryItemsBinding.inflate(LayoutInflater.from(parent.context))
        )
    }
    override fun getItemCount(): Int {
        return categoriesList.size
    }
    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        Glide.with(holder.itemView)
            .load(categoriesList[position].strCategoryThumb).into(holder.binding.imgCategory)
        holder.binding.tvCategoryName.text = categoriesList[position].strCategory
    }
}