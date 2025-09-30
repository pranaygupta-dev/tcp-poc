package com.example.tcp_client;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

@SpringBootApplication
public class TcpClientApplication {

	public static void main(String[] args) {

		SpringApplication.run(TcpClientApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner() {
		return args -> {
			String host = "localhost";
			int port = 9090;
			ObjectMapper objectMapper = new ObjectMapper();
			String input = objectMapper.writeValueAsString(new Message("hello spring tcp"));

			try (Socket socket = new Socket(host, port);
				 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
				 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

				// Send input
				out.println(input);
				System.out.println("Sent: " + input);

				// Read response
				String response = in.readLine();
				System.out.println("Received: " + response);

			} catch (IOException e) {
				e.printStackTrace();
			}
		};
	}

	// Simple class for JSON serialization
	record Message(String message) {}

}
