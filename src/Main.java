import uz.pdp.service.HotelService;
import uz.pdp.util.Input;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(" <<< HOTEL MENEJMENT >>>>");
        while ( true){
            System.out.println("""
                    1 CREATE STANDART ROOM >>>
                    2 CREATE LUXURY ROOM >>>
                    3 CREATE SUITE >>>>
                    4 SHOW ALL STANDART ROOMS >>>
                    5 SHOW ALL LUXURY ROOM >>>
                    6 SHOW ALL SUITE >>>
                    7 UPDATE STANDART ROOM >>>>
                    8 UPDATE STANDART ROOM >>>
                    9 UPDATE SUITE ROOM >>>>
                    10 DELETE STANDART ROOM >>>>
                    11 DELETE LUXARY ROOM >>>>
                    12 DELETE SUITE ROOM >>>
                    0 EXIT >>>>
                    """);
            int choice = Input.number(" CHOICE OPTION  >>>>");
            switch (choice){
                case 1 -> HotelService.createStandardRoom();
                case 2 -> HotelService.createLuxuryRoom();
                case 3 -> HotelService.createSuite();

                case 4 -> HotelService.showStandardRoomList();
                case 5 -> HotelService.showLuxuryRoomList();
                case 6 -> HotelService.showSuiteList();

                case 7 -> HotelService.updateStandardRoom();
                case 8 -> HotelService.updateLuxuryRoom();
                case 9 -> HotelService.updateSuite();

                case 10 -> HotelService.deleteStandardRoom();
                case 11 -> HotelService.deleteLuxuryRoom();
                case 12 -> HotelService.deleteSuite();

                case 13 -> HotelService.showAllAvailableRooms();
                case 14 -> HotelService.showStatistics();

                case 0 -> {
                    System.out.println("Program finished!");
                    return;
                }

                default -> System.out.println("Wrong option!");
            }
        }
    }




}