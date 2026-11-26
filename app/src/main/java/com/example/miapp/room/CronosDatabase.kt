package com.example.miapp.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.miapp.model.Cronos

@Database(entities = [Cronos::class],version=1,exportSchema=false)
abstract class CronosDatabase: RoomDatabase(){
    abstract fun cronosDao(): CronosDatabaseDao
}
