package Ticket_System.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Ticket_System.Dto.TicketRequest;
import Ticket_System.Model.Tickets;
import Ticket_System.TaskService.TaskService;

@RestController
public class HomeController {
	@Autowired
	TaskService service;

	@GetMapping("/")
	public List<Tickets> show() {
//		this.service.all().forEach((s)->System.out.println(s.getId()));
		return this.service.all();
	}

	@GetMapping("/{id}")
	public Tickets show(@PathVariable int id) {
//		System.out.println(id);

		return this.service.get(id);
	}

	@PostMapping("/Add")
	public Tickets addUser(@RequestBody TicketRequest tr) {
		System.out.println("user saved");
		return this.service.create(tr);
	}

	@GetMapping("/search/title")
	public List<Tickets> searchBYtitle(@RequestParam("title") String value) {
		System.out.println(value);
		return this.service.search(value, null, null);
	}

	@GetMapping("/search/creatorId")
	public List<Tickets> searchBYcreatorId(@RequestParam("creatorId") String value) {
		return this.service.search(null, value, null);
	}

	@GetMapping("/search/status")
	public List<Tickets> searchBYstatus(@RequestParam("status") String value) {
		return this.service.search(null, null, value);
	}

	@PatchMapping("/changeStatus")
	public int changeStatus(@RequestParam("id") int id, @RequestParam("status") String status) {
//		 System.out.println(id);
//		 System.out.println(status);
		return this.service.changeStatus(id, status);
	}

	@PutMapping("/update")
	public Tickets update(@RequestBody TicketRequest Tr) {

		return this.service.update(Tr);

	}

}
