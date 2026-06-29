package com.example.quizapplication.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.quizapplication.model.Question
import com.example.quizapplication.model.Score
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class QuizDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "QuizApp.db"
        private const val DATABASE_VERSION = 3 // Incremented version to 3

        const val TABLE_QUESTIONS = "questions"
        const val COLUMN_ID = "id"
        const val COLUMN_QUESTION = "question"
        const val COLUMN_OPTION1 = "option1"
        const val COLUMN_OPTION2 = "option2"
        const val COLUMN_OPTION3 = "option3"
        const val COLUMN_OPTION4 = "option4"
        const val COLUMN_CORRECT_ANSWER = "correctAnswer"
        const val COLUMN_CATEGORY = "category"
        const val COLUMN_DIFFICULTY = "difficulty"

        const val TABLE_SCORES = "scores"
        const val COLUMN_SCORE_ID = "id"
        const val COLUMN_PLAYER_NAME = "playerName"
        const val COLUMN_SCORE_VALUE = "score"
        const val COLUMN_SCORE_CATEGORY = "category"
        const val COLUMN_SCORE_DIFFICULTY = "difficulty"
        const val COLUMN_DATE = "date"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createQuestionsTable = ("CREATE TABLE " + TABLE_QUESTIONS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_QUESTION + " TEXT,"
                + COLUMN_OPTION1 + " TEXT,"
                + COLUMN_OPTION2 + " TEXT,"
                + COLUMN_OPTION3 + " TEXT,"
                + COLUMN_OPTION4 + " TEXT,"
                + COLUMN_CORRECT_ANSWER + " INTEGER,"
                + COLUMN_CATEGORY + " TEXT,"
                + COLUMN_DIFFICULTY + " TEXT" + ")")
        db.execSQL(createQuestionsTable)

        val createScoresTable = ("CREATE TABLE " + TABLE_SCORES + "("
                + COLUMN_SCORE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_PLAYER_NAME + " TEXT,"
                + COLUMN_SCORE_VALUE + " INTEGER,"
                + COLUMN_SCORE_CATEGORY + " TEXT,"
                + COLUMN_SCORE_DIFFICULTY + " TEXT,"
                + COLUMN_DATE + " TEXT" + ")") // Changed to TEXT
        db.execSQL(createScoresTable)

        insertSampleQuestions(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_QUESTIONS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_SCORES")
        onCreate(db)
    }

    private fun insertSampleQuestions(db: SQLiteDatabase) {
        val questions = listOf(
            // Math - Easy
            Question(question = "What is 5 + 7?", option1 = "10", option2 = "12", option3 = "14", option4 = "15", correctAnswer = 2, category = "Math", difficulty = "Easy"),
            Question(question = "What is 15 - 8?", option1 = "5", option2 = "6", option3 = "7", option4 = "8", correctAnswer = 3, category = "Math", difficulty = "Easy"),
            // Math - Medium
            Question(question = "What is 12 * 6?", option1 = "62", option2 = "72", option3 = "82", option4 = "52", correctAnswer = 2, category = "Math", difficulty = "Medium"),
            Question(question = "What is 144 / 12?", option1 = "10", option2 = "11", option3 = "12", option4 = "13", correctAnswer = 3, category = "Math", difficulty = "Medium"),
            // Math - Hard
            Question(question = "What is the square root of 625?", option1 = "15", option2 = "25", option3 = "35", option4 = "45", correctAnswer = 2, category = "Math", difficulty = "Hard"),
            Question(question = "Solve for x: 2x + 5 = 15", option1 = "5", option2 = "10", option3 = "15", option4 = "20", correctAnswer = 1, category = "Math", difficulty = "Hard"),

            // Science - Easy
            Question(question = "What planet is known as the Red Planet?", option1 = "Earth", option2 = "Mars", option3 = "Jupiter", option4 = "Saturn", correctAnswer = 2, category = "Science", difficulty = "Easy"),
            Question(question = "What do bees collect from flowers?", option1 = "Nectar", option2 = "Water", option3 = "Leaves", option4 = "Soil", correctAnswer = 1, category = "Science", difficulty = "Easy"),
            // Science - Medium
            Question(question = "What is the chemical symbol for Gold?", option1 = "Ag", option2 = "Au", option3 = "Pb", option4 = "Fe", correctAnswer = 2, category = "Science", difficulty = "Medium"),
            Question(question = "What is the hardest natural substance on Earth?", option1 = "Gold", option2 = "Iron", option3 = "Diamond", option4 = "Silver", correctAnswer = 3, category = "Science", difficulty = "Medium"),
            // Science - Hard
            Question(question = "What is the speed of light?", option1 = "299,792 km/s", option2 = "150,000 km/s", option3 = "400,000 km/s", option4 = "100,000 km/s", correctAnswer = 1, category = "Science", difficulty = "Hard"),
            Question(question = "Which element has the atomic number 1?", option1 = "Helium", option2 = "Oxygen", option3 = "Hydrogen", option4 = "Carbon", correctAnswer = 3, category = "Science", difficulty = "Hard"),

            // General Knowledge - Easy
            Question(question = "How many days are in a week?", option1 = "5", option2 = "6", option3 = "7", option4 = "8", correctAnswer = 3, category = "General Knowledge", difficulty = "Easy"),
            Question(question = "Who painted the Mona Lisa?", option1 = "Picasso", option2 = "Van Gogh", option3 = "Da Vinci", option4 = "Dalí", correctAnswer = 3, category = "General Knowledge", difficulty = "Easy"),
            // General Knowledge - Medium
            Question(question = "Which country is famous for the Eiffel Tower?", option1 = "Germany", option2 = "France", option3 = "Italy", option4 = "Spain", correctAnswer = 2, category = "General Knowledge", difficulty = "Medium"),
            Question(question = "What is the capital of Japan?", option1 = "Seoul", option2 = "Beijing", option3 = "Tokyo", option4 = "Bangkok", correctAnswer = 3, category = "General Knowledge", difficulty = "Medium"),
            // General Knowledge - Hard
            Question(question = "What is the smallest country in the world?", option1 = "Monaco", option2 = "Malta", option3 = "Vatican City", option4 = "San Marino", correctAnswer = 3, category = "General Knowledge", difficulty = "Hard"),
            Question(question = "In which year did World War II end?", option1 = "1943", option2 = "1944", option3 = "1945", option4 = "1946", correctAnswer = 3, category = "General Knowledge", difficulty = "Hard"),
            Question(question = "Who wrote 'Romeo and Juliet'?", option1 = "Charles Dickens", option2 = "Mark Twain", option3 = "William Shakespeare", option4 = "Leo Tolstoy", correctAnswer = 3, category = "General Knowledge", difficulty = "Hard"),
            Question(question = "Which ocean is the largest?", option1 = "Atlantic", option2 = "Indian", option3 = "Pacific", option4 = "Arctic", correctAnswer = 3, category = "General Knowledge", difficulty = "Hard")
        )

        for (q in questions) {
            val values = ContentValues().apply {
                put(COLUMN_QUESTION, q.question)
                put(COLUMN_OPTION1, q.option1)
                put(COLUMN_OPTION2, q.option2)
                put(COLUMN_OPTION3, q.option3)
                put(COLUMN_OPTION4, q.option4)
                put(COLUMN_CORRECT_ANSWER, q.correctAnswer)
                put(COLUMN_CATEGORY, q.category)
                put(COLUMN_DIFFICULTY, q.difficulty)
            }
            db.insert(TABLE_QUESTIONS, null, values)
        }
    }

    fun getAllQuestions(): List<Question> {
        val list = mutableListOf<Question>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_QUESTIONS", null)
        if (cursor.moveToFirst()) {
            do {
                list.add(cursorToQuestion(cursor))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun getQuestionsByCategory(category: String): List<Question> {
        val list = mutableListOf<Question>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_QUESTIONS WHERE $COLUMN_CATEGORY = ?", arrayOf(category))
        if (cursor.moveToFirst()) {
            do {
                list.add(cursorToQuestion(cursor))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun getQuestionsByDifficulty(difficulty: String): List<Question> {
        val list = mutableListOf<Question>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_QUESTIONS WHERE $COLUMN_DIFFICULTY = ?", arrayOf(difficulty))
        if (cursor.moveToFirst()) {
            do {
                list.add(cursorToQuestion(cursor))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun getQuestions(category: String, difficulty: String): List<Question> {
        val list = mutableListOf<Question>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_QUESTIONS WHERE $COLUMN_CATEGORY = ? AND $COLUMN_DIFFICULTY = ?", arrayOf(category, difficulty))
        if (cursor.moveToFirst()) {
            do {
                list.add(cursorToQuestion(cursor))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    private fun cursorToQuestion(cursor: android.database.Cursor): Question {
        return Question(
            id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
            question = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_QUESTION)),
            option1 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION1)),
            option2 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION2)),
            option3 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION3)),
            option4 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTION4)),
            correctAnswer = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_CORRECT_ANSWER)),
            category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY)),
            difficulty = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIFFICULTY))
        )
    }

    fun saveHighScore(playerName: String, scoreValue: Int, category: String = "General", difficulty: String = "Medium") {
        val db = writableDatabase
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val currentDate = sdf.format(Date())
        
        val values = ContentValues().apply {
            put(COLUMN_PLAYER_NAME, playerName)
            put(COLUMN_SCORE_VALUE, scoreValue)
            put(COLUMN_SCORE_CATEGORY, category)
            put(COLUMN_SCORE_DIFFICULTY, difficulty)
            put(COLUMN_DATE, currentDate) // Storing formatted string
        }
        db.insert(TABLE_SCORES, null, values)
    }

    fun getHighScores(): List<Score> {
        val list = mutableListOf<Score>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_SCORES ORDER BY $COLUMN_SCORE_VALUE DESC LIMIT 10", null)
        if (cursor.moveToFirst()) {
            do {
                list.add(Score(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SCORE_ID)),
                    playerName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PLAYER_NAME)),
                    score = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SCORE_VALUE)),
                    date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE)) // Reading as String
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }
}
