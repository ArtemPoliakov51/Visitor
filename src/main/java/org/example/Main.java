package org.example;

public class Main {
    public static void main(String[] args) {

        File file1 = new File("document.txt", 10);
        File file2 = new File("image.png", 20);
        File file3 = new File("notes.txt", 5);
        File file4 = new File("video.mp4", 100);

        Directory root = new Directory("root");
        Directory subDir = new Directory("subfolder");

        root.add(file1);
        root.add(file2);
        subDir.add(file3);
        subDir.add(file4);
        root.add(subDir);

        SizeCalculatorVisitor sizeVisitor = new SizeCalculatorVisitor();
        root.accept(sizeVisitor);

        System.out.println("Total size: " + sizeVisitor.getTotalSize() + " MB");

        SearchVisitor searchVisitor = new SearchVisitor(".txt");
        root.accept(searchVisitor);

        System.out.println("\nFound .txt files:");
        for (File file : searchVisitor.getFoundFiles()) {
            System.out.println(file.getName());
        }
    }
}