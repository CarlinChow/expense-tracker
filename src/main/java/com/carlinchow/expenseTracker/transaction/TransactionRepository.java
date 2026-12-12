package com.carlinchow.expenseTracker.transaction;

import com.carlinchow.expenseTracker.user.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    @Query("""
            SELECT
                t.id AS id,
                t.date AS date,
                t.amount AS amount,
                t.description AS description,
                t.userEntity AS userEntity,
                t.transactionType AS transactionType,
                t.category AS category
            FROM
                Transaction t
                INNER JOIN
                t.userEntity u
                LEFT JOIN
                t.category c
            WHERE
                u.id = :#{#userEntity.id}
            ORDER BY
                t.date DESC
           """)
    List<TransactionDto> findAllByUserOrderByDateDesc(UserEntity userEntity);

    @Query("""
            SELECT
                t.id AS id,
                t.date AS date,
                t.amount AS amount,
                t.description AS description,
                t.userEntity AS userEntity,
                t.transactionType AS transactionType,
                t.category AS category
            FROM
                Transaction t
                INNER JOIN
                t.userEntity u
                LEFT JOIN
                t.category c
            WHERE
                u.id = :#{#userEntity.id}
                AND
                MONTH(t.date) = :month
                AND
                YEAR(t.date) = :year
            ORDER BY
                t.date Asc
           """)
    List<TransactionDto> findAllByUserAndMonthAndYearOrderByDateAsc(int month, int year, UserEntity userEntity);
}
