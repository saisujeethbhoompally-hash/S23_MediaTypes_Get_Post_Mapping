package src.main.java.controller;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import src.main.java.binding.Passenger;
import src.main.java.binding.TicketResponse;

@RestController
public class GenericController {

	HashMap hm=new HashMap();
	@PostMapping(value="/passengerLink",
			consumes= {MediaType.APPLICATION_XML_VALUE,
					MediaType.APPLICATION_JSON_VALUE})
	public ResponseEntity<String> postPassengerData(@RequestBody Passenger psg){
		String st="";
				//"Ticket booked successfully";
		TicketResponse t=new TicketResponse();
		t.setArriveTo(psg.getArriveTo());
		t.setDepartFrom(psg.getDepartFrom());
		t.setCost(5000.80);
		t.setJourneyDate(psg.getJourneyDate());
		t.setName(psg.getName());
		t.setPnrNumber("A12345");
		t.setStatus("RAC");
		t.setTicketID(1);
		hm.put("ticketData", t);
		st=t.getPnrNumber();
		return new ResponseEntity(st,HttpStatus.CREATED);
		
	}
	
	@GetMapping(value="/ticketLink/{pnr}",
			produces= {MediaType.APPLICATION_XML_VALUE,
					MediaType.APPLICATION_JSON_VALUE})
	public ResponseEntity<TicketResponse> getTicketData(@PathVariable("pnr") String pnrNumber){
		TicketResponse t=null;
		//HashMap hm=new HashMap();
		if(null!=hm && hm.containsKey("ticketData")) {
			t=(TicketResponse)hm.get("ticketData");
		}
		if(null!=pnrNumber && "A12345".equalsIgnoreCase(pnrNumber))
			return new ResponseEntity(t,HttpStatus.OK);
		else
			return new ResponseEntity(new TicketResponse(),HttpStatus.EXPECTATION_FAILED);
	}
}
