package check;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@ToString
@NoArgsConstructor

public class CharacterDTO {
	private String job;
	private String occu;
	private String main_stat;
	private int vo;
	
	public CharacterDTO(String job, String occu, String main_stat) {
		super();
		this.job = job;
		this.occu = occu;
		this.main_stat = main_stat;
	}
	
	
	
	

}
