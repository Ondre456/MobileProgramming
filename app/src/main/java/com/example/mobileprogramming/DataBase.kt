package com.example.mobileprogramming

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper as SQLiteOpenHelper

public val DATABASE_NAME = "PointsBase"
public val DATABASE_VERSION = 1

class DataBase(
    context: Context?,
) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    public val TABLE_POINTS = "points"

    public val KEY_ID = "_id"
    public val KEY_X = "x"
    public val KEY_Y = "y"

    override fun onCreate(p0: SQLiteDatabase?) {
        p0?.execSQL(
            "CREATE TABLE $TABLE_POINTS ($KEY_ID integer primary key, $KEY_X text, $KEY_Y text)"
        )
    }

    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
        p0?.execSQL("DROP TABLE IF EXISTS $TABLE_POINTS")
        onCreate(p0)
    }

}
