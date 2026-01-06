package rabih.rajaa;

public class Main {
    public static void main(String[] args) {
        System.out.println("Testing Proxy Pattern:");

        // Create a proxy image
        Image image = new ProxyImage("test_image.jpg");

        // Display the image for the first time (should load from disk)
        System.out.println("First display:");
        image.display();

        // Display the image again (should not load again, use cached)
        System.out.println("Second display:");
        image.display();
    }
}
