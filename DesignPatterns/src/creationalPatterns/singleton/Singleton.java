package creationalPatterns.singleton;

public class Singleton {

    // eager loading singleton
    // the instance is created as soon as the class is loaded, regardless of whether
    // it's ever used.
    // THREAD SAFE
    public static class eagerLoadingSingleton {
        public static final eagerLoadingSingleton instance = new eagerLoadingSingleton();

        private eagerLoadingSingleton() {
        }

        public static eagerLoadingSingleton getInstance() {
            return instance;
        }
    }

    // lazy loading singleton
    // the instance is created only when it's needed
    // NOT THREAD SAFE
    public static class lazyLoadingSingleton {
        public static lazyLoadingSingleton instance;

        private lazyLoadingSingleton() {
        }

        public static lazyLoadingSingleton getInstance() {
            if (instance == null) {
                instance = new lazyLoadingSingleton();
            }
            return instance;
        }
    }

    // THREAD SAFE
    // But synchronized keyword is very inefficient
    public static class threadSafeLazyLoadingSingleton {
        public static threadSafeLazyLoadingSingleton instance;

        private threadSafeLazyLoadingSingleton() {
        }

        public static synchronized threadSafeLazyLoadingSingleton getInstance() {
            if (instance == null) {
                instance = new threadSafeLazyLoadingSingleton();
            }
            return instance;
        }
    }

    // THREAD SAFE
    // Synchronized is used only once here when the instance is null
    // Volatile keyword ensures that changes made by one thread are visible to others. 
    // Without volatile one thread might create the singleton instance, but other threads may not see the updated values due to caching
    // Volatile ensures that the instance is always read from the main memory, so all threads see the most up to date version.
    public static class doubleCheckedLockingSingleton {
        public static volatile doubleCheckedLockingSingleton instance;

        private doubleCheckedLockingSingleton() {
        }

        public static doubleCheckedLockingSingleton getInstance() {
            if (instance == null) {
                synchronized (doubleCheckedLockingSingleton.class) {
                    if (instance == null) {
                        instance = new doubleCheckedLockingSingleton();
                    }
                }
            }
            return instance;
        }
    }

    // THREAD SAFE
    // Highly efficient way to implement the singleton patterm 
    // It uses a static inner helper class to hold the singleton instance. 
    // The instance is created only when the inner class is loaded which happens only when getInstance() is called for the first time
    public static class billPughSingleton {

        private billPughSingleton() {

        }

        private static class initialize {
            private static final billPughSingleton instance = new billPughSingleton();
        }

        public static billPughSingleton getInstance() {
            return initialize.instance;
        }
    }

}
