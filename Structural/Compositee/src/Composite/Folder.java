
package Composite;

import Component.FileSystem;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystem {

    private String name;

    private List<FileSystem> children = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }


    public void add(FileSystem item) {
        children.add(item);
    }


    public void remove(FileSystem item) {
        children.remove(item);
    }

    @Override
    public void show() {
        show("");
    }

    @Override
    public void show(String indent) {

        System.out.println(indent + "|---- " + name);

        for (FileSystem item : children) {
            item.show(indent + "     ");
        }
    }
}
