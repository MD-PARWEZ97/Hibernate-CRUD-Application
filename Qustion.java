package mapping;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class Qustion {
	@Id
	private int qustionId;
	private String qustion;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "answer_answerId")
	private Answer answer;
	
	
	public Qustion() {
		super();
	}

	public Qustion(int qustionId, String qustion) {
		super();
		this.qustionId = qustionId;
		this.qustion = qustion;
	}


	public int getQustionId() {
		return qustionId;
	}


	public void setQustionId(int qustionId) {
		this.qustionId = qustionId;
	}


	public String getQustion() {
		return qustion;
	}


	public void setQustion(String qustion) {
		this.qustion = qustion;
	}

	public void setAnswer(Answer answer) {
		this.answer=answer;
	}
	
	public Answer getAnswer() {
		return answer;
	}
	
	
}
