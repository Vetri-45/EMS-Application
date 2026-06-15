package com.example.ems_backEnd;

import com.example.ems_backEnd.Modal.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EmsBackEndApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private EmsRepo emsRepo;

	@Autowired
	private ObjectMapper objectMapper;

	@BeforeEach
	void setUp(){
		emsRepo.deleteAll();
	}

	@Test//Post
	public void createEmployee() throws Exception{
		Employee employee=new Employee("Vetri","B","vetri123@");

		mockMvc.perform(post("/employees")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(employee)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.firstName").value("Vetri"));

	}

	@Test//Get
	public void getEmployee()throws Exception{
		emsRepo.save(new Employee("Vetri","B","vetri123@"));
		emsRepo.save(new Employee("Naveen","P","naveen123@"));

		mockMvc.perform(get("/employees")
				)

				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2));
	}
	@Test//getById
	public void getEmployeeById()throws Exception{
		Employee saved=	emsRepo.save(new Employee("Vetri","B","vetri123@"));

		mockMvc.perform(get("/employees/{id}",saved.getId()))
				.andExpect(status().isAccepted())
				.andExpect(jsonPath("$.firstName").value("Vetri"))
				;
	}
	@Test//udpate
	public void updateEmployee()throws Exception{
		Employee saved=	emsRepo.save(new Employee("Vetri","B","vetri123@"));
		Employee update=new Employee("Sabari","B","sab@");
		mockMvc.perform(put("/employees/{id}",saved.getId())
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(update)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.firstName").value("Sabari"));

	}
	@Test//delete
	public void deleteEmployeeById()throws Exception{
		Employee saved=	emsRepo.save(new Employee("Vetri","B","vetri123@"));

		mockMvc.perform(delete("/employees/{id}",saved.getId()))
				.andExpect(status().isOk());

		mockMvc.perform(get("/employees/{id}",saved.getId()))
				.andExpect(status().isOk());

	}




}
