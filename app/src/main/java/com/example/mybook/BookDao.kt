package com.example.mybook

import androidx.annotation.RequiresPermission
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface BookDao {
    @Insert
    fun insert(book:Book):Long

    @Update
    fun update(book:Book)

    @Delete
    fun delete(book:Book)

    @Query("SELECT * FROM books WHERE id =:id")
    fun getBookById(id:Int):Book

    @Query("SELECT * FROM books")
    fun getAllBooks():List<Book>
}


















