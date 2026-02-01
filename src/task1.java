public class task1 {
    public void Log(String type, String message) {
        switch (type) {
            case ("ERROR"):
                System.out.println("ERROR: " + message);
                break;
            case ("WARNING"):
                System.out.println("WARNING: " + message);
                break;
            case ("INFO"):
                System.out.println("INFO: " + message);
                break;
        }
    }
}
