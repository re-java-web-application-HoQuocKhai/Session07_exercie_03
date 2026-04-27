package com.restaurant.exercise_03.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInit extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[]{AppConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    // ----------------------------------------------------------------
    // Cấu hình upload file — KHÔNG dùng application.properties
    //
    // Tham số MultipartConfigElement:
    //   1. location     : thư mục tạm lưu file trong quá trình upload
    //   2. maxFileSize  : giới hạn mỗi file đơn lẻ = 5MB
    //   3. maxRequestSize: giới hạn toàn bộ request = 10MB
    //   4. fileSizeThreshold: ngưỡng buffer trong RAM trước khi ghi đĩa
    // ----------------------------------------------------------------
    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        registration.setMultipartConfig(
            new MultipartConfigElement(
                "C:/RikkeiFood_Temp",   // upload location
                5 * 1024 * 1024,        // maxFileSize  = 5 MB
                10 * 1024 * 1024,       // maxRequestSize = 10 MB
                0                       // fileSizeThreshold (0 = luôn ghi đĩa)
            )
        );
    }
}
