package src.main.java.binding;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name="Ticket")
@XmlAccessorType(XmlAccessType.FIELD)
public class TicketResponse {

	@XmlAttribute
	private int ticketID;

	private String status;
	
	private Double cost;
	
	private String pnrNumber;
	
	private String name;
	
	private String departFrom;
	
	private String arriveTo;
	
	private String journeyDate;
	


}
