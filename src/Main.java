public static void main(String[]args){
    // Assigning initial values , presenting Eath weight and Mar gravity
    float earthWeightTakavada = 59.05f;
    System.out.println("Earth Weight: "+ earthWeightTakavada + "kg");
    //Calculate weight on Mars weight (float) which is Mars weight multiply by Earth weight
    float marsWeightTakavada = earthWeightTakavada * 0.38f;
    System.out.println("Mars Weight: "+ marsWeightTakavada + "kg");
    //Assign result to double and correcting it to 4 decimal places as required
    double marsWeightdoubleTakavada = marsWeightTakavada;
    System.out.println("Mars Weight: "+ marsWeightdoubleTakavada + "kg");
    System.out.printf("Mars Weight:%.4f kg%n", marsWeightdoubleTakavada);
    // Cast double to int,this is converting the double value into an integer, removing the decimal part
    int marsWeightintTakavada = (int) marsWeightdoubleTakavada;
    System.out.println("Mars Weight:"+ marsWeightintTakavada + "kg");
    // Cast int to char,the integer value is converted into a character using ASCII where l got 52 which is R
    char marsWeightcharTakavada = (char) marsWeightintTakavada;
    System.out.println("Mars Weight:"+ marsWeightcharTakavada + "kg");
    //Math operation on characters and store in integer, here I add 30 to char value and store the result in an integer.
    int resultintTakavada = marsWeightcharTakavada + 30;
    System.out.println("Math operation on mars weight:" + resultintTakavada + "kg");

}
