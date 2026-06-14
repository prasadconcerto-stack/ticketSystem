package Ticket_System.TaskService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.QueryTimeoutException;

import Ticket_System.DAO.JpaTicketsRepo;
import Ticket_System.Dto.TicketRequest;
import Ticket_System.Model.Tickets;
import Ticket_System.exception.InvalidTicketOperationException;
import Ticket_System.exception.ResourceNotFoundException;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private JpaTicketsRepo repo;

    @InjectMocks
    private TaskService taskService;

    @Test
    @DisplayName("Should return all tickets")
    void testAll() {
        Tickets t1 = new Tickets();
        Tickets t2 = new Tickets();
        when(repo.findAll()).thenReturn(Arrays.asList(t1, t2));

        List<Tickets> result = taskService.all();

        assertEquals(2, result.size());
        verify(repo, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return ticket when valid ID is provided")
    void testGet_Success() {
        Tickets ticket = new Tickets();
        when(repo.findById(1)).thenReturn(Optional.of(ticket));

        Tickets result = taskService.get(1);

        assertNotNull(result);
        verify(repo, times(1)).findById(1);
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when ticket does not exist")
    void testGet_NotFound() {
        when(repo.findById(99)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> taskService.get(99));
        verify(repo, times(1)).findById(99);
    }

    @Test
    @DisplayName("Should successfully save a ticket")
    void testCreate_Success() {
        TicketRequest request = new TicketRequest();
        request.setCreatedBy("UserA");
        request.setDescription("Test Desc");
        request.setTitle("Test Title");

        Tickets savedTicket = new Tickets();
        savedTicket.setTitle("Test Title");

        when(repo.save(any(Tickets.class))).thenReturn(savedTicket);

        Tickets result = taskService.create(request);

        assertNotNull(result);
        assertEquals("Test Title", result.getTitle());
        verify(repo, times(1)).save(any(Tickets.class));
    }

    @Test
    @DisplayName("Should throw RuntimeException when database connection fails during create")
    void testCreate_DatabaseError() {
        TicketRequest request = new TicketRequest();
        
        // Mocking DataAccessException subclass to simulate database disconnection
        when(repo.save(any(Tickets.class))).thenThrow(new QueryTimeoutException("DB Offline"));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            taskService.create(request);
        });

        assertTrue(exception.getMessage().contains("Failed to save ticket due to a database error"));
        verify(repo, times(1)).save(any(Tickets.class));
    }

    @Test
    @DisplayName("Should update status when current status is open")
    void testChangeStatus_Success() {
        Tickets ticket = new Tickets();
        ticket.setStatus("OPEN");
        
        when(repo.getById(1)).thenReturn(ticket);
        when(repo.updateTicketstatus(1, "CLOSED")).thenReturn(1);

        int result = taskService.changeStatus(1, "CLOSED");

        assertEquals(1, result);
        verify(repo, times(1)).getById(1);
        verify(repo, times(1)).updateTicketstatus(1, "CLOSED");
    }

    @Test
    @DisplayName("Should throw InvalidTicketOperationException when trying to change a final state")
    void testChangeStatus_InvalidTransition() {
        Tickets ticket = new Tickets();
        ticket.setStatus("CLOSED"); // Final status
        
        when(repo.getById(1)).thenReturn(ticket);

        assertThrows(InvalidTicketOperationException.class, () -> {
            taskService.changeStatus(1, "OPEN");
        });
        
        // Ensure status update query was never executed due to validation check failure
        verify(repo, never()).updateTicketstatus(anyInt(), anyString());
    }
}