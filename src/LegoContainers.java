public class LegoContainers {
        public static void main(String[] args) {
            //Choosing an odd number between 50 and 100
            int amountOfBricks = 55;
            System.out.println("The Amount of bricks: " + amountOfBricks);
            //Choosing an even number between 5 and 10 for container capacity
            int containerCapacity = 6;
            System.out.println("The Container capacity: " + containerCapacity);
            // Calculating number of full containers
            int fullContainers = amountOfBricks / containerCapacity;
            System.out.println("Number of full containers: " + fullContainers);
            //Calculate remaining bricks using modulo
            int remainingBlocks = amountOfBricks % containerCapacity;
            System.out.println("Remaining blocks: " +remainingBlocks);
            //Calculating total containers needed and Showing bricks in the not full container
            int totalcontainers = fullContainers +(remainingBlocks >0 ?1:0);
            System.out.println("Total container we have:"+totalcontainers);
        }
    }
