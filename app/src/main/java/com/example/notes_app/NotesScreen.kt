package com.example.notes_app

import android.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import  androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.material3.Button
/**
 *NOTES SCREEN. this is thee view part of the mvm
 *
 */
@Composable
fun NotesScreen(

    //Listof notes from the view moedel
    notes:List<Note>,

    //a  callback that recives a string

   onSavedNotes:(String)-> Unit
//efefte




    ){


    //textfield state . use remembersvable here

    var noteText by rememberSaveable() { mutableStateOf("") }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Text(text = "Notes",
            style = MaterialTheme.typography.headlineMedium)
    Spacer(modifier = Modifier.height(16.dp))
    //show text field

        Row {
            OutlinedTextField(value = noteText, onValueChange = {
                noteText=it},
                label={Text("New Note")

            },
                modifier = Modifier.weight(if),
                singleLine=true)

                Spacer(modifier= Modifier.width(8.dp))

            //save button
            Button(onClick={onSavedNotes(noteText)
            noteText=""
            },
                enabled=noteText.isNotBlank()

            ){
                Text("Save")

            }
            Spacer(modifier = Modifier.height(24.dp))
            //saves notes heading

            Text(
                text = "Saved Notes",
                style= MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn(){

                items(
                    items=notes,
                    key={note->note.id}
                )
                {
                    note ->
                    Text(text=note.text,
                        modifier = Modifier.padding(
                            vertical = 10.dp
                        ))
                }

            }

        }
        }

    }









