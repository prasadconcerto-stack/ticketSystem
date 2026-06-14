package Ticket_System.Dto;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.NotBlank;

@Component
public class TicketRequest {
	@NotBlank
	int id;
	
	@NotBlank
	private String title;
	@NotBlank
	private String description;
	@NotBlank
	private String createdBy;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	
}
