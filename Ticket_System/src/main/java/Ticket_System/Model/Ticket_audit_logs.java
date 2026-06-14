package Ticket_System.Model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Ticket_audit_logs {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 int Id; 
    String  ticket_id ;
    String  changed_by ;
    String field_changed  ;
    String old_value ;
    String new_value ;
   Date   changed_at ;
   
public Ticket_audit_logs() {
	super();
	// TODO Auto-generated constructor stub
}
public Ticket_audit_logs(int id, String ticket_id, String changed_by, String field_changed, String old_value,
		String new_value, Date changed_at) {
	super();
	Id = id;
	this.ticket_id = ticket_id;
	this.changed_by = changed_by;
	this.field_changed = field_changed;
	this.old_value = old_value;
	this.new_value = new_value;
	this.changed_at = changed_at;
}
public int getId() {
	return Id;
}
public void setId(int id) {
	Id = id;
}
public String getTicket_id() {
	return ticket_id;
}
public void setTicket_id(String ticket_id) {
	this.ticket_id = ticket_id;
}
public String getChanged_by() {
	return changed_by;
}
public void setChanged_by(String changed_by) {
	this.changed_by = changed_by;
}
public String getField_changed() {
	return field_changed;
}
public void setField_changed(String field_changed) {
	this.field_changed = field_changed;
}
public String getOld_value() {
	return old_value;
}
public void setOld_value(String old_value) {
	this.old_value = old_value;
}
public String getNew_value() {
	return new_value;
}
public void setNew_value(String new_value) {
	this.new_value = new_value;
}
public Date getChanged_at() {
	return changed_at;
}
public void setChanged_at(Date changed_at) {
	this.changed_at = changed_at;
}
   



}
