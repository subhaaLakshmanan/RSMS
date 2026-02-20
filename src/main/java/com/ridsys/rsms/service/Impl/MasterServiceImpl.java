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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

//import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.LocalProductDTO;
import com.ridsys.rsms.DTO.UserRoleDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AdMaster;
import com.ridsys.rsms.models.AddressProofTypeMst;
import com.ridsys.rsms.models.Broadcaster;
import com.ridsys.rsms.models.CategoryMaster;
import com.ridsys.rsms.models.ChannelTypeMaster;
import com.ridsys.rsms.models.DistributorMaster;
import com.ridsys.rsms.models.ERole;
import com.ridsys.rsms.models.IdProofTypeMst;
import com.ridsys.rsms.models.LocalProduct;
import com.ridsys.rsms.models.Login;
import com.ridsys.rsms.models.PackagePlan;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.Role;
import com.ridsys.rsms.models.StreamDetails;
import com.ridsys.rsms.models.TaxMaster;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.repository.AdMasterRepository;
import com.ridsys.rsms.repository.AddressProofTypeMstRepository;
import com.ridsys.rsms.repository.BroadcasterRepository;
import com.ridsys.rsms.repository.CategoryRepository;
import com.ridsys.rsms.repository.ChannelTypeRepository;
import com.ridsys.rsms.repository.DistributorRepository;
import com.ridsys.rsms.repository.IdProofTypeMstRepository;
import com.ridsys.rsms.repository.LocalProductRepository;
import com.ridsys.rsms.repository.LoginRepository;
import com.ridsys.rsms.repository.NavigationRepository;
import com.ridsys.rsms.repository.PackagePlanRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.StreamDetailsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.TaxMasterRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.request.AddNewUserRequest;
import com.ridsys.rsms.request.TaxMasterCreateRequest;
import com.ridsys.rsms.request.TaxMasterUpdateRequest;
import com.ridsys.rsms.request.UpdateUserRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.MasterService;
import com.ridsys.rsms.service.ProductTypeService;

import javax.security.auth.message.callback.PrivateKeyCallback.IssuerSerialNumRequest;
import javax.transaction.Transactional;

@Service
public class MasterServiceImpl implements MasterService {

	@Autowired
	private BroadcasterRepository broadcasterRepository;

	@Autowired
	private DistributorRepository distributorRepository;
	@Autowired
	private ChannelTypeRepository channeltypeRepository;
	@Autowired
	private CategoryRepository categoryRepository;

	@Autowired
	private PackagePlanRepository packageplanRepository;
	@Autowired
	private IsactiveService is;

	@Autowired
	private LocalProductRepository localproductRepository;

	@Autowired
	private CommonClass c;

	@Autowired
	private AdMasterRepository admasterRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private IdProofTypeMstRepository idprooftypeRepository;

	@Autowired
	private AddressProofTypeMstRepository addressprooftypeRepository;

	@Autowired
	private SubscriberMstRepository subscribermstRepository;

	@Autowired
	private TaxMasterRepository taxmasterRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserRoleRepository userroleRepository;

	@Autowired
	private PasswordEncoder encoder;

	@Autowired
	private LoginRepository loginRepository;

	@Autowired
	private NavigationRepository navRepository;
	

	@Autowired
	private StreamDetailsRepository streamdetailsRepository;

	@Override
	public ResponseEntity<?> createBroadcaster(Broadcaster brodcaster) {
		IsactiveService iss = new IsactiveService();

		if (broadcasterRepository.existsByBroadcastername(brodcaster.getBroadcastername())) {
			return ResponseEntity.badRequest().body(new MessageResponse("The Broadcatername is already Exists!"));

		} else {
			Broadcaster broadobj = new Broadcaster(brodcaster.getBroadcastername(), iss.true_isactive,
					Dateformat.getCurrentDatetime());
			broadcasterRepository.save(broadobj);
			return ResponseEntity.ok(new MessageResponse("Broadcaster created successfully!"));
		}

	}

	@Override
	public ResponseEntity<?> createCategory(CategoryMaster category) {
		IsactiveService iss = new IsactiveService();

		if (categoryRepository.existsByName(category.getName())) {
			return ResponseEntity.badRequest().body(new MessageResponse("The Categoryname is already Exists!"));

		} else {

			CategoryMaster catobj = new CategoryMaster(category.getName(), iss.true_isactive,
					Dateformat.getCurrentDatetime());
			categoryRepository.save(catobj);

			return ResponseEntity.ok(new MessageResponse("Category created successfully!"));
		}

	}

	public ResponseEntity<?> createChannelType(ChannelTypeMaster channeltype) {
		IsactiveService iss = new IsactiveService();

		if (channeltypeRepository.existsByName(channeltype.getName())) {
			return ResponseEntity.badRequest().body(new MessageResponse("The Channeltype is already Exists!"));

		} else {

			ChannelTypeMaster chanobj = new ChannelTypeMaster(channeltype.getName(), iss.true_isactive,
					Dateformat.getCurrentDatetime());
			channeltypeRepository.save(chanobj);
			return ResponseEntity.ok(new MessageResponse("Channeltype created successfully!"));
		}

	}

	@Override
	public ResponseEntity<?> createDistributor(DistributorMaster dis) {

		IsactiveService iss = new IsactiveService();

		if (distributorRepository.existsByName(dis.getName())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Distributorname is already Exists!"));

		} else {
			DistributorMaster disobj = new DistributorMaster(dis.getName(), iss.true_isactive,
					Dateformat.getCurrentDatetime(), dis.getAddress(), dis.getContact(), dis.getEmail());
			distributorRepository.save(disobj);
			return ResponseEntity.ok(new MessageResponse("Distributorname created successfully!"));
		}

	}

	public ResponseEntity<?> updateDistributor(DistributorMaster dis) {

		if (!distributorRepository.checkdistributornameId(dis.getName(), dis.getId())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Distributor Name is Already Exists"));
		}
		if (distributorRepository.getcountById(dis.getId()) > 0) {
			System.out.println("name:" + dis.getName() + "add" + dis.getAddress() + "contact" + dis.getContact()
					+ "email" + dis.getEmail() + "id" + dis.getId());
			DistributorMaster dm = distributorRepository.getById(dis.getId());

			dm.setUpdateddate(Dateformat.getCurrentDatetime());
			dm.setAddress(dis.getAddress());
			dm.setContact(dis.getContact());
			dm.setEmail(dis.getEmail());
			dm.setUpdateddate(Dateformat.getCurrentDatetime());
			dm.setName(dis.getName());
			dm.setIsactive(dis.isIsactive());
			distributorRepository.save(dm);
			return ResponseEntity.ok(new MessageResponse("Distributor Updated Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Distributor Id Not Exists"));
		}

	}

	public ResponseEntity<?> updateChanneltype(ChannelTypeMaster channeltype) {

		if (!channeltypeRepository.checkchanneltypenameId(channeltype.getName(), channeltype.getId())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Channel Type Name is Already Exists"));
		}
		if (channeltypeRepository.getcountbyId(channeltype.getId()) > 0) {
			ChannelTypeMaster ctm = channeltypeRepository.getById(channeltype.getId());
			ctm.setUpdateddate(Dateformat.getCurrentDatetime());
			ctm.setName(channeltype.getName());
			ctm.setIsactive(channeltype.isIsactive());
			channeltypeRepository.save(ctm);
			return ResponseEntity.ok(new MessageResponse("Channel Type Updated Successfully"));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Channel Type Id not Exists"));
		}
	}

	@Override
	public ResponseEntity<?> updateCategory(CategoryMaster category) {

		if (!categoryRepository.checkcategorynameId(category.getName(), category.getId())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Category Name is Already Exists"));
		}
		if (categoryRepository.getcountbyid(category.getId()) > 0) {
			CategoryMaster cm = categoryRepository.getById(category.getId());
			cm.setUpdateddate(Dateformat.getCurrentDatetime());
			cm.setName(category.getName());
			cm.setIsactive(category.isIsactive());
			categoryRepository.save(cm);

			return ResponseEntity.ok(new MessageResponse("Category Updated Successfully"));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Category Id Not Exists"));
		}
	}

	@Override
	public ResponseEntity<?> updateBroadcaster(@Validated @RequestBody Broadcaster broadcaster) {

		if (!broadcasterRepository.checkbroadcasternameId(broadcaster.getBroadcastername(), broadcaster.getId())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Broadcaster Name Already Exists"));
		}

		if (broadcasterRepository.existsById(broadcaster.getId()) > 0) {
			System.out.println("id" + broadcaster.getBroadcastername() + "id" + broadcaster.getId());

			Broadcaster bm = broadcasterRepository.getById(broadcaster.getId());

			bm.setUpdateddate(Dateformat.getCurrentDatetime());
			bm.setIsactive(broadcaster.isIsactive());
			bm.setBroadcastername(broadcaster.getBroadcastername());
			broadcasterRepository.save(bm);
			return ResponseEntity.ok(new MessageResponse("Broadcaster Updated Successfully"));
		} else {

			return ResponseEntity.ok(new MessageResponse("Broadcaster Id Not Exists"));
		}

	}

	@Override
	public ResponseEntity<?> deleteCategory(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		IsactiveService iss = new IsactiveService();
		if (id.size() > 0) {

			for (Integer i : id) {
				if (categoryRepository.getcountbyid(i) > 0) {
					CategoryMaster cm = categoryRepository.getById(i);
					cm.setId(i);
					cm.setUpdateddate(Dateformat.getCurrentDatetime());
					cm.setIsactive(iss.false_isactive);
					categoryRepository.save(cm);

				}

			}

			return ResponseEntity.ok(new MessageResponse("Category Deactivated Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Please Select atleast one Category for Delete"));
		}
	}

	@Override
	public ResponseEntity<?> multiSelectCategoryActive(List<Integer> id) {
		try {

			IsactiveService iss = new IsactiveService();
			if (id.size() > 0) {

				for (Integer p : id) {
					if (categoryRepository.getcountbyid(p) > 0) {
						CategoryMaster cm = categoryRepository.getById(p);
						cm.setId(p);
						cm.setUpdateddate(Dateformat.getCurrentDatetime());
						cm.setIsactive(iss.true_isactive);
						categoryRepository.save(cm);

					}

				}

				return ResponseEntity.ok(new MessageResponse("Category Activated Successfully"));
			} else {
				return ResponseEntity.ok(new MessageResponse("Please Select atleast one Category for Active"));
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> deleteBroadcaster(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {

		IsactiveService iss = new IsactiveService();

		if (id.size() > 0) {
			for (Integer p : id) {
				int idd = p;
				if (broadcasterRepository.existsById(idd) > 0) {
					Broadcaster bm = broadcasterRepository.getById(p);
					bm.setIsactive(iss.false_isactive);
					bm.setId(p);
					bm.setUpdateddate(Dateformat.getCurrentDatetime());
					broadcasterRepository.save(bm);
				}
			}
			return ResponseEntity.ok(new MessageResponse("Broadcaster Deactivated Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Please Select atleast one Broadcaster for Deactivate"));
		}

	}

	@Override
	public ResponseEntity<?> multiSelectActiveForBroadcaster(List<Integer> id) {
		try {
			IsactiveService iss = new IsactiveService();

			if (id.size() > 0) {
				for (Integer p : id) {
					int idd = p;
					if (broadcasterRepository.existsById(idd) > 0) {
						Broadcaster bm = broadcasterRepository.getById(p);
						bm.setIsactive(iss.true_isactive);
						bm.setId(p);
						bm.setUpdateddate(Dateformat.getCurrentDatetime());
						broadcasterRepository.save(bm);
					}
				}
				return ResponseEntity.ok(new MessageResponse("Broadcaster Activated Successfully"));
			} else {
				return ResponseEntity.ok(new MessageResponse("Please Select atleast one Broadcaster for Activate"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> deleteChanneltype(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		IsactiveService iss = new IsactiveService();

		if (id.size() > 0) {
			for (Integer p : id) {
				if (channeltypeRepository.getcountbyId(p) > 0) {
					ChannelTypeMaster ctm = channeltypeRepository.getById(p);
					ctm.setId(p);
					ctm.setUpdateddate(Dateformat.getCurrentDatetime());
					ctm.setIsactive(iss.false_isactive);
					channeltypeRepository.save(ctm);
				}
			}
			return ResponseEntity.ok(new MessageResponse("Channel Type Deactivated Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Please Select atleast one Channel Type for Deactivate"));
		}
	}

	@Override
	public ResponseEntity<?> multiSelectActiveForChannelType(List<Integer> id) {
		try {
			IsactiveService iss = new IsactiveService();

			if (id.size() > 0) {
				for (Integer p : id) {

					if (channeltypeRepository.getcountbyId(p) > 0) {
						ChannelTypeMaster ctm = channeltypeRepository.getById(p);
						ctm.setId(p);
						ctm.setUpdateddate(Dateformat.getCurrentDatetime());
						ctm.setIsactive(iss.true_isactive);
						channeltypeRepository.save(ctm);
					}
				}
				return ResponseEntity.ok(new MessageResponse("Channel Type Actived Successfully"));
			} else {
				return ResponseEntity.ok(new MessageResponse("Please Select atleast one Channel Type for Activate"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> deleteDistributor(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		IsactiveService iss = new IsactiveService();

		if (id.size() > 0) {
			for (Integer p : id) {
				if (distributorRepository.getcountById(p) > 0) {
					DistributorMaster dm = distributorRepository.getById(p);
					dm.setId(p);
					dm.setUpdateddate(Dateformat.getCurrentDatetime());
					dm.setIsactive(iss.false_isactive);
					distributorRepository.save(dm);
				}
			}
			return ResponseEntity.ok(new MessageResponse("Distributor Deactivated Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Please Select atleast one Distributor for Deactivate"));
		}

	}

	@Override
	public ResponseEntity<?> multiSelectActiveForDistributor(List<Integer> id) {

		try {

			IsactiveService iss = new IsactiveService();

			if (id.size() > 0) {
				for (Integer p : id) {
					if (distributorRepository.getcountById(p) > 0) {
						DistributorMaster dm = distributorRepository.getById(p);
						dm.setId(p);
						dm.setUpdateddate(Dateformat.getCurrentDatetime());
						dm.setIsactive(iss.true_isactive);
						distributorRepository.save(dm);
					}
				}
				return ResponseEntity.ok(new MessageResponse("Distributor Activated Successfully"));
			} else {
				return ResponseEntity.ok(new MessageResponse("Please Select atleast one Distributor for Activate"));
			}

		} catch (Exception e) {
			System.out.println();
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getbroadcasterlist(String role, String username, int type) {

		List<Broadcaster> list = new ArrayList<>();

		if (type == 0) {
			list = broadcasterRepository.getall();
		} else {
			list = broadcasterRepository.getallactivelist();
		}

		if (list.size() > 0) {
			return new ResponseEntity<List<Broadcaster>>(list, HttpStatus.OK);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("No content"));
		}

	}

	@Override
	public ResponseEntity<?> getcategorylist(String role, String username, int type) {

		List<CategoryMaster> list = new ArrayList<>();

		if (type == 0) {
			list = categoryRepository.getall();
		} else {
			list = categoryRepository.getallactivelist();
		}

		if (list.size() > 0) {
			return new ResponseEntity<List<CategoryMaster>>(list, HttpStatus.OK);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("No content"));
		}

	}

	@Override
	public ResponseEntity<?> getchanneltypelist(String role, String username, int type) {

		List<ChannelTypeMaster> list = new ArrayList<>();

		if (type == 0) {
			list = channeltypeRepository.getall();
		} else {
			list = channeltypeRepository.getallactivelist();
		}

		if (list.size() > 0) {
			return new ResponseEntity<List<ChannelTypeMaster>>(list, HttpStatus.OK);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("No content"));
		}

	}

	@Override
	public ResponseEntity<?> getdistributorlist(String role, String username, int type) {

		List<DistributorMaster> list = new ArrayList<>();

		if (type == 0) {
			list = distributorRepository.getall();
		} else {
			list = distributorRepository.getallactivelist();
		}

		if (list.size() > 0) {
			return new ResponseEntity<List<DistributorMaster>>(list, HttpStatus.OK);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("No content"));
		}

	}

	@Override
	public ResponseEntity<?> getAllPackagePlanList() {
		List<PackagePlan> list = new ArrayList<>();
		try {
			list = packageplanRepository.getAllPackagePlanList();
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createPackagePlan(int months) {
		try {
			// validate input
			if (months <= 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please select days"));
			}
			boolean isdefaultplan = months == 1 ? is.true_isactive : is.false_isactive;// 1 is default plan
			int days = months * is.noOfDays;// calculation 1 month plan days
			int count = packageplanRepository.getPackagePlanCountByDays(days);
			System.out.println("count:" + count);
			// check duplicate plan
			if (count == 1) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Duplicate Plan"));
			}
//insert package plan
			PackagePlan pl = new PackagePlan(months + is.month, days, is.true_isactive, Dateformat.getcurrentdatetime(),
					isdefaultplan);
			packageplanRepository.save(pl);
			if (pl != null) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Package plan Created Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Package Plan Creation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updatePackagePlan(int days, boolean isactive, int id) {
		try {
			// validate input
			if (days <= 0 || id <= 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check you input"));
			}
			// fetch plan
			PackagePlan pp = packageplanRepository.getPackagePlan(id);
			if (pp == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given package plan not found"));
			}
			// duplicate check
			int count = packageplanRepository.getPackagePlanCountByDaysAndId(days, id);
			if (count == 1) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Duplicate Plan"));
			}
			// update details
			int month = days / is.noOfDays;
			System.out.println("month:" + month);
			boolean isdefaultplan = month == 1 ? is.true_isactive : is.false_isactive;
			pp.setDays(days);
			pp.setPlanname(month + is.month);
			pp.setIsdefaultplan(isdefaultplan);
			pp.setIsactive(isactive);
			pp.setUpdateddate(Dateformat.getCurrentDatetime());
			packageplanRepository.save(pp);

			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Package plan Updated Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> activeORDeactivePackagePlan(List<Integer> id, boolean type) {
		boolean result = is.false_isactive;
		try {

			if (id != null && !id.isEmpty()) {
				for (Integer p : id) {
					if (packageplanRepository.updateIsactive(p, type) > 0) {
						result = is.true_isactive;
					} else {
						result = is.false_isactive;
					}
				}
				if (result) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Package plan Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Package plan Updation Failed"));
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one package plan"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getLocalChannelList() {
		List<LocalProductDTO> list = new ArrayList<>();
		try {
			list = localproductRepository.getAllLocalProduct();
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> createLocalChannel(String channelname, String url, MultipartFile logo, int categoryid) {
		try {
			// validate logo
			if (logo == null || logo.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select a valid file"));
			}
			// check duplicate channel name
			int count = localproductRepository.getCountByChannelname(channelname);
			if (count > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Channel name is already exists"));
			}
			System.out.println("contenttype:" + logo.getContentType());
			System.out.println("logosize:" + logo.getSize());
			// validate size maximum 2mb
			if (logo.getSize() > is.maximumlocalproductsize) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
						new MessageResponse("File size too big. File size allowed  is less than or equal to 2 MB"));
			}
			// validate file type
			if (!(logo.getContentType().equals("image/png") || logo.getContentType().equals("image/gif")
					|| logo.getContentType().equals("image/jpeg") || logo.getContentType().equals("image/jpg"))) {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select png or jpeg or gif or jpg file"));

			}

			// create local channel
			LocalProduct lp = new LocalProduct(channelname, url, categoryid, is.true_isactive,
					Dateformat.getCurrentDatetime());
			localproductRepository.save(lp);

			int maxid = localproductRepository.getMaxId();
			String result = uploadfile(logo, maxid);
			System.out.println("result:" + result);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Local channel created Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Local channel creation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	private String uploadfile(MultipartFile file, int maxid) {
		String result = "";
		try {
			String path = is.localproductpath;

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
					|| file.getContentType().endsWith("image/jpeg") || file.getContentType().endsWith("image/jpg")) {
				System.out.println("savefilestart****");
				System.out.println("originalfilename:" + file.getOriginalFilename());
				String filename = file.getOriginalFilename();
				String extension = filename.substring(filename.lastIndexOf("."), filename.length());
				filename = filename.substring(0, filename.lastIndexOf(".")) + "_" + maxid + extension;
				result = saveFile(path, filename, file);
				if (result.contains("Success")) {
					String ip = c.getmaster().getSmsIp();
					System.out.println("serverip:" + ip);
					String paths = is.http + ip + is.localchannelimage + filename;
					localproductRepository.Updatelogo(paths, maxid);
				}

			} else {
				System.out.println("else file:" + file.getOriginalFilename());
				result = "Please select a valid file";
			}

		} catch (Exception e) {
			System.out.println("Exception in upload local product logo");
			result = e.getMessage();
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
		return result;
	}

	@Override
	public ResponseEntity<?> updateLocalChannel(String channelname, String url, MultipartFile logo, int categoryid,
			boolean isactive, int id) {
		try {
			// validate logo
			if (logo == null || logo.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select a valid file"));
			}
			// check duplicate channel name
			int count = localproductRepository.getCountByChannelnameAndId(channelname, id);
			if (count > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Channel name is already exists"));
			}
			System.out.println("contenttype:" + logo.getContentType());
			System.out.println("logosize:" + logo.getSize());
			// validate size maximum 2mb
			if (logo.getSize() > is.maximumlocalproductsize) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
						new MessageResponse("File size too big. File size allowed  is less than or equal to 2 MB"));
			}
			// validate file type
			if (!(logo.getContentType().equals("image/png") || logo.getContentType().equals("image/gif")
					|| logo.getContentType().equals("image/jpeg") || logo.getContentType().equals("image/jpg"))) {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select png or jpeg or gif or jpg file"));

			}
			LocalProduct lp = localproductRepository.getLocalProductByChannelid(id);
			if (lp == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given local product not available"));
			}
			lp.setChannelName(channelname);
			lp.setCategoryId(categoryid);
			lp.setUrl(url);
			lp.setActive(isactive);
			lp.setUpdatedDate(Dateformat.getCurrentDatetime());
			localproductRepository.save(lp);

			String result = uploadfile(logo, id);
			System.out.println("result:" + result);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Local channel Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Local channel Updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllAdMasterList() {
		List<AdMaster> list = new ArrayList<>();
		try {
			list = admasterRepository.getAllAdMasterList();
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createAdMaster(String adname, String adurl, String siteurl) {
		try {
			AdMaster am = new AdMaster(adname, adurl, siteurl, is.true_isactive, Dateformat.getCurrentDatetime());
			admasterRepository.save(am);
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Add master Created Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateAdmaster(String adname, String adurl, String siteurl, boolean isactive, int id) {
		try {
			AdMaster am = admasterRepository.getAdMasterById(id);
			if (am == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given admaster is not available"));
			}
			am.setAdName(adname);
			am.setAdUrl(adurl);
			am.setSiteUrl(siteurl);
			am.setIsActive(isactive);
			am.setUpdatedDate(Dateformat.getCurrentDatetime());
			admasterRepository.save(am);
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Ad master Updated Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllRoles() {
		List<Role> list = new ArrayList<>();
		try {
			list = roleRepository.FindRolesExceptOpSubSublco();
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			} else {
				return ResponseEntity.ok(list);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllIdProofList() {
		List<IdProofTypeMst> list = new ArrayList<>();
		try {
			list = idprooftypeRepository.getAllIdProofList();
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(list);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createIdProof(String proofname) {
		try {
			int pcount = idprooftypeRepository.getCountByProofName(proofname);
			if (pcount > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Idproof name Already Exists"));
			}
			IdProofTypeMst idp = new IdProofTypeMst(proofname, is.true_isactive, is.false_isdelete,
					Dateformat.getcurrentdatetime());
			idprooftypeRepository.save(idp);
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Idproof Created Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateIdProof(String proofname, boolean isdelete, int id) {
		try {
			if (proofname == null || proofname.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Proof name must not be empty"));
			}

			IdProofTypeMst ip = idprooftypeRepository.getIdProofTypeById(id);
			if (ip == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given proof is not available"));
			}
			int pcount = idprooftypeRepository.getCountByProofNameAndId(proofname, id);
			if (pcount > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("IdProof name is already Exists"));
			}

			if (isdelete) {
				int icount = subscribermstRepository.getCountByIdProofId(id);
				if (icount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("IdProof already Assigned to subscriber"));
				}
			}

			ip.setProofname(proofname);
			ip.setIsdelete(isdelete);
			ip.setUpdatedate(Dateformat.getcurrentdatetime());
			idprooftypeRepository.save(ip);
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Idproof name updated Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> activeORDeactiveIdProof(List<Integer> id, boolean type) {
		boolean result = is.false_isactive;
		String ipn = "";
		try {
			if (id.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one idproof"));
			}
			for (Integer p : id) {

				int idcount = subscribermstRepository.getCountByIdProofId(p);
				if (idcount > 0) {
					result = is.false_isactive;
					ipn += " " + p;
				} else {
					if (idprooftypeRepository.updateIsdelete(p, type) > 0) {
						result = is.true_isactive;
						ipn += " " + p;
					}
				}

			}
			if (result) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Idproof updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Idproof is Already Assigned to Subscriber"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllAddressProofList() {
		List<AddressProofTypeMst> list = new ArrayList<>();
		try {
			list = addressprooftypeRepository.getAllAddressProofList();
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(list);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createAddressProof(String addressproofname) {
		try {
			int acount = addressprooftypeRepository.getCountByAddressProofName(addressproofname);

			if (acount > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Addressproof name Already Exists"));
			}
			AddressProofTypeMst ap = new AddressProofTypeMst(addressproofname, is.true_isactive, is.false_isdelete,
					Dateformat.getCurrentDatetime());
			addressprooftypeRepository.save(ap);

			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("AddressProof Created Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateAddressProof(String addressproofname, boolean isdelete, int id) {
		try {
			if (addressproofname == null || addressproofname.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("addressproofname  must not be empty"));
			}

			AddressProofTypeMst ap = addressprooftypeRepository.getAddressProofMasterById(id);

			if (ap == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given addressproof is not available"));
			}
			int pcount = addressprooftypeRepository.getCountByAddressProofNameAndId(addressproofname, id);

			if (pcount > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Addressproof name is already Exists"));
			}
			if (isdelete) {
				int acount = subscribermstRepository.getCountByAddressProofId(id);
				if (acount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Addressproof Already assigned to subscriber"));
				}
			}
			ap.setAddressname(addressproofname);
			ap.setIsdelete(isdelete);
			ap.setUpdatedate(Dateformat.getcurrentdatetime());
			addressprooftypeRepository.save(ap);
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Addressproof updated Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> activeORDeactiveAddressProof(List<Integer> id, boolean type) {
		boolean result = is.false_isactive;
		String an = "";
		try {
			if (id.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one AddressProof"));
			}
			for (Integer p : id) {

				int adcount = subscribermstRepository.getCountByAddressProofId(p);
				if (adcount > 0) {
					result = is.false_isactive;
					an += " " + p;
				} else {
					if (addressprooftypeRepository.updateIsdelete(p, type) > 0) {
						result = is.true_isactive;
						an += " " + p;
					}
				}

			}
			if (result) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("AddressProof updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("AddressProof Already Assigned to Subscriber"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllTaxList() {
		List<TaxMaster> list = new ArrayList<>();
		try {
			list = taxmasterRepository.getAllTaxMasterList();
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(list);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createTax(TaxMasterCreateRequest tq) {
		try {
			if (tq.getPercentage() != null && tq.getTaxname() != null && tq.getTaxapplicable() != null
					&& tq.getTaxtype() != null) {
				int tcount = taxmasterRepository.getCountByTaxNameAndTaxType(tq.getTaxname(), tq.getTaxtype());
				if (tcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Tax Name Already Exists"));
				}
				TaxMaster tm = new TaxMaster(tq.getTaxname(), tq.getTaxapplicable(), tq.getPercentage(),
						tq.getTaxtype(), is.false_isactive, Dateformat.getcurrentdate_ymd());
				taxmasterRepository.save(tm);
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Taxname Created Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateTax(TaxMasterUpdateRequest tq) {
		try {
			TaxMaster tm = taxmasterRepository.getTaxMasterById(tq.getId());

			if (tm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given tax is not available"));

			}

			int taxcount = taxmasterRepository.getCountByTaxNameAndTaxTypeAndId(tq.getTaxname(), tq.getTaxtype(),
					tq.getId());
			if (taxcount > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Taxname is already Exists"));
			}

			tm.setTaxname(tq.getTaxname());
			tm.setTaxapplicable(tq.getTaxapplicable());
			tm.setTaxtype(tq.getTaxtype());
			tm.setPercentage(tq.getPercentage());
			tm.setIsdelete(tq.getIsdelete());
			tm.setUpdateddate(Dateformat.getcurrentdate_ymd());
			taxmasterRepository.save(tm);

			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Taxname is Updated Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> activeORDeactiveTax(List<Integer> id, boolean type) {
		boolean result = is.false_isactive;

		try {

			System.out.println("type:" + type);
			if (id == null || id.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one taxname"));

			}
			for (Integer p : id) {

				if (taxmasterRepository.updateIsdelete(p, type) > 0) {
					result = is.true_isactive;

				} else {
					result = is.false_isactive;
				}

			}
			if (result) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Taxname is Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Taxname is Updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getAllLoginList() {
		List<UserRoleDTO> list = new ArrayList<>();
		try {
			list = userRepository.getAllUserRoleList();
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(list);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> addNewUser(AddNewUserRequest ar) {
		try {
			if (ar.getUname() != null && ar.getPassword() != null && ar.getEmail() != null && ar.getUsername() != null
					&& ar.getRole() != null && ar.getRoleid() != null && ar.getRoleid() != 0
					&& ar.getExpirydate() != null) {

				if (userRepository.existsByUsername(ar.getUname())) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Username is already exists"));
				}
				if (userRepository.existsByEmail(ar.getEmail())) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Email is already exists"));
				}

				User u = new User(ar.getUname(), ar.getEmail(), encoder.encode(ar.getPassword()),
						Dateformat.getcurrentdatetime(), ar.getUsername());
				userRepository.save(u);

				Long maxid = userRepository.getMaxUserId();
				UserRole ur = new UserRole(maxid, ar.getRoleid());
				userroleRepository.save(ur);
				String rolename = roleRepository.findRoleId(ar.getRoleid()).getName().toString();

				Login l = new Login(ar.getUname(), ar.getPassword(), rolename, ar.getExpirydate(), is.true_isactive,
						Dateformat.getcurrentdatetime());
				loginRepository.save(l);

				if (ur != null) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("New user Added Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("New User Added Failed"));
				}

			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateUser(UpdateUserRequest ur) {
		try {
//			if (ur.getUname() != null && ur.getUsername() != null && ur.getRole() != null && ur.getRoleid() != null
//					&& ur.getRoleid() != 0 && ur.getStatus() != null && ur.getId() != null) {

			if (ur.getUname() != null && ur.getUsername() != null && ur.getPassword() != null && ur.getStatus() != null
					&& ur.getId() != null) {
//				User u = userRepository.getUserById(ur.getId());

				Login l = loginRepository.getLoginById(ur.getId());

				if (l == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given user is Not Found"));
				}
				User u = userRepository.getLoginByUsername(l.getUsername());
				Long checkid = userRepository.getCountByUsernameId(ur.getUname(), u.getId());
				if (checkid > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Username is already exists"));
				}
				u.setIsactive(ur.getStatus());
				u.setUsername(ur.getUname());
				u.setPassword(encoder.encode(ur.getPassword()));
				userRepository.save(u);

				l.setUsername(ur.getUname());
				l.setPassword(ur.getPassword());
				l.setValid(ur.getStatus());
				loginRepository.save(l);

//				UserRole user = userroleRepository.findbyid(ur.getId());
//				if (user == null) {
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Given user role is Not Found"));
//				}
//
//				user.setRole_id(ur.getRoleid());
//				userroleRepository.save(user);

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("New user Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getLoginList() {
		List<Login> list = new ArrayList<>();
		try {
			list = loginRepository.getAllLoginDetails();
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(list);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateLiscense(String date) {
		try {
			String expirydate = date + is.endtime;
			if (loginRepository.updateLiscense(expirydate) > 0) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("License Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("License Updation Failed"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}
@Override
	public ResponseEntity<?> getallNavigationList(int loginid) {
		Map<String, Object> map = new HashMap<>();
		try {
			Login lg = loginRepository.getLoginById(loginid);
			if (lg == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Login User not found"));
			}
			String navigationlist = lg.getPermission();
			navigationlist = navigationlist != null ? navigationlist : "0";
			navigationlist = navigationlist.endsWith(",") ? navigationlist.substring(0, navigationlist.length() - 1)
					: navigationlist;

			List<Integer> intNavList = Arrays.stream(navigationlist.split(",")).map(str -> Integer.parseInt(str))
					.collect(Collectors.toList()); // Explicit
			System.out.println("loginid***:" + lg.getId() + "permission:" + lg.getPermission());
			map.put("notadded", c.getNotAvailableNavigationByLoginIdNavigationList(lg.getPermission()));
			map.put("added", navRepository.getAvailableNaviationByNavigationList(intNavList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (map.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
		} else {
			return ResponseEntity.ok(map);
		}
	}
	@Override
	public ResponseEntity<?> loginUpdatePermission(int loginid, String navigationlist) {
		try {
			if (navigationlist.length() > 0) {
				System.out.println("navigationlist:" + navigationlist);
				if (loginRepository.UpdatePermission(navigationlist, loginid) > 0) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Login Permission Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Login Permission Updation Failed"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one Permission"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}
	

	public ResponseEntity<?> createStreamUrl(String streamurl,String servername) {

		if (streamdetailsRepository.existsByStreamurl(streamurl)) {
			return ResponseEntity.badRequest().body(new MessageResponse("The Streamurl is already Exists!"));

		} else {
			StreamDetails streamobj = new StreamDetails(servername,streamurl);
			streamdetailsRepository.save(streamobj);
			return ResponseEntity.ok(new MessageResponse("Streamurl created successfully!"));
		}

	}
	
	public ResponseEntity<?> UpdateStreamUrl(String streamurl,String servername,int streamid) {

	

		if (streamdetailsRepository.existsById(streamid) > 0) {
			if (!streamdetailsRepository.checkStreamUrl(streamurl,streamid)) {
				return ResponseEntity.badRequest().body(new MessageResponse("streamurl Already Exists"));
			}
			StreamDetails bm = streamdetailsRepository.getById(streamid);

			bm.setServername(servername);
			bm.setStreamurl(streamurl);
			streamdetailsRepository.save(bm);
			return ResponseEntity.ok(new MessageResponse("streamurl Updated Successfully"));
		} else {

			return ResponseEntity.ok(new MessageResponse("streamurl Id Not Exists"));
		}

	}
	
	
	public ResponseEntity<?> StreamUrlList() {

		List<StreamDetails> list = new ArrayList<>();

			list = streamdetailsRepository.findAll();

		if (list.size() > 0) {
			return new ResponseEntity<List<StreamDetails>>(list, HttpStatus.OK);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("No content"));
		}

	}

}
