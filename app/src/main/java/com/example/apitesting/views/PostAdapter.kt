package com.example.apitesting.views

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.apitesting.R
import com.example.apitesting.models.PostModel

class PostAdapter(private var fullList: List<PostModel>) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    private var displayList: List<PostModel> = fullList

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvBody: TextView = itemView.findViewById(R.id.tvBody)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.post_item, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = displayList[position]
        holder.tvTitle.text = post.title
        holder.tvBody.text = post.body
    }

    override fun getItemCount(): Int = displayList.size

    fun filter(query: String) {
        displayList = if (query.isEmpty()) {
            fullList
        } else {
            fullList.filter { post ->

                val titleMatches = post.title.contains(query, ignoreCase = true)

                val bodyMatches = post.body.contains(query, ignoreCase = true)

                titleMatches || bodyMatches
            }
        }
        notifyDataSetChanged()
    }

    fun updateData(newList: List<PostModel>) {
        fullList = newList
        displayList = newList
        notifyDataSetChanged()
    }
}