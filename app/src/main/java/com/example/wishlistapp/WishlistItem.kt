package com.example.wishlistapp

// This is a simple data class that holds the info for one wishlist item.
// A data class in Kotlin just means Kotlin automatically writes some
// helper code for us, like toString(), so we don't have to.
data class WishlistItem(
    val name: String,
    val price: String,
    val url: String
)
