package FileSystem;

import FileSystem.FileSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class FileView {

    public static void main(String[] args) {

        FileSystem fs = new FileSystem();
        Scanner sc = new Scanner(System.in);

        System.out.println("Simple File System");
        System.out.println("Commands: mkdir, cd, touch, ls, tree, rm, rmf, find, exit");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();

            if (input.equals("exit")) break;

            String[] parts = input.split(" ");

            switch (parts[0]) {

                case "mkdir":
                    fs.createFolder(parts[1]);
                    break;

                case "cd":
                    fs.changeDirectory(parts[1]);
                    break;

                case "touch":
                    fs.createFile(parts[1], "");
                    break;

                case "ls":
                    fs.listFiles();
                    break;

                case "tree":
                    fs.printTree(fs.rootDir, "");
                    break;

                case "rm":
                    fs.rmFile(parts[1]);
                    break;

                case "rmf":
                    fs.rmFolder(parts[1]);
                    break;

                case "find":
                    ArrayList<String> path = new ArrayList<>();
                    ArrayList<String> result =
                            fs.find(fs.rootDir, parts[1], path);

                    if (result != null) {
                        System.out.println(String.join("/", result));
                    } else {
                        System.out.println("File not found");
                    }
                    break;

                default:
                    System.out.println("Invalid command");
            }
        }
    }
}
