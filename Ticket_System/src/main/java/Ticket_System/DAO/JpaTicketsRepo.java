package Ticket_System.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import Ticket_System.Model.Tickets;
import jakarta.transaction.Transactional;

@Repository
public interface JpaTicketsRepo extends JpaRepository<Tickets, Integer> {

	List<Tickets> findBystatus(String status);

	List<Tickets> findBycreatorId(String createdBy);

	List<Tickets> findByTitle(String title);

	@Modifying
	@Transactional
	@Query("UPDATE Tickets u SET u.status = :status WHERE u.Id = :id")
	int updateTicketstatus(@Param("id") int id, @Param("status") String status);
}
