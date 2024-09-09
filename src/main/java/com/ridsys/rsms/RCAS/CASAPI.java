package com.ridsys.rsms.RCAS;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.ABVCAS.GenerateStreams;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.ENSCURITY.GenerateStream1;
import com.ridsys.rsms.ENSCURITY.ResponceObject;
import com.ridsys.rsms.GOCAS.GenerateStreamGOCAS;
import com.ridsys.rsms.ICAS.GenerateStreamICAS;
import com.ridsys.rsms.ICAS.ICAS_API;
import com.ridsys.rsms.KVCAS.GenerateStreamKVCAS;
import com.ridsys.rsms.KVCAS.KVCAS_API;
import com.ridsys.rsms.TELECAS.GenerateStreamTCAS;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.operatorMembershipFUP;
import com.ridsys.rsms.repository.LcoCommissionMasterRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.operatorMembershipFUPRepository;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

import com.ridsys.rsms.service.Impl.PackageManage;

@Service
public class CASAPI {
	@Autowired
	private CommonClass c;
	
	@Autowired
	private SmartcardAllocationRepository smartcardallocationRepository;
	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private GenerateStream rc;
	@Autowired
	private GenerateStreamGOCAS gc;
	@Autowired
	private GenerateStream1 ec;
	@Autowired
	private GenerateStreams abv;
	@Autowired
	private GenerateStreamTCAS tc;
	@Autowired
	private KVCAS_API kv;
	@Autowired
	private ICAS_API ic;
	@Autowired
	private MasterRepository masterRepository;
	
	@Autowired
	private LcoGroupMasterRepository lcogroupmasterRepository;
	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private LcoCommissionMasterRepository lcocommissionmasterRepository;
	@Autowired
	private RechargeLogRepository rechargelogRepository;
	@Autowired
	private operatorMembershipFUPRepository operatormembershipfupRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;
	@Autowired
	private SubscribtionType subtype;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private IsactiveService is;
	@Autowired
	private  MsoMasterRepository msomasterRepository;
	@Autowired
	private PackageManage packobj;
	DecimalFormat df3 = new DecimalFormat(".###");
	String mso_id="";
	String pswd="";
	public CASAPI(CommonClass c,MsoMasterRepository msomasterRepository,PackageManage packobj) {
		this.c = c;
		this.msomasterRepository=msomasterRepository;
		this.packobj=packobj;
		MsoMaster m=msomasterRepository.getMsoMasterDetails();
		 mso_id=m.getMsoUserid();
		 pswd=m.getMsoMasterPassword();
	}

	

	public String FirsttimeActivation(List<SubscriptionActivation> reqobj) {
		String result="";
		try {
			double Olddue_amount = 0.0;
			double emi_amt = 0.0;
			
						
			for (SubscriptionActivation obj : reqobj) {

				String smartcard = obj.getSmartcard();
				int newPackageId = obj.getPackageid();

				double amount = c.getAmountCalculationByPlan(obj.getPlantype(), String.valueOf(obj.getPackageid()), obj.getPlan());
												
				
				int userAgent = c.getIdByRoleName(obj.getRole());
				String retailer_id = obj.getRetailerid();
				String userAgentRemarks=c.getUseAgentRemarksByRole(userAgent, obj.getType());

				// Get SubscriberInfo object
				com.ridsys.rsms.DTO.SubscriberInfo subinfo = packobj.firsttimeactivation(smartcard, newPackageId, amount, userAgent,
						Integer.parseInt(retailer_id));

				// Check if EMI is enabled
				boolean isEmi = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).isIsemi();

				// If EMI is enabled, perform EMI-specific logic
				if (isEmi) {

					String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
					emi_amt = Double.valueOf(EMIAmt);

					if (emi_amt <= Olddue_amount) {
						result=processActivation(smartcard, newPackageId, subinfo, userAgent, userAgentRemarks, retailer_id, isEmi);
					} else {
						double perDayAmt = pt.bulkperdayemiAmount; // Example value
						int days = (int) (Olddue_amount / perDayAmt);
						result="Activate for"+days+"Days Only";
//						return ResponseEntity.ok(new MessageResponse("Activate For " + days + " Days Only"));
					}
				} else {
					// Non-EMI logic
					processActivation(smartcard, newPackageId, subinfo, userAgent, userAgentRemarks, retailer_id, isEmi);
				}
			}
			
//			return ResponseEntity.ok(new MessageResponse("Plan Activation Successful!"));
		} catch (Exception e) {
			System.out.println("CAS_API.FirsttimeActivation() Exception: " + e.getMessage());
			result="Plan Activation Failed:"+e.getMessage();
//			return ResponseEntity.badRequest().body(new MessageResponse("Plan Activation Failed! " + e.getMessage()));
		}
		return result;
	}
	private String processActivation(String smartcard, int newPackageId, SubscriberInfo subinfo, int userAgent,
			String userAgentRemarks, String retailer_id, boolean isEmi) {
		String result="";
		try
		{
		int casProductId=0;
		int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
		String transaction_id = "0";
		String currentdatetime = Dateformat.getCurrentDatetime();
		SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
		switch (castype) {
		case 1: // rcas
			if (object.getCastype() == 1) {
				int is_log = 1;
				casProductId =packagemasterRepository.getBycas(newPackageId, castype).getCasproductid();
				result = rc.activation1(castype, smartcard, subinfo.getIntendTo(),casProductId,subinfo.getExpiryDate(), is_log, subinfo.getOpId(), mso_id, pswd);
				if (result.equalsIgnoreCase("Success")) {
					Thread.sleep(500);
					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),subinfo.getRemovePackageInfo(),subtype.SUBSCRIPTION_CHANGE);
				}
			} else if (object.getCastype() == 8) {
				List<Integer> p_list = new ArrayList<>();
				if (!subinfo.getPackageInfo().isEmpty()) {
					subinfo.getPackageInfo().forEach((pi) -> {
						p_list.add(pi.getCasproductid());
					});
					result = rc.F_CAS_PACKAGE_ADD(8, smartcard, "cardonly", p_list, subinfo.getLastRechargedDate(),subinfo.getExpiryDate(), mso_id, pswd);
				}
			}
			break;
		case 2: // gocas
			result = gc.activation(smartcard, object.getBoxid(), subinfo);
			break;
		case 3: // abv cas
			String ppid =masterRepository.findByCastype(castype).getGroupId();// for default value program provider id for saitv
			abv.smart_card_resuming(smartcard);
			String startdate =currentdatetime;
			result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(), subinfo.getExpiryDate(),subinfo.getPackageInfo());
			break;
		case 4:// telecas
			int cardno = Integer.parseInt(object.getBoxid());
			byte areacode = 1;
			int res =tc.Activation(cardno, areacode);
			if (res == 0) {
				res = tc.addEntitlement6_0(cardno, subinfo.getPackageInfo(), subinfo.getExpiryDate());
			}
			if (res == 0) {
				result = "Success";
			} else {
				result = "Failed in Telecas ";
			}
			break;
		case 5: // KVCAS

			String add_device_result = kv.add_device(Integer.parseInt(smartcard), Integer.parseInt(object.getBoxid()),subinfo.getOpId());
			casProductId =packagemasterRepository.getBycas(newPackageId, castype).getCasproductid();
			if (add_device_result.equals("Success")) {
				result = kv.add_entitle(Integer.parseInt(smartcard), subinfo.getPackageInfo(),subinfo.getExpiryDate());
			}
			break;
		case 6:// ICAS
			
			String enableSTBActivation = ic.enableSTBActivation(smartcard, object.getBoxid());

			if (enableSTBActivation.equalsIgnoreCase("Success")) {
				casProductId =packagemasterRepository.getBycas(newPackageId, castype).getCasproductid();
				String cus_id =subscriberaccountsRepository.findBySmartcard(smartcard).getCustomerid();
				transaction_id = ic.enablePackageSubscription(cus_id, String.valueOf(casProductId),subinfo.getExpiryDate());
				if (!transaction_id.equalsIgnoreCase("Failed")) {
					result = "Success";
				} else {
					transaction_id = "0";
					result = "Failed";
				}
			}
			break;
		case 7: // ensurity cas
			int flag = 1;
			String operator_name = subscriberaccountsRepository.getOperatorName(smartcard);
			 ResponceObject responceObject= new ResponceObject();
			 responceObject = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,subinfo.getPackageInfo(), subinfo.getExpiryDate(), flag);
			result =responceObject.getResponce();
			break;
		default:
			result = "Not Availble for this CAS";
			break;
		}
		if (result.contains("Success")) {
			c.smartcardRechargeInsert(subinfo, userAgent,userAgentRemarks, is.rechargeremarks);

			if (!subinfo.getLcoIncomes().isEmpty()) {
				packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(), subinfo.getExpiryDate(),userAgent, userAgentRemarks, retailer_id, is.remarks, isEmi);
			}
			if (!subinfo.getMsoIncomes().isEmpty()) {
				
				packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(), subinfo.getExpiryDate(),userAgent, userAgentRemarks, retailer_id, is.remarks, isEmi, is.comment);
			}

			for (PackageInformation sp : subinfo.getPackageInfo()) {
				switch (sp.getProducttype()) {
				case 1:
					baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), castype, is.baseremarks, transaction_id);
					break;
				case 2:
					addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), castype);
					break;
				case 3:
					alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), castype);
					break;
				default:
					break;
				}
			}

			if (castype != pt.fcastype) {
			c.ActivationLog(smartcard, subinfo.getIntendTo(), is.activation_servicetype, newPackageId, castype, userAgentRemarks);
			}
			c.update_subscriber_accounts_activation(smartcard);
			c.update_subscriber_accounts_change_base(subinfo);
			
			//remaining code there
			
			
		}
		}
		catch(Exception e)
		{
			System.out.println("Exception:"+e.getMessage());
			}
			
		return result;
	}
	 public void baselog(String smartcard, int packageId, String expiryDate, int castype, String remarks, String transactionId) {
	        try {
	            // Check EMI condition
	            boolean isEmi = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).isIsemi();
	            int groupId=lcogroupmasterRepository.findIdByIdSharepaid();
	            if (!isEmi) {
	                SmartcardAllocation smart = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
	                int isSharePaid = operatorRepository.checkLcoMemeberShip(smart.getOperatorid(),groupId); 
	                if (isSharePaid ==1 && remarks.contains("ADD")) {
	                    String packname = packagemasterRepository.findById(packageId).getProductname();
	                    int checkSharePaidPack = lcocommissionmasterRepository.getCountBySharepaidUser(packageId, groupId);
	                    if (checkSharePaidPack > 0) {
	                        int days = rechargelogRepository.findRecentLogBySmartcard(smartcard).getDays();
	                        int shareCount = days / 30;
	                        if (shareCount > 0) {
	                            Operator op = operatorRepository.findByOperatorids(smart.getOperatorid());
	                            operatorMembershipFUP opmemfup = operatormembershipfupRepository.findByOperatorid(op.getOperatorid());
	                            int NotInMemberShip=lcogroupmasterRepository.getOneGroupId();
	                            if (opmemfup.getOperatorid() > 0) {
	                                if (opmemfup.getUsedCount() < opmemfup.getShareCount()) {
	                                    if (operatormembershipfupRepository.addUsedCount(opmemfup.getOperatorid(), shareCount)>0) {
	                                        opmemfup = operatormembershipfupRepository.findByOperatorid(op.getOperatorid());
	                                        if (opmemfup.getUsedCount() >= opmemfup.getShareCount()) {
	                                            op.setLcogroupid(NotInMemberShip);
	                                            operatorRepository.save(op);
	                                        }
	                                    }
	                                } else {
	                                    op.setLcogroupid(NotInMemberShip);
	                                    operatorRepository.save(op);
	                                }
	                            }
	                        }
	                    }
	                }
	            }
	            if (castype != pt.fcastype) {
//	                c.subscriber_package_history_log(smartcard, packageId, expiryDate, castype, remarks, castype);
//	        		String currentdatetime = Dateformat.getCurrentDatetime();
//
//	                if (c.getCountSmartcardPackid(smartcard, packageId)) {
//	                	c.updateSmartcardPackage(smartcard, packageId, expiryDate, transactionId);
//	                    if (c.getPackageExpired(smartcard, packageId)) {
//	                        insertPackageLog(packageId, expiryDate, smartcard, castype);
//	                    } else {
//	                        updatePackageLog(packageId, expiryDate, smartcard);
//	                    }
//	                } else {
//	                    String preExpiryDate = getExistingPackageDate(smartcard);
//	                    if (preExpiryDate == null) {
//	                        insertSmartcardPackage(smartcard, packageId, expiryDate, castype, false);
//	                        insertPackageLog(packageId, expiryDate, smartcard, castype);
//	                    } else {
//	                        updateSmartcardPackage(smartcard, packageId, expiryDate, transactionId);
//	                        if (isNotExpired(preExpiryDate)) {
//	                            int exPackId = getExistingPackageId(smartcard);
//	                            updatePackageLog(exPackId, getCurrentDate(), smartcard);
//	                            insertPackageLog(packageId, expiryDate, smartcard, castype);
//	                        } else {
//	                            insertPackageLog(packageId, expiryDate, smartcard, castype);
//	                        }
//	                    }
//	                }
//	                
	                
	            } 
	            
//	            else {
//	                if (isPackageUsed(smartcard, packageId)) {
//	                    updateSmartcardPackage(smartcard, packageId, expiryDate, transactionId);
//	                } else {
//	                    String preExpiryDate = getExistingPackageDate(smartcard);
//	                    if (preExpiryDate == null) {
//	                        insertSmartcardPackage(smartcard, packageId, expiryDate, castype, false);
//	                    } else {
//	                        updateSmartcardPackage(smartcard, packageId, expiryDate, transactionId);
//	                    }
//	                }
//	            }
	            
	            
	            
	        } catch (Exception e) {
	            // Log the error
	            e.printStackTrace();
	        }
	    }
public void addonlog(String smartcard, String expirydate,int packageid,int castype)
{
	
}
public void alacartelog(String smartcard, String expirydate,int referenceid,int castype)
{
	
}
}
