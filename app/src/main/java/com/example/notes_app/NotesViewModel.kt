package com.example.notes_app


import  android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope


import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.R.attr.text

class NotesViewModel (

    application:Application): AndroidViewModel(application)
{

    //step 1 connct to databse
    private val database= NotesDatabase.getDatabase(application)

    private val noteDao=database.noteDao()
   //step 2 create a state flow
    private val _notes = MutableStateFlow<List<Note>>(emptyList())

    //Expsoe our notes as a readonly state flow
      val notes: StateFlow<List<Note>> = _notes.asStateFlow()



    init{
        loadNotes()
    }
                private fun loadNotes()
                {
                    viewModelScope.launch {

                        val savedNotes=noteDao.getALLNotes()
                        //update stateflow
                        _notes.value=savedNotes
                    }
                }

                //step 5 function to add a note
                fun addNote(text: String){
                    val cleanText=text.trim()

                    //dont save empty notes
                    if (cleanText.isEmpty())return

                    //start a couroutine assosciated with viewmodel

                    viewModelScope.launch {

                        //new note object
                        //read notes from the room database
                        val newNote= Note(text = cleanText)

                        //call
                        noteDao.insert(newNote)
                        //after saving retrive the notes so that the ui can update
                        _notes.value =noteDao.getALLNotes()
                    }

                }
            }



}