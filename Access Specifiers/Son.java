//default access modifier

class Father {
    int land = 10;   // default access
}

class Son {
    public static void main(String[] args) {
        Father f = new Father();
        System.out.println(f.land);  // accessible
    }
}