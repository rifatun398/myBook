package com.example.mybook

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mybook.databinding.BookListBinding
import android.net.Uri
import androidx.core.net.toUri

class BookAdapter(private var list : List<Book>,
                  private var onView:(Book)-> Unit,
                  private var onEdit:(Book)-> Unit,
                  private var onDelete:(Book)->Unit) :
    RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: BookListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookAdapter.ViewHolder {
        val binding = BookListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = list[holder.adapterPosition]
        holder.binding.bookTitle.text=book.title
        holder.binding.bookimg.setImageURI(book.bookImage.toUri())
        holder.binding.viewbtn.setOnClickListener {
            onView(book)
        }
        holder.binding.editbtn.setOnClickListener {
            onEdit(book)
        }
        holder.binding.deletebtn.setOnClickListener {
            onDelete(book)
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateData(newList: List<Book>) {
        list = newList
        notifyDataSetChanged()
    }

}
