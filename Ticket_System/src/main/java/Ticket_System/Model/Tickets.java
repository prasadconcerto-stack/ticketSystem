package Ticket_System.Model;

import java.util.Date;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

@Entity
public class Tickets {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int Id;
	String  title;
	String description;
	@Column(columnDefinition = "varchar2(255 char) default 'PENDING'")
	String status ;
	@Column(columnDefinition = "varchar2(255 char) default 'Medium'")
	String  priority; 
	
	@NotNull
	String creatorId ;
	String assignee_id;
	Date created_at;
	Date  updated_at;
	
	public Tickets(int id, String title, String description, String status, String priority, @NotNull String creatorId,
			String assignee_id, Date created_at, Date updated_at) {
		super();
		Id = id;
		this.title = title;
		this.description = description;
		this.status = status;
		this.priority = priority;
		this.creatorId = creatorId;
		this.assignee_id = assignee_id;
		this.created_at = created_at;
		this.updated_at = updated_at;
	}
	
	
	public Tickets() {
		super();
		// TODO Auto-generated constructor stub
	}


	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	public String getCreatorId() {
		return creatorId;
	}
	public void setCreatorId(String creatorId) {
		this.creatorId = creatorId;
	}
	public String getAssignee_id() {
		return assignee_id;
	}
	public void setAssignee_id(String assignee_id) {
		this.assignee_id = assignee_id;
	}
	public Date getCreated_at() {
		return created_at;
	}
	public void setCreated_at(Date created_at) {
		this.created_at = created_at;
	}
	public Date getUpdated_at() {
		return updated_at;
	}
	public void setUpdated_at(Date updated_at) {
		this.updated_at = updated_at;
	}
	
	   
	    
	  
}
