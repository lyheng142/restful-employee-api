package kh.edu.istad.restfulemployeeapi.controller;

import kh.edu.istad.restfulemployeeapi.dto.media.MediaResponse;
import kh.edu.istad.restfulemployeeapi.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/medias")
public class MediaController {
    private final MediaService mediaService;

    @GetMapping("/{name}")
    public MediaResponse getMediaByName(@PathVariable String name) {
        return mediaService.getMediaByName(name);
    }

    @PostMapping(
            value = "/multiple",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public List<MediaResponse> uploadMultiple(
            @RequestPart("files") List<MultipartFile> file) {
        return mediaService.uploadMultiple(file);
    }



}
