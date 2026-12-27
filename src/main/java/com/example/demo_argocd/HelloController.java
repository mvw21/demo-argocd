package com.example.demo_argocd;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.Instant;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	private final String version;
	private final Instant startedAt = Instant.now();

	public HelloController(@Value("${app.version}") String version) {
		this.version = version;
	}

	/** Plain-text greeting: shows which version and which pod answered. */
	@GetMapping("/")
	public String hello() {
		return "Hello from demo-argocd " + version + " (pod " + hostname() + ")\n";
	}

	/** JSON details, handy for checking restarts (startedAt changes). */
	@GetMapping("/info")
	public Map<String, String> info() {
		return Map.of(
				"version", version,
				"pod", hostname(),
				"startedAt", startedAt.toString());
	}

	private static String hostname() {
		try {
			return InetAddress.getLocalHost().getHostName();
		} catch (UnknownHostException e) {
			return "unknown";
		}
	}
}
