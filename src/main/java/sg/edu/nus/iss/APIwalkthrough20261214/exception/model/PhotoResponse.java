package sg.edu.nus.iss.APIwalkthrough20261214.exception.model;

import sg.edu.nus.iss.APIwalkthrough20261214.domain.Photo;

public record PhotoResponse (String id, String contentType, String url) {

    public static PhotoResponse from (Long userId, Photo photo) {
        return new PhotoResponse(photo.id(), photo.mediaType().toString(), "/api/users/" + userId + "/photos/" + photo.id());
    }
    
}
