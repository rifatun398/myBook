package com.example.mybook

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mybook.R
import com.example.mybook.databinding.ActivityHomeBinding
import com.example.mybook.databinding.ActivitySpalshBinding
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
   private lateinit var db: AppDatabase
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }

        db = AppDatabase.getDatabase(this)
        adapter = BookAdapter(
            emptyList(),
            onView = { book ->
                val intent=Intent(this,AddActivity::class.java)
                intent.putExtra("book_id",book.id)
                intent.putExtra("mode","view")
                startActivity(intent)
            },
            onEdit = { book ->
                val intent = Intent(this, AddActivity::class.java)
                intent.putExtra("book_id", book.id)
                intent.putExtra("mode","edit")
                startActivity(intent)
            },
            onDelete = { book ->
                lifecycleScope.launch {
                    db.bookDao().delete(book)
                    loadData()
                }
            })


        binding.recycle.layoutManager = LinearLayoutManager(this)

        binding.recycle.adapter = adapter

        binding.Addbtn.setOnClickListener {
            startActivity(Intent(this, AddActivity::class.java))
        }
        loadData()
    }
    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
      val list = db.bookDao().getAllBooks()
     adapter.updateData(list)
    }

}