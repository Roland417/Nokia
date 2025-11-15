import java.util.Scanner;

public class Nokia {

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("""
            1. Phonebook
            2. Messages
            3. Chat
            4. Call register
            5. Tones
            6. Settings
            7. Call divert
            8. Games
            9. Calculator
            10. Reminders
            11. Clock
            12. Profiles
            13. Sim services
        """);

        System.out.println("Enter an option:");
        int option = scanner.nextInt();

        switch (option) {

            case 1 -> {
                System.out.println("""
                    1. Search
                    2. Service Nos.
                    3. Add name
                    4. Erase
                    5. Edit
                    6. Assign tone
                    7. Send business card
                    8. Options
                    9. Speed dials
                    10. Voice tags
                """);

                System.out.println("Enter an option:");
                int choice = scanner.nextInt();

                switch (choice) {

                    case 8 -> {
                        System.out.println("""
                            1. Types of view
                            2. Memory status
                        """);
                    }

                   
                }
            }

           
            case 2 -> {
                System.out.println("""
                    1. Write messages
                    2. Inbox
                    3. Outbox
                    4. Picture messages
                    5. Templates
                    6. Smileys
                    7. Message settings
                """);

                System.out.println("Enter an option:");
                int msgOption = scanner.nextInt();

            switch(msgOption){
              
        case 7 -> {
               System.out.println("""

                  1. Set 1^
                  2. Common
                                 """);
                System.out.println("Enter an option:");
                int set = scanner.nextInt();

            switch(set){

         case 1 -> {

              System.out.println("""

                 1. Message centre number
                 2. Messages sent as
                 3. Message validity

                                  """);

             System.out.println("Enter an option:");
             int common = scanner.nextInt();

          switch(common){

        case 2 -> {

            System.out.println("""
              
              1. Delivery reports
              2. Reply via same centre
              3. Character support

                              """);

            System.out.println("Enter an option:");
            int messages = scanner.nextInt();

         switch(messages){

        case 2 -> {

           System.out.println("""

             8. Info service
             9. Voice mailbox number
            10. Service command editor


                              """);

          System.out.println("Enter an option:");
            int chat = scanner.nextInt();

        switch(chat){

       case 3 -> {


           System.out.println("""

            1. Chat

                             """);

        System.out.println("Enter an option:");
            int calls = scanner.nextInt();

        switch(calls){

       case 4 -> {


         System.out.println("""

            1. Missed calls
            2. Received calls
            3. Dialled numbers
            4. Erase recent call lists
            5. Show call duration

                             """);

        System.out.println("Enter an option:");
            int duration = scanner.nextInt();

         switch(duration){

      case 5 -> {

        System.out.println("""

           1. Last call duration
           2. All calls' duration 
           3. Received calls' duration
           4. Dialled calls' duration
           5. Clear timers 


                            """);

     System.out.println("Enter an option:");
            int show_call_costs = scanner.nextInt();   

          switch(show_call_costs){

        case 6 -> {

          System.out.println("""
            
             1. Last call
             2. All calls' cost
             3. Clear counters


                             """);


    System.out.println("Enter an option:");
            int settings = scanner.nextInt();

          switch(settings){

        case 7 -> {


        System.out.println("""

            1. Call cost limit
            2. Show costs in

                           """);

    System.out.println("Enter an option:");
            int prepaid_credit = scanner.nextInt();

         switch(prepaid_credit){

        case 8 -> {

    System.out.println("""

            1. prepaid_credit

                    """);


System.out.println("Enter an option:");
            int tones = scanner.nextInt();

         switch(tones){

        case 5 -> {

    System.out.println("""

            1. Ringing tone
            2. Ringing volume
            3. Incoming call alert
            4. Composer
            5. Message alert tone
            6. Keypad tones
            7. Warning and game tones
            8. Vibrating alert
            9. Screen saver



                       """);

System.out.println("Enter an option:");
            int c_settings = scanner.nextInt();

         switch(c_settings){

        case 1 -> {

    System.out.println("""

            1. Call settings


                       """);

System.out.println("Enter an option:");
            int call_settings = scanner.nextInt();


         switch(call_settings){

        case 1 -> {

     System.out.println("""

            1. Automatic redial
            2. Speed dialling
            3. Call waiting options
            4. Own number sending
            5. Phone line in use
            6. Automatic answer



                        """);


System.out.println("Enter an option:");
            int phone_settings = scanner.nextInt();


            switch(phone_settings){

           case 2 -> {

     System.out.println("""

            1. Language
            2. Cell info display
            3. Welcome note
            4. Network selection
            5. Lights
            6. Confirm SIM service actions



                    """);

System.out.println("Enter an option:");
            int security_settings = scanner.nextInt();

            switch(security_settings){


          case 3 -> {
    
        System.out.println("""

            1. PIN code request
            2. Call barring service
            3. Fixed dialling
            4. Closed user group
            5. Phone security
            6. Change access codes
                        
                             """);


        
System.out.println("Enter an option:");
            int restore_factory_settings = scanner.nextInt();

            switch(restore_factory_settings){

          case 4 -> {


        System.out.println("""

              1. Restore factory settings




                            """);


System.out.println("Enter an option:");
            int call_divert = scanner.nextInt();

            switch(call_divert){

          case 7 -> {

          System.out.println("""

               1. Call divert
                              """);

System.out.println("Enter an option:");
            int games = scanner.nextInt();

            switch(games){

          case 8 -> {


          System.out.println("""


              1. Games
                            """);


System.out.println("Enter an option:");
            int calculator = scanner.nextInt();

            switch(calculator){


          case 9 -> {

         System.out.println("""

               1. Calculator


                            """);


System.out.println("Enter an option:");
            int reminders = scanner.nextInt();


            switch(reminders){
            
           case 10 -> {
          

System.out.println("Enter an option:");
            int clock = scanner.nextInt();


            switch(clock){

          case 11 -> {


        System.out.println("""

              1. Alarm clock
              2. Clock settings
              3. Date setting
              4. Stopwatch
              5. Countdown timer
              6. Auto update of date and time





                          """);


System.out.println("Enter an option:");
            int profiles = scanner.nextInt();


            switch(profiles){

          case 12 -> {


        System.out.println("""

              1. Profiles


                            """);



System.out.println("Enter an option:");
            int sim = scanner.nextInt();


          switch(sim){


        case 13 -> {


        System.out.println("""

            1. SIM services


                           """);



}





}
}

}

}



}

} 





}

}



}






}




}      
}


}

}



}


}



}


}




}


 }
}


}

            
}

}



}

}




}

        

}


}

}

}

}


}
}


}


}


}



}




}

}
}
            

}



}





}






}

                
            }

            
        }
    }
}

