package com.example.api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    @Test
    public void shouldReturnCorrectUserCount() {
        int count = UserService.getUsersCount();
        assertEquals(6, count, "Expected 6 users on page 2");
    }
}
