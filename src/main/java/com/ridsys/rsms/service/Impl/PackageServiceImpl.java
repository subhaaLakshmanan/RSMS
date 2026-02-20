package com.ridsys.rsms.service.Impl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.poi.ss.formula.ptg.Ptg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.RcasVerify;
import com.ridsys.rsms.models.AddonPackageUpdateHistory;
import com.ridsys.rsms.models.Broadcaster;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.CategoryMaster;
import com.ridsys.rsms.models.ChannelTypeMaster;
import com.ridsys.rsms.models.ChannelUpdateHistory;
import com.ridsys.rsms.models.ComboPackages;
import com.ridsys.rsms.models.ComboPackageUpdateHistory;
import com.ridsys.rsms.models.CommissionCalculation;
import com.ridsys.rsms.models.DistributorMaster;
import com.ridsys.rsms.models.Fingerprint;
import com.ridsys.rsms.models.LcoCommissionMaster;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.PackageMasterUpdateHistory;
import com.ridsys.rsms.models.PackageUpdateHistory;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.TaxMaster;
import com.ridsys.rsms.models.AddonPackage;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.repository.AddonPackageUpdateHistoryRepository;
import com.ridsys.rsms.repository.AddonpackageMstRepository;
import com.ridsys.rsms.repository.BroadcasterRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.CategoryRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.ChannelTypeRepository;
import com.ridsys.rsms.repository.ChannelUpdateHistoryRepository;
import com.ridsys.rsms.repository.ComboPacakgeUpdateHistoryRepository;
import com.ridsys.rsms.repository.ComboPackagesRepository;
import com.ridsys.rsms.repository.DistributorRepository;
import com.ridsys.rsms.repository.LcoCommissionMasterRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackageMasterUpdateHistoryRepository;
import com.ridsys.rsms.repository.PackageUpdateHistoryRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.TaxMasterRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.request.AddonRequest;
import com.ridsys.rsms.request.ChannelRequest;
import com.ridsys.rsms.request.ChannelUpdateRequest;
import com.ridsys.rsms.request.PackageRequest;
import com.ridsys.rsms.request.RateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ExcelService;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.PackService;
import com.ridsys.rsms.service.ProductTypeService;

import javax.persistence.Entity;
import javax.persistence.EntityNotFoundException;

@Service
public class PackageServiceImpl implements PackService {
	@Autowired
	private PackagesRepository packageRepository;

	@Autowired
	private ChannelRepository channelRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private LcoCommissionMasterRepository lcocommissionmasterRepository;
	@Autowired
	private ChannelUpdateHistoryRepository channelupdatehistoryRepository;
	@Autowired
	private CasMasterRepository casmasterRepository;
	@Autowired
	private LcoGroupMasterRepository lcogroupmasterReposiory;
	@Autowired
	private TaxMasterRepository taxmasterRepository;
	@Autowired
	private PackageMasterUpdateHistoryRepository packagemasterupdatehistoryRepository;
	@Autowired
	private addonpackageRepository addonpackrespository;
	@Autowired
	private PackageUpdateHistoryRepository packageupdatehistoryRepository;
	@Autowired
	private ComboPacakgeUpdateHistoryRepository combopackageupdatehistoryRespository;
	@Autowired
	private ComboPackagesRepository combopackageRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;
	@Autowired
	private MasterRepository masterRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private AddonPackageUpdateHistoryRepository addonpackageupdatehistoryRepository;
	@Autowired
	private CategoryRepository categoryRepository;
	@Autowired
	private DistributorRepository distributorRepository;
	@Autowired
	private ChannelTypeRepository channeltypeRepository;
	@Autowired
	private BroadcasterRepository broadcasterRepository;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private CommonClass c;
	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private IsactiveService iss;
	@Autowired
	private AddonpackageMstRepository addonpackagemstRepository;

	@Override
	public ResponseEntity<?> getpackagelist(String role, String username) {

		try {

			boolean isoperator = role.equals(iss.operator);
			if (isoperator) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				int operatorid = op != null ? op.getOperatorid() : 0;
				String baselist = c.getAvailableproductByCastypeOperatorId(operatorid, pt.basetype);

				List<Packages> oppacklist = packageRepository.getallBaseListForOperator(baselist);
//				List<PackageMaster> oppacklist = c.getallBaseChannelsByCastypeOperatorid(pt.rcastype, operatorid,
//						pt.basetype);

				if (!oppacklist.isEmpty()) {
					return ResponseEntity.ok(oppacklist);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			List<Packages> list = packageRepository.getallactivelist();
			if (!list.isEmpty()) {

//				for (Packages p : list) {
//
//					LcoCommissionMaster lcm = lcocommissionmasterRepository
//							.getLcoCommissionByProductIdProductTypeGroupId(p.getOrderid(), pt.basetype,
//									lcogroupmasterReposiory.getOneGroupId());
//
//					if (lcm != null) {
//						p.setCustomeramount(lcm.getCommissionvalue());
//						p.setIspercentage(lcm.isIspercentage());
//					} else {
//						p.setCustomeramount(0.00);
//						p.setIspercentage(false);
//					}
//
//				}

				return ResponseEntity.ok(list);

			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getpackageListforbulk(String role, String username) {
		Map<String, Integer> responsemap = new LinkedHashMap<>();
		try {
			boolean isoperator = role.equalsIgnoreCase(iss.operator);
			List<Packages> list = packageRepository.getallactivelist();
			if (list.size() > 0) {
				for (Packages p : list) {
//					Map<String, Integer> map = new LinkedHashMap<>();
					responsemap.put(p.getPackagename() + "(" + p.getOrderid() + ")", p.getOrderid());

				}
			}
			if (isoperator) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				int operatorid = op != null ? op.getOperatorid() : 0;
				String productlist = c.getAvailableProductByTypeOperatorid(pt.basetype, operatorid);
				System.out.println("productlist:" + productlist);

//				List<Packages> packlist = packageRepository.getOpPackageList(productlist);
				List<Packages> packlist = packageRepository.getOperatorPackageList(productlist);
				System.out.println("size:" + packlist.size());
				if (packlist.size() > 0) {
					for (Packages p : packlist) {

						responsemap.put(p.getPackagename() + "(" + p.getOrderid() + ")", p.getOrderid());

					}
				}

			}

			if (responsemap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(responsemap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getAddonListforbulk() {
		Map<String, Integer> responsemap = new LinkedHashMap<>();
		try {
			List<AddonPackage> list = addonpackrespository.getallactivelist();

			for (AddonPackage p : list) {

				responsemap.put(p.getAddon_package_name().trim() + "(" + p.getOrder_id() + ")", p.getOrder_id());
			}
			if (responsemap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getAlacarteListforbulk() {
		Map<String, Integer> responsemap = new LinkedHashMap<>();
		try {
			List<channel> list = channelRepository.getActiveChannellist();

			for (channel p : list) {

				responsemap.put(p.getChannelname().trim() + "(" + p.getChannelid() + ")", p.getChannelid());
			}
			if (responsemap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> createpackageservice(String package_name, String package_desc, double package_rate,
			MultipartFile file, int order_id, double tax_amount, double commission, double customer_amount,
			double mso_amount, boolean ispercentage, String role, String username) {

		boolean result = false;
//		System.out.println("ispercentage:" + ispercentage);
//		if (file == null || file.equals("")) {
//			return ResponseEntity.badRequest().body(new MessageResponse("Please Select valid package logo"));
//		}

		if (order_id != 0) {

			int ordercount = packageRepository.getcountbyorderid(order_id);// checking order id count in package
			if (ordercount == 0) {
				ordercount = packagemasterRepository.getcountbyReferenceAndType(order_id, pt.basetype);// checking order
																										// id count in
																										// package
																										// master
				if (ordercount == 0) {
					ordercount = addonpackrespository.getcountbyOrderId(order_id);// checking order id count in addon
																					// package
					if (ordercount == 0) {
						ordercount = channelRepository.getcountbyProductid(order_id);// checking order id count in
																						// channel
					}
				}

			}
			int packcount = packageRepository.getcountbypackname(package_name);// checking package name count
			System.out.println("packcount:" + packcount);
			if (ordercount == 1 && packcount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Reference Id Already Exists"));

			}
			if (packcount == 1 && ordercount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Package Name Already Exists"));

			}
			if (ordercount == 1 && packcount == 1) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Package Name And  Reference Id Already Exists"));

			}
			if (ordercount == 0 && packcount == 0) {
				Dateformat datef = new Dateformat();

				// insert into packages

				Packages pk = new Packages(Dateformat.getCurrentDatetime(), iss.true_isactive, order_id, package_desc,
						package_name, "NULL", package_rate, iss.initial_value, "0"); // subha modified add channellist
																						// is null
//				pk.setPackage_desc(package_desc);
//				pk.setPackage_name(package_name);
//				pk.setPackage_rate(package_rate);
//				pk.setCreated_date(Dateformat.getCurrentDatetime());
//				pk.setIsactive(iss.true_isactive);
//				pk.setPackage_logo("");
//				pk.setOrder_id(order_id);

				packageRepository.save(pk);

				if (pk.getPackageid() != 0) {
					int lastid = packageRepository.getlastpackid();
					// save logo to package
					String filepath = savelogo(file, lastid, pt.basetype);

					// insert into package update history
					PackageUpdateHistory puh = new PackageUpdateHistory(iss.initial_value, package_name,
							iss.initial_value, package_desc, iss.initial_value, filepath, iss.initial_double_value,
							package_rate, lastid, iss.initial_value, iss.initial_value, datef.getCurrentDatetime());

					packageupdatehistoryRepository.save(puh);

					if (puh.getId() != 0) {
						// insert into lco commission
						LcoCommissionMaster lcm = new LcoCommissionMaster(order_id, commission,
								iss.initial_double_value, iss.true_isactive, datef.getCurrentDatetime(), role,
								pt.basetype, package_name, ispercentage, lcogroupmasterReposiory.getOneGroupId());
						lcocommissionmasterRepository.save(lcm);

						if (lcm.getId() != 0) {
							// insert the package based on cas type
							for (CasMaster cc : casmasterRepository.findallisactive()) {

								CommissionCalculation cm = c.getcommissioncalculation(package_rate, pt.basetype,
										lcogroupmasterReposiory.getOneGroupId(), order_id);// Calculating commission
																							// value

								int casrefcount = 0;
								if (cc.getCasname().equals(iss.icasid)) {
									casrefcount = packagemasterRepository.getcountbyProductCasAndType(order_id,
											cc.getId(), pt.basetype);// checking icas product id
								} else {
									casrefcount = packagemasterRepository.getcountbyProductCas(order_id, cc.getId());
								}
								if (casrefcount == 0) {
									// insert into package master

									PackageMaster pm = new PackageMaster(package_name, order_id,
											BigDecimal.valueOf(package_rate), iss.true_isactive,
											datef.getCurrentDatetime(), cc.getId(), pt.basetype, order_id,
											cm.getTax_amount(), cm.getCommission_amount(),
											BigDecimal.valueOf(cm.getCustomer_amount()),
											BigDecimal.valueOf(cm.getMso_amount()));
									packagemasterRepository.save(pm);
									if (pm.getId() != 0) {

										// insert into package master update history
										PackageMaster pmo = packagemasterRepository.getlastid();
										PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(
												iss.initial_value, package_name, iss.initial_integer_value, order_id,
												iss.initial_double_value, package_rate, iss.initial_integer_value,
												cc.getId(), iss.initial_integer_value, pt.basetype, iss.false_isdefault,
												iss.false_isdefault, datef.getCurrentDatetime(), pmo.getId(),
												iss.initial_integer_value, order_id, iss.initial_double_value,
												cm.getTax_amount(), iss.initial_double_value,
												cm.getCommission_amount());
										packagemasterupdatehistoryRepository.save(pmuh);
										if (pmuh.getId() != 0) {
											result = true;
										}

									}
								} else {
									return ResponseEntity.status(HttpStatus.BAD_REQUEST)
											.body(new MessageResponse("Cas Product Id Already Exists"));

								}

							}
						}
					}
				}

				if (result) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Package Created Successfully"));

				} else {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Package Creation Failed"));

				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your Reference id"));
			}

//			return ResponseEntity.ok(new MessageResponse("Package Created Successfully"));

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input Value"));
		}

	}

	public ResponseEntity<?> createaddonpackservice(AddonRequest addonreq) {
		boolean result = false;
		try {

			Dateformat datef = new Dateformat();

			int ordercount = addonpackrespository.getcountbyOrderId(addonreq.getOrder_id());// checking order id count
																							// in addonpackage
			if (ordercount == 0) {
				ordercount = packageRepository.getcountbyorderid(ordercount);// checking order id count in package
				if (ordercount == 0) {
					ordercount = packagemasterRepository.getcountbyProductCas(addonreq.getOrder_id(), pt.addontype);// checking
																													// count
																													// in
																													// pakage
																													// master
					if (ordercount == 0) {
						ordercount = channelRepository.getcountbyProductid(addonreq.getOrder_id());// checking count in
																									// channel
					}
				}
			}
			int packcount = addonpackrespository.getcountbyPackagename(addonreq.getAddon_package_name());// Getting
																											// package
																											// name
																											// count

			System.out.println("ordercount:" + ordercount + "packcount:" + packcount);
			if (ordercount > 0 && packcount == 0) {

				return ResponseEntity.badRequest().body(new MessageResponse("Reference id already Exists"));
			}
			if (packcount > 0 && ordercount == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Package Name already Exists"));

			}
			if (ordercount > 0 && packcount > 0) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Package Name and Reference Id already Exists"));
			}
			if (ordercount == 0 && packcount == 0) {
//					MultipartFile file=addonreq.getAddon_package_logo();
//				Long userid = userRepository.finduseridbyUsername(addonreq.getUsername());
				AddonPackage ap = new AddonPackage(addonreq.getAddon_package_name(), addonreq.getAddon_package_rate(),
						addonreq.getAddon_package_description(), Dateformat.getCurrentDatetime(),
						addonreq.getOrder_id(), addonreq.getBroadcaster_id(), iss.initial_integer_value,
						iss.true_isactive, "NULL"); // addon package channel list null value set by subha
				addonpackrespository.save(ap);

				if (ap != null) {
					int lastid = addonpackrespository.getlastid();
//					String filepath=savelogo(file,lastid,pt.addontype);

					AddonPackageUpdateHistory apuh = new AddonPackageUpdateHistory(addonreq.getAddon_package_name(),
							iss.initial_value, addonreq.getAddon_package_description(), iss.initial_value, lastid,
							addonreq.getAddon_package_rate(), iss.initial_double_value, addonreq.getBroadcaster_id(),
							iss.initial_integer_value, Dateformat.getCurrentDatetime());

					addonpackageupdatehistoryRepository.save(apuh);

					if (apuh != null) {

						LcoCommissionMaster lcm = new LcoCommissionMaster(addonreq.getOrder_id(),
								addonreq.getCommission(), iss.initial_double_value, iss.true_isactive,
								datef.getCurrentDatetime(), addonreq.getRole(), pt.addontype,
								addonreq.getAddon_package_name(), addonreq.getIspercentage(),
								lcogroupmasterReposiory.getOneGroupId());

						lcocommissionmasterRepository.save(lcm);
						if (lcm != null) {

							for (CasMaster cc : casmasterRepository.findallisactive())// insert the addon package based
																						// on cas type
							{
								CommissionCalculation cm = c.getcommissioncalculation(addonreq.getAddon_package_rate(),
										pt.addontype, lcogroupmasterReposiory.getOneGroupId(), addonreq.getOrder_id());// Getting
																														// commission
																														// value
																														// from
																														// calculation

								// insert into package master

								System.out.println(" mso amount  ---- " + cm.getMso_amount());
								PackageMaster pm = new PackageMaster(addonreq.getAddon_package_name(),
										addonreq.getOrder_id(), BigDecimal.valueOf(addonreq.getAddon_package_rate()),
										iss.true_isactive, datef.getCurrentDatetime(), cc.getId(), pt.addontype,
										addonreq.getOrder_id(), cm.getTax_amount(), cm.getCommission_amount(),
										BigDecimal.valueOf(cm.getCustomer_amount()),
										BigDecimal.valueOf(cm.getMso_amount()));

								packagemasterRepository.save(pm);
								if (pm != null) {
									PackageMaster pmo = packagemasterRepository.getlastid();
									// insert data into package master update history
									PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(iss.initial_value,
											addonreq.getAddon_package_name(), iss.initial_integer_value,
											addonreq.getOrder_id(), iss.initial_double_value,
											addonreq.getAddon_package_rate(), iss.initial_integer_value, cc.getId(),
											iss.initial_integer_value, pt.addontype, iss.false_isdefault,
											iss.false_isdefault, datef.getCurrentDatetime(), pmo.getId(),
											iss.initial_integer_value, addonreq.getOrder_id(), iss.initial_double_value,
											cm.getTax_amount(), iss.initial_double_value, cm.getCommission_amount());

									packagemasterupdatehistoryRepository.save(pmuh);
									if (pmuh != null) {
										result = true;
									} else {
										result = false;
									}

								}
							}

						}
					}
				}

				return ResponseEntity.ok(new MessageResponse("Addon Package Created Successfully"));
			}

			else {

				return ResponseEntity.badRequest()
						.body(new MessageResponse("Please check Reference id and Packagename"));
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (result) {
			return ResponseEntity.ok(new MessageResponse("Addon Package Created Successfully"));

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Addon Package Creation Failed"));
		}

	}

	public ResponseEntity<?> updateaddonservice(AddonRequest addonreq) {

		boolean result = false;
		try {

			Dateformat datef = new Dateformat();
			if (addonreq.getAddon_package_name() != null && addonreq.getAddon_package_description() != null
					&& addonreq.getId() != 0) {
				int packcount = addonpackrespository.getcountbyPackagenameAndid(addonreq.getAddon_package_name(),
						addonreq.getId());// checking addonpackage name count
				System.out.println("pcacknamecount:" + packcount);
				if (packcount > 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Addon Package name Already Exists"));
				}
				if (packcount == 0) {
					// insert into addon pacakge update history
					AddonPackage ap = addonpackrespository.getaddonbyid(addonreq.getId());
					AddonPackageUpdateHistory apuh = new AddonPackageUpdateHistory(addonreq.getAddon_package_name(),
							ap.getAddon_package_name(), addonreq.getAddon_package_description(),
							ap.getAddon_package_description(), addonreq.getId(), addonreq.getAddon_package_rate(),
							ap.getAddon_package_rate(), addonreq.getBroadcaster_id(), ap.getBroadcaster_id(),
							Dateformat.getCurrentDatetime(), ap.getAddon_channel_list(), ap.getAddon_channel_list());
					addonpackageupdatehistoryRepository.save(apuh);

					if (apuh != null) {
						// insert into addonpackage
						ap.setAddon_package_description(addonreq.getAddon_package_description());
						ap.setAddon_package_name(addonreq.getAddon_package_name());
						ap.setAddon_package_rate(addonreq.getAddon_package_rate());
						ap.setBroadcaster_id(addonreq.getBroadcaster_id());
						ap.setId(ap.getId());
						addonpackrespository.save(ap);
						if (ap != null) {
							// update lcocommisson
							int res = lcocommissionmasterRepository.update(addonreq.getCommission(),
									addonreq.getIspercentage(), lcogroupmasterReposiory.getOneGroupId(),
									addonreq.getOrder_id(), pt.addontype, addonreq.getAddon_package_name(),
									datef.getCurrentDatetime());
							if (res > 0) {
								// update pacakge master
								updatepackagemaster(addonreq.getOrder_id(), pt.addontype,
										addonreq.getAddon_package_rate(), addonreq.getAddon_package_name());
							}
						}
					}
				}
				return ResponseEntity.ok(new MessageResponse("Addon Package Updated Successfully"));

			} else {
				return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
			}
		}

		catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (result) {
			return ResponseEntity.ok(new MessageResponse("Addon Package Updated Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Addon Package Updation Failed"));
		}
	}

	public ResponseEntity<?> managepackages(int packageid) {
		List<Map<String, Object>> list = new ArrayList<>();
		Map<String, Object> map = new HashMap<>();
		Packages pk = packageRepository.getById(packageid);

		String packidlist = packagemasterRepository.getPackidListByIdType(pk.getOrderid(), pt.basetype);// Getting
																										// pacakge
																										// id list
		int subcount = smartcardpackageRepository.getcountbyPackageid(packidlist);
		List<AddonPackage> combolist = addonpackrespository.getReferenceById(packageid, pt.basetype, pt.basetype);
		int combocount = combolist.size();
		String existingchanlist = pk.getChannellist();
		System.out.println("existingchanlist:" + existingchanlist);
		existingchanlist = existingchanlist == null || existingchanlist.equals("") ? "0" : existingchanlist;
		String exitaddonlist = combopackageRepository.getByPackIdType(packageid, pt.basetype, pt.basetype);// package
																											// type
																											// 1,product
																											// type 1
		exitaddonlist = exitaddonlist == null || exitaddonlist.equals("") ? "0" : exitaddonlist;
		String existaddonchannellist = addonpackrespository.getaddonchanlist(exitaddonlist);
		existaddonchannellist = existaddonchannellist == null || existaddonchannellist.equals("") ? "0"
				: existaddonchannellist;
//		List<ChannelDTO> available_channellist = new ArrayList<>();
//		List<ChannelDTO> added_channellist = new ArrayList<>();

//		int broadcasterid = 0;

//		System.out.println("existingchanlist" + existingchanlist);
//		System.out.println("exitaddonlist" + exitaddonlist);
//		System.out.println("existaddonchannellist" + existaddonchannellist);
		String shoulnot_show_list = "0";
		String listvalue = existingchanlist + "," + existaddonchannellist + "," + shoulnot_show_list;
		Set<String> uniqueValues = new LinkedHashSet<>(Arrays.asList(listvalue.split(",")));
//		Set<String> uniqueValues = new HashSet<>(Arrays.asList(listvalue.split(",")));
		String alllist = String.join(",", uniqueValues);
//		System.out.println("alllist:" + alllist + "size:" + alllist.length());
//		List<ChannelDTO> existalacarte = new ArrayList<>();
//		if (broadcasterid == 0) {
		System.out.println("alllist:" + alllist);
		List<ChannelDTO> available_channellist = channelRepository.getalacartelistbychan(alllist);
//		System.out.println("available_channellist count:" + available_channellist);
//		} else {
//			available_channellist = channelRepository.getalacarteList(alllist, broadcasterid);
//
//		}

		existingchanlist = existingchanlist.endsWith(",") ? existingchanlist.substring(0, existingchanlist.length() - 1)
				: existingchanlist;
		existingchanlist = existingchanlist.startsWith(",") ? existingchanlist.substring(1, existingchanlist.length())
				: existingchanlist;
		existaddonchannellist = existaddonchannellist.endsWith(",")
				? existaddonchannellist.substring(0, existaddonchannellist.length() - 1)
				: existaddonchannellist;
		existaddonchannellist = existaddonchannellist.startsWith(",")
				? existaddonchannellist.substring(1, existaddonchannellist.length())
				: existaddonchannellist;

		List<ChannelDTO> added_channellist = channelRepository.getAddedalacartelistbychan(existingchanlist,
				existaddonchannellist);
		System.out.println("added_channellist***" + added_channellist);
		System.out.println("addedchanellist:" + added_channellist);
		int available_chan_count = available_channellist.size();
		int added_chan_count = added_channellist.size();
//		System.out.println("available_chan_count***" + available_chan_count + "added_chan_count:" + added_chan_count);
//		List<addonpackage> availableaddonlist = new ArrayList<>();
//		if (broadcasterid == 0) {

		System.out.println("existingchanlist:" + existingchanlist + "exitaddonlist:" + exitaddonlist);
		/// new implementation

		String existingaddonchanlist = addonpackrespository.getaddonchanlist(exitaddonlist);// existing addonchannelist
																							// based on available
																							// bouquet existaddonlist is
																							// available bouquet
		System.out.println("exitaddonlist:" + exitaddonlist);
		System.out.println("existingaddonchanlist:" + existingaddonchanlist);
		existingaddonchanlist = existingaddonchanlist != null ? existingaddonchanlist : "0";
		System.out.println("existingaddonchanlist:" + existingaddonchanlist);
		String existchanbouquet = addonpackrespository.getAvailableBouquetIds(existingaddonchanlist);
		System.out.println("existchanbouquet:" + existchanbouquet);
		List<AddonPackage> availableaddonlist = addonpackrespository.getavilablechan(existingchanlist, existchanbouquet,
				pt.addontype);// product type 2
		//
//		List<AddonPackage> availableaddonlist = addonpackrespository.getavilablechan(existingchanlist, exitaddonlist,
//				pt.addontype);// product type 2

//		System.out.println("availableaddonlist:" + availableaddonlist);
//		}
//		else {
//			availableaddonlist = addonpackrespository.getavilablechanbyChAddBroad(existingchanlist, exitaddonlist,
//					broadcasterid, pt.addontype);
//		}

		List<AddonPackage> addedaddonlist = addonpackrespository.getAddedaddonlist(packageid, pt.basetype, pt.basetype);// package
																														// type
																														// 1
																														// and
																														// product
																														// type
																														// 1
//		System.out.println("addedaddonlist:" + addedaddonlist);

		int availablebouquetcount = availableaddonlist.size();
		int bouquetcount = addedaddonlist.size();

		int alacarte_count = channelRepository.getcountbychanlist(existingchanlist, iss.ratecheck);

		map.put("Package_Name", pk.getPackagename());
		map.put("Package_Rate", pk.getPackagerate());
		map.put("Package_view_Count", subcount);
		map.put("Channel_count", alacarte_count);
		map.put("Bouquet_count", combocount);
		map.put("Available_Alacarte", available_channellist);
		map.put("Added_Alacarte", added_channellist);
		map.put("Available_addon", availableaddonlist);
		map.put("Added_addon", addedaddonlist);
		map.put("Available_alacarte_count", available_chan_count);
		map.put("Added_alacarte_count", added_chan_count);
		map.put("Available_addon_count", availablebouquetcount);
		map.put("Added_addon_count", bouquetcount);

		list.add(map);

		return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);

	}

	public ResponseEntity<?> manageaddonpackage(int id) {

		List<Map<String, Object>> list = new ArrayList<>();
		Map<String, Object> map = new HashMap<>();
		try {

			AddonPackage ap = addonpackrespository.getById(id);
			String existingchanlist = addonpackrespository.getAddonChanListById(id);
			existingchanlist = existingchanlist == null || existingchanlist.equals("") ? "0" : existingchanlist;

			String existingaddonlist = combopackageRepository.getByPackIdType(id, pt.addontype, pt.basetype);// package
																												// tpe 1
																												// and
																												// product
																												// type
																												// 2

			existingaddonlist = existingaddonlist == null || existingaddonlist.equals("") ? "0" : existingaddonlist;
			// new implementation********************************************************
			System.out.println("existingaddonlist**********************:" + existingaddonlist);
			String exapacklist = combopackageRepository.getExistingBouquetId(id, pt.addontype, pt.basetype);// package
																											// type 1
																											// product
																											// type 2
																											// available
																											// in
																											// bouquet

			exapacklist = exapacklist != null ? exapacklist : "0";
			exapacklist = exapacklist.endsWith(",") ? exapacklist.substring(0, exapacklist.length() - 1) : exapacklist;
			System.out.println("existingaddonpacklist**********************:" + exapacklist);

			String existreferenceid = combopackageRepository.getExistingReferenceid(pt.basetype, pt.addontype,
					exapacklist, id);
			existreferenceid = existreferenceid != null ? existreferenceid : "0";
			existreferenceid = existreferenceid.endsWith(",")
					? existreferenceid.substring(0, existreferenceid.length() - 1)
					: existreferenceid;
			System.out.println("existingreferenceid:" + existreferenceid);
//			String getbouquetavailableinanotherbouq = combopackageRepository
//					.getExistingRefeenceidNotinPackageid(exapacklist, pt.basetype, pt.addontype, existreferenceid);
//			getbouquetavailableinanotherbouq = getbouquetavailableinanotherbouq != null
//					? getbouquetavailableinanotherbouq
//					: "0";
//			getbouquetavailableinanotherbouq = getbouquetavailableinanotherbouq.endsWith(",")
//					? getbouquetavailableinanotherbouq.substring(0, getbouquetavailableinanotherbouq.length() - 1)
//					: getbouquetavailableinanotherbouq;
//			System.out.println("getbouquetavailableinanotherbouq:" + getbouquetavailableinanotherbouq);

			if (!existingaddonlist.equals("0") && !existreferenceid.equals("0")) {
				existingaddonlist = existingaddonlist + "," + existreferenceid;
			} else if (existingaddonlist.equals("0") && !existreferenceid.equals("0")) {
				existingaddonlist = existreferenceid;
			}

			System.out.println("existingaddonlist:" + existingaddonlist);
//			if (!getbouquetavailableinanotherbouq.equals("0")) {
//				existingaddonlist = existingaddonlist + "," + getbouquetavailableinanotherbouq;
//			}
//			System.out.println("existingaddonlist1:" + existingaddonlist);

			System.out.println("final existingaddonlist**********************:" + existingaddonlist);

			// end new****************************

			String existingaddonchanlist = addonpackrespository.getAddonChanList(existingaddonlist);

			existingaddonchanlist = existingaddonchanlist == null || existingaddonchanlist.equals("") ? "0"
					: existingaddonchanlist;
			System.out.println("existingchanlist:" + existingchanlist);

			System.out.println("existingaddonchanlist:" + existingaddonchanlist);
			String should_not_show_list = addonpackrespository.getnotshownlist(id, pt.basetype, pt.addontype);
			should_not_show_list = should_not_show_list == null || should_not_show_list.equals("") ? "0"
					: should_not_show_list;
			System.out.println("should_not_show_list:****" + should_not_show_list);
			String listvalue = existingchanlist + "," + existingaddonchanlist + "," + should_not_show_list;
			System.out.println("listvalue*****:" + listvalue);
//			Set<String> uniqueValues = new LinkedHashSet<>(Arrays.asList(listvalue.split(",")));
			Set<String> uniqueValues = Arrays.stream(listvalue.split(",")).map(String::trim)
					.collect(Collectors.toCollection(LinkedHashSet::new));

			System.out.println("uniqueValues*****:" + uniqueValues);
//			Set<String> uniqueValues = new HashSet<>(Arrays.asList(listvalue.split(",")));
			String alllist = String.join(",", uniqueValues);
			System.out.println("alllist*****:" + alllist);
			List<ChannelDTO> available_channellist = new ArrayList<>();
			System.out.println("testing");
			if (ap.getBroadcaster_id() == 0) {
				System.out.println("tesitn");
				available_channellist = channelRepository.getalacartelistbychan(alllist);
			} else {
//			  System.out.println("tesitnbr");
				available_channellist = channelRepository.getalacarteList(alllist, ap.getBroadcaster_id());
			}
//			System.out.println("available_channellist" + available_channellist);

			existingchanlist = existingchanlist.endsWith(",")
					? existingchanlist.substring(0, existingchanlist.length() - 1)
					: existingchanlist;
			existingchanlist = existingchanlist.startsWith(",")
					? existingchanlist.substring(1, existingchanlist.length())
					: existingchanlist;
			existingaddonchanlist = existingaddonchanlist.endsWith(",")
					? existingaddonchanlist.substring(0, existingaddonchanlist.length() - 1)
					: existingaddonchanlist;
			existingaddonchanlist = existingaddonchanlist.startsWith(",")
					? existingaddonchanlist.substring(1, existingaddonchanlist.length())
					: existingaddonchanlist;

			System.out.println("existingaddonchanlist:" + existingaddonchanlist);
			System.out.println("existingchanlist:" + existingchanlist);
//			List<ChannelDTO> added_channellist = new ArrayList<>();
			List<ChannelDTO> added_channellist = channelRepository.getAddedalacartelistbychan(existingchanlist,
					existingaddonchanlist);
			int available_channel_count = available_channellist.size();
			int added_channel_count = added_channellist.size();
			List<AddonPackage> available_addonlist = new ArrayList<>();
//			System.out.println("broadcasterid***********:" + ap.getBroadcaster_id());
			if (ap.getBroadcaster_id() == 0) {
				available_addonlist = addonpackrespository.getavilablechans(existingchanlist, existingaddonlist,
						pt.addontype, id);

			} else {
				available_addonlist = addonpackrespository.getaddonavilablechanbyChAddBroad(existingchanlist,
						existingaddonlist, ap.getBroadcaster_id(), pt.addontype, id);

			}
			System.out.println("existingaddonlist:" + existingaddonlist + "existingchanlist:" + existingchanlist);

//			System.out.println("availableaddonlist:***" + available_addonlist);
			List<AddonPackage> added_addonlist = addonpackrespository.getAddedaddonlist(id, pt.basetype, pt.addontype);// package
																														// type
																														// 1,product
																														// type
																														// 2
			int available_addon_count = available_addonlist.size();
			int added_addon_count = added_addonlist.size();

			int alacarte_count = channelRepository.getcountbychanlist(existingchanlist, iss.ratecheck);// pay channel
																										// count
			int fta_count = channelRepository.getcountbyFtachanlist(existingchanlist, iss.ratecheck);

			map.put("Addon_Package_Name", ap.getAddon_package_name());
			map.put("Addon_Package_Rate", ap.getAddon_package_rate());
			map.put("Pay_Channel_Count", alacarte_count);
			map.put("Fta_Count", fta_count);
			map.put("Available_Alacarte", available_channellist);
			map.put("Added_Alacarte", added_channellist);
			map.put("Available_Addon", available_addonlist);
			map.put("Added_Addon", added_addonlist);
			map.put("Available_alacarte_count", available_channel_count);
			map.put("Added_alacarte_count", added_channel_count);
			map.put("Available_addon_count", available_addon_count);
			map.put("Added_addon_count", added_addon_count);
			list.add(map);

		} catch (Exception e) {

			System.out.println("Exception:" + e.getMessage());
			return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);
	}

	public ResponseEntity<?> targetaddingalacartelistbypackage(int packageid, String channelist) {
		List<Map<String, Object>> rlist = new ArrayList<>();
		Map<String, Object> map = new HashMap<>();
		channelist = channelist.endsWith(",") ? channelist.substring(0, channelist.length() - 1) : channelist;
		List<ChannelDTO> list = channelRepository.getchanneldetails(channelist);
		boolean channelmodified = true;
		map.put("selectedchannels", list);
		map.put("channelmodified", channelmodified);
		rlist.add(map);
		return new ResponseEntity<List<Map<String, Object>>>(rlist, HttpStatus.OK);
	}

	public ResponseEntity<?> targetaddingalacartelistbyAddonpackage(int id, String channelist) {
		List<Map<String, Object>> rlist = new ArrayList<>();
		Map<String, Object> map = new HashMap<>();
		if (channelist.isEmpty()) {
			channelist = "0";
		}
		channelist = channelist.endsWith(",") ? channelist.substring(0, channelist.length() - 1) : channelist;
		List<ChannelDTO> list = channelRepository.getchanneldetails(channelist);
		boolean channelmodified = true;
		map.put("selectedchannels", list);
		map.put("channelmodified", channelmodified);
		rlist.add(map);
		return new ResponseEntity<List<Map<String, Object>>>(rlist, HttpStatus.OK);
	}

	public ResponseEntity<?> targetaddingbouquetlistbypackage(int packageid, String bouquetlist) {
		ProductTypeService pt = new ProductTypeService();
		List<Map<String, Object>> rlist = new ArrayList<>();
		Map<String, Object> map = new HashMap<>();
		bouquetlist = bouquetlist.endsWith(",") ? bouquetlist.substring(0, bouquetlist.length() - 1) : bouquetlist;
		List<AddonPackage> list = addonpackrespository.getaddoniddetails(bouquetlist);
		String exitaddonlist = combopackageRepository.getByPackIdType(packageid, pt.basetype, pt.basetype);
		bouquetlist = addonpackrespository.addonidlist(bouquetlist);
		String removedaddon = removeelements(bouquetlist, exitaddonlist);
		String removedaddonchannellist = addonpackrespository.getaddonchanlist(removedaddon);
		boolean addonmodified = true;
		map.put("selectedbouquet", list);
		map.put("removed_addon_channellist", removedaddonchannellist);
		map.put("addonmodified", addonmodified);
		rlist.add(map);
		return new ResponseEntity<List<Map<String, Object>>>(rlist, HttpStatus.OK);

	}

	public ResponseEntity<?> targetaddingbouquetlistbyAddonpackage(int id, String bouquetlist) {

		ProductTypeService pt = new ProductTypeService();
		List<Map<String, Object>> rlist = new ArrayList<>();
		Map<String, Object> map = new HashMap<>();
		if (bouquetlist.isEmpty()) {
			bouquetlist = "0";
		}
		bouquetlist = bouquetlist.endsWith(",") ? bouquetlist.substring(0, bouquetlist.length() - 1) : bouquetlist;
		List<AddonPackage> list = addonpackrespository.getaddoniddetails(bouquetlist);
		String existaddonlist = combopackageRepository.getByPackIdType(id, pt.addontype, pt.basetype);
		bouquetlist = addonpackrespository.addonidlist(bouquetlist);
		String removeaddon = removeelements(bouquetlist, existaddonlist);
		String removedaddonchanlist = addonpackrespository.getaddonchanlist(removeaddon);
		boolean addonmodified = true;
		map.put("selectedaddon", list);
		map.put("removed_addon_channellist", removedaddonchanlist);
		map.put("addonmodified", addonmodified);
		rlist.add(map);
		return new ResponseEntity<List<Map<String, Object>>>(rlist, HttpStatus.OK);

	}

	public ResponseEntity<?> AddingdAlacarteToPackage(int packageid, String selectedchannellist,
			boolean channelmodified) {
		boolean result = false;
		try {

			int packagetype = pt.addontype;// package type for alacarte is 2
			int producttype = pt.basetype;// product type of base is 1
			if (channelmodified) {
				List<ChannelDTO> selectedchannels = new ArrayList<>();
				if (selectedchannellist.isEmpty()) {
					selectedchannellist = "0";
				} else {
					selectedchannellist = selectedchannellist.endsWith(",")
							? selectedchannellist.substring(0, selectedchannellist.length() - 1)
							: selectedchannellist;
					System.out.println("selectedchannellist&&&&&&" + selectedchannellist + "packageid:" + packageid);
					selectedchannels = channelRepository.getchanneldetails(selectedchannellist);
				}

				System.out.println("selectedchannels&&&&&&&&" + selectedchannels.size());
				List<ComboPackages> combolist = combopackageRepository.getListByPackId(packageid, producttype);
				String pre_added_channel = "";
				if (!combolist.isEmpty()) {
					for (ComboPackages cp : combolist) {
						if (cp.getPackagetype() == pt.basetype) {
							String bchannels = addonpackrespository.getAddonChanListById(cp.getReferenceid());
							pre_added_channel += bchannels + ",";
						}

					}
				} else {
					pre_added_channel = "0";
				}
				// delete old combo package data
				int combo_data_count = combopackageRepository.getcombocount(packagetype, producttype, packageid);
				String old_reference_id = "";
				if (combo_data_count != 0) {

					old_reference_id = combopackageRepository.getByPackIdType(packageid, producttype, packagetype);
					System.out.println("old data delete");
					int res = combopackageRepository.deletealldata(packagetype, producttype, packageid);
					System.out.println("old data delete after");
				}
				System.out.println("old data delete after" + old_reference_id);
				Packages pk = packageRepository.getById(packageid);
				String new_pay_alacarte = "";
				String new_all_alacarte = "";
				int checkcombopackcount = 0;
				for (ChannelDTO c : selectedchannels) {
					if (c.getInr_amt() > 0) {
						ComboPackages cp = new ComboPackages(pk.getPackagename(), packageid, pt.alacarte, packagetype,
								producttype, c.getChannel_id(), iss.true_isactive, Dateformat.getCurrentDatetime());
						combopackageRepository.save(cp);
						checkcombopackcount = 1;
						new_pay_alacarte += c.getChannel_id() + ",";// adding pay channels
					}
					new_all_alacarte += c.getChannel_id() + ",";// adding all channels
				}

				// removing last ',' from collected channellist

				new_pay_alacarte = new_pay_alacarte.endsWith(",")
						? new_pay_alacarte.substring(0, new_pay_alacarte.length() - 1)
						: new_pay_alacarte;
				new_all_alacarte = new_all_alacarte.endsWith(",")
						? new_all_alacarte.substring(0, new_all_alacarte.length() - 1)
						: new_all_alacarte;
				new_pay_alacarte = new_pay_alacarte == null || new_pay_alacarte.equals("") ? "0" : new_pay_alacarte;

				pre_added_channel = pre_added_channel.endsWith(",")
						? pre_added_channel.substring(0, pre_added_channel.length() - 1)
						: pre_added_channel;
				pre_added_channel = pre_added_channel == null || pre_added_channel.equals("") ? "0" : pre_added_channel;
				System.out.println("new_pay_alacarte:" + new_pay_alacarte + "new_all_alacarte:" + new_all_alacarte
						+ "pre_added_channel:" + pre_added_channel);
				String all_channels = "0";
				if (!new_all_alacarte.equals("0") && !pre_added_channel.equals("0")) {
					all_channels = makeuniquechannels(new_all_alacarte, pre_added_channel);
				} else if (!new_all_alacarte.equals("0") && pre_added_channel.equals("0")) {
					all_channels = new_all_alacarte;
				} else if (new_all_alacarte.equals("0") && !pre_added_channel.equals("0")) {
					all_channels = pre_added_channel;
				}
				all_channels = all_channels.startsWith(",") ? all_channels.substring(1, all_channels.length())
						: all_channels;
				System.out.println("testing::::" + all_channels);
				all_channels = eniquevalue(all_channels);
				System.out.println("uniqueall channels::::" + all_channels);
				// insert or delete or update combo package update history
				int todaylogcount = combopackageupdatehistoryRespository.getcountbyPackProPackid(packagetype,
						producttype, packageid);
				System.out.println("todaylogcount::::" + todaylogcount);
				if (todaylogcount == 0) {
					ComboPackageUpdateHistory cpuh = new ComboPackageUpdateHistory();
					int overallcount = combopackageupdatehistoryRespository.getallcount(packagetype, producttype,
							packageid);
					System.out.println("overallcount::::" + overallcount);
					if (overallcount > 0) {
						cpuh.setOldreferenceid(old_reference_id);

					} else {
						cpuh.setOldreferenceid("0");
					}

					cpuh.setPackageid(packageid);
					cpuh.setProducttype(producttype);
					cpuh.setPackagetype(packagetype);
					cpuh.setNewreferenceid(new_pay_alacarte);
					cpuh.setPackagename(pk.getPackagename());
					cpuh.setLogdate(Dateformat.getCurrentDatetime());
					cpuh.setType(pt.alacarte);
					combopackageupdatehistoryRespository.save(cpuh);

				} else {// if today log modification available
					int lastid = combopackageupdatehistoryRespository.getlastid(packagetype, producttype, packageid);
					System.out.println("lastid::::" + lastid + "NEW_PAY_ALACARTE:" + new_pay_alacarte);
					combopackageupdatehistoryRespository.updateref(new_pay_alacarte, pk.getPackagename(), lastid);
					System.out.println("checkcombopackcount::::" + checkcombopackcount);
					if (checkcombopackcount == 0)// if adding only fta channels
					{
						int emptycount = combopackageupdatehistoryRespository.getemptycount(packagetype, producttype,
								packageid);
						System.out.println("emptycount::::" + emptycount);
						if (emptycount == 1)//// If old and new are NULL or 0 reference_id value exist
						{
							int res = combopackageupdatehistoryRespository.deletelastid(lastid);
						}

					}

				}

				// insert package update history

				PackageUpdateHistory puh = new PackageUpdateHistory(pk.getPackagename(), pk.getPackagename(),
						pk.getPackagedesc(), pk.getPackagedesc(), pk.getPackagelogo(), pk.getPackagelogo(),
						pk.getPackagerate(), pk.getPackagerate(), packageid, pk.getChannellist(), all_channels,
						Dateformat.getCurrentDatetime());
				packageupdatehistoryRepository.save(puh);

				// update package channels
				if (puh != null) {
					if (packageRepository.updatechannellist(all_channels, packageid) > 0) {
						result = true;
					} else {
						result = false;
					}
				}

			} else {
				result = false;
			}
		} catch (Exception e) {
			System.out.println("Exeption:" + e.getMessage());
		}
		if (result) {
			return ResponseEntity.ok(new MessageResponse("Alacarte Channels Added Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Failed to Adding Alacarte Channels"));
		}

	}

	public ResponseEntity<?> AddingdAlacarteToAddonPackage(int packageid, String selectedchannellist,
			boolean channelmodified) {

		boolean result = false;
		try {

			int packagetype = pt.addontype;// package type for alacarte is 2
			int producttype = pt.addontype;// product type of addon is 2
			if (channelmodified) {
				AddonPackage pk = addonpackrespository.getById(packageid);
				selectedchannellist = selectedchannellist.endsWith(",")
						? selectedchannellist.substring(0, selectedchannellist.length() - 1)
						: selectedchannellist;
				selectedchannellist = selectedchannellist == null || selectedchannellist.equals("") ? "0"
						: selectedchannellist;
				System.out.println("selectedchannellist:***********" + selectedchannellist + "packagetype:"
						+ packagetype + "producttype:" + producttype + "packageid:" + packageid);

				List<ChannelDTO> selectedchannels = channelRepository.getchanneldetails(selectedchannellist);
				System.out.println("selectedchannels" + selectedchannels.size());

				// new implementation*******************

				List<ComboPackages> combo = combopackageRepository.getListByPackIdPackageType(packageid, producttype,
						packagetype);
				String preadded_channel = "";
				if (!combo.isEmpty()) {
					for (ComboPackages cp : combo) {

						preadded_channel += cp.getReferenceid() + ",";
					}
				} else {
					preadded_channel = "0";
				}

				// finding that bouquet available in base package
				String withoucomma[] = selectedchannellist.split(",");
				preadded_channel = preadded_channel.endsWith(",")
						? preadded_channel.substring(0, preadded_channel.length() - 1)
						: preadded_channel;
//				System.out.println("withoucomma:" + withoucomma);
//				System.out.println("preadded_channel:" + preadded_channel);
//				System.out.println("withoucomma:" + withoucomma.length);
//				System.out.println("selectedchanlistsize:" + selectedchannellist.length());

//				List<ComboPackages> getpreadded = combopackageRepository.getListByPackIdPackageType(packageid,
//						producttype, packagetype);

				String availablebouquetid = combopackageRepository.getPackIdByPackidPackagetypeProducttype(packageid,
						producttype, pt.basetype);
				availablebouquetid = availablebouquetid != null ? availablebouquetid : "0";
				availablebouquetid = availablebouquetid.endsWith(",")
						? availablebouquetid.substring(0, availablebouquetid.length() - 1)
						: availablebouquetid;

				System.out.println("availableboquuet:" + availablebouquetid);
				String bouquetchannels = addonpackrespository.getAddonChanList(availablebouquetid);
				bouquetchannels = bouquetchannels != null ? bouquetchannels : "0";
				bouquetchannels = bouquetchannels.endsWith(",")
						? bouquetchannels.substring(0, bouquetchannels.length() - 1)
						: bouquetchannels;
				System.out.println("bouquetchannels:" + bouquetchannels);
				String existallchans = pk.getAddon_channel_list();
				existallchans = existallchans != null ? existallchans : "0";
				existallchans = existallchans.endsWith(",") ? existallchans.substring(0, existallchans.length() - 1)
						: existallchans;

				System.out.println("existallchans:" + existallchans);

				String getunichans = removecommonchannels(bouquetchannels, existallchans);
				getunichans = getunichans != null ? getunichans : "0";
				System.out.println("getunichans:" + getunichans);
				String getpreadded[] = getunichans.split(",");
				System.out.println("getpreaddedsize:" + getpreadded.length);
				int oldlength = 0;

				if (!selectedchannellist.equals("0")) {
					oldlength = withoucomma.length;
				}

				String packid = combopackageRepository.getAvailablePackageByAddonidPackagetypeProducttype(packageid,
						pt.basetype, pt.basetype);// package type 1 and product type 1

				packid = packid != null ? packid : "0";
				System.out.println("packid:" + packid);
				if (!packid.equals("0")) {

//					String chanlist=packageRepository.getAvailableChanelistByPackageId(packid);
//					chanlist=chanlist.endsWith(",")?chanlist.substring(0, chanlist.length() - 1):chanlist;
//					chanlist=chanlist!=null?chanlist:"0";
//				System.out.println("chanlist:"+chanlist+"selectedchanlist:"+selectedchannellist);
//					String channame=channelRepository.ChannelnameByChanlist(chanlist,selectedchannellist);
//					System.out.println("channame:"+channame);
					String selectchan = removecommonchannels(getunichans, selectedchannellist);
					System.out.println("selectchan" + selectchan);
					String packagename = packageRepository.getAvailablePackagename(packid, selectchan);
					System.out.println("packagename:" + packagename);
					if (packagename != null) {
						return ResponseEntity.badRequest().body(new MessageResponse(
								"The added channel is already available in given packages:" + packagename));
					}

				}
				System.out.println("oldlength:" + oldlength);
				if (oldlength > getpreadded.length) {
					String packageids = combopackageRepository
							.getAvailablePackageByAddonidPackagetypeProducttype(packageid, pt.basetype, pt.basetype);// package
																														// type
																														// 1
																														// and
																														// product
																														// type
																														// 1

					packageids = packageids != null ? packageids : "0";
					preadded_channel = preadded_channel != null ? preadded_channel : "0";
					System.out.println("packageids:" + packageids);
					System.out.println("preaddedchan:" + preadded_channel);
//					String availablechan = packageRepository.getAvailableChanelistByPackageId(packageids);
//					System.out.println("availablechan:" + availablechan);
//					availablechan = availablechan != null ? availablechan : "0";
//					String existchannelids = channelRepository.getExistChannelId(availablechan, selectedchannellist);
//					System.out.println("existchannelids:" + existchannelids);

					String unichan = removecommonchannels(existallchans, selectedchannellist);
					System.out.println("unichan:" + unichan);

					String existpackagename = packageRepository.getAvailablePackagename(packageids, unichan);
					System.out.println("existpackagename:" + existpackagename);
					if (existpackagename != null) {
						return ResponseEntity.badRequest().body(new MessageResponse(
								"The added channel is already available in given packages:" + existpackagename));

					}
				}

				// end new implementation*****************************************************

				List<ComboPackages> combolist = combopackageRepository.getListByPackId(packageid, producttype);
				String pre_added_channel = "";
				String pre_alacarte_chan = "";
				if (!combolist.isEmpty()) {
					for (ComboPackages cp : combolist) {
						if (cp.getPackagetype() == pt.basetype) {
							String bchannels = addonpackrespository.getAddonChanListById(cp.getReferenceid());
							pre_added_channel += bchannels + ",";
						}

					}
				} else {
					pre_added_channel = "0";
				}
//new*****************************************************************
//				System.out.println("combolistsize:" + combolist.size());
				if (!combolist.isEmpty()) {
					for (ComboPackages obj : combolist) {
						if (obj.getPackagetype() == 2) {

							pre_alacarte_chan += obj.getReferenceid() + ",";
						}
					}
				} else {
					pre_alacarte_chan = "0";
				}
				System.out.println("pre_alacarte_channel " + pre_alacarte_chan);
				int baseaddoncount = combopackageRepository.getComboCountByReferenceid(pt.basetype, pt.basetype,
						packageid);// package type 1 and product type 1
				List<ComboPackages> baseidlist = new ArrayList<>();
				if (baseaddoncount != 0) {
					baseidlist = combopackageRepository.GetAllBaseId(packageid, pt.basetype, pt.basetype);// package
																											// type 1
																											// and
																											// product
																											// type 1
				}
				int baseid = 0;
				String addbasechannel = "";
				String getchannellistinaddon = "0";

				// end new*******************************

				// delete old combo package data
				int combo_data_count = combopackageRepository.getcombocount(packagetype, producttype, packageid);
				String old_reference_id = "0";

				if (combo_data_count != 0) {
					old_reference_id = combopackageRepository.getByPackIdType(packageid, producttype, packagetype);
					System.out.println("old data delete");
					int res = combopackageRepository.deletealldata(packagetype, producttype, packageid);
					System.out.println("old data delete after");
				}

				String new_pay_alacarte = "";
				String new_all_alacarte = "";
				int checkcombopackcount = 0;
				for (ChannelDTO c : selectedchannels) {
					if (c.getInr_amt() > 0) {
						ComboPackages cp = new ComboPackages(pk.getAddon_package_name(), packageid, pt.alacarte,
								packagetype, producttype, c.getChannel_id(), iss.true_isactive,
								Dateformat.getCurrentDatetime());
						combopackageRepository.save(cp);
						checkcombopackcount = 1;
						new_pay_alacarte += c.getChannel_id() + ",";// adding pay channels
					}
					new_all_alacarte += c.getChannel_id() + ",";// adding all channels
				}

				// removing last ',' from collected channellist

				new_pay_alacarte = new_pay_alacarte.endsWith(",")
						? new_pay_alacarte.substring(0, new_pay_alacarte.length() - 1)
						: new_pay_alacarte;
				new_pay_alacarte = new_pay_alacarte.startsWith(",")
						? new_pay_alacarte.substring(1, new_pay_alacarte.length())
						: new_pay_alacarte;
				new_all_alacarte = new_all_alacarte.endsWith(",")
						? new_all_alacarte.substring(0, new_all_alacarte.length() - 1)
						: new_all_alacarte;
				new_all_alacarte = new_all_alacarte.startsWith(",")
						? new_all_alacarte.substring(1, new_all_alacarte.length())
						: new_all_alacarte;
				new_pay_alacarte = new_pay_alacarte == null || new_pay_alacarte.equals("") ? "0" : new_pay_alacarte;
				new_all_alacarte = new_all_alacarte == null || new_all_alacarte.equals("") ? "0" : new_all_alacarte;

				pre_added_channel = pre_added_channel.endsWith(",")
						? pre_added_channel.substring(0, pre_added_channel.length() - 1)
						: pre_added_channel;
				pre_added_channel = pre_added_channel.startsWith(",")
						? pre_added_channel.substring(1, pre_added_channel.length())
						: pre_added_channel;
				System.out.println("new_pay_alacarte:" + new_pay_alacarte + "new_all_alacarte:" + new_all_alacarte
						+ "pre_added_channel:" + pre_added_channel);

				pre_alacarte_chan = pre_alacarte_chan.endsWith(",")
						? pre_alacarte_chan.substring(0, pre_alacarte_chan.length() - 1)
						: pre_alacarte_chan;
				pre_alacarte_chan = pre_alacarte_chan.startsWith(",")
						? pre_alacarte_chan.substring(1, pre_alacarte_chan.length())
						: pre_alacarte_chan;
				pre_alacarte_chan = pre_alacarte_chan.equals("") ? "0" : pre_alacarte_chan;
				System.out.println("prealacartechan:" + pre_alacarte_chan);

				// base package add alacarte channels
				// ==================================================================== //
				if (!baseidlist.isEmpty()) {

					for (ComboPackages obj : baseidlist) {

						if (obj.getPackagetype() == 1) {
							baseid = obj.getPackageid();
							System.out.println("baseid:" + baseid);
							Packages packobj = packageRepository.getById(baseid);
							String basepacklist = packobj != null ? packobj.getChannellist() : "0";

							basepacklist = basepacklist.endsWith(",")
									? basepacklist.substring(0, basepacklist.length() - 1)
									: basepacklist;
							System.out.println("basepacklist:" + basepacklist);
							// two way
							System.out.println("pre_alacarte_chan*****************" + pre_alacarte_chan);
//							if(pre_alacarte_chan.equals("") || pre_alacarte_chan==null)
//							{
//								System.out.println("testing "+pre_alacarte_chan);
//								pre_alacarte_chan=removecommonchannels(existallchans,pre_added_channel);//because no amount channel not added in combo packages so getting existing channels 
//							}
							System.out.println("after remove pre_alacarte_chan*****************" + pre_alacarte_chan);
//							String olddata = existallchans;// pre alacarte channels
							String olddata = pre_alacarte_chan;// combo package if inr amount is 0 that data not
																// inserted in combo packages
							String newdata = new_pay_alacarte;
							String[] oldDataArray = olddata.split(",");
							String[] newDataArray = newdata.split(",");

							int oldDataSize = 0;
							if (!olddata.equals("0")) {
								oldDataSize = oldDataArray.length;
							}

							int newDataSize = 0;
							if (!newdata.equals("0")) {
								newDataSize = newDataArray.length;
							}

							System.out.println("oldDataSize:" + oldDataSize);
							System.out.println("newDataSize:" + newDataSize);

							if (!basepacklist.isEmpty()) {

								System.out.println("prealacartechane*********" + pre_alacarte_chan);
								getchannellistinaddon = removecommonchannels(new_all_alacarte, pre_alacarte_chan);
//								getchannellistinaddon = new_all_alacarte;
								System.out.println(
										"get channel list in addon " + getchannellistinaddon + "addon base channel ="
												+ new_all_alacarte + " pre added channel =" + pre_alacarte_chan);
								if (!getchannellistinaddon.equals("0") && !basepacklist.equals("0")) {
									addbasechannel = makeuniquechannels(getchannellistinaddon, basepacklist);
								} else if (!getchannellistinaddon.equals("0") && pre_alacarte_chan.equals("0")) {
									addbasechannel = getchannellistinaddon;
								} else if (getchannellistinaddon.equals("0") && !pre_alacarte_chan.equals("0")) {
									addbasechannel = basepacklist;
								}
								System.out.println("addbasechannel:" + addbasechannel);
								addbasechannel = eniquevalue(addbasechannel);
								System.out.println("uniqueaddbasechannel:" + addbasechannel);
								if (oldDataSize > newDataSize) {

									System.out.println("olddata:" + olddata + "newdata:" + newdata);

									getchannellistinaddon = removecommonchannels1(olddata, newdata);
									System.out.println("removecommonelements after getchannellistinaddon:"
											+ getchannellistinaddon);
									String[] newData = getchannellistinaddon.split(",");
									int combo_data_count_alacarte = combopackageRepository.getcombocount(pt.addontype,
											pt.basetype, baseid); // packagetype 1,producttype 2
									String old_ref_id = "0";
									if (combo_data_count_alacarte != 0) {
										old_ref_id = combopackageRepository.getByPackIdType(baseid, pt.basetype,
												pt.addontype);// product type 2 package type 1

									}
									System.out.println("old_ref_id:" + old_ref_id);
									// Iterate over the array one by one
									for (String data : newData) {
										System.out.println("data:" + newData);
										ComboPackages cp = new ComboPackages(packobj.getPackagename(), baseid,
												pt.alacarte, packagetype, pt.basetype, Integer.parseInt(data),
												iss.true_isactive, Dateformat.getCurrentDatetime());
										combopackageRepository.save(cp);

									}

									if (!old_ref_id.equals("0") && !getchannellistinaddon.equals("0")) {
										addbasechannel = makeuniquechannels(old_ref_id, getchannellistinaddon);
									} else if (!old_ref_id.equals("0") && getchannellistinaddon.equals("0")) {
										addbasechannel = old_ref_id;
									} else if (old_ref_id.equals("0") && !getchannellistinaddon.equals("0")) {
										addbasechannel = getchannellistinaddon;
									}

									System.out.println("addbasechannel:" + addbasechannel);
									ComboPackageUpdateHistory cpuh = new ComboPackageUpdateHistory();

									int overalllogcount = combopackageupdatehistoryRespository.getallcount(packagetype,
											producttype, packageid);

									if (overalllogcount > 0) {
										cpuh.setOldreferenceid(old_ref_id);
									} else {
										cpuh.setOldreferenceid("0");
									}
									cpuh.setPackageid(baseid);
									cpuh.setProducttype(1);
									cpuh.setPackagetype(2);
									cpuh.setNewreferenceid(addbasechannel);
									cpuh.setPackagename(packobj.getPackagename());
									cpuh.setType(pt.alacarte);
									cpuh.setLogdate(Dateformat.getCurrentDatetime());
									combopackageupdatehistoryRespository.save(cpuh);
									System.out
											.println("prealacartechan:&&&&&&&&&&&&&&&&&&&&&&&&&&" + pre_alacarte_chan);

								} else if (pre_alacarte_chan.equals("0")) {
									System.out.println("new_all_alacarte" + new_all_alacarte);
									System.out.println("existallchans:" + existallchans);
									addbasechannel = makeuniquechannels(new_all_alacarte, existallchans);
									System.out.println("update prealacarte channels:" + addbasechannel);
									System.out.println("basepacklist:" + basepacklist);

									addbasechannel = makeuniquechannels(basepacklist, addbasechannel);
									packageRepository.updatechannellist(addbasechannel, baseid);
								} else if (oldDataSize <= newDataSize) {
									addbasechannel = makeuniquechannels(new_all_alacarte, basepacklist);
									System.out.println("else if add channels:" + addbasechannel);
									packageRepository.updatechannellist(addbasechannel, baseid);

								}
								System.out.println("addon base channel =" + new_all_alacarte + " pre added channel ="
										+ pre_alacarte_chan + " base id =" + baseid + " basepacklist =" + basepacklist);

							} else {
								addbasechannel = removecommonchannels(new_all_alacarte, existallchans);
//								System.out.println("addbasechannel:" + addbasechannel);
								System.out.println(" else ***********************addon base channel ="
										+ new_all_alacarte + " pre added channel =" + pre_alacarte_chan + " base id ="
										+ baseid + " basepacklist =" + basepacklist);
								packageRepository.updatechannellist(addbasechannel, baseid);
							}

						}

					}

				}

				// end
				// ========================================================================================================//

				String all_channels = "0";
				if (!new_all_alacarte.equals("0") && !pre_added_channel.equals("0")) {
					all_channels = makeuniquechannels(new_all_alacarte, pre_added_channel);
				} else if (!new_all_alacarte.equals("0") && pre_added_channel.equals("0")) {
					all_channels = new_all_alacarte;
				} else if (new_all_alacarte.equals("0") && !pre_added_channel.equals("0")) {
					all_channels = pre_added_channel;
				}
				all_channels = all_channels.startsWith(",") ? all_channels.substring(1, all_channels.length())
						: all_channels;
				System.out.println("testing::::" + all_channels);
				all_channels = eniquevalue(all_channels);
				// insert or delete or update combo package update history
				int todaylogcount = combopackageupdatehistoryRespository.getcountbyPackProPackid(packagetype,
						producttype, packageid);
				if (todaylogcount == 0) {
					ComboPackageUpdateHistory cpuh = new ComboPackageUpdateHistory();
					int overallcount = combopackageupdatehistoryRespository.getallcount(packagetype, producttype,
							packageid);
					if (overallcount > 0) {
						cpuh.setOldreferenceid(old_reference_id);

					} else {
						cpuh.setOldreferenceid("0");
					}

					cpuh.setPackageid(packageid);
					cpuh.setProducttype(producttype);
					cpuh.setPackagetype(packagetype);
					cpuh.setNewreferenceid(new_pay_alacarte);
					cpuh.setPackagename(pk.getAddon_package_name());
					cpuh.setLogdate(Dateformat.getCurrentDatetime());
					cpuh.setType(pt.alacarte);
					combopackageupdatehistoryRespository.save(cpuh);

				} else {// if today log modification available
					int lastid = combopackageupdatehistoryRespository.getlastid(packagetype, producttype, packageid);
					combopackageupdatehistoryRespository.updateref(new_pay_alacarte, pk.getAddon_package_name(),
							lastid);
					if (checkcombopackcount == 0)// if adding only fta channels
					{
						int emptycount = combopackageupdatehistoryRespository.getemptycount(packagetype, producttype,
								packageid);
						if (emptycount == 1)//// If old and new are NULL or 0 reference_id value exist
						{
							int res = combopackageupdatehistoryRespository.deletelastid(lastid);
						}

					}

				}

				// insert addonpackage update history
				System.out.println(
						"allchannelsbeforaddonupad" + all_channels + "pkchannlist" + pk.getAddon_channel_list());
				AddonPackageUpdateHistory puh = new AddonPackageUpdateHistory(pk.getAddon_package_name(),
						pk.getAddon_package_name(), pk.getAddon_package_description(),
						pk.getAddon_package_description(), packageid, pk.getAddon_package_rate(),
						pk.getAddon_package_rate(), pk.getBroadcaster_id(), pk.getBroadcaster_id(),
						Dateformat.getCurrentDatetime(), all_channels, pk.getAddon_channel_list());
				addonpackageupdatehistoryRepository.save(puh);
				System.out.println("all_channels:" + all_channels);
				// update package channels
				if (puh != null) {
					if (addonpackrespository.updatechannellist(all_channels, packageid) > 0) {
						result = true;
					} else {
						result = false;
					}
				}

			} else {
				result = false;
			}
		} catch (Exception e) {
			System.out.println("Exception in package service adding alacarte to addonpackage:" + e.getMessage());
		}
		if (result) {
			return ResponseEntity.ok(new MessageResponse("Alacarte Channels Added Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Failed to Adding Alacarte Channels"));
		}

	}

	private String getRemovedAddonchanlistForPackage(int packageid, String selectedbouquet) {
		String removedaddonchannellist = "";
		try {
			if (selectedbouquet.isEmpty()) {
				selectedbouquet = "0";
			}
			selectedbouquet = addonpackrespository.addonidlist(selectedbouquet);// getting addon id list
			selectedbouquet = selectedbouquet == null ? "0" : selectedbouquet;
//				bouquetlist=addonpackrespository.getIdListByOrderId(bouquetlist);//bouquetlist is having orderid
			System.out.println("bouquetidlist**********:" + selectedbouquet);
			selectedbouquet = selectedbouquet.endsWith(",") ? selectedbouquet.substring(0, selectedbouquet.length() - 1)
					: selectedbouquet;// bouquet orderid value
//				List<AddonPackage> list = addonpackrespository.getaddoniddetails(bouquetlist);
			String exitaddonlist = combopackageRepository.getByPackIdType(packageid, pt.basetype, pt.basetype);
			System.out.println(
					"package exitaddonlist**********:" + exitaddonlist + "selectedbouquetlist:" + selectedbouquet);

			String removedaddon = removeelements(selectedbouquet, exitaddonlist);
			System.out.println("removedaddon**********:" + removedaddon);
			removedaddonchannellist = addonpackrespository.getaddonchanlist(removedaddon);
			System.out.println("package removedaddonchannellsit**********:" + removedaddonchannellist);

		} catch (Exception e) {
			System.out.println("Exeption in package service getRemovedAddonchanlist:" + e.getMessage());
		}
		return removedaddonchannellist;
	}

	private String getRemovedAddonChanenlistForAddonPackage(int packageid, String bouquetlist) {
		String removedaddonchanlist = "";
		try {
			System.out.println("bouquetlist:" + bouquetlist);
			if (bouquetlist.isEmpty()) {
				bouquetlist = "0";
			}

			bouquetlist = addonpackrespository.addonidlist(bouquetlist);
			bouquetlist = bouquetlist == null ? "0" : bouquetlist;
			bouquetlist = bouquetlist.endsWith(",") ? bouquetlist.substring(0, bouquetlist.length() - 1) : bouquetlist;
			System.out.println("bouquetlist***********:" + bouquetlist);
			String existaddonlist = combopackageRepository.getByPackIdType(packageid, pt.addontype, pt.basetype);// product
																													// type
																													// 2
																													// package
																													// type
																													// 1
			System.out.println("existaddonlist:" + existaddonlist);
			String removeaddon = removeelements(bouquetlist, existaddonlist);
			System.out.println("removeaddon:" + removeaddon);
			removedaddonchanlist = addonpackrespository.getaddonchanlist(removeaddon);
			System.out.println("removeaddonlist for addonpackage:" + removedaddonchanlist);
		} catch (Exception e) {
			System.out
					.println("Exeption in package service getRemovedAddonChanenlistForAddonPackage:" + e.getMessage());
		}
		return removedaddonchanlist;
	}

	public ResponseEntity<?> AddingBouquetToPackage(int packageid, String selectedbouquetlist, boolean addonmodified,
			String removedaddonchannellist) {

		boolean result = false;
		int packagetype = pt.basetype;// bouquet package type 1;
		int producttype = pt.basetype;// bouquet product type 1
		boolean channelmodified = false;
		System.out.println("selectedbouquetlist:" + selectedbouquetlist);
		System.out.println("removeaddonlist:" + removedaddonchannellist);
		removedaddonchannellist = getRemovedAddonchanlistForPackage(packageid, selectedbouquetlist);
		System.out.println("removedaddonchannelist for pacakge bouquet**********:" + removedaddonchannellist);
		removedaddonchannellist = removedaddonchannellist == null || removedaddonchannellist.equals("") ? "0"
				: removedaddonchannellist;
		removedaddonchannellist = removedaddonchannellist.endsWith(",")
				? removedaddonchannellist.substring(0, removedaddonchannellist.length())
				: removedaddonchannellist;

		System.out.println("removedaddonlist" + removedaddonchannellist);

		List<AddonPackage> selectedbouquet = addonpackrespository.getaddoniddetails(selectedbouquetlist);

		if (addonmodified) {
			List<ComboPackages> combolist = combopackageRepository.getListByPackId(packageid, producttype);
			String old_reference_id = "";
			String pre_added_channel = "";

			if (!combolist.isEmpty()) {
				for (ComboPackages cp : combolist) {
					if (cp.getPackagetype() == 1) {
						old_reference_id += cp.getReferenceid() + ",";
					} else {
						pre_added_channel += cp.getReferenceid() + ",";
					}
				}
			} else {
				old_reference_id = "0";
				pre_added_channel = "0";
			}
			// delete and insert new combo package date
			Packages pk = packageRepository.getById(packageid);
			String new_bouquet_channels = "";
			String new_reference_id = "";
			if (selectedbouquet.isEmpty()) {
				int res = combopackageRepository.deletealldata(packagetype, producttype, packageid);
			} else {
				int res = combopackageRepository.deletealldata(packagetype, producttype, packageid);
				for (AddonPackage ad : selectedbouquet) {
					String channels = addonpackrespository.getAddonChanListById(ad.getId());
					new_bouquet_channels += channels + ",";
					new_reference_id += ad.getId() + ",";
					ComboPackages cp = new ComboPackages(pk.getPackagename(), packageid, pt.addon, packagetype,
							producttype, ad.getId(), iss.true_isactive, Dateformat.getCurrentDatetime());
					combopackageRepository.save(cp);

				}

			}
			// remove last ',' from collected channellist
			old_reference_id = old_reference_id.endsWith(",")
					? old_reference_id.substring(0, old_reference_id.length() - 1)
					: old_reference_id;
			new_reference_id = new_reference_id.endsWith(",")
					? new_reference_id.substring(0, new_reference_id.length() - 1)
					: new_reference_id;
			new_reference_id = new_reference_id == null || new_reference_id.equals("") ? "0" : new_reference_id;
			new_bouquet_channels = new_bouquet_channels.endsWith(",")
					? new_bouquet_channels.substring(0, new_bouquet_channels.length() - 1)
					: new_bouquet_channels;
			new_bouquet_channels = new_bouquet_channels == null || new_bouquet_channels.equals("") ? "0"
					: new_bouquet_channels;
			pre_added_channel = pre_added_channel.endsWith(",")
					? pre_added_channel.substring(0, pre_added_channel.length() - 1)
					: pre_added_channel;

			String all_channels = "0";
			if (!pre_added_channel.equals("0") && !new_bouquet_channels.equals("0")) {
				all_channels = pre_added_channel + "," + new_bouquet_channels;
			} else if (!pre_added_channel.equals("0") && new_bouquet_channels.equals("0")) {
				all_channels = pre_added_channel;
			} else if (pre_added_channel.equals("0") && !new_bouquet_channels.equals("0")) {
				all_channels = new_bouquet_channels;
			}
			System.out.println("all_channels" + all_channels + "pk.channellsit:" + pk.getChannellist()
					+ "removedcaddonchannellsit:" + removedaddonchannellist);
			// make unique channellist for log
			String packchan = pk != null ? pk.getChannellist() : "0";
			String oldchans = packchan.startsWith(",") ? packchan.substring(1, packchan.length()) : packchan;
			all_channels = makeuniquechannels(all_channels, oldchans);
			System.out.println("all_channels:**************" + all_channels);
			all_channels = removeelements(removedaddonchannellist, all_channels);

			System.out.println("all_channels:::::::" + all_channels);
			// remove dublicate channels

			System.out
					.println("new_bouquet_channells***************" + new_bouquet_channels + "channellist:" + packchan);

			String new_channellist = removecommonchannels(new_bouquet_channels, oldchans);
			System.out.println("new_channellist*****************:" + new_channellist);

//			if (!new_channellist.equals("0")) {
//
//				channelmodified = true;
//				System.out.println("updatechannellist**********************");
//				AddingdAlacarteToPackage(packageid, new_channellist, channelmodified);
//
//			}

//insert or delete or update combo package update history

			int todaylogcount = combopackageupdatehistoryRespository.getcountbyPackProPackid(packagetype, producttype,
					packageid);
			System.out.println("todaylogcount:" + todaylogcount);
			if (todaylogcount == 0)// today no modification available
			{
				ComboPackageUpdateHistory cpuh = new ComboPackageUpdateHistory();
				cpuh.setPackageid(packageid);
				cpuh.setProducttype(producttype);
				cpuh.setPackagetype(packagetype);
				cpuh.setNewreferenceid(new_reference_id);
				cpuh.setOldreferenceid(old_reference_id);
				cpuh.setPackagename(pk.getPackagename());
				cpuh.setType(pt.addon);
				cpuh.setLogdate(Dateformat.getCurrentDatetime());
				combopackageupdatehistoryRespository.save(cpuh);

			} else {
				// today modification is available
				int lastid = combopackageupdatehistoryRespository.getlastid(packagetype, producttype, packageid);
				System.out.println("lastid:" + lastid);
				combopackageupdatehistoryRespository.updateref(new_reference_id, pk.getPackagename(), lastid);
				int emptycount = combopackageupdatehistoryRespository.getemptycount(packagetype, producttype,
						packageid);
				System.out.println("emptycount:" + emptycount);
				if (emptycount == 1) {
					int res = combopackageupdatehistoryRespository.deletelastid(lastid);

				}

			}

			// insert package update history
			PackageUpdateHistory puh = new PackageUpdateHistory(pk.getPackagename(), pk.getPackagename(),
					pk.getPackagedesc(), pk.getPackagedesc(), pk.getPackagelogo(), pk.getPackagelogo(),
					pk.getPackagerate(), pk.getPackagerate(), packageid, pk.getChannellist(), all_channels,
					Dateformat.getCurrentDatetime());
			packageupdatehistoryRepository.save(puh);
			// update packages
			if (packageRepository.updatechannellist(all_channels, packageid) > 0) {
				result = true;
			} else {
				result = false;
			}

		} else {
			result = false;

		}
		if (result) {
			return ResponseEntity.ok(new MessageResponse("Bouquet Added Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Failed to Adding Bouquet"));
		}

	}

	public ResponseEntity<?> AddingBouquetToAddonPackage(int packageid, String selectedbouquetlist,
			boolean addonmodified, String removedaddonchannellist) {

		boolean result = false;
		try {

			int packagetype = pt.basetype;// bouquet package type 1;
			int producttype = pt.addontype;// bouquet product type 2
			boolean channelmodified = false;

			System.out.println(
					"removeaddonchannellsit:" + removedaddonchannellist + "selectedchan" + selectedbouquetlist);
			removedaddonchannellist = getRemovedAddonChanenlistForAddonPackage(packageid, selectedbouquetlist);
			removedaddonchannellist = removedaddonchannellist == null || removedaddonchannellist.equals("") ? "0"
					: removedaddonchannellist;
			removedaddonchannellist = removedaddonchannellist.endsWith(",")
					? removedaddonchannellist.substring(0, removedaddonchannellist.length() - 1)
					: removedaddonchannellist;

			System.out.println(
					"selectedbouquetlist" + selectedbouquetlist + "removedaddonchannellist:" + removedaddonchannellist);
			List<AddonPackage> selectedbouquet = addonpackrespository.getaddoniddetails(selectedbouquetlist);
			System.out.println("selectedbouquet********" + selectedbouquet);
			if (addonmodified) {

				// new implementation*********************************

				String preadded_packageid = "";
				String selectedbouquetid = "";
				if (!selectedbouquet.isEmpty()) {
					for (AddonPackage a : selectedbouquet) {
						selectedbouquetid = a.getId() + ",";
					}
				} else {
					selectedbouquetid = "0";
				}
//				List<ComboPackages> combo = combopackageRepository.getListByPackIdPackageType(packageid, pt.basetype, packagetype);
//				if (!combo.isEmpty()) {
//					for (ComboPackages cp : combo) {
//
//						preadded_bouquet += cp.getReferenceid() + ",";
//						preadded_packageid +=cp.getPackageid() +",";
//					}
//				} else {
//
//					preadded_bouquet = "0";
//					preadded_packageid="0";
//				}
				selectedbouquetid = selectedbouquetid.endsWith(",")
						? selectedbouquetid.substring(0, selectedbouquetid.length() - 1)
						: selectedbouquetid;
				selectedbouquetid = selectedbouquetid != null ? selectedbouquetid : "0";
				preadded_packageid = combopackageRepository.getExistingBouquetIds(selectedbouquetid, pt.basetype,
						pt.basetype);
				preadded_packageid = preadded_packageid.endsWith(",")
						? preadded_packageid.substring(0, preadded_packageid.length() - 1)
						: preadded_packageid;
				preadded_packageid = preadded_packageid != null ? preadded_packageid : "0";
				System.out.println("preadded_packageid:" + preadded_packageid);

				String existpackagename = packageRepository.getPackagenameByPackageid(preadded_packageid);
				System.out.println("existpackagename:" + existpackagename);
//				if (existpackagename != null) {
//					return ResponseEntity.badRequest().body(new MessageResponse(
//							"The added bouquet is already available in given packages:" + existpackagename));
//
//				} // need to check by subha
//				if (oldlength>selectedbouquet.size()) {
//
//					String pack = combopackageRepository.getAvailablePackageByAddonidPackagetypeProducttype(packagetype,
//							pt.basetype, packageid);
//
//					System.out.println("packid:" + pack);
//					String packagename = packageRepository.getPackagenameByPackageid(pack);
//					System.out.println("packagename:" + packagename);
//					if (packagename != null) {
//						return ResponseEntity.badRequest().body(new MessageResponse(
//								"The added Bouquet is already available in given packages:" + packagename));
//					}
//				}

				// end new implementation************************************

				List<ComboPackages> combolist = combopackageRepository.getListByPackId(packageid, producttype);
				String old_reference_id = "";
				String pre_added_channel = "";
				String pre_added_bouquet = "";
				if (!combolist.isEmpty()) {
					for (ComboPackages cp : combolist) {
						if (cp.getPackagetype() == 1) {
							old_reference_id += cp.getReferenceid() + ",";
						} else {
							pre_added_channel += cp.getReferenceid() + ",";
						}
					}
				} else {
					old_reference_id = "0";
					pre_added_channel = "0";
				}
				System.out.println("cobolist:" + combolist.size());
				System.out.println("preaddedchannel:" + pre_added_channel);

				// new implementation*******************************************************

//				if (!combolist.isEmpty()) {
//					for (ComboPackages cp : combolist) {
//						if (cp.getPackagetype() == 1) {
//							pre_added_bouquet += cp.getReferenceid() + ",";
//
//						}
//
//					}
//				} else {
//
//					pre_added_bouquet = "0";
//				}

				System.out.println("pre_added_bouquet " + pre_added_bouquet);
				int baseaddoncount = combopackageRepository.getComboCountByReferenceid(pt.basetype, pt.basetype,
						packageid);// package type 1 and product type 1
				List<ComboPackages> baseidlist = new ArrayList<>();
				if (baseaddoncount != 0) {
					baseidlist = combopackageRepository.GetAllBaseId(packageid, pt.basetype, pt.basetype);// package
																											// type 1
																											// and
																											// product
																											// type 1

				}
				int baseid = 0;
				String addbasebouquet = "";
				String getbouquetlistinaddon = "0";

				// end new
				// implementation*********************************************************

// delete and insert new combo package date
				AddonPackage pk = addonpackrespository.getById(packageid);
				String new_bouquet_channels = "";
				String new_reference_id = "";
				if (selectedbouquet.isEmpty()) {
					int res = combopackageRepository.deletealldata(packagetype, producttype, packageid);
				} else {

					System.out.println(
							"packagetype:" + packagetype + "producttye:" + producttype + "packageid:" + packageid);
					int res = combopackageRepository.deletealldata(packagetype, producttype, packageid);
					for (AddonPackage ad : selectedbouquet) {
						String channels = addonpackrespository.getaddonchanlistByid(ad.getId());
						new_bouquet_channels += channels + ",";
						new_reference_id += ad.getId() + ",";
						ComboPackages cp = new ComboPackages(pk.getAddon_package_name(), packageid, pt.addon,
								packagetype, producttype, ad.getId(), iss.true_isactive,
								Dateformat.getCurrentDatetime());
						combopackageRepository.save(cp);

					}

				}
				// remove last ',' from collected channellist
				old_reference_id = old_reference_id.endsWith(",")
						? old_reference_id.substring(0, old_reference_id.length() - 1)
						: (old_reference_id == null || old_reference_id.equals("") ? "0" : old_reference_id);
				new_reference_id = new_reference_id.endsWith(",")
						? new_reference_id.substring(0, new_reference_id.length() - 1)
						: new_reference_id;
				new_reference_id = new_reference_id == null || new_reference_id.equals("") ? "0" : new_reference_id;
				new_bouquet_channels = new_bouquet_channels.endsWith(",")
						? new_bouquet_channels.substring(0, new_bouquet_channels.length() - 1)
						: new_bouquet_channels;
				new_bouquet_channels = new_bouquet_channels == null || new_bouquet_channels.equals("") ? "0"
						: new_bouquet_channels;
				pre_added_channel = pre_added_channel.endsWith(",")
						? pre_added_channel.substring(0, pre_added_channel.length() - 1)
						: pre_added_channel;
				pre_added_channel = pre_added_channel == null || pre_added_channel.equals("") ? "0" : pre_added_channel;

//new implementation*******************************
				// base add new bouqet channels
				System.out.println("old_reference_id:" + old_reference_id);
				System.out.println("new_reference_id:" + new_reference_id);
				if (!baseidlist.isEmpty()) {
					for (ComboPackages obj : baseidlist) {
						if (obj.getPackagetype() == 1) {

							baseid = obj.getPackageid();
							System.out.println("baseid:" + baseid);
							Packages packobj = packageRepository.getById(baseid);
							String basepackchanlist = packobj != null ? packobj.getChannellist() : "0";

							basepackchanlist = basepackchanlist.endsWith(",")
									? basepackchanlist.substring(0, basepackchanlist.length() - 1)
									: basepackchanlist;
							System.out.println("basepacklist:" + basepackchanlist);
							// two way

							String olddata = old_reference_id;
							String newdata = new_reference_id;
							String[] oldDataArray = olddata.split(",");
							String[] newDataArray = newdata.split(",");

							int oldDataSize = 0;
							if (!olddata.equals("0")) {
								oldDataSize = oldDataArray.length;
							}

							int newDataSize = 0;
							if (!newdata.equals("0")) {
								newDataSize = newDataArray.length;
							}

							System.out.println("oldatasize:" + oldDataSize);
							System.out.println("newDataSize:" + newDataSize);
							if (!basepackchanlist.isEmpty()) {

								System.out.println("new_bouquet_channels:" + new_bouquet_channels);
								if (!old_reference_id.equals("0") && !new_reference_id.equals("0")) {
									getbouquetlistinaddon = removecommonchannels1(old_reference_id, new_reference_id);
								} else if (old_reference_id.equals("0") && !new_reference_id.equals("0")) {
									getbouquetlistinaddon = new_reference_id;
								} else if (!old_reference_id.equals("0") && new_reference_id.equals("0")) {
									getbouquetlistinaddon = old_reference_id;
								}

								System.out.println("getchannelistinaddon:" + getbouquetlistinaddon);
								String bouquetchannels = addonpackrespository.getAddonChanList(getbouquetlistinaddon);
								System.out.println("bouquetchannels:" + bouquetchannels);
								if (!bouquetchannels.equals("0") && !basepackchanlist.equals("0")) {
									addbasebouquet = makeuniquechannels(bouquetchannels, basepackchanlist);
								} else if (!bouquetchannels.equals("0") && basepackchanlist.equals("0")) {
									addbasebouquet = bouquetchannels;
								} else if (bouquetchannels.equals("0") && !basepackchanlist.equals("0")) {
									addbasebouquet = basepackchanlist;
								}
								addbasebouquet = eniquevalue(addbasebouquet);
								System.out.println("uniqueaddbasechannel:" + addbasebouquet);

								if (oldDataSize > newDataSize) {

									System.out.println("removecommonelements after getchannellistinaddon:"
											+ getbouquetlistinaddon);
									String[] newData = getbouquetlistinaddon.split(",");

									int combo_data_count_alacarte = combopackageRepository.getcombocount(pt.basetype,
											pt.basetype, packageid); // packagetype 1,producttype 1
									String old_ref_id = "0";
									if (combo_data_count_alacarte != 0) {
										old_ref_id = combopackageRepository.getByPackIdType(packageid, pt.basetype,
												pt.basetype);// product type 1 package type 1

									}
									// Iterate over the array one by one
									for (String data : newData) {

										ComboPackages cp = new ComboPackages(packobj.getPackagename(), baseid, pt.addon,
												packagetype, pt.basetype, Integer.parseInt(data), iss.true_isactive,
												Dateformat.getCurrentDatetime());
										combopackageRepository.save(cp);

									}

									System.out.println("old_ref_id:" + old_ref_id);
									if (!old_ref_id.equals("0") && !getbouquetlistinaddon.equals("0")) {
										addbasebouquet = makeuniquechannels(old_ref_id, getbouquetlistinaddon);
									} else if (!old_ref_id.equals("0") && getbouquetlistinaddon.equals("0")) {
										addbasebouquet = old_ref_id;
									} else if (old_ref_id.equals("0") && !getbouquetlistinaddon.equals("0")) {
										addbasebouquet = getbouquetlistinaddon;
									}

									System.out.println("addbasechannel:" + addbasebouquet);
									ComboPackageUpdateHistory cpuh = new ComboPackageUpdateHistory();

									int overalllogcount = combopackageupdatehistoryRespository.getallcount(packagetype,
											pt.basetype, packageid);

									if (overalllogcount > 0) {
										cpuh.setOldreferenceid(old_reference_id);
									} else {
										cpuh.setOldreferenceid("0");
									}

									cpuh.setPackageid(packobj.getPackageid());
									cpuh.setProducttype(1);
									cpuh.setPackagetype(1);
									cpuh.setNewreferenceid(addbasebouquet);
									cpuh.setPackagename(packobj.getPackagename());
									cpuh.setType(pt.addon);
									cpuh.setLogdate(Dateformat.getCurrentDatetime());
									combopackageupdatehistoryRespository.save(cpuh);

//																		packageRepository.updatechannellist(addbasechannel, baseid);
								} else if (oldDataSize <= newDataSize) {
									System.out.println("else if add channels:" + addbasebouquet);
									addbasebouquet = makeuniquechannels(new_bouquet_channels, basepackchanlist);
									packageRepository.updatechannellist(addbasebouquet, baseid);

								}
								System.out.println("addon base channel =" + new_bouquet_channels
										+ " pre added channel =" + pre_added_channel + " base id =" + baseid
										+ " basepacklist =" + basepackchanlist);

							}

						}

					}

				}

				// ************************************************************************

				String all_channels = "0";
				if (!pre_added_channel.equals("0") && !new_bouquet_channels.equals("0")) {
					all_channels = pre_added_channel + "," + new_bouquet_channels;
				} else if (!pre_added_channel.equals("0") && new_bouquet_channels.equals("0")) {
					all_channels = pre_added_channel;
				} else if (pre_added_channel.equals("0") && !new_bouquet_channels.equals("0")) {
					all_channels = new_bouquet_channels;
				}
				System.out.println("all_channels" + all_channels);

				// make unique channellist for log

//						String oldchans = pk.getAddon_channel_list().startsWith(",")
//						? pk.getAddon_channel_list().substring(1, pk.getAddon_channel_list().length())
//						: pk.getAddon_channel_list();
				String oldchans = pk.getAddon_channel_list() != null ? pk.getAddon_channel_list() : "0";
				oldchans = oldchans == null || oldchans.equals("") ? "0" : oldchans;
				oldchans = oldchans.startsWith(",") ? oldchans.substring(1, oldchans.length()) : oldchans;
				System.out.println("oldchan:" + oldchans + "allchannels:" + all_channels);
				if (!all_channels.equals("0") && !oldchans.equals("0")) {
					all_channels = makeuniquechannels(all_channels, oldchans);
				} else if (all_channels.equals("0") && !oldchans.equals("0")) {
					all_channels = oldchans;
				}

				all_channels = removeelements(removedaddonchannellist, all_channels);
				System.out.println("oldchan:" + oldchans + "allchannels:" + all_channels + "removeaddonchanls:"
						+ removedaddonchannellist);
				System.out.println("all_channels:::::::" + all_channels);
				// remove dublicate channels
				System.out.println("bouquet channels:::::::" + new_bouquet_channels);
				System.out.println("pre channels:::::::" + pre_added_channel);
				if (!pre_added_channel.equals("0")) {
					String new_channellist = removecommonchannels(new_bouquet_channels, pre_added_channel);
					System.out.println("bouquet channels:::::::" + new_bouquet_channels);
					System.out.println("pre channels:::::::" + pre_added_channel);
					System.out.println("newchannellsit:" + new_channellist);
					if (pre_added_channel.length() > new_channellist.length())

					{

//						List<ChannelDTO> selectedchannel = channelRepository.getchanneldetails(new_channellist);
						channelmodified = true;
						AddingdAlacarteToAddonPackage(packageid, new_channellist, channelmodified);

					}
				}

				// insert or delete or update combo package update history

				int todaylogcount = combopackageupdatehistoryRespository.getcountbyPackProPackid(packagetype,
						producttype, packageid);
				System.out.println("todaylogcount:" + todaylogcount);
				if (todaylogcount == 0)// today no modification available
				{
					ComboPackageUpdateHistory cpuh = new ComboPackageUpdateHistory();
					cpuh.setPackageid(packageid);
					cpuh.setProducttype(producttype);
					cpuh.setPackagetype(packagetype);
					cpuh.setNewreferenceid(new_reference_id);
					cpuh.setOldreferenceid(old_reference_id);
					cpuh.setPackagename(pk.getAddon_package_name());
					cpuh.setType(pt.addon);
					cpuh.setLogdate(Dateformat.getCurrentDatetime());
					combopackageupdatehistoryRespository.save(cpuh);

				} else {
					// today modification is available
					int lastid = combopackageupdatehistoryRespository.getlastid(packagetype, producttype, packageid);
					System.out.println("lastid:" + lastid);
					combopackageupdatehistoryRespository.updateref(new_reference_id, pk.getAddon_package_name(),
							lastid);
					int emptycount = combopackageupdatehistoryRespository.getemptycount(packagetype, producttype,
							packageid);
					System.out.println("emptycount:" + emptycount);
					if (emptycount == 1) {
						System.out.println("delete before:");
						int res = combopackageupdatehistoryRespository.deletelastid(lastid);
						System.out.println("delete after:");

					}

				}
				System.out.println("delete after:1");
				// insert package update history
				AddonPackageUpdateHistory puh = new AddonPackageUpdateHistory(pk.getAddon_package_name(),
						pk.getAddon_package_name(), pk.getAddon_package_description(),
						pk.getAddon_package_description(), packageid, pk.getAddon_package_rate(),
						pk.getAddon_package_rate(), pk.getBroadcaster_id(), pk.getBroadcaster_id(),
						Dateformat.getCurrentDatetime(), all_channels, oldchans);
				addonpackageupdatehistoryRepository.save(puh);
				// update packages
				if (addonpackrespository.updatechannellist(all_channels, packageid) > 0) {
					result = true;
				} else {
					result = false;
				}

			} else {
				return ResponseEntity.ok(new MessageResponse("No Change Added Successfully"));

			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (result) {
			return ResponseEntity.ok(new MessageResponse("Bouquet Added Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Failed to Adding Bouquet"));
		}

	}

	public ResponseEntity<?> getaddonlistByPackage(int packageid, int packagetype) {
		ProductTypeService pt = new ProductTypeService();
		if (packageid != 0) {

			List<AddonPackage> list = addonpackrespository.getReferenceById(packageid, packagetype, pt.basetype);
			return new ResponseEntity<List<AddonPackage>>(list, HttpStatus.OK);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	public ResponseEntity<?> getrcaschannelist(int packageid, int producttype) {
		// Initialize a map to hold the results
		Map<String, Object> map = new HashMap<>();

		if (packageid != 0 && producttype != 0) {
			try {
				int orderid = 0;
				if (producttype == pt.basetype) {
					orderid = packageRepository.getById(packageid).getOrderid();
				} else {
					orderid = addonpackrespository.getaddonbyid(packageid).getOrder_id();
				}

				// Get product_id based on orderid and producttype
				int product_id = packagemasterRepository.getbyReferenceCasAndType(orderid, pt.rcastype, producttype)
						.getCasproductid();
				System.out.println("casproductid:" + product_id);

				Master ms = masterRepository.findByCastype(pt.rcastype);
				RcasVerify rv = new RcasVerify();

				String status = rv.checkServerStatus("http://" + ms.getServerIp() + ":" + iss.ircasChanListPort);
				System.out.println("status:" + status);
				if (status.contains("Server responded successfully")) {
					// Call the method to verify the product info
					ResponseEntity<?> responseEntity = rv.virifyproductinfo(ms.getServerIp(), iss.ircasChanListPort,
							product_id, producttype);

					// If the response is OK (200)
					if (responseEntity.getStatusCode() == HttpStatus.OK) {
						// Get the channel list from the response body
						List<channel> productchanlist = (List<channel>) responseEntity.getBody();
						List<channel> casproductinfo = productchanlist;

						List<Packages> packagelist = new ArrayList<>();
						List<PackageInformation> availablelist = new ArrayList<>();
						List<PackageInformation> unavailablelist = new ArrayList<>();

						// Initialize strings to hold channel lists
						StringBuilder rcasChanlist = new StringBuilder();
						String rsmsChanlist = "";
						String smscasProductlist = "";

						// Build rcasChanlist
						if (!casproductinfo.isEmpty()) {
							for (channel obj : casproductinfo) {
								rcasChanlist.append(obj.getChannelid()).append(",");// passing product id for channelid
																					// field in rcas
//								System.out.println("rcasproductid:"+obj.getProduct_id()+"channelid:"+obj.getChannelid());
							}
						} else {
							rcasChanlist.append("0");
						}

						// Remove trailing comma if exists
						if (rcasChanlist.length() > 0 && rcasChanlist.charAt(rcasChanlist.length() - 1) == ',') {
							rcasChanlist.setLength(rcasChanlist.length() - 1);
						} else {
							rcasChanlist.append("0");
						}
						System.out.println("rcashchanlist:" + rcasChanlist + "rcassize:" + rcasChanlist.length());
						// Handle rsmsChanlist based on producttype
						if (producttype == 1) {
							packagelist = packageRepository.getBypackageid(packageid);
							for (Packages pack : packagelist) {
								rsmsChanlist += pack.getChannellist() + ",";
							}
							rsmsChanlist = rsmsChanlist.endsWith(",")
									? rsmsChanlist.substring(0, rsmsChanlist.length() - 1)
									: rsmsChanlist;
							rsmsChanlist = rsmsChanlist == null || rsmsChanlist.equals("") ? "0" : rsmsChanlist;
						} else {
							rsmsChanlist = addonpackrespository.getById(packageid).getAddon_channel_list();

							rsmsChanlist = rsmsChanlist.endsWith(",")
									? rsmsChanlist.substring(0, rsmsChanlist.length() - 1)
									: rsmsChanlist;
							rsmsChanlist = rsmsChanlist == null || rsmsChanlist.equals("") ? "0" : rsmsChanlist;
						}
						System.out.println("channellistrsms:***" + rsmsChanlist + "rsms size:" + rsmsChanlist.length());
						// Get the list of cas products
						smscasProductlist = packagemasterRepository.getListByPackCasType(rsmsChanlist, pt.alacartetype,
								pt.rcastype);
						smscasProductlist = smscasProductlist == null || smscasProductlist.equals("") ? "0"
								: smscasProductlist;
						System.out.println("smscasProductlist:*******" + smscasProductlist);
//						String availableChannel = makeuniquechannels(smscasProductlist, rcasChanlist.toString());
						String availableChannel = makecommonchannels(smscasProductlist, rcasChanlist.toString());// modified

						String unavailableChannel = removecommonchannels1(smscasProductlist, rcasChanlist.toString());
						System.out.println("availablechannel:*******" + availableChannel + "unavailablechannel:****"
								+ unavailableChannel);
						System.out.println("availablechannelsize:" + availableChannel.length());
						// Get available and unavailable package information
						availablelist = packagemasterRepository.getListByCastype(availableChannel, pt.rcastype,
								pt.alacartetype);
//						unavailablelist = packagemasterRepository.getListByCastype(unavailableChannel, pt.rcastype,
//								pt.alacartetype);
//						
						unavailablelist = c.getUnavailablelist(smscasProductlist, rcasChanlist.toString());

						// Put results in map
						map.put("availablechannellist", availablelist);
						map.put("unavailablechannellist", unavailablelist);

						// Return results if available, otherwise return no content status
						if (map.isEmpty()) {
							return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
						}

						return ResponseEntity.ok(map);

					} else {
						return ResponseEntity.badRequest().body(responseEntity.getBody());
					}

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(status));
				}

			} catch (Exception e) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("Error: " + e.getMessage()));
			}
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	private String makeuniquechannels(String c_channel, String p_channel) {
		System.out.println("c_channel***" + c_channel + "p_channel" + p_channel);
		Set<String> p = convertArrayToSet(p_channel.split(","));
		Set<String> c = convertArrayToSet(c_channel.split(","));
		c.removeAll(p);

		StringBuilder channels = new StringBuilder();

		// Append the elements from p (list 2)
		for (String s : p) {
			channels.append(s).append(",");
		}

		// Append the elements from c (list 1) that are unique
		for (String s : c) {
			channels.append(s).append(",");
		}
		if (channels.length() > 0 && channels.charAt(channels.length() - 1) == ',') {
			channels.setLength(channels.length() - 1);
		}

		// If no channels are added, return "0"
		if (channels.length() == 0) {
			return "0";
		}

//		channels = channels.endsWith(",") == true ? channels.substring(0, channels.length() - 1) : "0";
		System.out.println("channels***" + channels);
		return channels.toString();
	}

	private String makecommonchannels(String c_channel, String p_channel) {
		System.out.println("c_channel***" + c_channel + " p_channel***" + p_channel);

		// Convert comma-separated channels into Sets to ensure uniqueness
		Set<String> p = convertArrayToSet(p_channel.split(","));
		Set<String> c = convertArrayToSet(c_channel.split(","));

		// Find the common elements (intersection) between 'c' and 'p'
		Set<String> common = new HashSet<>(c);
		common.retainAll(p); // retain only elements that are in both sets

		// Create a StringBuilder to append the common channels
		StringBuilder channels = new StringBuilder();

		// Append the common elements
		for (String s : common) {
			channels.append(s).append(",");
		}

		// Remove the trailing comma, if present
		if (channels.length() > 0 && channels.charAt(channels.length() - 1) == ',') {
			channels.setLength(channels.length() - 1);
		}

		// Return the final result; "0" if no common channels found
		return channels.length() == 0 ? "0" : channels.toString();
	}

	private static <T> Set<T> convertArrayToSet(T array[]) {
		// Create an empty Set
		Set<T> set = new HashSet<>();
		// Iterate through the array
		for (T t : array) {
			// Add each element into the set
			set.add(t);
		}
		// Return the converted Set
		return set;
	}

	private String removecommonchannels(String new_bouquet_channels, String addon_channellist) {
//		String channels = "";
		System.out.println("new_bouquet_channels:" + new_bouquet_channels);
		System.out.println("addon_channellist:" + addon_channellist);
		Set<String> nbcl = convertArrayToSet(new_bouquet_channels.split(","));
		Set<String> acl = convertArrayToSet(addon_channellist.split(","));

		acl.removeAll(nbcl);

//		for (String s : acl) {
//			channels += s + ",";
//		}

		StringBuilder channels = new StringBuilder();

		// Append the elements from p (list 2)
		for (String s : acl) {
			channels.append(s).append(",");
		}

		if (channels.length() > 0 && channels.charAt(channels.length() - 1) == ',') {
			channels.setLength(channels.length() - 1);
		}

		// If no channels are added, return "0"
		if (channels.length() == 0) {
			return "0";
		}

//		channels = channels.endsWith(",") == true ? channels.substring(0, channels.length() - 1) : "0";
		return channels.toString();
	}

	public String removeelements(String remove_list, String remove_from) {
		String channels = "";
		System.out.println("removelist:" + remove_list + "removefrom:" + remove_from);
		Set<String> rl = convertArrayToSet(remove_list.split(","));
		Set<String> rf = convertArrayToSet(remove_from.split(","));
		System.out.println("before rl:" + rl + "rf:" + rf);
		rf.removeAll(rl);
		System.out.println("rf: " + rf + " rl: " + rl);
		for (String s : rf) {
			channels += s + ",";
		}

		channels = channels.endsWith(",") == true ? channels.substring(0, channels.length() - 1) : channels;
		System.out.println("channels:" + channels);
		if (channels.isEmpty()) {
			channels = "0"; // or simply return "" if you want an empty string
		}
		return channels;
	}

	private String eniquevalue(String valuel) {
		Set<String> v = convertArrayToSet(valuel.split(","));
		HashSet<String> hSetNumbers = new HashSet(v);
		String channels = "";
		if (!v.isEmpty()) {
			channels = hSetNumbers.toString();
			channels = channels.substring(1, channels.length() - 1);
			channels = channels.replaceAll("[ ]", ""); // remove extra spaces
		} else {
			channels = "0";
		}
		System.out.println("unichannels" + channels);

		return channels;
	}

	public ResponseEntity<?> createclonepackage(int packageid, String packagename, String package_desc,
			double package_rate, int order_id, String role) {
		boolean result = false;

		int ordercount = packageRepository.getcountbyorderid(order_id);
		if (ordercount == 0) {
			ordercount = packagemasterRepository.getcountbyReferenceAndType(order_id, pt.basetype);
			if (ordercount == 0) {
				ordercount = addonpackrespository.getcountbyOrderId(order_id);
				if (ordercount == 0) {
					ordercount = channelRepository.getcountbyProductid(order_id);
				}
			}

		}
		int packcount = packageRepository.getcountbypackname(packagename);
		System.out.println("packcount:" + packcount + "ordercount:" + ordercount);
		if (packcount == 1 && ordercount == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Package Name Already Exists"));

		}
		if (ordercount > 0 && packcount == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Order Id Already Exists"));

		}

		if (packcount == 1 && ordercount > 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Package name and Order Id Already Existss"));

		}
		String new_alacarte_reference_id = "";
		String new_bouquet_reference_id = "";
		if (packcount == 0 && ordercount == 0) {
			int packmaxid = packageRepository.getmaxPackid();
			Packages pk = packageRepository.getById(packageid);

			System.out.println("testing:" + packageid);
			List<ComboPackages> combolist = combopackageRepository.getlistbypackageid(packageid);
			System.out.println("testing:1");
			if (combolist.size() == 0) {
				return ResponseEntity.badRequest().body(
						new MessageResponse("Clone Pacakge Creation Failed we need to add channel list in package"));
			}
			String channellist = "";
			if (pk.getChannellist() != null) {
				channellist = pk.getChannellist();
			}
			if (combolist.size() > 0) {

				for (ComboPackages cp : combolist) {
					if (cp.getPackagetype() == pt.basetype) {
						new_bouquet_reference_id += cp.getReferenceid() + ",";
					} else {
						new_alacarte_reference_id += cp.getReferenceid() + ",";
					}

					ComboPackages cob = new ComboPackages(packagename, packmaxid + 1, cp.getType(), cp.getPackagetype(),
							cp.getProducttype(), cp.getReferenceid(), iss.true_isactive,
							Dateformat.getCurrentDatetime());
					combopackageRepository.save(cob);

				}
				if (new_alacarte_reference_id.equals("")) {
					// no alacarte in combo
				} else {
					ComboPackageUpdateHistory cpuh = new ComboPackageUpdateHistory(packmaxid + 1, packagename,
							pt.addontype, pt.basetype, new_alacarte_reference_id, pt.alacarte,
							Dateformat.getCurrentDatetime());
					combopackageupdatehistoryRespository.save(cpuh);
				}
				if (new_bouquet_reference_id.equals("")) {
					// no bouquet in combo
				} else {
					ComboPackageUpdateHistory cpuh = new ComboPackageUpdateHistory(packmaxid + 1, packagename,
							pt.basetype, pt.basetype, new_bouquet_reference_id, pt.addon,
							Dateformat.getCurrentDatetime());
					combopackageupdatehistoryRespository.save(cpuh);

				}

			}

			Packages pak = new Packages(Dateformat.getCurrentDatetime(), iss.true_isactive, order_id, package_desc,
					packagename, package_rate, channellist, pk.getPackagelogo());
			packageRepository.save(pak);

			if (pak.getPackagename() != null) {
				LcoCommissionMaster lcm = lcocommissionmasterRepository.getcommissionvalue(pt.basetype, pk.getOrderid(),
						lcogroupmasterReposiory.getOneGroupId());
				LcoCommissionMaster lm = new LcoCommissionMaster(order_id, lcm.getCommissionvalue(),
						lcm.getPercentagevalue(), iss.true_isactive, Dateformat.getCurrentDatetime(), role, pt.basetype,
						packagename, lcm.isIspercentage(), lcm.getLcogroupid(), iss.initial_integer_value);
				lcocommissionmasterRepository.save(lm);

				List<PackageMaster> pmlist = packagemasterRepository
						.getpackagemasterdetailsbyTypereferenceId(pt.basetype, pk.getOrderid());

				if (pmlist.size() > 0) {

					for (PackageMaster pm : pmlist) {
						CommissionCalculation cc = c.getcommissioncalculation(package_rate, pt.basetype,
								lcogroupmasterReposiory.getOneGroupId(), order_id);

						PackageMaster pkm = new PackageMaster(packagename, order_id, BigDecimal.valueOf(package_rate),
								iss.true_isactive, Dateformat.getCurrentDatetime(), pm.getCastype(), pm.getType(),
								order_id, cc.getTax_amount(), cc.getCommission_amount(),
								BigDecimal.valueOf(cc.getCustomer_amount()), BigDecimal.valueOf(cc.getMso_amount()));
						packagemasterRepository.save(pkm);

						int lastid = packagemasterRepository.getPMlastid();

						PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(iss.initial_value, packagename,
								iss.initial_integer_value, order_id, iss.initial_double_value, package_rate,
								iss.initial_integer_value, pm.getCastype(), iss.initial_integer_value, pm.getType(),
								iss.false_isdefault, pm.isIsdefault_package(), Dateformat.getCurrentDatetime(), lastid,
								iss.initial_integer_value, order_id, iss.initial_double_value, cc.getTax_amount(),
								iss.initial_double_value, cc.getCommission_amount());
						packagemasterupdatehistoryRepository.save(pmuh);

					}

				}
				// package update
				PackageUpdateHistory puh = new PackageUpdateHistory(iss.initial_value, packagename, iss.initial_value,
						package_desc, iss.initial_value, iss.initial_value, iss.initial_double_value, package_rate,
						packmaxid + 1, iss.initial_value, channellist, Dateformat.getCurrentDatetime());
				packageupdatehistoryRepository.save(puh);

				if (puh.getPackage_name_cur() != null) {
					result = true;
				}

			}

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your Input"));

		}
		if (result) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Clone Package Created Successfully"));

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Clone Pacakge Creation Failed"));

		}

	}

	// getting channellist
	public ResponseEntity<?> getchannellistbyPackage(int packageid, String type) {

//	System.out.println("*********");

//	List<Map<String,Object>> lis= new ArrayList<>();
//				Packages pk=packageRepository.getById(packageid);
//				String channelist=pk.getChannel_list();
//				channelist=channelist.endsWith(",")?channelist.substring(0, channelist.length()-1):channelist;

		List<ChannelDTO> list = new ArrayList<>();
		if (type.equals(iss.chanftatype)) {
//					System.out.println("packageid:"+packageid+"channelist"+pk.getChannel_list());
//				 list=channelRepository.getallFtachannels(iss.true_isactive,channelist,iss.ratecheck);
			list = channelRepository.getallFtachannels(iss.true_isactive, iss.ratecheck, packageid);
			System.out.println("list:" + list.size());
		}
//				System.out.println("sizeservice1**"+list.size());
		if (type.equals(iss.chanpaytype)) {
			System.out.println("paidchannelist:" + type);
			// list=channelRepository.getallPaidchannels(iss.true_isactive,channelist,iss.ratecheck);
			list = channelRepository.getallPaidchannels(iss.true_isactive, iss.ratecheck, packageid);
		}
		if (type.equals(iss.chanalltype)) {
//					list=channelRepository.getallChannels(iss.true_isactive,channelist);
			list = channelRepository.getallChannels(iss.true_isactive, packageid);
		}

//				list.add(map);
//				System.out.println("sizeservice"+list.size());
		return new ResponseEntity<List<ChannelDTO>>(list, HttpStatus.OK);
	}

	public ResponseEntity<?> getchannelistbyAddonpackage(int packageid) {
		List<Map<String, Object>> list = new ArrayList<>();
		try {

			Map<String, Object> map = new HashMap<>();

			AddonPackage ap = addonpackrespository.getAddonIdDetails(packageid);
			String addonchanlist = ap.getAddon_channel_list();
			if (addonchanlist == null) {
				addonchanlist = "0";
			} else {
				addonchanlist = addonchanlist.endsWith(",") ? addonchanlist.substring(0, addonchanlist.length() - 1)
						: addonchanlist;
			}

			List<ChannelDTO> availablechanlist = channelRepository.getchanneldetails(addonchanlist);

			map.put("Addon_Packagename", ap.getAddon_package_name());
			map.put("Addon_Package_Rate", ap.getAddon_package_rate());
			map.put("Broadcaster_Name", ap.getBroadcaster_name());
			map.put("Order_Id", ap.getOrder_id());
			map.put("Number_of_channels", availablechanlist.size());
			map.put("availablechanlist", availablechanlist);
			list.add(map);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);

	}

	public ResponseEntity<?> updatepackages(String package_name, String package_desc, double package_rate,
			double commission, int package_id, boolean ispercentage, int order_id) {
		boolean result = false;
		int packcount = packageRepository.getcountbypacknameId(package_name, package_id);
		int ordercount = packageRepository.getcountbyorderidAndId(order_id, package_id);
		System.out.println("ordercount" + ordercount + "order_id" + order_id + "packageid" + package_id
				+ "package_name:" + package_name);
		if (ordercount == 0) {
			System.out.println("order_id" + order_id + "bastype" + pt.basetype);
			ordercount = packagemasterRepository.getcountbyNotInReferenceAndType(order_id, pt.basetype);
			System.out.println("packagesmasterordercount:" + ordercount);
			if (ordercount == 0) {
				ordercount = addonpackrespository.getcountbyOrderId(order_id);
				System.out.println("addonpackageorderid" + ordercount);
				if (ordercount == 0) {
					ordercount = channelRepository.getcountbyProductid(order_id);
					System.out.println("channelorderid" + ordercount);
				}
			}
			System.out.println("ordercount" + ordercount);
		}
		if (packcount == 1 && ordercount == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Package Name Already Exists"));
		}
		if (ordercount == 1 && packcount == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Order Id Already Exists"));
		}
		if (ordercount == 1 && packcount == 1) {
			return ResponseEntity.badRequest().body(new MessageResponse("Order Id and Package Name Already Exists"));

		}
		if (ordercount == 0 && packcount == 0) {
			System.out.println("packageupdate");
			Packages pk = packageRepository.getById(package_id);

			PackageUpdateHistory puh = new PackageUpdateHistory(pk.getPackagename(), package_name, pk.getPackagedesc(),
					package_desc, pk.getPackagelogo(), pk.getPackagelogo(), pk.getPackagerate(), package_rate,
					package_id, pk.getChannellist(), pk.getChannellist(), Dateformat.getCurrentDatetime());
			packageupdatehistoryRepository.save(puh);
			if (puh != null) {
				pk.setPackagedesc(package_desc);
				pk.setPackagename(package_name);
				pk.setPackagerate(package_rate);
				pk.setUpdateddate(Dateformat.getCurrentDatetime());
				packageRepository.save(pk);

				if (pk != null) {
					System.out.println("packageupdate");
					LcoCommissionMaster lcm = lcocommissionmasterRepository
							.getLcoCommissionByProductIdProductTypeGroupId(order_id, pt.basetype,
									lcogroupmasterReposiory.getOneGroupId());
					lcm.setCommissionvalue(commission);
					lcm.setUpdateddate(Dateformat.getCurrentDatetime());
					lcm.setProductname(package_name);
					lcm.setIspercentage(ispercentage);

					lcocommissionmasterRepository.save(lcm);

					if (lcm != null) {
						result = updatepackagemaster(order_id, pt.basetype, package_rate, package_name);

					}

				}

			}

		}
		if (result) {
			return ResponseEntity.ok(new MessageResponse("Package Updated Successfully"));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Failed to Update package"));
		}

	}

	public boolean updatepackagemaster(int productid, int type, double rate, String packagename) {
		boolean result = false;
		Dateformat datef = new Dateformat();
		CommissionCalculation cm = c.getcommissioncalculation(rate, type, lcogroupmasterReposiory.getOneGroupId(),
				productid);

		for (PackageMaster pm : packagemasterRepository.findallbyReferenceIdAndType(productid, type)) {
			PackageMaster pkm = packagemasterRepository.getbyReferenceCasAndType(productid, pm.getCastype(), type);
			PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(pkm.getProductname(), packagename,
					pkm.getReferenceid(), productid, pkm.getRate().doubleValue(), rate, pkm.getCastype(),
					pkm.getCastype(), pkm.getType(), type, pkm.isIsdefault_package(), pkm.isIsdefault_package(),
					datef.getCurrentDatetime(), pkm.getId(), pkm.getCasproductid(), productid, pkm.getTax(),
					cm.getTax_amount(), pkm.getLcocommission(), cm.getCommission_amount());
			packagemasterupdatehistoryRepository.save(pmuh);
			System.out.println("packageupdate masterupdate");
			if (pmuh != null) {
				System.out.println("packagemasterupdate inside");

				pkm.setProductname(packagename);
				pkm.setUpdateddate(datef.getCurrentDatetime());
				pkm.setReferenceid(productid);
				pkm.setTax(cm.getTax_amount());
				pkm.setLcocommission(cm.getCommission_amount());
				pkm.setCustomeramount(BigDecimal.valueOf(cm.getCustomer_amount()));
				pkm.setMsoamount(BigDecimal.valueOf(cm.getMso_amount()));
				pkm.setRate(BigDecimal.valueOf(rate));
				pkm.setCasproductid(productid);
				packagemasterRepository.save(pkm);// updating data
				if (pkm.getProductname() != null) {
					result = true;
				}
//        		 
//        		 result=	 packagemasterRepository.updatepackagedata(rate,datef.getCurrentDatetime(),productid,packagename,cm.getTax_amount(),
//        	        		cm.getCommission_amount(),cm.getCustomer_amount(),cm.getMso_amount(),pkm.getReference_id(),pm.getCas_type(),type);

			}

		}
		return result;
	}

	public ResponseEntity<?> getaddonpackagelist(String role, String username) {

		try {

			boolean isoperator = role.equals(iss.operator);
			if (isoperator) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				int operatorid = op != null ? op.getOperatorid() : 0;
				String addonlist = c.getAvailableproductByCastypeOperatorId(operatorid, pt.addontype);
//				List<PackageMaster> oppacklist = c.getallBaseChannelsByCastypeOperatorid(pt.rcastype, operatorid,
//						pt.addontype);
				List<AddonPackage> oppacklist = addonpackrespository.getallAddonlistForOperator(addonlist);
				if (!oppacklist.isEmpty()) {
					return ResponseEntity.ok(oppacklist);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
			List<AddonPackage> list = addonpackrespository.getallactivelist();
			if (list.size() > 0) {
//				for (AddonPackage a : list) {
//					LcoCommissionMaster lcm = lcocommissionmasterRepository
//							.getLcoCommissionByProductIdProductTypeGroupId(a.getOrder_id(), pt.addontype,
//									lcogroupmasterReposiory.getOneGroupId());
//
//					if (lcm != null) {
////					System.out.println("lcm:" + lcm);
////					System.out.println("lcocommission:" + lcm.getCommissionvalue());
//						a.setCustomeramount(lcm.getCommissionvalue());
//						a.setIspercentage(lcm.isIspercentage());
//					} else {
//						a.setCustomeramount(0.00);
//						a.setIspercentage(false);
//					}
////				System.out.println("customeramount:" + a.getCustomeramount());
//				}
				return new ResponseEntity<List<AddonPackage>>(list, HttpStatus.OK);
			} else {
				return ResponseEntity.badRequest().body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getpackagemasterdetails(String role, String username) {
		List<PackageMaster> list = packagemasterRepository.getPackageMasterList();
		if (list.size() > 0) {
			return new ResponseEntity<List<PackageMaster>>(list, HttpStatus.OK);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
		}

	}

	public ResponseEntity<?> getpackagemasterbasedetails(String role, String username, int type, int castype) {
		List<PackageMaster> list = new ArrayList<>();
		if (castype == 0) {
			list = packagemasterRepository.getPackageMasterListByType(type);
			if (list.size() > 0) {

				System.out.println("packagesise:" + list.size());
				return new ResponseEntity<List<PackageMaster>>(

						list, HttpStatus.OK);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
		} else {
			list = packagemasterRepository.getPackageMasterListByTypeAndCastype(type, castype);
			if (list.size() > 0) {

				System.out.println("packagesise:" + list.size());
				return new ResponseEntity<List<PackageMaster>>(

						list, HttpStatus.OK);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}

		}

	}

	// update pacakge master active and deactive
	@Override
	public ResponseEntity<?> updatePackageMaster(String role, String username, List<Integer> id, boolean type) {

		boolean isdelete = type ? iss.false_isactive : iss.true_isactive;
		System.out.println("isdelete:***" + isdelete);
		if (id.size() > 0) {

			for (int i = 0; i < id.size(); i++) {
				packagemasterRepository.updatepackage(id.get(i), isdelete);
				PackageMaster pm = packagemasterRepository.getById(id.get(i));
				PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(pm.getProductname(),
						pm.getProductname(), pm.getCastype(), pm.getCastype(), pm.isIsdefault_package(),
						pm.isIsdefault_package(), pm.getRate().doubleValue(), pm.getRate().doubleValue(),
						pm.getCasproductid(), pm.getCasproductid(), pm.getReferenceid(), pm.getReferenceid(),
						pm.getType(), pm.getType(), pm.getId(), Dateformat.getCurrentDatetime());
				packagemasterupdatehistoryRepository.save(pmuh);

			}

			return ResponseEntity.ok(new MessageResponse("Package Master Updated Successfully"));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	public ResponseEntity<?> deletechannels(String role, String username, List<Integer> id) {

		if (id.size() > 0) {
			for (int i = 0; i < id.size(); i++) {
				if (channelRepository.getcountChannelId(id.get(i)) > 0) {

					channelRepository.updatechannel(id.get(i), iss.false_isactive);

				}
			}

			return ResponseEntity.ok(new MessageResponse("Channel deleted Successfully"));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));
		}
	}

	public ResponseEntity<?> multiSelectChannelActive(List<Integer> id) {
		try {

			if (id.size() > 0) {
				for (int i = 0; i < id.size(); i++) {
					if (channelRepository.getcountChannelId(id.get(i)) > 0) {

						channelRepository.updatechannel(id.get(i), iss.true_isactive);

					}
				}
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Channel Actived Successfully"));

			} else {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Please select atleas one channel for Active"));
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));

		}
	}

	public ResponseEntity<?> getchanneldetailsbyChanid(int chanid) {
		if (chanid != 0) {
			return new ResponseEntity<ChannelDTO>(channelRepository.getchanneldetailsbyId(chanid), HttpStatus.OK);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Request channel not available"));
		}

	}

//public ResponseEntity<?> createchannelservice(String channelname,MultipartFile file,String channeldesc,double channelfreq,int tsid,int serviceid,
//		int broadcasterrate,int broadcasterid,int categoryid,int distributorid,int channeltypeid,
//		double inramt,boolean ispaid,boolean ispercentage,int productid,double customeramount,String role)

	public ResponseEntity<?> createchannelservice(ChannelRequest chanreq) {

		boolean result = false;
		System.out.println("is percentage ----" + chanreq.getIspercentage());
		if (chanreq.getType()) {

			if (chanreq.getChannel_logo() == null && chanreq.getChannel_logo().equals("")) {
				return ResponseEntity.badRequest().body(new MessageResponse("Please select valid channel logo"));
			}
		}
		if (chanreq.getChannel_name() != null && chanreq.getProduct_id() != 0 && chanreq.getBroadcaster_id() != 0
				&& chanreq.getDistributor_id() != 0 && chanreq.getChannel_type_id() != 0) {
			int pdtcount = channelRepository.getcountbyProductid(chanreq.getProduct_id());
			System.out.println("ptcount:" + pdtcount);
			int chancount = channelRepository.getcountbychanname(chanreq.getChannel_name());
			int servicecount = channelRepository.getcountbyServiceid(chanreq.getService_id());
			if (pdtcount == 0) {
				packageRepository.getcountbyorderid(chanreq.getProduct_id());
				if (pdtcount == 0) {
					pdtcount = addonpackrespository.getcountbyOrderId(chanreq.getProduct_id());
					if (pdtcount == 0) {
//						pdtcount = packagemasterRepository.getcountbyReferenceAndType(chanreq.getProduct_id(),
//								pt.channeltype);
						pdtcount = packagemasterRepository.getcountByProductIdType(chanreq.getProduct_id(),
								pt.channeltype);
						
					}
				}
			}
			System.out.println("chancount:" + chancount + "servicecount:" + servicecount + "pdtcount:" + pdtcount);
			if (pdtcount > 0 && chancount == 0 && servicecount == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Product Id Already Exists"));
			}
			if (chancount > 0 && pdtcount == 0 && servicecount == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Channel Name Already Exists"));
			}
			if (chancount > 0 && pdtcount > 0 && servicecount == 0) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Channel Name and Product Id Already Exists"));
			}
			if (servicecount > 0 && chancount == 0 && pdtcount == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Service Id Already Exists"));
			}
			if (servicecount > 0 && pdtcount > 0 && chancount == 0) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Service Id and Product Id Already Exists"));
			}
			if (servicecount > 0 && pdtcount == 0 && chancount > 0) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Service Id and Channel name Already Exists"));
			}
			if (servicecount > 0 && pdtcount > 0 && chancount > 0) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Service Id,Product Id and Channel name Already Exists"));
			}
			if (pdtcount == 0 && chancount == 0 && servicecount == 0) {

				channel chan = new channel(chanreq.getChannel_name(), chanreq.getChannel_freq(), chanreq.getTs_id(),
						chanreq.getService_id(), chanreq.getBroadcaster_id(), chanreq.getCategory_id(),
						chanreq.getDistributor_id(), chanreq.getInr_amt(), chanreq.getChannel_type_id(),
						iss.true_isactive, Dateformat.getcurrentdatetime(), chanreq.getProduct_id(),
						chanreq.getChannel_desc(), chanreq.getIspaid(), "NULL");

				channelRepository.save(chan);
				System.out.println("channelid" + chan.getChannelid());
				if (chan != null) {
					MultipartFile file = (chanreq.getChannel_logo() != null && !chanreq.getChannel_logo().isEmpty())
							? chanreq.getChannel_logo()
							: null;

					int lastid = channelRepository.getchanlastid();
					String filepath = "";
					System.out.println("type:" + chanreq.getType());
					if (file != null && chanreq.getType()) {
						filepath = savelogo(file, lastid, pt.channeltype);
					}
					ChannelUpdateHistory cuh = new ChannelUpdateHistory(iss.initial_value, filepath,
							iss.initial_double_value, chanreq.getChannel_freq(), iss.initial_value,
							chanreq.getChannel_desc(),

							iss.initial_integer_value, chanreq.getTs_id(), iss.initial_integer_value,
							chanreq.getService_id(), iss.initial_integer_value, iss.initial_integer_value,
							iss.initial_integer_value, chanreq.getBroadcaster_id(), iss.initial_integer_value,
							chanreq.getCategory_id(), iss.initial_integer_value, chanreq.getDistributor_id(),
							iss.initial_double_value, chanreq.getInr_amt(), iss.initial_integer_value,
							chanreq.getChannel_type_id(), Dateformat.getcurrentdatetime(), iss.initial_value,
							chanreq.getChannel_name(), iss.false_isactive, iss.true_isactive, iss.false_isactive,
							chanreq.getIspaid(), iss.initial_integer_value, chanreq.getProduct_id(), lastid);

					channelupdatehistoryRepository.save(cuh);

					if (cuh != null) {
						int count = lcocommissionmasterRepository.getCountByProductIdProductTypeAndLcogroupid(lastid,
								lcogroupmasterReposiory.getOneGroupId(), pt.channeltype);

						LcoCommissionMaster lcm = new LcoCommissionMaster(lastid, chanreq.getCustomer_amount(),
								iss.initial_double_value, iss.true_isactive, Dateformat.getcurrentdatetime(),
								chanreq.getRole(), pt.channeltype, chanreq.getChannel_name(), chanreq.getIspercentage(),
								lcogroupmasterReposiory.getOneGroupId());
						if (count == 0) {
							lcocommissionmasterRepository.save(lcm);
						} else {
							lcocommissionmasterRepository.update(chanreq.getCustomer_amount(),
									chanreq.getIspercentage(), lcogroupmasterReposiory.getOneGroupId(), lastid,
									pt.channeltype, chanreq.getChannel_name(), Dateformat.getcurrentdatetime());
						}

						for (CasMaster cas : casmasterRepository.findallisactive()) {

							CommissionCalculation cc = c.getcommissioncalculation(chanreq.getInr_amt(), pt.channeltype,
									lcogroupmasterReposiory.getOneGroupId(), lastid);

//                 LcoCommissionMaster lcmm  = lcocommissionmasterRepository.getcommissionvalue(pt.channeltype, lastid, lcogroupmasterReposiory.getlcogroupid());
//                   double lco_commission=0.0;
//                  if(lcmm.is_percentage())
//                  {
//                	  lco_commission=chanreq.getInr_amt()*(lcmm.getCommission_value()/100);
//                  }
//                  else
//                  {
//                	  lco_commission=lcmm.getCommission_value();
//                  }
//                  double tax = taxmasterRepository.gettaxpercentage();
//                  double tax_amount = tax * chanreq.getInr_amt();
//                  double commission_amount = lco_commission;
//                  double customer_amount = chanreq.getInr_amt() + tax_amount;
//                  double mso_amount = customer_amount - lco_commission;

							PackageMaster pm = new PackageMaster(chanreq.getChannel_name(), lastid,
									BigDecimal.valueOf(chanreq.getInr_amt()), iss.true_isactive,
									Dateformat.getcurrentdatetime(), cas.getId(), pt.channeltype,
									chanreq.getProduct_id(), cc.getTax_amount(), cc.getCommission_amount(),
									BigDecimal.valueOf(cc.getCustomer_amount()),
									BigDecimal.valueOf(cc.getMso_amount()));

							packagemasterRepository.save(pm);

							if (pm.getId() != 0) {
								PackageMaster pmo = packagemasterRepository.getlastid();
								PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(iss.initial_value,
										chanreq.getChannel_name(), iss.initial_integer_value, lastid,
										iss.initial_double_value, chanreq.getInr_amt(), iss.initial_integer_value,
										cas.getId(), iss.initial_integer_value, pt.channeltype, iss.false_isdefault,
										pmo.isIsdefault_package(), Dateformat.getcurrentdatetime(), pmo.getId(),
										iss.initial_integer_value, chanreq.getProduct_id(), iss.initial_double_value,
										cc.getTax_amount(), iss.initial_double_value, cc.getCommission_amount());

								packagemasterupdatehistoryRepository.save(pmuh);
								if (pmuh.getId() != 0) {
									result = true;
								}

							}

						}

					}
				}
			}
			if (result) {
				return ResponseEntity.ok(new MessageResponse("Channel created Successfully"));
			} else {
				return ResponseEntity.badRequest().body(new MessageResponse("Failed Insert Channel Data"));
			}

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

//public ResponseEntity<?>updatechannelservice(String channelname,double inramt,int broadcasterid,int serviceid,int categoryid,int channeltypeid,boolean isactive,int productid,boolean ispercentage,
//		double customeramount,int channelid)
	public ResponseEntity<?> updatechannelservice(ChannelUpdateRequest chanreq) {
		boolean result = false;
		try {

			System.out.println("testing;");
			System.out.println("serviceid" + chanreq.getService_id() + "inr" + chanreq.getInr_amt() + "channtypid"
					+ chanreq.getChannel_type_id() + "categoryid" + chanreq.getCategory_id() + "cusam"
					+ chanreq.getCustomer_amount() + "prod" + chanreq.getProduct_id() + "bro"
					+ chanreq.getBroadcaster_id());
			if (chanreq.getChannel_name() != null && chanreq.getService_id() != 0 && chanreq.getChannel_type_id() != 0
					&& chanreq.getCategory_id() != 0 && chanreq.getProduct_id() != 0 && chanreq.getIsactive() != null
					&& chanreq.getChannel_id() != 0 && chanreq.getChannel_id() != null) {

				int chancount = channelRepository.getcountbychannelnameId(chanreq.getChannel_name().trim(),
						chanreq.getChannel_id());
				int servicecount = channelRepository.getcountbyServiceidId(chanreq.getService_id(),
						chanreq.getChannel_id());
				int prodcount = channelRepository.getcountbyProductId(chanreq.getProduct_id(), chanreq.getChannel_id());
				if (prodcount == 0) {
//					prodcount = packageRepository.getcountbyorderid(chanreq.getProduct_id());
//					if (prodcount == 0) {
//						prodcount = addonpackrespository.getcountbyOrderId(chanreq.getProduct_id());
//						if (prodcount == 0) {

//					prodcount = packagemasterRepository.getcountbyCasproductTypeRefercenId(chanreq.getProduct_id(),
//							pt.channeltype, chanreq.getChannel_id());

					prodcount = packagemasterRepository.getcountbyCasproductTypeRefercenIdCastype(
							chanreq.getProduct_id(), pt.channeltype, chanreq.getChannel_id(), pt.rcastype);
//						}
//
//					}
				}
				System.out.println("chancount****************:" + chancount + "servicecount:" + servicecount
						+ "prodcount:" + prodcount);
				if (chancount > 0 && servicecount == 0 && prodcount == 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Channel name already Exists"));
				}
				if (chancount == 0 && servicecount > 0 && prodcount == 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Service Id already Exists"));
				}

				if (chancount == 0 && servicecount == 0 && prodcount > 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Product Id already Exists"));
				}

				if (chancount > 0 && servicecount > 0 && prodcount == 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Channel name And Service Id already Exists"));
				}
				if (chancount == 0 && servicecount > 0 && prodcount > 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Service Id And Product Id already Exists"));
				}
				if (chancount > 0 && servicecount == 0 && prodcount > 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Channel name and Product Id already Exists"));
				}
				if (chancount > 0 && servicecount > 0 && prodcount > 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Channel name,Service Id and Product Id already Exists"));
				}
				System.out.println("chancount;" + chancount + "servicecount" + servicecount + "prodcount" + prodcount);
				if (chancount == 0 && servicecount == 0 && prodcount == 0) {
					System.out.println("***");

					channel ch = channelRepository.getChannelBychannelId(chanreq.getChannel_id());
					ChannelUpdateHistory cuh = new ChannelUpdateHistory(ch.getChannellogo(), ch.getChannellogo(),
							ch.getChannelfrequency(), ch.getChannelfrequency(), ch.getChanneldescription(),
							ch.getChanneldescription(), ch.getTsid(), ch.getTsid(), ch.getServiceid(),
							chanreq.getService_id(), ch.getBroadcasterrate(), ch.getBroadcasterrate(),
							ch.getBroadcasterid(), chanreq.getBroadcaster_id(), ch.getCategoryid(),
							chanreq.getCategory_id(), ch.getDistributorid(), ch.getDistributorid(), ch.getInramount(),
							chanreq.getInr_amt(), ch.getChanneltypeid(), chanreq.getChannel_type_id(),
							Dateformat.getcurrentdatetime(), ch.getChannelname(), chanreq.getChannel_name(),
							ch.isIsactive(), ch.isIsactive(), ch.isIspaid(), ch.isIspaid(), ch.getProduct_id(),
							chanreq.getProduct_id(), ch.getChannelid());

					channelupdatehistoryRepository.save(cuh);
					if (cuh.getChannelnamecur() != null) {

						ch = new channel(chanreq.getChannel_name(), ch.getChannelfrequency(), ch.getTsid(),
								chanreq.getService_id(), chanreq.getBroadcaster_id(), chanreq.getCategory_id(),
								ch.getDistributorid(), chanreq.getInr_amt(), chanreq.getChannel_type_id(),
								chanreq.getIsactive(), Dateformat.getcurrentdatetime(), chanreq.getProduct_id(),
								ch.getChanneldescription(), chanreq.getChannel_id(), ch.getOperatorlist());

						channelRepository.save(ch);
						System.out.println("chanupdate");
						if (ch.getChannelname() != null) {

							lcocommissionmasterRepository.update(chanreq.getCustomer_amount(),
									chanreq.getIspercentage(), lcogroupmasterReposiory.getOneGroupId(),
									chanreq.getChannel_id(), pt.channeltype, chanreq.getChannel_name(),
									Dateformat.getCurrentDatetime());

							updatepackagemasterforChannel(chanreq.getChannel_id(), pt.channeltype, chanreq.getInr_amt(),
									chanreq.getChannel_name(), chanreq.getProduct_id());
							result = true;

						}

					}

				} else {
					return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
				}

			} else {
				return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
			}
		}

		catch (Exception e) {
			System.out.println("Exception e" + e.getMessage());
		}
		if (result) {
			return ResponseEntity.ok(new MessageResponse("Channel updated Successfully"));
		} else {
			return ResponseEntity.badRequest()
					.body(new MessageResponse("Can't Update the Channel Data due to lco commission not available"));
		}

	}

	public boolean updatepackagemasterforChannel(int chanid, int type, double rate, String packagename, int productid) {

		System.out.println("updatepackagemaster");

		boolean result = false;

		LcoCommissionMaster lcm = lcocommissionmasterRepository.getcommissionvalue(type, chanid,
				lcogroupmasterReposiory.getOneGroupId());
		double lco_commission = 0.0;
		if (lcm != null) {
			if (lcm.isIspercentage()) {
				lco_commission = rate * (lcm.getCommissionvalue() / 100);
			} else {
				lco_commission = lcm.getCommissionvalue();
			}
		} else {
			lco_commission = 0.00;

		}
		double tax = taxmasterRepository.gettaxpercentage();
//     System.out.println("lco_commision:::" + lco_commision);
//     System.out.println("   TAX  :" + tax);
//     System.out.println("product_id*************" + product_id);
		double tax_amount = tax * rate;
		double commission_amount = lco_commission;
		double customer_amount = rate + tax_amount;
		double mso_amount = customer_amount - commission_amount;
		System.out.println("testing:before" + chanid + "type" + type);
		System.out.println("customer_amount:" + customer_amount + "msoamount:" + mso_amount + "commission_amount:"
				+ commission_amount);
		for (PackageMaster p : packagemasterRepository.findallbyReferenceIdAndType(chanid, type)) {
			System.out.println("tesing****");
			PackageMaster pm = packagemasterRepository.getbyReferenceCasAndType(chanid, p.getCastype(), type);
			System.out.println("test");

			PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(pm.getProductname(), packagename,
					pm.getReferenceid(), pm.getReferenceid(), pm.getRate().doubleValue(), rate, pm.getCastype(),
					pm.getCastype(), pm.getType(), type, pm.isIsdefault_package(), pm.isIsdefault_package(),
					Dateformat.getcurrentdatetime(), pm.getId(), pm.getCasproductid(), productid, pm.getTax(),
					tax_amount, pm.getLcocommission(), commission_amount);

			packagemasterupdatehistoryRepository.save(pmuh);
			if (pmuh != null) {

				if (packagemasterRepository.updatepackagedata(rate, Dateformat.getcurrentdatetime(), productid,
						packagename, tax_amount, lco_commission, customer_amount, mso_amount, p.getReferenceid(),
						p.getCastype(), type) > 0) {
					result = true;
				}
			} else {
				result = false;
			}
		}

		return result;
	}

	public String savechannellistfile(MultipartFile file) {
		ProductTypeService pt = new ProductTypeService();

		String path = savelogo(file, 0, pt.channellist);
		return path;
	}

	public String savelogo(MultipartFile file, int packageid, int type) {
		String filepath = "";

		try {
			String fileName = StringUtils.cleanPath(file.getOriginalFilename());
			System.out.println("fileName" + fileName + "packageid" + packageid);
			String uploadDir = "";
			if (type == pt.basetype) {
				uploadDir = "/var/www/html/package/" + packageid;
				filepath = uploadDir + "/" + fileName;
				Packages pk = packageRepository.getById(packageid);
				pk.setPackagelogo(filepath);
				packageRepository.save(pk);
			}
			if (type == pt.addontype)

			{
				uploadDir = "/var/www/html/addonpackage/" + packageid;
				filepath = uploadDir + "/" + fileName;
				AddonPackage apk = addonpackrespository.getaddonbyid(packageid);
				apk.setAddon_package_logo(filepath);
				addonpackrespository.save(apk);

			}
			if (type == pt.channeltype) {
				uploadDir = "/var/www/html/channel/" + packageid;
				filepath = uploadDir + "/" + fileName;
				channel chl = channelRepository.getbyChannelid(packageid);
				chl.setChannellogo(filepath);
				channelRepository.save(chl);
			}
			if (type == pt.channellist) {
				uploadDir = "/var/www/html/channel";
				filepath = uploadDir + "/" + fileName;
			}

			saveFile(uploadDir, fileName, file);

		} catch (Exception e) {
			System.out.println("Exeption:" + e.getMessage());
		}
		return filepath;
	}

	public static void saveFile(String uploadDir, String fileName, MultipartFile multipartFile) throws IOException {
		Path uploadPath = Paths.get(uploadDir);
		System.out.println("path:" + uploadPath);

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
			} catch (IOException e) {
				// logger.warning("Can't set permission '" + perm + "' to " + dir.getPath());
				e.printStackTrace();
			}

		} catch (IOException ioe) {
			throw new IOException("Could not save image file: " + fileName, ioe);
		}
	}

	public ResponseEntity<RateRequest> gettaxdetails(double rate) {
		com.ridsys.rsms.request.RateRequest rq = new com.ridsys.rsms.request.RateRequest();

		if (rate == 0.0) {
			rq.setCustomer_amount(0.0);
			rq.setMso_amount(0.0);
			rq.setTax(0.0);
		} else {

			double tax = taxmasterRepository.gettaxpercentage();
			rq.setCustomer_amount(Math.round((rate + rate * tax) * 100) / 100);
			rq.setTax(Math.round((rate * tax) * 100) / 100);
			rq.setMso_amount(rq.getCustomer_amount());

		}
		rq.setCommission(0.0);
		rq.setIspercentage(false);

		return new ResponseEntity<RateRequest>(rq, HttpStatus.OK);
	}

	public ResponseEntity<?> getpercentagevalue(double commission, boolean ispercentage, double customer_amount) {
		RateRequest rq = new RateRequest();
		if (commission != 0.0 && customer_amount > 0) {
			if (ispercentage) {
				if ((customer_amount * commission) / 100 < customer_amount) {
					rq.setMso_amount(customer_amount - (customer_amount * commission) / 100);

				} else {
					rq.setMso_amount(0.0);
					return ResponseEntity.badRequest().body(
							new MessageResponse("Percentage should be less than Customer Amount " + customer_amount));

				}

			} else {
				if (commission > 0) {
					if (commission < customer_amount) {
						rq.setMso_amount(customer_amount - commission);
					} else {
						rq.setMso_amount(0.0);
						return ResponseEntity.badRequest().body(new MessageResponse(
								"Commission amount should be less than customer amount " + customer_amount));
					}

				} else {
					rq.setMso_amount(0.0);
					return ResponseEntity.badRequest().body(new MessageResponse(
							"Commission amount should be less than Customer amount " + customer_amount));
				}

			}
		} else {
			rq.setIspercentage(false);
			return ResponseEntity.badRequest()
					.body(new MessageResponse("Commission value should be needed " + commission));
		}
		return new ResponseEntity<RateRequest>(rq, HttpStatus.OK);
	}

	public ResponseEntity<?> getcommissionvalue(double commission, double customer_amount) {
		RateRequest rq = new RateRequest();
		if (customer_amount > 0) {
			if (commission != 0.0) {
				if (commission > 100) {
					rq.setIspercentage(true);
				} else {
					rq.setIspercentage(false);
				}
				if (rq.isIspercentage()) {
					if ((customer_amount * commission) / 100 < customer_amount) {
						rq.setMso_amount(customer_amount - (customer_amount * commission) / 100);

					} else {
						rq.setMso_amount(0.0);
						return ResponseEntity.badRequest().body(new MessageResponse(
								"Percentage should be less than Customer Amount " + customer_amount));

					}

				} else {
					if (commission > 0) {
						if (commission < customer_amount) {
							rq.setMso_amount(customer_amount - commission);
						} else {
							rq.setMso_amount(0.0);
							return ResponseEntity.badRequest().body(new MessageResponse(
									"Commission amount should be less than customer amount " + customer_amount));
						}

					} else {
						rq.setMso_amount(0.0);
						return ResponseEntity.badRequest().body(new MessageResponse(
								"Commission amount should be less than Customer amount " + customer_amount));
					}

				}

			} else {
				rq.setMso_amount(customer_amount);
			}

		} else {
			rq.setMso_amount(0.0);
			return ResponseEntity.badRequest()
					.body(new MessageResponse("Please Enter Customer amount " + customer_amount));

		}
		return new ResponseEntity<RateRequest>(rq, HttpStatus.OK);
	}

	public ResponseEntity<?> saveuploadchannelist(String path) {
		boolean result = false;
		try {
			path = pt.chanuploadfilepath + path;
			System.out.println("savepath:" + path);

			Dateformat datef = new Dateformat();

			List<channel> chan = new ExcelService().readexcelfile(path);
			System.out.println("chansize:" + chan.size());
			int cc = 0;

			for (channel c : chan) {
				int checkcount = channelRepository.getcountbyProductService(c.getServiceid(), c.getProduct_id());
				if (checkcount == 0) {
					checkcount = addonpackrespository.getcountbyOrderId(c.getProduct_id());
					if (checkcount == 0) {
						checkcount = packagemasterRepository.getcountbyReferenceAndType(c.getProduct_id(),
								pt.channeltype);
					}
				}
//			int namecount=channelRepository.getcountbychanname(c.getChannelname());
				if (checkcount == 1) {
					System.out.println("Product Id already exists" + c.getProduct_id());
//					return ResponseEntity.badRequest().body(new MessageResponse("Product Id Already Exists"));
				}
				if (checkcount == 0) {

					if (!categoryRepository.existsByName(c.getCategoryname())) {
						CategoryMaster cat = new CategoryMaster(c.getCategoryname(), iss.true_isactive,
								datef.getCurrentDatetime());
						categoryRepository.save(cat);
					}

					if (!distributorRepository.existsByName(c.getDistributorname())) {
						DistributorMaster dis = new DistributorMaster(c.getDistributorname(), iss.true_isactive,
								datef.getCurrentDatetime());
						distributorRepository.save(dis);
					}
					if (!channeltypeRepository.existsByName(c.getChanneltypename())) {
						ChannelTypeMaster ctm = new ChannelTypeMaster(c.getChanneltypename(), iss.true_isactive,
								datef.getCurrentDatetime());
						channeltypeRepository.save(ctm);
					}
					if (!broadcasterRepository.existsByBroadcastername(c.getBroadcastername())) {
						Broadcaster bc = new Broadcaster(c.getBroadcastername(), iss.true_isactive,
								datef.getCurrentDatetime());
						broadcasterRepository.save(bc);
					}

					int catid = categoryRepository.getcountbycategoryname(c.getCategoryname());
					int disid = distributorRepository.getidbydistributorname(c.getDistributorname());
					int chanid = channeltypeRepository.getidbychanneltypename(c.getChanneltypename());
					int broid = broadcasterRepository.getidbybroadcastername(c.getBroadcastername());

					channel chanl = new channel(c.getChannelname(), c.getChannelfrequency(), c.getTsid(),
							c.getServiceid(), broid, catid, disid, c.getInramount(), chanid, iss.true_isactive,
							datef.getCurrentDatetime(), c.getProduct_id(), iss.initial_value, "NULL");
					channelRepository.save(chanl);
					if (chanl.getChannelid() != 0) {
						int lastid = channelRepository.getchanlastid();
						channel chl = channelRepository.getbyChannelid(lastid);
						ChannelUpdateHistory cuh = new ChannelUpdateHistory(iss.initial_value, iss.initial_value,
								iss.initial_double_value, c.getChannelfrequency(), iss.initial_value, iss.initial_value,
								iss.initial_integer_value, c.getTsid(), iss.initial_integer_value, c.getServiceid(),
								iss.initial_integer_value, iss.initial_integer_value, iss.initial_integer_value, broid,
								iss.initial_integer_value, catid, iss.initial_integer_value, disid,
								iss.initial_double_value, c.getInramount(), iss.initial_integer_value, chanid,
								datef.getCurrentDatetime(), iss.initial_value, c.getChannelname(), iss.false_isactive,
								iss.true_isactive, iss.false_isactive, iss.false_isactive, iss.initial_integer_value,
								c.getProduct_id(), lastid);
						channelupdatehistoryRepository.save(cuh);

						if (cuh.getId() != 0) {
							LcoCommissionMaster lcm = new LcoCommissionMaster(lastid, iss.initial_double_value,
									iss.initial_double_value, iss.true_isactive, datef.getCurrentDatetime(),
									c.getRole(), pt.channeltype, c.getChannelname(), iss.false_ispercentage,
									lcogroupmasterReposiory.getOneGroupId());
							lcocommissionmasterRepository.save(lcm); // modified by subha lastid because product id is
																		// channelid
							System.out.println("lcm:" + lcm);
							if (lcm.getId() != 0) {
								for (CasMaster cm : casmasterRepository.findallisactive()) {
									double rate = c.getInramount();
									double lco_commission = lcocommissionmasterRepository
											.getcommissionvalue(pt.channeltype, lastid,
													lcogroupmasterReposiory.getOneGroupId())
											.getCommissionvalue();

									double tax = taxmasterRepository.gettaxpercentage();
									double tax_amount = tax * rate;
									double commission_amount = lco_commission;
									double customer_amount = rate + tax_amount;
									double mso_amount = customer_amount - lco_commission;

									PackageMaster pkm = new PackageMaster(c.getChannelname(), lastid,
											BigDecimal.valueOf(c.getInramount()), iss.true_isactive,
											datef.getCurrentDatetime(), cm.getId(), pt.channeltype, c.getProduct_id(),
											tax, lco_commission, BigDecimal.valueOf(customer_amount),
											BigDecimal.valueOf(mso_amount));
									packagemasterRepository.save(pkm);
									if (pkm.getId() != 0) {
										int packlastid = packagemasterRepository.getlastid().getId();
										PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(
												iss.initial_value, c.getChannelname(), iss.initial_integer_value,
												lastid, iss.initial_double_value, c.getInramount(),
												iss.initial_integer_value, cm.getId(), iss.initial_integer_value,
												pt.channeltype, iss.false_isdefault, iss.false_isdefault,
												datef.getCurrentDatetime(), packlastid, iss.initial_integer_value,
												c.getProduct_id(), iss.initial_double_value, tax,
												iss.initial_double_value, commission_amount);
										packagemasterupdatehistoryRepository.save(pmuh);
										System.out.println("channelname:" + c.getChannelname());
										result = true;

									}
									result = true;
								}

							}
						}

					}

				} else {
					System.out.println("esle************");
					Integer servicecount = channelRepository.getcountbyServiceid(c.getServiceid());
					System.out.println("servicecount:" + servicecount);
					if (servicecount != null) {

						if (servicecount > 0) {
							Integer servicecrate = channelRepository.getcountbyServiceRate(c.getServiceid(),
									c.getInramount());
							if (servicecrate != null && servicecrate == 0) {
								cc++;
								channel chanl = channelRepository.getdatabyServiceid(c.getServiceid(),
										iss.true_isactive);

								if (chanl != null) {
									ChannelUpdateHistory cuh = new ChannelUpdateHistory(chanl.getChannellogo(),
											chanl.getChannellogo(), chanl.getChannelfrequency(),
											chanl.getChannelfrequency(), chanl.getChanneldescription(),
											chanl.getChanneldescription(), chanl.getTsid(), c.getTsid(),
											chanl.getServiceid(), c.getServiceid(), chanl.getBroadcasterrate(),
											chanl.getBroadcasterrate(), chanl.getBroadcasterid(),
											chanl.getBroadcasterid(), chanl.getCategoryid(), chanl.getBroadcasterid(),
											chanl.getDistributorid(), chanl.getDistributorid(), chanl.getInramount(),
											c.getInramount(), chanl.getChanneltypeid(), chanl.getChanneltypeid(),
											datef.getCurrentDatetime(), chanl.getChannelname(), c.getChannelname(),
											chanl.isIsactive(), chanl.isIsactive(), chanl.isIspaid(), chanl.isIspaid(),
											chanl.getProduct_id(), c.getProduct_id(), chanl.getChannelid());
									channelupdatehistoryRepository.save(cuh);
									if (cuh.getId() != 0) {
										System.out.println("channelname:" + chanl.getChannelname() + "serviceid"
												+ c.getServiceid());
										if (channelRepository.updaterateServiceId(c.getServiceid(),
												c.getInramount()) > 0) {
											if (packagemasterRepository.getcountbyReferenceType(chanl.getChannelid(),
													pt.channeltype) > 0) {
												result = updatepackagemaster(chanl.getChannelid(), pt.channeltype,
														c.getInramount(), chanl.getChannelname());
												result = true;
											}

										}

									}

								}

							}

						}
					}

				}

			}

		} catch (Exception e) {
			System.out.println("Exception in save upload channellist:" + e.getMessage());
		}
		if (result) {
			return ResponseEntity.ok().body(new MessageResponse("Channel list Uploaded Successfully"));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Channel list already Uploaded"));
		}

	}

	public ResponseEntity<?> getAllsubscriptionDetails(String role) {
		Map<String, Object> map = new HashMap<>();
		try {
			List<PackageMasterDTO> baselist = new ArrayList<>();
			List<PackageMasterDTO> addonlist = new ArrayList<>();
			List<PackageMasterDTO> alacartelist = new ArrayList<>();
			boolean reception = role.equals(pt.reception);

			if (reception) {
				baselist = packagemasterRepository.getBaseSubscriptionDetailsReception();
				addonlist = packagemasterRepository.getAddonSubscriptionDetailsReception();
				alacartelist = packagemasterRepository.getAlacarteSubscriptionDetailsReception();
			} else {
				baselist = packagemasterRepository.getBaseSubscriptionDetails();
				addonlist = packagemasterRepository.getAddonSubscriptionDetails();
				alacartelist = packagemasterRepository.getAlacarteSubscriptionDetails();
			}
			map.put("baselist", baselist);
			map.put("addonlist", addonlist);
			map.put("alacartelist", alacartelist);
			// Check if any of the lists are non-empty
			if (baselist.isEmpty() && addonlist.isEmpty() && alacartelist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}

			// Return the response with status OK and the populated map
			return ResponseEntity.ok(map);

		} catch (Exception e) {
			System.out.println("Exception e" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new MessageResponse("An error occurred while fetching subscription details: " + e.getMessage()));
		}

	}

	public ResponseEntity<?> getallchannelist(String type, String role, String username) {

		boolean isoperator = role.equalsIgnoreCase(iss.operator);
		boolean issublco = role.equalsIgnoreCase(iss.sublco);
		if (isoperator || issublco) {
			Operator op = operatorRepository.getOperatorByUserid(username);
			int operatorid = op != null ? op.getOperatorid() : 0;
			String clist = c.getAvailableproductByCastypeOperatorId(operatorid, pt.channeltype);
			List<ChannelDTO> chlist = new ArrayList<>();

			if (type.equalsIgnoreCase(pt.fta)) {
				chlist = channelRepository.getAllOperatorFtachannels(clist);
			} else if (type.equalsIgnoreCase(pt.Pay)) {

				chlist = channelRepository.getAllOperatorPaychannels(clist);
			} else {
				chlist = channelRepository.getallChannelsForOperator(clist);
			}
			if (!chlist.isEmpty()) {
				return ResponseEntity.ok(chlist);
			}
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
		}

		List<ChannelDTO> chanlist = new ArrayList<>();
		if (type.equalsIgnoreCase(pt.all)) {
			chanlist = channelRepository.getallchannels();
		} else if (type.equals(pt.active)) {
			boolean typevalue = iss.true_isactive;
			chanlist = channelRepository.getallchannelbyActive(typevalue);
		} else {
			boolean typevalue = iss.false_isactive;
			chanlist = channelRepository.getallchannelbyActive(typevalue);
		}

		if (chanlist.size() > 0) {
			return new ResponseEntity<List<ChannelDTO>>(chanlist, HttpStatus.OK);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
		}
	}

	public ResponseEntity<?> getCasListforPackage() {
		Map<String, Object> map = new HashMap<>();
		try {
			Map<String, Object> castype_list = new HashMap<>();

			for (CasMaster cas : casmasterRepository.getallByIsactiveWithFCAS()) {
				castype_list.put(cas.getCasname(), cas.getId());
			}
			map.put("castype", castype_list);
			if (castype_list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(map);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new MessageResponse("An error occurred while fetching subscription details: " + e.getMessage()));
		}

	}

	public ResponseEntity<?> getBaseProductReferenceDetails(int castype) {
		Map<String, Object> map = new HashMap<>();

		try {
			List<PackageMasterDTO> content = new ArrayList<>();

			content = packagemasterRepository.getBaseProductReferenceDetails(castype);
			map.put("casname", getCasMasterByType(castype).getCasname());
			map.put("baselist", content);
			if (content.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(map);
		} catch (EntityNotFoundException e) {
			// Handle the case where no record is found
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new MessageResponse("CasMaster not found for castype: " + castype));
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new MessageResponse("An error occurred while fetching subscription details: " + e.getMessage()));
		}

	}

	public ResponseEntity<?> getAddonProductReferenceDetails(int castype) {
		Map<String, Object> map = new HashMap<>();

		try {
			List<PackageMasterDTO> content = new ArrayList<>();
			content = packagemasterRepository.getAddonProductReferenceDetails(castype);
			map.put("casname", getCasMasterByType(castype).getCasname());
			map.put("addonlist", content);
			if (content.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(map);
		} catch (EntityNotFoundException e) {
			// Handle the case where no record is found
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new MessageResponse("CasMaster not found for castype: " + castype));
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new MessageResponse("An error occurred while fetching subscription details: " + e.getMessage()));
		}

	}

	public ResponseEntity<?> getAlacarteProductReferenceDetails(int castype) {
		Map<String, Object> map = new HashMap<>();

		try {
			List<PackageMasterDTO> content = new ArrayList<>();
			content = packagemasterRepository.getAlacarteProductReferenceDetails(castype);
			map.put("casname", getCasMasterByType(castype).getCasname());
			map.put("alacartelist", content);
			if (content.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(map);
		} catch (EntityNotFoundException e) {
			// Handle the case where no record is found
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new MessageResponse("CasMaster not found for castype: " + castype));
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new MessageResponse("An error occurred while fetching subscription details: " + e.getMessage()));
		}

	}

	public CasMaster getCasMasterByType(int castype) {
		CasMaster casMaster = casmasterRepository.getByCasType(castype);

		if (casMaster == null) {
			// Handle the case where no record is found
			throw new EntityNotFoundException("No CasMaster found for castype: " + castype);
		}

		return casMaster;
	}

	public ResponseEntity<MessageResponse> saveReferenceDetails(List<PackageMasterDTO> baselist, int castype,
			int type) {
		// Initial result message
		String result = "";

		try {

			System.out.println("baselist:" + baselist.size() + "castype:" + castype + "type" + type);
			String refresult = "";
			String casresult = "";
			// Check if the list is not empty and castype is valid
			if (castype != 0 && !baselist.isEmpty()) {
				// Iterate through each PackageMasterDTO in the list
				for (PackageMasterDTO s : baselist) {
					int casProductId = s.getCasproductid();
					int referenceId = s.getOrderid();
					String productName = s.getProductname();
					double rate = s.getPackagerate();
					System.out.println("casproductid:" + s.getCasproductid() + "referenceid:" + s.getOrderid()
							+ "productname" + s.getProductname() + "rate:" + rate);
					// Get commission calculation
					CommissionCalculation cc = c.getcommissioncalculation(rate, type,
							lcogroupmasterReposiory.getOneGroupId(), referenceId);

					// Check if the product with given casProductId and type already exists
					int casRefCount = c.CheckCountByCastypeTypeAndCasproductId(castype, casProductId, type);
					System.out.println("casrefcount:" + casRefCount);
					if (casRefCount == 0) {
						// Fetch package details based on referenceId and type
						PackageMaster pa = packagemasterRepository.getbyReferenceCasAndType(referenceId, castype, type);

						if (pa != null) {

//							if (castype != pt.rcastype) {
							// Create and save package master update history
							PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(pa.getProductname(),
									productName, pa.getReferenceid(), referenceId, pa.getRate().doubleValue(), rate,
									pa.getCastype(), castype, pa.getType(), type, pa.isIsdefault_package(),
									pa.isIsdefault_package(), Dateformat.getcurrentdatetime(), pa.getId(),
									pa.getCasproductid(), casProductId, pa.getTax(), cc.getTax_amount(),
									pa.getLcocommission(), cc.getCommission_amount());

							packagemasterupdatehistoryRepository.save(pmuh);

							System.out.println("taxamount:" + cc.getTax_amount() + "commissionamount:"
									+ cc.getCommission_amount() + "msoamount" + cc.getMso_amount() + "customeramont"
									+ cc.getCustomer_amount());
							// Update package master if the history was saved successfully
							if (packagemasterRepository.updateCasProduct_Rate(rate, casProductId, productName,
									cc.getTax_amount(), cc.getCommission_amount(), cc.getCustomer_amount(),
									cc.getMso_amount(), referenceId, castype, type) > 0) {
								result = "Product Details Updated Successfully";
							} else {
								casresult += casProductId + ",";
								result = "Failed to update product details " + casresult;
							}

//							} 

//							else {
//
//								// Create and save package master update history
//								PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(pa.getProductname(),
//										productName, pa.getReferenceid(), casProductId, pa.getRate().doubleValue(),
//										rate, pa.getCastype(), castype, pa.getType(), type, pa.isIsdefault_package(),
//										pa.isIsdefault_package(), Dateformat.getcurrentdatetime(), pa.getId(),
//										pa.getCasproductid(), casProductId, pa.getTax(), cc.getTax_amount(),
//										pa.getLcocommission(), cc.getCommission_amount());
//
//								packagemasterupdatehistoryRepository.save(pmuh);
//
//								System.out.println("taxamount:" + cc.getTax_amount() + "commissionamount:"
//										+ cc.getCommission_amount() + "msoamount" + cc.getMso_amount() + "customeramont"
//										+ cc.getCustomer_amount());
//								// Update package master if the history was saved successfully
//								int comcasidupdate = type == pt.basetype || type == pt.addontype ? casProductId
//										: referenceId;
//								if (packagemasterRepository.updateCasProductRate(rate, casProductId, productName,
//										cc.getTax_amount(), cc.getCommission_amount(), cc.getCustomer_amount(),
//										cc.getMso_amount(), referenceId, castype, type, comcasidupdate) > 0) {
//									System.out.println("referenceid:" + pa.getReferenceid());
//									if (type == pt.basetype) {
//										packageRepository.updateOrderid(casProductId, pa.getReferenceid());
//									} else if (type == pt.addontype) {
//										addonpackrespository.updateAddonOrderId(casProductId, pa.getReferenceid());
//									} else {
//										channelRepository.updateChannelProductid(casProductId, pa.getReferenceid());
//									}
//
//									result = "Product Details Updated Successfully";
//								} else {
//									casresult += casProductId + ",";
//									result = "Failed to update product details " + casresult;
//								}
//
//							}

						} else {
							refresult += referenceId + ",";
							result = "PackageMaster not found for referenceId: " + refresult;
						}

					} else {
//						PackageMaster pack = packagemasterRepository.getbyReferenceCasTypeAndCasproductid(referenceId,castype,type,casProductId);

						Integer pack = 0;
						if (castype == pt.icastype) {
							pack = packagemasterRepository.getbyReferenceCasTypeAndCasproductid(referenceId, castype,
									type, casProductId);
						} else {
							pack = packagemasterRepository.getbyReferenceCasAndCasproductid(referenceId, castype,
									casProductId);
						}

						String packname = pack != null && pack > 0 ? String.valueOf(casProductId) : "NO";
						casresult += packname + ",";
						result = pack != null && pack > 0 ? "Cas product Id already Exists: " + casresult
								: "Product Details Updated Successfully";

					}
				}

			} else {
				// Invalid input
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			// Handle and log the exception
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while processing: " + e.getMessage()));
		}

		// Return response based on result
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> getProductTypeList() {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			Map<String, Object> map = new HashMap<>();

			map.put("Base Package", 1);
			map.put("Addon", 2);
			map.put("Ala-carte", 3);
			responsemap.put("producttype", map);

			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getProductListforOperator(int type) {
		Map<String, Object> responsemap = new HashMap<>();

		try {
			Map<String, Object> map = new HashMap<>();
			switch (type) {
			case 1: {

				for (PackageMasterDTO p : packageRepository.getBaseListByType(type)) {
					String key = p.getProductname() + "(" + p.getOrderid() + ")";
					map.put(key, p.getPackageid());
				}
				responsemap.put("referenceid", map);
				break;
			}
			case 2: {
				for (PackageMasterDTO p : addonpackrespository.getAddonListByType()) {
					String key = p.getProductname() + "(" + p.getOrderid() + ")";
					map.put(key, p.getPackageid());
				}
				responsemap.put("referenceid", map);
				break;
			}
			case 3: {

				for (PackageMasterDTO p : channelRepository.getAlacarteList()) {
					String key = p.getProductname() + "(" + p.getOrderid() + ")";
					map.put(key, p.getPackageid());
				}
				responsemap.put("referenceid", map);
				break;
			}
			default:
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Invalid type provided"));

			}
			if (responsemap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			} else {
				return ResponseEntity.ok(responsemap);
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getOperatorProductListByTypeAndProductid(int type, int productid) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			String operatorlist = "";
			Map<String, Object> map = new HashMap<>();
			List<Operator> availableoplist = new ArrayList<>();
			List<Operator> notavailableoplist = new ArrayList<>();

			switch (type) {
			case 1: {
				operatorlist = packageRepository.getOperatorListByProductid(productid);
				break;
			}
			case 2: {
				operatorlist = addonpackrespository.getOperatorListByProductid(productid);
				break;
			}
			case 3: {
				operatorlist = channelRepository.getOperatorListByProductid(productid);
				break;
			}
			default:
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Invalid type provided"));

			}

			if (operatorlist == null || operatorlist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

			}
			operatorlist = operatorlist.endsWith(",") ? operatorlist.substring(0, operatorlist.length() - 1)
					: operatorlist;
			operatorlist = operatorlist.startsWith(",") ? operatorlist.substring(1, operatorlist.length())
					: operatorlist;

			System.out.println("operatorlist:" + operatorlist);

			availableoplist = operatorRepository.getOperatorListByNotAvailableOperatorid(operatorlist);
			notavailableoplist = operatorRepository.getOperatorListByOperatorid(operatorlist);

			map.put("allocated", availableoplist);
			map.put("notallocated", notavailableoplist);
			responsemap.put("operatorlist", map);

			if (!responsemap.isEmpty()) {
				return ResponseEntity.ok(responsemap);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> addingOperatorListforProduct(int type, int productid, String oplist) {
		try {
			// Clean up the operator list string
			if (oplist.endsWith(",")) {
				oplist = oplist.substring(0, oplist.length() - 1);
			}
			// Initialize new operator list string
			String[] split = null;
			String newOpList = "";

			if (oplist.equals("")) {
				oplist = "0";
			} else {
				split = oplist.split(",");
				for (String s : split) {
					newOpList += s.trim() + ",";

				}
				newOpList = "," + newOpList;
			}

//			String newOpList = oplist.isEmpty() ? "0" : String.join(",", Arrays.stream(oplist.split(","))
//                    .map(String::trim)
//                    .filter(s -> !s.isEmpty()) // Avoid empty strings
//                    .toArray(String[]::new));

			int result = 0;
			System.out.println("newOplsit******" + newOpList);
			switch (type) {
			case 1: {
				result = packageRepository.updatePackageoplist(productid, newOpList);
				break;

			}
			case 2: {
				result = addonpackrespository.updateAddonpackageoplist(productid, newOpList);
				break;

			}
			case 3: {
				result = channelRepository.updateChannelOplist(productid, newOpList);
				break;

			}
			default:
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("No Operation Available for this type"));
			}
			if (result > 0) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Operator list Added Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Failed to Add Operator list"));
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getBasePackageByPackageId(int packageid) {
		Map<String, Object> map = new HashMap<>();
		try {
			if (packageid != 0) {
				Packages pm = packageRepository.getById(packageid);
				System.out.println("packageid:" + pm.getPackageid());
				LcoCommissionMaster lcm = lcocommissionmasterRepository.getLcoCommissionByProductIdProductTypeGroupId(
						pm.getOrderid(), pt.basetype, lcogroupmasterReposiory.getOneGroupId());
				if (lcm != null) {
					pm.setCustomeramount(lcm.getCommissionvalue());
					pm.setIspercentage(lcm.isIspercentage());
				}
				int count = smartcardpackageRepository.getCountByPacakgeid(packageid);
				if (pm != null) {
					map.put("Package", pm);
					map.put("count", count);
				}

				if (!map.isEmpty()) {
					return ResponseEntity.ok(map);
				} else {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAddonPackDetailsByAddonId(int packageid) {
		Map<String, Object> map = new HashMap<>();
		try {
			if (packageid != 0) {
				AddonPackage pm = addonpackrespository.getById(packageid);
				System.out.println("packageid:" + pm.getId());
				LcoCommissionMaster lcm = lcocommissionmasterRepository.getLcoCommissionByProductIdProductTypeGroupId(
						pm.getOrder_id(), pt.addontype, lcogroupmasterReposiory.getOneGroupId());
				if (lcm != null) {
					pm.setCustomeramount(lcm.getCommissionvalue());
					pm.setIspercentage(lcm.isIspercentage());
				}
				int count = addonpackagemstRepository.getAddonCountById(packageid);

				if (pm != null) {
					map.put("Package", pm);
					map.put("count", count);
				}

				if (!map.isEmpty()) {
					return ResponseEntity.ok(map);
				} else {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getServiceList() {
		Map<String, Integer> responsemap = new HashMap<>();
		try {
			responsemap = c.getServicelist();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		return ResponseEntity.ok(responsemap);
	}

	public String removecommonchannels1(String list1, String list2) {
		String channels = "";
		try {
			System.out.println("List 1: " + list1 + ", List 2: " + list2);

			// Convert input strings to sets
			Set<String> set1 = new HashSet<>(Arrays.asList(list1.split(",")));
			Set<String> set2 = new HashSet<>(Arrays.asList(list2.split(",")));
			System.out.println("Initial sets -> Set1: " + set1 + ", Set2: " + set2);

			// Create a combined set of both lists
			Set<String> combinedSet = new HashSet<>(set1);
			combinedSet.addAll(set2);

			// Find the common channels
			Set<String> commonChannels = new HashSet<>(set1);
			commonChannels.retainAll(set2); // Intersection of both sets
			System.out.println("Common channels: " + commonChannels);

			// Remove the common channels from the combined set
			combinedSet.removeAll(commonChannels);
			System.out.println("Channels after removing common: " + combinedSet);

			// Convert to comma-separated string
			channels = String.join(",", combinedSet);

			// If no channels remain, return "0"
			if (channels.isEmpty()) {
				channels = "0";
			}

			System.out.println("Final channels: " + channels);
		} catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
		}
		return channels;
	}

}
