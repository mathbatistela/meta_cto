package com.example.featurevotingapp

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ProgressBar
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var fabAddFeature: FloatingActionButton
    private lateinit var featureAdapter: FeatureAdapter
    
    private val viewModel: FeatureViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initViews()
        setupRecyclerView()
        observeViewModel()
        setupClickListeners()
    }
    
    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerViewFeatures)
        progressBar = findViewById(R.id.progressBar)
        fabAddFeature = findViewById(R.id.fabAddFeature)
    }
    
    private fun setupRecyclerView() {
        featureAdapter = FeatureAdapter { feature ->
            viewModel.upvoteFeature(feature.id)
        }
        
        recyclerView.apply {
            adapter = featureAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }
    
    private fun observeViewModel() {
        viewModel.features.observe(this) { features ->
            featureAdapter.updateFeatures(features)
        }
        
        viewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }
    
    private fun setupClickListeners() {
        fabAddFeature.setOnClickListener {
            showAddFeatureDialog()
        }
    }
    
    private fun showAddFeatureDialog() {
        val dialogView = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 50, 50, 50)
        }
        
        val titleEditText = EditText(this).apply {
            hint = getString(R.string.feature_title)
        }
        
        val descriptionEditText = EditText(this).apply {
            hint = getString(R.string.feature_description)
            minLines = 3
        }
        
        dialogView.addView(titleEditText)
        dialogView.addView(descriptionEditText)
        
        AlertDialog.Builder(this)
            .setTitle(R.string.add_feature)
            .setView(dialogView)
            .setPositiveButton(R.string.add) { _, _ ->
                val title = titleEditText.text.toString().trim()
                val description = descriptionEditText.text.toString().trim()
                
                if (title.isNotEmpty() && description.isNotEmpty()) {
                    viewModel.addFeature(title, description)
                }
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }
}