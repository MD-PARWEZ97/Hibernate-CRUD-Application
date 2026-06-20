package mapping;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Answer {
	@Id
	private int answerId;
	private String answer;
	
	public Answer() {
		super();
	}
	
	public Answer(int answerId, String answer) {
		super();
		this.answerId=answerId;
		this.answer= answer;
	}	
	
	
	public void setanswerId(int answerId) {
		this.answerId=answerId;
	}
	
	public void setanswer(String answer) {
		this.answer=answer;
	}
	
	public int getanswerId() {
		return answerId;
	}
	
	public String getanswer() {
		return answer;
	}
		
	}

