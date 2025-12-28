public class Main {
    public static void main(String[] args) {
        //Task: Student Profile & Type Casting

        // int age → student age
       // double height → student height (in meters)
       /// boolean isStudent → student status


       // Age: 12
       // Height: 1.58
       // Is student: true
    // Qeyd deyerleri alt-alta gostere bilerdim amma
        int age = 22;
        double height = 61;
        boolean isStudent = false;

        System.out.println(
                "Age: " + age +
                        ", Height: " + height +
                         ", isStudent: " + isStudent
        );
    //Step 3: Implicit Type Casting (int → double)
//        int points = 85;
//        double pointsDouble = points;
//        System.out.println("Points: " + points +
//                " pointsDouble: "+pointsDouble);

    //Step 4: Explicit Type Casting (double → int)
         double averageScore = 92.7;
         int finalScore = (int) averageScore;
         System.out.println( "averageScore: "+ averageScore
                 + " Final Score: " + finalScore);
    }
}