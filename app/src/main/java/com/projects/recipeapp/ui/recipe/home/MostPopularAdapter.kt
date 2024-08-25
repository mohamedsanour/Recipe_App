package com.projects.recipeapp.ui.recipe.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.projects.android8.myApp.data.source.remote.model.MealsByCategory
import com.projects.android8.myApp.data.source.remote.model.MealsByCategoryList
import com.projects.recipeapp.databinding.PopularItemsBinding

class MostPopularAdapter: RecyclerView.Adapter<MostPopularAdapter.PopularMealViewHolder>() {
    private var communicator : Communicator?=null
    private var mealsList = ArrayList<MealsByCategory>()
    fun setMeals(mealsList :MealsByCategoryList){
        this.mealsList = mealsList.meals as ArrayList<MealsByCategory>
        notifyDataSetChanged()
    }
    fun setCommunicator(communicator: Communicator){
        this.communicator=communicator
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PopularMealViewHolder {
        return PopularMealViewHolder(PopularItemsBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun getItemCount(): Int {
        return mealsList.size
    }

    override fun onBindViewHolder(holder: PopularMealViewHolder, position: Int) {
        Glide.with(holder.itemView)
            .load(mealsList[position].strMealThumb)
            .into(holder.binding.imgPopularMealItem)
        holder.itemView.setOnClickListener{
            communicator?.onItemClick(mealsList[position])
        }


    }

    class PopularMealViewHolder(val binding:PopularItemsBinding) : RecyclerView.ViewHolder(binding.root)

    interface Communicator{
        fun onItemClick(meal :MealsByCategory)
    }
}