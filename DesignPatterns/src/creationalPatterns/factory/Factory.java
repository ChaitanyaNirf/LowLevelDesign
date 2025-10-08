package creationalPatterns.factory;

public class Factory {
    interface Logistics {
        void send();
    }

    static class Road implements Logistics {

        @Override
        public void send() {
            System.out.println("Sending via Road");
        }

    }

    static class Air implements Logistics {
        @Override
        public void send() {
            System.out.println("Sending via Air");
        }
    }

    static class LogisticsFactory {
        public static Logistics getLogistics(String mode) {
            if (mode.equals("Air")) {
                return new Air();
            } else if (mode.equals("Road")) {
                return new Road();
            }
            return null;
        }
    }
    // Usage : 
    // Logistics logistics = LogisticsFactory.getLogistics(mode);
    // logistics.send();
}

// Pros : 
// Promotes loose coupling 
// Enhances extensibility (Open close principle)
// Centralizes object creation (Single responsibility principle)
// Increases flexibility 
// Improves code resuability 


// Cons :
// Increased complexity 
// More code overhead 