package uz.pdp.service;


import uz.pdp.modul.LuxuryRoom;
import uz.pdp.modul.StandardRoom;
import uz.pdp.modul.Suite;
import uz.pdp.util.Input;




public class HotelService {
private static  StandardRoom[] standardRooms =new StandardRoom[100];
private static LuxuryRoom[] luxuryRooms=new LuxuryRoom[100];
private static  Suite[] suites=new Suite[100];
private static int  StandardRoomCount=0;
private static int LuxuryRoomCount=0;
private static int SuiteCount=0;

   public static void createStandardRoom(){
       int id= Input.number(" ID ENTER >>>");
       double  floorNumber=Input.number(" ENTER FLOOR NUMBER >>>>>");
       Integer pricePerNight=Input.number("ENTER  PRICE PER NIGHT >>>");
       boolean isAvailable=Input.test(" ENTER IS AVAIABLE  (true/false)");
       int bedCount=Input.number(" ENTER BED COUNT >>>");
       boolean hasTV=Input.test(" ENTER IS AVAILABLE >>>>");
       standardRooms[StandardRoomCount++]=new StandardRoom(floorNumber,id,
               isAvailable,pricePerNight,bedCount,hasTV);
       System.out.println(" STANDART ROOM ADDED SECCESSFULY >>>>>");
    }

public static void createLuxuryRoom(){
     int id=Input.number(" ENTER ID >>>>") ;
     double floorNumber=Input.number(" ENTER FLOOR NUMBER >>>");
     Integer pricePerNight=Input.number(" ENTER PER NIGHT >>>>");
     boolean isAvailable=Input.test(" ENTER IS AVIABLE >>>>");
    boolean hasJacuzzi=Input.test(" ENTER HAS JALUZE >>>");
     boolean hasMiniBar=Input.test(" ENRER HAS MINE BAR >>>>");
     String viewType=Input.str(" ENTER VIEW TYPE >>>>");
     luxuryRooms[LuxuryRoomCount++]=new LuxuryRoom(floorNumber,id,isAvailable,
             pricePerNight,hasJacuzzi,hasMiniBar,viewType);
    System.out.println(" LUXSERY ROOM  ADDED >>>>");
}
public static void createSuite(){
     int id=Input.number(" ENTER ID >>>>");
     double floorNumber=Input.number(" ENTER  FLOOR NUMBER >>>>");
     Integer pricePerNight=Input.number(" ENTER PER NIGHT  PRICE >>>");
      boolean isAvailable=Input.test(" ENTER IS AVIABLE >>>>>") ;
    int roomCount=Input.number(" ENTER ROOM COUNT >>>>");
     double areaInSqm=Input.number(" ENTER AREA IN SQM >>>");
     boolean hasKitchen=Input.test(" ENTER HAS KIRTEN >>>>");
     suites[ SuiteCount++]=new Suite(floorNumber,id,isAvailable,pricePerNight,
             areaInSqm,hasKitchen,roomCount);
    System.out.println(" SUIT ROOM ADDED >>>> ");


}

public static void showStandardRoomList(){
       if( StandardRoomCount==0){
           System.out.println(" STANDART ROOM NOT FOUND >>>> ");
           return;
       }
    for (int i = 0; i < StandardRoomCount; i++) {
        System.out.println(standardRooms[i]);
    }
}
public static void showLuxuryRoomList(){
       if (LuxuryRoomCount==0 ){
           System.out.println("LUXSERY ROOM NOT FOUND >>>> ");
           return;
       }
    for (int i = 0; i < LuxuryRoomCount; i++) {
        System.out.println(luxuryRooms[i]);
    }
}
public static void showSuiteList(){
       if (SuiteCount==0 ){
           System.out.println(" SUITE ROOM NOT FOUND >>>>>");
           return;
       }
    for (int i = 0; i < SuiteCount; i++) {
        System.out.println(suites[i]);
    }
}

public static void updateStandardRoom(){
    int id =Input.number(" ENTER ID >>>");
    for (int i = 0; i <StandardRoomCount ; i++) {
        if (standardRooms[i].getId() == id){
            double newfloorNumber = Input.number("NEW FLOOR NUMBER >>> ");
            int newpricePerNight = Input.number("NEW PRICE >>> ");
            boolean newisAvailable = Input.test("IS AVAILABLE >>> ");
            int newbedCount=Input.number(" ENTER BED COUNT >>>>");
            boolean newhasTV=Input.test(" ENTER HAS TV >>>>");
            standardRooms[i].setFloorNumber(newfloorNumber);
            standardRooms[i].setPricePerNight(newpricePerNight);
            standardRooms[i].setAvailable(newisAvailable);
            standardRooms[i].setBedCount(newbedCount);
            standardRooms[i].setHasTV(newhasTV);
            System.out.println(" STANDART ROOM UPDATE >>>>");
        }
        else
        {
            System.out.println(" STANDART ROOM NOT FOUND >>>>");
        }


    }
}
public static void updateLuxuryRoom(){
       int id =Input.number(" ENTER ID >>>");
    for (int i = 0; i <LuxuryRoomCount ; i++) {
        if ( luxuryRooms[i].getId()==id){
            double newfloorNumber = Input.number("NEW FLOOR NUMBER >>> ");
            int newpricePerNight = Input.number("NEW PRICE >>> ");
            boolean newIsAvailable = Input.test("IS AVAILABLE >>> ");
            boolean newHasJacuzzi = Input.test("HAS JACUZZI >>> ");
            boolean newhasMiniBar = Input.test("HAS MINI BAR >>> ");
            String newviewType = Input.str("VIEW TYPE >>> ");
            luxuryRooms[i].setFloorNumber(newfloorNumber);
            luxuryRooms[i].setPricePerNight(newpricePerNight);
            luxuryRooms[i].setAvailable(newIsAvailable);
            luxuryRooms[i].setHasJacuzzi(newHasJacuzzi);
            luxuryRooms[i].setHasMiniBar(newhasMiniBar);
            luxuryRooms[i].setViewType(newviewType);
            System.out.println(" LUXURY ROOM ADDED >>>>");
        }else {
            System.out.println(" LUXURY ROOM NOT FOUND >>>>");
        }

    }
}
public static void updateSuite(){
       int id=Input.number(" ENTER ID NOMBER >>>>");
    for (int i = 0; i < SuiteCount; i++) {
        if ( suites[i].getId()==id){
            double newfloorNumber = Input.number("NEW FLOOR NUMBER >>> ");
            int newpricePerNight = Input.number("NEW PRICE >>> ");
            boolean newIsAvailable = Input.test("IS AVAILABLE >>> ");
            int newroomCount=Input.number(" ENTER ROOM COUNT >>>");
            double newareaInSqm=Input.number(" ENTER IN SQM >>>");
            boolean newhasKitchen=Input.test(" ENTER TRUE FALSE >>>>");
            suites[i].setFloorNumber(newfloorNumber);
            suites[i].setPricePerNight(newpricePerNight);
            suites[i].setAvailable(newIsAvailable);
            suites[i].setRoomCount(newroomCount);
            suites[i].setAreaInSqm(newareaInSqm);
            suites[i].setHasKitchen(newhasKitchen);
            System.out.println(" SUITE  ADDED >>>>");
        }else {
            System.out.println(" SUITE NOT FOUND >>>>>>");
        }

    }

}
public static void deleteStandardRoom(){
       int id=Input.number(" ENTER DELETE ID >>>>");
    for (int i = 0; i <StandardRoomCount ; i++) {
        if ( standardRooms[i]!=null&& standardRooms[i].getId()==id){
            for (int j = 0; j < StandardRoomCount-1; j++) {
                standardRooms[j]=standardRooms[j+1];
            }
            StandardRoomCount--;
            System.out.println(" STANDART ROOM DELETE >>>>");
            return;
        }

    }
    System.out.println(" STANDART ROOM NOT FOUND >>>>");
}
public static void deleteLuxuryRoom(){
       int id=Input.number(" ENTER ID NOMBER >>>>");
    for (int i = 0; i < LuxuryRoomCount; i++) {
        if ( luxuryRooms[i].getId()==id){
            for (int j = 0; j < LuxuryRoomCount-1; j++) {
               luxuryRooms[i]=luxuryRooms[j+1];
            }
            LuxuryRoomCount--;
            System.out.println( " LUXURY ROOM DELETE");
        }
    }
    System.out.println( " ROOM NOT FOUND >>>>>");
}

public static void deleteSuite(){
       int id=Input.number(" ENTER ID NUMBER >>>>");
    for (int i = 0; i < SuiteCount; i++) {
        if ( suites[i].getId()==id){
            for (int j = 0; j <  SuiteCount-1; j++) {
                suites[i]=suites[j+1];
            }
            SuiteCount--;
            System.out.println(" SUITE DELETED >>>>");
        }

    }
    System.out.println( " ROOM NOT FOUND >>>>>");
}

public static void showAllAvailableRooms(){
    System.out.println(" SHOW ALL AVAIABLE ROOM >>>>");
    for (int i = 0; i < StandardRoomCount; i++) {
       if( standardRooms[i]!=null&&standardRooms[i].isAvailable()){
           System.out.println(standardRooms[i]);
       }
    }
    for (int i = 0; i < LuxuryRoomCount; i++) {
        if ( luxuryRooms[i]!=null&& luxuryRooms[i].isAvailable()){
            System.out.println(luxuryRooms[i]);
        }

    }
    for (int i = 0; i < SuiteCount; i++) {
        if( suites[i]!=null&&suites[i].isAvailable()){
            System.out.println(suites[i]);
        }

    }
}
   public static void showStatistics(){
       int avaiableCount=0;
       int occupaedCount=0;
       int totalIncom=0;
       for (int i = 0; i < StandardRoomCount; i++) {
           if ( standardRooms[i]==null){
               totalIncom+=standardRooms[i].getPricePerNight();
               if ( standardRooms[i].isAvailable()){
                   avaiableCount++;
               }else {
                   occupaedCount++;
               }
           }
       }
       for (int i = 0; i < LuxuryRoomCount; i++) {
           if ( luxuryRooms[i]!=null){
               totalIncom+=luxuryRooms[i].getPricePerNight();
               if ( luxuryRooms[i].isAvailable()){
                   avaiableCount++;
               }else{
                   occupaedCount++;
               }
           }
       }
       for (int i = 0; i < SuiteCount; i++) {
           if ( suites[i]==null){
               totalIncom+=suites[i].getPricePerNight();
               if ( suites[i].isAvailable()){
                   avaiableCount++;
               }else {
                   occupaedCount++;
               }
           }
       }

       int totalRoom=StandardRoomCount+LuxuryRoomCount+SuiteCount;
       System.out.println("STANDART ROOMS >>>>" + StandardRoomCount);
       System.out.println(" LUXURY ROOMS >>>>" + LuxuryRoomCount);
       System.out.println(" SUITE >>>" +SuiteCount);
       System.out.println(" TOTAL ROOM >>>>" + totalRoom);
       System.out.println(" AVIABLE ROOMS >>>" + avaiableCount);
       System.out.println(" OCCUPAID ROOMS >>>" + occupaedCount);
       System.out.println(" DAILY INCOM >>>>" + totalIncom);
   }











}
