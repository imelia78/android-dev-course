package com.example.cinemareview.data.repository

import android.util.Log
import com.example.cinemareview.data.model.Movie
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class MovieRepository {

    private val db = FirebaseDatabase.getInstance("https://cinemareview-fcc1d-default-rtdb.europe-west1.firebasedatabase.app/")
        .getReference("movies")


    //get All movies from db
    fun getMovies(): Flow<List<Movie>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val movies = snapshot.children.mapNotNull {
                    it.getValue(Movie::class.java)
                }
                trySend(movies)
            }




            override fun onCancelled(p0: DatabaseError) {
                close(p0.toException())
            }
        }
        db.addValueEventListener(listener)
        awaitClose { db.removeEventListener(listener) }
    }

    fun addMovie(movie: Movie){
        val id = db.push().key ?: return
        Log.d("Firebase", "Generated id = $id")

        db.child(id)
            .setValue(movie.copy(id = id))
            .addOnSuccessListener {
                Log.d("Firebase", "SUCCESS")
            }
            .addOnFailureListener {
                Log.e("Firebase", "FAIL", it)
            }
    }

    fun deleteMovie(movieId: String){
        db.child(movieId).removeValue()
    }

}