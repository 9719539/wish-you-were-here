package com.example.wishyouwerehere.models

import android.os.Parcel
import android.os.Parcelable

// location data class to hold all data required for a location
data class Location(
    val name: String,
    val cityStateCountry: String,
    val lastVisitDate: String,
    val rating: Float,
    val imageResId: Int // Reference to the image resource ID
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readFloat() ?: 0.0f,
        parcel.readInt()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeString(cityStateCountry)
        parcel.writeString(lastVisitDate)
        parcel.writeFloat(rating)
        parcel.writeInt(imageResId)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Location> {
        override fun createFromParcel(parcel: Parcel): Location {
            return Location(parcel)
        }

        override fun newArray(size: Int): Array<Location?> {
            return arrayOfNulls(size)
        }
    }
}
