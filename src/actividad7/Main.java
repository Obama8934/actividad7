package actividad7;

public class Main {

	public static void main(String[] args) {
		
		Manga manga1 = new Manga("lucifer","guillermo",3,1,"Oda");
		
		Manga manga2 = new Manga("canservero","felipino",2,15,"miguel");
		
		AudioLibro audio1 = new AudioLibro("el principito","antoine",4,120,"juan");
		
		AudioLibro audio2 = new AudioLibro("dracula","bear",2,480,"carlos");
		
		manga1.prestar();
        manga1.prestar();

        manga2.prestar();

        audio1.prestar();

        audio2.prestar();
        audio2.devolver();

        audio2.setNarrador("maria");
        
        System.out.println(manga1);
        System.out.println(manga2);
        System.out.println(audio1);
        System.out.println(audio2);
	}
}
