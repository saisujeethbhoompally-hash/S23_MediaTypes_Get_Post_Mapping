package src.main.java.binding;

import java.time.LocalDateTime;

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
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Passenger {

	@XmlAttribute
	private String name;
	
	private String emailID;
	
	private Long phoneNumber;
	
	private String departFrom;
	
	private String arriveTo;
	
	private String journeyDate;
	
	private String trainNumber;
}
