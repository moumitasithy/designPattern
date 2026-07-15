 class HolidayPackage {
    private String flight;
    private String hotel;
    private String dailyActivity;

    // Setters used by the Builder
    public void setFlight(String flight) { this.flight = flight; }
    public void setHotel(String hotel) { this.hotel = hotel; }
    public void setDailyActivity(String dailyActivity) { this.dailyActivity = dailyActivity; }

    @Override
    public String toString() {
        return "HolidayPackage [Flight=" + flight + ", Hotel=" + hotel + ", Activity=" + dailyActivity + "]";
    }
}
  interface HolidayPackageBuilder {
     void buildFlight();
     void buildHotel();
     void buildDailyActivity();
     HolidayPackage getResult();
 }
 class RelaxationPackageBuilder implements HolidayPackageBuilder {
     private HolidayPackage holidayPackage = new HolidayPackage();

     @Override
     public void buildFlight() {
         holidayPackage.setFlight("Business Class Flight");
     }

     @Override
     public void buildHotel() {
         holidayPackage.setHotel("5-Star Resort");
     }

     @Override
     public void buildDailyActivity() {
         holidayPackage.setDailyActivity("Spa Treatment");
     }

     @Override
     public HolidayPackage getResult() {
         return this.holidayPackage;
     }
 }
 class AdventurePackageBuilder implements HolidayPackageBuilder {
     private HolidayPackage holidayPackage = new HolidayPackage();

     @Override
     public void buildFlight() {
         holidayPackage.setFlight("Economy Flight");
     }

     @Override
     public void buildHotel() {
         holidayPackage.setHotel("Mountain Cabin");
     }

     @Override
     public void buildDailyActivity() {
         holidayPackage.setDailyActivity("Hiking Tour");
     }

     @Override
     public HolidayPackage getResult() {
         return this.holidayPackage;
     }
 }
  class TravelAgencyDirector {
     private HolidayPackageBuilder builder;

     public TravelAgencyDirector(HolidayPackageBuilder builder) {
         this.builder = builder;
     }

     public void constructPackage() {
         builder.buildFlight();
         builder.buildHotel();
         builder.buildDailyActivity();
     }
 }
 public class Main {
     public static void main(String[] args) {
         // 1. Build a Relaxation Package
         HolidayPackageBuilder relaxationBuilder = new RelaxationPackageBuilder();
         TravelAgencyDirector director1 = new TravelAgencyDirector(relaxationBuilder);
         director1.constructPackage();
         HolidayPackage relaxationPkg = relaxationBuilder.getResult();
         System.out.println("Relaxation Package Created:\n" + relaxationPkg + "\n");

         // 2. Build an Adventure Package
         HolidayPackageBuilder adventureBuilder = new AdventurePackageBuilder();
         TravelAgencyDirector director2 = new TravelAgencyDirector(adventureBuilder);
         director2.constructPackage();
         HolidayPackage adventurePkg = adventureBuilder.getResult();
         System.out.println("Adventure Package Created:\n" + adventurePkg);
     }
 }