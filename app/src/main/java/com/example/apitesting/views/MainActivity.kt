package com.example.apitesting.views

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.apitesting.R
import com.example.apitesting.api.RetrofitInstance
import com.example.apitesting.repositories.PostRepository
import com.example.apitesting.viewmodels.MainViewModel
import com.example.apitesting.viewmodels.MainViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel
    private lateinit var adapter: PostAdapter
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        val searchView: SearchView = findViewById(R.id.searchView)
        progressBar = findViewById(R.id.progressBar)

        adapter = PostAdapter(emptyList())
        recyclerView.adapter = adapter

        val repository = PostRepository(RetrofitInstance.api)
        val factory = MainViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(MainViewModel::class.java)


        viewModel.isLoading.observe(this) { isVisible ->
            progressBar.visibility = if (isVisible) View.VISIBLE else View.GONE
        }

        viewModel.postList.observe(this) { list ->
            adapter.updateData(list)
        }

        viewModel.errorMessage.observe(this) { error ->
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
        }

        viewModel.fetchPosts()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false
            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filter(newText ?: "")
                return true
            }
        })
    }
}