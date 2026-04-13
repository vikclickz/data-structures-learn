package dev.vmishra1.ds;

public final class Arrays {
    private Arrays() {}

    public static void main(String[] args) {
        System.out.println("Array tutorial");

        String[] stringArry = new String[]{"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};    
        for (String day : stringArry) {
            System.out.println(day);
        }       
    }
}
