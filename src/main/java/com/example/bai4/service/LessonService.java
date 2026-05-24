package com.example.bai4.service;

import com.example.bai4.entity.LessonVideo;
import com.example.bai4.exception.AccessDeniedException;
import com.example.bai4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class LessonService {

    public String watchLesson(Long lessonId, String username) {
        LessonVideo video = findVideoById(lessonId);

        if (video == null) {
            throw new ResourceNotFoundException("Video không tồn tại");
        }

        if (!video.isFree() && !hasPurchasedCourse(username, video.getCourseId())) {
            throw new AccessDeniedException("You have not purchased this course yet.");
        }

        return video.getVideoUrl();
    }

    // Giả lập dữ liệu video
    private LessonVideo findVideoById(Long id) {
        LessonVideo video = new LessonVideo();
        video.setId(id);
        video.setCourseId(1L);
        video.setVideoUrl("http://example.com/video/lesson" + id + ".mp4");

        if (id == 105) {
            video.setFree(false);
        } else if (id == 1) {
            video.setFree(true);
        } else {
            return null;
        }
        return video;
    }

    // Giả lập kiểm tra quyền mua
    private boolean hasPurchasedCourse(String user, Long courseId) {
        return false;
    }
}
