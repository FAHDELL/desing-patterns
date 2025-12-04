import net.fahd.Computer;
import net.fahd.Monitor;
import net.fahd.Tv;
import net.fahd.VgaHdmiAdapter;

public class test {
    public static void main(String[] args) {
        Computer computer = new Computer();
        computer.setVga(new Monitor());
        computer.view("hello bdcc");

        System.out.println("*************************");

        VgaHdmiAdapter adapter = new VgaHdmiAdapter();
        adapter.setHdmi(new Tv());
        computer.setVga(adapter);
        computer.view("hello bdcc");


    }
}
