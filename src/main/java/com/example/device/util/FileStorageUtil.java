package com.example.device.util;

import com.example.device.common.BusinessException;
import com.example.device.config.StorageProperties;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HexFormat;
import java.util.Locale;
import java.util.UUID;

@Component
public class FileStorageUtil {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private final StorageProperties storageProperties;

    public FileStorageUtil(StorageProperties storageProperties) {
        this.storageProperties = storageProperties;
    }

    public StoredFile store(MultipartFile file, String relativeDirectory) {
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = getExtension(originalFilename);
            String uniqueName = LocalDateTime.now().format(FORMATTER)
                + "_" + UUID.randomUUID().toString().replace("-", "")
                + (StringUtils.hasText(extension) ? "." + extension : "");
            Path root = rootPath();
            Path dir = root.resolve(relativeDirectory).normalize();
            Files.createDirectories(dir);
            Path target = dir.resolve(uniqueName);
            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, target, StandardCopyOption.REPLACE_EXISTING);
            }
            return new StoredFile(
                originalFilename,
                extension,
                root.relativize(target).toString().replace("\\", "/"),
                file.getSize(),
                md5(target)
            );
        } catch (IOException ex) {
            throw new BusinessException("文件保存失败: " + ex.getMessage());
        }
    }

    public String writeText(String relativeFilePath, String content) {
        try {
            Path target = rootPath().resolve(relativeFilePath).normalize();
            Files.createDirectories(target.getParent());
            Files.writeString(target, content);
            return rootPath().relativize(target).toString().replace("\\", "/");
        } catch (IOException ex) {
            throw new BusinessException("XML 写入失败: " + ex.getMessage());
        }
    }

    public Path resolve(String relativePath) {
        return rootPath().resolve(relativePath).normalize();
    }

    public void delete(String relativePath) {
        try {
            Files.deleteIfExists(resolve(relativePath));
        } catch (IOException ex) {
            throw new BusinessException("鏂囦欢鍒犻櫎澶辫触: " + ex.getMessage());
        }
    }

    public String publicUrl(String relativePath) {
        return "/api/files/" + relativePath.replace("\\", "/");
    }

    public Path rootPath() {
        return Paths.get(storageProperties.getRootDir()).toAbsolutePath().normalize();
    }

    private String md5(Path path) throws IOException {
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            try (InputStream inputStream = Files.newInputStream(path)) {
                byte[] buffer = new byte[8192];
                int len;
                while ((len = inputStream.read(buffer)) != -1) {
                    digest.update(buffer, 0, len);
                }
            }
            return HexFormat.of().formatHex(digest.digest());
        } catch (Exception ex) {
            throw new IOException(ex);
        }
    }

    private String getExtension(String filename) {
        if (!StringUtils.hasText(filename) || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
    }

    public record StoredFile(
        String originalFilename,
        String extension,
        String relativePath,
        Long size,
        String md5
    ) {
    }
}
