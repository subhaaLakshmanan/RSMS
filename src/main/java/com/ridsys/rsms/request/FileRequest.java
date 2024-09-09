package com.ridsys.rsms.request;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.models.channel;

import lombok.Data;
@Data
public class FileRequest {
public MultipartFile file;
public String role;
public String username;
}
