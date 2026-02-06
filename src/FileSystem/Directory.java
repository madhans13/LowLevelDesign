package FileSystem;

import java.util.HashMap;
import java.util.Map;

public class Directory {
    String name;
    Directory parent;

    Map<String, Directory> subDirectories = new HashMap<>();
    Map<String, File> files = new HashMap<>();

    public Directory(String name, Directory parent) {
        this.name = name;
        this.parent = parent;
    }
}
