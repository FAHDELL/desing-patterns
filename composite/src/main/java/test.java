import file.system.File;
import file.system.Folder;

public class test {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        root.addChild(new File("pom.xml"));
        root.addChild(new File(".git"));
        Folder src = (Folder) root.addChild(new Folder("src"));
        src.addChild(new File("README.MD"));
        Folder java = (Folder) src.addChild(new Folder("java"));
        src.addChild(new Folder("test"));
        java.addChild(new File("main.ja"));
        Folder ressources = (Folder) root.addChild(new Folder("ressources"));
        root.print();
    }
}
