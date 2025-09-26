//package com.project.helpdesk.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.project.helpdesk.model.Agent;
//import com.project.helpdesk.model.Ticket;
//import com.project.helpdesk.model.TicketStatus;
//import com.project.helpdesk.repository.AgentRepository;
//import com.project.helpdesk.service.TicketService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.http.MediaType;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.Optional;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@WebMvcTest(AgentsController.class)
//@AutoConfigureMockMvc(addFilters = false) // disables Spring Security filters
//class AgentsControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockitoBean
//    private AgentRepository repo;
//
//    @MockitoBean
//    private TicketService service;
//
//    @MockitoBean
//    private PasswordEncoder passwordEncoder;
//
//    @Test
//    void testAddAgent() throws Exception {
//        Agent agent = new Agent();
//        agent.setId(1L);
//        agent.setName("Agent Smith");
//        agent.setPasswordHash("plainPassword");
//        agent.setTickets(Collections.emptyList());
//
//        when(passwordEncoder.encode("plainPassword")).thenReturn("encodedPassword");
//        when(repo.save(any(Agent.class))).thenAnswer(invocation -> {
//            Agent saved = invocation.getArgument(0);
//            saved.setId(1L);
//            return saved;
//        });
//
//        mockMvc.perform(post("/agents/add")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(agent)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").value(1L))
//                .andExpect(jsonPath("$.name").value("Agent Smith"));
//    }
//
//    @Test
//    void testAllAgents() throws Exception {
//        Agent agent1 = new Agent();
//        agent1.setId(1L);
//        agent1.setName("Agent One");
//
//        Agent agent2 = new Agent();
//        agent2.setId(2L);
//        agent2.setName("Agent Two");
//
//        when(repo.findAll()).thenReturn(Arrays.asList(agent1, agent2));
//
//        mockMvc.perform(get("/agents/all"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].id").value(1L))
//                .andExpect(jsonPath("$[1].id").value(2L));
//    }
//
//    @Test
//    void testGetTickets() throws Exception {
//        Agent agent = new Agent();
//        agent.setId(1L);
//        agent.setName("Agent Smith");
//        agent.setTickets(Arrays.asList(101L, 102L));
//
//        Ticket ticket1 = new Ticket();
//        ticket1.setId(101L);
//        ticket1.setStatus(TicketStatus.OPEN);
//
//        Ticket ticket2 = new Ticket();
//        ticket2.setId(102L);
//        ticket2.setStatus(TicketStatus.CLOSED);
//
//        when(repo.findById(1L)).thenReturn(Optional.of(agent));
//        when(service.get(101L)).thenReturn(ticket1);
//        when(service.get(102L)).thenReturn(ticket2);
//
//        mockMvc.perform(get("/agents/tickets/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].id").value(101L))
//                .andExpect(jsonPath("$[1].id").value(102L));
//    }
//
//    @Test
//    void testGetTicketsAgentNotFound() throws Exception {
//        when(repo.findById(99L)).thenReturn(Optional.empty());
//
//        mockMvc.perform(get("/agents/tickets/99"))
//                .andExpect(status().isOk())
//                .andExpect(content().string(""));
//    }
//
//    @Test
//    void testGetClosedTickets() throws Exception {
//        Agent agent = new Agent();
//        agent.setId(1L);
//        agent.setTickets(Arrays.asList(101L, 102L));
//
//        Ticket ticket1 = new Ticket();
//        ticket1.setId(101L);
//        ticket1.setStatus(TicketStatus.OPEN);
//
//        Ticket ticket2 = new Ticket();
//        ticket2.setId(102L);
//        ticket2.setStatus(TicketStatus.CLOSED);
//
//        when(repo.findById(1L)).thenReturn(Optional.of(agent));
//        when(service.get(101L)).thenReturn(ticket1);
//        when(service.get(102L)).thenReturn(ticket2);
//
//        mockMvc.perform(get("/agents/closed/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].id").value(102L))
//                .andExpect(jsonPath("$[0].status").value("CLOSED"));
//    }
//
//    @Test
//    void testGetClosedTicketsAgentNotFound() throws Exception {
//        when(repo.findById(99L)).thenReturn(Optional.empty());
//
//        mockMvc.perform(get("/agents/closed/99"))
//                .andExpect(status().isNotFound());
//    }
//
//    @Test
//    void testGetActiveTickets() throws Exception {
//        Agent agent = new Agent();
//        agent.setId(1L);
//        agent.setTickets(Arrays.asList(101L, 102L));
//
//        Ticket ticket1 = new Ticket();
//        ticket1.setId(101L);
//        ticket1.setStatus(TicketStatus.OPEN);
//
//        Ticket ticket2 = new Ticket();
//        ticket2.setId(102L);
//        ticket2.setStatus(TicketStatus.CLOSED);
//
//        when(repo.findById(1L)).thenReturn(Optional.of(agent));
//        when(service.get(101L)).thenReturn(ticket1);
//        when(service.get(102L)).thenReturn(ticket2);
//
//        mockMvc.perform(get("/agents/active/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].id").value(101L))
//                .andExpect(jsonPath("$[0].status").value("OPEN"));
//    }
//
//    @Test
//    void testGetActiveTicketsAgentNotFound() throws Exception {
//        when(repo.findById(99L)).thenReturn(Optional.empty());
//
//        mockMvc.perform(get("/agents/active/99"))
//                .andExpect(status().isNotFound());
//    }
//}
