package ru.rksp.lab3.dataservice.api;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import ru.rksp.lab3.dataservice.entity.UserEvent;

import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@RestController
@RequestMapping("/events")
public class UserEventController {

    private final JdbcTemplate jdbcTemplate;

    public UserEventController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public List<UserEvent> getEvents() {
        String sql = "SELECT event_type, event_time FROM userevent";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            String type = rs.getString("event_type");
            Timestamp ts = rs.getTimestamp("event_time");
            OffsetDateTime time = ts.toInstant().atOffset(ZoneOffset.UTC);
            return new UserEvent(type, time);
        });
    }
}

