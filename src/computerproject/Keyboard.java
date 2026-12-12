
package computerproject;

public class Keyboard implements Connectable {

    private String Name;
    private boolean IsWireless;
    private boolean IsConnected;

    public Keyboard(String Name, boolean IsWireless) {
        this.Name = Name;
        this.IsWireless = IsWireless;
        this.IsConnected = false;
    }
     
    @Override
    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public boolean isWireless() {
        return IsWireless;
    }

    public boolean isConnected() {
        return IsConnected;
    }

    @Override
    public void Connect() {
        if (IsConnected) {
            System.out.println(Name + " is already connected!");
            return;
        }

        IsConnected = true;
        System.out.println(Name + " Connected Successfully!");
    }

    @Override
    public void Disconnect() {
        if (!IsConnected) {
            System.out.println(Name + " is already disconnected!");
            return;
        }

        IsConnected = false;
        System.out.println(Name + " Disconnected Successfully!");
    }
}
