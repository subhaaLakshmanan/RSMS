package com.ridsys.rsms.service.Impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AddonPackage;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.CommissionCalculation;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.PackageMasterUpdateHistory;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.LcoCommissionMasterRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackageMasterUpdateHistoryRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.TaxMasterRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.request.CasMasterCreateRequest;
import com.ridsys.rsms.request.CasMasterUpdateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.CasService;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

@Service
public class CasServiceImpl implements CasService {
	@Autowired
	private CasMasterRepository casmasterRepository;

	@Autowired
	private IsactiveService is;

	@Autowired
	private MasterRepository masterRepository;
	@Autowired
	private ProductTypeService pt;

	@Autowired
	private ChannelRepository chanRepository;
	@Autowired
	private PackagesRepository packRepository;
	@Autowired
	private addonpackageRepository addonRepository;

	@Autowired
	private LcoCommissionMasterRepository lcocommisionmasRepository;

	@Autowired
	private LcoGroupMasterRepository lcogroupRepository;

	@Autowired
	private TaxMasterRepository taxmasRepository;

	@Autowired
	private PackageMasterRepository packmasterRepository;

	@Autowired
	private IsactiveService iss;

	@Autowired
	private PackageMasterUpdateHistoryRepository packmasupdtRepository;

	@Autowired
	private CommonClass c;

	@Override
	public ResponseEntity<?> getallcaslist(String role) {

		try {
			boolean isReception = role.equals(pt.reception);
			boolean isInventory = role.equals(pt.inventory);

			List<CasMaster> list = new ArrayList<>();

			if (isReception || isInventory) {
				// Get all CAS records if the role is reception or inventory
				list = casmasterRepository.findallCAS();
			} else {
				// Get all active CAS records for other roles
				list = casmasterRepository.findallisactive();
			}

			// If the list is empty, return NO_CONTENT status
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No CAS records found");
			}

			return ResponseEntity.ok(list);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
//		return new ResponseEntity<List<CasMaster>>(casmasterRepository.findallisactive(), HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> getAllCasList() {
		List<CasMaster> list = new ArrayList<>();
		try {

			list = casmasterRepository.findAllCasMaster();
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
	public ResponseEntity<?> createCas(CasMasterCreateRequest cc) {
		try {
			if (allInputsValid(cc)) {
				Integer ucount = casmasterRepository.getCountByUsername(cc.getUname());
				Integer ccount = casmasterRepository.getCountByCasname(cc.getCasname());
				Integer idcount = casmasterRepository.getCountByCasId(cc.getId());

				if (ucount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Uname is already exists"));
				}
				if (ccount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Casname is already exists"));
				}
				if (idcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse(" Given cas is already exists"));

				}

				CasMaster ccm = new CasMaster(cc.getCasname(), cc.getUname(), cc.getPassword(), cc.getReferenceurl(),
						cc.getVendor(), cc.getAddress(), cc.getWebsite(), cc.getEmail(), cc.getContactno(),
						is.true_isactive, Dateformat.getcurrentdatetime(), cc.getId());
				casmasterRepository.save(ccm);

				System.out.println("password:" + cc.getPassword() + "casid:" + cc.getId());

				Master m = new Master(cc.getPassword(), Dateformat.getcurrentdatetime(), cc.getServerip(),
						String.valueOf(cc.getServerport()), is.groupid, is.duration, is.repeatfor, is.repeatfor,
						is.xmlpath, is.true_isactive, cc.getId(), cc.getSmartcardlength(), cc.getBoxidlength());
				masterRepository.save(m);

				int casid = casmasterRepository.getByCasType(cc.getId()).getId();
				// if new cas is created add data in package_master for every channel, packages,
				// and addon package

				// packages

				List<Packages> packlist = packRepository.getAllPackList();

				if (!packlist.isEmpty()) {
					for (Packages pkl : packlist) {

						int checkcount = packmasterRepository.getcountbyReferenceCasAndType(pkl.getOrderid(), casid,
								pt.addontype, pkl.getOrderid());

						if (checkcount == 0) {

							CommissionCalculation cm = c.getcommissioncalculation(pkl.getPackagerate(), pt.basetype,
									lcogroupRepository.getOneGroupId(), pkl.getOrderid());// Calculating commission
																							// value

							int casrefcount = 0;
							if (cc.getCasname().equals(iss.icasid)) {
								casrefcount = packmasterRepository.getcountbyProductCasAndType(pkl.getOrderid(),
										cc.getId(), pt.basetype);// checking icas product id
							} else {
								casrefcount = packmasterRepository.getcountbyProductCas(pkl.getOrderid(), cc.getId());
							}
							if (casrefcount == 0) {
								// insert into package master

								PackageMaster pm = new PackageMaster(pkl.getPackagename(), pkl.getOrderid(),
										BigDecimal.valueOf(pkl.getPackagerate()), iss.true_isactive,
										Dateformat.getCurrentDatetime(), cc.getId(), pt.basetype, pkl.getOrderid(),
										cm.getTax_amount(), cm.getCommission_amount(),
										BigDecimal.valueOf(cm.getCustomer_amount()),
										BigDecimal.valueOf(cm.getMso_amount()));
								packmasterRepository.save(pm);
								if (pm.getId() != 0) {

									// insert into package master update history
									PackageMaster pmo = packmasterRepository.getlastid();
									PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(iss.initial_value,
											pkl.getPackagename(), iss.initial_integer_value, pkl.getOrderid(),
											iss.initial_double_value, pkl.getPackagerate(), iss.initial_integer_value,
											cc.getId(), iss.initial_integer_value, pt.basetype, iss.false_isdefault,
											iss.false_isdefault, Dateformat.getCurrentDatetime(), pmo.getId(),
											iss.initial_integer_value, pkl.getOrderid(), iss.initial_double_value,
											cm.getTax_amount(), iss.initial_double_value, cm.getCommission_amount());
									packmasupdtRepository.save(pmuh);

								}

							}
						}
					}
				}

				// addon
				List<AddonPackage> addonlist = addonRepository.getAllAddonList();

				if (!addonlist.isEmpty()) {

					for (AddonPackage a : addonlist) {

						int checkcount = packmasterRepository.getcountbyReferenceCasAndType(a.getOrder_id(), casid,
								pt.addontype, a.getOrder_id());

						if (checkcount == 0) {
							CommissionCalculation ccal = c.getcommissioncalculation(a.getAddon_package_rate(),
									pt.addontype, lcogroupRepository.getOneGroupId(), a.getOrder_id());// Getting

							System.out.println(" mso amount  ---- " + ccal.getMso_amount());
							PackageMaster pm = new PackageMaster(a.getAddon_package_name(), a.getOrder_id(),
									BigDecimal.valueOf(a.getAddon_package_rate()), iss.true_isactive,
									Dateformat.getCurrentDatetime(), cc.getId(), pt.addontype, a.getOrder_id(),
									ccal.getTax_amount(), ccal.getCommission_amount(),
									BigDecimal.valueOf(ccal.getCustomer_amount()),
									BigDecimal.valueOf(ccal.getMso_amount()));

							packmasterRepository.save(pm);
							if (pm != null) {
								PackageMaster pmo = packmasterRepository.getlastid();
								// insert data into package master update history
								PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(iss.initial_value,
										a.getAddon_package_name(), iss.initial_integer_value, a.getOrder_id(),
										iss.initial_double_value, a.getAddon_package_rate(), iss.initial_integer_value,
										cc.getId(), iss.initial_integer_value, pt.addontype, iss.false_isdefault,
										iss.false_isdefault, Dateformat.getCurrentDatetime(), pmo.getId(),
										iss.initial_integer_value, a.getOrder_id(), iss.initial_double_value,
										ccal.getTax_amount(), iss.initial_double_value, ccal.getCommission_amount());

								packmasupdtRepository.save(pmuh);

							}

						}
					}

				}

				// channel

				List<channel> chanlist = chanRepository.getAllChannellist();

				if (!chanlist.isEmpty()) {

					for (channel chan : chanlist) {

						int checkcount = packmasterRepository.getcountbyReferenceCasAndType(chan.getChannelid(), casid,
								pt.channeltype, chan.getProduct_id());

						if (checkcount == 0) {

							double rate = chan.getInramount();
							double lco_commission = lcocommisionmasRepository.getcommissionvalue(pt.channeltype,
									chan.getChannelid(), lcogroupRepository.getOneGroupId()).getCommissionvalue();

							double tax = taxmasRepository.gettaxpercentage();
							double tax_amount = tax * rate;
							double commission_amount = lco_commission;
							double customer_amount = rate + tax_amount;
							double mso_amount = customer_amount - lco_commission;

							PackageMaster pkm = new PackageMaster(chan.getChannelname(), chan.getChannelid(),
									BigDecimal.valueOf(chan.getInramount()), iss.true_isactive,
									Dateformat.getCurrentDatetime(), casid, pt.channeltype, chan.getProduct_id(), tax,
									lco_commission, BigDecimal.valueOf(customer_amount),
									BigDecimal.valueOf(mso_amount));
							packmasterRepository.save(pkm);
							if (pkm.getId() != 0) {
								int packlastid = packmasterRepository.getlastid().getId();
								PackageMasterUpdateHistory pmuh = new PackageMasterUpdateHistory(iss.initial_value,
										chan.getChannelname(), iss.initial_integer_value, chan.getChannelid(),
										iss.initial_double_value, chan.getInramount(), iss.initial_integer_value, casid,
										iss.initial_integer_value, pt.channeltype, iss.false_isdefault,
										iss.false_isdefault, Dateformat.getCurrentDatetime(), packlastid,
										iss.initial_integer_value, chan.getProduct_id(), iss.initial_double_value, tax,
										iss.initial_double_value, commission_amount);
								packmasupdtRepository.save(pmuh);
								System.out.println("channelname:" + chan.getChannelname());

							}

						}

					}
				}

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Cas master Created Successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	private boolean allInputsValid(CasMasterCreateRequest cc) {
		return cc.getCasname() != null && cc.getUname() != null && cc.getPassword() != null && cc.getAddress() != null
				&& cc.getVendor() != null && cc.getReferenceurl() != null && cc.getWebsite() != null
				&& cc.getEmail() != null && cc.getContactno() != null && cc.getServerip() != null
				&& cc.getServerport() != null && cc.getSmartcardlength() != null && cc.getBoxidlength() != null
				&& cc.getPassword() != null && cc.getSmartcardlength() != 0 && cc.getBoxidlength() != 0
				&& cc.getId() != 0;
	}

	@Override
	public ResponseEntity<?> updateCas(CasMasterUpdateRequest cc) {
		try {

			if (allUpdateInputValid(cc)) {

				CasMaster cm = casmasterRepository.getByCasType(cc.getId());
				if (cm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given is cas not available"));
				}

				int ucount = casmasterRepository.getCountByUsernameAndId(cc.getUname(), cc.getId());
				if (ucount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Username is already exists"));
				}
				int ccount = casmasterRepository.getCountByCasnameAndId(cc.getCasname(), cc.getId());
				if (ccount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Casname is already exists"));
				}

				cm.setAddress(cc.getAddress());
				cm.setCasname(cc.getCasname());
				cm.setEmail(cc.getEmail());
				cm.setReferenceurl(cc.getReferenceurl());
				cm.setWebsite(cc.getWebsite());
				cm.setContactno(cc.getContactno());
				cm.setIsactive(cc.getIsactive());
				cm.setVendor(cc.getVendor());
				cm.setUsername(cc.getUname());
				cm.setPassword(cc.getPassword());
				cm.setUpdateddate(Dateformat.getCurrentDatetime());
				casmasterRepository.save(cm);

//				masterRepository.UpdateMaster(cc.getServerip(), String.valueOf(cc.getServerport()), cc.getBoxidlength(),
//						cc.getSmartcardlength(), cc.getId());

				c.updatemaster(cc.getServerip(), String.valueOf(cc.getServerport()), cc.getBoxidlength(),
						cc.getSmartcardlength(), cc.getId());
				
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Cas master Updated Successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	private boolean allUpdateInputValid(CasMasterUpdateRequest cc) {
		return cc.getCasname() != null && cc.getContactno() != null && cc.getAddress() != null && cc.getEmail() != null
				&& cc.getIsactive() != null && cc.getAddress() != null && cc.getBoxidlength() != null
				&& cc.getBoxidlength() != 0 && cc.getSmartcardlength() != null && cc.getSmartcardlength() != 0
				&& cc.getPassword() != null && cc.getUname() != null && cc.getReferenceurl() != null
				&& cc.getWebsite() != null && cc.getServerip() != null && cc.getServerport() != null
				&& cc.getVendor() != null && cc.getId() != 0;
	}

	@Override
	public ResponseEntity<?> activeORDeactiveCas(List<Integer> id, boolean type) {
		boolean result = is.false_isactive;
		try {
			if (id == null || id.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one cas"));
			}
			for (Integer c : id) {
				if (casmasterRepository.updateIsactive(c, type) > 0) {
					result = is.true_isactive;
				} else {
					result = is.false_isactive;
				}
			}
			if (result) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Casmaster Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Casmaster Updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

}
