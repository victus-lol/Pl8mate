package com.example.pl8mateapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: PlateHistoryAdapter
    private lateinit var db: PlateDatabase
    private lateinit var list: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Room database
        db = Room.databaseBuilder(
            applicationContext,
            PlateDatabase::class.java, "plate-db"
        ).allowMainThreadQueries().build()

        // Setup RecyclerView
        list = findViewById(R.id.plateRecycler)
        list.layoutManager = LinearLayoutManager(this)
        adapter = PlateHistoryAdapter(db.plateDao().getAll())
        list.adapter = adapter

        // FAB opens CameraActivity
        findViewById<FloatingActionButton>(R.id.fabCamera).setOnClickListener {
            startActivity(Intent(this, CameraActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh list when returning from CameraActivity
        adapter = PlateHistoryAdapter(db.plateDao().getAll())
        list.adapter = adapter
    }
}