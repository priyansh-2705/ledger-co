package com.example.geektrust.controller;

import com.example.geektrust.dto.LoanRequest;
import com.example.geektrust.dto.PaymentRequest;
import com.example.geektrust.exception.ResourceNotFoundException;
import com.example.geektrust.service.LoanService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LoanController.class)
class LoanControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockBean private LoanService loanService;

  @Autowired private ObjectMapper objectMapper;

  @Test
  void testCreateLoan_ReturnsCreated() throws Exception {
    LoanRequest request = new LoanRequest();
    request.setBank("AXIS");
    request.setBorrower("Tom");
    request.setPrincipal(15000);
    request.setYears(5);
    request.setRate(7);

    doNothing()
        .when(loanService)
        .processLoan(anyString(), anyString(), anyInt(), anyInt(), anyInt());

    mockMvc
        .perform(
            post("/api/loans/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isCreated())
        .andExpect(content().string("Loan created successfully!"));
  }

  @Test
  void testCreateLoan_InvalidInput_ReturnsBadRequest() throws Exception {
    LoanRequest request = new LoanRequest();
    request.setBank(""); // BLANK BANK NAME
    request.setBorrower("Tom");
    request.setPrincipal(-1000); // NEGATIVE PRINCIPAL
    request.setYears(5);
    request.setRate(7);

    mockMvc
        .perform(
            post("/api/loans/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(content().string("Invalid input parameters provided"));
  }

  @Test
  void testMakePayment_ReturnsOk() throws Exception {
    PaymentRequest request = new PaymentRequest();
    request.setBank("AXIS");
    request.setBorrower("Tom");
    request.setAmount(4000);
    request.setEmiNo(2);

    doNothing().when(loanService).processPayment(anyString(), anyString(), anyInt(), anyInt());

    mockMvc
        .perform(
            post("/api/loans/payment")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isOk())
        .andExpect(content().string("Payment processed successfully!"));
  }

  @Test
  void testMakePayment_ReturnsNotFound() throws Exception {
    PaymentRequest request = new PaymentRequest();
    request.setBank("AXIS");
    request.setBorrower("Unknown");
    request.setAmount(4000);
    request.setEmiNo(2);

    doThrow(new ResourceNotFoundException("Loan not found"))
        .when(loanService)
        .processPayment(anyString(), anyString(), anyInt(), anyInt());

    mockMvc
        .perform(
            post("/api/loans/payment")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isNotFound())
        .andExpect(content().string("Loan not found"));
  }

  @Test
  void testGetBalance_ReturnsOk() throws Exception {
    when(loanService.getBalance("AXIS", "Tom", 2)).thenReturn("AXIS Tom 4676 47");

    mockMvc
        .perform(
            get("/api/loans/balance")
                .param("bank", "AXIS")
                .param("borrower", "Tom")
                .param("emiNo", "2"))
        .andExpect(status().isOk())
        .andExpect(content().string("AXIS Tom 4676 47"));
  }
}
