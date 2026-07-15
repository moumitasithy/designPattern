class bicyle {
    private String frame;
    private String gearSystem;
    private String tiretype;

    public void setFrame(String frame) {
        this.frame = frame;
    }

    public void setGearSystem(String gearSystem) {
        this.gearSystem = gearSystem;
    }


    public void settiretype(String tiretype) {
        this.tiretype = tiretype;
    }


    public class BIcycleBuild {
    }
}
interface BicycleBuilder{
    void buildFrame();
    void buildGearSystem();
    void buildtiretype();
     bicyle getresult();
}
class CommuterBuilder implements BicycleBuilder{
    private bicyle Bicycle=new bicyle();
    public void buildFrame(){
        Bicycle.setFrame("Alumium Frame");
    }
     public void buildGearSystem(){
        Bicycle.setGearSystem("Single Speed Gear");
    }
    public void buildTireType(){
        Bicycle.settiretype("Road Tires");
    }
    public bicyle getresult(){
        return this.Bicycle;
    }
}
class MountainBeastBuilder implements BicycleBuilder {
    private bicycle Bicycle = new bicycle();

    @Override
    public void buildFrame() {
        Bicycle.setFrame("Carbon Fiber Frame");
    }

    @Override
    public void buildGearSystem() {
        Bicycle.setGearSystem("12-Speed Gear");
    }

    @Override
    public void buildTireType() {
        Bicycle.setTireType("Off-road Grip Tires");
    }

    @Override
    public bicycle getResult() {
        return this.Bicycle;
    }
}
class BicycleDirector {
    private BicycleBuilder builder;
    public BicycleDirector(BicycleBuilder builder){
        this.builder=builder;
    }
    public void constructBicycle(){
        builder.buildFrame();
        builder.buildtiretype();
        builder.buildGearSystem();
    }
}


public class BIcycleBuild{
    public static void main(String[] args) {
        BicycleBuilder CommuteBuilder=new CommuterBuilder();
        BicycleDirector director1=new BicycleDirector(CommuteBuilder);
        director1.constructBicycle();
        bicyle commutecycle=CommuteBuilder.getresult();
    }
}
