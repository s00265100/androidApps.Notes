package com.example.notes_app

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


//room databse class


@Database(
    entities = [Note::class], version = 1,
        exportSchema = false
)
abstract class NotesDatabase: RoomDatabase (){

    abstract fun noteDao(): NoteDao
    //new databse instance
    companion object{
        //we want a single database  through app
        @Volatile
        private var INSTANCE: NotesDatabase?=null

        //function to return database if onlt already exists use that
        //gives acsess to the room databse
        //returns notes databse objects
        fun getDatabase(context: Context): NotesDatabase{

            //insatnce is checked first
            //if the instance isnt nullreturn it
            //syncronises and makes sures one thread
            return INSTANCE?:synchronized(this){
                val instance= Room.databaseBuilder(


                    //app conetxt
                    context.applicationContext,
                    //db class

                    NotesDatabase::class.java,
                    //bd name
                     "notes_darabase"
                ).build()
                INSTANCE=instance
                //returning databse

                instance



            }
        }


    }


}