package chatroom;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.ZonedDateTime;

@RestController
public class HealthController {
 @GetMapping("/health")
 public String health() {
     return "OK - " + ZonedDateTime.now().toString();
 }
}
