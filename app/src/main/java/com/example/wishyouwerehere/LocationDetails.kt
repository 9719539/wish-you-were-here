package com.example.wishyouwerehere

import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.wishyouwerehere.models.Location

class LocationDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Get the location object passed from MainActivity
        val location: Location? = intent.getParcelableExtra("location_data")

        location?.let {
            // Set UI components with the location data
            val imageView: ImageView = findViewById(R.id.locationImage)
            val nameTextView: TextView = findViewById(R.id.locationName)
            val cityTextView: TextView = findViewById(R.id.locationCity)
            val dateTextView: TextView = findViewById(R.id.locationDate)
            val ratingBar: RatingBar = findViewById(R.id.locationRating)

            // Set the image and data
            imageView.setImageResource(it.imageResId)
            nameTextView.text = it.name
            cityTextView.text = it.cityStateCountry
            dateTextView.text = it.lastVisitDate
            ratingBar.rating = it.rating
        }
    }
}
