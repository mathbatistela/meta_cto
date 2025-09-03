package com.example.featurevotingapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FeatureAdapter(
    private val onUpvoteClick: (Feature) -> Unit
) : RecyclerView.Adapter<FeatureAdapter.FeatureViewHolder>() {

    private var features = listOf<Feature>()

    fun updateFeatures(newFeatures: List<Feature>) {
        features = newFeatures
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeatureViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_feature, parent, false)
        return FeatureViewHolder(view)
    }

    override fun onBindViewHolder(holder: FeatureViewHolder, position: Int) {
        holder.bind(features[position])
    }

    override fun getItemCount() = features.size

    inner class FeatureViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val textViewTitle: TextView = itemView.findViewById(R.id.textViewTitle)
        private val textViewDescription: TextView = itemView.findViewById(R.id.textViewDescription)
        private val textViewUpvotes: TextView = itemView.findViewById(R.id.textViewUpvotes)
        private val buttonUpvote: Button = itemView.findViewById(R.id.buttonUpvote)

        fun bind(feature: Feature) {
            textViewTitle.text = feature.title
            textViewDescription.text = feature.description
            textViewUpvotes.text = itemView.context.getString(R.string.upvotes_count, feature.upvotes)
            
            buttonUpvote.setOnClickListener {
                onUpvoteClick(feature)
            }
        }
    }
}