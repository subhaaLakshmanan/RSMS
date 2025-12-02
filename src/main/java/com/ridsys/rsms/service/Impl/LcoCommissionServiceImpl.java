package com.ridsys.rsms.service.Impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.ridsys.rsms.DTO.LcoCommissionDTO;
import com.ridsys.rsms.DTO.LcoGroupDTO;
import com.ridsys.rsms.DTO.LcoMembershipFUPDTO;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AddonPackage;
import com.ridsys.rsms.models.DiscountMst;
import com.ridsys.rsms.models.DistributorCommission;
import com.ridsys.rsms.models.DistributorCommissionUpdateHistory;
import com.ridsys.rsms.models.LcoCommissionMaster;
import com.ridsys.rsms.models.LcoGroupMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.models.operatorMembershipFUP;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.DiscountMstRepository;
import com.ridsys.rsms.repository.DistributorCommissionRepository;
import com.ridsys.rsms.repository.DistributorCommissionUpdateHistoryRepository;
import com.ridsys.rsms.repository.LcoCommissionMasterRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.TaxMasterRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.repository.operatorMembershipFUPRepository;
import com.ridsys.rsms.request.UpdateLcoMembershipRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.LcoCommissionService;
import com.ridsys.rsms.service.ProductTypeService;

@Service
public class LcoCommissionServiceImpl implements LcoCommissionService {

	@Autowired
	private LcoGroupMasterRepository lcogroupmasterRepository;
	@Autowired
	private LcoCommissionMasterRepository lcocommissionmasterRepository;
	@Autowired
	private PackagesRepository packageRepository;
	@Autowired
	private addonpackageRepository addonpackageRepository;
	@Autowired
	private ChannelRepository channelRepository;
	@Autowired
	private TaxMasterRepository taxmasterRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private IsactiveService is;
	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private CommonClass c;
	@Autowired
	private operatorMembershipFUPRepository operatormembershipFUPRepository;

	@Autowired
	private DistributorCommissionRepository disCommRepository;

	@Autowired
	private DistributorCommissionUpdateHistoryRepository disCommUpdateHisRepository;

	@Autowired
	private DiscountMstRepository dismstRepository;

	@Override
	public ResponseEntity<?> getLcogroupmasterList() {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			// Retrieve all LcoGroupMaster entities
			for (LcoGroupMaster l : lcogroupmasterRepository.getAllLcoGroupMasterList()) {
				responseMap.put(l.getGroup_name() + "(" + l.getId() + ")", l.getId());
			}

			// Return the map with status OK if not empty
			if (!responseMap.isEmpty()) {
				return ResponseEntity.ok(responseMap);
			} else {
				// Return NO_CONTENT if the map is empty
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getLcocommissionListByLcoGroupid(int lcogroupid) {
		List<LcoCommissionMaster> list = new ArrayList<>();
		try {
			// retrieve the lco commission list
			list = lcocommissionmasterRepository.getlcoCommissionlistBylcogroupId(lcogroupid);

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

		// return the list with status ok if not empty
		if (list.size() > 0) {
			return ResponseEntity.ok(list);
		} else {
			// return no content when list is empty
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
		}
	}

	@Override
	public ResponseEntity<?> getlcoCommissionDetailsById(int id) {
		LcoCommissionMaster lcm = new LcoCommissionMaster();
		try {
			// check id not equal to zero
			if (id != 0) {
				// fetch lco commission details
				lcm = lcocommissionmasterRepository.getLcoCommissionDetailsById(id);

			} else {
				// return error message
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		// return the result based on lcm result
		if (lcm != null) {
			return ResponseEntity.ok(lcm);
		} else {
			// return error message
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Given id is invalid"));
		}

	}

	@Override
	public ResponseEntity<?> updateLcoCommission(int id, boolean istax, boolean ispercentage, double commission,
			double oldrate) {
		boolean result = false;
		try {
			System.out.println("id:" + id + "istax:" + istax + "commission" + commission + "ispercentage:"
					+ ispercentage + "oldrate:" + oldrate);
			// Validate inputs
			if (id <= 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Invalid input: ID and commission must be greater than 0."));
			}

			// Fetch LcoCommissionMaster details
			LcoCommissionMaster lcm = lcocommissionmasterRepository.getLcoCommissionDetailsById(id);
			if (lcm == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new MessageResponse("LcoCommissionMaster not found."));
			}

			// Determine the rate based on product type
			double rate = getProductRate(lcm.getProducttype(), lcm.getProductid());

			// Calculate tax and commission
			double tax = taxmasterRepository.gettaxpercentage();
			double taxAmount = tax * rate;
			double productRate = istax ? rate + taxAmount : oldrate;
			double lcoCommission = ispercentage ? ((rate + taxAmount) * (commission / 100)) : commission;

			// Check commission validity
			if (lcoCommission <= productRate) {

				System.out.println("testing:+productRate:" + productRate);

				// Update LcoCommissionMaster
				if (lcocommissionmasterRepository.updateLcoCommissionValue(commission, ispercentage, id) <= 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Failed to update Lco commission."));
				} else {
					result = true;
				}

				// Update PackageMaster if necessary
				if (lcm.getLcogroupid() == pt.notinmembership) { // 1 is not a membership
					System.out.println("productid:" + lcm.getProductid() + "type:" + lcm.getProducttype());

//				
					PackageMaster pmd = packagemasterRepository.getbyReferenceCasAndType(lcm.getProductid(),
							pt.rcastype, lcm.getProducttype());// default fetching rcastype
//				for (PackageMaster pmd : packagemasterRepository.findallbyReferenceIdAndType(lcm.getProductid(),
//						lcm.getProducttype())) {

					if (pmd != null && pmd.getId() > 0) {
						double customerAmount = rate + taxAmount;
						double msoAmount = customerAmount - lcoCommission;
						System.out.println("msoamount:" + msoAmount);
						if (packagemasterRepository.updatePackageRate(rate, pmd.getCasproductid(),
								pmd.getProductname(), taxAmount, lcoCommission, customerAmount, msoAmount,
								pmd.getReferenceid(), lcm.getProducttype()) > 0) {
							System.out.println("referenceid" + pmd.getReferenceid() + "rate:" + rate + "casproductid"
									+ pmd.getCasproductid());
							result = true;

							// update discount

							System.out.println("packageid:" + lcm.getProductid());

							PackageMaster pm = packagemasterRepository.getbyReferenceCasAndType(lcm.getProductid(), 1,
									1);
							Packages pk = packageRepository.getByOrderid(pm.getReferenceid());
							System.out.println("pm:" + pm);
							List<Map<String, Object>> dm = dismstRepository
									.getAllDiscountListByPackid(pk.getPackageid());
							if (!dm.isEmpty()) {
								for (Map<String, Object> map : dm) {

									DiscountMst dd = dismstRepository
											.getDiscountById(Integer.parseInt(map.get("id").toString()));
									int dopid = dd.getOperatorId();
									int lcogroupid=operatorRepository.getlcogroupid(dopid);
									System.out.println("lcogroupid:"+lcogroupid);
									Packages ppk = packageRepository
											.getById(Integer.parseInt(map.get("package_id").toString()));
									PackageMaster ppm = packagemasterRepository
											.getbyReferenceCasAndType(ppk.getOrderid(), pt.rcastype, pt.basetype);
									System.out.println("ppm:" + ppm);
									double customeramount = ppm != null ? ppm.getCustomeramount().doubleValue() : 0;
									System.out.println("customeramount:" + customeramount);

									LcoCommissionMaster lm = lcocommissionmasterRepository
											.getLcoCommissionByProductIdProductTypeGroupIdIsDis(ppm.getReferenceid(),
													pt.basetype, lcogroupid, is.false_isactive);// isdistributor

									double commissionvalue = lm != null ? lm.getCommissionvalue() : 0;
									double msoamount = customerAmount - commissionvalue;

									System.out.println("msoamount:" + msoamount);
									System.out.println("customeramount:" + customerAmount + "msoamount:" + msoAmount);
									double dcommission = Double.parseDouble(map.get("commission").toString());
									double dislcocommission = 0;
									double discount = 0;
									double newcusamount = (customerAmount - commissionvalue) + dcommission;
									discount = customerAmount - newcusamount;
									System.out.println("lcodiscount:" + discount);
									System.out.println("discount:" + discount);
									boolean isdistributor = operatorRepository.checkIsDistributor(dopid) > 0;
									if (isdistributor) {
										lm = lcocommissionmasterRepository
												.getLcoCommissionByProductIdProductTypeGroupIdIsDis(
														ppm.getReferenceid(), pt.basetype, lcogroupid,
														is.true_isactive);// isdistributor
										boolean isDistributorUnderLco = operatorRepository
												.checkIsDistributorUnderLco(dopid) > 0;
										if (isDistributorUnderLco) {
											int distributorId = operatorRepository.getDistributorId(dopid);
											boolean isChecked = disCommRepository.checkIsUsed(dopid, distributorId,
													dd.getPackageId()) > 0;

											if (isChecked) {
												dislcocommission = disCommRepository.getDistributorCommission(dopid,
														distributorId, dd.getPackageId());
											}

										}
										System.out.println("dislcocommission:" + dislcocommission + "lmcommission:"
												+ lm.getCommissionvalue() + "msoamount:" + ppm.getMsoamount());
										double comm_value = lm != null ? lm.getCommissionvalue() : 0;
										System.out.println("comm" + comm_value);
										msoamount = msoAmount + comm_value + dislcocommission;
										System.out.println("distrimsoamount:" + msoamount);
										discount = customerAmount - (msoamount + dcommission);
										System.out.println("distributordiscount:" + discount);
									}

									System.out.println(
											"commissionvalue:" + commissionvalue + "dcommission:" + dcommission);
//									double finalmsoamount = msoamount + commissionvalue+dislcocommission;
									System.out.println("fianlsmoamount:" + msoamount + "comission" + dcommission);

									System.out.println("discount:" + discount);
									dd.setDiscountValue(discount);
									dd.setUpdatedDate(Dateformat.getcurrentdatetime());
									dismstRepository.save(dd);

								}
							}

						}
					}

//				}

				}
			} else {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Lco Commission Updation Failed" + lcoCommission));
			}

//			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//					.body(new MessageResponse("Failed to update package master,product details not available"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (result) {
			return ResponseEntity.ok(new MessageResponse("Lco commission updated successfully."));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Lco commission Updation Failed"));
		}
	}

	@Override
	public ResponseEntity<?> getproductMembershipList(int producttype, int lcogroupid) {
		List<LcoCommissionDTO> list = new ArrayList<>();
		try {
			if (producttype == 0 || lcogroupid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			list = getProductlist(producttype, lcogroupid);
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	private List<LcoCommissionDTO> getProductlist(int producttype, int lcogroupid) {
		if (producttype == pt.basetype) {
			return lcocommissionmasterRepository.getBaseProductMembsershipDetailsByProductTypeAndLcogroupId(producttype,
					lcogroupid);
		} else if (producttype == pt.addontype) {
			return lcocommissionmasterRepository
					.getAddonProductMembsershipDetailsByProductTypeAndLcogroupId(producttype, lcogroupid);
		} else {
			return lcocommissionmasterRepository
					.getAlacartProductMembershipDetailsByProductTypeAndLcogroupId(producttype, lcogroupid);
		}
	}

	@Override
	public ResponseEntity<?> addProductMembsership(int producttype, int lcogroupid, List<LcoCommissionDTO> id,
			String role) {
		boolean result = false;
		Logger logger = LoggerFactory.getLogger(getClass());

		try {
			// Validate inputs
			if (producttype == 0 || lcogroupid == 0 || id == null || id.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			// Process each commission record
			for (LcoCommissionDTO commission : id) {
				commission.setLcogroupid(lcogroupid);

				double rate = getProductRate(commission.getProducttype(), commission.getProductid());
				double lcoCommission = commission.isIspercentage() ? rate * (commission.getCommission() / 100)
						: commission.getCommission();
				System.out.println("testing******1");

				if (commission.getRate() > 0 && lcoCommission < commission.getRate()) {

					int count = lcocommissionmasterRepository.getCountByProductIdProductTypeLcogroupid(
							commission.getProductid(), producttype, lcogroupid);
					if (count == 0) {

						LcoCommissionMaster lcm = new LcoCommissionMaster(commission.getProductid(),
								commission.getCommission(), is.initial_double_value, is.true_isactive,
								Dateformat.getcurrentdatetime(), role, commission.getProducttype(),
								commission.getProductname(), commission.isIspercentage(), lcogroupid);
						lcocommissionmasterRepository.save(lcm);

						// Assuming lcm is valid and created successfully
						if (lcm != null) {
							System.out.println("testing******2");
							System.out.println("producttype:" + commission.getProducttype() + "casproductid"
									+ commission.getProductid());
							// Update package master
							PackageMaster pm = packagemasterRepository.getbyReferenceCasAndType(
									commission.getProductid(), pt.rcastype, commission.getProducttype());

							System.out.println("lcogroupid" + lcogroupid + "id" + commission.getLcogroupid());
							if (pm.getId() > 0 && commission.getLcogroupid() == pt.notinmembership) {
								System.out.println("testing******3");
								double tax = taxmasterRepository.gettaxpercentage();
								double taxAmount = tax * rate;
								double commissionAmount = lcoCommission;
								double customerAmount = rate + taxAmount;
								double msoAmount = customerAmount - commissionAmount;

								if (packagemasterRepository.updateCasProduct(taxAmount, commissionAmount,
										customerAmount, msoAmount, pm.getReferenceid(),
										commission.getProducttype()) > 0) {
									System.out.println("testing******4");
									System.out.println("updateresult" + rate);
									result = true;
								}
							} else {
								result = true;

							}
						}
					} else {
//						logger.warn("Lco Commission creation failed for product ID: {}", commission.getProductid());
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Lco Commission creation failed"));
					}
				} else {
//					logger.warn("Commission value exceeds or equals product rate for product ID: {}",
//							commission.getProductid());
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
							new MessageResponse("Commission value less than product rate:" + commission.getRate()));
				}
			}
		} catch (Exception e) {
//			logger.error("An error occurred while adding product membership: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}

		if (result) {
			return ResponseEntity.status(HttpStatus.OK)
					.body(new MessageResponse("Lco Commission updated successfully."));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Lco Commission creation failed."));
		}
	}

	private double getProductRate(int producttype, int productid) {
		if (producttype == pt.basetype) {
			Packages p = packageRepository.getByOrderid(productid);
			return p != null ? p.getPackagerate() : 0.00;
		} else if (producttype == pt.addontype) {
			AddonPackage ad = addonpackageRepository.getAddonpackageByOrderId(productid);
			return ad != null ? ad.getAddon_package_rate() : 0.00;
		} else {
			channel c = channelRepository.getChannelBychannelId(productid);
			return c != null ? c.getInramount() : 0.00;
		}

	}

	@Override
	public ResponseEntity<?> getLcoGroupdetails() {
		List<LcoGroupDTO> list = new ArrayList<>();
		try {
			// getting lco group list
			list = lcogroupmasterRepository.getLcoGroupList();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
		// check list size show response message
		if (list.size() > 0) {
			return ResponseEntity.ok(list);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
		}
	}

	@Override
	public ResponseEntity<?> createLcoGroup(String groupname) {
		try {
			if (groupname == null || groupname.trim().isEmpty() || groupname.equals("null")) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter group name"));
			}

			if (lcogroupmasterRepository.getCountByGroupName(groupname) > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Group name already exists"));
			}

			// Assuming true_isactive should be replaced with a boolean value
			LcoGroupMaster lcm = new LcoGroupMaster(groupname, is.true_isactive, Dateformat.getcurrentdatetime());
			LcoGroupMaster savedLcm = lcogroupmasterRepository.save(lcm);

			if (savedLcm != null) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Group name created successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Group name creation failed"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getMembershipCountForReport() {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			List<LcoGroupDTO> list = lcogroupmasterRepository.getMembershipCount();

			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}

			// Populate the response map
			for (LcoGroupDTO l : list) {
				responseMap.put(l.getGroupName(), l.getCount());
			}

			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getOperatorListByLcoGroupId(int lcogroupid) {
		List<OperatorDTO> list = new ArrayList<>();
		try {
			if (lcogroupid != 0) {

				list = c.getOperatorListByLcogroupId(lcogroupid);
				System.out.println("size:" + list.size());
				System.out.println("test:************");

				if (list.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}

				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}

	}

	@Override
	// getting group master list given group id not in list
	public ResponseEntity<?> getLcogroupmasterListNotInLcogroupId(int lcogroupid) {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			// Retrieve all LcoGroupMaster entities
			for (LcoGroupMaster l : lcogroupmasterRepository.getAllLcoGroupMasterListNotinLcogroupid(lcogroupid)) {
				responseMap.put(l.getGroup_name() + "(" + l.getId() + ")", l.getId());
			}

			// Return the map with status OK if not empty
			if (!responseMap.isEmpty()) {
				return ResponseEntity.ok(responseMap);
			} else {
				// Return NO_CONTENT if the map is empty
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
		} catch (Exception e) {
			// Log the exception (logging is not shown in this snippet)
			// For example: logger.error("Error fetching LcoGroupMaster list", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateLcoMembership(UpdateLcoMembershipRequest updatelcoreq) {
		try {
			// Validate inputs
			if (updatelcoreq.getLcogroupid() == 0 || updatelcoreq.getLcomembershiplist() == null
					|| updatelcoreq.getLcomembershiplist().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			if (c.change_group(updatelcoreq.getLcomembershiplist(), updatelcoreq.getLcogroupid())) {

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Lco Membership changed successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Lco Membership changes Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getOperatorMembershipFUPList() {
		List<LcoMembershipFUPDTO> list = new ArrayList<>();
		try {
			list = operatormembershipFUPRepository.getlcoMembershipFUPList();

			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.ok(list);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createLcoMembershipFUP(int operatorid, int usedcount, int sharecount) {
		try {
			if (operatorid == 0 || usedcount == 0 || sharecount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			operatorMembershipFUP opm = new operatorMembershipFUP(operatorid, usedcount, sharecount,
					Dateformat.getcurrentdatetime());

			operatormembershipFUPRepository.save(opm);

			System.out.println("savedMem" + opm);
			if (opm != null) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Lco Membership FUP created successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Lco Membership FUP creation failed"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getLcoMembershipFUPDetails(int id) {
		operatorMembershipFUP opm = new operatorMembershipFUP();
		try {
			if (id != 0) {
				opm = operatormembershipFUPRepository.getLcoMembershipFUPById(id);

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
		if (opm != null) {
			return ResponseEntity.ok(opm);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Given lco membership FUP not available"));
		}
	}

	@Override
	public ResponseEntity<?> updateLcoMembershipFUPDetails(int id, int sharecount, int lcogroupid) {
		try {
			if (id == 0 || sharecount == 0 || lcogroupid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			operatorMembershipFUP opm = operatormembershipFUPRepository.getLcoMembershipFUPById(id);

			if (opm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given operator Membership FUP not available"));
			}
			// update the data
			int updateresult = operatormembershipFUPRepository.updateSharecount(sharecount, opm.getOperatorid());
			int operatorresult = operatorRepository.updateLcogroupId(opm.getOperatorid(), lcogroupid);
			// based on result put response
			if (updateresult > 0 && operatorresult > 0) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Given operator Membership FUP details updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given operator Membership FUP details updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getDistributorCommissionListByLcoGroupId(int lcogroupid) {
		List<LcoCommissionMaster> list = new ArrayList<>();
		try {

			if (lcogroupid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select lcogroupid"));
			}
			// retrieve the lco commission list
			list = lcocommissionmasterRepository.getDistributorCommissionlistBylcogroupId(lcogroupid);

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

		// return the list with status ok if not empty
		if (!list.isEmpty()) {
			return ResponseEntity.ok(list);
		} else {
			// return no content when list is empty
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
		}
	}

	@Override
	public ResponseEntity<?> updateDistributorCommission(int id, double msoamount) {
		try {
			if (id <= 0 || msoamount <= 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			LcoCommissionMaster lcm = lcocommissionmasterRepository.getLcoCommissionDetailsById(id);
			if (lcm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given Distributor commission is not available"));
			}
			double msoamt = packagemasterRepository.getMsoAmountByProductIdTypeAndCastype(lcm.getProductid(),
					lcm.getProducttype(), pt.rcastype);// default fetching rcas

			double customeramount = packagemasterRepository
					.getCustomeramountByProductIdTypeAndCastype(lcm.getProductid(), lcm.getProducttype(), pt.rcastype);// default
																														// fetching
																														// rcas
			System.out.println("msoamt:" + msoamt + "msoamount:" + msoamount);
			double lco_commission = msoamount - msoamt;

			if (msoamt <= msoamount && customeramount > msoamount) {

				if (lcocommissionmasterRepository.updateLcoCommissionValue(lco_commission, lcm.isIspercentage(),
						id) > 0) {

					// update discount

					System.out.println("packageid:" + lcm.getProductid());
					PackageMaster pm = packagemasterRepository.getbyReferenceCasAndType(lcm.getProductid(), 1, 1);
					Packages pk = packageRepository.getByOrderid(pm.getReferenceid());
					System.out.println("pm:" + pm);
					List<Map<String, Object>> dm = dismstRepository.getAllDiscountListByPackid(pk.getPackageid());
					if (!dm.isEmpty()) {
						for (Map<String, Object> map : dm) {
							int opid = Integer.parseInt(map.get("operator_id").toString());
							int dpackid = Integer.parseInt(map.get("package_id").toString());
							double dislcocommission = 0;
							boolean isdistributor = operatorRepository.checkIsDistributor(opid) > 0;
							if (isdistributor) {
								boolean isDistributorUnderLco = operatorRepository.checkIsDistributorUnderLco(opid) > 0;
								if (isDistributorUnderLco) {
									int distributorId = operatorRepository.getDistributorId(opid);
									boolean isChecked = disCommRepository.checkIsUsed(opid, distributorId, dpackid) > 0;

									if (isChecked) {
										dislcocommission = disCommRepository.getDistributorCommission(opid,
												distributorId, dpackid);
									}

								}

								double commission = Double.parseDouble(map.get("commission").toString());
								int did = Integer.parseInt(map.get("id").toString());

								double newcusamt = msoamount + commission + dislcocommission;
								double newdis = customeramount - newcusamt;// old customer amount - new customer
																			// amount
								System.out.println("newcusamount:" + newcusamt + "commission:" + commission
										+ "oldcusamount:" + customeramount + "newdis:" + newdis);
								DiscountMst d = dismstRepository.getDiscountById(did);
								d.setDiscountValue(newdis);
								d.setUpdatedDate(Dateformat.getcurrentdatetime());
								dismstRepository.save(d);

							}

						}
					}

					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Distributor commission Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Distributor commission Updation Failed"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
						new MessageResponse("Distributor commission Updation Failed Due to MSO amount Rs." + msoamt));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getDistributroProductMembershipList(int producttype, int lcogroupid) {
		List<LcoCommissionDTO> list = new ArrayList<>();
		try {
			if (producttype == 0 || lcogroupid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your product type and Membership type"));
			}

			list = getDistributorProductlist(producttype, lcogroupid);
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	private List<LcoCommissionDTO> getDistributorProductlist(int producttype, int lcogroupid) {
		if (producttype == pt.basetype) {
			return lcocommissionmasterRepository
					.getDistributorBaseProductMembsershipDetailsByProductTypeAndLcogroupId(producttype, lcogroupid);
		} else if (producttype == pt.addontype) {
			return lcocommissionmasterRepository
					.getDistributorAddonProductMembsershipDetailsByProductTypeAndLcogroupId(producttype, lcogroupid);
		} else {
			return lcocommissionmasterRepository
					.getDistributorAlacartProductMembershipDetailsByProductTypeAndLcogroupId(producttype, lcogroupid);
		}
	}

	@Override
	public ResponseEntity<?> addDistributorProductMembership(int producttype, int lcogroupid, List<LcoCommissionDTO> id,
			String role) {
		boolean result = false;

		try {
			// Validate inputs
			if (producttype == 0 || lcogroupid == 0 || id == null || id.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			for (LcoCommissionDTO s : id) {
				double lco_commission = 0;

				Double msoamt = packagemasterRepository.getMsoAmountByProductIdTypeAndCastype(s.getProductid(),
						s.getProducttype(), lcogroupid);
				msoamt = msoamt != null ? msoamt : 0.00;
				lco_commission = s.getMsoamount() - msoamt;
				if (msoamt <= s.getMsoamount() && s.getCustomeramount() >= s.getMsoamount()) {

					Integer count = lcocommissionmasterRepository.getCountByProductIdProductType(s.getProductid(),
							producttype, lcogroupid);// check if product is already available in lco commission master
					if (count == 0 && count != null) {
						LcoCommissionMaster lcm = new LcoCommissionMaster(s.getProductid(), lco_commission,
								is.true_isactive, Dateformat.getCurrentDatetime(), s.getProducttype(),
								s.getProductname(), lcogroupid, is.true_isactive);
						lcocommissionmasterRepository.save(lcm);
						result = is.true_isactive;
					}
				} else {
					result = is.false_isactive;
				}

			}

			if (result) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Distributor Product Details Added Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("It must less than Customer Amount and Greater than Mso Amount"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> GetDistributorGroupDetails() {
		List<Operator> list = new ArrayList<>();
		try {
			list = operatorRepository.getAllDistributorList();
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(list);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> GetDistributorListNotInDistributor() {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			responseMap = c.getDistributorlistNotinOpid(is.initial_integer_value);// for 0 for initally loading all
																					// distributor
			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(responseMap);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createDistributorGroup(int distributorgroupid) {
		try {
			if (distributorgroupid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Distributor id is must"));
			}
			if (operatorRepository.UpdateDistributor(is.true_isactive, distributorgroupid) > 0) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Distributor Created Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Distributor Creation Failed"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAvailableAndNotAvailableDistributorList(int distributorid) {
		Map<String, Object> resMap = new HashMap<>();
		try {

			if (distributorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Distributor id is must"));
			}
			List<Operator> notavailablelist = c.getAllDistributorlistNotinOpid(distributorid);

			List<Operator> availablelist = c.getAvailableDistributorlistById(distributorid);
			resMap.put("available", notavailablelist);
			resMap.put("added", availablelist);
			return ResponseEntity.ok(resMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateDistributor(int distributorid, String distributorlist) {
		try {
			if (distributorid == 0 || distributorlist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			System.out.println("distributorid:" + distributorid + "distributorlist" + distributorlist);
			if (operatorRepository.UpdateLcoList(distributorlist, distributorid) > 0) {
				int lcogroupid = operatorRepository.getLcoGroupIdByOperatorId(distributorid);
				System.out.println("lcogroupid:" + lcogroupid);
				operatorRepository.UpdateLcoGroupIdByOplistAndLcogroupId(lcogroupid, distributorlist);
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Distributor Updated Successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Distributor Updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getDistributorMembershipDetailsByLcogroupid(int lcogroupid) {
		List<OperatorDTO> list = new ArrayList<>();
		try {

			if (lcogroupid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select lcogroupid"));
			}
			list = operatorRepository.getDistributorMembershipListByLcogroupId(lcogroupid);
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(list);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> updateDistributorMembership(UpdateLcoMembershipRequest updatelcoreq) {
		try {
			// Validate inputs
			if (updatelcoreq.getLcogroupid() == 0 || updatelcoreq.getLcomembershiplist() == null
					|| updatelcoreq.getLcomembershiplist().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			if (c.changeDistributorMembership(updatelcoreq.getLcomembershiplist(), updatelcoreq.getLcogroupid())) {

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Distributor Membership changed successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Distributor Membership changes Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> removeDistributor(int distributorid, boolean isdistributor) {
		try {
			if (distributorid != 0) {
				Operator op = operatorRepository.getOperatorByOperatorId(distributorid);
				String oplist = op.getLcolist();
				oplist = oplist != null ? oplist : "0";
				oplist = oplist.endsWith(",") ? oplist.substring(0, oplist.length() - 1) : oplist;
				List<Integer> intoplist = Arrays.stream(oplist.split(",")).map(Integer::parseInt)
						.collect(Collectors.toList());
				op.setIsdistributor(is.false_isactive);
				op.setLcolist(String.valueOf(is.initial_integer_value));
				if (operatorRepository.save(op) != null) {

					if (operatorRepository.updateLcoMembership(intoplist) != null) {
						if (disCommRepository.UpdateDisCommission(distributorid) != null) {

							for (Map<String, Object> map : disCommUpdateHisRepository
									.getDisCommListByDisId(distributorid)) {

								DistributorCommissionUpdateHistory dcuh = new DistributorCommissionUpdateHistory(
										Double.parseDouble(map.get("newmsoamount").toString()),
										Double.parseDouble(map.get("oldmsoamount").toString()), 0.00,
										Double.parseDouble(map.get("oldcommission").toString()),
										Integer.parseInt(map.get("operatorid").toString()),
										Integer.parseInt(map.get("packageid").toString()), distributorid,
										Dateformat.getCurrentDatetime());
								disCommUpdateHisRepository.save(dcuh);
							}

						}
					}

				}
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Distributor Updated Successfully"));

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}
}
