package check;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@ToString
public class QuestDTO {
	private String type;
	private String name;
	private String job;

	public QuestDTO(String type, String name) {
		super();
		this.type = type;
		this.name = name;
	}

	public QuestDTO(String job) {
		super();
		this.job = job;
	}
	
	
	
	

}
