/**************************************************************************

 * @By: Tony Arrington

 * @Lab: 12

 * @CSE 1001 Fund Software, Fall 2022

 * @Date: 10/18/2022

 * @Description: Checks to see if a year is a leap year

 * **************************************************************************/
 import java.util.Scanner; 
 public class RoachFun {
	 public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		double houseVolume, population, totalBugVolume;
		System.out.print("Enter total house volume (cubic feet): ");        
		houseVolume = scan.nextDouble();
		System.out.print("Enter initial number of roaches: ");
		population = scan.nextDouble();
		System.out.print("Enter the volume of each roach: ");
		final double ONE_BUG_VOLUME = scan.nextDouble();
		System.out.print("Now enter the rate at which the roaches populate: ");
		final double GROWTH_RATE = scan.nextDouble();
		System.out.println();
		System.out.println("House volume: " + houseVolume + " cubic feet");
		System.out.println("Initial population: " + population);		
		System.out.println("Roach volume: " + ONE_BUG_VOLUME); 
		System.out.println("Roach population rate:  " + GROWTH_RATE); 
		System.out.println();
		int countWeeks = 0;
		totalBugVolume = population * ONE_BUG_VOLUME;
		while (totalBugVolume < houseVolume) {
			System.out.println("Week " + countWeeks);
			System.out.print("There are " + (int)population + " roaches in the house");
			System.out.println(" and they fill " + totalBugVolume + " cubic feet.");
			population = population + (GROWTH_RATE * population);
			totalBugVolume = population * ONE_BUG_VOLUME;
			countWeeks++;
		}
		System.out.println();
		System.out.println("The house will be filled in " + countWeeks + " weeks.");
		System.out.println("There will be " + (int)population + " roaches.");
		System.out.println("They will fill " + totalBugVolume + " cubic feet.");
	}
 }