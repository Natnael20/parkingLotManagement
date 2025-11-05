package parkinglotmanagement;

import java.util.Scanner;


/**
* Your task is to implement a long term parking lot 
* management system at an airport. The program is 
* supposed to handle information about entrance/exit 
* dates, cost of parking and parking history.
* 1. Drive in
* 2. Drive out
* 3. Check parking
* 4. Print parking history (by arrival date)
* 5. Print parking history (by registration number)
* q. End program
* @author XIX
*/
public class Main {
    
    // Creation of scanner object.
    private static Scanner userInputScanner = new Scanner(System.in);
       
    public static final int MAX_RECORDS = 100; // Maximum number of parking records
    
    public static final String REGISTRATION_NUMBER = "> Enter registration number: ";
    public static final String CURRENT_DATE = "> Current date: ";
    public static final String CHARGING_CAR = "> Charge electric vehicle: ";
    public static final String INVALID_DATE_FORMAT = "Invalid date format";

    public static void main(String[] args) {
        String[][] registrationNumbers = new String[MAX_RECORDS][MAX_RECORDS];
        int[][] enteredParking = new int[MAX_RECORDS][MAX_RECORDS];
        int[][] exitedParking = new int[MAX_RECORDS][MAX_RECORDS];
        String[][] isElectric = new String[MAX_RECORDS][MAX_RECORDS];
        int[][] parkingCost = new int[MAX_RECORDS][MAX_RECORDS];
        int[] parkingCount = new int[MAX_RECORDS];
        
        System.out.println("----------------------------------");
        System.out.println("LULEA AIRPORT PARKING LOT");
        System.out.println("----------------------------------");
        
        boolean isRunning = true; // Flag to control the menu loop
        // Menu and program loop
        
        while (isRunning) {
        	menu();
            String option = userInputScanner.next();
            switch(option) {
	            case "1" : 
	            	// Drive in
	                DriveIn(registrationNumbers, enteredParking, isElectric, parkingCount);
	                break;
	            case "2" : 
	            	//drive out
	            	drivingOut(registrationNumbers,enteredParking, exitedParking, parkingCost, isElectric, parkingCount);
	            	break;
	            case "3" :
	            	checkingParking(registrationNumbers,enteredParking, parkingCount);
	            	break;
	            case "4" :
	            	parkingHistory1(registrationNumbers,enteredParking, exitedParking, isElectric, parkingCost, parkingCount);
	            	break;
	            case "q" :
	            	System.out.println("Exiting the program.....");
	            	isRunning = false;
	            	break;
	            default :
	            	System.out.println("Invalid input");
	            	break;
            }
        }
    }
    
    //step 2: declaring methods
    /**
     * creating menu for parking lot
     * @return input
     */
    public static void menu() {
        System.out.println("1. Drive in");
        System.out.println("2. Drive out");
        System.out.println("3. Check parking");
        System.out.println("4. Print parking history (by arrival date)");
        System.out.println("5. Print parking history (by registration number)");
        System.out.println("q. End program");
        System.out.print("> Enter your option: ");
    }

    /**
     * In order to drive in, the user is required to provide the registration number of the 
     * vehicle, as well as current date
     * @return provide the date the car is parked
     */
    public static void DriveIn(String[][] registrationNumbers, int[][] enteredParking, String[][] isElectric, int[] parkingCount) {
        // Prompt for registration number
        String plateNumber = " ";
        int[] checkInDate;

        System.out.print("> Enter registration number: ");
        plateNumber = userInputScanner.next();

        // Assume plateLength ensures correct format (verify plateLength implementation if needed)
        plateNumber = plateLength(plateNumber);

        // Validation: Check if the plate number is already registered
        for (int i = 0; i < parkingCount[0]; i++) {
            if (registrationNumbers[0][i] != null && registrationNumbers[0][i].equals(plateNumber)) {
                System.out.println("Plate is already registered!");
                return; // Stop further processing if plate already registered
            }
        }
        
        userInputScanner.nextLine();

        // Prompt for current date
        checkInDate = validateDateInput(CURRENT_DATE);

        // Prompt for electric car information
        System.out.print("> Charge electric vehicle (Yes/No): ");
        String electric = userInputScanner.nextLine();

        // Store the information in respective 2D arrays
        int currentInfo = parkingCount[0]; // Store the current index before incrementing
        parkingCount[0]++; // Increment parking count after use

        // Store the registration number and parking info
        registrationNumbers[0][currentInfo] = plateNumber;
        enteredParking[currentInfo][0] = checkInDate[0];
        enteredParking[currentInfo][1] = checkInDate[1];
        enteredParking[currentInfo][2] = checkInDate[2];
        isElectric[0][currentInfo] = electric;

        // Format the date to a readable string
        String formattedDate = String.format("%04d-%02d-%02d", checkInDate[0], checkInDate[1], checkInDate[2]);
        System.out.println("Car " + registrationNumbers[0][currentInfo] + " entered at " + formattedDate);
    }


    
    public static String plateLength(String plateNumber) {
		while(!(plateNumber.length() >= 3) && !(plateNumber.length() <= 8)) {
            System.out.println("Invalid registration number! It must be between 3 and 8 characters.");
            System.out.print("> Enter registration number: ");
        	plateNumber = userInputScanner.next();
    	}
		return plateNumber;
	}
    
    public static int[] validateDateInput(String prompt) {
        int year = 0, month = 0, day = 0;
        boolean dateValid = false;
        String dateInput;

        // Loop until valid date is entered
        while (!dateValid) {
            System.out.print(prompt);
            dateInput = userInputScanner.nextLine();
            
            Scanner dateScanner = new Scanner(dateInput);
            dateScanner.useDelimiter("-"); // Use hyphen as delimiter
            
            // Ensure we can extract year, month, and day as integers
            if (dateScanner.hasNextInt()) {
                year = dateScanner.nextInt(); // Get the year
                if (dateScanner.hasNextInt()) {
                    month = dateScanner.nextInt(); // Get the month
                    if (dateScanner.hasNextInt()) {
                        day = dateScanner.nextInt(); // Get the day

                        // Validate year, month, and day
                        if (month >= 1 && month <= 12 && day >= 1 && day <= 30) {
                            dateValid = true; // Date is valid
                        } else {
                            System.out.println(INVALID_DATE_FORMAT);
                        }
                    } else {
                        System.out.println(INVALID_DATE_FORMAT);
                    }
                } else {
                    System.out.println(INVALID_DATE_FORMAT);
                }
            } else {
                System.out.println(INVALID_DATE_FORMAT);
            }
        }

        return new int[] { year, month, day };
    }
    
    
	// driving out
	public static void drivingOut(String[][] registrationNumbers, int[][] enteredParking, int[][] exitedParking,
			int[][] parkingCost, String[][] isElectric, int[] parkingCount) {
		// Local variables
		int[] checkOutDate;
		int dateDifference = 0;
		int typicalParking = 120; // 120kr per day for the first 10 days
		int moreParking = 50; // 50kr per day for days 11-30
		int chargedCar = 250; // Extra charge for electric vehicles
		int sum = 0;

		// Enter plate number
		System.out.print("> Enter registration number: ");
		String plateNumber = userInputScanner.next();

		// Assume plateLength ensures correct format (verify plateLength implementation
		// if needed)
		plateNumber = plateLength(plateNumber);

		// Validation to check if plate number exists
		boolean found = false;
		int parkedIndex = -1; // To store the index of the parked car
		for (int i = 0; i < parkingCount[0]; i++) {
			if (registrationNumbers[0][i] != null && registrationNumbers[0][i].equalsIgnoreCase(plateNumber)) {
				found = true;
				parkedIndex = i;

				// Creating a space
				userInputScanner.nextLine();

				checkOutDate = validateDateInput(CURRENT_DATE);

				// Check if the exit date is earlier than the entry date
				if (isExitDateEarlierThanEntry(enteredParking[parkedIndex], checkOutDate)) {
					System.out.println("Error: Exit date cannot be earlier than entry date.");
					return; // Stop further processing
				}

				// Calculate date difference (number of days the car was parked)
				dateDifference = calculateParkingDuration(enteredParking[parkedIndex], checkOutDate);

				// If dateDifference is invalid, exit method
				if (dateDifference == -1) {
					return;
				}

				exitedParking[parkedIndex][0] = checkOutDate[0];
				exitedParking[parkedIndex][1] = checkOutDate[1];
				exitedParking[parkedIndex][2] = checkOutDate[2];

				// Print out driving out process
				System.out.println("###################################");
				System.out.println("# RECEIPT PARKING #");
				System.out.println("###################################");
				System.out.println("# Reg     IN          OUT        #");
				System.out.println("# " + plateNumber + "  "
						+ String.format("%04d-%02d-%02d", enteredParking[parkedIndex][0],
								enteredParking[parkedIndex][1], enteredParking[parkedIndex][2])
						+ "  " + String.format("%04d-%02d-%02d", checkOutDate[0], checkOutDate[1], checkOutDate[2]));

				System.out.println("##");
				System.out.println("Number of days: " + dateDifference);

				// Calculate parking cost
				if (dateDifference <= 10) {
					// Cost for up to 10 days
					sum = dateDifference * typicalParking; // 120kr per day
				} else if (dateDifference <= 30) {
					// Cost for 10 days + additional days at 50kr/day
					sum = (10 * typicalParking) + ((dateDifference - 10) * moreParking);
				} else {
					System.out.println("Parking exceeds 30 days limit. Cannot calculate cost.");
					return;
				}

				// Add additional charge for electric vehicles
				if (isElectric[0][parkedIndex].equalsIgnoreCase("yes")) {
					sum += chargedCar; // Add 250kr for electric vehicles
				}

				// Print details of charge
				System.out.println("Charge: " + (isElectric[0][parkedIndex].equalsIgnoreCase("yes") ? "Yes" : "No"));

				// Final cost
				System.out.println("Final cost after EV charge: " + sum + " kr");

				// Store the parking cost in the array
				parkingCost[0][parkedIndex] = sum;

				break;
			}
		}

		if (!found) {
			System.out.println("Plate number not found!");
			return;
		}
	}

	
	// Helper method to check if exit date is earlier than entry date
	private static boolean isExitDateEarlierThanEntry(int[] entryDate, int[] exitDate) {
	    // Compare year
	    if (exitDate[0] < entryDate[0]) {
	        return true;
	    }
	    // If years are equal, compare month
	    if (exitDate[0] == entryDate[0]) {
	        if (exitDate[1] < entryDate[1]) {
	            return true;
	        }
	        // If months are equal, compare day
	        if (exitDate[1] == entryDate[1]) {
	            if (exitDate[2] < entryDate[2]) {
	                return true;
	            }
	        }
	    }
	    return false;
	}

	// Method to calculate the date difference in days (inclusive of both start and end dates)
	private static int calculateParkingDuration(int[] entryDate, int[] exitDate) {
	    // Convert entry and exit date to a "day of year" representation (simplified)
	    int entryDayOfYear = convertToDayOfYear(entryDate);
	    int exitDayOfYear = convertToDayOfYear(exitDate);

	    // Return the difference
	    int dateDifference = exitDayOfYear - entryDayOfYear;

	    // Check if the parking duration exceeds 30 days
	    if (dateDifference > 30) {
	        System.out.println("Error: A car can only be parked for a maximum of 30 days.");
	        return -1; // Return -1 to indicate the error
	    }

	    return dateDifference;
	}

	// Helper method to convert date (year, month, day) to the "day of the year"
	private static int convertToDayOfYear(int[] date) {
	    int year = date[0];
	    int month = date[1];
	    int day = date[2];

	    // Days in each month (assuming non-leap year)
	    int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

	    // Calculate the day of the year
	    int dayOfYear = day;
	    for (int i = 0; i < month - 1; i++) {
	        dayOfYear += daysInMonth[i];
	    }

	    // Return day of the year
	    return dayOfYear;
	}
    
    /**
     * this method is for checking if the car is parked
     * @param registrationNumbers, platenumber
     * @param enteredParking, the date that was parked
     * @param parkingCount, Storage
     */
    public static void checkingParking(String[][] registrationNumbers, int[][] enteredParking, int[] parkingCount ) {
    	//enter plate number
    	System.out.print("> Enter registration number: ");
    	String plateNumber = userInputScanner.next();
    	
    	boolean isFound = false;
    	int parkedIndex = -1;
    	for (int i = 0; i < parkingCount[0]; i++) {
            if (registrationNumbers[0][i] != null && registrationNumbers[0][i].equalsIgnoreCase(plateNumber)) {
            	isFound = true;
            	parkedIndex = i;
                break;
            }
        }

        if (!isFound) {
            System.out.println("Car " + plateNumber + " is not parked at the moment!");
            return;
        }
        else {
        	System.out.println("Car " + plateNumber + " is currently parked since " 
        				+ String.format("%04d-%02d-%02d", enteredParking[parkedIndex][0], enteredParking[parkedIndex][1], enteredParking[parkedIndex][2]));
        }
    }
    
    /**
     * 
     * @param registrationNumbers
     * @param enteredParking
     * @param exitedParking
     * @param isElectric
     * @param parkingCost
     * @param parkingCount
     */
    
    public static void parkingHistory1(String[][] registrationNumbers, int[][] enteredParking, 
            int[][] exitedParking, String[][] isElectric, int[][] parkingCost, int[] parkingCount) {
        System.out.println("Parking history sorted by entrance date");
        
        // Print table headers
        System.out.printf("%-15s %-15s %-15s %-20s %-15s%n", 
                "Registration", "Entered", "Exited", "Charging used", "Parking cost");
        
        // Loop through all parked cars
        for (int i = 0; i < parkingCount[0]; i++) {
            // Check if the registration number exists
            String registration = registrationNumbers[0][i];

            // Format entered and exited time or leave it blank if there's no valid date            
            
            
            String exitedTime = " ";
            
            // Check if actual departure time exists
			if (exitedParking[i][0] != -1 && exitedParking[i][1] != -1 && exitedParking[i][2] != -1) {
				// If it's 00:00, display as blank instead of 00:00
				if (exitedParking[i][0] == 0 && exitedParking[i][1] == 0 && exitedParking[i][2] == 0) {
					exitedTime = ""; // Leave ATD blank
				} else {
					exitedTime = String.format("%04d-%02d-%02d", exitedParking[i][0], exitedParking[i][1],
							exitedParking[i][2]);
				}
			}
            
            // Check if the car used electric charging
			String chargingUsed;
	        if (isElectric[0][i].equalsIgnoreCase("yes")) {
	            chargingUsed = "Yes";
	        } else {
	            chargingUsed = "No";  // No charging used, leave blank
	        }

            // Print the parking history row for each car
            System.out.printf("%-15s %-15s %-15s %-20s %-15s%n", 
                    registration, 
                    String.format("%04d-%02d-%02d", enteredParking[i][0], enteredParking[i][1],
							enteredParking[i][2]), 
                    exitedTime,
                    chargingUsed, 
                    parkingCost[0][i]);
        }
    }

    
    public static void parkingHistory2(String[][] registrationNumbers,int[][] enteredParking, 
    		int[][] exitedParking, String[][] isElectric, int[][] parkingCost, int[] parkingCount) {
    	System.out.println("Parking history sorted by entrance date");
    	
    	System.out.printf("%-15s %-15s %-15s %-20s %-15s%n", 
    		    "Registration", "Entered", "Exited", "Charging used", "Parking cost");
    	
    	int parkedIndex = parkingCount[0];
    	
    	String enteredTime = String.format("%04d-%02d-%02d", enteredParking[parkedIndex][0], enteredParking[parkedIndex][1], enteredParking[parkedIndex][2]);
    	String exitedTime = String.format("%04d-%02d-%02d", exitedParking[parkedIndex][0], exitedParking[parkedIndex][1], exitedParking[parkedIndex][2]);
    	
    	for(int i=0; i < parkingCount[0]; i++) {
    		System.out.printf("%-15s %-15s %-15s %-20s %-15s%n", 
					registrationNumbers[0][i], 
					enteredTime, 
					exitedTime,
					isElectric[0][i].equalsIgnoreCase("yes") ? "Yes" : " ", parkingCost[0][i]);
    	}
    } 
}