package kh.edu.istad.restfulemployeeapi.utils;

import lombok.Builder;
import org.springframework.data.domain.Page;

import java.util.List;
@Builder
public record PageResponse<T>(

        List<T> content,

        long pageNumber,

        long size ,

        long totalElements,

        long totalPages



) {
}
