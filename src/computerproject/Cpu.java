
package computerproject;

public class Cpu {
    
    private String Model="";
    private int NumberOfCores=0;
    private double ClockSpeed=0;
    private int AccumulatorRegister=0;
    private int ProgramCount=0;
    
    public Cpu(){
    }

    public Cpu(String Model, int NumberOfCores, double ClockSpeed) {
        this.Model = Model;
        this.NumberOfCores = NumberOfCores;
        this.ClockSpeed = ClockSpeed;
    }

    public void setModel(String Model) {
        this.Model = Model;
    }

    public boolean setNumberOfCores(int NumberOfCores) {
        if(NumberOfCores>0){
        this.NumberOfCores = NumberOfCores;
        return true;}
        return false;
    }

    public boolean setClockSpeed(double ClockSpeed) {
        if(ClockSpeed>0){
        this.ClockSpeed = ClockSpeed;
        return true;}
        
        return false;
    }

    public String getModel() {
        return Model;
    }

    public int getNumberOfCores() {
        return NumberOfCores;
    }

    public double getClockSpeed() {
        return ClockSpeed;
    }

    public int getAccumulatorRegister() {
        return AccumulatorRegister;
    }

    public int getProgramCount() {
        return ProgramCount;
    }

   public void DisplayCPUSpecifications(){
       System.out.println("-----------------------------------------");
       System.out.println("        Display CPU Specifications       ");
       System.out.println("-----------------------------------------");
       System.out.println("Model : "+Model);
       System.out.println("Number Of Cores : "+NumberOfCores); 
       System.out.println("Clock Speed : "+ClockSpeed);
       System.out.println("Accumulator Register : "+AccumulatorRegister);
       System.out.println("ProgramCount : "+ProgramCount);
       System.out.println("-----------------------------------------");
   }
   
   public void ResetCPURegisters(){
    this.ProgramCount = 0;
    this.AccumulatorRegister=0;
   }
   
   public void IncrementProgramCount(){
       this.ProgramCount++;
   }
   
    
    
    
    
}
