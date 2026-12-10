package com.itpln.ecowaste.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        User::class,
        Sampah::class
    ],
    version = 1,
    exportSchema = false
)
abstract class EcoDatabase : RoomDatabase() {

    // Menghubungkan UserDao
    abstract fun userDao(): UserDao

    // Menghubungkan SampahDao
    abstract fun sampahDao(): SampahDao

    companion object {

        @Volatile
        private var INSTANCE: EcoDatabase? = null

        fun getDatabase(context: Context): EcoDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    EcoDatabase::class.java,
                    "ecowaste.db"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}