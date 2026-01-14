package com.example.estacion_residuos.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.estacion_residuos.data.local.dao.UserDao
import com.example.estacion_residuos.data.local.entities.User

@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class AppDatabase  : RoomDatabase() {
    /*
    abstract fun authorDao(): AuthorDao
    abstract fun bookDao(): BookDao
    abstract fun authorBookDao(): AuthorBookDao

     */
    abstract fun userDao(): UserDao
}