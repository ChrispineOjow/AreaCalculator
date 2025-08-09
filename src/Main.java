import java.util.Scanner;


public class Main {

    private static float calculateAreaOfCircle(float radius ){
        return (float) (Math.PI * Math.pow(radius, 2));
    }

    private static float calculateAreOfRectangle(float length, float width){
        return length * width;
    }

    private static float calculateAreaOfTriangleWithHeight(float base, float height){
        return (height * base) / 2;
    }

    private static float calculateAreaOfTriangleWithoutHeight(float a, float b, float c){
        float semiPerimeter = (a + b + c) / 2;
        return (float)Math.sqrt(semiPerimeter*(semiPerimeter - a)*(semiPerimeter - b)*(semiPerimeter - c));  //This is how we find the area
    }

<<<<<<< HEAD
    // The section above is for the area formulas
    
=======
>>>>>>> 0913cfb (Area Calculator)


    public static void main(String[] args) {


        String [] calculationType = { "circle", "rectangle","triangle" };

        System.out.print("What figure area do you want to calculate : ");
        Scanner input = new Scanner(System.in);
        String nameOfCalculation =  input.nextLine().toLowerCase().trim();



        if(nameOfCalculation.equals("circle")){

            while (true) {
                System.out.print("Do you have Radius Measurement Or Diameter : ");
                String useRadiusOrDiameter = input.nextLine().toLowerCase().trim();


                if (useRadiusOrDiameter.equals("diameter")) {
                    System.out.print("Input Diameter (cm): ");
                    float diameter = input.nextFloat();
                    input.nextLine();
                    float radius = diameter / 2;
                    float circleArea = calculateAreaOfCircle(radius);
                    System.out.println("Area (cm) = " + circleArea);
                    break;

                }
                else if (useRadiusOrDiameter.equals("radius")) {

                    System.out.print("Input Radius (cm) : ");
                    float radius = input.nextFloat();
                    input.nextLine();
                    float circleArea = calculateAreaOfCircle(radius);
                    System.out.println("Area (cm) = " + circleArea);
                    break;

                }
                else {

                        System.out.println("Enter Either Radius or Diameter!!!");

                }
            }
        }
        else if (nameOfCalculation.equals("rectangle")) {
            float length;
            float width;

            System.out.print("Input the Length (cm) : ");
            length = input.nextFloat();
            input.nextLine();
            System.out.print("Input the Width (cm) : ");
            width = input.nextFloat();
            input.nextLine();
            float areaOfRectangle = calculateAreOfRectangle(length, width);
            System.out.print("Area (cm) = " + areaOfRectangle);
        }
        else if (nameOfCalculation.equals("triangle")) {

            while (true) {
                System.out.print("Does the triangle have height(Yes / No) : ");
                String triangleHeightOption = input.nextLine().trim().toLowerCase();


                if (triangleHeightOption.equals("yes")) {
                    System.out.print("Enter base (cm) : ");
                    float base = input.nextFloat();
                    input.nextLine();
                    System.out.print("Enter height (cm) : ");
                    float height = input.nextFloat();
                    input.nextLine();

                    float areaOfTriangle = calculateAreaOfTriangleWithHeight(base,height);
                    System.out.println("Area (cm) = " + areaOfTriangle);
                    break;

                }
                else if (triangleHeightOption.equals("no")) {

                    System.out.print("Enter a (cm) : ");
                    float a = input.nextFloat();
                    input.nextLine();

                    System.out.print("Enter b (cm) : ");
                    float b = input.nextFloat();
                    input.nextLine();

                    System.out.print("Enter c (cm) : ");
                    float c = input.nextFloat();
                    input.nextLine();

                    float areaOfTriangle = calculateAreaOfTriangleWithoutHeight(a,b,c);
                    System.out.println("Area (cm) = " + areaOfTriangle);
                    break;

                }
                else {

                    System.out.println("Enter if you have height or not");

                }
            }
        }
        else {
            System.out.println("The Formula you are looking for is not updated into the program yet we have the following ones check again later to see if it is updated :  ");
            for(String name:calculationType){

                System.out.println(name);

            }

        }

        input.close();
    }

}




