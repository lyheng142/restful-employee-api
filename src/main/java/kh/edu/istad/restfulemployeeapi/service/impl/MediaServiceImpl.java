package kh.edu.istad.restfulemployeeapi.service.impl;

import kh.edu.istad.restfulemployeeapi.dto.media.MediaResponse;
import kh.edu.istad.restfulemployeeapi.service.MediaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MediaServiceImpl implements MediaService {

    @Value("${media.location}")
    private String mediaLocation;

    @Value("${media.client-url}")
    private String clientUrl;

    @Value("${media.base-url}")
    private String baseUrl;

    @Override
    public MediaResponse uploadSingle(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "File must not be empty");
        }

        try {
            Path uploadPath = resolveUploadPath();
            Files.createDirectories(uploadPath);

            String extension = extractExtension(file.getOriginalFilename());
            String fileName = UUID.randomUUID() + extension;
            Path target = resolveTargetPath(uploadPath, fileName);

            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

            String contentType = file.getContentType();
            if (contentType == null || contentType.isBlank()) {
                contentType = Files.probeContentType(target);
            }

            return MediaResponse.builder()
                    .fileName(fileName)
                    .contentType(contentType)
                    .size(file.getSize())
                    .url(buildMediaUrl(fileName))
                    .build();
        } catch (IOException e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Could not upload file.",
                    e);
        }
    }

    @Override
    public MediaResponse getMediaByName(String name) {
        try {
            Path uploadPath = resolveUploadPath();
            Path target = resolveTargetPath(uploadPath, name);

            if (!Files.exists(target) || !Files.isRegularFile(target)) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Media not found: " + name);
            }

            String contentType = Files.probeContentType(target);
            long size = Files.size(target);

            return MediaResponse.builder()
                    .fileName(name)
                    .contentType(contentType)
                    .size(size)
                    .url(buildMediaUrl(name))
                    .build();
        } catch (IOException e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Could not read media file.",
                    e);
        }
    }

    private Path resolveUploadPath() {
        return Path.of(mediaLocation)
                .toAbsolutePath()
                .normalize();
    }

    private Path resolveTargetPath(Path uploadPath, String fileName) {
        Path target = uploadPath.resolve(fileName).normalize();
        if (!target.startsWith(uploadPath)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid file name");
        }
        return target;
    }

    private String extractExtension(String originalFilename) {
        if (originalFilename == null) {
            return "";
        }
        String baseName = Path.of(originalFilename).getFileName().toString();
        int dotIndex = baseName.lastIndexOf('.');
        return dotIndex >= 0 ? baseName.substring(dotIndex) : "";
    }

    private String buildMediaUrl(String fileName) {
        String normalizedBase = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
        String normalizedClient = clientUrl.startsWith("/") ? clientUrl : "/" + clientUrl;
        if (!normalizedClient.endsWith("/")) {
            normalizedClient += "/";
        }
        return normalizedBase + normalizedClient + fileName;

    }

    @Override
    public List<MediaResponse> uploadMultiple(List<MultipartFile> files) {

        List<MediaResponse> mediaResponse = new ArrayList<>();
        files.forEach(
              file -> {
                  mediaResponse.add(
                          this.uploadSingle(file)
                  );
              }
        );

        return mediaResponse;
    }

}
