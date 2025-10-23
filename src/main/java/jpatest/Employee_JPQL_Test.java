package jpatest;

import domain.Employee;

import javax.persistence.*;
import java.util.List;
import java.util.StringTokenizer;

public class Employee_JPQL_Test {
  public static void main(String[] args) {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpatest");
    EntityManager em = emf.createEntityManager();
    EntityTransaction tx = em.getTransaction();
    tx.begin();
    System.out.println("트랜잭션 시작");
    try {
      System.out.println("1차 캐시에 없음");
//      String jpql = "select emp from Employee emp where emp.empId like '2025%'";
// FetchType=Eager 인 경우 N + 1 쿼리를 해결하기 위한 fetch join
      String jpql = "select emp from Employee emp join fetch emp.department " +
          "where emp.empId like '2025%'";
      List<Employee> employees = em.createQuery(jpql, Employee.class).getResultList();

//      String jpql = "SELECT emp.empName from Employee emp where emp.empId = '20250002'";
//      String singleResult = em.createQuery(jpql, String.class).getSingleResult();

      System.out.println("영속상태");
//      System.out.println(singleResult);
      System.out.println(employees.size() + " : " + employees);
      System.out.println("1차 캐시에서 가져옴");

      tx.commit();

    } catch (Exception e) {
      tx.rollback();
    }


  }
}
