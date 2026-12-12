
import Factory.DocumentFactory;
import Model.Document;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {


        Document original = new Document(
                1,
                "Java Programming",
                "Java dasturlash tili haqida",
                "Ibrohim",
                new ArrayList<>(List.of("Java", "Programming", "OOP"))
        );


        DocumentFactory<Document> factory =
                new DocumentFactory<>(original);


        Document document1 = factory.cloneDocument();
        Document document2 = factory.cloneDocument();


        document1.setTitle("Spring Boot");
        document1.setContent("Spring Boot framework haqida");
        document1.getTags().add("Spring");


        document2.setTitle("Database");
        document2.setContent("Ma'lumotlar bazasi haqida");
        document2.getTags().add("PostgreSQL");


        System.out.println("ORIGINAL DOCUMENT:");
        System.out.println(original);

        System.out.println("\nFIRST CLONE:");
        System.out.println(document1);

        System.out.println("\nSECOND CLONE:");
        System.out.println(document2);


        System.out.println("\nOBJECT COMPARISON:");

        System.out.println("Original == Clone 1: "
                + (original == document1));

        System.out.println("Original == Clone 2: "
                + (original == document2));

        System.out.println("Clone 1 == Clone 2: "
                + (document1 == document2));


        System.out.println("\nDEEP COPY CHECK:");

        System.out.println("Original tags: "
                + original.getTags());

        System.out.println("Clone 1 tags: "
                + document1.getTags());

        System.out.println("Clone 2 tags: "
                + document2.getTags());
    }
}
