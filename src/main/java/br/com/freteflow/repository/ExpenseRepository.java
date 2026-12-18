package br.com.freteflow.repository;

import br.com.freteflow.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, UUID>, org.springframework.data.jpa.repository.JpaSpecificationExecutor<Expense> {
    List<Expense> findByVehicleId(UUID vehicleId);
    List<Expense> findByVehicleIdAndExpenseDateBetweenOrderByExpenseDateAsc(
            UUID vehicleId, LocalDate start, LocalDate end);

    @Query("select min(e.expenseDate) from Expense e")
    LocalDate earliestExpenseDate();

    @Query("select max(e.expenseDate) from Expense e")
    LocalDate latestExpenseDate();
}
