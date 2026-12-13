package com.example.employeemanagement;

import com.example.employeemanagement.entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest(properties = {
        "jwt.secret=ThisIsATestSecretKeyThatIsLongEnoughForHmacSha256",
        "jwt.expiration=86400000"
})
@AutoConfigureMockMvc
class EmployeeIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetAllEmployees() throws Exception {
        mockMvc.perform(get("/employees")
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk());
    }

}