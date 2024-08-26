package com.projects.recipeapp.ui.recipe.favourite

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.projects.recipeapp.R
import com.projects.recipeapp.data.source.local.MealDB

class FavouriteRecyclerviewAdapter(private var mList: List<MealDB>) :
    RecyclerView.Adapter<FavouriteRecyclerviewAdapter.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.fav_meal_item, parent, false)
        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val itemsViewModel = mList[position]
        holder.favouriteMeal.text = itemsViewModel.strMeal
        val imageUrl = itemsViewModel.strMealThumb
        val requestOptions = RequestOptions()
            .placeholder(R.drawable.placeholder_image)
            .error(R.drawable.error_image)

        if (!imageUrl.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load(imageUrl as String)
                .apply(requestOptions)
                .into(holder.imageFavouriteMeal)
        } else {
            holder.imageFavouriteMeal.setImageResource(R.drawable.placeholder_image)
        }

    }

    override fun getItemCount(): Int {
        return mList.size
    }

    fun updateList(newList: List<MealDB>) {
        mList = newList
        notifyDataSetChanged()
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageFavouriteMeal: ImageView = itemView.findViewById(R.id.img_fav_meal)
        val favouriteMeal: TextView = itemView.findViewById(R.id.favourite_meal_textview)

    }

}
