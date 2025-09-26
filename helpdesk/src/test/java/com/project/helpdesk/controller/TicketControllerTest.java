//package com.project.helpdesk.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.project.helpdesk.model.Ticket;
//import com.project.helpdesk.service.TicketService;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.util.Arrays;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.eq;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@WebMvcTest(TicketControllerTest.class)
//@AutoConfigureMockMvc(addFilters = false)
//class TicketControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockitoBean
//    private TicketService ticketService;
//
//    @Test
//    void testCreateTicket() throws Exception {
//        Ticket ticket = new Ticket();
//        ticket.setId(1L);
//        ticket.setTitle("Test Ticket");
//        ticket.setDescription("This is a test ticket.");
//
//        Mockito.when(ticketService.create(any(Ticket.class))).thenReturn(ticket);
//
//        mockMvc.perform(post("/tickets/rise")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(ticket)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").value(1L))
//                .andExpect(jsonPath("$.title").value("Test Ticket"));
//    }
//
//    @Test
//    void testListTickets() throws Exception {
//        Ticket ticket1 = new Ticket();
//        ticket1.setId(1L);
//        ticket1.setTitle("Ticket One");
//
//        Ticket ticket2 = new Ticket();
//        ticket2.setId(2L);
//        ticket2.setTitle("Ticket Two");
//
//        Mockito.when(ticketService.list(any())).thenReturn(new PageImpl<>(Arrays.asList(ticket1, ticket2)));
//
//        mockMvc.perform(get("/tickets/limit?page=0&size=10"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.content[0].id").value(1L))
//                .andExpect(jsonPath("$.content[1].id").value(2L));
//    }
//
//    @Test
//    void testListAllTickets() throws Exception {
//        Ticket ticket1 = new Ticket();
//        ticket1.setId(1L);
//        ticket1.setTitle("Ticket One");
//
//        Ticket ticket2 = new Ticket();
//        ticket2.setId(2L);
//        ticket2.setTitle("Ticket Two");
//
//        Mockito.when(ticketService.listAll()).thenReturn(Arrays.asList(ticket1, ticket2));
//
//        mockMvc.perform(get("/tickets/all"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].id").value(1L))
//                .andExpect(jsonPath("$[1].id").value(2L));
//    }
//
//    @Test
//    void testGetTicketById() throws Exception {
//        Ticket ticket = new Ticket();
//        ticket.setId(1L);
//        ticket.setTitle("Test Ticket");
//
//        Mockito.when(ticketService.get(1L)).thenReturn(ticket);
//
//        mockMvc.perform(get("/tickets/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").value(1L))
//                .andExpect(jsonPath("$.title").value("Test Ticket"));
//    }
//
//    @Test
//    void testUpdateTicketStatus() throws Exception {
//        Ticket ticket = new Ticket();
//        ticket.setId(1L);
//        ticket.setTitle("Test Ticket");
//
//        Mockito.when(ticketService.updateStatus(eq(1L), any(Ticket.class))).thenReturn(ticket);
//
//        mockMvc.perform(put("/tickets/status/1")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(ticket)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").value(1L))
//                .andExpect(jsonPath("$.title").value("Test Ticket"));
//    }
//}
