package controller;
import pilhastring.PilhaString;
public class Controller {
	PilhaString p = new PilhaString();
	public Controller() {
		super();
	}
	
	public void InvertePalavra(String PalavraOG) {
		String PalavraInvertida = "";
		String OG = PalavraOG;
		String[] carac = PalavraOG.split("");
		
		for(int i = 0;i < carac.length; i++) {
			p.push(carac[i]);		
		}
		
		while(p.isEmpty()==false) {
			try {
				String l = p.pop();
				PalavraInvertida = PalavraInvertida + l;
			}catch(Exception e){
				e.printStackTrace();
			}
		}
	
		System.out.println(comparaPalavras(OG,PalavraInvertida));
	}
	
	
	
	public boolean comparaPalavras(String OG,String Invertida) {
		if(OG.equals(Invertida)) {
			return true;
		}else {
			return false;
		}
	}
}


