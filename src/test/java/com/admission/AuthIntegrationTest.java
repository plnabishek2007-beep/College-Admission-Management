package com.admission;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AuthIntegrationTest {
 @Autowired MockMvc mockMvc;
 @Test void publicPagesAreAccessible() throws Exception {
  mockMvc.perform(get("/")).andExpect(status().isOk());
  mockMvc.perform(get("/login")).andExpect(status().isOk());
  mockMvc.perform(get("/register")).andExpect(status().isOk());
 }
 @Test void protectedDashboardRequiresLogin() throws Exception {
  mockMvc.perform(get("/dashboard")).andExpect(status().is3xxRedirection());
 }
 @Test @WithMockUser(username="applicant@admit-hub.local",roles="APPLICANT")
 void applicantCanRenderNewApplicationForm() throws Exception {
  mockMvc.perform(get("/applications/new")).andExpect(status().isOk());
 }
}
