
    package computerproject;


    public class Printer implements Connectable{
        private String Name;
        private boolean IsConnected;
        
        
        public Printer(String Name) {
            this.Name = Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }
        
        @Override
        public String getName() {
            return Name;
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
