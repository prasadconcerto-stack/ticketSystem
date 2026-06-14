package Ticket_System.TaskService;

import java.util.Date;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import Ticket_System.DAO.JpaTicketsRepo;
import Ticket_System.Dto.TicketRequest;
import Ticket_System.Model.Tickets;
import Ticket_System.exception.InvalidTicketOperationException;
import Ticket_System.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class TaskService {
	  private static final Logger logger =
	            LoggerFactory.getLogger(
	            		TaskService.class);
	@Autowired
	JpaTicketsRepo repo;

	public List<Tickets> all() {

		return repo.findAll();

	}

	public Tickets get(int id) {
		logger.info("Ticked finding started");
		return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
	}

	@Transactional 
    public Tickets create(TicketRequest r) {
        Tickets t = new Tickets();
        t.setAssignee_id(null);
        t.setCreated_at(new Date());
        t.setCreatorId(r.getCreatedBy());
        t.setDescription(r.getDescription());
        t.setTitle(r.getTitle());
        t.setUpdated_at(null);

        try {
            return repo.save(t);
        } catch (DataAccessException e) {
            logger.error("Database connection or persistence error while creating ticket for creator");
            
            throw new RuntimeException("Failed to save ticket due to a database error. Please try again later.");
        }
    }
	public int changeStatus(int id, String status) {
		Tickets t = repo.getById(id);
		validate(t.getStatus(), status);
		int i=repo.updateTicketstatus(id, status);
		if(i>=1) {
	logger.info("Status is chenge");}
		else {
			logger.error("Statuse is not upadate");
		}
		
		return i ;
	}

	public Tickets update(TicketRequest r) {
		Tickets t = repo.getById(r.getId());
		t.setTitle(r.getTitle());
		t.setDescription(r.getDescription());
		t.setCreatorId(r.getCreatedBy());
		t=repo.save(t);
		logger.info("Ticket is updated");
		return t;
	}

	public List<Tickets> search(String title, String createdBy, String status) {
		if (status != null) {
			System.out.println(status);
			return repo.findBystatus(status.toUpperCase());
		}
		if (createdBy != null) {
			System.out.println(createdBy);
			return repo.findBycreatorId(createdBy);
		}
		if (title != null) {
//			System.out.println(title);
			return repo.findByTitle(title);
		}
		return repo.findAll();
	}

	private void validate(String c, String n) {
		if ("CLOSED".equals(c.toUpperCase()) || "CANCELLED".equals(c.toUpperCase()))
			throw new InvalidTicketOperationException("Final state");
	}

}
