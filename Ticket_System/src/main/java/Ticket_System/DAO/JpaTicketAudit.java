package Ticket_System.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Ticket_System.Model.Ticket_audit_logs;

@Repository
public interface JpaTicketAudit extends JpaRepository<Ticket_audit_logs, Integer> {

}
