package practice;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

        public class UrlOpener {
            public static void main(String[] args) {
                String url = "https://www.youtube.com/watch?v=5r3RxHoZEyQ";

                if (Desktop.isDesktopSupported()) {
                    Desktop desktop = Desktop.getDesktop();

                    try {
                        desktop.browse(new URI(url));
                    } catch (IOException | URISyntaxException e) {
                        System.out.println("Failed to open URL: " + url);
                        e.printStackTrace();
                    }
                } else {
                    System.out.println("Desktop is not supported. Cannot open URL: " + url);
                }
            }
        }



