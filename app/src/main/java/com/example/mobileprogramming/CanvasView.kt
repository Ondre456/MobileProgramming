package com.example.mobileprogramming

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Point
import android.util.AttributeSet
import android.view.View
import kotlin.math.sin

class CanvasView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {
    private var paint: Paint = Paint()

    private var dbHelper: DataBase? = null
    private lateinit var dataBase : SQLiteDatabase
    fun setdbhelper(db: DataBase){
        dbHelper = db
        dataBase = dbHelper?.writableDatabase!!
    }
    fun generatePoints(){
        var x = -10f * 3.14
        var y = sin(x)
        var contentValues: ContentValues
        while(x < 10*3.14){
            contentValues = ContentValues()
            contentValues.put(dbHelper?.KEY_X, x)
            contentValues.put(dbHelper?.KEY_Y,y)
            dataBase.insert(dbHelper?.TABLE_POINTS, null, contentValues)
            x += 0.2f
            y = sin(x)
        }
    }

    fun clearTable(){
        dbHelper?.onUpgrade(dataBase,0,0)
        //dataBase.delete(dbHelper?.TABLE_POINTS,null,null)
    }

    @SuppressLint("Recycle")
    fun getPoints(): MutableList<Array<Float>> {
        val cursor = dataBase.query(dbHelper?.TABLE_POINTS, null, null, null, null, null, null)
        val mutableList = mutableListOf(arrayOf(0f,0f))
        if (cursor!!.moveToFirst()){
            val id = cursor.getColumnIndex(dbHelper?.KEY_ID)
            val x = cursor.getColumnIndex(dbHelper?.KEY_X)
            val y = cursor.getColumnIndex(dbHelper?.KEY_Y)
            do{
                mutableList.add(arrayOf(cursor.getFloat(x),cursor.getFloat(y)))
            }while(cursor.moveToNext())
        }
        dataBase.close()
        mutableList.removeAt(0)

        return mutableList
    }

    @SuppressLint("DrawAllocation")
    override fun onDraw(canvas: Canvas){
        paint.color = Color.BLACK
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 3f

        var j = width/2f
        do {
            canvas.drawLine(0f, j, width.toFloat(), j, paint)
            j += 30
        }while (j < height)
        j = width/2f
        do {
            canvas.drawLine(0f, j, width.toFloat(), j, paint)
            j -= 30
        }while (j > 0)
        j = 0f
        do{
            canvas.drawLine(j,0f, j, height.toFloat(), paint)
            j += 30
        }while (j < width)

        paint.color = Color.RED
        canvas.drawLine(0f, (height/2).toFloat(), width.toFloat(), (height/2).toFloat(), paint)
        canvas.drawLine((width/2).toFloat(), 0f, (width/2).toFloat(), height.toFloat(), paint)

        clearTable()
        generatePoints()
        val points = getPoints()

        paint.strokeWidth = 5f
        paint.color = Color.GREEN
        var point1 = points[0]
        points.removeAt(0)
        do {
            val point2 = points[0]

            if (point1[1] >= 0.99f || point1[1] <= -0.99f) {
                paint.color = Color.RED
                canvas.drawCircle(point1[0] * 30 + width / 2, - point1[1] * 30 + height / 2, 2.5f, paint)
                paint.color = Color.GREEN
            }

            canvas.drawLine(point1[0] * 30 + width / 2, - point1[1] * 30 + height / 2, point2[0] * 30 + width / 2, - point2[1] * 30 + height / 2, paint)
            point1 = point2
            points.removeAt(0)
        }while (points.isNotEmpty())
    }
}
