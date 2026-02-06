package FileSystem;

import java.util.ArrayList;
import java.util.Map;

public class FileSystem {
    Directory rootDir = new Directory("/", null);
    Directory currDir = rootDir;

    public void createFolder(String name) {
        if (!currDir.subDirectories.containsKey(name)) {
            currDir.subDirectories.put(name, new Directory(name, currDir));
        }
    }

    public void changeDirectory(String name) {
        if (name.equals("..") && currDir.parent != null) {
            currDir = currDir.parent;
        }
        else if (currDir.subDirectories.containsKey(name)) {
            currDir = currDir.subDirectories.get(name);
        }
    }


    public void createFile(String name,String contents){
        currDir.files.put(name,new File(name,contents));
    }

    public void printTree(Directory dir, String indent) {
        System.out.println(indent + dir.name);

        for (Directory sub : dir.subDirectories.values()) {
            printTree(sub, indent + "    ");
        }

        for (File file : dir.files.values()) {
            System.out.println(indent + "    " + file.name);
        }
    }

    public void listFiles(){
        for (String sub:currDir.subDirectories.keySet()){
            System.out.println("--"+sub);
        }
        for (String file:currDir.files.keySet()){
            System.out.println(file+".txt");
        }

    }

    public void rmFile(String name){
        for(Directory sub:currDir.subDirectories.values()) {
            for (String file : sub.files.keySet()) {
                if (file.equals(name)) {
                    currDir.files.remove(name);
                }
            }
        }
    }

    public void rmFolder(String folder){
        if(folder.equals(currDir.name)){
            currDir=currDir.parent;
            currDir.subDirectories.remove(folder);
        }
        for(Directory directory:currDir.subDirectories.values()){
            if( directory.name.equals(folder)){
                currDir.subDirectories.remove(folder);
            }
            for (Directory subDir:directory.subDirectories.values()){
                if( subDir.name.equals(folder)){
                    subDir.subDirectories.remove(folder);
                }
            }
        }
    }
    public ArrayList<String> find(Directory currDir, String name, ArrayList<String> path) {
        path.add(currDir.name);

        for (File file : currDir.files.values()) {
            if (file.name.equals(name)) {
                return new ArrayList<>(path);
            }
        }

        for (Directory subDir : currDir.subDirectories.values()) {
            ArrayList<String> result = find(subDir, name, path);
            if (result != null) {
                return result;
            }
        }

        path.remove(path.size() - 1);
        return null;
    }




}
