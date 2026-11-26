package com.example.notes_app
import androidx.annotation.IdRes
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.lang.reflect.TypeVariable

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(true)
    val id:Int= 0,
    val text: String



)
