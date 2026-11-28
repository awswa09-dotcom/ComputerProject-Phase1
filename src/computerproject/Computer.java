 
package computerproject;
 
public class Computer {
    enum PowerStatus {
    PowerOn,
    PowerOff
    }
     private String Name;
     private Cpu cpu;
     private RAM ram;
     private Storage storage;
     private PowerStatus Power;
             
    public Computer(){
         Power = PowerStatus.PowerOff;
    }

    public Computer(String Name, Cpu cpu, RAM ram, Storage storage, PowerStatus Power) {
        this.Name = Name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.Power = Power;
    }

    public String getName() {
        return Name;
    }

    public Cpu getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public void setCpu(Cpu cpu) {
        this.cpu = cpu;
    }

    public void setRam(RAM ram) {
        this.ram = ram;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }
    
    public void PowerOn(){
    this.Power = PowerStatus.PowerOn;
    }
    
    public void ShutDown(){
    this.Power = PowerStatus.PowerOff;
    }
    public boolean IsPowerOn(){
    return Power == PowerStatus.PowerOn; 
    }
    
    public void DisplayCurrentPowerStatus(){
    if(Power==PowerStatus.PowerOn){
        System.out.println("The Computer is on");
    }
    else{
        System.out.println("The Computer is off");
    }
    }
    
    public void DisplayComputerSpecifications(){
          System.out.println("-----------------------------------------");
          System.out.println("       Display Computer Information      ");
          System.out.println("-----------------------------------------");
          System.out.println("Name : " + Name); 
          System.out.println("*****************************************");
          this.cpu.DisplayCPUSpecifications();
           System.out.println("*****************************************");
          this.ram.DisplayMemoryInformation();
           System.out.println("*****************************************");
          this.storage.DisplaySpecifications(); 
          System.out.println("-----------------------------------------");
    }
    
    

    
}
