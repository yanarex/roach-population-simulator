/**************************************************************************

 * @By: Tony Arrington

 * @Lab: 12

 * @CSE 1001 Fund Software, Fall 2022

 * @Date: 10/18/2022

 * @Description: Simulates roaches reporductions with a predator eating them

 * **************************************************************************/
 import java.util.Scanner; 
 public class  RoachAndFrogFun {
	 public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		double houseVolume, population, totalBugVolume, FrogPop, roachVol, FrogVol2;
		System.out.println("\nHouse info");   
		System.out.print("Enter total house volume (cubic feet): ");        
		houseVolume = scan.nextDouble();
		System.out.println("\nRoach info"); 
		System.out.print("Enter initial number of roaches: ");
		population = scan.nextDouble();
		System.out.print("Enter the volume of each roach: ");
		final double ONE_BUG_VOLUME = scan.nextDouble();
		roachVol = ONE_BUG_VOLUME;
		System.out.print("Now enter the rate at which the roaches populate: ");
		final double GROWTH_RATE = scan.nextDouble();
		System.out.println("\nFrog info");
		System.out.print("Enter initial number of Frogs: "); 
		FrogPop = scan.nextDouble();
		System.out.print("Enter the volume of each Frog: ");
		final double FrogVol = scan.nextDouble();
		FrogVol2 = FrogVol;
		System.out.print("Now enter the rate at which the Frogs populate: ");
		final double FROG_GROWTH_RATE = scan.nextDouble();
		System.out.print("How many roaches can a single frog eat per week?: ");
		final double FROG_EAT = scan.nextDouble();
		System.out.println();
		System.out.println("House volume: " + houseVolume + " cubic feet");
		System.out.println("Initial roach population: " + population);		
		System.out.println("Roach roach volume: " + ONE_BUG_VOLUME); 
		System.out.println("Roach roach population rate:  " + GROWTH_RATE); 
		System.out.println("Initial frog population: " + FrogPop);		
		System.out.println("Roach frog volume: " + FrogVol); 
		System.out.println("Roach frog population rate:  " + FROG_GROWTH_RATE); 
		System.out.println();
		int countWeeks = 0;
		totalBugVolume = (population * ONE_BUG_VOLUME) + (FrogPop * FrogVol);
		while (totalBugVolume < houseVolume && population > 0) {
			System.out.println("\nWeek " + (countWeeks+1));
			// The Frogs eat the roaches first
			population = population - (FrogPop * FROG_EAT);
			// If there are 0 roaches left in the house the simulation ends
			System.out.println("The frogs ate " + (int)(FrogPop * FROG_EAT) + " roaches this week.");
			if (population < 0){
				System.out.println("The frogs just ate all the roaches :(");
				System.out.println("The house will be roach free in " + (countWeeks+1) + " weeks.");
				System.out.println("There will be " + (int)FrogPop + " frogs.");
				System.out.println("They will fill " + (FrogPop * FrogVol) + " cubic feet.");
				System.exit(0);
			}
			// The roaches then breed
			population = population + (GROWTH_RATE * population);
			System.out.print("There are " + (int)population + " roaches in the house");
			roachVol = population*ONE_BUG_VOLUME;
			System.out.println(" and they fill " + roachVol + " cubic feet.");
			// The Frogs then breed
			FrogPop = FrogPop + (FROG_GROWTH_RATE * FrogPop);
			System.out.print("There are " + (int)FrogPop + " frogs in the house");
			FrogVol2 = FrogPop*FrogVol;
			System.out.println(" and they fill " + FrogVol2 + " cubic feet.");
			// Both the frogs and roaches volumes together
			totalBugVolume = (population * ONE_BUG_VOLUME) + (FrogPop * FrogVol);
			System.out.println("Together they fill " + totalBugVolume + " cubic feet.");
			System.out.println("");
			countWeeks++;
		}
		System.out.println();
		System.out.println("The house will be filled in " + (countWeeks+1) + " weeks.");
		System.out.println("There will be " + (int)population + " roaches.");
		System.out.println("There will be " + (int)FrogPop + " frogs.");
		System.out.println("They both will fill " + totalBugVolume + " cubic feet.");
	}
 }