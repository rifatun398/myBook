package com.example.mybook
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")

data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Int=0,
    val title : String,
    val bookImage : String,
    val author : String,
    val version: String,
    val description : String,

)


















