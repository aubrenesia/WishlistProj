package com.example.wishlistapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// This adapter's job is to take our list of WishlistItem objects
// and turn each one into a row (view) that shows up on the screen.
// I followed the basic RecyclerView pattern from the Android docs / CodePath guide.
class WishlistAdapter(
    private val wishlistItems: MutableList<WishlistItem>,
    private val onItemLongClicked: (Int) -> Unit
) : RecyclerView.Adapter<WishlistAdapter.WishlistViewHolder>() {

    // The ViewHolder just holds onto references to the views in one row,
    // so we don't have to call findViewById over and over again (slow).
    class WishlistViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameText: TextView = itemView.findViewById(R.id.textViewName)
        val priceText: TextView = itemView.findViewById(R.id.textViewPrice)
        val urlText: TextView = itemView.findViewById(R.id.textViewUrl)
    }

    // This runs when the RecyclerView needs a new empty row to be created.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WishlistViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wishlist, parent, false)
        return WishlistViewHolder(view)
    }

    // This runs when the RecyclerView needs to fill in a row with real data.
    override fun onBindViewHolder(holder: WishlistViewHolder, position: Int) {
        val currentItem = wishlistItems[position]

        holder.nameText.text = currentItem.name
        holder.priceText.text = "$" + currentItem.price
        holder.urlText.text = currentItem.url

        // If the user long presses this row, we tell MainActivity which
        // position was pressed so it can delete that item.
        holder.itemView.setOnLongClickListener {
            onItemLongClicked(holder.adapterPosition)
            true // return true means we "used up" the long click
        }
    }

    // This just tells the RecyclerView how many rows to draw.
    override fun getItemCount(): Int {
        return wishlistItems.size
    }
}
