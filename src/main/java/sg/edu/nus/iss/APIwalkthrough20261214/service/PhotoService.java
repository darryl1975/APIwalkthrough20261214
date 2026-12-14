package sg.edu.nus.iss.APIwalkthrough20261214.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.PathResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;
import org.springframework.web.multipart.MultipartFile;

import sg.edu.nus.iss.APIwalkthrough20261214.domain.Photo;
import sg.edu.nus.iss.APIwalkthrough20261214.exception.InvalidPhotoException;
import sg.edu.nus.iss.APIwalkthrough20261214.exception.PhotoNotFoundException;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Stream;

@Service
public class PhotoService {
    private static final Map<String, String> EXTENSIONS = Map.of(
            MediaType.IMAGE_JPEG_VALUE, "jpg",
            MediaType.IMAGE_PNG_VALUE, "png",
            MediaType.IMAGE_GIF_VALUE, "gif");

    private final Path photoDir;

    public PhotoService(@Value("${app.photo.dir}") Path photoDir) {
        this.photoDir = photoDir.toAbsolutePath().normalize();
    }

    /** Validates every file first, then stores them all. */
    public List<Photo> saveAll(Long userId, List<MultipartFile> files) {
        if (files == null || files.isEmpty()) {
            throw new InvalidPhotoException("No photos uploaded");
        }
        for (MultipartFile file : files) {
            if (file.isEmpty()) {
                throw new InvalidPhotoException("Photo file is empty");
            }
            if (!EXTENSIONS.containsKey(file.getContentType())) {
                throw new InvalidPhotoException("Unsupported type; use JPEG, PNG or GIF");
            }
        }
        Path dir = userDir(userId);
        List<Photo> saved = new ArrayList<>();
        try {
            Files.createDirectories(dir);
            for (MultipartFile file : files) {
                String id = UUID.randomUUID().toString();
                Path target = dir.resolve(id + "." + EXTENSIONS.get(file.getContentType()));
                try (InputStream in = file.getInputStream()) {
                    Files.copy(in, target);
                }
                saved.add(toPhoto(target));
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Could not store photo", e);
        }
        return saved;
    }

    public List<Photo> list(Long userId) {
        Path dir = userDir(userId);
        if (!Files.isDirectory(dir)) {
            return List.of();
        }
        try (Stream<Path> files = Files.list(dir)) {
            return files.filter(Files::isRegularFile).sorted().map(this::toPhoto).toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Could not list photos", e);
        }
    }

    public Photo load(Long userId, Long photoId) {
        return toPhoto(locate(userId, photoId));
    }

    // public void delete(Long userId, String photoId) {
    //     try {
    //         Files.delete(locate(userId, photoId));
    //     } catch (IOException e) {
    //         throw new UncheckedIOException("Could not delete photo", e);
    //     }
    // }

    /** Removes all of a user's photos. */
    // public void deleteAll(Long userId) {
    //     try {
    //         FileSystemUtils.deleteRecursively(userDir(userId));
    //     } catch (IOException e) {
    //         throw new UncheckedIOException("Could not delete photos", e);
    //     }
    // }

    private Path userDir(Long userId) {
        return photoDir.resolve(String.valueOf(userId));
    }

    private Path locate(Long userId, Long photoId) {
        try {
            // UUID.fromString(photoId); 
            // rejects anything that isn't a UUID (no path tricks)
        } catch (IllegalArgumentException e) {
            throw new PhotoNotFoundException(userId, photoId);
        }
        return EXTENSIONS.values().stream()
                .map(ext -> userDir(userId).resolve(photoId + "." + ext))
                .filter(Files::isRegularFile)
                .findFirst()
                .orElseThrow(() -> new PhotoNotFoundException(userId, photoId));
    }

    private Photo toPhoto(Path file) {
        String name = file.getFileName().toString();
        int dot = name.lastIndexOf('.');
        String ext = name.substring(dot + 1);
        String type = EXTENSIONS.entrySet().stream()
                .filter(e -> e.getValue().equals(ext)).findFirst().orElseThrow().getKey();
        return new Photo(name.substring(0, dot), new PathResource(file), MediaType.parseMediaType(type));
    }
}
