package com.example.notes_app

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query


/**
 *dao - data acess object
 *
 * defines the functions our app uses to communicate with the databse
 * for now only using two operations
 * 1.create save ote
 * 2.read -retrive saved notes
 */

@Dao
interface NoteDao {
@Insert
suspend fun insert(note: Note)
@Query("SELECT*FROM notes ORDER BY id DESC")
suspend fun getALLNotes(): List<Note>
}