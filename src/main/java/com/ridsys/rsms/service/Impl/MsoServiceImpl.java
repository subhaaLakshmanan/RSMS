package com.ridsys.rsms.service.Impl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.request.MsoUpdateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.MsoService;

@Service
public class MsoServiceImpl implements MsoService {

	@Autowired
	private CommonClass c;
	@Autowired
	private IsactiveService is;
	@Autowired
	private MsoMasterRepository msomasterRepository;

	@Override
	public ResponseEntity<?> getMsoDetails() {
		try {
			MsoMaster m = c.getMsoMaster();
			Master ms = c.getmaster();
			String path = m.getMsoLogo();
			String ip = "";
			if (m.getMsoName().contains("AJK")) {
				ip = "cas.ridsys.in";
			} else {
				ip = ms.getSmsIp();
			}
			String newpath = path.substring(13, path.length());
//			System.out.println("newpath:" + newpath);
//			System.out.println("logopath:" + "http://" + ip + newpath);
			m.setMsoLogo("http://" + ip + newpath);
			if (m != null) {
				return ResponseEntity.ok(m);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Mso Details not found"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	

	@Override
	public ResponseEntity<?> uploadMsoLogo(MultipartFile file) {
		String result = "";
		try {

			String path = "";
			if (file != null) {

				path = is.msologopath;

				File dirchecking = new File(path);
				if (!dirchecking.exists()) {
					System.out.println("directory created");
					dirchecking.mkdirs();
				} else {
					System.out.println("Already Created");
				}
				// validate file type
				System.out.println("contenttype:" + file.getContentType());
				if (file.getContentType().endsWith("image/png") || file.getContentType().endsWith("image/gif")
						|| file.getContentType().endsWith("image/jpeg")
						|| file.getContentType().endsWith("image/jpg")) {
					System.out.println("savefilestart****");

					result = uploadLogo(file, path);

				} else {
					System.out.println("else file:" + file.getOriginalFilename());
					result = "Please select a valid file";
				}

			} else {
				result = "Please select a valid file";

			}
			System.out.println("result:" + result);
		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	private String uploadLogo(MultipartFile file, String uploadDir) {
		String result = "";
		try {
			String fileName = file.getOriginalFilename();

			String filepath = uploadDir + "/" + fileName;
			MsoMaster m=msomasterRepository.getMsoMasterDetails();
			m.setMsoLogo(filepath);
			msomasterRepository.save(m);
			result = saveFile(uploadDir, fileName, file);
//			if (result.contains("Success")) {
//				result = filepath;
//			}
			System.out.println("upload result:" + result);
		} catch (IOException e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	private static String saveFile(String uploadDir, String fileName, MultipartFile multipartFile) throws IOException {
		Path uploadPath = Paths.get(uploadDir);
		System.out.println("path:" + uploadPath);
		String result = "";

		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}

		try (InputStream inputStream = multipartFile.getInputStream()) {
			Path filePath = uploadPath.resolve(fileName);
			Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);

			try {
				// must be 9 digit
				String perm = "rwxrwxrwx";// in octal = 777
				Set<PosixFilePermission> permissions = PosixFilePermissions.fromString(perm);

				File filedir = new File(uploadDir);
				Files.setPosixFilePermissions(filedir.toPath(), permissions);

				filedir = new File(uploadDir + "/" + fileName);
				Files.setPosixFilePermissions(filedir.toPath(), permissions);
				result = "File uploaded Successfully";
			} catch (IOException e) {
				// logger.warning("Can't set permission '" + perm + "' to " + dir.getPath());
				e.printStackTrace();
			}

		} catch (IOException ioe) {
			result = ioe.getMessage();
			throw new IOException("Could not save image file: " + fileName, ioe);

		}
		if (result.contains("Success")) {
			result = "File uploaded Successfully";
		} else {
			result = "File upload Failed";
		}
		return result;
	}

	@Override
	public ResponseEntity<?> updateMso(MsoUpdateRequest mq) {
		try {
			if (mq.getMsoname() != null && mq.getMsostreet() != null && mq.getMsostate() != null
					&& mq.getMsopincode() != null && mq.getMsoarea() != null && mq.getMsoemail() != null
					&& mq.getMsocontact() != null && mq.getPanno() != null && mq.getGstno() != null
					&& mq.getIsemi() != null && mq.getReportstatus() != null && mq.getManagepack() != null
					&& mq.getChipidforce() != null && mq.getCalendarrecharge() != null) {

				MsoMaster mm = msomasterRepository.getMsoMasterDetails();
				mm.setMsoName(mq.getMsoname());
				mm.setMsoArea(mq.getMsoarea());
				mm.setMsoStreet(mq.getMsostreet());
				mm.setMsoState(mq.getMsostate());
				mm.setMsoPincode(mq.getMsopincode());
				mm.setMsoEmail(mq.getMsoemail());
				mm.setMsoContact(mq.getMsocontact());
				mm.setPanNo(mq.getPanno());
				mm.setGstNo(mq.getGstno());
				mm.setIsemi(mq.getIsemi());
				mm.setReportStatus(mq.getReportstatus());
				mm.setChipidForce(mq.getChipidforce());
				mm.setManagepack(mq.getManagepack());
				mm.setCalendarrecharge(mq.getCalendarrecharge());

				msomasterRepository.save(mm);

				if (mm != null) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Mso Details Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Mso Details Updation Failed"));
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}
}
