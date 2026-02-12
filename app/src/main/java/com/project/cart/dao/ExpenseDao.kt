package com.project.cart.dao
import androidx.room.*
import com.project.cart.models.Expense
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {

    @Query("SELECT * FROM expenses WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC")
    fun getExpensesByCarId(carId: String): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE id = :expenseId AND isDeleted = 0")
    fun getExpenseById(expenseId: String): Flow<Expense?>

    @Query("SELECT * FROM expenses WHERE carId = :carId AND category = :category AND isDeleted = 0 ORDER BY date DESC")
    fun getExpensesByCategory(carId: String, category: String): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE carId = :carId AND date BETWEEN :startDate AND :endDate AND isDeleted = 0 ORDER BY date DESC")
    fun getExpensesByDateRange(carId: String, startDate: Long, endDate: Long): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE carId = :carId AND isRecurring = 1 AND isDeleted = 0")
    fun getRecurringExpenses(carId: String): Flow<List<Expense>>

    @Query("SELECT SUM(amount) FROM expenses WHERE carId = :carId AND isDeleted = 0")
    suspend fun getTotalExpenses(carId: String): Double?

    @Query("SELECT SUM(amount) FROM expenses WHERE carId = :carId AND category = :category AND isDeleted = 0")
    suspend fun getTotalExpensesByCategory(carId: String, category: String): Double?

    @Query("SELECT SUM(amount) FROM expenses WHERE carId = :carId AND date BETWEEN :startDate AND :endDate AND isDeleted = 0")
    suspend fun getTotalExpensesByDateRange(carId: String, startDate: Long, endDate: Long): Double?

    @Query("SELECT AVG(amount) FROM expenses WHERE carId = :carId AND isDeleted = 0")
    suspend fun getAverageExpense(carId: String): Double?

    @Query("SELECT category, SUM(amount) as total FROM expenses WHERE carId = :carId AND isDeleted = 0 GROUP BY category ORDER BY total DESC")
    fun getExpensesByCategory(carId: String): Flow<Map<String, Double>>

    @Query("SELECT * FROM expenses WHERE carId = :carId AND isDeleted = 0 ORDER BY amount DESC LIMIT :limit")
    fun getTopExpenses(carId: String, limit: Int = 10): Flow<List<Expense>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: Expense): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpenses(expenses: List<Expense>)

    @Update
    suspend fun updateExpense(expense: Expense)

    @Query("UPDATE expenses SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :expenseId")
    suspend fun softDeleteExpense(expenseId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteExpense(expense: Expense)

    @Query("DELETE FROM expenses WHERE id = :expenseId")
    suspend fun deleteExpenseById(expenseId: String)

    @Query("DELETE FROM expenses WHERE carId = :carId")
    suspend fun deleteExpensesByCarId(carId: String)

    @Query("SELECT COUNT(*) FROM expenses WHERE carId = :carId AND isDeleted = 0")
    fun getExpenseCount(carId: String): Flow<Int>
}