package com.example.mybook

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mybook.R
import com.example.mybook.databinding.BookBinding
import androidx.core.net.toUri


class AddActivity : AppCompatActivity() {
    private lateinit var binding: BookBinding
    private lateinit var db: AppDatabase
    private var bookId: Int = -1
    private var currentBook: Book? = null
    private var selectedImageUri: String = ""



    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            selectedImageUri = uri.toString()
            binding.bookImage.setImageURI(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val mode = intent.getStringExtra("mode")

        binding = BookBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        db = AppDatabase.getDatabase(this)
        bookId = intent.getIntExtra("book_id", -1)
        if (bookId != -1) {
            currentBook = db.bookDao().getBookById(bookId)
            currentBook?.let {
                binding.title.setText(it.title)
                binding.author.setText(it.author)
                binding.version.setText(it.version)
                binding.description.setText(it.description)
                selectedImageUri = it.bookImage
                if (selectedImageUri.isNotEmpty()) {
                    binding.bookImage.setImageURI(selectedImageUri.toUri())
                }
            }
        }

        binding.bookImage.setOnClickListener {
            pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        binding.btnBack.setOnClickListener {

            if (mode != "view") {
                Toast.makeText(this, "Saved Successfully", Toast.LENGTH_SHORT).show()
            }

            finish()
        }
        if (mode == "view") {
            binding.title.isEnabled = false
            binding.author.isEnabled = false
            binding.version.isEnabled = false
            binding.description.isEnabled = false
            binding.bookImage.isEnabled = false

        }
    }

    private fun saveBook() {
        val title = binding.title.text.toString().trim()
        val author = binding.author.text.toString().trim()
        val version = binding.version.text.toString().trim()
        val description = binding.description.text.toString().trim()
        val bookImage = selectedImageUri

        if (title.isEmpty() || description.isEmpty()) {
            return
        }
        
        if (bookId == -1) {
            val books = Book(
                title = title,
                author = author,
                version = version,
                description = description,
                bookImage = bookImage
            )
            val insertedId = db.bookDao().insert(books)
            bookId = insertedId.toInt()
        } else {
            val updatedBooks = Book(
                id = bookId,
                title = title,
                author = author,
                version = version,
                description = description,
                bookImage = bookImage
            )
            db.bookDao().update(updatedBooks)
        }
    }

    override fun onPause() {
        super.onPause()
        saveBook()
    }


}
