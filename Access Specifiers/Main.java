//public access

class Father {
    public int car = 2;
}

class Main {
    public static void main(String[] args) {
        Father f = new Father();
        System.out.println(f.car); // accessible everywhere
    }
}