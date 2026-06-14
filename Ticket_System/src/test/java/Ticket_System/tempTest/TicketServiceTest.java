package Ticket_System.tempTest;

import Ticket_System.DAO.JpaTicketsRepo;
import Ticket_System.Dto.TicketRequest;
import Ticket_System.Model.Tickets;
import Ticket_System.TaskService.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TicketServiceTest {
	
	@Mock
	TicketRequest tk;
	@Mock
	JpaTicketsRepo repo;
	
	@InjectMocks
	TaskService TS;
	
	@Test
	 void shouldCreateTicket() {
		
		 TS.create(tk);
	 }
}
