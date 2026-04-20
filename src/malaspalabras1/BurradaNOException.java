package malaspalabras1;

public class BurradaNOException extends RuntimeException{

	private String msg;

	public BurradaNOException(String msg) {
		super("Error no se permite lenguaje obseno:  "+msg);
		this.msg = msg;
	}
	public String getmsg() {
		return msg;
	}

}
