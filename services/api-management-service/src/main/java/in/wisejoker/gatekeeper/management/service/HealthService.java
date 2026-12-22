package in.wisejoker.gatekeeper.management.service;

import in.wisejoker.gatekeeper.management.dto.responseDto.HealthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HealthService {

    private final JdbcTemplate jdbcTemplate;

    public String getHealth() {
        String databaseStatus = "DOWN";
        try {
            Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);

            if(Integer.valueOf(1).equals(result)) {
                databaseStatus = "UP";
            }
        } catch (Exception e) {
            // Log the exception if needed
            System.out.println("MySQL Health Check Failed: " + e.getMessage());
        }
        return databaseStatus;
    }
}
