
import Composite.Folder;
import Leaf.File;

public class Main {

    public static void main(String[] args) {


        Folder computer = new Folder("Computer");


        Folder documents = new Folder("Documents");

        documents.add(new File("resume.pdf"));
        documents.add(new File("homework.docx"));


        Folder photos = new Folder("Photos");

        photos.add(new File("photo1.jpg"));
        photos.add(new File("photo2.jpg"));


        File music = new File("music.mp3");


        computer.add(documents);
        computer.add(photos);
        computer.add(music);


        System.out.println("COMPUTER FILE SYSTEM:");
        computer.show();
    }
}
