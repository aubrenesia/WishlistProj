package com.example.wishlistapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    // These are the views from activity_main.xml
    private lateinit var editTextName: EditText
    private lateinit var editTextPrice: EditText
    private lateinit var editTextUrl: EditText
    private lateinit var buttonAdd: Button
    private lateinit var recyclerViewWishlist: RecyclerView

    // This is the actual list that stores all of our wishlist items.
    // Since it's a MutableList, we can add and remove things from it.
    private val wishlistItems = mutableListOf<WishlistItem>()

    // The adapter connects our wishlistItems list to the RecyclerView on screen.
    private lateinit var wishlistAdapter: WishlistAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hook up the views by their IDs from the XML layout
        editTextName = findViewById(R.id.editTextName)
        editTextPrice = findViewById(R.id.editTextPrice)
        editTextUrl = findViewById(R.id.editTextUrl)
        buttonAdd = findViewById(R.id.buttonAdd)
        recyclerViewWishlist = findViewById(R.id.recyclerViewWishlist)

        setupRecyclerView()

        // When the Add button is clicked, grab the text from the boxes
        // and add a new item to the list.
        buttonAdd.setOnClickListener {
            addItemToWishlist()
        }
    }

    private fun setupRecyclerView() {
        // Create the adapter and tell it what to do when an item is long pressed
        wishlistAdapter = WishlistAdapter(wishlistItems) { positionThatWasPressed ->
            showDeleteConfirmation(positionThatWasPressed)
        }

        recyclerViewWishlist.adapter = wishlistAdapter

        // LinearLayoutManager just means the list is a normal vertical scrolling list.
        // This is what makes the list scrollable once it goes past the edge of the screen.
        recyclerViewWishlist.layoutManager = LinearLayoutManager(this)
    }

    private fun addItemToWishlist() {
        // Grab whatever the user typed and remove extra spaces
        val name = editTextName.text.toString().trim()
        val price = editTextPrice.text.toString().trim()
        val url = editTextUrl.text.toString().trim()

        // Simple check so we don't add totally empty items
        if (name.isEmpty() || price.isEmpty()) {
            Toast.makeText(this, R.string.empty_fields_message, Toast.LENGTH_SHORT).show()
            return
        }

        // Make a new WishlistItem and add it to our list
        val newItem = WishlistItem(name, price, url)
        wishlistItems.add(newItem)

        // Tell the adapter a new item was added so it can update the screen
        wishlistAdapter.notifyItemInserted(wishlistItems.size - 1)

        // Scroll down so the user can see the item they just added
        recyclerViewWishlist.scrollToPosition(wishlistItems.size - 1)

        // Clear the input boxes so it's ready for the next item
        editTextName.setText("")
        editTextPrice.setText("")
        editTextUrl.setText("")
    }

    private fun showDeleteConfirmation(position: Int) {
        // Make sure the position is still valid before we try to delete it
        if (position < 0 || position >= wishlistItems.size) {
            return
        }

        val itemToDelete = wishlistItems[position]

        // Ask the user if they're sure before deleting, so they don't
        // accidentally lose an item from a long press
        AlertDialog.Builder(this)
            .setTitle("Delete item?")
            .setMessage("Remove \"" + itemToDelete.name + "\" from your wishlist?")
            .setPositiveButton("Delete") { dialog, which ->
                wishlistItems.removeAt(position)
                wishlistAdapter.notifyItemRemoved(position)
                Toast.makeText(this, R.string.item_deleted_message, Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
