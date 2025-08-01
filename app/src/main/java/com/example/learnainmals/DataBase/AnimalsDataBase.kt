package com.example.learnainmals.DataBase


import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.learnainmals.Data.Animal
import java.io.File
import java.io.FileOutputStream

class AnimalsDataBase(context: Context): SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION)  {
      companion object {
          private const val DATABASE_NAME = "animals.db"
          private const val DATABASE_VERSION = 2
          private const val TABLE_NAME = "animals"
          private const val COLUMN_ID = "id"
          private const val COLUMN_NAME = "name"
          private const val COLUMN_DESCRIPTION = "description"
          private const val COLUMN_IMAGE = "image"
          private const val COLUMN_SIMPLE_DESCRIPTION = "simple_description"
          private const val COLUMN_LIFE_SPAN = "life_span"
          private const val COLUMN_SPEED = "speed"
          private const val COLUMN_SOUND = "sound"
          private const val COLUMN_COLOR = "color"
      }
    override fun onCreate(db: SQLiteDatabase?) {
        val SQL="CREATE TABLE $TABLE_NAME (" +
                "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, $COLUMN_NAME TEXT, " +
                "$COLUMN_DESCRIPTION TEXT, $COLUMN_IMAGE TEXT, $COLUMN_SIMPLE_DESCRIPTION TEXT, " +
                "$COLUMN_LIFE_SPAN TEXT, $COLUMN_SPEED TEXT, $COLUMN_SOUND TEXT , $COLUMN_COLOR TEXT)"

        db?.execSQL(SQL)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 2) {

            val alterTableSQL = "ALTER TABLE $TABLE_NAME ADD COLUMN $COLUMN_COLOR TEXT"
            db?.execSQL(alterTableSQL)
        }
    }
    fun getAllAnimals(): List<Animal>{
        val animalList= mutableListOf<Animal>()
        val db=readableDatabase
        val sql="SELECT * FROM $TABLE_NAME"
        val cursor=db.rawQuery(sql,null)
        while (cursor.moveToNext()){
            val id =cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
            val nameAnimal =cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME))
            val description =cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION))
            val image =cursor.getBlob(cursor.getColumnIndexOrThrow(COLUMN_IMAGE))
            val simpleDescription =cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SIMPLE_DESCRIPTION))
            val lifeSpan =cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LIFE_SPAN))
            val speed =cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SPEED))
            val sound =cursor.getBlob(cursor.getColumnIndexOrThrow(COLUMN_SOUND))
            val color =cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_COLOR))
            val animal=Animal(id,nameAnimal,simpleDescription,image,description,lifeSpan,speed,sound,color)
            animalList.add(animal)
        }
        cursor.close()
        db.close()
        return animalList
    }


    fun getAudioFromDatabase(context: Context, ainmalsId: Int): File? {
        val db = readableDatabase
        val sql="SELECT $COLUMN_SOUND FROM $TABLE_NAME WHERE $COLUMN_ID = ?"
        val cursor = db.rawQuery(sql,arrayOf(ainmalsId.toString()))

        return if (cursor.moveToFirst()) {
            val audioBytes = cursor.getBlob(cursor.getColumnIndexOrThrow(COLUMN_SOUND))
            cursor.close()
            val tempAudioFile = File.createTempFile("audio", ".mp3", context.cacheDir)
            val fos = FileOutputStream(tempAudioFile)
            fos.write(audioBytes)
            fos.close()

            tempAudioFile
        } else {
            cursor.close()
            null
        }
    }

}