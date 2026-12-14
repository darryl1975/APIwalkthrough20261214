package sg.edu.nus.iss.APIwalkthrough20261214.domain;

import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;

public record Photo (String id, Resource content, MediaType mediaType) {}

