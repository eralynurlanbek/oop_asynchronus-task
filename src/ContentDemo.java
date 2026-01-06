import java.util.ArrayList;
import java.util.Scanner;

public class ContentDemo {
    public static void main(String[] args) {
        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("OOP Abstraction", 2024, 45, "HD"));
        items.add(new VideoLecture("Interfaces in Java", 2023, 60, "4K"));
        items.add(new PodcastEpisode("Tech Talk #12", 2025, 30, "Aruzhan"));
        items.add(new PodcastEpisode("Security Minutes", 2022, 50, "Dias"));

        int currentYear = java.time.Year.now().getValue();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter current year (press Enter to use " + currentYear + "): ");
        String line = sc.nextLine().trim();
        if (!line.isEmpty()) {
            currentYear = Integer.parseInt(line);
        }

        for (ContentItem item : items) {
            System.out.println(item.toString() + " | licenseCost=" + item.getLicenseCost(currentYear));
            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Max downloads/day: " + d.getMaxDownloadsPerDay());
            }
            System.out.println();
        }
    }
}