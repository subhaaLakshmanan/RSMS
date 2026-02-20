package com.ridsys.rsms.RCAS;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Socket;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.apache.commons.collections.map.LinkedMap;
import org.apache.commons.collections4.ListUtils;
import org.apache.poi.ss.util.SSCellRange;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.itextpdf.text.Element;
//import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.ridsys.rsms.DTO.AddonPackDTO;
import com.ridsys.rsms.DTO.AddonPackageDTO;
import com.ridsys.rsms.DTO.AddonPackageSubscriptionDTO;
import com.ridsys.rsms.DTO.AlacarteDaysDTO;
import com.ridsys.rsms.DTO.AlacarteSubscriptionDTO;
import com.ridsys.rsms.DTO.AreaChangeDTO;
import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.DTO.AsonDateActiveOrDeactiveSubscriptionDTO;
import com.ridsys.rsms.DTO.AsonDateProductwiseSubscriptionDTO;
import com.ridsys.rsms.DTO.ChannelAgeingDTO;
import com.ridsys.rsms.DTO.ChannelComboDTO;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.ComboPackageModificationDTO;
import com.ridsys.rsms.DTO.DynamicReportDTO;
import com.ridsys.rsms.DTO.MonthwiseOperatorReport;
import com.ridsys.rsms.DTO.OfflinePaymentSublcoDTO;
import com.ridsys.rsms.DTO.OnlinePaymentDTO;
import com.ridsys.rsms.DTO.OpDashboardProductWiseDTO;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.DTO.OperatorDashboardRechargeDTO;
import com.ridsys.rsms.DTO.OperatorDashboardTotalDTO;
import com.ridsys.rsms.DTO.OperatornameDTO;
import com.ridsys.rsms.DTO.OverallReportDTO;
import com.ridsys.rsms.DTO.PackageDate;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.PackageModificationDTO;
import com.ridsys.rsms.DTO.PackagesDTO;
import com.ridsys.rsms.DTO.PairHistoryDTO;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.RechargeLogHistoryDTO;
import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SmartcardDTO;
import com.ridsys.rsms.DTO.SmartcardDetails;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.DTO.SmartcardRechargeDTO;
import com.ridsys.rsms.DTO.StreetDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberBillDTO;
import com.ridsys.rsms.DTO.SubscriberCurrentPackDTO;
import com.ridsys.rsms.DTO.SubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.DTO.SubscriberPackHistoryDTO;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.ActivationLog;
import com.ridsys.rsms.models.AddonPackage;
import com.ridsys.rsms.models.AddonpackageLog;
import com.ridsys.rsms.models.AddonpackageMst;
import com.ridsys.rsms.models.Alacarte;
import com.ridsys.rsms.models.AlacarteHistory;
import com.ridsys.rsms.models.AlacarteLog;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.BlockHistory;
import com.ridsys.rsms.models.BoxUpdateHistory;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.ChannelServiceLog;
import com.ridsys.rsms.models.CommissionCalculation;
import com.ridsys.rsms.models.DeactivationLog;
import com.ridsys.rsms.models.DiscountMst;
import com.ridsys.rsms.models.DistributorDetails;
import com.ridsys.rsms.models.Dummy;
import com.ridsys.rsms.models.Fingerprint;
import com.ridsys.rsms.models.ForceTuning;
import com.ridsys.rsms.models.LcoCommissionMaster;
import com.ridsys.rsms.models.MailLog;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MessageHistory;
import com.ridsys.rsms.models.MessageLog;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.NavigationMaster;
import com.ridsys.rsms.models.NetworkSmartcard;
import com.ridsys.rsms.models.OnlinePaymentLog;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.OperatorInvoice;
import com.ridsys.rsms.models.OperatorUpdateHistory;
import com.ridsys.rsms.models.OperatorWalletShare;
import com.ridsys.rsms.models.PackageLog;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.PackagePlan;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.PairHistory;
import com.ridsys.rsms.models.PaymentChannelRechargeHistory;
import com.ridsys.rsms.models.PermissionMaster;
import com.ridsys.rsms.models.PlanType;
import com.ridsys.rsms.models.QuickOperationDetails;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.RepairSmartcard;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.RetailerRechargeLog;
import com.ridsys.rsms.models.ScrollVersion;
import com.ridsys.rsms.models.ServiceLog;
import com.ridsys.rsms.models.SmartCardUpdateHistory;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardBillPayment;
import com.ridsys.rsms.models.SmartcardOperatorUpdateHistory;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.SmartcardStatus;
import com.ridsys.rsms.models.SmartcardSuspend;
import com.ridsys.rsms.models.StreetMst;
import com.ridsys.rsms.models.SublcoDetails;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberAddonPackageHistory;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.SubscriberOnlinePaymentLog;
import com.ridsys.rsms.models.SubscriberPackageHistory;
import com.ridsys.rsms.models.SubscriberPvrInfo;
import com.ridsys.rsms.models.SubscriberRechargeLog;
import com.ridsys.rsms.models.TransactionGroupMaster;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.ActivationLogRepository;
import com.ridsys.rsms.repository.AddonPackageUpdateHistoryRepository;
import com.ridsys.rsms.repository.AddonpackageLogRepository;
import com.ridsys.rsms.repository.AddonpackageMstRepository;
import com.ridsys.rsms.repository.AlacarteHistoryRepository;
import com.ridsys.rsms.repository.AlacarteLogRepository;
import com.ridsys.rsms.repository.AlacarteRepository;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.BlockHistoryRepository;
import com.ridsys.rsms.repository.BoxUpdateHistoryRepository;
import com.ridsys.rsms.repository.BroadcasterRepository;
import com.ridsys.rsms.repository.BulkOperationRepository;
import com.ridsys.rsms.repository.BulkRequestMasterRepository;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.ChannelServiceLogRepository;
import com.ridsys.rsms.repository.ComboPacakgeUpdateHistoryRepository;
import com.ridsys.rsms.repository.ComboPackagesRepository;
import com.ridsys.rsms.repository.DeactivationLogRepository;
import com.ridsys.rsms.repository.DiscountMstRepository;
import com.ridsys.rsms.repository.DistributorCommissionRepository;
import com.ridsys.rsms.repository.DistributorRechargeLogRepository;
import com.ridsys.rsms.repository.DummyRepository;
import com.ridsys.rsms.repository.FingerprintRepository;
import com.ridsys.rsms.repository.ForceTuningRepository;
import com.ridsys.rsms.repository.LcoCommissionMasterRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.MailLogRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MessageHistoryRepository;
import com.ridsys.rsms.repository.MessageLogRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.NavigationRepository;
import com.ridsys.rsms.repository.OnlinePaymentLogRepository;
import com.ridsys.rsms.repository.OperatorInvoiceRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.OperatorRepositoryCustom;
import com.ridsys.rsms.repository.OperatorUpdateHistoryRepository;
import com.ridsys.rsms.repository.OperatorWalletShareRepository;
import com.ridsys.rsms.repository.PackageLogRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagePlanRepository;
import com.ridsys.rsms.repository.PackageUpdateHistoryRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.PairHistoryRepository;
import com.ridsys.rsms.repository.PaymentChannelRechargeHistoryRepository;
import com.ridsys.rsms.repository.PermissionMasterRepository;
import com.ridsys.rsms.repository.PlanTypeRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RepairSmartcardRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RetailerRechargeLogRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.ScrollVersionRepository;
import com.ridsys.rsms.repository.ServiceLogRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardBillPaymentRepository;
import com.ridsys.rsms.repository.SmartcardOperatorUpdateHistoryRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.SmartcardSuspendRepository;
import com.ridsys.rsms.repository.SmartcardUpdateHistoryRepository;
import com.ridsys.rsms.repository.StreetMstRepository;
import com.ridsys.rsms.repository.SublcoRateRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberAddonPackageHistoryRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.SubscriberOnlinePaymentLogRepository;
import com.ridsys.rsms.repository.SubscriberPVRInforRepository;
import com.ridsys.rsms.repository.SubscriberPackageHistoryRepository;
import com.ridsys.rsms.repository.SubscriberRechargeLogRepository;
import com.ridsys.rsms.repository.TaxMasterRepository;
import com.ridsys.rsms.repository.TransactionGroupMasterRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.request.CreateHybridUserRequest;
import com.ridsys.rsms.responce.HybridCheckResult;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.responce.RechargeLogHistoryResponse;
import com.ridsys.rsms.service.HybridClient;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.Impl.PackageManage;
import com.ridsys.rsms.service.Impl.ReportServiceImpl;
import com.ridsys.rsms.service.Impl.SMSServiceImpl;

import feign.FeignException;

@Service
public class CommonClass {

	private CasMasterRepository casmasterRepository;
	private MasterRepository masterRepository;
	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;
	@Autowired
	private SubscriberPVRInforRepository subscriberpvrinfoRepository;
	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private FingerprintRepository fingerprintRepository;
	@Autowired
	private ScrollVersionRepository scrollversionRepository;
	@Autowired
	private MessageHistoryRepository messagehistoryRepository;
	@Autowired
	private MessageLogRepository messagelogRepository;
	@Autowired
	private ForceTuningRepository forcetuningRepository;
	@Autowired
	private MailLogRepository maillogRepository;
	@Autowired
	private SmartcardAllocationRepository smartcardallocationRepository;
	@Autowired
	private RepairSmartcardRepository repairsmartcardRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private ActivationLogRepository activationlogRepository;
	@Autowired
	private IsactiveService is;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private ChannelServiceLogRepository channelservicelogRepository;
	@Autowired
	private SubscriberPackageHistoryRepository subscriberpackagehistoryRepository;
	@Autowired
	private PackageLogRepository packagelogRepository;
	@Autowired
	private SubscriberAddonPackageHistoryRepository subscriberaddonpackhistoryRepository;
	@Autowired
	private AddonpackageMstRepository addonpackagemstRepository;
	@Autowired
	private AddonpackageLogRepository addonpackagelogRepository;
	@Autowired
	private addonpackageRepository addonpackRepository;
	@Autowired
	private AlacarteRepository alacarteRepository;
	@Autowired
	private AlacarteLogRepository alacartelogRepository;
	@Autowired
	private AlacarteHistoryRepository alacartehistoryRepository;
	@Autowired
	private DeactivationLogRepository deactivationlogRepository;
	@Autowired
	private SubscriberMstRepository subscribermstRepository;
	@Autowired
	private AreaMstRepository areamstRepository;
	@Autowired
	private StreetMstRepository streetmstRepository;
	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private SmartcardRechargeRepository smartcardrechargeRepository;
	@Autowired
	private MsoMasterRepository msomasterRepository;
	@Autowired
	private DiscountMstRepository discountmstRepository;
	@Autowired
	private RetailerMasterRepository retailermasterRepository;
	@Autowired
	private PackagePlanRepository packageplanRepository;
	@Autowired
	private AgentRemarks ar;
	@Autowired
	private ChannelRepository channelRepository;
	@Autowired
	private OperatorUpdateHistoryRepository operatorupdatehistoryRepository;

	@Autowired
	private SmartcardOperatorUpdateHistoryRepository smartcardoperatorupdatehistoryRepository;

	@Autowired
	private RechargeLogRepository rechargelogRepository;

	@Autowired
	private BulkRequestMasterRepository bulkrequestmasterRepository;

	@Autowired
	private PackagesRepository packagesRepository;

	@Autowired
	private PlanTypeRepository plantypeRepository;

	@Autowired
	private SublcoRateRepository sublcorateRepository;

	@Autowired
	private BlockHistoryRepository blockhistoryRepository;

	@Autowired
	private BoxUpdateHistoryRepository boxupdatehistoryRepository;

	@Autowired
	private SmartcardSuspendRepository smartcardsuspendRepository;

	@Autowired
	private PairHistoryRepository pairhistoryRepository;

	@Autowired
	private SmartcardUpdateHistoryRepository smartcardupdatehistoryRepository;

	@Autowired
	private SmartcardBillPaymentRepository smartcardbillpaymentRepository;

	@Autowired
	private BulkOperationRepository bulkoperationRepository;

	@Autowired
	private BroadcasterRepository broadcasterRepository;
	@Autowired
	private PaymentChannelRechargeHistoryRepository paymentchannelrechargehistoryRepository;

	@Autowired
	private OperatorInvoiceRepository operatorinvoiceRepository;

	@Autowired
	private PermissionMasterRepository permissionmasterRepository;

	@Autowired
	private OperatorRepositoryCustom operatorRepositoryCustom;

	@Autowired
	private DistributorCommissionRepository distributorcommissionRepository;

	@Autowired
	private PackageUpdateHistoryRepository packageupdatehistoryRepository;

	@Autowired
	private AddonPackageUpdateHistoryRepository addonpackageupdatehistoryRepository;

	@Autowired
	private ComboPacakgeUpdateHistoryRepository combopackageupdatehistoryRepository;

	@Autowired
	private RetailerRechargeLogRepository retailerrecharlogRepository;

	@Autowired
	private DistributorRechargeLogRepository distributorrecharlogRepository;

	@Autowired
	private ComboPackagesRepository combopackageRepository;

	@Autowired
	private OnlinePaymentLogRepository onlinepaymentlogRepository;

	@Autowired
	private OperatorInvoiceRepository opInvoiceRepository;

	@Autowired
	private ServiceLogRepository servicelogRepository;

	@Autowired
	private SmartcardBillPaymentRepository smartbillPaymentRepository;

	@Autowired
	private RetailerRechargeLogRepository retailrechargelogRepository;

	@Autowired
	private SubscriberRechargeLogRepository subrechargeLogRepository;

	@Autowired
	private DummyRepository dummyRepository;

	@Autowired
	private SubscriberOnlinePaymentLogRepository subonlinePaymentLogRepository;

	@Autowired
	private LcoCommissionMasterRepository lcocommissionmasRepository;

	@Autowired
	private NavigationRepository navRepository;

	@Autowired
	private BulkServiceHistoryRepository bulkserhisRepository;

	@Autowired
	private TaxMasterRepository taxmasRepository;

	@Autowired
	private LcoGroupMasterRepository lcogroupRepository;

	@Autowired
	private HybridClient hybridClient;

	@Autowired
	private OperatorWalletShareRepository operatorwalletshareRepository;

	@Autowired
	private SubscriberRechargeLogRepository subrechargelogRepository;

	Runtime runtime = Runtime.getRuntime();

	@Autowired
	private DistributorRechargeLogRepository disrechargelogRepository;

	@Autowired
	private TransactionGroupMasterRepository transgroupmasRepository;

	@Autowired
	SMSServiceImpl smsServiceimpl;

//	@PersistenceContext
//	private EntityManager entityManager;

	private static final Logger logger = LoggerFactory.getLogger(CommonClass.class);
	DecimalFormat df2 = new DecimalFormat(".##");

	public CommonClass(CasMasterRepository casmasterRepository, MasterRepository masterRepository) {
		this.casmasterRepository = casmasterRepository;
		this.masterRepository = masterRepository;
	}

	public String getpin(String smartcard) {
		String pin = "";
		try {
			if (smartcard != null && !smartcard.equals("")) {
				pin = subscriberaccountsRepository.getPinBySmartcard(smartcard);
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return pin;
	}

	public int getoperatorid(String smartcard) {
		int opid = 0;
		try {
			opid = subscriberaccountsRepository.getOperatoridBySmartcard(smartcard);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return opid;
	}

	public int getcasproductid(int packageid, int castype) {
		int result = 0;
		try {
			PackageMaster pm = packagemasterRepository.getBycas(packageid, castype);
			if (pm != null) {
				result = pm.getCasproductid();
			} else {
				System.out.println("casproduct id not found");
			}

		} catch (Exception e) {
			System.out.println("Exception in get casproductid:" + e.getMessage());
		}
		return result;

	}

	public String getExpiryDatePackage(String smartcard, int packageid) {
		String expirydate = "";
		try {
			System.out.println("smartcard:" + smartcard + "packageid:" + packageid);
			SmartcardPackage sp = smartcardpackageRepository.getexpiry_date_package(smartcard, packageid);
			if (sp != null) {
				expirydate = sp.getExpirydate();
			} else {
				System.out.println("No existing expirydate not found");
			}
		} catch (Exception e) {
			System.out.println("Exception in common class get expirydate of package:" + e.getMessage());
		}
		return expirydate;
	}

	public int getpreActivepackageId(String smartcard) {

		try {
			Integer packid = smartcardpackageRepository.getPackageidBySmartcard(smartcard);
			if (packid != null) {
				return packid;
			} else {
				System.out.println("No existing package id not found");
			}
		} catch (Exception e) {
			System.out.println("Exception in get preactivepackageid:" + e.getMessage());
		}
		return 0;
	}

	public boolean update_smartcard_package(String smartcard, int package_id, String expiry_date,
			boolean is_recurring) {
		boolean result = false;
		try {

			if (smartcardpackageRepository.update_smartcard_package(smartcard, package_id, expiry_date,
					is_recurring) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class smartcard package update:" + e.getMessage());
		}
		return result;
	}

	public int update_subscriber_accounts_activation(String smartcard) {
		int res = 0;
		try {
			res = subscriberaccountsRepository.update_subscriber_accounts_activation(smartcard);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return res;
	}

	public int update_subscriber_accounts_deactivation(String smartcard) {
		int res = 0;
		try {
			res = subscriberaccountsRepository.update_subscriber_accounts_deactivation(smartcard);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return res;
	}

	public String getoperatorname(int lcoid) {
		String operatorname = "";
		try {
			operatorname = operatorRepository.findOperatorNameByOpid(lcoid);
			operatorname = operatorname != null ? operatorname : "-";
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return operatorname;
	}

	public boolean insert_smartcard_package(String smartcard, int package_id, String expiry_date, int castype,
			boolean is_recuring, boolean isactive) {
		boolean result = false;
		try {
			SmartcardPackage sp = new SmartcardPackage(smartcard, isactive, package_id, expiry_date, castype,
					is_recuring, Dateformat.getcurrentdatetime());
			smartcardpackageRepository.save(sp);
			if (sp != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in insert smartcard package:" + e.getMessage());
		}
		return result;

	}

	public int getcustomerid(String smartcard) {
		int customerid = 0;
		try {
			String custid = subscriberaccountsRepository.getcustomeridBySmartcard(smartcard);
			customerid = Integer.parseInt(custid);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return customerid;
	}

	public int getSmartcardAllocationcastype(String smartcard) {
		int castype = 0;
		try {
			castype = smartcardallocationRepository.getCastype(smartcard);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return castype;
	}

	public List<PackageMasterDTO> getACTIVEpackageinfo(String smartcard, int castype) {
		List<PackageMasterDTO> list = new ArrayList<>();
		DecimalFormat df2 = new DecimalFormat(".##");
		try {
			list = packagemasterRepository.getCardActiveProductIdListOldRecord(smartcard, castype);
//			for (PackageMasterDTO pm : list) {
//				String exp_date = Dateformat.ymdhmss(pm.getExpirydate());
//				String cur_date = Dateformat.getcurrentdates();
//				int no_of_days = getdifferdays(exp_date, Dateformat.get_slab_date());
//				int valid_days = getdifferdays(exp_date, cur_date);
//				PackageMasterDTO pmt = new PackageMasterDTO();
//
//				if (no_of_days > 0) {
//
//					pmt.setSlapdate(Dateformat.get_slab_date());
//
//					double rf_amount = 0.0;
//
//					if (pm.getType() == pt.abvastype) {// type 3 for abvcas
//
//						rf_amount = amount_calculationbytype(no_of_days, pm.getPackageid(), castype, pt.abvastype);
//
//					} else {
//						rf_amount = amount_calculation(no_of_days, pm.getPackageid()); // refund amount calculation
//					}
//					pmt.setRefundproductrate(Double.parseDouble(df2.format(rf_amount)));
//
//				} else {
//					pmt.setSlapdate(exp_date);
//
//				}
//
//				if (valid_days > 0) {
//					pmt.setValiddate(String.valueOf(valid_days));
//
//				} else {
//					pmt.setValiddate("N/A");
//
//				}
//
//			}
//			

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return list;
	}

	public int getdifferdays(String expiry_date, String slab_date) {
		int days = 0;
		try {

			days = smartcardpackageRepository.getdifferentdays(expiry_date, slab_date);

		} catch (Exception e) {
			System.out.println("Exception in get different days:" + e.getMessage());
		}
		return days > 0 ? days : 0;

	}

	public boolean is_not_expired(String expiry_date) { // previousdate
		boolean result = false;
		System.out.println("expirydate:" + expiry_date);
		try {
			if (expiry_date == null || expiry_date.equals("0")) {
				expiry_date = Dateformat.getcurrentdatetime(); // Use current date if invalid
			}
			System.out.println("expiry_date:" + expiry_date);
			Date ex_date = Dateformat.converttodateymdhms(expiry_date);
			System.out.println("exdate:" + ex_date);
			Date curdate = Dateformat.get_current_ymdhms();
			System.out.println("currentdate:" + curdate);
			System.out.println("conversiondateexpirydate:" + ex_date + "conversioncurdate:" + curdate);
			if (ex_date != null && ex_date.after(curdate)) {
				result = true;
			}

		} catch (Exception e) {

			System.out.println("Exception in common class check expired or not expired:" + e.getMessage());
		}
		System.out.println("date conversion result:" + result);
		return result;
	}

	public String checkSmartAllocation(String smartcard, String boxid, int opid, boolean isallocated,
			boolean deallocated) {
		String result = "";
		try {
			System.out.println("smartcard:" + smartcard + "boxid:" + boxid + "opid:" + opid + "isallocated:"
					+ isallocated + "deallocated:" + deallocated);

			// Check count of current allocation
			int sallocCount = smartcardallocationRepository.getCountBySmartcardBoidOpid(smartcard, boxid, opid);

			System.out.println("salloccount:" + sallocCount);
			// Update allocation if no current allocation exists
			if (sallocCount == 0) {
				smartcardallocationRepository.updateAllocation(smartcard, boxid, opid, isallocated, deallocated);
			}

			// Check count of subscriber accounts for the given smartcard and box ID
			int subscriberCount = subscriberaccountsRepository.getcountBySmartcardBoxid(smartcard, boxid);
			System.out.println("subscriberCount:" + subscriberCount);
			System.out.println("salloccount" + sallocCount + "subscriber" + subscriberCount);
			// Determine result based on allocation and subscriber counts
			if (sallocCount == 0 && subscriberCount == 0) {
				result = "The Smartcard and Box ID are allocated to another Operator.";
			} else if (sallocCount == 1 && subscriberCount == 0) {
				result = "Success";
			} else if (subscriberCount > 0) {
				result = "The Smartcard ID and Box ID are already allocated to another Subscriber.";
			}

		} catch (Exception e) {
			result = "An error occurred: " + e.getMessage();
			System.err.println("Exception in checkSmartAllocation: " + e.getMessage());
		}
		return result;
	}

	public int updatekvcasScroll(int id) {
		int result = 0;
		try {
			result = scrollversionRepository.updatekvcasScroll(id);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int updateoperatorGroupId(String groupid, int lcoid)

	{
		int result = 0;
		try {
			Operator op = operatorRepository.getOperatorByOperatorId(lcoid);
			op.setGroupid(groupid);
			operatorRepository.save(op);
			result = op != null ? is.msoid : is.initial_integer_value;
			// result = operatorRepository.updategroupid(groupid, lcoid);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public boolean insert_smartcard_allocation(int castype, String smartcard, String box_id, int opid,
			boolean isallocated, boolean isactive, boolean isdelete) {
		boolean result = false;
		try {
			SmartcardAllocation sa = new SmartcardAllocation(castype, smartcard, box_id, opid, isallocated, isactive,
					isdelete, Dateformat.getcurrentdatetime(), Dateformat.getcurrentdatetime());
			smartcardallocationRepository.save(sa);
			if (sa != null) {
				result = true;
			}

		} catch (Exception e) {
			result = false;
			System.out.println("Exception in common class insert smartcard alocation:" + e.getMessage());
		}
		return result;
	}

	public int updatesmartcardoperator(String smartcard, int lcoid, boolean isallocated, boolean deallocated,
			boolean isemi, double totalamount) {
		int result = 0;
		try {
			result = smartcardallocationRepository.updateoperator(smartcard, lcoid, isallocated, deallocated, isemi,
					totalamount);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int updateforceScroll(int id) {
		int result = 0;
		try {
			result = scrollversionRepository.updateforceScroll(id);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int updateforceMessage(int castype) {
		int result = 0;
		try {
			result = messagehistoryRepository.updateMessageBycastype(castype);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public boolean insert_subscriber_accounts(String smartcard, String boxid, int subid, int castype,
			String customer_id, String pin, boolean isblock) {
		boolean result = false;
		try {
			SubscriberAccounts sc = new SubscriberAccounts(smartcard, customer_id, boxid, castype, subid, pin, isblock,
					Dateformat.getcurrentdatetime(), BigDecimal.valueOf(is.initialdayperviewvalue), is.true_isactive,
					is.initial_integer_value, is.initial_integer_value, is.false_isactive, is.false_isactive,
					is.initial_integer_value, Dateformat.getcurrentdatetime());
			subscriberaccountsRepository.save(sc);
			System.out.println("sc:" + sc);
			if (sc != null) {
				result = true;
			}
		} catch (Exception e) {
			result = false;
			System.out.println("Exception in common class insert subscriber accounts:" + e.getMessage());
		}

		System.out.println("insert smartcard result:" + result);
		return result;
	}

	public boolean update_smartcard_allocation(String smartcard, int sub_id, int new_opid) {
		boolean result = false;
		try {
			System.out.println("subid:" + sub_id + "newopid:" + new_opid + "smartcard:" + smartcard);
			SmartcardAllocation s = smartcardallocationRepository.getBySmartcard(smartcard);
			s.setSmartcard(smartcard);
			s.setOperatorid(new_opid);
			s.setSubid(sub_id);
			s.setUpdateddate(Dateformat.getcurrentdatetime());
			s.setAllocationdate(Dateformat.getcurrentdatetime());
			s.setIsallocated(is.true_isactive);
			smartcardallocationRepository.save(s);

			if (s != null) {
				result = true;
			}
//			if (smartcardallocationRepository.updateisAllocation(smartcard, new_opid, sub_id) > 0) {
//				result = true;
//			}

		} catch (Exception e) {
			result = false;
			System.out.println("Exception in common class update smartcard allocation:" + e.getMessage());
		}
		return result;

	}

	public boolean delete_inventory(String smartcard, String boxi_id) {
		boolean result = false;
		try {

			if (smartcardallocationRepository.deleteDeallocatedSmartcard(smartcard, boxi_id) > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class delete_inventory:" + e.getMessage());
			result = false;
		}
		return result;
	}

	public int updateMessage(String intendid, String intendto, int castype) {
		int result = 0;
		try {
			result = messagehistoryRepository.updateForceMessage(intendid, intendto, castype);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int updateMessageHistory(boolean force, boolean delete, int id) {
		int result = 0;
		try {
			result = messagehistoryRepository.updateMessageHistory(force, delete, id);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public SubscriberPvrInfo getpvrinfo(String smartcard) {
		SubscriberPvrInfo pvrinfo = new SubscriberPvrInfo();
		try {

			pvrinfo = subscriberpvrinfoRepository.getPVRInfo(smartcard);
			System.out.println("pvinfo***" + pvrinfo);
			if (pvrinfo != null) {
				return pvrinfo; // Return the found PVR info
			} else {
				System.out.println("No PVR info found for smartcard: " + smartcard);
				pvrinfo = new SubscriberPvrInfo();
				return pvrinfo; // Return null if not found
			}

		} catch (Exception e) {
			System.out.println("Exception in getpvrinfo:" + e.getMessage());
			return pvrinfo;
		}

	}

	public boolean getPvrStatus(String smartcard) {
		try {
			Integer value = subscriberpvrinfoRepository.getPVRStatus(smartcard);
			return value != null && value > 0;
		} catch (Exception e) {
			System.err.println("Exception in getPvrStatus: " + e.getMessage());
			return false;
		}
	}

	public Master getmaster(int castype) {
		Master master = new Master();
		try {
			System.out.println("castype:****" + castype);

			master = masterRepository.findByCastype(castype);
			if (master == null) {
				System.out.println("master is not found for given castype");

			}
			System.out.println("master*****:" + master);

		} catch (Exception e) {
			System.out.println("Exception in common class get master:" + e.getMessage());
		}
		System.out.println("serverip:" + master.getServerIp());
		return master;
	}

//	public List<Master> getMasterByCastype(int castype) {
//	    try {
//	        String sql = "SELECT server_ip AS serverIp, server_port AS serverPort, sms_ip AS smsIp, smartcard_length AS smartcardLength, box_length AS boxLength, COALESCE(authentication_key, '-') AS authenticationKey, group_id AS groupId FROM master WHERE castype = :castype";
//	        List<Master> master = entityManager.createNativeQuery(sql, "Mapping.GetMasterDetails")
//	                                             .setParameter("castype", castype)
//	                                             .getResultList();
//	        System.out.println("Master retrieved: " + master.size()+"master:"+master);
//	        return master;
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        return null;
//	    }
//	}

	public int getcascount(int castype) {
		int count = 0;
		try {
			System.out.println("castype" + castype);

			count = casmasterRepository.getCountByCastype(castype);

		} catch (Exception e) {
			System.out.println("Exception in get cas count:" + e.getMessage());
		}
		System.out.println("count:" + count);
		return count;
	}

	public Master getmaster() {
		Master m = new Master();
		try {
			m = masterRepository.getmaster();
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return m;
	}

	public Master getmastercastype(int castype) {
		Master m = new Master();
		try {
			m = masterRepository.findByCastype(castype);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return m;
	}

	public List<CasMaster> getallActiveCasList() {
		List<CasMaster> list = new ArrayList<>();
		try {
			list = casmasterRepository.findallisactive();
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return list;
	}

	public String getServerIp(int castype) {
		String ip = "";
		try {
			System.out.println("castype:" + castype);

			ip = masterRepository.findByCastype(castype).getServerIp();
		} catch (Exception e) {
			System.out.println("Exception in common class get serverip:" + e.getMessage());
		}
		return ip;
	}

	public int getServerPort(int castype) {
		int port = 0;
		try {
			System.out.println("castype:" + castype);

			String po = masterRepository.findByCastype(castype).getServerPort();
			port = Integer.parseInt(po);
		} catch (Exception e) {
			System.out.println("Exception in common class get serverip:" + e.getMessage());
		}
		return port;
	}

	public int getlcogroupid(int opid) {
		int lcogroupid = 0;
		try {
			String lcogroup = operatorRepository.getGroupid(opid);
			lcogroupid = lcogroup != null ? Integer.parseInt(lcogroup) : 0;
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return lcogroupid;
	}

	public int getmaxscrollId() {
		int id = 0;
		try {
			id = scrollversionRepository.getmaxId();
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public int getmaxMessageId() {
		int id = 0;
		try {
			id = messagehistoryRepository.getMaxId();
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public int getMaxSubId() {
		int id = 0;
		try {
			id = subscribermstRepository.getMaxSubId();

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public boolean finger_print_log_new(String intend_id, String message, String position, String bg_color,
			String font_size, String font_color, String duration, String start_date, String end_date, String repeat_for,
			int castype, String time_gap, String transparancy, String fp_type, String type, String intend_to,
			boolean is_resend, boolean isforce, int service_id, String position_type, String x, String y,
			String show_style, String remarks, boolean isdelete) {
		boolean result = false;
		try {

			System.out.println("String intend_id :" + intend_id + "String message: " + message + " String position :"
					+ position + " String bg_color: " + bg_color + "String font_size:" + font_size
					+ " String font_color :" + time_gap + " String transparancy :" + transparancy + " String fp_type :"
					+ fp_type + " String typ :" + type + " String intend_to:" + intend_to + " boolean is_resend :"
					+ is_resend + " boolean isforce :" + isforce + " int service_id:" + service_id + ""
					+ " String show_style:" + show_style + "");

			if (!font_color.contains("null") || !bg_color.contains("null") || !transparancy.contains("null")
					|| service_id != 0 || !font_size.contains("null")) {
				font_color = font_color;
				bg_color = bg_color;
				transparancy = transparancy;
				service_id = service_id;
				font_size = font_size;

			} else {
				font_color = "0";
				bg_color = "0";
				transparancy = "0";
				service_id = 0;
				font_size = "0";
			}
			int s_id = Integer.valueOf(service_id);
			Fingerprint fpl = new Fingerprint(bg_color, duration, font_color, font_size, intend_id, message, position,
					repeat_for, start_date, end_date, castype, position_type, Integer.parseInt(x), Integer.parseInt(y),
					type, fp_type, time_gap, transparancy, isforce, s_id, intend_to, Dateformat.getcurrentdatetime(),
					isdelete);

			fingerprintRepository.save(fpl);
			if (fpl != null) {
				result = true;

			}

		} catch (Exception e) {
			System.out.println("Eception in send log:" + e.getMessage());
		}
		return result;

	}

	public boolean finger_print_log(String intendid, String intend_to, String message, String position,
			String background_color, String font_size, String font_color, String duration, String fp_type, String sdate,
			String edate, String type, String coverttype, String repeat, int castype, String position_type, String x,
			String y, String trans, String time_gap, boolean isf, String service_id, String remarks, boolean isdelete) {
		boolean result = false;
		try {
			int s_id = Integer.valueOf(service_id);
			Fingerprint fpl = new Fingerprint(background_color, duration, font_color, font_size, intendid, message,
					position, repeat, edate, castype, position_type, Integer.parseInt(x), Integer.parseInt(y), type,
					fp_type, time_gap, trans, isf, s_id, intend_to, sdate, Dateformat.getcurrentdatetime(), isdelete);
			fingerprintRepository.save(fpl);
			if (fpl != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in fingerprint stop log" + e.getMessage());
		}
		return result;

	}
	
	public boolean finger_print_logSchedule(String intendid, String intend_to, String message, String position,
			String background_color, String font_size, String font_color, String duration, String fp_type, String sdate,
			String edate, String type, String coverttype, String repeat, int castype, String position_type, String x,
			String y, String trans, String time_gap, boolean isf, String service_id, String remarks, boolean isdelete,String nextfp) {
		boolean result = false;
		try {
			int s_id = Integer.valueOf(service_id);
			Fingerprint fpl = new Fingerprint(background_color, duration, font_color, font_size, intendid, message,
					position, repeat, sdate,edate, castype, position_type, Integer.parseInt(x), Integer.parseInt(y), type,
					fp_type, time_gap, trans, isf, s_id, intend_to, Dateformat.getcurrentdatetime(), isdelete,nextfp);
			fingerprintRepository.save(fpl);
			if (fpl != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in fingerprint stop log" + e.getMessage());
		}
		return result;

	}

	public void insert_scroll_version(String scroll_msg, String scroll_font_size, String scroll_position,
			int scroll_version, String scroll_color, String intend_to, String intend_id, String repeat_for,
			String duration, String time_gap, String language_type, String scroll_bg_color, String transparency,
			int castype, boolean is_force, boolean is_resend, int serviceId, String remarks) {
		try {

			scroll_color = scroll_color.contains("null") ? "0" : scroll_color;
			scroll_bg_color = scroll_bg_color.contains("null") ? "0" : scroll_bg_color;
			transparency = (transparency == null) ? "0" : transparency;
			serviceId = serviceId == 0 ? 0 : serviceId;
			scroll_font_size = (scroll_font_size == null) ? "0" : scroll_font_size;
			repeat_for = (repeat_for == null) ? "0" : repeat_for;
			time_gap = (time_gap == null) ? "0" : time_gap;
			scroll_position = (scroll_position == null) ? "0" : scroll_position;
			scroll_version = scroll_version == 0 ? 0 : scroll_version;
			language_type = (language_type == null) ? "0" : language_type;

			ScrollVersion sc = new ScrollVersion(scroll_msg, scroll_font_size, scroll_position, scroll_version,
					scroll_color, intend_id, intend_to, time_gap, repeat_for, duration, language_type, scroll_bg_color,
					transparency, castype, is_force, is_resend, serviceId, Dateformat.getcurrentdatetime());

			scrollversionRepository.save(sc);

		} catch (Exception e) {
			System.out.println("Eception in send scroll common class:" + e.getMessage());
		}
	}

	public void insert_mesage_historynew(String intend_id, String intend_to, String msg_content, String font_color,
			String bg_color, String repeat_for, String duration, String time_gap, String force_msg, int castype,
			boolean is_resend, String transparency, int serviceid, String fsize, String remarks) {
		try {
			boolean forcemsg = false;
			if (force_msg.equals("1")) {
				forcemsg = true;
			} else {
				forcemsg = false;
			}

			if (!font_color.contains("null") || !bg_color.contains("null") || !transparency.contains("null")
					|| serviceid != 0 || !fsize.contains("null")) {
				font_color = font_color;
				bg_color = bg_color;
				transparency = transparency;
				serviceid = serviceid;
				fsize = fsize;

			} else {
				font_color = "0";
				bg_color = "0";
				transparency = "0";
				serviceid = 0;
				fsize = "0";
			}
			MessageHistory mh = new MessageHistory(intend_id, intend_to, msg_content, font_color, bg_color, repeat_for,
					duration, time_gap, forcemsg, castype, is_resend, transparency, serviceid, fsize,
					Dateformat.getcurrentdatetime());
			messagehistoryRepository.save(mh);

		} catch (Exception e) {
			System.out.println("Eception in insert message history:" + e.getMessage());
		}
	}

	public void insert_message_log(String msg_content, String intend_id, String intend_to, String force_msg,
			String delete_msg, String no_of_time, String duration, String time_gap, String font_color, String bg_color,
			int castype) {
		try {
			MessageLog ml = new MessageLog(msg_content, intend_id, intend_to, Boolean.parseBoolean(force_msg),
					Boolean.parseBoolean(delete_msg), no_of_time, duration, time_gap, font_color, bg_color,
					Dateformat.getcurrentdatetime(), castype, is.false_isactive);
			messagelogRepository.save(ml);
		} catch (Exception e) {
			System.out.println("Eception in common class insert message log:" + e.getMessage());
		}
	}

	public void insert_message_historynew(String intend_id, String intend_to, String msg_content, String font_color,
			String bg_color, String repeat_for, String duration, String time_gap, String force_msg, int castype,
			boolean is_resend, String transparency, int serviceid, String fsize, String remarks,
			String transaction_id) {
		try {
			String font_color1 = "";
			String bg_color1 = "";
			String transaparancy1 = "";
			int serviceid1 = 0;
			boolean forcemsg = false;
			String fsize1 = "";
			System.out.println("forcemsg**&&&&" + force_msg);

			if (force_msg.equals("1")) {
				forcemsg = true;
			} else {
				forcemsg = false;
			}
			if (!font_color.contains("null") || !bg_color.contains("null") || !transparency.contains("null")
					|| serviceid != 0 || !fsize.contains("null")) {
				font_color1 = font_color;
				bg_color1 = bg_color;
				transaparancy1 = transparency;
				serviceid1 = serviceid;
				fsize1 = fsize;

			} else {
				font_color1 = "0";
				bg_color1 = "0";
				transaparancy1 = "0";
				serviceid1 = 0;
				fsize1 = "0";
			}
			MessageHistory mh = new MessageHistory(intend_id, intend_to, msg_content, font_color1, bg_color1,
					repeat_for, duration, time_gap, forcemsg, castype, is_resend, transparency, serviceid1, fsize1,
					transaction_id, Dateformat.getcurrentdatetime());
			messagehistoryRepository.save(mh);

		} catch (Exception e) {
			System.out.println("Eception in common class insert message history:" + e.getMessage());
		}
	}

	public void insert_message_log(String msg_content, String intend_id, String intend_to, String force_msg,
			String delete_msg, String no_of_time, String duration, String time_gap, String font_color, String bg_color,
			String transaction_id, int castype, boolean isresend) {
		try {

			MessageLog ml = new MessageLog(msg_content, intend_id, intend_to, Boolean.parseBoolean(force_msg),
					Boolean.parseBoolean(delete_msg), no_of_time, duration, time_gap, font_color, bg_color,
					transaction_id, Dateformat.getcurrentdatetime(), castype, isresend, is.false_isactive);
			messagelogRepository.save(ml);

		} catch (Exception e) {
			System.out.println("Eception in common class insert message log:" + e.getMessage());
		}
	}

	public boolean forcetuning_log(String intend_id, String intend_to, int castype) {
		boolean result = false;
		try {
			IsactiveService is = new IsactiveService();
			ForceTuning ft = new ForceTuning(intend_id, intend_to, is.true_isactive, Dateformat.getcurrentdatetime(),
					castype);
			forcetuningRepository.save(ft);

		} catch (Exception e) {
			System.out.println("Exception in common class force tuning insert:" + e.getMessage());
		}
		return result;

	}

	public void insert_mail_log(String intend_id, String intend_to, String sender, String mail_title, String message,
			String expiry_date, boolean is_resend, int castype, int mail_id) {
		try {
			String cur_date = Dateformat.getcurrentdates();
			if (expiry_date.length() > 0) {
				expiry_date = expiry_date;
			} else {
				expiry_date = cur_date;
			}
			MailLog m = new MailLog(intend_id, intend_to, sender, mail_title, message, expiry_date, is_resend, castype,
					mail_id, Dateformat.getcurrentdatetime());

			maillogRepository.save(m);
		} catch (Exception e) {
			System.out.println("Eception in common class insert mail log:" + e.getMessage());
		}
	}

	public boolean edit_smartcard_allocation(String new_smartcard, String new_boxid, String old_smartcard,
			String old_boxid, int id) {
		boolean result = false;
		try {

			SmartcardAllocation sm = smartcardallocationRepository.getById(id);
			sm.setSmartcard(new_smartcard);
			sm.setBoxid(new_boxid);
			smartcardallocationRepository.save(sm);
			if (sm != null) {
				result = true;
			}

		} catch (Exception e) {
			result = false;
			System.out.println("Exception in common class smartcard allocation edit:" + e.getMessage());
		}
		return result;

	}

	public boolean update_smartcard_allocation_opid(String smartcard, int newopid, boolean isemi, double total_amount,
			boolean isallocated, boolean deallocated) {
		boolean result = false;
		try {

			if (smartcardallocationRepository.updateSmartcardAllocation(smartcard, newopid, isemi, total_amount,
					isallocated, deallocated) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update smartcard allocation:" + e.getMessage());
		}
		return result;
	}

	public boolean update_smartcard_deallocation(String smartcard, String boxid) {
		boolean result = false;
		try {
			if (smartcardallocationRepository.updateDeallocationSmartcard(smartcard, boxid) > 0) {
				result = true;
			}

		} catch (Exception e) {
			result = false;
			System.out.println("exception in common class update deallocation smartcard:" + e.getMessage());
		}
		return result;
	}

	public boolean update_defective_smartcard_allocation(String smartcard, String boxid, String remarks,
			boolean isdefective, boolean isallocated, boolean deallocated, int opid) {
		boolean flag = false;
		try {
			smartcardallocationRepository.updatedefectivesmartcard(smartcard, boxid, isdefective, isallocated,
					deallocated);
			int scount = subscriberaccountsRepository.getcountBySmartcardBoxid(smartcard, boxid);

			if (scount == 1) {

				subscriberaccountsRepository.updateIsactive(smartcard, isallocated);
			}

			RepairSmartcard rs = new RepairSmartcard(smartcard, boxid, opid, remarks, Dateformat.getcurrentdatetime());

			repairsmartcardRepository.save(rs);
			if (rs != null) {
				flag = true;
			}

		} catch (Exception e) {
			flag = false;
			System.out.println("Exception in common class update defective smartcard:" + e.getMessage());
		}
		return flag;
	}

	public int getexistingpackage_id(String smartcard) {
		int result = 0; // Default value
		try {
			Integer packageId = smartcardpackageRepository.getExistingPackageId(smartcard);
			if (packageId != null) {
				result = packageId; // Assign the value if not null
			} else {
				System.out.println("No existing package found for the smartcard: " + smartcard);

			}
		} catch (Exception e) {
			System.out.println("Exception in common class find existing package id: " + e.getMessage());
		}
		return result;
	}

	public boolean activation_log(String smartcard, String intend_to, int package_id, int castype, int sub_id,
			String productname) {
		boolean result = false;
		try {

			ActivationLog al = new ActivationLog(intend_to, is.activation_servicetype, sub_id, package_id, productname,
					smartcard, castype, Dateformat.getcurrentdatetime());

			activationlogRepository.save(al);
			if (al != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in insert activation log:" + e.getMessage());
		}
		return result;
	}

	public String getAuthorizedChannelListBySubscriber(String smartcard) {
		String result = "";
		try {

//			result = packagemasterRepository.getallChannellist(smartcard);

			SmartcardPackage sp = smartcardpackageRepository.getBySmartcard(smartcard);
			PackageMaster pm = packagemasterRepository.getById(sp.getPackageid());

			String channellistpack = getAllBasechannellist(pm.getReferenceid());
			String chan_addon = addonpackRepository.getAddonDetailsBySmartcard(smartcard);
			chan_addon = chan_addon.endsWith(",") ? chan_addon.substring(0, chan_addon.length() - 1) : chan_addon;
			String chan_alacarte = channelRepository.getAlacarteChannelsBySmartcard(smartcard);
			chan_alacarte = chan_alacarte.endsWith(",") ? chan_alacarte.substring(0, chan_alacarte.length() - 1)
					: chan_alacarte;

			System.out.println("channellistpack:" + channellistpack);
			System.out.println("chan_addon:" + chan_addon);
			System.out.println("chan_alacarte:" + chan_alacarte);

			result += channellistpack != null ? channellistpack : "0";
			result += chan_addon != null ? "," + chan_addon : ",0";
			result += chan_alacarte != null ? "," + chan_alacarte : ",0";

			System.out.println("getauhorisedchannelistbysubscriber:" + result);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		System.out.println("allauthorizedchannelist:" + result);
		return result;
	}

	public String getAllBasechannellist(int orderid) {
		String channels = "";
		try {
			System.out.println("orderid:" + orderid);
			Packages pack = packagesRepository.getByOrderid(orderid);
			if (pack != null) {
				channels = pack.getChannellist();
				System.out.println("channels:" + channels);
				if (channels.length() > 0 && channels != null) {

					channels = channels.endsWith(",") ? channels.substring(0, channels.length() - 1) : channels;
//					String addonchannel = "0";
//					String alacartechannel = "0";
//
//					addonchannel = addonpackRepository.getComboAddonChannel(orderid);
//					alacartechannel = channelRepository.getComboAlacarteChannel(orderid);
//
//					channels = channels + "," + addonchannel + "," + alacartechannel;

					channels = channels != null ? channels : "0";

//					System.out.println("addonchannel:"+addonchannel+"alacartechannel:"+alacartechannel);	
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in common class getAllBasechannellist:" + e.getMessage());

		}
		System.out.println("channels:" + channels);
		return channels;

	}

	public boolean channel_service_log(String smartcard, String intend_to, int castype, int sub_id) {
		boolean result = false;
		try {
			ChannelServiceLog ch = new ChannelServiceLog(intend_to, sub_id, smartcard, castype,
					getAuthorizedChannelListBySubscriber(smartcard), Dateformat.getcurrentdatetime());
			channelservicelogRepository.save(ch);
			if (ch != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in insert channel service log:" + e.getMessage());
		}
		return result;

	}

	public boolean subscriber_package_history_log(String smartcard, int package_id, String expiry_date, int castype,
			int sub_id) {
		boolean result = false;
		try {

			SubscriberPackageHistory sph = new SubscriberPackageHistory(sub_id,
					smartcardpackageRepository.getBySmartcard(smartcard).getPackageid(), package_id, castype, smartcard,
					Dateformat.getcurrentdatetime(), expiry_date);

			subscriberpackagehistoryRepository.save(sph);
			if (sph != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in insert subscriber package history:" + e.getMessage());
		}

		return result;
	}

	public boolean insert_package_log(int package_id, String expiry_date, String smartcard, int castype, int sub_id,
			String pack_name) {
		boolean result = false;
		try {

			PackageLog pl = new PackageLog(package_id, pack_name, sub_id, expiry_date,
					packagemasterRepository.getChannellist(smartcard), smartcard, castype,
					Dateformat.getCurrentDatetime());
			packagelogRepository.save(pl);

			if (pl != null) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class insert package log:" + e.getMessage());
		}
		return result;
	}

	public boolean subscriber_addonpackage_history_log(String smartcard, int addon_package_id, String expiry_date,
			int castype, int sub_id) {
		boolean result = false;
		try {
			AddonpackageMst am = addonpackagemstRepository.getBySmartcard(smartcard);
			System.out.println("am:" + am);
			int oldpackageid = am != null ? am.getPackageid() : 0;
			System.out.println("oldpackageid:" + oldpackageid);
			SubscriberAddonPackageHistory saph = new SubscriberAddonPackageHistory(sub_id, addon_package_id,
					oldpackageid, expiry_date, smartcard, castype, Dateformat.getcurrentdatetime());
			subscriberaddonpackhistoryRepository.save(saph);

			if (saph != null) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class insert addon package history:" + e.getMessage());
		}

		return result;
	}

	public boolean insert_addonpackage_log(String smartcard, int addon_package_id, String expiry_date, int castype,
			int sub_id, String addon_pack_name) {
		boolean result = false;
		try {
			int orderid = packagemasterRepository.getById(addon_package_id).getReferenceid();
			AddonPackage addon = addonpackRepository.getAddonpackageByOrderId(orderid);
			String channellist = addon != null ? addon.getAddon_channel_list() : "0";
//					addonpackRepository.getAddonChannellist(smartcard);
			if (channellist == null) {
				channellist = "0";
			}
			AddonpackageLog al = new AddonpackageLog(sub_id, addon_package_id, expiry_date, channellist,
					is.true_isactive, smartcard, addon_pack_name, castype, Dateformat.getcurrentdatetime());

			addonpackagelogRepository.save(al);
			if (al != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class insert addon package log:" + e.getMessage());
		}
		return result;

	}

	public boolean insert_addonpackage_mst(String smartcard, int addonpackage_id, String expiry_date, int castype,
			int sub_id, int referenceid, boolean is_recurring) {
		boolean result = false;
		try {
			String channellist = addonpackRepository.getChannellistByorderId(referenceid).getAddon_channel_list();
			if (channellist == null) {
				channellist = "0";
			}
			AddonpackageMst am = new AddonpackageMst(sub_id, addonpackage_id, is.initial_double_value, expiry_date,
					channellist, smartcard, castype, is_recurring, Dateformat.getcurrentdatetime());

			addonpackagemstRepository.save(am);
			result = true;
		} catch (Exception e) {
			System.out.println("Exception in common class insert addonpackage mst:" + e.getMessage());
		}
		return result;
	}

	public int getSubId_By_Smartcard(String smartcard) {
		int result = 0;
		try {
			SubscriberAccounts sa = subscriberaccountsRepository.getBySmartcard(smartcard);
			result = sa != null ? sa.getSubid() : 0;

		} catch (Exception e) {
			System.out.println("Exception in common class get sub id:" + e.getMessage());
		}
		return result;
	}

	public int getSubIdByMobileno(String mobileno) {
		int id = 0;
		try {
			id = subscribermstRepository.getSubIdByMobileno(mobileno);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public void alacarteInsert(String smartcard, int channel_id, String expiry_date, int castype,
			boolean is_recurring) {
		try {

			Alacarte a = new Alacarte(channel_id, smartcard, is.true_isactive, expiry_date, castype, is_recurring,
					Dateformat.getcurrentdatetime());
			alacarteRepository.save(a);

		} catch (Exception e) {
			System.out.println("Exception in common class insert alacarte:" + e.getMessage());
		}

	}

	public void alacartelogInsert(String smartcard, int product_id, String expiry_date, int castype) {
		try {
			AlacarteLog al = new AlacarteLog(expiry_date, String.valueOf(product_id), smartcard, castype,
					Dateformat.getcurrentdatetime());
			alacartelogRepository.save(al);

		} catch (Exception e) {
			System.out.println("Exception in common class alacarte log insert:" + e.getMessage());
		}
	}

	public void alcarteHistory(String smartcard, int product_id, String expiry_date, int castype) {

		try {

			Alacarte alc = alacarteRepository.getLastAlacarte(smartcard);
			int oldproductid = 0;
			if (alc != null) {
				oldproductid = alc.getChannelid();
			}
			AlacarteHistory al = new AlacarteHistory(expiry_date, String.valueOf(oldproductid),
					String.valueOf(product_id), smartcard, castype, Dateformat.getcurrentdatetime());
			alacartehistoryRepository.save(al);

		} catch (Exception e) {
			System.out.println("Exception in common class insert alacarte history:" + e.getMessage());
		}
	}

	public boolean update_package_log(int package_id, String expiry_date, String smartcard) {
		boolean result = false;
		try {
			Integer maxdid = packagelogRepository.getMaxId(smartcard);
			PackageLog pl = packagelogRepository.getId(maxdid);
			pl.setExpirydate(expiry_date);
			pl.setUpdateddate(Dateformat.getcurrentdatetime());
			packagelogRepository.save(pl);
			result = pl != null;
//			if (packagelogRepository.updatepackexpirydate(expiry_date, maxid) > 0) {
//				result = true;
//			}

		} catch (Exception e) {
			System.out.println("Exception in common class update package log:" + e.getMessage());
		}
		return result;
	}

	public List<Integer> getexistingActiveaddonpackage_idlist(String smartcard) {
		List<Integer> list = new ArrayList<>();
		try {
			list = packagemasterRepository.getallAddonPackages_id(smartcard);

		} catch (Exception e) {
			System.out.println("Exception in common class get existing addon package id:" + e.getMessage());
		}
		return list;

	}

	public boolean update_addonpackage_mst(String smartcard, int addonpackage_id, String expiry_date,
			boolean is_recuring) {
		boolean result = false;
		try {
			if (addonpackagemstRepository.update_Expirydate(smartcard, expiry_date, is_recuring, addonpackage_id) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update addonpackage mst:" + e.getMessage());
		}
		return result;
	}

	public boolean update_addon_package_log(int addon_package_id, String expiry_date, String smartcard) {
		boolean result = false;
		try {

			Integer maxid = addonpackagelogRepository.getMaxId(smartcard, addon_package_id);
			maxid = maxid != null ? maxid : 0;
			AddonpackageLog al = addonpackagelogRepository.getByid(maxid);
			al.setExpirydate(expiry_date);
			al.setUpdateddate(Dateformat.getcurrentdatetime());
			addonpackagelogRepository.save(al);
			result = al != null;

		} catch (Exception e) {
			System.out.println("Exception in common class update addon package log:" + e.getMessage());
		}
		return result;
	}

	public List<Integer> getalacarte_channellist(String smartcard) {
		List<Integer> result = new ArrayList<>();
		try {
			result = alacarteRepository.getalacarte_channellist(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class alacarte channellist" + e.getMessage());
		}
		return result;
	}

	public void alacarteUpdate(String smartcard, int channelid, String expiry_date, boolean is_recuring) {

		try {
			Alacarte a = alacarteRepository.getAlacarte(smartcard, channelid);
			a.setExpirydate(expiry_date);
			a.setIsrecurring(is_recuring);
			alacarteRepository.save(a);

//			alacarteRepository.updatealacarte(expiry_date, smartcard, is_recuring, channelid);

		} catch (Exception e) {
			System.out.println("Exception in common class alacarteUpdate:" + e.getMessage());
		}

	}

	public void alacartelogUpdate(String smartcard, int channelid, String expiry_date) {
		try {
			Integer maxid = alacartelogRepository.getsmartcard_alacrate_max_id(smartcard, channelid);
			int max = 0;
			if (maxid != null) {
				max = maxid;
			}
			AlacarteLog al = alacartelogRepository.getAlacartelog(max);
			al.setExpirydate(expiry_date);
			al.setSmartcard(smartcard);
			al.setUdpateddate(Dateformat.getCurrentDatetime());
			alacartelogRepository.save(al);

//			alacartelogRepository.alacarte_log_update(expiry_date, smartcard, max, channelid);

		} catch (Exception e) {
			System.out.println("Exception in common class update alacarte log:" + e.getMessage());
		}
	}

	public boolean dectivation_log(String intend_to, String smartcard, int package_id, int castype, int sub_id) {
		boolean result = false;
		try {
			System.out.println("packageid****common class" + package_id);
			PackageMaster pm = packagemasterRepository.getById(package_id);
			if (pm != null) {
				DeactivationLog dl = new DeactivationLog(intend_to, is.deactivation_servicetype, package_id,
						pm.getProductname(), sub_id, smartcard, castype, Dateformat.getcurrentdatetime());

				deactivationlogRepository.save(dl);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class deactivation log:" + e.getMessage());
		}

		return result;
	}

//	public boolean updatereplacestatus(String smartcard) {
//		boolean result = false;
//		try {
//
//			if (subscriberaccountsRepository.updatereplacestatus(smartcard) > 0) {
//				result = true;
//			}
//
//		} catch (Exception e) {
//			System.out.println(
//					"Exception in common class update replace status of subscriber accounts:" + e.getMessage());
//		}
//		return result;
//	}

	public boolean update_replacedefective_smartcard_allocation(String smartcard, String boxid) {
		boolean flag = false;
		try {

			if (smartcardallocationRepository.updatedefectivesmartcard(smartcard, boxid, is.false_isdefective,
					is.true_isallocated, is.false_deallocated) > 0) {
				flag = true;
			}

		} catch (Exception e) {
			System.out.println(
					"Exception in common class update replace defective smartcard allocation:" + e.getMessage());
		}
		return flag;
	}

	public double customer_amount_calculation(int days, int package_id) { // for customer price
		double amount = 0.00;
		try {

			if (package_id != 0) {
				PackageMaster pm = packagemasterRepository.getById(package_id);

				double product_rate = 0.00;
				double tax = 0.00;
				double selling_price = 0.00;
				if (pm != null) {
					product_rate = pm.getRate().doubleValue();
					tax = pm.getTax();
					selling_price = product_rate + tax;
				}

				double day_amount = selling_price / 30;
				amount = days * day_amount;
				amount = Double.valueOf(df2.format(amount));
			}
		} catch (Exception e) {
			System.out.println("Exception in customer amount calculation:" + e.getMessage());
		}

		return amount;
	}

	public double amount_calculationbytype(int days, int refernece_id, int castye, int type) { // lco price
		double amount = 0.00;
		DecimalFormat df2 = new DecimalFormat(".##");
		try {
			PackageMaster pm = packagemasterRepository.getByReferenceIdCastype(refernece_id, castye, type);

			double product_rate = pm.getRate().doubleValue();
			double tax = pm.getTax();
			double lco_commision = pm.getLcocommission();
			double selling_price = product_rate + tax;
			double buying_price = selling_price - lco_commision;

			double day_amount = buying_price / 30;
			amount = days * day_amount;
			amount = Double.valueOf(df2.format(amount));
		} catch (Exception e) {
			System.out.println("Exception in common class get amount callculation by pacakge type:" + e.getMessage());
		}

		return amount;
	}

	public double amount_calculation(int days, int package_id) { // for lco
		double amount = 0.00;
		DecimalFormat df2 = new DecimalFormat(".##");
		try {

			if (package_id != 0) {
				PackageMaster pm = packagemasterRepository.getById(package_id);

				double product_rate = 0.00;
				double tax = 0.00;
				double lco_commision = 0.00;
				if (pm != null) {
					product_rate = pm.getRate().doubleValue();
					tax = pm.getTax();
					lco_commision = pm.getLcocommission();
				}

				double selling_price = product_rate + tax;
				double buying_price = selling_price - lco_commision;

				double day_amount = buying_price / 30;
				amount = days * day_amount;

				amount = Double.valueOf(df2.format(amount));

			}
		} catch (Exception e) {
			System.out.println("Exception in common class amount calculation:" + e.getMessage());
		}

		return amount;
	}

	public static String getcurrentdatetime() {
		String currentdatetime = "";
		try {
			Date d = new Date();
			SimpleDateFormat formats = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			currentdatetime = formats.format(d);

		} catch (Exception e) {
			System.out.println("Exception C86" + e.getMessage());
		}
		return currentdatetime;
	}

	public boolean isaddonpackageused(String smartcard, int package_id) {
		boolean result = false;
		try {
			if (addonpackagemstRepository.get_count_smartcard_packid(smartcard, package_id) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class check addon used or not:" + e.getMessage());
		}
		return result;
	}

	public List<SmartcardPackage> getallactiveAddonpackdetails(String smartcard, int package_id, int castype) { // active
		List<SmartcardPackage> list = new ArrayList<>();
		try {
			list = smartcardpackageRepository.getallAddonProduct_details(smartcard, package_id, castype, pt.addontype);

		} catch (Exception e) {
			System.out.println("Exception in common class getall active addon package details:" + e.getMessage());
		}
		return list;

	}

	public List<Integer> getcasproductlist(List<Integer> channellist, int castype) {
		List<Integer> casproductlist = new ArrayList<>();
		try {
			String channel_list = "";

			for (Integer i : channellist) {
				channel_list += i + ",";

			}
			if (channel_list.length() > 0) {

				channel_list = channel_list.substring(0, channel_list.length() - 1);

			} else {
				channel_list = "0";
			}
			casproductlist = packagemasterRepository.getCasproductidlist(channel_list, castype, pt.alacartetype);

		} catch (Exception e) {
			System.out.println("Exception in common class cas product list:" + e.getMessage());
		}
		return casproductlist;
	}

	public boolean alacarteUsed(String smartcard, int product_id) {
		boolean flag = false;
		try {
			Integer count = alacarteRepository.alacartUsed(smartcard, String.valueOf(product_id));

			if (count != null && count == 1) {
				flag = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class check alacarte used:" + e.getMessage());
		}
		return flag;
	}

	public List<SmartcardPackage> getallactiveAlacartepackdetails(String smartcard, int package_id, int castype) { // active
		List<SmartcardPackage> list = new ArrayList<>();
		try {
			list = smartcardpackageRepository.getallAlacarteProduct_details(smartcard, package_id, castype,
					pt.alacartetype);

		} catch (Exception e) {
			System.out.println("Exception in common class get all alacarte product details:" + e.getMessage());
		}
		return list;

	}

	public List<SmartcardPackage> getallactiveBasepackdetailsforabv(String smartcard, int castype) { // active
		List<SmartcardPackage> list = new ArrayList<>();
		try {
			list = smartcardpackageRepository.getallBaseProduct_details(smartcard, castype, pt.basetype);

		} catch (Exception e) {
			System.out.println("Exception in common class get all active base details:" + e.getMessage());
		}
		return list;

	}

	public String getexpiry_date_Addonpackage(String smartcard, int package_id) {
		String result = "";
		try {
			result = addonpackagemstRepository.getBySubId_PackageId(smartcard, package_id).getExpirydate();

		} catch (Exception e) {
			System.out.println("Exception in common class get expiry date:" + e.getMessage());
		}
//	        System.out.println("expiry==" + result);
		return result;
	}

	public String validateSmartcardLength(String smartcard) {
		if (smartcard.length() == 16) {
			String withoutLastDigit = smartcard.substring(0, smartcard.length() - 1);
			return withoutLastDigit.substring(7, withoutLastDigit.length());
		}
		return smartcard;
	}

	public int checkisallocatedtoOperator(String smartcard) {
		int count = 0;
		try {
			count = smartcardallocationRepository.getCountBySmartcard(smartcard);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return count;
	}

	public boolean checkisallocatedtosub(String smartcard, int opid) {
		boolean res = false;
		try {
			Long val = smartcardallocationRepository.checkisallocatedtosub(smartcard, opid);
			res = val != null && val != 0;
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return res;
	}

	public boolean checksmartcardnew(String smartcard) {
		boolean result = false;
		try {
			int count = subscriberaccountsRepository.checksmartcardnew(smartcard);
			System.out.println("count:" + count);

			if (count == 1) {
				result = true;
			}
		} catch (Exception e) {
			result = false;
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int checkMobileno(String mobileno) {
		int count = 0;
		try {
			count = subscribermstRepository.getCountByMobile(mobileno);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return count;
	}

	public int getAreaIdByareanameopid(String areaname, int opid) {
		int id = 0;
		try {
			Integer ids = areamstRepository.getAreaidByArenameOpid(areaname, opid);

			if (ids == null) {
				AreaMst a = new AreaMst(areaname, opid, is.true_isactive, Dateformat.getCurrentDatetime(), is.pincode);
				areamstRepository.save(a);
				id = areamstRepository.getAreaidByArenameOpid(areaname, opid);
			}
		} catch (Exception e) {
			System.out.println("Exception in common class getAreaIdByareanameopid:" + e.getMessage());
		}

		return id;
	}

	public int getStreetIdByStreetnameAreaid(String streetname, int areaid) {
		Integer id = 0;
		try {
			id = streetmstRepository.getStreetIdByStreetnameAreaid(streetname, areaid);
			if (id == null) {
				StreetMst sm = new StreetMst(streetname, areaid, is.true_isactive, Dateformat.getcurrentdatetime());
				streetmstRepository.save(sm);
				id = streetmstRepository.getStreetIdByStreetnameAreaid(streetname, areaid);

			}
		} catch (Exception e) {
			System.out.println("Exception in getStreetIdByStreetnameAreaid:" + e.getMessage());
		}
		return id;
	}

	public StreetMst getOneStreetbyoperatorid(int opid) {
		StreetMst sm = new StreetMst();
		try {
			sm = streetmstRepository.getByOpid(opid);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return sm;
	}

	public String uploadFileCommon(MultipartFile file, int type) {
		String result;

		try {
			// Validate input
			if (file == null || file.isEmpty()) {
				return "Please select a valid file";
			}

			// Determine upload directory based on type
			String path = getUploadDirectory(type);

			// Create directory if it doesn't exist
			File directory = new File(path);
			if (!directory.exists()) {
				System.out.println("Directory created at: " + path);
				directory.mkdirs();
			} else {
				System.out.println("Directory already exists: " + path);
			}

			// Log content type
			System.out.println("Uploaded file content type: " + file.getContentType());

			// Validate file extension
			String originalFilename = file.getOriginalFilename().toLowerCase();
			String mimeType = file.getContentType();
			String filename = file.getOriginalFilename().toLowerCase();

			if (!(filename.endsWith(".xls") || filename.endsWith(".xlsx"))
					|| !(mimeType.equals("application/vnd.ms-excel")
							|| mimeType.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))) {
				return "Please upload a valid Excel file";
			}
			result = upload(file, type);

//	        if (originalFilename.endsWith(".xlsx") || originalFilename.endsWith(".xls") || originalFilename.endsWith(".csv")) {
//	            System.out.println("Starting file upload...");
////	            result = saveFile(file, path);
//	          
//	        } else {
//	            return "Please select a valid file";
//	        }

		} catch (Exception e) {
			System.out.println("Exception during file upload: " + e.getMessage());
			result = "Upload failed: " + e.getMessage();
		}

		return result;
	}

	private String getUploadDirectory(int type) {
		switch (type) {
		case 1:
			return "/var/www/html/bulk_activation";
		case 2:
			return "/var/www/html/bulk_deactivation";
		case 3:
			return "/var/www/html/bulk_addon_activation";
		case 4:
			return "/var/www/html/bulk_alacarte_activation";
		case 5:
			return "/var/www/html/bulk_Addon_Remove";
		case 6:
			return "/var/www/html/bulk_Alacarte_Remove";
		case 7:
			return "/var/www/html/bulk_Update_subscription";
		case 8:
			return "/var/www/html/bulk_Update_basechange";
		case 9:
			return "/var/www/html/bulk_Cancel_subscription";
		case 10:
			return "/var/www/html/bulk_Lco_Change";
		case 11:
			return "/var/www/html/bulk_package_updation";
		case 12:
			return "/var/www/html/bulk_smartcard_refresh";
		case 13:
			return "/var/www/html/bulk_operator_creation";
		case 14:
			return "/var/www/html/reconcialiation_report";
		case 15:
			return "/var/www/html/operator_photo";
		case 16:
			return "/var/www/html/subscriber_photo";
		default:
			return "/home/user/RSMS_XL";
		}
	}

//	public String uploadFileCommon(MultipartFile file, int type) {
//		String result = "";
//		try {
//
//			String path = "";
//			if (file != null) {
//				if (type == 1)// activation
//				{
//					path = "/var/www/html/bulk_activation";
//				} else if (type == 2)// deactivation
//				{
//					path = "/var/www/html/bulk_deactivation";
//				} else if (type == 3)// addon activation
//				{
//					path = "/var/www/html/bulk_addon_activation";
//				} else if (type == 4)// alacarte activation
//				{
//					path = "/var/www/html/bulk_alacarte_activation";
//				} else if (type == 5)// addon remove
//				{
//					path = "/var/www/html/bulk_Addon_Remove";
//				} else if (type == 6)// alacarte remove
//				{
//					path = "/var/www/html/bulk_Alacarte_Remove";
//				} else if (type == 7)// subscription extend
//				{
//					path = "/var/www/html/bulk_Update_subscription";
//				} else if (type == 8) {// base change
//
//					path = "/var/www/html/bulk_Update_basechange";
//				} else if (type == 9)// cancel subscription optype 9
//				{
//					path = "/var/www/html/bulk_Cancel_subscription";
//				} else if (type == 10) {// bulk lco transfer optype is 10
//					path = "/var/www/html/bulk_Lco_Change";
//				} else if (type == 11)// package updation
//				{
//					path = "/var/www/html/bulk_package_updation";
//				} else if (type == 12)// bulk refresh
//				{
//					path = "/var/www/html/bulk_smartcard_refresh";
//				} else if (type == 13)// bulk operator creation
//				{
//					path = "/var/www/html/bulk_operator_creation";
//				} else if (type == 14) {
//					path = "/var/www/html/reconcialiation_report";
//				}
//
//				else {
//					path = "/home/user/RSMS_XL";
//				}
//				File dirchecking = new File(path);
//				if (!dirchecking.exists()) {
//					System.out.println("directory created");
//					dirchecking.mkdirs();
//				} else {
//					System.out.println("Already Created");
//				}
//				System.out.println("contenttype:" + file.getContentType());
//				// validate file type
//				if (file.getOriginalFilename().endsWith(".xlsx") || file.getOriginalFilename().endsWith(".xls")
//						|| file.getOriginalFilename().endsWith(".csv")) {
////					if (opid != 0) {
////						System.out.println("file.getFileName(): " + file.getName() + ", opid: " + opid + ", opid: "
////								+ opid + ", upload: " + isinsert);
////						// save file to desired path
//					System.out.println("fileuploadstart***");
//					result = upload(file, type);
////
////					} else {
////						
////						return ResponseEntity.badRequest().body(new MessageResponse("Please select operatorid"));
////					}
//
//				} else {
//					result = "Please select a valid file";
////					return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));
//				}
//
//			} else {
//				result = "Please select a valid file";
////				return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));
//			}
//
//		} catch (Exception e) {
//			result = e.getMessage();
//			System.out.println("Exception:" + e.getMessage());
//		}
////		if (result.contains("Success")) {
////			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
////		} else {
////			return ResponseEntity.badRequest().body(new MessageResponse(result));
////		}
//		return result;
//
//	}

	private String upload(MultipartFile file, int type) {
		String result = "";
		try {
			String fileName = file.getOriginalFilename();
			String uploadDir = "";
			if (type == 1) {
				uploadDir = "/var/www/html/bulk_activation";
			} else if (type == 2) {
				uploadDir = "/var/www/html/bulk_deactivation";
			} else if (type == 3) {
				uploadDir = "/var/www/html/bulk_addon_activation";
			} else if (type == 4) {
				uploadDir = "/var/www/html/bulk_alacarte_activation";
			} else if (type == 5) {
				uploadDir = "/var/www/html/bulk_Addon_Remove";
			} else if (type == 6) {
				uploadDir = "/var/www/html/bulk_Alacarte_Remove";
			} else if (type == 7)// subscription extend
			{
				uploadDir = "/var/www/html/bulk_Update_subscription";
			} else if (type == 8) {// base change
				uploadDir = "/var/www/html/bulk_Update_basechange";
			} else if (type == 9) {// cancel subscription optype will be 9
				uploadDir = "/var/www/html/bulk_Cancel_subscription";
			} else if (type == 10) {// bulk lco transfer optype is 10
				uploadDir = "/var/www/html/bulk_Lco_Change";
			} else if (type == 11)// package updation
			{
				uploadDir = "/var/www/html/bulk_package_updation";
			} else if (type == 12)// bulk refresh
			{
				uploadDir = "/var/www/html/bulk_smartcard_refresh";
			} else if (type == 13)// bulk operator creation
			{
				uploadDir = "/var/www/html/bulk_operator_creation";
			} else if (type == 14) {
				uploadDir = "/var/www/html/reconcialiation_report";
			} else if (type == 15) {
				uploadDir = "/var/www/html/operator_photo";
			} else if (type == 16) {
				uploadDir = "/var/www/html/subscriber_photo";
			}

			else {
				uploadDir = "/home/user/RSMS_XL";
			}
			String filepath = uploadDir + "/" + fileName;
			result = saveFile(uploadDir, fileName, file);
			if (result.contains("Success")) {
				result = filepath;
			}
			System.out.println("upload result:" + result);
		} catch (IOException e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	private static String saveFile(String uploadDir, String fileName, MultipartFile multipartFile) throws IOException {

		String result = "";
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
				result = "file uploaded Successfully";
			} catch (IOException e) {
				// logger.warning("Can't set permission '" + perm + "' to " + dir.getPath());
				e.printStackTrace();
				result = e.getMessage();
			}

		} catch (IOException ioe) {
			result = ioe.getMessage();
			System.out.println("savefileresult:" + result);
			throw new IOException("Could not save  file: " + fileName, ioe);
		}
		return result;
	}

	public double getPerDayCustomerAmountByDays(String packageid, int days) {
		double customer_amount = 0.0;
		try {
			customer_amount = packagemasterRepository.perDayCustomerAmountByDays(packageid, days);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return customer_amount;
	}

	public double getPerdayCustomerAmountWithoutBase(String channelist, int days) {
		double result = 0.0;
		try {
			result = packagemasterRepository.getPerDayCustomerAmountWithoutBase(channelist, days);
		} catch (Exception e) {
			System.out.println("Exception in common class get perday customer amount without base:" + e.getMessage());
		}
		return result;
	}

	public double getPerdayMsoAmountWithoutBase(String channelist, int days, int checksublcorate) {
		double result = 0.0;
		try {
			if (checksublcorate == 1) {
				result = packagemasterRepository.getPerDatMsoamountWithoutBase(channelist, days);
			} else {
				result = packagemasterRepository.getPerDayCustomerAmountWithoutBase(channelist, days);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get perday customer amount without base:" + e.getMessage());
		}
		return result;
	}

	public int getPlanDays(Integer plan) {
		int days = 0;
		try {
			if (plan != null) {
				days = packageplanRepository.getPackagePlan(plan).getDays();
			} else {
				days = 0;
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return days;
	}

	public AmountCalculationByPlan getAmountCalculationByPlan(int plantype, String packageid, String plan, int type,
			String expirydate, String smartcard) {
		System.out.println("pacakgeid:" + packageid);
		AmountCalculationByPlan amountcalc = new AmountCalculationByPlan();
		if (packageid == null || packageid.trim().isEmpty()) {
			throw new IllegalArgumentException("Package ID cannot be null or empty.");
		}

		try {
			// Remove trailing comma if exists
			packageid = packageid.endsWith(",") ? packageid.substring(0, packageid.length() - 1) : packageid;

			System.out.println("pacakgeid:" + packageid);

			double dayPerView = packagemasterRepository.findSumCustomerAmount(packageid);
			System.out.println(
					"plan:" + plan + "plantype:" + plantype + "expirydate:" + expirydate + "dayperview:" + dayPerView);
			MsoMaster mso = getMsoMaster();
			int emidays = 0;
			switch (plantype) {
			case 1: {
				int daysForPlanType1 = getPlanDays(Integer.parseInt(plan));
				System.out.println("daysforplantype1:" + daysForPlanType1);
				double amountForPlanType1 = dayPerView * daysForPlanType1;
				int viewableDays = (int) Math.round(amountForPlanType1 / dayPerView);
				amountcalc.setAmount(amountForPlanType1);
				amountcalc.setDays(daysForPlanType1);
				amountcalc.setViewabledays(viewableDays);
				amountcalc.setDayperview(dayPerView);
				amountcalc.setEmidays(daysForPlanType1);
				System.out.println("days:" + amountcalc.getDays() + "dayperview:" + amountcalc.getDayperview()
						+ "viewabledays:" + amountcalc.getViewabledays());
				break;
			}

			case 2: {
				String currentDate = Dateformat.getcurrentdatesnew();
				double amountForPlanType2 = 0.00;
				int daysForPlanType2 = 0;
				int viewableDays = 0;
				String check_date = "";
				System.out.println("expirydate:" + expirydate);
				if (expirydate != null && !expirydate.equals("")) {
					if (is_not_expired(expirydate + " 00:00:00")) {
						check_date = Dateformat.convertdate(expirydate) + " 00:00:00";
					} else {
						check_date = Dateformat.getcurrentdatesnew();
					}
					int days = get_days(plan + " 00:00:00", check_date);// future
																		// date
					if (!checkSmartcardExpiryStatus(smartcard)) {
						days = days + 1;
					}
					daysForPlanType2 = days;
					amountForPlanType2 = dayPerView * days;
					emidays = days + 1;
					viewableDays = (int) Math.round(amountForPlanType2 / dayPerView);
				} else {
					System.out.println("dateoption:");
					plan = plan + " 00:00:00";
					System.out.println("plan:" + plan);
					daysForPlanType2 = get_days(plan, currentDate);
					amountForPlanType2 = dayPerView * (daysForPlanType2 + 1);
					viewableDays = (int) Math.round(amountForPlanType2 / dayPerView);
					System.out.println("dateoption days:" + daysForPlanType2 + "amount:" + amountForPlanType2
							+ "viewableDays:" + viewableDays);
				}

				amountcalc.setAmount(amountForPlanType2);
				amountcalc.setDays(daysForPlanType2);
				amountcalc.setViewabledays(viewableDays);
				amountcalc.setDayperview(dayPerView);
				amountcalc.setEmidays(emidays);
				break;
			}
			case 3: {
				int viewableDays = 0;
				int daysForPlanType3 = 0;
				double amountForPlanType3 = 0.00;

				if (mso.isCalendarrecharge()) {
					System.out.println("calendarrecharge*************");
					if (expirydate != null && !expirydate.equals("")) {

						expirydate = Dateformat.ymdhmss(expirydate);
						DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
						if (!checkSmartcardExpiryStatus(smartcard)) {
							expirydate = Dateformat.getCurrentDatetime();
						}
						System.out.println("calendarrecharge***********expriydate**" + expirydate);
						LocalDate expiryDate = LocalDate.parse(expirydate, formatter);
						daysForPlanType3 = expiryDate.lengthOfMonth();
						amountForPlanType3 = dayPerView * daysForPlanType3;
						System.out.println("calendarrecharge*************days:" + daysForPlanType3 + "daypervie"
								+ dayPerView + "amountForPlanType3" + amountForPlanType3);
						emidays = daysForPlanType3 + 1;
						viewableDays = (int) Math.round(amountForPlanType3 / dayPerView);

					} else {

						LocalDate today = LocalDate.now();
//						Month currentMonth = today.getMonth();
						daysForPlanType3 = today.lengthOfMonth();

						amountForPlanType3 = dayPerView * (daysForPlanType3);
						System.out.println("dayss:" + daysForPlanType3 + "dayperview" + dayPerView
								+ "amountforplantype3" + amountForPlanType3);
						viewableDays = (int) Math.round(amountForPlanType3 / dayPerView);

					}

				} else {

					if (expirydate != null && !expirydate.equals("")) {
						System.out.println("expirydate:" + expirydate);
						if (!checkSmartcardExpiryStatus(smartcard)) {
							expirydate = Dateformat.getCurrentDatetime();
						}
						String check_date = Dateformat.convertdate(expirydate) + " 00:00:00";
						System.out.println("checkdate:" + check_date);
						int days = get_days(Dateformat.converttodatetodate(expirydate), check_date);
						System.out.println("dayss:" + days);
						if (!checkSmartcardExpiryStatus(smartcard)) {
							days = days + 1;
						}
						daysForPlanType3 = days;
						amountForPlanType3 = dayPerView * days;
						emidays = days + 1;
						viewableDays = (int) Math.round(amountForPlanType3 / dayPerView);

					} else {
						String todayDate = Dateformat.getcurrentdatesnew();
						System.out.println("todayDate:" + todayDate);
						daysForPlanType3 = get_days(Dateformat.converttodatetodate(Dateformat.getcurrentdate_ymd()),
								todayDate);
						amountForPlanType3 = dayPerView * (daysForPlanType3 + 1);
						viewableDays = (int) Math.round(amountForPlanType3 / dayPerView);

					}

				}
				amountcalc.setAmount(amountForPlanType3);
				amountcalc.setDays(daysForPlanType3);
				amountcalc.setViewabledays(viewableDays);
				amountcalc.setDayperview(dayPerView);
				amountcalc.setEmidays(emidays);
				break;
			}

			case 5:// bulk firsttime activation
				double amount = getPerDayCustomerAmountByDays(String.valueOf(packageid), Integer.valueOf(plan));

				double newDayPerView = getPerdayCustomerAmount(String.valueOf(packageid));

				int viewableDays = (int) Math.round(amount / newDayPerView);
				amountcalc.setAmount(amount);
				amountcalc.setDays(Integer.parseInt(plan));
				amountcalc.setViewabledays(viewableDays);
				amountcalc.setDayperview(newDayPerView);

				break;

			default:
				break;
//				throw new IllegalArgumentException("Invalid plantype: " + plantype);
			}

		} catch (Exception e) {
			// Consider using a logging framework
			System.err.println("Exception in common class get amount calculation by plan: " + e.getMessage());
			e.printStackTrace();
		}
		System.out.println("amount calculation ****************:" + amountcalc.getAmount() + "days:"
				+ amountcalc.getDays() + "daysperview:" + amountcalc.getDayperview());
		return amountcalc;

	}

	public String getUseAgentRemarksByRole(int role, int type) {
		String remarks = "";
		try {

			remarks = ar.getUseAgentRemarksByRole(role, type);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return remarks;
	}

	public int get_days(String fromdate, String todate) {
		int days = 0;
		try {
			System.out.println("fromdate:*****" + fromdate + "todate:" + todate);
			SimpleDateFormat myFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date datefrom = myFormat.parse(fromdate);// giendate
			Date dateto = myFormat.parse(todate); // Expiry_date or current date
			System.out.println("dateform**:" + datefrom + "dateto:**" + dateto);
			long difference = datefrom.getTime() - dateto.getTime();
			System.out.println("difference**:" + difference);
			days = (int) (difference / (1000 * 60 * 60 * 24));
			System.out.println("in daussssss***" + days);
		} catch (Exception e) {
			System.out.println("Exception in getdays:" + e.getMessage());
		}

		return days;
	}

	public boolean checkSmartcardStatus(String smartcard) {
		boolean result = false;
		try {
			Integer count = subscriberaccountsRepository.checkSmartcardStatus(smartcard);
			if (count == 1 && count != null) {
				result = true;
			}

		} catch (Exception e) {
			result = false;
			System.out.println("Exception in check smartcard status:" + e.getMessage());
		}
		return result;
	}

	public int getIdByRoleName(String role) {
		int id = 0;
		try {
			id = roleRepository.findByName(role);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

//	public smartcardRecharge getsmartcardinfo(String smartcard) {
//		smartcardRecharge smartinfo = new smartcardRecharge();
//		try {
//			if (smartcardrechargeRepository.existsBySmartcard(smartcard)) {
//				smartinfo = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
//			} else {
//				smartcardRechargeInsertNew(smartcard);
//				smartinfo = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
//			}
//		} catch (Exception e) {
//			System.out.println("exception in common class getsmartcard info" + e.getMessage());
//		}
//		return smartinfo;
//	}
//
//	public void smartcardRechargeInsertNew(String smartcard) {
//		try {
//			smartcardRecharge sr1 = new smartcardRecharge();
//
//			SubscriberAccountsDTO subacc = getSubscriberAccount(smartcard);
//			MsoMaster msoMaster = msomasterRepository.getMsoMasterDetails();
//
//			String currentDate = Dateformat.getCurrentDatetime();
//			SmartcardRechargeDTO newPackageInfo = null;
//			double lastRechargeAmount = 0.0;
//			double dayPerView = 0;
//			int remainingDays = 0;
//			String expiryDate = currentDate;
//			String newAlacarte = "0";
//			String newAddon = "0";
//			int newBase = 0;
//			String oldAlacarte = "0";
//			String oldAddon = "0";
//			String remarks = "Firstime Card insert";
//			String lastRechargeDate = currentDate;
//
//			List<smartcardRecharge> activeProductList = new ArrayList<>();
//			int smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
//			if (smartcardStatus != 0) {
//				subacc = subscriberaccountsRepository.getCardDetailStatus(smartcard);
//				expiryDate = subacc.getExpiryDate();
//				String activeProductListStr = getActiveProductListStr(smartcard);
//				activeProductListStr = activeProductListStr.replaceAll(",$", ""); // ends with comma
//				newPackageInfo = smartcardrechargeRepository.getBaseAddonAlacarte(activeProductListStr);
//				dayPerView = packagemasterRepository.findSumCustomerAmount(activeProductListStr);
//				remainingDays = Dateformat.DifferentBetweenTwoDates(currentDate, expiryDate);
//				newBase = Integer.parseInt(newPackageInfo.getBase());
//				if (Dateformat.is_not_expierd(expiryDate)) {
//					newAlacarte = "," + newPackageInfo.getAlacarte() + ",";
//					newAddon = "," + newPackageInfo.getAddon() + ",";
//				} else {
//					oldAddon = "," + newPackageInfo.getAlacarte() + ",";
//					oldAlacarte = "," + newPackageInfo.getAddon() + ",";
//				}
//				if (subacc.getStatus() == 2) {
//					newBase = 0;
//				}
//				lastRechargeDate = subacc.getUpdatedDate();
//				remarks = "Existing card Firstime insert";
//			}
//
//			lastRechargeAmount = packagemasterRepository.getCustomerAmount(newPackageInfo.getBase());
//			double balance = (remainingDays * dayPerView);
//
//			populateSmartcardRecharge(sr1, smartcard, subacc, dayPerView, expiryDate, newBase, newAddon, newAlacarte,
//					oldAddon, oldAlacarte, remarks, lastRechargeDate, lastRechargeAmount, balance, msoMaster);
//
//			smartcardrechargeRepository.save(sr1);
//		} catch (Exception e) {
//			System.err.println("common class smartcard recharge insert new" + e.getMessage());
//		}
//	}

	public SubscriberAccountsDTO getSubscriberAccount(String smartcard) {
		int smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
		System.out.println("smartcardstatus:" + smartcardStatus);
		if (smartcardStatus != 0) {
			return subscriberaccountsRepository.getCardDetailStatus(smartcard);
		} else {
//			System.out.println(
//					"subscriberaccountsdata:" + subscriberaccountsRepository.getCardDetailNewStatus(smartcard));
			return subscriberaccountsRepository.getCardDetailNewStatus(smartcard);
		}
	}

	public int getSubiforLcotransfer(String smartcard) {
		int result = 0;
		try {

			BigInteger subid = smartcardrechargeRepository.getBysubid(smartcard);
			result = subid.intValue();
			System.out.println("result:" + result);

		} catch (Exception e) {
			System.out.println("Exception in getSubiforLcotransfer:" + e.getMessage());
			result = 0;
		}
		return result;
	}

	public String getActiveProductListStr(String smartcard) {
		try {
			int castype = subscriberaccountsRepository.findByCastype(smartcard);
			List<PackageMasterDTO> activeProductList = packagemasterRepository
					.getCardActiveProductIdListOldRecord(smartcard, castype);
			return activeProductList.stream().map(dto -> String.valueOf(dto.getId())) // Convert Integer to String
					.collect(Collectors.joining(","));
		} catch (Exception e) {
			System.out.println("Error occurred while getting active product list: " + e.getMessage());
			return "0";
		}
	}

//	public void populateSmartcardRecharge(smartcardRecharge sr1, String smartcard, SubscriberAccountsDTO subacc,
//			double dayPerView, String expiryDate, int newBase, String newAddon, String newAlacarte, String oldAddon,
//			String oldAlacarte, String remarks, String lastRechargeDate, double lastRechargeAmount, double balance,
//			MsoMaster msoMaster) {
//		sr1.setOldDayPerView(dayPerView);
//		sr1.setSmartcard(smartcard);
//		sr1.setSubId(subacc.getSubid());
//		sr1.setOperatorId(subacc.getOpid());
//		sr1.setNewDayPerView(dayPerView);
//		sr1.setUserAgent(1);
//		sr1.setRemarks1(remarks);
//		sr1.setNewExpiryDate(expiryDate);
//		sr1.setOldBase(0);
//		sr1.setCastype(subacc.getCastype());
//		sr1.setOldAddon(oldAddon);
//		sr1.setOldAlacarte(oldAlacarte);
//		sr1.setNewBase(newBase);
//		sr1.setNewAddon(newAddon);
//		sr1.setNewAlacarte(newAlacarte);
//		sr1.setRechargeAmount(0);
//		sr1.setOldBalance(0);
//		sr1.setNewBalance(balance);
//		sr1.setSubRmn(subacc.getMobile());
//		sr1.setOpContact(subacc.getLcocontact());
//		sr1.setOpName(subacc.getOpname());
//		sr1.setSmsCode(msoMaster.getSmsCode());
//		sr1.setTollFree(msoMaster.getTollFree());
//		sr1.setLastRechargeDate(lastRechargeDate);
//		sr1.setLastRechargeAmount(lastRechargeAmount);
//	}

	public int getRemainingCardDays(String smartcard) {
		int days = 0;
		try {
			String expiry_date = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard).getNewExpiryDate();
			String currentDate = Dateformat.getCurrentDatetime();
			System.out.println("expiry_date:" + expiry_date + "currentDate:" + currentDate);
			days = smartcardpackageRepository.getDifferenceInDays(expiry_date, currentDate);
		} catch (org.apache.http.ParseException e) {
			System.out.println("Exception in remaining card days in common class:" + e.getMessage());
		}
		return days > 0 ? days : 0;
	}

//	public PackageInformation getPerDayAmountUnderLcoGroup(int p_id, int days, int lco_group_id) {
//		PackageInformation info = new PackageInformation();
//
//		try {
//			 info = packagemasterRepository.getPerDayAmountUnderLcoGroup(p_id, lco_group_id);
//			 System.out.println("info:************" + info);
//			if (info != null) {
//
//				double commission_value = info.getLcocommission();
//
//				if (info.isIspercentage()) {
//
//					commission_value = Math.round((info.getCustomeramount().doubleValue() / 100) * commission_value);
//					double mso_amount = Math.round((info.getCustomeramount().doubleValue() - commission_value) / 30);
//
//					info.setMsoamount(BigDecimal.valueOf(mso_amount));
//				} else {
//					double mso_amount = Math.round((info.getCustomeramount().doubleValue() - commission_value) / 30);
//					info.setMsoamount(BigDecimal.valueOf(mso_amount));
//				}
//
//				double customer_amount = Math.round(info.getCustomeramount().doubleValue() / 30);
//				commission_value = commission_value / 30;
//
//				info.setDays(days);
//				info.setCustomeramount(BigDecimal.valueOf(customer_amount));
//				info.setLcocommission(commission_value);
//				System.out.println("msoamount:************" + info);
//				
//				System.out.println("msoamount:************" + info);
//			}
//		} catch (Exception e) {
//			System.out.println("getPerDayAmountUnderLcoGroup E:" + e.getMessage());
//		}
//		return info;
//	}
//	

	public PackageInformation getPerDayAmount(int packid, int days) {
		PackageInformation object = new PackageInformation();

		try {
			PackageInformation result = packagemasterRepository.getPerDayAmount(packid);
			if (result != null) {
				result.setDays(days);
				object = result;
			}
		} catch (Exception e) {
			System.out.println("Exception in getPerDayAmount:" + e.getMessage());
		}
		System.out.println("getpacageinformation*************:" + packid + days + "object");
		return object;
	}

	public double getDiscountByOpAreaPack(int operatorId, int packageId, int areaId, String smartcard, double mrp,
			int packagetype) {

		double discountValue = 0.00;
		try {

			System.out.println("operatorid:" + operatorId + "packageid:" + packageId + "areaid:" + areaId + "smartcard:"
					+ smartcard + "mrp:" + mrp);

			Operator operator = operatorRepository.findByOperatorid(operatorId)
					.orElseThrow(() -> new RuntimeException("Operator not found"));

			System.out.println("operator enable isdiscount:" + operator.isIsdiscount());
			if (operator.isIsdiscount()) {
				int count = getCountByPackOp(operatorId, packageId, operator.getSubdiscounttype(), areaId, smartcard,
						packagetype);

				if (count == 1) {
					switch (operator.getSubdiscounttype()) {
					case 2:
						discountValue = discountmstRepository
								.findDiscountBySmartcard(smartcard, packageId, operatorId, mrp, packagetype)
								.orElse(0.0);
						break;
					case 1:
						discountValue = discountmstRepository
								.findDiscountByAreaId(areaId, packageId, operatorId, mrp, packagetype).orElse(0.0);
						break;
					case 0:
						discountValue = discountmstRepository.findDiscountDefault(packageId, operatorId, mrp,
								operator.getSubdiscounttype(), packagetype).orElse(0.0);
						break;
					default:
						break;
					}
				}
			}
		} catch (Exception e) {
			discountValue = 0.00;
			System.out.println("getDiscount by areaop E:" + e.getMessage());
		}
		System.out.println("discountvalue:" + discountValue);
		return discountValue;
	}

	public int getCountByPackOp(int opId, int packageId, int discountType, int areaId, String smartcard,
			int packagetype) {
		int count = 0;
		try {
			System.out.println("operatorid:" + opId + "packageid:" + packageId + "areaid:" + areaId + "discounType:"
					+ discountType + "smartcard:" + smartcard);

			switch (discountType) {
			case 2:
				count = discountmstRepository.countByOperatorAndPackageAndSmartcard(opId, packageId, smartcard,
						packagetype);
				break;
			case 1:
				count = discountmstRepository.countByOperatorAndPackageAndArea(opId, packageId, areaId, packagetype);
				break;
			case 0:
				count = discountmstRepository.countByOperatorAndPackageAndAreaZero(opId, packageId, discountType,
						packagetype);
				break;
			default:
				// Handle the default case if necessary
				break;
			}
		} catch (Exception e) {
			System.out.println("getDiscount by areaop E:" + e.getMessage());

		}
		return count;
	}

	public double getCommissionByOpAreaPack(int operatorId, int packageId, int areaId, String smartcard,
			int packagetype) {

		double commissionvalue = 0.00;
		try {

			System.out.println("operatorid:" + operatorId + "packageid:" + packageId + "areaid:" + areaId + "smartcard:"
					+ smartcard);

			Operator operator = operatorRepository.findByOperatorid(operatorId)
					.orElseThrow(() -> new RuntimeException("Operator not found"));

			if (operator.isIsdiscount()) {
				int count = getCountByPackOp(operatorId, packageId, operator.getSubdiscounttype(), areaId, smartcard,
						packagetype);

				if (count == 1) {
					switch (operator.getSubdiscounttype()) {
					case 2:
						commissionvalue = discountmstRepository.getCommissionValue(operatorId, packageId, smartcard,
								operator.getSubdiscounttype(), false, packagetype);
						break;
					case 1:
						commissionvalue = discountmstRepository.getCommissionValueByAreaid(operatorId, packageId,
								areaId, operator.getSubdiscounttype(), false, packagetype);

						break;
					case 0:
						commissionvalue = discountmstRepository.getCommissionValueByAreaidOpid(operatorId, packageId,
								operator.getSubdiscounttype(), false, packagetype);

						break;
					default:
						break;
					}
				}
			}
		} catch (Exception e) {
			commissionvalue = 0.00;
			System.out.println("getCommissionByOpAreaPack:" + e.getMessage());
		}
		System.out.println("commissionvalue:" + commissionvalue);
		return commissionvalue;
	}

	public List<PackageInformation> getPerDayAmountBySubLcoGroup(String Channellist, int days, int lco_group_id) {
		List<PackageInformation> content = new ArrayList<>();
		try {

			Channellist = Channellist.endsWith(",") ? Channellist.substring(0, Channellist.length() - 1) : Channellist;
			String[] items = Channellist.split(",");
			Integer[] trimmedArray = new Integer[items.length];
			for (int i = 0; i < items.length; i++) {
				trimmedArray[i] = Integer.parseInt(items[i].trim());
			}
			Set<Integer> set = new HashSet<>();
			Collections.addAll(set, trimmedArray);
			Iterator<Integer> it = set.iterator();
			while (it.hasNext()) {

				int id = it.next();

				content.add(getPerDayAmountSublcogroup(lco_group_id, id, days));

			}
//	            System.out.println("Size(): " + content.size());
		} catch (Exception e) {
			System.out.println("getPerDayAmountBySubLcoGroup E:" + e.getMessage());
		}
		return content;
	}

	public double getSublcoRate(int opId, int retailerId, int packageId, int days, int lcoGroupId, int pmId) {
		double amount = 0.0;
		try {
			System.out.println("opid:" + opId + "retailerId:" + retailerId + "packageid:" + packageId + "days:" + days
					+ "lcogroupid:" + lcoGroupId + "pmid:" + pmId);
			boolean checkdistributor = false;
			checkdistributor = operatorRepository.checkIsDistributor(opId) > 0;
			int count = sublcorateRepository.getSubLcoPackCount(opId, retailerId, packageId);
			System.out.println("count:" + count);
			PackageInformation pm;
			if (checkdistributor) {
				if (count == 0) {
					boolean ischecked = packagemasterRepository.checkThisPackIsUnderDistributorGroup(lcoGroupId,
							pmId) > 0;
					System.out.println("ischecked:" + ischecked);
					if (ischecked) {
						pm = packagemasterRepository.getPackInfoByLcogrupidPackidAndDays(lcoGroupId, pmId, days);
					} else {
						pm = packagemasterRepository.getPackInfoByPackidAndDays(pmId, days);
					}

				} else {
					pm = packagemasterRepository.getPackInfoByLcogrouidPackidOpIdRetailerIdAndDays(lcoGroupId,
							packageId, retailerId, opId, days);
				}

			} else {
				if (count == 0) {
					int ischecked = packagemasterRepository.checkPackUnderLcoGroup(lcoGroupId, pmId);
					System.out.println("ischecked:" + ischecked);
					if (ischecked == 1) {
						pm = packagemasterRepository.getLcoPackInfoByForLcoGroupIdPackIdAndDays(pmId, lcoGroupId, days);
					} else {
						pm = packagemasterRepository.getPackInfoByPackidAndDays(pmId, days);
					}
				} else {
					pm = packagemasterRepository.getLcoPackInfoByOpIdRetailerIdPackIdLcogroupIdAndDays(opId, retailerId,
							packageId, days, lcoGroupId);
				}
			}

			boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(opId) > 0;

			double commission = 0.00;

			if (checkdisunderlco) {
				int distributorid = operatorRepository.getDistributorId(opId);

				int order_id = pm != null ? pm.getReferenceid() : 0;
				Packages pk = packagesRepository.getByOrderid(order_id);
				int new_pack_id = pk != null ? pk.getPackageid() : 0;

				boolean ischecked = distributorcommissionRepository.checkIsUsed(opId, distributorid, new_pack_id) > 0;

				if (ischecked) {
					commission = distributorcommissionRepository.getDistributorCommission(opId, distributorid,
							new_pack_id);

					commission = commission / 30;
					commission = commission * days;
				}
			}
			double mso_amount = 0.00;
			mso_amount = pm != null ? pm.getMsoamount().doubleValue() + commission : 0 + commission;
			amount = mso_amount;

		} catch (Exception e) {
			System.out.println("Exception in common class sublcorate :" + e.getMessage());
			return 0.0;
		}
		System.out.println("sublcorate:" + amount);
		return amount;
	}

	public double getsublcorateDedecttoLco(int opId, int retailerId, int packageId, int days, int lcoGroupId,
			int pmId) {
		double amount = 0.00;
		try {
			System.out.println("retaielrId" + retailerId);

			Integer count = sublcorateRepository.getSubLcoPackCount(opId, retailerId, packageId);
			System.out.println("count" + count);
			if (count != null && count != 0) {
				System.out.println("else");
				amount = sublcorateRepository.getsublcorateDedecttoLco(opId, retailerId, packageId, days);
				System.out.println("amount:" + amount);
			} else {
				amount = 0.00;
			}

		} catch (Exception e) {
			System.out.println("Exeption in common class getsublco rate deduct to lco: " + e.getMessage());
			return amount;
		}

		return amount;
	}

	public MsoMaster getMsoMaster() {
		MsoMaster mso = new MsoMaster();
		try {
			mso = msomasterRepository.getMsoMasterDetails();
		} catch (Exception e) {
			System.out.println("get mso master details " + e.getMessage());
		}
		return mso;
	}

	public void smartcardRechargeInsert(SubscriberInfo as, int user_agent, String user_agent_remarks,
			String subscription_changes) {
		try {
			smartcardRecharge sr = new smartcardRecharge();
			SmartcardRechargeDTO oldpackinfo = null;
			SmartcardRechargeDTO newpackinfo = null;

			SubscriberAccountsDTO subacc = getSubscriberAccount(as.getIntendId());
			MsoMaster msoMaster = msomasterRepository.getMsoMasterDetails();
			String old_product = GetCardCurrentChannellist(as.getIntendId(), user_agent);
			oldpackinfo = smartcardrechargeRepository.getBaseAddonAlacarte(old_product);
			System.out.println("productlist**************:" + as.getNewProductListLog());
			newpackinfo = smartcardrechargeRepository.getBaseAddonAlacarte(as.getNewProductListLog());
			System.out.println("newpackinfo**************:" + newpackinfo);
			System.out.println("newpackinfo base**************:" + newpackinfo.getBase() + "addon:"
					+ newpackinfo.getAddon() + "alacarte:" + newpackinfo.getAlacarte());
			String currentDate = Dateformat.getCurrentDatetime();
			sr.setSmartcard(as.getIntendId());
			sr.setSubId((int) subacc.getSubid());
			sr.setOldDayPerView(as.getOldDayPerView());
			sr.setOldExpiryDate(as.getOldExpiryDate());
			sr.setOperatorId(as.getOpId());
			sr.setRemarks2(subscription_changes);
			sr.setNewDayPerView(as.getDayPerView());
			sr.setUserAgent(user_agent);
			sr.setRemarks1(user_agent_remarks);
			sr.setOldBalance(as.getCardOldBalance());
			sr.setNewExpiryDate(as.getExpiryDate());
			sr.setOldBase(Integer.parseInt(oldpackinfo.getBase()));
			sr.setOldAddon(oldpackinfo.getAddon());
			sr.setOldAlacarte(oldpackinfo.getAlacarte());
			sr.setNewBase(Integer.valueOf(newpackinfo.getBase()));
			sr.setNewAddon(newpackinfo.getAddon());
			sr.setNewAlacarte(newpackinfo.getAlacarte());
			sr.setCastype(as.getCasType());
			sr.setRechargeAmount(as.getRechargeAmount());
			sr.setNewBalance(as.getBalance());
			sr.setOpName(subacc.getOpname());
			sr.setSubRmn(subacc.getMobile());
			sr.setOpContact(subacc.getLcocontact());
			sr.setSmsCode(msoMaster.getSmsCode());
			sr.setTollFree(msoMaster.getTollFree());
			sr.setLastRechargeDate(as.getLastRechargedDate());
			sr.setLastRechargeAmount(as.getLastRechargedAmount());
			sr.setLogDate(currentDate);
			smartcardrechargeRepository.save(sr);
		} catch (Exception e) {
			System.err.println("Exception in smartcard recharge insert:" + e.getMessage());
		}
	}

	public String GetCardCurrentChannellist(String smartcard, int useragent) {
		String channellist = "";
		try {
			smartcardRecharge sb = getSmartcardInfo(smartcard, useragent);
			int smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
			int base = sb.getNewBase();
			String addon = sb.getNewAddon().replaceAll(",$", "");
			String alacarte = sb.getNewAlacarte().replaceAll(",$", "");
			System.out.println("base:******" + base + "addonchans******" + addon + "alacarte:" + alacarte);
			addon = addon.endsWith(",") ? addon.substring(0, addon.length() - 1) : addon;
			addon = addon.startsWith(",") ? addon.substring(1, addon.length()) : addon;
			alacarte = alacarte.endsWith(",") ? alacarte.substring(0, alacarte.length() - 1) : alacarte;
			alacarte = alacarte.startsWith(",") ? alacarte.substring(1, alacarte.length()) : alacarte;
			if (base == 0 && addon.equals("0") && alacarte.equals("0") && (smartcardStatus != 0)) {
				channellist = "0";
			} else {
				channellist = base + "," + addon + "," + alacarte;
			}
		} catch (Exception e) {
			System.out.println("getcard current channellist" + e.getMessage());
			channellist = "0";
		}
		System.out.println("getcurretchannellsit******" + channellist);
		return channellist;
	}

	public String GetCardCurrentChannellistExceptBase(String smartcard, int useragent) {
		String channellist = "";
		try {
			smartcardRecharge sb = getSmartcardInfo(smartcard, useragent);
			int smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
			String addon = sb.getNewAddon().replaceAll(",$", "");
			String alacarte = sb.getNewAlacarte().replaceAll(",$", "");
			if (addon.equals("0") && alacarte.equals("0") && (smartcardStatus != 0)) {
				channellist = "0";
			} else {
				channellist = addon + "," + alacarte;
			}
		} catch (Exception e) {
			System.out.println("getcard current channellist except base" + e.getMessage());
			channellist = "0";
		}
		return channellist;
	}

	public String GetCardCurrentChannellistRefresh(String smartcard, int useragent) {
		String channellist = "";
		try {
			smartcardRecharge sb = getSmartcardInfo(smartcard, useragent);
			int smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
			int base = sb.getNewBase();
			String addon = sb.getNewAddon().replaceAll(",$", "");
			String alacarte = sb.getNewAlacarte().replaceAll(",$", "");
			if (base == 0 && addon.equals("0") && alacarte.equals("0") && (smartcardStatus != 0)) {
				channellist = GetCardoldChannellist(smartcard);
			} else {
				channellist = base + "," + addon + "," + alacarte;
			}
		} catch (Exception e) {
			System.out.println("getcard current channellist for refresh:" + e.getMessage());
			channellist = "0";
		}
		return channellist;
	}

	public boolean ActivationLog(String smartcard, String intend_to, int service_type, int package_id, int castype,
			String remarks) {
		boolean result = false;
		try {

			int subid = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).getSubid();
			String pack_name = packagemasterRepository.getById(package_id).getProductname();
			ActivationLog al = new ActivationLog();
			al.setIntendto(intend_to);
			al.setServicetype(service_type);
			al.setSubid(subid);
			al.setPackageid(package_id);
			al.setPackagename(pack_name);
			al.setSmartcard(smartcard);
			al.setCastype(castype);
			al.setLogdate(Dateformat.getcurrentdatetime());
			activationlogRepository.save(al);
			if (al != null) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("activation log" + e.getMessage());
		}
		return result;
	}

	public boolean update_subscriber_accounts_change_base(SubscriberInfo as) {
		boolean result = false;
		try {
			System.out.println("expirydate:" + as.getExpiryDate());
			if (subscriberaccountsRepository.update_subscriber_accounts_activation(as.getDayPerView(), as.getBalance(),
					as.getExpiryDate(), as.getNewProductList(), as.getIntendId()) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update subscriber accounts: " + e.getMessage());
		}
		return result;
	}

	public boolean subscriber_package_history_log(String smartcard, int package_id, String expiry_date, int castype,
			String remarks, int service_type) {
		boolean result = false;
		try {
			System.out.println("subscriber package history insert **********smartcard:" + smartcard + "packageid:"
					+ package_id + "expiry_date:" + expiry_date + "castype:" + castype + "remarks:" + remarks + "type:"
					+ service_type);
			SmartcardAllocation small = smartcardallocationRepository.getSmartcardAllocation(smartcard);
			System.out.println("******** small:" + small);
			int sub_id = small != null ? small.getSubid() : 0;
			System.out.println("sub_id in subscriber package history:" + sub_id);
			SmartcardPackage smpack = smartcardpackageRepository.getBySmartcard(smartcard);
			Integer old_packageid = smpack == null || smpack.equals("") ? 0 : smpack.getPackageid();

			SubscriberPackageHistory sph = new SubscriberPackageHistory(sub_id, old_packageid, package_id, castype,
					smartcard, Dateformat.getcurrentdatetime(), expiry_date);
//			sph.setSubscriberid(sub_id);
//			sph.setOldpackageid(old_packageid);
//			sph.setNewpackageid(package_id);
//			sph.setExpirydate(expiry_date);
//			sph.setCastype(castype);
//			sph.setMsoid(is.initial_integer_value);
//			sph.setSmartcard(smartcard);
//			sph.setCreatedate(Dateformat.getcurrentdatetime());
			subscriberpackagehistoryRepository.save(sph);
			if (sph != null) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in subscriber package  history log:" + e.getMessage());
		}

		return result;
	}

	public boolean getCountSmartcardPackid(String smartcard, int packageid) {
		boolean res = false;
		try {
			Integer count = smartcardpackageRepository.getCountSmartcardPackid(smartcard, packageid);
			if (count != null && count > 0) {
				res = true;
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return res;
	}

	public boolean updateSmartcardPackage(String smartcard, int packageId, String expiryDate, String transactionId) {
		SmartcardPackage sp = smartcardpackageRepository.getBySmartcard(smartcard);
		sp.setPackageid(packageId);
		sp.setExpirydate(expiryDate);
		sp.setTransactionid(transactionId);
		sp.setUpdateddate(Dateformat.getcurrentdatetime());
		smartcardpackageRepository.save(sp);
		return sp != null;
//		Integer updatedRows = smartcardpackageRepository.updateExpiryDateNew(smartcard, packageId, expiryDate,
//				transactionId);
//		return updatedRows != null && updatedRows > 0; // Return true if at least one row was updated, otherwise false
	}

	public boolean getPackageExpired(String smartcard, int packageid) {
		boolean res = false;
		try {
			Integer count = smartcardpackageRepository.getPackageExpired(smartcard, packageid);
			if (count != null && count > 0) {
				res = true;
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return res;
	}

	public boolean checkSubAccountsSmartcard(String smartcard) {
		boolean result = false;
		try {
			Integer count = subscriberaccountsRepository.checksmartcard(smartcard);
			if (count > 0 && count != null) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		return result;
	}

	public double getPerDayEMIAmt(String smartcard) {
		double result = 0.0;
		try {
			result = smartcardallocationRepository.getPerDayEMIAmt(smartcard);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int CheckCountByCastypeTypeAndCasproductId(int castype, int casproductid, int type) {
		int count = 0;
		try {
			if (castype == pt.icastype)// icas
			{
				count = packagemasterRepository.getcountbyProductCasAndType(casproductid, castype, type);
			} else {
				count = packagemasterRepository.getcountbyProductCas(casproductid, castype);
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		return count;
	}

	public Map<String, Integer> getOperatorlist(boolean isactive) {
		// initialize the map
		Map<String, Integer> operatorlist = new LinkedHashMap<>();

		try {
			System.out.println("isactive" + isactive);
			List<OperatornameDTO> oplist = isactive ? operatorRepository.findByIsactive(is.issactivetrue)
					: operatorRepository.findByIsactiveDeactive();
			// get operator list
			for (OperatornameDTO o : oplist) {
				String key = o.getOperatorname() + "(" + o.getOperatorid() + ")";
				operatorlist.put(key, o.getOperatorid());
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getOperatorlist:" + e.getMessage());

		}
		return operatorlist;
	}

	public Map<String, Integer> getOperatorlistByDisOperator(List<Integer> oplist) {
		// initialize the map
		Map<String, Integer> operatorlist = new LinkedHashMap<>();

		try {
			List<OperatornameDTO> list = operatorRepository.findOpListByDisOpList(oplist);

			// get operator list
			for (OperatornameDTO o : list) {
				String key = o.getOperatorname() + "(" + o.getOperatorid() + ")";
				operatorlist.put(key, o.getOperatorid());
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getOperatorlistByDisOperator :" + e.getMessage());

		}
		return operatorlist;
	}

	public Map<String, Integer> getOperatorlistByOpid(int operatorid) {
		// initialize the map
		Map<String, Integer> operatorlist = new LinkedHashMap<>();

		try {
			List<OperatornameDTO> list = operatorRepository.findOpListByOpid(operatorid);

			// get operator list
			for (OperatornameDTO o : list) {
				String key = o.getOperatorname() + "(" + o.getOperatorid() + ")";
				operatorlist.put(key, o.getOperatorid());
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getOperatorlistByOpid :" + e.getMessage());

		}
		return operatorlist;
	}

	public Map<String, Integer> getServicelist() {
		// initialize the servicelist
		Map<String, Integer> servicelist = new HashMap<>();
		try {
			// get service list
			for (channel c : channelRepository.getActiveChannellist()) {
				servicelist.put(c.getChannelname() + "(" + c.getChannelid() + ")", c.getChannelid());
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		// return service list
		return servicelist;
	}

	public boolean change_group(List<OperatorDTO> op_list, int lcogroupid) {
		boolean status = false;
		try {

			System.out.println("op_list:" + op_list.size() + "lcogroupid:" + lcogroupid);
			for (OperatorDTO opl : op_list) {
				System.out.println("oplist:" + opl.getOperatorid());
				int updateresult = operatorRepository.updateLcogroupId(opl.getOperatorid(), lcogroupid);
				int discountresult = 0;
				List<Map<String, Object>> discountlist = discountmstRepository
						.getAllDiscountListByOpid(opl.getOperatorid());

				if (!discountlist.isEmpty()) {

					for (Map<String, Object> m : discountlist) {
						DiscountMst d = discountmstRepository.getDiscountById(Integer.parseInt(m.get("id").toString()));
						Packages pk = packagesRepository.getById(Integer.parseInt(m.get("package_id").toString()));
						PackageMaster pm = packagemasterRepository.getbyReferenceCasAndType(pk.getOrderid(),
								pt.rcastype, pt.basetype);
						double customeramount = pm != null ? pm.getCustomeramount().doubleValue() : 0;
//						double msoamount = pm != null ? pm.getMsoamount().doubleValue() : 0;

						LcoCommissionMaster lm = lcocommissionmasRepository
								.getLcoCommissionByProductIdProductTypeGroupIdIsDis(pm.getReferenceid(), pt.basetype,
										lcogroupid, is.false_isactive);// lco not distributor

						double commission = Double.parseDouble(m.get("commission").toString());
						double commissionvalue = lm != null ? lm.getCommissionvalue() : 0;
						System.out.println("commission:" + commission + "commissionvalue:" + commissionvalue
								+ "productname:" + pm.getProductname() + "dicountid:" + d.getId());
						double newcusamount = (customeramount - commissionvalue) + commission;
						double discount = customeramount - newcusamount;
						System.out.println("discount:" + discount);

						d.setDiscountValue(discount);
						d.setUpdatedDate(Dateformat.getcurrentdatetime());
						discountmstRepository.save(d);
						discountresult = 1;

					}

				}

//				int discountresult = discountmstRepository.ResetDiscount(opl.getOperatorid());
				// check both operations are successful
				if (updateresult > 0 && (discountresult > 0 || discountresult == 0)) { // operator discount is there or
																						// not
					status = true;
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in common class change_group: " + e.getMessage());

		}
		return status;
	}

	public String GetCardoldChannellist(String smartcard) {
		String channellist = "0";
		try {
			smartcardRecharge sb = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);

			if (sb != null) {
				int base = sb.getOldBase();
				String addon = sb.getOldAddon() != null ? sb.getOldAddon().trim() : "";
				String alacarte = sb.getOldAlacarte() != null ? sb.getOldAlacarte().trim() : "";

				// Use String.trim() to handle leading/trailing spaces and then remove extra
				// commas
				addon = addon.replaceAll("^,+|,+$", "");
				alacarte = alacarte.replaceAll("^,+|,+$", "");

				// Construct the final channellist
				channellist = String.join(",", String.valueOf(base), addon, alacarte);
			} else {
				channellist = "0";
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get card old chennellist:" + e.getMessage());
		}
//        System.out.println("channellist:" + channellist);
		return channellist;
	}

	public boolean InsertSmartcardRechargeNew(String smartcard, int useragent) {
		boolean result = false;
		try {
			// Initialize the required data
			smartcardRecharge sr = new smartcardRecharge();
			Integer smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
			smartcardStatus = smartcardStatus != null ? smartcardStatus : 0;
			SubscriberAccountsDTO subacc = subscriberaccountsRepository.getCardDetailNewStatus(smartcard);
			MsoMaster mso = msomasterRepository.getMsoMasterDetails();
			String currentDate = Dateformat.getCurrentDatetime();

			SmartcardRechargeDTO newPackInfo = new SmartcardRechargeDTO();
			double lastRechargeAmount = 0.0;
			double dailyViewAmount = 0.0;
			int remainingDays = 0;
			String expiryDate = currentDate;

			String newAlacarte = "0";
			String newAddon = "0";
			int newBase = 0;

			String oldAlacarte = "0";
			String oldAddon = "0";
			String remarks = pt.smartrechargeRemarks;
			String lastRechargeDate = currentDate;

			List<SmartcardPackageDTO> activeProductList = new ArrayList<>();

			if (smartcardStatus != 0) {
				subacc = subscriberaccountsRepository.getCardDetailNewStatus(smartcard);

				expiryDate = subacc != null ? subacc.getExpiryDate() : "";
				String activeProductListStr = "";

				activeProductList = smartcardpackageRepository.getActiveProductList_OldRecord(smartcard,
						subacc.getCastype());

				for (SmartcardPackageDTO pkg : activeProductList) {
					activeProductListStr += pkg.getPackageid() + ",";
				}
				activeProductListStr = activeProductListStr.endsWith(",")
						? activeProductListStr.substring(0, activeProductListStr.length() - 1)
						: activeProductListStr;

				newPackInfo = smartcardrechargeRepository.getBaseAddonAlacarte(activeProductListStr);

				dailyViewAmount = packagemasterRepository.findSumCustomerAmount(activeProductListStr);

				remainingDays = Dateformat.betweenDates_String(currentDate, expiryDate);
				remainingDays = Math.max(remainingDays, 0); // Ensure non-negative days

				if (is_not_expired(expiryDate)) {
					newBase = Integer.parseInt(newPackInfo.getBase());
					newAlacarte = "," + newPackInfo.getAlacarte() + ",";
					newAddon = "," + newPackInfo.getAddon() + ",";
				} else {
					newBase = Integer.parseInt(newPackInfo.getBase());
					oldAddon = "," + newPackInfo.getAlacarte() + ",";
					oldAlacarte = "," + newPackInfo.getAddon() + ",";
				}

				if (subacc.getStatus() == 2) {
					newBase = 0;
				}

				lastRechargeDate = subacc.getUpdatedDate();
				remarks = "Existing card first-time insert";
			}

			// Calculate the last recharge amount and balance
			lastRechargeAmount = packagemasterRepository.findSumCustomerAmount(newPackInfo.getBase());
			double balance = remainingDays * dailyViewAmount;

			sr = new smartcardRecharge(dailyViewAmount, smartcard, subacc.getSubid(), subacc.getOpid(), dailyViewAmount,
					useragent, remarks, expiryDate, is.initial_integer_value, subacc.getCastype(), oldAddon,
					oldAlacarte, newBase, newAddon, newAlacarte, is.initial_double_value, is.initial_double_value,
					balance, subacc.getMobile(), subacc.getLcocontact(), subacc.getOpname(), mso.getSmsCode(),
					mso.getTollFree(), lastRechargeDate, lastRechargeAmount, currentDate);

			smartcardrechargeRepository.save(sr);
			result = sr != null;

		} catch (Exception e) {
			System.out.println("Exception in smartcard recharge new:" + e.getMessage());
		}
		return result;
	}

	public smartcardRecharge getSmartcardInfo(String smartcard, int useragent) {
		// check condition
		if (smartcard == null || smartcard.isEmpty()) {
			System.out.println(smartcard + "role:" + useragent);
			return null;
		}
		smartcardRecharge smartrecharge = new smartcardRecharge();
		try {
			if (checkSmartcard(smartcard)) {
				System.out.println("smartcardinfo:" + smartcard);
				smartrecharge = smartcardrechargeRepository.getSmartcardRechargeBySmartcard(smartcard);
				System.out.println("smartcardrecahrge:***" + smartrecharge);
				return smartrecharge;
			} else {
				System.out.println("else***:" + smartcard);
				if (InsertSmartcardRechargeNew(smartcard, useragent)) {
					smartrecharge = smartcardrechargeRepository.getSmartcardRechargeBySmartcard(smartcard);
					System.out.println("elsesmartcardrecahrge:***" + smartrecharge);
					return smartrecharge;
				} else {
					System.out.println("else insert:***" + smartrecharge);
					return smartrecharge;
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in get smartcard recharge info :" + e.getMessage());
			return smartrecharge;
		}

	}

	public PackageDate getSmartcardPackData(String smartcard) {
		if (smartcard == null || smartcard.trim().isEmpty()) {
			throw new IllegalArgumentException("Smartcard value cannot be null or empty");
		}
		PackageDate packdate = null;
		try {
			Long res = smartcardrechargeRepository.checSmartcardPackDate(smartcard);
			boolean result = res == 0 ? true : false;

			System.out.println("result1:" + result);
			if (result) {

				try {
					packdate = smartcardpackageRepository.getSmartcardPackDates(smartcard);
				} catch (Exception e) {
					System.err.println(
							"Exception instantiating PackageDate: " + e.getClass().getName() + ": " + e.getMessage());
					e.printStackTrace();

				}

			} else {
				System.out.println("result:" + result);
				String logdate = smartcardpackageRepository.getUpdatedDateBySmartcard(smartcard);
//				logdate = Dateformat.Formatdateymdhms(logdate);// if date contains milliseconds
				System.out.println("logdate:" + logdate + "smartcard:" + smartcard);

				if (logdate == null || logdate.trim().isEmpty()) {
					System.out.println("No logdate found for smartcard: " + smartcard);
					return null;
				}

				logdate = Dateformat.Formatdateymdhms(logdate);
				packdate = smartcardpackageRepository.getSmartcardPackDate(smartcard, logdate);

//				if (logdate != null && !logdate.trim().isEmpty()) {
//					System.out.println("logdate:" + logdate);
//					packdate = smartcardpackageRepository.getSmartcardPackDate(smartcard, logdate);
//				} else {
//					System.out.println("packdate******* is null");
//					// Attempt to initialize PackageDate and catch specific exceptions
//					try {
//						packdate = null;
//						
//					} catch (Exception e) {
//						System.err.println("Exception instantiating PackageDate: " + e.getClass().getName() + ": "
//								+ e.getMessage());
//						e.printStackTrace();
//
//					}
//				}

			}

		} catch (Exception e) {
			System.out.println("Exception in get smartcard package info :" + e.getMessage());
			return null;
		}

		return packdate;
	}

	public boolean checkSmartcardDate(String smartcard) {
		boolean result = false;
		try {
			Long res = smartcardrechargeRepository.checSmartcardPackDate(smartcard);
			result = res == 0 ? true : false;
		} catch (Exception e) {
			System.out.println("Exception in common class check smartcard exists:" + e.getMessage());
		}
		return result;
	}

	public boolean checkSmartcardExpiryStatus(String smartcard) {
		boolean result = false;
		try {
			Integer res = smartcardrechargeRepository.checkSmartcardExpiryStatus(smartcard);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class check smartcard expiry status:" + e.getMessage());
		}
		System.out.println("checksmartcardexpirystatus:" + result);
		return result;
	}

	public boolean checkSmartcard(String smartcard) {
		boolean result = false;
		try {
			Integer smartcount = smartcardrechargeRepository.checkIsExistsSmartcard(smartcard);
			if (smartcount > 0 && smartcount != null)
				result = true;
		} catch (Exception e) {
			System.out.println("Exception in common class check smartcard exists:" + e.getMessage());
		}
		return result;
	}

	public Integer getUseragentByRole(String role) {
		int userid = 0;
		try {
			System.out.println("role:" + role);
			if (role != null && !role.trim().isEmpty()) {

				Integer ruserid = roleRepository.getUseragentByRolename(role);
				if (ruserid != null) {
					userid = ruserid;
				}

			} else {
				logger.warn("username value is null or empty");
			}
		} catch (Exception e) {
			logger.error("Exception in get useragent by username:", e);
		}

		return userid;
	}

	public double getcardbalance(String smartcard, int useragent) {

		double balance = 0.0;
		try {
			// Fetch smartcard information
			smartcardRecharge obj = getSmartcardInfo(smartcard, useragent);

			// Get current date
			String curDate = Dateformat.getcurrentdates();
			double cardBalOld = 0.0;

			// Debug logs

			System.out.println("logdate:" + obj.getLogDate() + "balance:" + obj.getNewBalance());
			// Set log date if it's null
			if (obj.getLogDate() == null) {
				obj.setLogDate(curDate);
//				obj.setNewExpiryDate(curDate);
//				obj.setNewBalance(0.0);
//				obj.setNewDayPerView(0.0);
			}

			// Calculate viewed days
			int viewedDays = Dateformat.betweenDates_String(obj.getLogDate(), curDate);

			System.out.println("viewedDays:" + viewedDays);
			// Check if the card is expired
			boolean isNotExpired = Dateformat.converttodateymdhms(obj.getNewExpiryDate())
					.after(Dateformat.get_current_ymdhms());
			if (isNotExpired) {
				viewedDays = viewedDays > 0 ? viewedDays : 0;
			} else {
				viewedDays = 0;
			}

			System.out.println("viewedDays**********:" + viewedDays + "dayperview:" + obj.getNewDayPerView());

			// Check if the card is not expired and set old balance
			cardBalOld = is_not_expired(obj.getNewExpiryDate()) ? obj.getNewBalance() : 0.0;
			System.out.println("cardbalold:" + cardBalOld);
			// Calculate viewed amount and final balance
			double viewedAmount = viewedDays * obj.getNewDayPerView();
			balance = Double.parseDouble(df2.format(cardBalOld - viewedAmount));

			System.out.println("balance:" + balance);
		} catch (Exception e) {
			System.out.println("Exception in common class get cardbalance****:" + balance);

		}

		System.out.println("cardbalance****:" + balance);
		return balance;

	}

	public int getAddonCountBySmartcardStatus(String smartcard, int status) {
		int count = 0;
		try {
			count = addonpackagemstRepository.getAddonCountBySmartcardStatus(smartcard, status);

		} catch (Exception e) {
			System.out.println("Exception" + e.getMessage());

		}
		return count;
	}

	public boolean insertOperatorUpdateHistory(String smartcard, int old_opid, int new_opid, int sub_id, int areaid,
			int streetid, int oldsubid, String createdby, int olddareaid, int oldstreetid) {
		boolean result = false;
		try {
			System.out.println("smartcard********insertoperatorupdatehistory:" + smartcard + "old_opid:" + old_opid
					+ "new_opid:" + new_opid + "sub_id:" + sub_id);
//			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(oldsubid);

			OperatorUpdateHistory oup = new OperatorUpdateHistory(old_opid, new_opid, sub_id, smartcard,
					Dateformat.getcurrentdatetime(), olddareaid, areaid, oldstreetid, streetid, createdby);

			operatorupdatehistoryRepository.save(oup);
			result = oup != null;

		} catch (Exception e) {
			System.out.println("Exception in common class insert operator update history:" + e.getMessage());
		}
		return result;
	}

	public boolean insertSmarctardOperatorUpdateHistory(String smartcard, int sub_id, int old_op_id, int new_op_id,
			int old_sub_id, String remarks) {
		boolean result = false;
		try {

			SmartcardOperatorUpdateHistory so = new SmartcardOperatorUpdateHistory(smartcard, sub_id, old_op_id,
					new_op_id, old_sub_id, Dateformat.getCurrentDatetime());

			smartcardoperatorupdatehistoryRepository.save(so);

			result = so != null;

		} catch (Exception e) {
			System.out.println("Exception in common class smartcard operator update history:" + e.getMessage());
		}
		return result;
	}

	public boolean updateSmartcardAllocationOpSub(String smartcard, int sub_id, int new_opid, int oldopid) {
		boolean result = false;
		try {

			if (smartcard == null || smartcard.isEmpty()) {
				// Perform update when smartcard is null
				int rowsAffected = smartcardallocationRepository.updateSubidOpId(sub_id, new_opid, is.true_isallocated,
						oldopid);
				if (rowsAffected > 0) {
					result = true;
				}
			} else {
				// Perform update when smartcard is not null
				SmartcardAllocation s = smartcardallocationRepository.getBySmartcard(smartcard);
				s.setOperatorid(new_opid);
				s.setIsallocated(is.true_isallocated);
				s.setSubid(sub_id);
				s.setUpdateddate(Dateformat.getcurrentdatetime());
				smartcardallocationRepository.save(s);
				result = s != null;
//				int rowsAffected = smartcardallocationRepository.updateSmartcardallocationSubidOpId(sub_id, new_opid,
//						is.true_isallocated, smartcard);
//				
//				if (rowsAffected > 0) {
//					result = true;
//				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update smartcard allocation op and subid:" + e.getMessage());
		}
		return result;

	}

	public boolean updateSubMstChangeLco(int opid, int areaid, int street_id, int subid) {
		boolean result = false;
		try {

			SubscriberMst s = subscribermstRepository.getUpdateSubscriberDetails(subid);
			s.setOperatorid(opid);
			s.setAreaid(areaid);
			s.setStreetid(street_id);
			s.setUpdateddate(Dateformat.getcurrentdatetime());
			subscribermstRepository.save(s);
			result = s != null;
//			if (subscribermstRepository.updateubscribermstOperator(opid, areaid, street_id, subid) > 0) {
//				result = true;
//			}

		} catch (Exception e) {
			System.out.println("Exception in common class update subscriber operator change:" + e.getMessage());
		}
		return result;

	}

	public boolean updateSubscriberAccounts(int subid, String smartcard) {
		boolean result = false;
		try {

			SubscriberAccounts sa = subscriberaccountsRepository.getBySubAccountsSmartcard(smartcard);
			sa.setSubid(subid);
			sa.setUpdateddate(Dateformat.getcurrentdatetime());
			subscriberaccountsRepository.save(sa);
			result = sa != null;
//			if (subscriberaccountsRepository.updateSubscriberAccountsSubid(subid, smartcard) > 0) {
//				result = true;
//			}
		} catch (Exception e) {
			System.out
					.println("Exception in common class update subscriber accounts operator change:" + e.getMessage());
		}
		return result;
	}

	public String getexistingPackageExpiryDate(String smartcard) {
		String result = "";
		try {
			SmartcardPackage res = smartcardpackageRepository.getBySmartcard(smartcard);
			if (res != null) {
				result = res.getExpirydate();
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get existing package date:" + e.getMessage());
		}
		return result;

	}

	public Map<String, Integer> getOperatorlistNotinOpid(int opid) {
		// initialize the map
		Map<String, Integer> operatorlist = new LinkedHashMap<>();
		try {
			// get operator list

			for (OperatornameDTO o : operatorRepository.findAllByOperatorid(is.issactivetrue, opid)) {
				String key = o.getOperatorname() + "(" + o.getOperatorid() + ")";
				operatorlist.put(key, o.getOperatorid());
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		return operatorlist;
	}

	public int getStatusBySmartcard(String smartcard) {
		int status = 0;
		try {
			status = subscriberaccountsRepository.getStatusBySmartcard(smartcard);

		} catch (Exception e) {
			System.out.println("Exception in common class get status by smartcard:" + e.getMessage());
		}
		return status;
	}

	public boolean updateEmiStatus(String smartcard, boolean isemi) {
		boolean status = false;
		try {
			if (smartcardallocationRepository.UpdateEmiStatus(smartcard, isemi) > 0)
				;
			{
				status = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get emi status by smartcard:" + e.getMessage());
		}
		return status;
	}

	public String getExpiryByRechargeLogSmartcard(String smartcard) {
		String result = "";
		try {
			result = rechargelogRepository.getExpiryDateBySmartcard(smartcard);

		} catch (Exception e) {
			System.out.println("Exception in common class get expiry card emi by smartcard:" + e.getMessage());
		}
		return result;
	}

	public SubscriberAccounts getSubAccountsDetailsBySmartcard(String smartcard) {
		SubscriberAccounts sub = new SubscriberAccounts();
		try {
			sub = subscriberaccountsRepository.getBySmartcard(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class getsubscriber accounts details:" + e.getMessage());
			return sub;
		}
		return sub;
	}

	public SubscriberAccounts getSubAccountsDetailsByBoxid(String boxid) {
		SubscriberAccounts sub = new SubscriberAccounts();
		try {
			sub = subscriberaccountsRepository.getByBoxid(boxid);
		} catch (Exception e) {
			System.out.println("Exception in common class getsubscriber accounts details by boxid:" + e.getMessage());
			return sub;
		}
		return sub;
	}

	public int getCountBySmartcard(String smartcard) {
		int count = 0;
		try {
			count = smartcardallocationRepository.getSmartCount(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class get count by smartcard" + e.getMessage());
		}
		return count;
	}

	public int getCountByBoxId(String boxid) {
		int count = 0;
		try {
			count = smartcardallocationRepository.getBoxCount(boxid);
		} catch (Exception e) {
			System.out.println("Exception in common class get count by boxid" + e.getMessage());
		}
		return count;
	}

	public SmartcardAllocation getSmartcardAllocationBySmartcard(String smartcard) {
		SmartcardAllocation smart = new SmartcardAllocation();
		try {
			smart = smartcardallocationRepository.getBySmartcard(smartcard);

		} catch (Exception e) {
			System.out.println("Exception in common class get count by boxid" + e.getMessage());
			return smart;
		}
		return smart;
	}

	public List<PackageMasterDTO> getProductSubscriptionDetails(String productlist, int days) {
		List<PackageMasterDTO> list = new ArrayList<>();
		try {
			System.out.println("productlist:" + productlist);
			list = packagemasterRepository.findByProductSubscriptionDetails(productlist, days);
//			if (!list.isEmpty()) {
//				for (PackageMasterDTO p : list) {
//					PackageMasterDTO pm = new PackageMasterDTO();
//					pm.setNoofdays(days);
//
//				}
//			}
			return list;

		} catch (Exception e) {
			System.out.println("Exception in common class get product subscription details:" + e.getMessage());
			return list;
		}

	}

	public SubscriberMst getSubscriberMstDetailsbySubId(int subid) {
		SubscriberMst sub = new SubscriberMst();
		try {
			sub = subscribermstRepository.getSubscriberDetails(subid);
		} catch (Exception e) {
			System.out.println("Exception in common class get subscriber mst details:" + e.getMessage());
			return sub;
		}
		return sub;

	}

	public double getOperatorBalance(int operatorid) {
		double balance = 0.0;
		try {
			balance = operatorRepository.getOperatorBalance(operatorid);
		} catch (Exception e) {
			System.out.println("Exception in common class get opertor balance:" + e.getMessage());
			return balance;
		}
		return balance;

	}

	public int getBulkStatus(int operatorid) {
		int status = 0;
		try {
			Integer rstatus = bulkrequestmasterRepository.getBulkServiceStatusByOperatorId(operatorid);
			if (rstatus != null) {
				status = rstatus;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get bulk status:" + e.getMessage());
			return status;
		}
		return status;
	}

	public MessageHistory getLastForceMessageBySmartcard(String smartcard) {
		MessageHistory message = new MessageHistory();
		try {
			message = messagehistoryRepository.getByForceactivelastrecord(smartcard);
			message = message != null ? message : new MessageHistory();
		} catch (Exception e) {
			System.out.println("Exception in common class get last force message:" + e.getMessage());
			return message;
		}
		return message;
	}

	public PackageMaster getPackageMasterByBase(Integer packageid) {
		System.out.println(packagemasterRepository);
		PackageMaster pack = new PackageMaster();
		try {
			if (packageid != null && packageid != 0) {
				pack = packagemasterRepository.getByPackageId(packageid);
			}
		} catch (Exception e) {
			System.out.println("Exception in common class get package master details:" + e.getMessage());
			return pack;
		}
		System.out.println("packageid" + packageid + "pack****" + pack);
		return pack;
	}

	public PackageMaster getPackageMasterByBase1(Integer packageid, PackageMasterRepository packagemasterRepository) {
		System.out.println(packagemasterRepository);
		try {
			PackageMaster pack = new PackageMaster();

			if (packageid != null && packageid != 0) {
				pack = packagemasterRepository.getByPackageId(packageid);
			}
			System.out.println("packageid" + packageid + "pack****" + pack);

			return pack;

		} catch (Exception e) {
			System.out.println("Exception in common class get package master details:" + e.getMessage());
			return new PackageMaster();
		}
	}

	public SubscriberAccounts getDummyareaDetailsBySmartcard(String smartcard) {
		SubscriberAccounts sub = new SubscriberAccounts();
		try {
			sub = subscriberaccountsRepository.getDummyAreaBySmartcard(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class get package master details:" + e.getMessage());
			return sub;
		}
		return sub;

	}

	public String getAvailableproductByCastypeOperatorId(int operatorid, int type) {
		String result = "";
		try {
			result = packagemasterRepository.getallBaseChannelsByOperatoridType(operatorid, type);
			result = result == null || result.isEmpty() ? "0" : result;
			result = result.endsWith(",") ? result.substring(0, result.length() - 1) : result;

		} catch (Exception e) {
			System.out.println("Exception in common class get available prodict details:" + e.getMessage());
			return e.getMessage();
		}
		return result;
	}

//need to optimize
	public List<PackageMaster> getallBaseChannelsByCastypeOperatorid(int castype, int operatorid, int type) {
		List<PackageMaster> list = new ArrayList<>();
		try {
			String baselist = getAvailableproductByCastypeOperatorId(operatorid, type);

			if (type == 1) {
				list = packagemasterRepository.getAllBaseByCastypeTypeAndProductList(castype, type, baselist);
			}
			if (type == 2) {
				list = packagemasterRepository.getAllAddonByCastypeTypeAndProductList(castype, type, baselist);
			}

//			else {
//				
//				list = packagemasterRepository.getAllChanByCastypeTypeAndProductList(castype, type, baselist);
//			}

		} catch (Exception e) {
			System.out.println("Exception in common class get all base package list:" + e.getMessage());
		}
		return list;
	}

	public List<channel> getChannellistByCastypeOperatorid(int castype, int operatorid, int type) {
		List<channel> list = new ArrayList<>();
		try {
			String baselist = getAvailableproductByCastypeOperatorId(operatorid, type);

			list = channelRepository.getChannellistByChannId(baselist);

		} catch (Exception e) {
			System.out.println("Exception in common class get all base package list:" + e.getMessage());
		}
		return list;
	}

	public Map<String, Integer> getPlanTypeList() {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			System.out.println("testing");
			System.out.println("size" + plantypeRepository.getActivePlantypeList().size());
			for (PlanType p : plantypeRepository.getActivePlantypeList()) {
				System.out.println(p.getPlantype());
				System.out.println("testing");
				responseMap.put(p.getPlantype() + "(" + p.getId() + ")", p.getId());
			}
			System.out.println("responsemap" + responseMap);
			return responseMap;

		} catch (Exception e) {
			System.out.println("Exception in common class get all base package list:" + e.getMessage());
			return responseMap;
		}
	}

	public boolean insertPackageLog(int packageid, String expirydate, String smartcard, int castype) {
		boolean result = false;
		try {
			int sub_id = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).getSubid();

			PackageMaster pm = packagemasterRepository.getById(packageid);

			String pack_name = pm != null ? pm.getProductname() : "";

			PackageLog pl = new PackageLog();
			String channel_list = getchannellistbypackageid(packageid);
			pl.setPackageid(packageid);
			pl.setPackagename(pack_name);
			pl.setSubid(sub_id);
			pl.setExpirydate(expirydate);
			pl.setChannellist(channel_list);
			pl.setSmartcard(smartcard);
			pl.setCastype(castype);
			pl.setLogdate(Dateformat.getcurrentdatetime());
			result = insertPackageLog(pl);
		} catch (Exception e) {
			System.out.println("Exception in common class insertPackageLog:" + e.getMessage());
		}
		return result;
	}

	public boolean insertPackageLog(PackageLog packageLog) {
		return packagelogRepository.save(packageLog) != null;
	}

	public String getchannellistbypackageid(int packageid) {
		String result = "";
		System.out.println("orderid ***packageid" + packageid);
		try {
			PackageMaster pm = packagemasterRepository.getById(packageid);
			int orderid = pm != null ? pm.getReferenceid() : 0;
			System.out.println("orderid:" + orderid);
			System.out.println("orderid ***packageid" + packageid);
			Packages p = packagesRepository.getByOrderid(orderid);
			System.out.println("channelllist:" + p.getChannellist());
			result = p != null ? p.getChannellist() : "0";
		} catch (Exception e) {
			System.out.println("Exception in common class get channellist packageid:" + e.getMessage());
		}
		return result;
	}

	public boolean updatepackagelog(int package_id, String expiry_date, String smartcard) {
		boolean result = false;
		try {
			Integer pl_max_subid = packagelogRepository.getMaxId(smartcard);
			if (pl_max_subid != null) {
				PackageLog pl = packagelogRepository.getId(pl_max_subid);
				pl.setExpirydate(expiry_date);
				pl.setUpdateddate(Dateformat.getcurrentdatetime());
				packagelogRepository.save(pl);

				result = pl != null;
//				Integer res = packagelogRepository.updatepackexpirydate(expiry_date, pl_max_subid);
//				if (res != null && res > 0) {
//					result = true;
//				}
			}
		} catch (Exception e) {
			System.out.println("Exception in common class update package log:" + e.getMessage());
		}
		return result;
	}

	public boolean insertsmartcardpackage(String smartcard, int package_id, String expiry_date, int castype,
			boolean is_recuring) {
		boolean result = false;
		try {
			SmartcardPackage sp = new SmartcardPackage();
			sp.setSmartcard(smartcard);
			sp.setIsactive(is.true_isactive);
			sp.setPackageid(package_id);
			sp.setExpirydate(expiry_date);
			sp.setCastype(castype);
			sp.setIsrecuring(is_recuring);
			sp.setCreateddate(Dateformat.getcurrentdatetime());
			sp.setTransactionid(String.valueOf(is.initial_integer_value));
			smartcardpackageRepository.save(sp);
			result = true;
		} catch (Exception e) {
			System.out.println("Exception in common class insert smartcard package:" + e.getMessage());
		}
		return result;

	}

	public boolean update_addonpackage_mst(String smartcard, int addonpackage_id, String expiry_date) {
		boolean result = false;
		try {

			AddonpackageMst am = addonpackagemstRepository.getBySubId_PackageId(smartcard, addonpackage_id);
			am.setExpirydate(expiry_date);
			addonpackagemstRepository.save(am);
			result = am != null;
//			if (addonpackagemstRepository.update_Expirydate(smartcard, expiry_date, addonpackage_id) > 0) {
//				result = true;
//			}

		} catch (Exception e) {
			System.out.println("Exception in common class update addonpackage mst:" + e.getMessage());
		}
		return result;
	}

	public boolean insert_addonpackage_log(String smartcard, int addon_package_id, String expiry_date, int castype) {
		boolean result = false;
		try {
			String addon_pack_name = packagemasterRepository.getById(addon_package_id).getProductname();
			if (addon_pack_name == null) {
				addon_pack_name = "-";
			}
			int orderid = packagemasterRepository.getById(addon_package_id).getReferenceid();
			AddonPackage addon = addonpackRepository.getAddonpackageByOrderId(orderid);
			String channellist = addon != null ? addon.getAddon_channel_list() : "0";
//			String channellist = addonpackRepository.getAddonChannellist(smartcard);

			int sub_id = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).getSubid();
			AddonpackageLog al = new AddonpackageLog(sub_id, addon_package_id, expiry_date, channellist,
					is.true_isactive, smartcard, addon_pack_name, castype, Dateformat.getcurrentdatetime());

			addonpackagelogRepository.save(al);
			if (al != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class insert addon package log:" + e.getMessage());
		}
		return result;

	}

	public boolean insert_addonpackage_mst(String smartcard, int addonpackage_id, String expiry_date, int castype,
			boolean isrecurring) {
		boolean result = false;
		try {
			System.out.println("addonpackage_id****:" + addonpackage_id);
			AddonpackageMst am = new AddonpackageMst();
			int sub_id = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).getSubid();
			int orderid = packagemasterRepository.getById(addonpackage_id).getReferenceid();
			am.setSubid(sub_id);
			am.setPackageid(addonpackage_id);
			am.setExpirydate(expiry_date);
			am.setAddon_channellist(addonpackRepository.getChannellistByorderId(orderid).getAddon_channel_list());
			am.setCastype(castype);
			am.setDueamount(is.initial_double_value);
			am.setMsoid(1);
			am.setIsrecurring(isrecurring);
			am.setSmartcard(smartcard);
			am.setCreatedat(Dateformat.getcurrentdatetime());
			addonpackagemstRepository.save(am);
			result = true;
		} catch (Exception e) {
			System.out.println("Exception in common class insert addonpackage mst:" + e.getMessage());
		}
		return result;
	}

	public boolean alacarteExpired(String smartcard, int channel_id) {
		boolean flag = false;
		try {
			Integer count = alacarteRepository.alacarteExpired(smartcard, String.valueOf(channel_id));
			if (count != null && count == 1) {
				flag = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class check alacarte expired status:" + e.getMessage());
		}
		return flag;
	}

	public boolean checkEmiStatus(String smartcard) {
		boolean result = false;
		try {
			result = smartcardallocationRepository.checkEmibySmartcard(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class check emi status:" + e.getMessage());
		}
		return result;
	}

	public boolean checkOperatorBalanceForUpdation(int operatorid, double lcoamont) {
		boolean result = false;

		try {
			int resultcount = operatorRepository.CheckOpertorBalanceForUpdation(operatorid, lcoamont);
			if (resultcount > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class check emi status:" + e.getMessage());
		}
		return result;
	}

	public double getPerdayCustomerAmount(String packageid) {
		double amount = 0.0;
		try {
			packageid = packageid.endsWith(",") ? packageid.substring(0, packageid.length() - 1) : packageid;
			packageid = packageid == null ? "0" : packageid;
			System.out.println("packageid:" + packageid);
			amount = packagemasterRepository.findSumCustomerAmount(packageid);

		} catch (Exception e) {
			System.out.println("Exception in common class check get per day customer amount:" + e.getMessage());
		}
		System.out.println("recharge ****perdaycustomeramount*****:" + amount);
		return amount;

	}

	public double getPerDayAmountOfNewProductCustomerPrice(int packageid, String smartcard, int useragent) {
		double amount = 0.0;
		try {
			String channellist = getnew_channellist(smartcard, packageid, useragent);

			amount = packagemasterRepository.findSumCustomerAmount(channellist);

		} catch (Exception e) {
			System.out.println("Exception in common class check get per day customer amount:" + e.getMessage());
		}
		return amount;

	}

	public List<SmartcardPackage> getallProduct_details(String smartcard, int castype) {
		List<SmartcardPackage> list = new ArrayList<>();
		try {
			list = packagemasterRepository.getAllProductDetails(smartcard, castype);
		} catch (Exception e) {

			System.out.println("Exception in common class get all product details:" + e.getMessage());
		}
		return list;
	}

	public List<Integer> getExistActiveaddonPackageIdlist(String smartcard, int castype) {
		List<Integer> list = new ArrayList<>();
		try {
			list = addonpackagemstRepository.getAllActiveAddonProductList(smartcard, castype);

		} catch (Exception e) {
			System.out.println("Exception in common class get existing addon active package id:" + e.getMessage());
		}
		return list;

	}

	public int getPackageidFromPackageMaster(int castype, int type, int casproductid) {
		int id = 0;
		try {
			id = packagemasterRepository.getIdByCastypeCasproductIdAndType(castype, type, casproductid);
		} catch (Exception e) {
			System.out.println("Exception in common class get package id from package master:" + e.getMessage());
		}
		return id;

	}

	public PackageMaster getpackagemasterByCastypeTypeOrderId(int casproductid, int castype, int type) {
		PackageMaster pm = new PackageMaster();
		try {
			pm = packagemasterRepository.getbyReferenceCasAndType(casproductid, castype, type);
		} catch (Exception e) {
			System.out.println("Exception in common class getpackagemasterByCastypeTypeOrderId:" + e.getMessage());
		}
		return pm;

	}

	public int getpackageIdByCastypeTypeOrderId(int referenceid, int castype, int type) {
		int id = 0;
		try {
			id = packagemasterRepository.getActivePackIdByReferenceCasAndType(referenceid, castype, type);
		} catch (Exception e) {
			System.out.println("Exception in common class getpackageIdByCastypeTypeOrderId:" + e.getMessage());
		}
		return id;

	}

	public List<Integer> getAlacarteActiveIdList(String smartcard, int castype) {
		List<Integer> productlist = new ArrayList<>();
		try {
			productlist = alacarteRepository.getAlacarteActiveProductList(smartcard, castype);
		} catch (Exception e) {
			System.out.println("Exception in common class get alacarte active product list:" + e.getMessage());
		}
		return productlist;

	}

	public String getExpiryDateOfAlacarte(String smartcard, int packageid) {
		String expirydate = "";
		try {
			expirydate = alacarteRepository.getExpiryDateOfAlacarte(smartcard, packageid);

		} catch (Exception e) {
			System.out.println("Exception in common class get expiry date of alacarte:" + e.getMessage());
		}
		return expirydate;
	}

	public SubscriberMst getSubscriberDetailsforInsertSmartcard(int subid) {
		SubscriberMst sub = new SubscriberMst();
		try {
			sub = subscribermstRepository.getSubscriberDetailsforInsertSmartcard(subid);
		} catch (Exception e) {
			System.out
					.println("Exception in common class get subscriber details for insert smartcard:" + e.getMessage());
		}
		return sub;

	}

	public int getTransactionIdBySmartcard(String smartcard) {
		int transactionid = 0;
		try {
			String transaction = smartcardpackageRepository.getTransactionIdBySmartcard(smartcard);
			transactionid = Integer.parseInt(transaction);

		} catch (Exception e) {
			System.out.println("Exception in common class get transaction id:" + e.getMessage());
		}
		return transactionid;
	}

	public String getNewBase(String smartcard) {
		String base = "";
		try {
			base = smartcardrechargeRepository.getBase(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class get new base:" + e.getMessage());
		}
		return base;
	}

	public List<PackageInformation> getPackInfo(String productlist, int castype, int viewabledays) {
		List<PackageInformation> list = new ArrayList<>();
		try {
			System.out.println("productlist:" + productlist + "casype" + castype);
			list = packagemasterRepository.getPackageInfo(productlist, castype);
			for (PackageInformation p : list) {
				p.setDays(viewabledays);
			}
		} catch (Exception e) {
			System.out.println("Exception in common class get package info:" + e.getMessage());
		}
		return list;
	}

	public List<PackageInformation> getPackaInfoRefund(String productlist, int viewabledays, String smartcard) {
		List<PackageInformation> list = new ArrayList<>();
		try {
			productlist = productlist.endsWith(",") ? productlist.substring(0, productlist.length() - 1) : productlist;
			productlist = productlist == null || productlist.equals("") ? "0" : productlist;
			List<Integer> channelvalue = Arrays.stream(productlist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			System.out.println("productlist:" + productlist);

			String idlist = rechargelogRepository.getMaxIdBySmartcardAndProductList(smartcard, channelvalue);
			idlist = idlist == null || idlist.equals("") ? "0" : idlist;
			idlist = idlist.endsWith(",") ? idlist.substring(0, idlist.length() - 1) : idlist;

			List<Integer> idvaluevalue = Arrays.stream(idlist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			list = packagemasterRepository.getPackInfoRefund1(idvaluevalue);
			System.out.println("list:" + list);
			if (list.size() > 0) {
				for (PackageInformation p : list) {
					p.setDays(viewabledays);
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get package info refund:" + e.getMessage());
		}
		return list;

	}

	public int getBasedIdByChannellist(String channellist, Integer type) {
		int id = 0;
		try {
			if (channellist != null && type != null) {
				Integer rid = packagemasterRepository.getBasedIdBychannelist(channellist, type);
				if (rid != null) {
					id = rid;
				}

			}
		} catch (Exception e) {
			System.out.println("Exception in common class get Based Id:" + e.getMessage());
		}
		return id;
	}

	public int getRetailerIdBySmartcardType(String smartcard, int type) {
		int id = 0;
		try {
			String eid = rechargelogRepository.getRetailerIdBySmartcardType(smartcard, type);
			id = eid != null ? Integer.parseInt(eid) : id;
		} catch (Exception e) {
			System.out.println("Exception in common class get count by lco smartcard:" + e.getMessage());
		}
		return id;
	}

	public int getReferenceIdById(int id, int type) {
		int packageid = 0;
		try {
			Integer value = packagemasterRepository.getReferenceIdById(id, type);
			packageid = value != null ? value : 0;
		} catch (Exception e) {
			System.out.println("Exception in common class get packageid by referenceid:" + e.getMessage());
		}
		return packageid;
	}

	public int getPackageIdByOrderid(int orderid) {
		int packageid = 0;
		try {
			if (orderid != 0) {
				Packages pack = packagesRepository.getByOrderid(orderid);
				packageid = pack != null ? pack.getPackageid() : 0;
			}
		} catch (Exception e) {
			System.out.println("Exception in common getPackageIdByOrderid" + e.getMessage());
		}
		return packageid;
	}

	public double getsublco_rate(int op_id, int retailerId, int package_id, int days, int lco_group_id, int pmId) {
		double amount = 0.0;
		try {
			System.out.println("rate:sublcorate" + retailerId);
			int count = getsublcoPackCount(op_id, retailerId, package_id);
			if (count == 0) {
				if (packagemasterRepository.checkPackUnderLcoGroup(lco_group_id, pmId) > 0) {
					amount = packagemasterRepository.findMsoAmountForLcoGroup(package_id, lco_group_id, days);
				} else {
					amount = packagemasterRepository.findMsoAmount(pmId, days);
				}
			} else {
				amount = packagemasterRepository.getMsoAmountNotInLcoGroup(days, lco_group_id, op_id, package_id,
						retailerId);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get sublco rate:" + e.getMessage());
		}
		return amount;
	}

	public int getsublcoPackCount(int op_id, int retailerId, int package_id) {
		int count = 0;
		try {

			count = sublcorateRepository.getSubLcoPackCount(op_id, retailerId, package_id);
		} catch (Exception e) {
			System.out.println("Excetpion in common class get sublco pack count:" + e.getMessage());
		}
		return count;
	}

	public boolean checkWalletBalance(int retailerid) {
		boolean result = false;
		try {
			int countresult = retailermasterRepository.CheckWalletBalance(retailerid);
			if (countresult > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Excetpion in common class check wallet balance:" + e.getMessage());
		}
		return result;
	}

	public int CheckSublcoDiscount(Integer retailerid)

	{
		int result = 0;
		try {
			if (retailerid != null) {
				Integer Gresult = retailermasterRepository.checkIsSublcoDiscount(retailerid);
				if (Gresult != null) {
					result = Gresult;
				}
			}
		} catch (Exception e) {
			System.out.println("Excetpion in common class check sublco discount:" + e.getMessage());
		}
		return result;

	}

	public boolean checkIsFullRefund(int operatorid)

	{
		boolean result = false;
		try {
			result = operatorRepository.checkIsfullRefund(operatorid);

		} catch (Exception e) {
			System.out.println("Excetpion in common class check is full refund:" + e.getMessage());
		}

		return result;
	}

	public PackageInformation getBaseAddonAlacarteDetails(String channellist) {
		PackageInformation pack = new PackageInformation();
		try {
			pack = packagemasterRepository.getBaseAddonAlacart(channellist);
		} catch (Exception e) {
			System.out.println("Excetpion in common class check baseddonalacarte details:" + e.getMessage());
		}
		return pack;
	}

	public List<PackageInformation> getPerDayAmountRefund(String channellist, int days, String smartcard) {
		List<PackageInformation> packinfo = new ArrayList<>();
		try {
			channellist = channellist.replaceAll(",$", "");
			channellist = channellist != null ? channellist : "0";
			// Get the max IDs for each package ID
//			List<Integer> maxIds = rechargelogRepository.findMaxIdsBySmartcard(smartcard, channellist);
			List<Integer> channelvalue = Arrays.stream(channellist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			String maxIds = rechargelogRepository.findMaxIdsBySmartcardChanlist(smartcard, channelvalue);
			maxIds = maxIds != null ? maxIds : "0";
			List<Integer> idvalue = Arrays.stream(maxIds.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList()); // Fetch the refund details based on max IDs
			packinfo = packagemasterRepository.getPerDayAmountRefund1(idvalue);
			if (!packinfo.isEmpty()) {
				for (PackageInformation packageInfo : packinfo) {

					packageInfo.setDays(days); // Manually set the days value
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in common class per day amount refund " + e.getMessage());
		}
		return packinfo;
	}

	public double getPerDayAmountMsoRefund(String channellist, String smartcard) {
		double msoamount = 0.00;
		try {
			System.out.println("channellist:**" + channellist);
			channellist = channellist.replaceAll(",$", "");
			List<Integer> chanvalue = Arrays.stream(channellist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
//			List<Integer> maxIds = rechargelogRepository.findMaxIdsBySmartcard(smartcard, channellist);kk
			String maxIds = rechargelogRepository.getMaxIdBySmartcardAndProductList(smartcard, chanvalue);
			maxIds = maxIds == null || maxIds.equals("") ? "0" : maxIds;
			maxIds = maxIds.endsWith(",") ? maxIds.substring(0, maxIds.length() - 1) : maxIds;
			System.out.println("maxIds:**" + maxIds);
			//
			List<Integer> idvalue = Arrays.stream(maxIds.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());

			System.out.println("idvalue:" + idvalue);
			Double msoa = rechargelogRepository.getperdaymsoamount(idvalue);
			//
//			Double msoa = rechargelogRepository.getperdaymsoamount(maxIds);

			msoamount = msoa == null ? 0.00 : msoa;

			System.out.println("msoamount:" + msoamount);
		} catch (Exception e) {
			System.out.println("Exception in commong class per day amount refund by mso:" + e.getMessage());
		}
		return msoamount;
	}

	public double getPerDayLcoCommissionRefund(String channellist, String smartcard) {
		double msoamount = 0.00;
		try {
			System.out.println("channellist:**" + channellist);
			channellist = channellist.replaceAll(",$", "");
//			List<Integer> maxIds = rechargelogRepository.findMaxIdsBySmartcard(smartcard, channellist);kk
			List<Integer> chanvalue = Arrays.stream(channellist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());

			String maxIds = rechargelogRepository.getMaxIdBySmartcardAndProductList(smartcard, chanvalue);
			maxIds = maxIds == null || maxIds.equals("") ? "0" : maxIds;
			maxIds = maxIds.endsWith(",") ? maxIds.substring(0, maxIds.length() - 1) : maxIds;
			System.out.println("maxIds:**" + maxIds);
			List<Integer> maxidvalue = Arrays.stream(maxIds.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			Double msoa = rechargelogRepository.getperdayLcoCommission(maxidvalue);
			msoamount = msoa == null ? 0.00 : msoa;

			System.out.println("msoamount:" + msoamount);
		} catch (Exception e) {
			System.out.println("Exception in commong class per day amount refund by mso:" + e.getMessage());
		}
		return msoamount;
	}

	public double getPerDayAmountLcoRefund(String channellist, String smartcard) {
		double lcoamount = 0.00;
		try {
			channellist = channellist.replaceAll(",$", "");
			List<Integer> chanvalue = Arrays.stream(channellist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			List<Integer> maxIds = rechargelogRepository.findMaxIdsBySmartcard(smartcard, chanvalue);
			lcoamount = rechargelogRepository.getperdaylcoamount(maxIds);
		} catch (Exception e) {
			System.out.println("per day amount refund by lco" + e.getMessage());
		}
		return lcoamount;
	}

	public List<PackageInformation> getPackInfoRefund(String channellist, int days, String smartcard) {
		List<PackageInformation> packinfo = new ArrayList<>();
		try {
			channellist = channellist.replaceAll(",$", "");
			// Get the max IDs for each package ID
			List<Integer> chanvalue = Arrays.stream(channellist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			String maxIds = rechargelogRepository.findMaxIdsBySmartcardChanlist(smartcard, chanvalue);
			// Fetch the refund details based on max IDs
			List<Integer> idvalue = Arrays.stream(maxIds.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			packinfo = packagemasterRepository.getPerDayAmountRefund1(idvalue);
			for (PackageInformation packageInfo : packinfo) {
				packageInfo.setDays(days); // Manually set the days value
			}
		} catch (Exception e) {
			System.out.println("per day amount refund " + e.getMessage());
		}
		return packinfo;
	}

	public boolean insert_block_history(String smartcard, String remarks1) {
		boolean result = false;
		try {
			SubscriberAccounts sa = getSubAccountsDetailsBySmartcard(smartcard);
			SubscriberMst sub = getSubscriberMstDetailsbySubId(sa.getSubid());
			SmartcardPackage sp = smartcardpackageRepository.findBySmartcard(smartcard);
			BlockHistory bl = new BlockHistory();
			bl.setSmartcard(smartcard);
			bl.setBoxId(sa.getBoxid());
			bl.setSubId(sa.getSubid());
			bl.setOperatorId(sub.getOperatorid());
			bl.setRemarks1(remarks1);
			bl.setCastype(sa.getCastype());
			bl.setPackageId(sp.getPackageid());
			bl.setLogDate(Dateformat.getCurrentDatetime());
			blockhistoryRepository.save(bl);

		} catch (Exception e) {
			System.out.println("Exception in common class insert block history:" + e.getMessage());
		}
		return result;
	}

	public boolean update_sub_acc_block(String smartcard) {
		boolean result = false;
		try {
			int updateresult = subscriberaccountsRepository.UpdateIsblcok(smartcard);
			if (updateresult > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update_sub_acc_block status:" + e.getMessage());
		}
		return result;

	}

	public List<PackageInformation> CancelCalculation(int days, int castype, String productlist, String smartcard,
			String role) {
		List<PackageInformation> list = new ArrayList<>();
		try {
			System.out.println("days:" + days + "productlist:" + productlist);
			if (castype != pt.fcastype) {
				System.out.println("rcas******:");
				list = packagemasterRepository.CancelCalculationForAll(productlist, days);
			} else {
				list = packagemasterRepository.CancelCalculationFcas(productlist, days);
			}
			for (PackageInformation p : list) {

				System.out.println("msoamount***********:" + p.getMsoamount());
				double refundmsoamount = 0.0;
				if (role.equalsIgnoreCase("ROLE_SUBLCO")) {
					refundmsoamount = getPerDayAmountSublcoRefund(String.valueOf(p.getPackageid()), smartcard) * days;
					System.out.println("refundsublcoamount:" + refundmsoamount);
				} else {
					refundmsoamount = getPerDayAmountMsoRefund(String.valueOf(p.getPackageid()), smartcard) * days;
				}
				refundmsoamount = Math.round(refundmsoamount);
				p.setDays(days);
				p.setRefundproductrate(refundmsoamount);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get cancel product details:" + e.getMessage());
		}
		return list;

	}

	public List<PackageInformation> CancelCalculationBySmartcard(String smartcard, int days, int castype,
			String productlist) {
		List<PackageInformation> list = new ArrayList<>();
		try {
			if (castype != pt.fcastype) {
				list = packagemasterRepository.CancelCalculationForAll(productlist, days);
			} else {
				list = packagemasterRepository.CancelCalculationFcas(productlist, days);
			}
			for (PackageInformation p : list) {
				double mso_refund_amount = getPerDayAmountMsoRefund(String.valueOf(p.getPackageid()), smartcard);
				mso_refund_amount = mso_refund_amount * days;
				System.out.println("msorefundamount:" + mso_refund_amount + "id:" + p.getPackageid());
				p.setDays(days);
				p.setRefundproductrate(mso_refund_amount);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get cancel product details:" + e.getMessage());
		}
		return list;

	}

	public List<PackageInformation> RemoveProductListBySmartcard(String smartcard, int days, String productlist) {
		List<PackageInformation> list = new ArrayList<>();
		try {
			//

			List<Integer> idvalue = Arrays.stream(productlist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());

			System.out.println("idvalue:" + idvalue);
			list = packagemasterRepository.RemoveProdIdList1(smartcard, days, idvalue);
			for (PackageInformation p : list) {
				p.setRefundproductrate(p.getMsoamount().doubleValue());
			}
		} catch (Exception e) {
			System.out.println("Exception in common class get remove product details:" + e.getMessage());
		}
		return list;
	}

	public boolean pinchange_update(String smartcard, String pinnumber) {
		boolean result = false;
		try {

			int updateresult = subscriberaccountsRepository.UpdatePinNumber(smartcard, pinnumber);
			if (updateresult > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class change pin number:" + e.getMessage());
		}
		return result;
	}

	public SmartcardPackage getSmartcardPackage(String smartcard) {
		SmartcardPackage sp = new SmartcardPackage();
		try {
			sp = smartcardpackageRepository.findBySmartcard(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class get smartcard package:" + e.getMessage());
		}
		return sp;
	}

	public Packages getPacakgesByOrderId(int orderid) {
		Packages pack = new Packages();
		try {
			pack = packagesRepository.getByOrderid(orderid);
		} catch (Exception e) {
			System.out.println("Exception in common class get  package:" + e.getMessage());
		}
		return pack;
	}

	public int checkPvrBySmartcard(String smartcard) {
		int count = 0;
		try {
			count = subscriberpvrinfoRepository.CheckPvrCountBySmartcard(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class check pvr count:" + e.getMessage());
		}
		return count;
	}

	public boolean PVR_insert_update(String smartcard, Boolean pvrstatus) {
		boolean result = false;
		try {

			int count = checkPvrBySmartcard(smartcard);

			SubscriberPvrInfo sp = new SubscriberPvrInfo();
			sp.setSmartcard(smartcard);
			sp.setHdpvrsupport(is.false_isactive);// false for hdpvr support
			sp.setHdsupport(is.false_isactive);// fasle for hd support
			sp.setCreateddate(Dateformat.getcurrentdatetime());

			if (count == 0) {
				sp.setPvrsupport(pvrstatus);
				sp.setIsactive(is.true_isactive);// isactive true
				subscriberpvrinfoRepository.save(sp);
			}
			if (count == 1) {

				subscriberpvrinfoRepository.UpdatePvrstatus(smartcard, pvrstatus);

			}

		} catch (Exception e) {
			System.out.println("Exception in common class pvr update:" + e.getMessage());
		}
		return result;
	}

	public int getSubIdByBoxid(String box_id) {
		int subid = 0;
		try {
			subid = subscriberaccountsRepository.getSubIdByBoxid(box_id);

		} catch (Exception e) {
			System.out.println("Exception in get subId by Boxid:" + e.getMessage());
		}
		return subid;
	}

	public int getSubIdBySmartcard(String smartcard) {
		int subid = 0;
		try {
			subid = subscriberaccountsRepository.getSubIdBySmartcard(smartcard);

		} catch (Exception e) {
			System.out.println("Exception in get subId by smartcard:" + e.getMessage());
		}
		return subid;
	}

	public String getBoxidBySmartcard(String smartcard) {
		String boxid = "";
		try {
			boxid = subscriberaccountsRepository.getBoxidBySmartcard(smartcard);

		} catch (Exception e) {
			System.out.println("Exception in getBoxidBySmartcard:" + e.getMessage());
		}
		return boxid;
	}

	public Operator getOperator(int operatorid) {
		Operator op = new Operator();
		try {
			op = operatorRepository.getOperatorByOperatorId(operatorid);
		} catch (Exception e) {
			System.out.println("Exception in get operator by Operatorid:" + e.getMessage());
		}
		return op;
	}

	public boolean insert_box_update_history(String old_box_id, String new_box_id, String smartcard) {
		boolean result = false;
		try {
			BoxUpdateHistory bu = new BoxUpdateHistory();
			bu.setNewBoxId(new_box_id);
			bu.setOldBoxId(old_box_id);
			bu.setSmartCard(smartcard);
			int subid = getSubId_By_Smartcard(smartcard);
			bu.setSubId(subid);
			bu.setUpdatedDate(Dateformat.getCurrentDatetime());
			boxupdatehistoryRepository.save(bu);
			if (bu != null) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class insert box update history:" + e.getMessage());
			return result;
		}
		return result;
	}

	public boolean update_subscriber_accounts_suspend(SubscriberInfo as) {
		boolean result = false;
		try {
			if (subscriberaccountsRepository.update_subscriber_accounts_suspend(as.getDayPerView(), as.getBalance(),
					as.getExpiryDate(), as.getNewProductList(), as.getIntendId()) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update subscriber accounts: " + e.getMessage());
		}
		return result;
	}

	public boolean update_subscriber_accounts_Resume(SubscriberInfo as) {
		boolean result = false;
		try {
			if (subscriberaccountsRepository.update_subscriber_accounts_resume(as.getDayPerView(), as.getBalance(),
					as.getExpiryDate(), as.getNewProductList(), as.getIntendId()) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update subscriber accounts: " + e.getMessage());
		}
		return result;
	}

	public void InsertsmartcardSuspend(SubscriberInfo sa, int castype) {
		try {

			int subid = (int) sa.getSubscriberId();
			smartcardRecharge sr = smartcardrechargeRepository.getBySmartcardLastRecord(sa.getIntendId());
			int packageid = sr != null ? sr.getNewBase() : 0;
			SmartcardSuspend al = new SmartcardSuspend(sa.getIntendId(), Dateformat.getcurrentdatetime(), true, castype,
					subid, sa.getIp(), String.valueOf(sa.getSuspendBy()), sa.getRemarks(), sa.getOldRemainingDays(),
					sa.getCardOldBalance(), sa.getOldDayPerView(), sa.getRemoveProductList(), packageid);
			smartcardsuspendRepository.save(al);

		} catch (Exception e) {
			System.out.println("Exception in common class Insert smartcard suspend:" + e.getMessage());
		}
	}

	public void UpdateResumeLog(SubscriberInfo sa) {
		try {
			int max_id = smartcardsuspendRepository.getBySmartcard(sa.getIntendId()).getId();
			smartcardsuspendRepository.update(sa.getIntendId(), sa.getIp(), String.valueOf(sa.getResumeBy()), max_id,
					sa.getRemarks(), sa.getExpiryDate());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public Boolean checkPackageUnderLcoGroup(int lcogroupid, int packid) {
		boolean result = false;
		try {
			Integer res = packagemasterRepository.checkPackUnderLcoGroup(lcogroupid, packid);
			if (res != null && res > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class check package is under lco group:" + e.getMessage());
		}
		return result;
	}

	public SmartcardSuspend getSmartcardSuspendBysmartcard(String smartcard) {
		SmartcardSuspend sup = new SmartcardSuspend();
		try {
			sup = smartcardsuspendRepository.getBySmartcard(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class get smartcard suspend details:" + e.getMessage());
		}
		return sup;
	}

	public int update_subscriber_accounts_reactivation(String smartcard) {
		int res = 0;
		try {
			res = subscriberaccountsRepository.update_subscriber_accounts_reactivation(smartcard);

		} catch (Exception e) {
			System.out.println("Exception in common class update subscriber accounts reactivation:" + e.getMessage());
		}
		return res;
	}

	public List<ChannelDTO> getChannelDetailsByChannelList(String channellist) {
		List<ChannelDTO> list = new ArrayList<>();
		try {
			channellist = channellist.endsWith(",") ? channellist.substring(0, channellist.length() - 1) : channellist;
			List<ChannelDTO> chanlist = channelRepository.getChannelDetails(channellist);
			if (!chanlist.isEmpty()) {
				list = chanlist;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getchanneldetails" + e.getMessage());
		}
		return list;
	}

	public String getchannellistbyAddonpackageid(int packageid) {
		String result = "";
		try {
			int orderid = packagemasterRepository.getById(packageid).getReferenceid();

			result = addonpackRepository.getChannellistByorderId(orderid).getAddon_channel_list();

		} catch (Exception e) {
			System.out.println("Exception in common class get channellist addon packageid:" + e.getMessage());
		}
		return result;
	}

	public List<smartcardRecharge> getsmartcardRechargeDetails(String smartcard) {
		List<smartcardRecharge> list = new ArrayList<>();
		try {

			list = smartcardrechargeRepository.getSmartcardRechargeDetails(smartcard);
			if (!list.isEmpty()) {
				for (smartcardRecharge sr : list) {
					String[] old_ = sr.getOldProduct().split(",");
					String[] new_ = sr.getNewProduct().split(",");

					List<String> list1 = new ArrayList<>();
					List<String> list2 = new ArrayList<>();

					for (String s : old_) {
						if (s.length() > 0) {
							list1.add(s);
						}

					}

					for (String s : new_) {
						if (s.length() > 0) {
							list2.add(s);
						}

					}
					List<String> union = new ArrayList<String>(list1);
					union.addAll(list2);
					// Prepare an intersection
					List<String> intersection = new ArrayList<String>(list1);
					intersection.retainAll(list2);
					// Subtract the intersection from the union
					union.removeAll(intersection);
					// Print the result
					String newlist = "0,";
					for (String n : union) {
						if (n.length() > 0) {
							newlist += n + ",";
						}
					}
					if (newlist.length() > 0 && !newlist.equals("0,")) {
						newlist = newlist;
					} else {
						newlist = sr.getNewProduct();
					}
					System.out.println("NEW LIST DECSRIPTION :" + newlist);
					newlist = newlist.endsWith(",") ? newlist.substring(0, newlist.length() - 1) : newlist;
					if (!newlist.equals("0")) {
						String remarks = packagemasterRepository.getPackageNameByProductlist(newlist);
						if (remarks != null) {
							sr.setRemarks1(remarks);
						} else {
							sr.setRemarks1("-");
						}
					}

					if (sr.getRemarks2() == null) {
						sr.setRemarks2("-");
					} else {
						sr.setRemarks2(sr.getRemarks2());
					}
				}

			}
		} catch (Exception e) {
			System.out.println("Exception in common class get smartcard recharge details" + e.getMessage());
		}
		System.out.println("smartcardrechargelist:" + list);
		return list;
	}

	public List<RechargeLogDTO> getrechargelistByMonthYearSmartcard(int month, int year, String smartcard) {
		List<RechargeLogDTO> list = new ArrayList<>();
		try {
			System.out.println("list********************:");
			list = rechargelogRepository.getRechargeLogListByMonthYearSmartcard(month, year, smartcard);
			System.out.println("list:" + list.size());
			if (!list.isEmpty()) {
				for (RechargeLogDTO rl : list) {
					System.out.println("list:" + rl.getPackagename());
					if (rl.getPackagename() != null) {
						String s[] = rl.getPackagename().split("Rs.");
						rl.setPackagename(s[0]);

					}
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in common class get smartcard recharge details by month year smartcard:"
					+ e.getMessage());
		}
		return list;
	}

	public SmartcardAllocation getSmartcardAllocationByBoxid(String boxid) {
		SmartcardAllocation smart = new SmartcardAllocation();
		try {

			smart = smartcardallocationRepository.getByBoxid(boxid);

		} catch (Exception e) {
			System.out.println("Exception in common class get smartcard allocation by boxid:" + e.getMessage());
			return smart;
		}
		return smart;
	}

	public boolean InsertSmartcardPairHistory(String smartcard, int subid, int type, boolean status) {
		boolean result = false;
		try {
			PairHistory ph = new PairHistory(smartcard, subid, type, Dateformat.getCurrentDatetime(), status);
			pairhistoryRepository.save(ph);
			if (ph != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get insert smartcard pair history:" + e.getMessage());
		}
		return result;
	}

	public boolean InsertSmartcardUpdateHisotry(String old_smartcard, String new_smartcard, String box_id, int subid) {
		boolean result = false;
		try {
			SmartCardUpdateHistory suh = new SmartCardUpdateHistory(old_smartcard, new_smartcard, box_id,
					Dateformat.getCurrentDatetime(), subid);
			smartcardupdatehistoryRepository.save(suh);
			if (suh != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class insert smartcard update history:" + e.getMessage());

		}
		return result;
	}

	public boolean UpdateUnpairSmartcardAllocation(String smartcard, String boxid) {
		boolean result = false;
		try {
			Integer res = smartcardallocationRepository.UpdateUnpairSmartcardAllocation(smartcard, boxid);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class update unpair smartcard allocation:" + e.getMessage());
		}
		return result;
	}

	public boolean UpdateUnpairSmartcardSubscriberAccounts(String smartcard, String boxid) {
		boolean result = false;
		try {
			Integer res = subscriberaccountsRepository.UpdateUnpairsmartcardSubscriberAccounts(smartcard, boxid);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class update unpair subscriber accounts:" + e.getMessage());
		}
		return result;
	}

	public boolean UpdateUnpairBoxidAllocation(String smartcard, String boxid) {
		boolean result = false;
		try {
			Integer res = smartcardallocationRepository.UpdateUnpairBoxidAllocation(smartcard, boxid);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class update unpair boxid allocation:" + e.getMessage());
		}
		return result;
	}

	public boolean UpdateUnpairBoxidSubscriberAccounts(String smartcard, String boxid) {
		boolean result = false;
		try {
			Integer res = subscriberaccountsRepository.UpdateUnpairBoxidSubscriberAccounts(smartcard, boxid);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class update unpair subscriber accounts:" + e.getMessage());
		}
		return result;
	}

	public boolean UpdateSmartcardPair(String smartcard, int type) {
		boolean result = false;
		try {
			Integer res = pairhistoryRepository.UpdateSmartcardPair(smartcard, type);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class update pair history:" + e.getMessage());
		}
		return result;
	}

	public boolean DeleteSmartcardAllocationSmartcard(String smartcard) {
		boolean result = false;
		try {
			Integer res = smartcardallocationRepository.DeletesmartcardInSmartcardAllocation(smartcard);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class delete smartcard allocation:" + e.getMessage());
		}
		return result;
	}

	public boolean DeleteSmartcardInSubscriberAccounts(String smartcard) {
		boolean result = false;
		try {
			Integer res = subscriberaccountsRepository.DeleteSmartcardInSubscriberAccoutns(smartcard);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class delete smartcard in subscriber accounts:" + e.getMessage());
		}
		return result;
	}

	public boolean ReplaceSmartcardInSmartcardAlloc(String smartcard, String boxid) {
		boolean result = false;
		try {
			Integer res = smartcardallocationRepository.UpdateReplaceSmartcard(smartcard, boxid);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class update replace smartcard allocation:" + e.getMessage());
		}
		return result;
	}

	public boolean ReplaceSmartcardInSubscriberAccounts(String smartcard, String boxid) {
		boolean result = false;
		try {
			Integer res = subscriberaccountsRepository.ReplaceSmartcardInSubscriberAccounts(smartcard, boxid);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class replace smartcard in subscriber accounts:" + e.getMessage());
		}
		return result;
	}

	public boolean ReplaceBoxidInSmartcardAlloc(String smartcard, String boxid) {
		boolean result = false;
		try {
			Integer res = smartcardallocationRepository.UpdateReplaceBoxid(smartcard, boxid);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class  replace boxid in smartcard allocation:" + e.getMessage());
		}
		return result;
	}

	public boolean ReplaceBoxidInSubscriberAccounts(String smartcard, String boxid) {
		boolean result = false;
		try {
			Integer res = subscriberaccountsRepository.ReplaceBoxidInSubscriberAccounts(smartcard, boxid);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class replace boxid in subscriber accounts:" + e.getMessage());
		}
		return result;
	}

	public boolean UpdateIsRecurringSubscriberAccounts(String smartcard, boolean isrecurring) {
		boolean result = false;
		try {

			if (subscriberaccountsRepository.UpdateIsrecuringSubscriberAccounts(smartcard, isrecurring) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update isrecurring subscriber accounts:" + e.getMessage());
		}
		return result;
	}

	public boolean UpdateIsRecurringSmartcardPackage(String smartcard, boolean isrecurring) {
		boolean result = false;
		try {

			if (smartcardpackageRepository.UpdateIsrecurringSmartcardPackage(smartcard, isrecurring) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update isrecurring smartcard package:" + e.getMessage());
		}
		return result;
	}

	public boolean UpdateIsRecurringAddonpackage(String smartcard, boolean isrecurring) {
		boolean result = false;
		try {

			if (addonpackagemstRepository.UddateIsrecuringAddonPacakgeMst(smartcard, isrecurring) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update isrecurring smartcard package:" + e.getMessage());
		}
		return result;
	}

	public boolean UpdateIsRecurringAlacarte(String smartcard, boolean isrecurring) {
		boolean result = false;
		try {

			if (alacarteRepository.UpdateIsrecuringAlacarte(smartcard, isrecurring) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update isrecurring smartcard package:" + e.getMessage());
		}
		return result;
	}

	public String getexistingSmartcardRechargeExpiryDate(String smartcard) {
		String result = "";
		try {
			result = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard).getNewExpiryDate();

		} catch (Exception e) {
			System.out.println("Exception in common class get existing package expiry date:" + e.getMessage());
		}
		return result;

	}

	public String getPackageIdByLcogroupidAndCastype(int lcogroupid, int castype) {
		String result = "";
		try {
			result = packagemasterRepository.getPackIdByLcogroupIdAndCastype(lcogroupid, castype);

		} catch (Exception e) {
			System.out.println("Exception in common class get packageidbylcogroupidandcastype:" + e.getMessage());
		}
		return result;

	}

	public String getPackageIdByLcogroupidAndCastypeDistributor(int lcogroupid, int castype, boolean isdistributor) {
		String result = "";
		try {
			result = packagemasterRepository.getPackIdByLcogroupIdAndCastypeDistributor(lcogroupid, castype,
					isdistributor);

		} catch (Exception e) {
			System.out.println("Exception in common class get packageidbylcogroupidandcastype:" + e.getMessage());
		}
		return result;

	}

	public boolean checkLCOGroupChange(String subscription_product_list, String under_lcoGrup_product_list) {

		Set<String> rf = convertArrayToSet(subscription_product_list.split(","));
		Set<String> rl = convertArrayToSet(under_lcoGrup_product_list.split(","));
		int originalsize = rf.size();
		System.out.println("originalsize ===" + originalsize);
		rf.removeAll(rl);
		System.out.println("rf here  ==" + rf);
		return (rf.isEmpty() || rf.size() == originalsize);

	}

	public static <T> Set<T> convertArrayToSet(T array[]) {
		// Create an empty Set
		Set<T> set = new HashSet<>();
		// Iterate through the array
		set.addAll(Arrays.asList(array)); // Add each element into the set
		// Return the converted Set
		return set;
	}

	public String new_chanlist_productNew(String smartcard, List<Integer> addonList) {
		String new_chnalist = "";
		try {

			String newproductList = "";
			for (Integer i : addonList) {
				newproductList += i + ",";
			}
			newproductList = newproductList.endsWith(",") ? newproductList.substring(0, newproductList.length() - 1)
					: newproductList;
			new_chnalist = newproductList;

		} catch (Exception e) {
			System.out.println("Exception in new_chanlist_product:" + e.getMessage());
		}
		return new_chnalist;
	}

	public String new_chanlist_product(String smartcard, List<Integer> addonList, int Useragent) {
		String new_chanlist = "";
		try {
			System.out.println("smartcard***:" + smartcard + "addonlsit:" + addonList + "useragent" + Useragent);
			String existingProductList = "0";

			if (checkSmartcardExpiryStatus(smartcard)) {
				existingProductList = GetCardCurrentChannellist(smartcard, Useragent);
			} else {
				existingProductList = "0";
			}

//	            System.out.println("existingProductList : " + existingProductList);
			String newproductList = "";
			for (Integer i : addonList) {
				newproductList += i + ",";
			}
			newproductList = newproductList.endsWith(",") ? newproductList.substring(0, newproductList.length() - 1)
					: newproductList;
			new_chanlist = existingProductList + "," + newproductList;

		} catch (Exception e) {
			System.out.println("new_chanlist_product************** :" + e.getMessage());
		}
		System.out.println("new_chanlist:" + new_chanlist);
		return new_chanlist;
	}

	public int getPlanIdByDays(int days) {
		int id = 0;
		try {
			Integer result = packageplanRepository.getPackagePlanByDays(days).getId();
			if (result != null) {
				id = result;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get planid by days:" + e.getMessage());
		}
		return id;
	}

	public boolean getPackageWiseDiscount(int operatorid, int discountype) {
		boolean result = false;
		try {

			Integer res = operatorRepository.getPackageWiseDiscount(operatorid, discountype);

			if (res != null && res > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get pacakgewise discount:" + e.getMessage());
		}
		return result;
	}

	public PackageMaster getBaseByChannellistType(String channellist, Integer type) {
		PackageMaster pm = new PackageMaster();
		try {
			if (channellist != null && type != null) {
				PackageMaster rpm = packagemasterRepository.getBasedBychannelistType(channellist, type);
				if (rpm != null) {
					pm = rpm;

				}
			}
		} catch (Exception e) {
			System.out
					.println("Exception in common class get package master by channellist and type:" + e.getMessage());
		}
		return pm;
	}

	public double getDiscountByOperatorPackageidAndMonth(int operatorid, int packageid, int month, int packagetype) {
		double result = 0.00;
		try {
			System.out.println(
					"packagetype:" + packagetype + "opid:" + operatorid + "packageid:" + packageid + "month:" + month);
			Operator op = operatorRepository.getOperatorByOperatorId(operatorid);
			if (op.isIsdiscount()) {

				Integer count = discountmstRepository.getCountByOperatoridPackAndPlan(operatorid, pt.subDiscountType,
						month, packageid, packagetype);

				if (count == 1) {
					result = discountmstRepository.getDiscountvalueBy(operatorid, pt.subDiscountType, month, packageid,
							packagetype);
				}

			}

		} catch (Exception e) {
			System.out
					.println("Exception in common class get discount by operator plan and packageid:" + e.getMessage());
		}
		return result;
	}

	public double getMsoDiscountByOperatorPackageidAndMonth(int operatorid, String packageid, int month,
			int packagetype) {
		double result = 0.00;
		try {
			System.out.println("packageid:" + packageid + "operatorid:" + operatorid);
			packageid = packageid.endsWith(",") ? packageid.substring(0, packageid.length() - 1) : packageid;
			List<Integer> intpackid = Arrays.stream(packageid.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());

			Operator op = operatorRepository.getOperatorByOperatorId(operatorid);
			if (op.isIsmsodiscount()) {

				Integer count = discountmstRepository.getCountByOperatoridPackAndPlanMsodiscount(pt.subDiscountType,
						month, intpackid, packagetype);

				if (count == 1) {
					result = discountmstRepository.getDiscountvalueByOpDisMonPackMso(pt.subDiscountType, month,
							intpackid, packagetype);
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in common class getMsoDiscountByOperatorPackageidAndMonth:" + e.getMessage());
		}
		return result;
	}

	public List<Double> GET_DISCOUNT_DETAILS(int opid, String smartcard, String package_list, int viewableDays,
			int plantype, String plan, int retailerid, int userAgent, int rdays) {
		List<Double> amount = new ArrayList<>();
		System.out.println(opid + "smartcard: " + smartcard + "packageid: " + package_list + " viewabledays"
				+ viewableDays + " plantype:" + plantype + "plan: " + plan);
		try {
			if (viewableDays == 0) {
//				viewableDays = GET_RECHARGE_DAYS(smartcard, package_list, plantype, plan, userAgent);
				smartcardRecharge oldobject = getSmartcardInfo(smartcard, userAgent);
				if (plantype != 0) {
					AmountCalculationByPlan amounc = getAmountCalculationByPlan(plantype, package_list, plan,
							is.initial_integer_value, oldobject.getNewExpiryDate(), smartcard);// type not used so
																								// passing 0
					// value
					viewableDays = amounc.getViewabledays();
				} else {
					viewableDays = rdays;

				}

			}
			System.out.println("viewabledays:" + viewableDays);
			int lco_group_id = operatorRepository.getlcogroupid(opid);

			boolean is_planwisediscount = getPackageWiseDiscount(opid, pt.subDiscountType);

			double base_cus_amt = 0, cus_pay_amt = 0, withoutbase = 0, sublco_rate = 0.0;
			PackageMaster object = getBaseByChannellistType(package_list, pt.basetype);

			int new_pack_id = getPackageIdByOrderid(object.getReferenceid());
			System.out.println("new_pack_id:" + new_pack_id);
			System.out.println("retailerid:" + retailerid + "lcogroupid:" + lco_group_id + "id:" + object.getId()
					+ "is_planwisediscount:" + is_planwisediscount);
			double addondiscount = 0.0;
			int check_sublcorate = 0;
			if (retailerid != 0 && userAgent == 4) {
				check_sublcorate = CheckSublcoDiscount(retailerid);
			}
			if (plantype == 1 && is_planwisediscount) {
				int days = getPlanDays(Integer.parseInt(plan));

				int month = days / 30;
				double discount = getDiscountByOperatorPackageidAndMonth(opid, new_pack_id, month, 1);
				System.out.println(" planwise base discount:" + discount);
				//
				addondiscount = getAddondiscount(package_list, opid, month, 2, is_planwisediscount, 0, smartcard, 0.0,
						0);// 2 is addon type

				double bothdisount = discount + addondiscount;
				System.out.println("bothdiscount:" + bothdisount);
				//
				base_cus_amt = Double
						.valueOf(df2.format(((object.getCustomeramount().doubleValue() / 30) * days) - discount));

				cus_pay_amt = Double
						.valueOf(df2.format(getPerDayCustomerAmountByDays(package_list, days) - bothdisount));
				if (check_sublcorate == 0) {
					withoutbase = Double.valueOf(
							df2.format(getPerdayMsoAmountWithoutBase(package_list, days,check_sublcorate) - addondiscount));
				} else {
					withoutbase = Double.valueOf(df2.format(getPerdayMsoAmountWithoutBase(package_list, days,check_sublcorate)));
				}
				sublco_rate = Double.valueOf(
						df2.format(getSublcoRate(opid, retailerid, new_pack_id, days, lco_group_id, object.getId())));
				System.out.println("sublcorate:" + sublco_rate + "cuspayamount:" + cus_pay_amt + "discount" + discount
						+ "withoutbase:" + withoutbase);
				amount.add(base_cus_amt);// base_cus_amt
				amount.add(cus_pay_amt);// cus_pay_amt
				amount.add(bothdisount);// discount_amt
				amount.add(withoutbase); // without base amount
				amount.add(sublco_rate);// sublco amount

			} else if (!is_planwisediscount || plantype == 0) {// plantype 0 for base change not expiry
				int area_id = subscribermstRepository.getAreaidBySmartcard(smartcard);

				double month_discount = getDiscountByOpAreaPack(opid, new_pack_id, area_id, smartcard,
						object.getLcocommission(), 1);

//				double discount = (month_discount / 30) * viewableDays;
				System.out.println("not planwiise base discount:" + month_discount + "month_discount" + month_discount);

				//

				addondiscount = getAddondiscount(package_list, opid, 0, 2, false, area_id, smartcard,
						object.getLcocommission(), viewableDays);// 2 is addon type
				double bothdisount = month_discount + addondiscount;
				System.out.println("bothdiscount:" + bothdisount + "addondiscount:" + addondiscount);
				//

				base_cus_amt = Double.valueOf(
						df2.format(((object.getCustomeramount().doubleValue() / 30) * viewableDays) - month_discount));
				cus_pay_amt = Double
						.valueOf(df2.format((getPerDayCustomerAmountByDays(package_list, viewableDays)) - bothdisount));

				if (check_sublcorate == 0) {
					withoutbase = Double.valueOf(
							df2.format(getPerdayMsoAmountWithoutBase(package_list, viewableDays,check_sublcorate) - addondiscount));
				} else {
					withoutbase = Double
							.valueOf(df2.format(getPerdayMsoAmountWithoutBase(package_list, viewableDays,check_sublcorate)));
				}
				sublco_rate = Double.valueOf(df2.format(
						getSublcoRate(opid, retailerid, new_pack_id, viewableDays, lco_group_id, object.getId())));
				System.out.println("sublcorate:" + sublco_rate + "cuspayamount:" + cus_pay_amt + "discount"
						+ month_discount + "withoutbase:" + withoutbase + "month_discount:" + month_discount);
				amount.add(base_cus_amt);// base_cus_amt
				amount.add(cus_pay_amt);// cus_pay_amt
				amount.add(bothdisount);// discount_amt
				amount.add(withoutbase);// without base amount
				amount.add(sublco_rate);// sublco amount
			}
			if (amount.isEmpty()) {
				amount.add(0.0); // base_cus_amt
				amount.add(0.0); // cus_pay_amt
				amount.add(0.0); // discount
				amount.add(0.0); // withoutbase
				amount.add(0.0); // sublco_rate
			}
		} catch (Exception e) {
			System.out.println("Exception in common class GET_DISCOUNT_DETAILS: " + e.getMessage());
		}
		System.out.println("amount for discount:" + amount);
		return amount;
	}

	public double getAddondiscount(String package_list, int opid, int month, int packagetype, boolean plandiscount,
			int area_id, String smartcard, double lcocommission, int viewableDays) {
		double addondiscount = 0.0;
		try {
			System.out.println("packagetype:" + packagetype);
			List<PackageMaster> addonlist = getAddonListByChannellistType(package_list, packagetype);

			if (!addonlist.isEmpty()) {
				if (plandiscount) {
					System.out.println("planwisediscount:" + packagetype);
					for (PackageMaster pk : addonlist) {
						int new_addonid = getAddonPackageIdByOrderid(pk.getReferenceid());
						addondiscount += getDiscountByOperatorPackageidAndMonth(opid, new_addonid, month, packagetype);
					}

				} else {
					System.out.println("notplanwisediscount:" + packagetype);
					for (PackageMaster pk : addonlist) {
						int new_addonid = getAddonPackageIdByOrderid(pk.getReferenceid());
						addondiscount += getDiscountByOpAreaPack(opid, new_addonid, area_id, smartcard, lcocommission,
								2);

					}

				}
			}
		} catch (Exception e) {
			System.out.println("amount for getAddondiscount:" + e.getMessage());
		}
		System.out.println("amount for getAddondiscount:" + addondiscount);
		return addondiscount;
	}

//	public int GET_RECHARGE_DAYS(String smartcard, String package_list, int plantype, String plan, int userAgent) {
//		int days = 0;
//		try {
//			smartcardRecharge oldobject = getSmartcardInfo(smartcard, userAgent);
//
//			switch (plantype) {
//			case 1:// month
//				days = packageplanRepository.getPackagePlan(Integer.parseInt(plan)).getDays();
//
//				break;
//			case 2:// date
//				String check_date = "";
//				if (is_not_expired(oldobject.getNewExpiryDate())) {
//					check_date = Dateformat.convertdate(oldobject.getNewExpiryDate()) + " 00:00:00";
//					days = get_days(Dateformat.convertdateymdhms(plan), check_date);
//				} else {
//					check_date = Dateformat.getcurrentdatesnew();
//					days = get_days(Dateformat.convertdateymdhms(plan), check_date);
//					days = days + 1;
//				}
//				break;
//			case 3:// amount
//				double amount = Math.round(Double.valueOf(plan));
//				days = (int) (amount / getPerdayCustomerAmount(package_list));
//				break;
//			case 4:// date-to-date
//				if (is_not_expired(oldobject.getNewExpiryDate())) {
//					check_date = Dateformat.convertdate(oldobject.getNewExpiryDate()) + " 00:00:00";
//					days = get_days(Dateformat.converttodatetodate(oldobject.getNewExpiryDate()), check_date);
//				} else {
//					check_date = Dateformat.getcurrentdatesnew();
//					days = get_days(Dateformat.converttodatetodate(Dateformat.getcurrentdate_ymd()), check_date);
//					days += 1;
//				}
//				break;
//			default:
//				break;
//			}
//
//		} catch (Exception e) {
//			System.out.println("Exception at SUBSCRIPTION_AMOUNT_CALCULATION: " + e.getMessage());
//		}
//		return days;
//	}

	public List<PackageInformation> getPerDayAmountBysublco(String channellist, int days, int retailerId,
			int operatorid, int packid, int newpackid, int lcogroupid) {
		List<PackageInformation> sublcolist = new ArrayList<>();
		try {
			int count = getsublcoPackCount(operatorid, retailerId, newpackid);
			int isChecked = packagemasterRepository.checkPackUnderLcoGroup(lcogroupid, packid);
			if (count == 0) {
				if (isChecked == 1) {
					sublcolist = packagemasterRepository.findWhenChecked(channellist, lcogroupid);
				} else {
					sublcolist = packagemasterRepository.findWhenNotChecked(channellist);
				}
			} else {
				sublcolist = packagemasterRepository.findWhenSublcoRateExists(channellist, retailerId, days);
			}
			if (!sublcolist.isEmpty()) {
				for (PackageInformation p : sublcolist) {
					p.setDays(days);
					p.setSublcocommission(p.getSublcorate());
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in common class per day amount by sublco :" + e.getMessage());
		}
		return sublcolist;
	}

	public String getnew_channellist(String smartcard, int newpackageid, int useragent) {

		String channelist = "";

		try {

			String channel_list = GetCardCurrentChannellist(smartcard, useragent);
			int basePID = packagemasterRepository.getBasedIdBychannelist(channel_list, pt.basetype);
			String temp[] = channel_list.split(",");
			String newChannellist = newpackageid + ",";
			for (int i = 0; i < temp.length; i++) {
				if (Integer.valueOf(temp[i]) != basePID) {
					newChannellist = newChannellist.concat(temp[i] + ",");
				}
			}
			newChannellist = newChannellist.replaceAll(",$", "");
			channelist = newChannellist;
			channelist = channelist.replaceAll(",$", "");
			channelist = channelist == null ? "0" : channelist;
			channelist = channelist.endsWith(",") ? channelist.substring(0, channelist.length() - 1) : channelist;
		} catch (Exception e) {
			System.out.println("Exception in common class getnew_channellist:" + e.getMessage());
		}
		return channelist;
	}

	@Transactional
	public void insert_bill_log(String smartcard, int sub_id, int op_id, BigDecimal due_amount, BigDecimal paidamount,
			String list, String expiry_date, int status, int useragent, String remarks, int retailer_id,
			String action) {
		try {
			SmartcardBillPayment object = new SmartcardBillPayment();
			BigDecimal oldBalance = subscriberaccountsRepository.findBySmartcard(smartcard).getBillbalance();

			// Calculate new balance
			BigDecimal newBalance = oldBalance.add(due_amount).subtract(paidamount);

			String packname = packagemasterRepository.packagenameList(list);
			object.setPackages(packname);
			object.setStatus(status);// bill type
			object.setSmartcard(smartcard);
			object.setOperatorId(op_id);
			object.setSubId(sub_id);
			object.setOldBalance(oldBalance);
			object.setDueAmount(due_amount);
			object.setPaidAmount(paidamount);
			object.setNewBalance(newBalance);
			object.setExpiryDate(expiry_date);
			object.setUseragent(String.valueOf(useragent));
			object.setRemarks(remarks);
			object.setLogDate(Dateformat.getcurrentdatetime());

			String old_expiry_date;
			if (action.contains("RECHARGE ACTIVE")) {
				old_expiry_date = smartcardbillpaymentRepository.getoldexpirydatebysmartcard(smartcard);
				object.setDueDate(old_expiry_date);
			} else {
				old_expiry_date = Dateformat.getCurrentDatetime();
				object.setDueDate(old_expiry_date);
			}

			// Set userAgentId based on the useragent value
			switch (useragent) {
			case 4:
				object.setUserAgentId(retailer_id);
				break;
			case 5:
				object.setUserAgentId(sub_id);
				break;
			case 2:
			case 3:
				object.setUserAgentId(op_id);
				break;
			default:
				break;
			}

			if (smartcardbillpaymentRepository.save(object) != null) {
				subscriberaccountsRepository.updatebill_balance(smartcard, newBalance.doubleValue());
			}

		} catch (Exception e) {
			System.out.println("Exception in insert_bill:" + e.getMessage());
		}
	}

//	public void insert_bill_log(String smartcard, int sub_id, int op_id, double due_amount, double paidamount,
//			String list, String expiry_date, int status, int useragent, String remarks, int retailer_id,
//			String action) {
//		try {
//			SmartcardBillPayment object = new SmartcardBillPayment();
//			double oldbalance = subscriberaccountsRepository.findBySmartcard(smartcard).getBillbalance();
//			double newbalance = 0.00;
//
//			newbalance = (oldbalance + due_amount) - paidamount;
//
//			String packname = packagemasterRepository.packagenameList(list);
//			object.setPackages(packname);
//			object.setStatus(status);
//			object.setSmartcard(smartcard);
//			object.setOperatorId(op_id);
//			object.setSubId(sub_id);
//			object.setOldBalance(BigDecimal.valueOf(oldbalance));
//			object.setDueAmount(BigDecimal.valueOf(due_amount));
//			object.setPaidAmount(BigDecimal.valueOf(paidamount));
//			object.setNewBalance(BigDecimal.valueOf(newbalance));
//			object.setExpiryDate(expiry_date);
//			object.setUseragent(String.valueOf(useragent));
//			object.setRemarks(remarks);
//			String old_expiry_date = "";
//			if (action.contains("RECHARGE ACTIVE")) {
//				old_expiry_date = smartcardbillpaymentRepository.getoldexpirydatebysmartcard(smartcard);
//				object.setDueDate(old_expiry_date);
//			} else {
//				old_expiry_date = Dateformat.getCurrentDatetime();
//				object.setDueDate(old_expiry_date);
//			}
//
//			switch (useragent) {
//			case 4:
//				object.setUserAgentId(retailer_id);
//				break;
//			case 5:
//				object.setUserAgentId(sub_id);
//				break;
//			case 2:
//			case 3:
//				object.setUserAgentId(op_id);
//				break;
//			default:
//				break;
//			}
//
//			if (smartcardbillpaymentRepository.save(object) != null) {
//				subscriberaccountsRepository.updatebill_balance(smartcard, newbalance);
//			}
//			
//
//		} catch (Exception e) {
//			System.out.println("Exception in insert_bill :" + e.getMessage());
//		}
//	}

	public String getAvailableProductByTypeOperatorid(int type, int operatorid) {
		String productlist = "";
		try {
			System.out.println("type:***" + type + "operatoid:" + operatorid);
			if (operatorid == 0) {
				switch (type) {
				case 1:
					productlist = packagesRepository.getPackageIds();
					break;
				case 2:
					productlist = addonpackRepository.getAddonPackageIds();
					System.out.println("productlist****:" + productlist);
					break;
				case 3:
					productlist = channelRepository.getChannelIds();
					break;
				default:
					break;
				}

			} else {
				switch (type) {
				case 1:
					productlist = packagesRepository.getPackageIdByOperatorid("%" + operatorid + "%");
					break;
				case 2:
					productlist = addonpackRepository.getAddonPackageIdOpertorid("%" + operatorid + "%");
					break;
				case 3:
					System.out.println("type:***" + type);
					productlist = channelRepository.getChannelIdByOperatorid("%" + operatorid + "%");
					System.out.println("productlistcommon:***" + productlist);
					break;
				default:
					break;
				}

			}
			productlist = productlist.endsWith(",") ? productlist.substring(0, productlist.length() - 1) : productlist;
			productlist = productlist == null || productlist.isEmpty() || productlist.contains("NULL") ? "0"
					: productlist;

		} catch (Exception e) {
			System.out.println("Exception in get Available product by type:" + e.getMessage());
		}
		return productlist;

	}

	public List<ChannelDTO> getNotInChannelListBySubscriber(int opid, int castype, String smartcard) {
		List<ChannelDTO> alacartelist = new ArrayList<>();
		try {
			String channellist = getAuthorizedChannelListBySubscriber(smartcard);
			channellist = channellist == null ? "0" : channellist;
			System.out.println("alacarte channellist**********:" + channellist + "opid:" + opid + "castype:" + castype);
			String productid = getAvailableProductByTypeOperatorid(pt.channeltype, opid);
			System.out.println("alacarte productid*********:" + productid);
			alacartelist = channelRepository.getNotInSubscribedChannelListBySubscribernew(castype, productid,
					channellist);
			System.out.println("alacarte size*********:" + alacartelist.size());

		} catch (Exception e) {
			System.out.println("Exception in getNoinchannellistbysubscriber:" + e.getMessage());
		}
		return alacartelist;
	}

	public double getDueAmount(String smartcard) {
		double result = 0.0;
		try {
			result = smartcardallocationRepository.getDueAmount(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in get due amount:" + e.getMessage());
		}
		return result;
	}

	public Boolean checkSubscriberBalanceforUpdation(int subid, double customeramount) {
		boolean result = false;
		try {
			Integer res = subscriberaccountsRepository.CheckSubscriberBalanceforUpdation(subid, customeramount);
			if (res != null && res > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class check subscriber balance for updation:" + e.getMessage());
		}
		System.out.println("result:" + result);
		return result;
	}

	public boolean checkIsOnlineOperator(int operatorid) {
		boolean result = false;
		try {
			Integer res = operatorRepository.checkIsOnlineOperator(operatorid);
			if (res != null && res > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class for check is online operator" + e.getMessage());

		}
		return result;
	}

	public List<PackageMasterDTO> getAllActivePackageInfoBySmartcardCastype(String smartcard, int castype) {
		List<PackageMasterDTO> list = new ArrayList<>();
		try {
			list = packagemasterRepository.getCardActiveProductIdListOldRecord(smartcard, castype);
			if (!list.isEmpty()) {

				for (PackageMasterDTO pm : list) {
					String exp_date = Dateformat.ymdhmss(pm.getExpirydate());
					String cur_date = Dateformat.getcurrentdates();
					int no_of_days = getdifferdays(exp_date, Dateformat.get_slab_date());
					int valid_days = getdifferdays(exp_date, cur_date);
					PackageMasterDTO pmt = new PackageMasterDTO();

					if (no_of_days > 0) {

						pmt.setSlapdate(Dateformat.get_slab_date());

						double rf_amount = getRfAmount(pm.getType(), no_of_days, pm.getPackageid(), castype);

						pmt.setRefundproductrate(Double.parseDouble(df2.format(rf_amount)));

					} else {
						pmt.setSlapdate(exp_date);

					}

					if (valid_days > 0) {
						pmt.setValiddate(String.valueOf(valid_days));

					} else {
						pmt.setValiddate("N/A");

					}
					pmt.setNoofdays(no_of_days);
					if (is_not_expired(exp_date)) {
						pmt.setExpirystatus("Not Expired");

					} else {
						pmt.setExpirystatus("Expired");

					}
					pmt.setCastype(castype);
					list.add(pmt);
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in common class get all active package details:" + e.getMessage());

		}
		return list;
	}

	private double getRfAmount(int type, int no_of_days, int packageid, int castype) {
		double amount = 0.00;
		try {
			amount = type == pt.abvastype ? amount_calculationbytype(no_of_days, packageid, castype, pt.channeltype)
					: amount_calculation(no_of_days, packageid);

		} catch (Exception e) {
			System.out.println("Exception in common class get rf amount:" + e.getMessage());
		}
		return amount;
	}

	public List<PackageInformation> getRemoveProductDetails(String smartcard, int userAgent, int opid, int castype) {
		List<PackageInformation> removeproductlist = new ArrayList<>();
		try {

			String productlist = GetCardCurrentChannellistExceptBase(smartcard, userAgent);
			System.out.println("productlist***:" + productlist);
			int days = getRemainingCardDays(smartcard);

			if (!productlist.equals("0")) {

				if (checkIsFullRefund(opid)) {
					days++;
				}
				System.out.println("days:" + days);
				System.out.println("productlist:" + productlist);
				removeproductlist = packagemasterRepository.RemoveProdIdList(smartcard, days, productlist);
				System.out.println("removeproductlist***:" + removeproductlist.size());
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getremoveproductdetails:" + e.getMessage());
		}
		return removeproductlist;
	}

	public Long getmaxBulkId() {
		Long id = 0l;
		try {
			id = bulkoperationRepository.getMaxBulkId();

		} catch (Exception e) {
			System.out.println("Exception in get amx bulk id:" + e.getMessage());
		}
		return id;
	}

	public boolean checkAlacarteExpiryStatus(String smartcard, int productid) {
		boolean result = false;
		try {
			Integer res = alacarteRepository.checkAlacarteExpiryStatus(smartcard, productid);
			if (res != null && res > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in get alacarte expiry status:" + e.getMessage());
		}
		return result;
	}

	public Integer checkAlacarteExpiry(String smartcard, String productid) {
		int result = 0;
		try {
			Integer res = alacarteRepository.checkAlacarteExpiry(smartcard, productid);
			if (res != null && res > 0) {
				result = res;
			}
		} catch (Exception e) {
			System.out.println("Exception in get alacarte expiry status in alacarte:" + e.getMessage());
		}
		return result;
	}

	public Map<String, Integer> getLocalChannellist() {
		// initialize the map
		Map<String, Integer> channellist = new LinkedHashMap<>();
		try {
			// get channellsit list
			int brocasterid = broadcasterRepository.getidbybroadcastername("%" + pt.localchannelname + "%");
			System.out.println("broadcasterid" + brocasterid);
			for (channel o : channelRepository.getLocalChannelList(brocasterid)) {
				String key = o.getChannelname() + "(" + o.getChannelid() + ")";
				channellist.put(key, o.getChannelid());
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		return channellist;
	}

	public Map<String, Integer> getLocalChannelOperatorList() {
		// initialize the map
		Map<String, Integer> operatorlist = new LinkedHashMap<>();
		try {
			// get operatorlist list

			for (Operator o : operatorRepository.getLocalChannelOperatorList()) {
				String key = o.getOperatorname() + "(" + o.getOperatorid() + ")";
				operatorlist.put(key, o.getOperatorid());
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		return operatorlist;
	}

	public String updateExpiryDate(String oldExpiryDate, int daysToAdd) {
		// Define the date format
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

		try {
			// Parse the old expiry date string to LocalDate
			LocalDate oldDate = LocalDate.parse(oldExpiryDate, formatter);

			// Add the specified number of days to the old date
			LocalDate newDate = oldDate.plusDays(daysToAdd);
			System.out.println("newDate:" + newDate + "daysadd:" + daysToAdd);
// Format the new date back to a string and return
			return newDate.format(formatter);
		} catch (DateTimeParseException e) {
			// Handle the exception if the date format is incorrect
			System.err.println("Invalid date format: " + oldExpiryDate);
			return "Error: Invalid date format";
		}
	}

	public boolean insertPaymentChannelRechargeHistory(PackageInformation p, int operatorid, int useragent) {
		boolean result = false;
		try {
			PaymentChannelRechargeHistory ph = new PaymentChannelRechargeHistory(p.getPackageid(),
					Long.valueOf(p.getProducttype()), operatorid, BigDecimal.valueOf(p.getLcocommission()),
					p.getMsoamount(), p.getCustomeramount(), Dateformat.getcurrentdatetime(), p.getExpirydate(),
					p.getUseragent(), p.getDays(), String.valueOf(p.getTax()), p.getRemarks());
			paymentchannelrechargehistoryRepository.save(ph);
			if (ph != null) {
				result = true;
			}

		} catch (Exception e) {
			System.err.println("insert paymentchannel recharge history: " + e.getMessage());
		}
		return result;
	}

	public Map<String, Integer> getSubscription7daysDetails(int days, boolean isreception, String date) {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			for (int i = 0; i <= days; i++) {
				int enddays = i + 1;

				SmartcardPackage sm = isreception
						? smartcardpackageRepository.getSubscribtionBy7DaysReception(i, enddays, date)
						: smartcardpackageRepository.getSubscribtionBy7DaysAll(i, enddays, date);
				responseMap.put(sm.getSmartcard(), sm.getOperatorid());
			}

		} catch (Exception e) {
			System.err.println("Exception in common class 7 days subscription: " + e.getMessage());
		}
		return responseMap;
	}

	public List<String> getPairdSmartcardOrBoxidlist(int type) {
		// initialize the list
		List<String> list = new ArrayList<>();
		try {
			// get smartcard or boxid list based on type

			List<PairHistoryDTO> slist = type == 1 ? pairhistoryRepository.getSmartcardList()
					: pairhistoryRepository.getBoxidList();
			for (PairHistoryDTO o : slist) {
				list.add(o.getIntendid());
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get paird smartcard or boxid list:" + e.getMessage());

		}
		return list;
	}

	public List<SmartcardDTO> getSmartcardListBySubid(int subid, int useragent, Long hybridid) {
		List<SmartcardDTO> list = new ArrayList<>();
		try {
			// new smartcard and active smartcard and deactive smartcard is available so
			// based on status put data
			System.out.println("subid****:" + subid + "smartcard list size:"
					+ subscriberaccountsRepository.getSmartcardListForNewSubBySubId(subid).size());
			List<SmartcardDTO> sublist = subscriberaccountsRepository.getSmartcardListForNewSubBySubId(subid);

			if (!sublist.isEmpty()) {
				for (SmartcardDTO s : sublist) {
					SmartcardDTO sd = new SmartcardDTO();
					System.out.println("smartcard****:" + s.getSmartcard());
					String chipid = smartcardallocationRepository.getChipid(s.getSmartcard());

					SubscriberAccounts sua = subscriberaccountsRepository.getBySmartcard(s.getSmartcard());

					sd.setBoxid(s.getBoxid());
					sd.setSmartcard(s.getSmartcard());
					sd.setSubid(s.getSubid());
					sd.setCasname(s.getCasname());
					sd.setStatus(s.getStatus());
					sd.setIsblockbox(s.isIsblockbox());
					sd.setChipid(chipid);
					if (s.getStatus() == 1) {
						SmartcardPackage sp = smartcardpackageRepository.getBySmartcard(s.getSmartcard());
						String expirydate = "";
						int packageid = 0;
						if (sp != null) {
							expirydate = sp.getExpirydate();
							packageid = sp.getPackageid();
						} else {
							expirydate = Dateformat.getCurrentDatetime();
						}
						String packagename = "";
						PackageMaster pm = packagemasterRepository.getBycas(packageid, s.getCastype());
						if (pm != null) {
							packagename = pm.getProductname();
						} else {
							packagename = "No name";
						}
						sd.setPackagename(packagename);
						sd.setExpirydate(expirydate);
						if (is_not_expired(Dateformat.ymdhmss(expirydate))) {
							sd.setBoxstatus("Not Expired");

						} else {
							sd.setBoxstatus("Expired");
							sd.setCardbalance(0.00);

						}
						sd.setBoxstate(0);

						sd.setSuspendstatus(sua.getSuspendstatus());

						sd.setStatusdisplay("Active");
//
//						Integer totaladdon = packagemasterRepository.getTotalAddon(s.getSmartcard());
//						Integer acount = packagemasterRepository.getNotExpiryAddonCount(s.getSmartcard());
//						Integer dcount = packagemasterRepository.getExpiryAddonCount(s.getSmartcard());
//
//						Integer totalalacarte = packagemasterRepository.getTotalAlacartes(s.getSmartcard());
////					System.out.println("alacartelist size:" + totalalacarte);
//						Integer alAcount = packagemasterRepository.getTotalAlacarteNotExpiry(s.getSmartcard(),
//								s.getCastype());
////					System.out.println("notexpiryalacartecount:" + alAcount);
//						Integer alDcount = packagemasterRepository.getTotalAlacarteExpiry(s.getSmartcard(),
//								s.getCastype());
//						sd.setTotalAddon(totaladdon);
//						sd.setActAddon(acount);
//						sd.setDactAddon(dcount);
//						sd.setTotalAlacarte(totalalacarte);
//						sd.setActAlacarte(alAcount);
//						sd.setDeactAlacarte(alDcount);

						//

//						if (hybridid != 0) {
//							smartcardRecharge smartInfo = getSmartcardInfo(s.getSmartcard(), useragent);
//							if (smartInfo.getNewBase() == null || smartInfo.getNewExpiryDate() == null) {
//								smartInfo.setNewBase(0);
//								smartInfo.setNewExpiryDate(Dateformat.getCurrentDatetime());
//							}
//
//							int base = smartInfo.getNewBase();
//							int days = getRemainingCardDays(s.getSmartcard());
//							System.out.println("days:" + days);
//							String productlist = "0";
//
//							if (base == 0) {
//
//								productlist = GetCardoldChannellist(s.getSmartcard());
//							} else {
//
//								productlist = GetCardCurrentChannellist(s.getSmartcard(), useragent);
//
//							}
//							List<PackageMasterDTO> managepacklist_notexp = getProductSubscriptionDetails(productlist,
//									days);
//
//							List<SmartcardPackage> cancel_product = new ArrayList<>();
//
//							boolean expired = !is_not_expired(smartInfo.getNewExpiryDate());
//
//							cancel_product = !expired ? cancel_product : new ArrayList<>();
//							sd.setManagepacklist(managepacklist_notexp);
//						}

					}

					else if (s.getStatus() == 2 && !s.isIsblockbox()) {
						SmartcardPackage sp = smartcardpackageRepository.getBySmartcard(s.getSmartcard());
						String expirydate = "";
						int packageid = 0;
						if (sp != null) {
							expirydate = sp.getExpirydate();
							packageid = sp.getPackageid();
						} else {
							expirydate = Dateformat.getCurrentDatetime();
						}
						String packagename = "";
						PackageMaster pm = packagemasterRepository.getBycas(packageid, s.getCastype());
						if (pm != null) {
							packagename = pm.getProductname();
						} else {
							packagename = "No name";
						}
						sd.setPackagename(packagename);
						sd.setExpirydate(expirydate);
						if (is_not_expired(Dateformat.ymdhmss(expirydate))) {
							sd.setBoxstatus("Not Expired");

						} else {
							sd.setBoxstatus("Expired");
							sd.setCardbalance(0.00);
						}
//						Integer totaladdon = packagemasterRepository.getTotalAddon(s.getSmartcard());
//						Integer acount = packagemasterRepository.getNotExpiryAddonCount(s.getSmartcard());
//						Integer dcount = packagemasterRepository.getExpiryAddonCount(s.getSmartcard());
//
//						Integer totalalacarte = packagemasterRepository.getTotalAlacartes(s.getSmartcard());
////					System.out.println("alacartelist size:" + totalalacarte);
//						Integer alAcount = packagemasterRepository.getTotalAlacarteNotExpiry(s.getSmartcard(),
//								s.getCastype());
////					System.out.println("notexpiryalacartecount:" + alAcount);
//						Integer alDcount = packagemasterRepository.getTotalAlacarteExpiry(s.getSmartcard(),
//								s.getCastype());
//						sd.setTotalAddon(totaladdon);
//						sd.setActAddon(acount);
//						sd.setDactAddon(dcount);
//						sd.setTotalAlacarte(totalalacarte);
//						sd.setActAlacarte(alAcount);
//						sd.setDeactAlacarte(alDcount);
						sd.setStatusdisplay("Deactive");
						sd.setSuspendstatus(false);
						//

//						if (hybridid != 0) {
//							smartcardRecharge smartInfo = getSmartcardInfo(s.getSmartcard(), useragent);
//							if (smartInfo.getNewBase() == null || smartInfo.getNewExpiryDate() == null) {
//								smartInfo.setNewBase(0);
//								smartInfo.setNewExpiryDate(Dateformat.getCurrentDatetime());
//							}
//
//							int base = smartInfo.getNewBase();
//							int days = getRemainingCardDays(s.getSmartcard());
//							System.out.println("days:" + days);
//							String productlist = "0";
//
//							if (base == 0) {
//
//								productlist = GetCardoldChannellist(s.getSmartcard());
//							} else {
//
//								productlist = GetCardCurrentChannellist(s.getSmartcard(), useragent);
//
//							}
//							List<PackageMasterDTO> managepacklist_notexp = getProductSubscriptionDetails(productlist,
//									days);
//
//							List<SmartcardPackage> cancel_product = new ArrayList<>();
//
//							boolean expired = !is_not_expired(smartInfo.getNewExpiryDate());
//
//							cancel_product = !expired ? cancel_product : new ArrayList<>();
//							sd.setManagepacklist(managepacklist_notexp);
//						}

					}

					else if (s.getStatus() == 2 && s.isIsblockbox()) {
						sd.setCardbalance(0.00);
						sd.setPackagename("N/A");
						sd.setExpirydate("Blocked");
//	                    sd.setPackrate(0.0);
//	                    sd.setCreateddate("N/A");
						sd.setStatusdisplay("Blocked");
						sd.setSuspendstatus(false);

					} else if (s.getStatus() == 0) {
						sd.setPackagename("N/A");
						sd.setExpirydate("N/A");
						sd.setCardbalance(0.00);
//	                    sd.setPackrate(0.0);
//	                    sd.setCreateddate("N/A");
						sd.setStatusdisplay("New");
						sd.setBoxstatus("New");
						sd.setBoxstate(0);
						sd.setSuspendstatus(false);

					}

					list.add(sd);

				}
			} else {
				SmartcardDTO sd = new SmartcardDTO();
				sd.setBoxid("");
				sd.setSmartcard("");
				sd.setSubid(0);
				sd.setCasname("");
				sd.setStatus(0);
				sd.setIsblockbox(false);
				sd.setChipid("0");
				sd.setPackagename("");
				sd.setExpirydate("");
				sd.setBoxstatus("New");
				sd.setCardbalance(0.00);
				sd.setBoxstate(0);
				sd.setStatusdisplay("New_Sub");
				sd.setTotalAddon(0);
				sd.setActAddon(0);
				sd.setDactAddon(0);
				sd.setTotalAlacarte(0);
				sd.setActAlacarte(0);
				sd.setDeactAlacarte(0);
				sd.setSuspendstatus(false);
				list.add(sd);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get  smartcard  list:" + e.getMessage());
		}
		return list;
	}

	public Integer getMaxInvoice() {
		Integer res = 0;
		try {
			Integer maxinvoice = operatorinvoiceRepository.checkInvoiceDate();
			res = maxinvoice == null ? 0 : maxinvoice;
		} catch (Exception e) {
			System.out.println("Exception in common class get  maxinvoice:" + e.getMessage());
		}
		return res;
	}

	public String generateOperatorInvoiceByMonthAndYear(int month, int year) {
		String result = "";
		try {
			Integer maxinvoice = getMaxInvoice();
			System.out.println("maxinvoice:" + maxinvoice);
			long count = 0l;

			if (month <= is.thirdmonth) {
				if (month == is.firstmonth) {
					count = operatorinvoiceRepository.getMaxBillNo();
				} else {
					count = operatorinvoiceRepository.getMaxBillByMonth(month);
				}

			} else {
				count = operatorinvoiceRepository.getMaxBillByYear(year);
			}

			count = count > 0 ? (maxinvoice == 0 ? count : count + is.countTwenty) : 0;
			System.out.println("count:***" + count);

			String todate = Dateformat.GetDateUsingMonthNumberByEndDate(year, month);
			String fromdate = Dateformat.GetDateUsingMonthNumberByStartingDate1(year, month);

			System.out.println("fromdate:" + fromdate + "todate:" + todate + "count:" + count);
			if (count > Integer.MAX_VALUE || count < Integer.MIN_VALUE) {
				throw new IllegalArgumentException("Long value is out of int range");
			}
			int i = (int) count + 1;
			for (OperatornameDTO op : operatorRepository.findByIsactive(is.issactivetrue)) {
				Integer check = operatorinvoiceRepository.checkReportByOperatorIdMonthAndYear(op.getOperatorid(), month,
						year);
				boolean ischeck = check != null && check > 0 ? is.false_isactive : is.true_isactive;
				System.out.println("ischeck:" + ischeck + "check:" + check);
				if (ischeck) {
					double ftaBase = getFtaBaseamount(fromdate, todate, pt.addontype, op.getOperatorid(),
							is.true_isactive);
					double msoNet = getFtaBaseamount(fromdate, todate, pt.addontype, op.getOperatorid(),
							is.false_isactive);

					double addonMsoNet = getFtaBaseamount(fromdate, todate, pt.channeltype, op.getOperatorid(),
							is.false_isactive);

					double alacarteMsoNet = getFtaBaseamount(fromdate, todate, pt.channellist, op.getOperatorid(),
							is.false_isactive);
					System.out.println("operatorid:" + op.getOperatorid() + " BASE   :"
							+ Double.valueOf(df2.format(msoNet)) + " ADDON  :" + Double.valueOf(df2.format(addonMsoNet))
							+ "  ALACARTE :" + Double.valueOf(df2.format(alacarteMsoNet)) + "  Invoice no :" + i);

					if (ftaBase > 0 || msoNet > 0 || addonMsoNet > 0 || alacarteMsoNet > 0) {

						OperatorInvoice oi = new OperatorInvoice(op.getOperatorid(), todate, (long) i++,
								BigDecimal.valueOf(ftaBase), BigDecimal.valueOf(msoNet),
								BigDecimal.valueOf(addonMsoNet), BigDecimal.valueOf(alacarteMsoNet), is.gst,
								Dateformat.getcurrentdatetime());
						operatorinvoiceRepository.save(oi);
					}

				}

			}

			result = "Invoice Generated Successfully";
		} catch (Exception e) {
			System.out.println("Exception in common class get  operator invoice  list:" + e.getMessage());
			result = e.getMessage();
		}
		return result;
	}

	public double getFtaBaseamount(String fromdate, String todate, int type, int operatorid, boolean isfta) {
		double ftabase = 0.00;
		try {
			if (type == pt.addontype && isfta) {
				ftabase = rechargelogRepository.getAllFtaBaseAmountByOperatorFromdateTodateIsFtaAndType(operatorid,
						fromdate, todate, isfta, type);
			} else {
				ftabase = rechargelogRepository.getFtaBaseAmountByOperatorFromdateTodateAndType(operatorid, fromdate,
						todate, type);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get  ftabaseamount:" + e.getMessage());
		}
		return ftabase;
	}

	public List<RetailerMaster> getAllRetailerMasterByOperatorId(int operatorid) {
		List<RetailerMaster> list = new ArrayList<>();
		try {
			list = retailermasterRepository.getAllRetailerByOperatorId(operatorid);
			for (RetailerMaster r : list) {
				Integer iswalletcount = retailermasterRepository.CheckWalletBalance(r.getRetailerId());
				boolean iswallet = iswalletcount != null && iswalletcount > 0 ? is.true_isactive : is.false_isactive;
//				String s = retailermasterRepository.getAreaidByRetailerId(r.getRetailerId());
//				if (s != null) {
//					if (s.contains("-1")) {
//
//						s = areamstRepository.getAreaIdByOperatorId(r.getOperatorId());
//					}
//				}
//				s = s != null ? s : "0";
//				s = s.endsWith(",") ? s.substring(0, s.length() - 1) : s;

				String areaid = getOnlyAreaIdByopidAndRetailerId(r.getRetailerId());

				List<Integer> arealist = Arrays.stream(areaid.split(",")).map(String::trim) // removes spaces
						.filter(s -> !s.isEmpty()) // avoid empty strings
						.map(Integer::parseInt) // convert to integer
						.collect(Collectors.toList());

//				List<Integer> arealist = Arrays.stream(areaid.split(",")).map(Integer::parseInt)
//						.collect(Collectors.toList());
//				int activecount = smartcardpackageRepository.getCountActiveCountByAreaId(areaid);

				int activesubscriptioncount = subscribermstRepository.getSublcoActiveSubscriptionCount(arealist);
				int deactivesubscriptioncount = subscribermstRepository.getSublcoDeactiveSubscriptionCount(arealist);
//				int activecounts = smartcardallocationRepository.getSublcoActiveOrDeactiveCount(arealist, operatorid,
//						is.msoid);// 1 for active
//				int deactivecount = smartcardallocationRepository.getSublcoActiveOrDeactiveCount(arealist, operatorid,
//						pt.addontype);// 2 for deactive

//				int newcount = smartcardallocationRepository.getSublcoNewCount(arealist, operatorid);

				int newcount = smartcardallocationRepository.getSublcoNewSmartcard(arealist, operatorid);

				r.setActivecount(activesubscriptioncount);
				r.setIswallet(iswallet);
				r.setDeactivecount(deactivesubscriptioncount);
				r.setNewcount(newcount);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get  retailermaster by operatorid:" + e.getMessage());
		}
		return list;
	}

	public List<AreaMstDTO> getNotAvailableAreaListByOperatorIdArealist(int operatorid, String arealist) {
		List<AreaMstDTO> list = new ArrayList<>();
		try {
			if (arealist == null || arealist.equals("NULL")) {

				list = areamstRepository.getAreaListbyOperatorId(operatorid);
			} else {
				list = areamstRepository.getAreaListbyOperatorIdArealistNot(operatorid, arealist);
			}

		} catch (Exception e) {
			System.out
					.println("Exception in common class get  getarealist by operatorid and arealist:" + e.getMessage());
		}
		return list;
	}

	public List<PermissionMaster> getNotAvailablePermissionMasterByRetailerIdPermissionList(String permissionlist) {
		List<PermissionMaster> list = new ArrayList<>();
		try {
			if (permissionlist == null || permissionlist.equals("NULL")) {
				list = permissionmasterRepository.getAllPermissionMasters();
			} else {
				list = permissionmasterRepository.getNotAvailablePermissionMasterByPermissionList(permissionlist);

			}

		} catch (Exception e) {
			System.out
					.println("Exception in common class getavailable permissionmaster by retailerid:" + e.getMessage());
		}
		return list;
	}

	public Map<String, Integer> getDistributorlistNotinOpid(int id) {
		Map<String, Integer> operatorlist = new HashMap<>();
		try {
			System.out.println("id: " + id);
			String oplist = operatorRepository.getLcoList().replaceAll("\\s+", ""); // Clean up

//			List<Integer> intList = Arrays.stream(oplist.split(",")).map(Integer::parseInt)
//					.collect(Collectors.toList());
//
////			operatorRepositoryCustom.getDistributorListNotIndOpList(intList);
//			// Convert to string with commas
//			String resultString = intList.stream().map(String::valueOf).collect(Collectors.joining(", "));
//
//			System.out.println("Processed oplist: " + resultString);
//			resultString = resultString.replaceAll("\\s+", "").replaceAll(",$", "");
			System.out.println("Final resultString: " + oplist);

			// Get operator list based on id
			List<Operator> list = (id == 0) ? operatorRepository.getDistributorListNotIndOpList(oplist)
					: operatorRepository.getDistributorListNotIndOperatorid(oplist, id);

//			List<Operator> list=(id==0)?operatorRepositoryCustom.getDistributorListNotIndOpList(intList):operatorRepositoryCustom.getDistributorListNotIndOpList(intList);

			System.out.println("List size: " + list.size());
			for (Operator o : list) {
				System.out.println("Operator name: " + o.getOperatorname() + ", ID: " + o.getOperatorid());
				String key = o.getOperatorname() + "(" + o.getOperatorid() + ")";
				operatorlist.put(key, o.getOperatorid());
			}

		} catch (Exception e) {

			System.out.println("Exception in getting notdistributorlist" + e.getMessage());
			e.printStackTrace();
		}
		return operatorlist;
	}

	public List<Operator> getAllDistributorlistNotinOpid(int id) {
		List<Operator> list = new ArrayList<>();
		try {
			System.out.println("id: " + id);
			String oplist = operatorRepository.getLcoList().replaceAll("\\s+", ""); // Clean up

			System.out.println("Final resultString: " + oplist);

			// Get operator list based on id
			list = (id == 0) ? operatorRepository.getDistributorListNotIndOpList(oplist)
					: operatorRepository.getDistributorListNotIndOperatorid(oplist, id);

		} catch (Exception e) {

			System.out.println("Exception in getting notdistributorlist" + e.getMessage());
			e.printStackTrace();
		}
		return list;
	}

	public List<Operator> getAvailableDistributorlistById(int id) {
		List<Operator> list = new ArrayList<>();
		try {
			System.out.println("id:" + id);
			String oplist = operatorRepository.getLcoListByOperatorid(id).replaceAll("\\s+", "");
			oplist = oplist.endsWith(",") ? oplist.substring(1, oplist.length()) : oplist;
			System.out.println("availableoplist:" + oplist);
			list = operatorRepository.getAvailableDistributorListByOplist(oplist);
			System.out.println("listsize:" + list.size());
		} catch (Exception e) {
			System.out.println("Exception in getavailabledistributorlist:" + e.getMessage());
		}
		return list;
	}

	public boolean changeDistributorMembership(List<OperatorDTO> op_list, int lcogroupid) {
		boolean status = is.false_isactive;
		try {
			System.out.println("lcogroupid:" + lcogroupid);
			for (OperatorDTO o : op_list) {
				if (operatorRepository.updateLcogroupId(o.getOperatorid(), lcogroupid) > 0) {
					String oplist = operatorRepository.getLcoListByOperatorid(o.getOperatorid());
					oplist = oplist + "," + o.getOperatorid();

					System.out.println("oplist:" + oplist);
					if (operatorRepository.UpdateLcoGroupIdByOplistAndLcogroupId(lcogroupid, oplist) > 0) {

//						List<Integer> oplistint = Arrays.stream(oplist.split(",")).map(Integer::parseInt)
//								.collect(Collectors.toList());

						List<Integer> oplistint = Arrays.stream(oplist.split(",")).map(String::trim)
								.map(Integer::valueOf).filter(v -> v != 0).collect(Collectors.toList());

						System.out.println("oplistint:" + oplistint);
						if (!oplistint.isEmpty()) {

							for (Integer num : oplistint) {

								System.out.println("operatorid:" + num);
								List<Map<String, Object>> discountlist = discountmstRepository
										.getAllDiscountListByOpid(num);

								if (!discountlist.isEmpty()) {

									for (Map<String, Object> m : discountlist) {
										DiscountMst d = discountmstRepository
												.getDiscountById(Integer.parseInt(m.get("id").toString()));
										Packages pk = packagesRepository
												.getById(Integer.parseInt(m.get("package_id").toString()));
										PackageMaster pm = packagemasterRepository
												.getbyReferenceCasAndType(pk.getOrderid(), pt.rcastype, pt.basetype);
										double customeramount = pm != null ? pm.getCustomeramount().doubleValue() : 0;
										System.out.println("customeramount:" + customeramount);
										double msoamount = pm != null ? pm.getMsoamount().doubleValue() : 0;
										System.out.println("msoamount:" + msoamount);
										LcoCommissionMaster lm = lcocommissionmasRepository
												.getLcoCommissionByProductIdProductTypeGroupIdIsDis(pm.getReferenceid(),
														pt.basetype, lcogroupid, is.true_isactive);// isdistributor
										double commission = Double.parseDouble(m.get("commission").toString());
										double dislcocommission = 0;

										boolean isdistributor = operatorRepository.checkIsDistributor(num) > 0;
										if (isdistributor) {

											boolean isDistributorUnderLco = operatorRepository
													.checkIsDistributorUnderLco(num) > 0;
											if (isDistributorUnderLco) {
												int distributorId = operatorRepository.getDistributorId(num);
												boolean isChecked = distributorcommissionRepository.checkIsUsed(num,
														distributorId, d.getPackageId()) > 0;

												if (isChecked) {
													dislcocommission = distributorcommissionRepository
															.getDistributorCommission(num, distributorId,
																	d.getPackageId());
												}
											}
										}
										double commissionvalue = lm != null ? lm.getCommissionvalue() : 0;
										System.out.println("commissionvalue:" + commissionvalue);
										double finalmsoamount = msoamount + commissionvalue + dislcocommission;
										System.out
												.println("fianlsmoamount:" + finalmsoamount + "comission" + commission);
										double discount = customeramount - (finalmsoamount + commission);
										System.out.println("discount:" + discount);
										d.setDiscountValue(discount);
										d.setUpdatedDate(Dateformat.getcurrentdatetime());
										discountmstRepository.save(d);

									}

								}
//						if (discountmstRepository.ResetDiscount(o.getOperatorid()) > 0) {
//							System.out.println("operatorid:**" + o.getOperatorid());
//
//						}
							}
						}
					}
				}

			}
			status = is.true_isactive;
		} catch (Exception e) {
			System.out.println("Exception in change distributor group:" + e.getMessage());
		}
		System.out.println("status:" + status);
		return status;
	}

	public int getOpertorIdBySmartcard(String smartcard) {
		int opid = 0;
		try {
			Integer operatorid = smartcardallocationRepository.getOperatorIdBySmartcard(smartcard);
			if (operatorid != null) {
				opid = operatorid;
			}

		} catch (Exception e) {
			System.out.println("Exception in get operatorid in smartcard allocation:" + e.getMessage());
		}
		return opid;
	}

	public boolean checkIsDistributor(int opid) {
		boolean result = false;
		try {
			result = operatorRepository.checkIsDistributor(opid) > 0;

		} catch (Exception e) {
			System.out.println("Exception in common class check isdistributor:" + e.getMessage());
		}
		return result;
	}

	public List<PackageModificationDTO> getPackageModificationByFormdateTodate(String fromdate, String todate) {
		List<PackageModificationDTO> list = new ArrayList<>();
		try {
			list = packageupdatehistoryRepository.getPackageModificationByFromdateTodate(fromdate, todate);
			if (list.size() > 0) {
				for (PackageModificationDTO p : list) {

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class get package modification report:" + e.getMessage());
		}
		return list;
	}

	public int getPackageId(int packageid) {
		int pack = 0;
		try {
			if (packageid != 0) {
				Integer packid = packagemasterRepository.findById(packageid).getReferenceid();
				pack = packid;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class getPackageId:" + e.getMessage());
			return pack;
		}
		System.out.println("packageid" + packageid + "pack****" + pack);
		return pack;
	}

	public double getLcocommission(int packageid) {
		double lcocommission = 0.00;
		try {
			if (packageid != 0) {
				double commission = packagemasterRepository.findById(packageid).getLcocommission();
				lcocommission = commission;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class getLcocommission:" + e.getMessage());
			return lcocommission;
		}
		System.out.println("packageid" + packageid + "getLcocommission****" + lcocommission);
		return lcocommission;
	}

	public List<PackageModificationDTO> getPackageModificationReportByFromdateTodateCastype(String fromdate,
			String todate, int castype, int type) {
		List<PackageModificationDTO> list = new ArrayList<>();
		try {
			list = type == pt.basetype
					? packageupdatehistoryRepository.getPackageModificationByFromdateTodate(fromdate, todate)
					: addonpackageupdatehistoryRepository.getAddonPackageModificationByFromdateTodate(fromdate, todate);
			for (PackageModificationDTO p : list) {

//				String id=casmasterRepository.getIdWithoutRcas();

				if (type == 1) {
					Integer casproduct = packagemasterRepository
							.getCasproductidByOrderidAndcastypeAndType(p.getOrderid(), castype, type);
					int casproductid = casproduct == null ? 0 : casproduct;
					System.out.println("casproductid" + casproductid);
					Integer rcasproduct = packagemasterRepository
							.getCasproductidByOrderidAndcastypeAndType(p.getOrderid(), pt.rcastype, type);
					int rcasproductid = rcasproduct == null ? 0 : rcasproduct;
					System.out.println("rcasproductid" + rcasproductid);
					p.setCasproductid(casproductid);
					p.setRcasproductid(rcasproductid);
				} else {
					Integer casproduct = packagemasterRepository
							.getCasproductidByOrderidAndcastypeAndAddonType(p.getOrderid(), castype, type);
					int casproductid = casproduct == null ? 0 : casproduct;
					System.out.println("casproductid" + casproductid);
					Integer rcasproductid = packagemasterRepository
							.getCasproductidByOrderidAndcastypeAndAddonType(p.getOrderid(), pt.rcastype, type);
					rcasproductid = rcasproductid == null ? 0 : rcasproductid;
					System.out.println("rcasproductid" + rcasproductid);
					p.setCasproductid(casproductid);
					p.setRcasproductid(rcasproductid);
				}

			}

		} catch (Exception e) {
			System.out.println(
					"Exception in common class getPackageModificationReportByFromdateTodateCastype:" + e.getMessage());
		}
		return list;
	}

	public List<ComboPackageModificationDTO> getComboModificationPdfReport() {
		List<ComboPackageModificationDTO> list = new ArrayList<>();
		try {
			list = combopackageupdatehistoryRepository.getComboModifcationReport();

		} catch (Exception e) {
			System.out.println("Exception in common class getcombomodificationreport:" + e.getMessage());

		}
		return list;

	}

	public Map<String, Object> getComboModificationXlsReport() {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			List<ComboPackageModificationDTO> list = combopackageupdatehistoryRepository.getComboModifcationReport();
			List<AddonPackageDTO> addonlist = new ArrayList<>();
			List<ChannelComboDTO> channellist = new ArrayList<>();
			for (ComboPackageModificationDTO c : list) {
				addonlist = combopackageupdatehistoryRepository.getAddonpackageByPackageidProductype(c.getPackageid(),
						c.getProducttype());
				channellist = combopackageupdatehistoryRepository.getChannelsByPackageidProducttype(c.getPackageid(),
						c.getProducttype());

			}
			responsemap.put("combomodificationlist", list);
			responsemap.put("addonlist", addonlist);
			responsemap.put("channellist", channellist);

		} catch (Exception e) {
			System.out.println("Exception in common class getcombomodificationreport:" + e.getMessage());

		}
		return responsemap;

	}

	public String getEnddatebyType(int datetype, int month, int year) {
		String todate = "";
		try {
			String edate = Dateformat.GetDateUsingMonthNumberByEndDate(year, month);
			System.out.println("edate:" + edate);
			switch (datetype) {
			case 1:
				todate = edate.substring(0, edate.length() - 2) + is.seventhday;
				break;
			case 2:
				todate = edate.substring(0, edate.length() - 2) + is.fourteenthday;
				break;
			case 3:
				todate = edate.substring(0, edate.length() - 2) + is.twentyonethday;
				break;
			case 4:
				todate = edate.substring(0, edate.length() - 2) + is.twentyeighthday;
				break;
			default:
				break;
			}
			todate = todate + is.endtime;
			System.out.println("todate***" + todate);
		} catch (Exception e) {
			System.out.println("Exception in common class getendatebytype:" + e.getMessage());
		}
		return todate;
	}

	public List<SubscriberPackHistoryDTO> getProductwiseSubscriberReport(int producttype, String fromdate,
			String todate) {
		List<SubscriberPackHistoryDTO> list = new ArrayList<>();
		try {
			switch (producttype) {
			case 1:
				list = subscriberpackagehistoryRepository.getSubscriberPackHistoryByFromDateTodate(fromdate, todate);
				break;
			case 2:
				list = subscriberpackagehistoryRepository.getSubscriberAddonPackHistoryByFromDateTodate(fromdate,
						todate);
				break;
			case 3:
				list = subscriberpackagehistoryRepository.getSubscriberAlacarteHistoryByFromDateTodate(fromdate,
						todate);
				break;
			case 4:
				System.out.println("case 4**************");
				list = subscriberpackagehistoryRepository.getSubscriberAllPackHistoryByFromDateTodate(fromdate, todate);
				break;

			default:
				break;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getProductwiseSubscriberreport:" + e.getMessage());
		}
		System.out.println("list size:" + list.size());
		return list;
	}
	public Fingerprint getLastFingerprint() {
		Fingerprint fp = new Fingerprint();
		try {
			fp = fingerprintRepository.getLastId();

			if (fp.getIntendto().contains("cardonly") || fp.getIntendto().contains("subscriber")) {
				fp.setIntendto("2");
			} else if (fp.getIntendto().contains("lco")) {
				fp.setIntendto("3");

			} else {
				fp.setIntendto("1");
			}
//			String sd = fp.getStartdate();
//			String ed = fp.getEnddate();
//			sd = sd.substring(0, sd.length() - 2);
//			ed = ed.substring(0, ed.length() - 2);
//			fp.setStartdate(sd);
//			fp.setEnddate(ed);
		} catch (Exception e) {
			System.out.println("Exception in common class getlastfingerprint:" + e.getMessage());
		}
		return fp;
	}

	public String getIcasColor_disply(String color) {
		String color_disply = "";

		if (color.contains("FF00000")) {
			color_disply = "Red";
		} else if (color.contains("0080000")) {
			color_disply = "Green";
		} else if (color.contains("0000FF")) {
			color_disply = "Blue";
		} else if (color.contains("FFFF00")) {
			color_disply = "Yellow";
		} else if (color.contains("EE66E9")) {
			color_disply = "Pink";
		} else if (color.contains("000000")) {
			color_disply = "Black";
		} else if (color.contains("FFFFFF")) {
			color_disply = "White";
		} else if (color.contains("8080000")) {
			color_disply = "Olive";
		} else if (color.contains("FF8000")) {
			color_disply = "Orange";
		} else if (color.contains("804000")) {
			color_disply = "Brown";
		} else {
			color_disply = "No Color";
		}

		return color_disply;
	}
	
	public String getIPTVColor_disply(String color) {
		String color_disply = "";

		if (color.contains("#FF00000")) {
			color_disply = "Red";
		} else if (color.contains("#0080000")) {
			color_disply = "Green";
		} else if (color.contains("#0000FF")) {
			color_disply = "Blue";
		} else if (color.contains("#FFFF00")) {
			color_disply = "Yellow";
		} else if (color.contains("#EE66E9")) {
			color_disply = "Pink";
		} else if (color.contains("#000000")) {
			color_disply = "Black";
		} else if (color.contains("#FFFFFF")) {
			color_disply = "White";
		} else if (color.contains("#8080000")) {
			color_disply = "Olive";
		} else if (color.contains("#FF8000")) {
			color_disply = "Orange";
		} else if (color.contains("#804000")) {
			color_disply = "Brown";
		} else {
			color_disply = "No Color";
		}

		return color_disply;
	}

	public String getColor_disply(String color) {
		String color_disply = "";
		if (color.contains("255,0,0")) {
			color_disply = "Red";
		} else if (color.contains("0,128,0")) {
			color_disply = "Green";
		} else if (color.contains("0,0,255")) {
			color_disply = "Blue";
		} else if (color.contains("255,255,0")) {
			color_disply = "Yellow";
		} else if (color.contains("255,105,180")) {
			color_disply = "Pink";
		} else if (color.contains("0,0,0")) {
			color_disply = "Black";
		} else if (color.contains("255,255,255")) {
			color_disply = "White";
		} else {
			color_disply = "No Color";
		}

		return color_disply;
	}

	public String getRgbColorvalue(int color) {
		String color_display = "";
		switch (color) {
		case 1:// red
			color_display = "255,0,0";
			break;
		case 2:// green
			color_display = "0,128,0";
			break;
		case 3:// blue
			color_display = "0,0,255";
			break;
		case 4:// yellow
			color_display = "255,255,0";
			break;
		case 5:// pink
			color_display = "255,105,180";
			break;
		case 6:// block
			color_display = "0,0,0";
			break;
		case 7:// white
			color_display = "255,255,255";
			break;
		default:
			break;

		}

		return color_display;
	}

	public String getHexDecimalColorvalue(int color) {
		String color_display = "";
		switch (color) {
		case 1:// red
			color_display = "FF0000";
			break;
		case 2:// green
			color_display = "008000";
			break;
		case 3:// blue
			color_display = "0000FF";
			break;
		case 4:// yellow
			color_display = "FFFF00";
			break;
		case 5:// pink
			color_display = "#EE66E9";
			break;
		case 6:// block
			color_display = "000000";
			break;
		case 7:// white
			color_display = "FFFFFF";
			break;
		case 8:// olive
			color_display = "808000";
			break;
		case 9:// orange
			color_display = "FF8000";
			break;
		case 10:// brown
			color_display = "804000";
			break;

		default:
			break;

		}

		return color_display;
	}

	public List<MessageHistory> getMessageHistoryList() {
		List<MessageHistory> list = new ArrayList<>();
		try {
			list = messagehistoryRepository.getLastTenList();
			for (MessageHistory mh : list) {
				if (mh.getBgcolor() != null && mh.getFontcolor() != null) {
					if (!mh.getBgcolor().contentEquals("null") && !mh.getFontcolor().contentEquals("null")) {
						String fontcolordisplay = "";
						String bgcolordisplay = "";
						if (mh.getCastype() == pt.icastype) {
							fontcolordisplay = getIcasColor_disply(mh.getFontcolor());
							bgcolordisplay = getIcasColor_disply(mh.getBgcolor());
						} else {
							fontcolordisplay = getColor_disply(mh.getFontcolor());
							bgcolordisplay = getColor_disply(mh.getBgcolor());
						}

						mh.setBgcolordisplay(bgcolordisplay);
						mh.setFontcolordisplay(fontcolordisplay);

					} else {
						mh.setBgcolordisplay("NOT AVAILABLE");
						mh.setFontcolordisplay("NOT AVAILABLE");
					}
				} else {
					mh.setBgcolordisplay("NOT AVAILABLE");
					mh.setFontcolordisplay("NOT AVAILABLE");
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in common class getMessagehistory:" + e.getMessage());
		}
		return list;
	}

	public static boolean validateNumber(String input) {
		try {
			int number = Integer.parseInt(input);
			return true;
		} catch (NumberFormatException e) {
			return false; // input is not a valid number
		}
	}

	public static boolean validateTransparency(String value) {

		try {
			int val = Integer.parseInt(value);
			return val >= 20 && val <= 80;

		} catch (Exception e) {
			System.out.println("Exception in common class validate transparency:" + e.getMessage());
			return false;
		}

	}

	public List<AsonDateActiveOrDeactiveSubscriptionDTO> getasondateActiveOrDeactiveSubscriptionReport(
			boolean isreception, int operatorid, boolean type, String date, int castype) {
		List<AsonDateActiveOrDeactiveSubscriptionDTO> list = new ArrayList<>();
		try {
			if (isreception) {
				if (castype == 0) {

					if (operatorid == 0) {
						list = type ? smartcardpackageRepository.getReceptionAllOperatorActiveSubscriberReport(date)
								: smartcardpackageRepository.getReceptionAllOperatorDectiveSubscriberReport(date);
					} else {
						list = type
								? smartcardpackageRepository.getReceptionOperatorActiveSubscriberReport(date,
										operatorid)
								: smartcardpackageRepository.getReceptionOperatorDectiveSubscriberReport(date,
										operatorid);
					}

				} else {
					if (operatorid == 0) {
						list = type
								? smartcardpackageRepository.getReceptionAllOperatorCasewiseActiveSubscriberReport(date,
										castype)
								: smartcardpackageRepository
										.getReceptionAllOperatorCasewiseDeactiveSubscriberReport(date, castype);
					} else {
						list = type
								? smartcardpackageRepository.getReceptionOperatorCasewiseActiveSubscriberReport(date,
										operatorid, castype)
								: smartcardpackageRepository.getReceptionOperatorCasewiseDeactiveSubscriberReport(date,
										operatorid, castype);
					}

				}

			} else {

				if (castype == 0) {

					if (operatorid == 0) {
						list = type ? smartcardpackageRepository.getAllOperatorActiveSubscriberReport(date)
								: smartcardpackageRepository.getAllOperatorDectiveSubscriberReport(date);
					} else {
						list = type ? smartcardpackageRepository.getOperatorActiveSubscriberReport(date, operatorid)
								: smartcardpackageRepository.getOperatorDectiveSubscriberReport(date, operatorid);
					}
				} else {
					if (operatorid == 0) {
						list = type
								? smartcardpackageRepository.getAllOperatorCasewiseActiveSubscriberReport(date, castype)
								: smartcardpackageRepository.getAllOperatorCasewiseDectiveSubscriberReport(date,
										castype);

					} else {
						list = type
								? smartcardpackageRepository.getOperatorCasewiseActiveSubscriberReport(date, operatorid,
										castype)
								: smartcardpackageRepository.getOperatorCasewiseDeactiveSubscriberReport(date,
										operatorid, castype);
					}

				}

			}
		} catch (Exception e) {
			System.out.println(
					"Exception in common class getasondateActiveOrDeactiveSubscriptionReport" + e.getMessage());
		}
		return list;
	}

	public List<AddonPackageSubscriptionDTO> getasondateAddonpackageSubscriptionReport(String date, int operatorid,
			boolean type, boolean isreception, int castype) {
		List<AddonPackageSubscriptionDTO> list = new ArrayList<>();
		try {
			date = date + " 23:59:59";
			if (isreception) {

				if (castype == 0) {
					if (operatorid == 0) {
						list = type
								? subscriberaddonpackhistoryRepository
										.getAsondateReceptionAllOperatorActiveAddonpackageSubscriptionReport(date)
								: subscriberaddonpackhistoryRepository
										.getAsondateReceptionAllOperatorwiseDeactiveAddonpackageSubscriptionReport(
												date);
					} else {
						list = type ? list = subscriberaddonpackhistoryRepository
								.getAsondateReceptionOperatorwiseActiveAddonpackageSubscriptionReport(date, operatorid)
								: subscriberaddonpackhistoryRepository
										.getAsondateReceptionOperatorwiseDeactiveAddonpackageSubscriptionReport(date,
												operatorid);
					}

				} else {
					if (operatorid == 0) {
						list = type
								? subscriberaddonpackhistoryRepository
										.getAsondateReceptionAllOperatorCasewiseActiveAddonpackageSubscriptionReport(
												date, castype)
								: subscriberaddonpackhistoryRepository
										.getAsondateReceptionAllOperatorCasewiseDeactiveAddonpackageSubscriptionReport(
												date, castype);
					} else {
						list = type
								? subscriberaddonpackhistoryRepository
										.getAsondateReceptionOperatorCasewiseActiveAddonpackageSubscriptionReport(date,
												operatorid, castype)
								: subscriberaddonpackhistoryRepository
										.getAsondateReceptionOperatorCasewiseDeactiveAddonpackageSubscriptionReport(
												date, operatorid, castype);
					}
				}
			} else {

				if (castype == 0) {

					if (operatorid == 0) {
						list = type
								? subscriberaddonpackhistoryRepository
										.getAsondateAllOperatorActiveAddonpackageSubscriptionReport(date)
								: subscriberaddonpackhistoryRepository
										.getAsondateAllOperatorDeactiveAddonpackageSubscriptionReport(date);
					} else {
						list = type
								? subscriberaddonpackhistoryRepository
										.getAsondateOperatorwiseActiveAddonpackageSubscriptionReport(date, operatorid)
								: subscriberaddonpackhistoryRepository
										.getAsondateOperatorwiseDeactiveAddonpackageSubscriptionReport(date,
												operatorid);
					}

				} else {

					if (operatorid == 0) {
						list = type ? subscriberaddonpackhistoryRepository
								.getAsondateAllOperatorCasewiseActiveAddonpackageSubscriptionReport(date, castype)
								: subscriberaddonpackhistoryRepository
										.getAsondateAllOperatorCasewiseDeactiveAddonpackageSubscriptionReport(date,
												castype);
					} else {
						list = type
								? subscriberaddonpackhistoryRepository
										.getAsondateOperatorCaswiseActiveAddonpackageSubscriptionReport(date,
												operatorid, castype)
								: subscriberaddonpackhistoryRepository
										.getAsondateOperatorCaswiseDeactiveAddonpackageSubscriptionReport(date,
												operatorid, castype);

					}

				}

			}

		} catch (Exception e) {
			System.out.println("Exception in common class getasondateAddonpackageSubscriptionReport" + e.getMessage());
		}
		return list;
	}

	public List<AlacarteSubscriptionDTO> getAsondateAlacarteReport(boolean type, String date, boolean isreception,
			int castype) {
		List<AlacarteSubscriptionDTO> list = new ArrayList<>();
		try {
			date = date + " 23:59:59";
			System.out.println("date:" + date);

			if (isreception) {

				if (castype == 0) {
					list = type ? alacartehistoryRepository.getAsonDateReceptionActiveAlacarteSubscriptionReport(date)
							: alacartehistoryRepository.getAsonDateReceptionDeactiveAlacarteSubscriptionReport(date);
				} else {
					list = type
							? alacartehistoryRepository
									.getAsonDateReceptionCaswiseActiveAlacarteSubscriptionReport(date, castype)
							: alacartehistoryRepository
									.getAsonDateReceptionCaswiseDeactiveAlacarteSubscriptionReport(date, castype);
				}

			} else {

				if (castype == 0) {
					list = type ? alacartehistoryRepository.getAsonDateActiveAlacarteSubscriptionReport(date)
							: alacartehistoryRepository.getAsonDateDectiveAlacarteSubscriptionReport(date);
				} else {
					list = type
							? alacartehistoryRepository.getAsonDateActiveCasewiseAlacarteSubscriptionReport(date,
									castype)
							: alacartehistoryRepository.getAsonDateDectiveCasewiseAlacarteSubscriptionReport(date,
									castype);
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getAsondateAlacarteReport" + e.getMessage());
		}
		return list;
	}

	public List<AsonDateProductwiseSubscriptionDTO> getAsondateAllProductReport(boolean type, String date,
			int operatorid, int castype, boolean isreception) {
		List<AsonDateProductwiseSubscriptionDTO> list = new ArrayList<>();
		try {
			date = date + " 23:59:59";
			System.out.println("date:" + date);

			if (isreception) {

				if (castype == 0) {
					if (operatorid == 0) {
						list = type
								? packagemasterRepository
										.getAsonDateReceptionAllOperatorActiveAllProductSubscriptionReport(date)
								: packagemasterRepository
										.getAsonDateReceptionAllOperatorDectiveAllProductSubscriptionReport(date);
					} else {
						list = type
								? packagemasterRepository
										.getAsonDateReceptionOperatorwiseActiveAllProductwiseSubscriptionReport(date,
												operatorid)
								: packagemasterRepository
										.getAsonDateReceptionOperatorwiseDectiveAllProductwiseSubscriptionReport(date,
												operatorid);

					}
				} else {

					if (operatorid == 0) {
						list = type
								? packagemasterRepository
										.getAsonDateReceptionCasewiseAllOperatorActiveAllProductSubscriptionReport(date,
												castype)
								: packagemasterRepository
										.getAsonDateReceptionCasewiseAllOperatorDectiveAllProductSubscriptionReport(
												date, castype);
					} else {
						list = type
								? packagemasterRepository
										.getAsonDateReceptionCasewiseOperatorwiseActiveAllProductwiseSubscriptionReport(
												date, operatorid, castype)
								: packagemasterRepository
										.getAsonDateReceptionCasewiseOperatorwiseDectiveAllProductwiseSubscriptionReport(
												date, operatorid, castype);

					}
				}

			} else {

				if (castype == 0) {
					if (operatorid == 0) {
						list = type
								? packagemasterRepository.getAsonDateAllOperatorActiveAllProductSubscriptionReport(date)
								: packagemasterRepository
										.getAsonDateAllOperatorDectiveAllProductSubscriptionReport(date);
					} else {
						list = type
								? packagemasterRepository
										.getAsonDateOperatorwiseActiveAllProductwiseSubscriptionReport(date, operatorid)
								: packagemasterRepository
										.getAsonDateOperatorwiseDectiveAllProductwiseSubscriptionReport(date,
												operatorid);

					}
				} else {

					if (operatorid == 0) {
						list = type
								? packagemasterRepository
										.getAsonDateCasewiseAllOperatorActiveAllProductSubscriptionReport(date, castype)
								: packagemasterRepository
										.getAsonDateCasewiseAllOperatorDectiveAllProductSubscriptionReport(date,
												castype);
					} else {
						list = type
								? packagemasterRepository
										.getAsonDateCasewiseOperatorwiseActiveAllProductwiseSubscriptionReport(date,
												operatorid, castype)
								: packagemasterRepository
										.getAsonDateCasewiseOperatorwiseDectiveAllProductwiseSubscriptionReport(date,
												operatorid, castype);

					}

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getAsondateAllProductReport" + e.getMessage());
		}
		return list;
	}

	public boolean validateAllcasSmartcardLength(String smartcard, int castype) {
		boolean result = false;
		try {
			Master m = getmaster(castype);

			if (smartcard.length() == m.getSmartcardLength()) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class validateallcassmartcardlength:" + e.getMessage());

		}
		return result;
	}

	public boolean validateAllcasBoxLength(String boxid, int castype) {
		boolean result = false;
		try {
			Master m = getmaster(castype);

			if (boxid.length() == m.getBoxLength()) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class validateallcassmartcardlength:" + e.getMessage());

		}
		return result;
	}

	public int getAllcasSmartcardLength(int castype) {
		int result = 0;
		try {
			Master m = getmaster(castype);
			result = m.getSmartcardLength();
		} catch (Exception e) {
			System.out.println("Exception in common class getAllcasSmartcardLength:" + e.getMessage());

		}
		return result;
	}

	public List<OperatorDTO> getOperatorListByLcogroupId(int lcogroupid) {
		List<OperatorDTO> list = new ArrayList<>();
		try {
			String oplist = operatorRepository.getLcoList().replaceAll("\\s+", "");
			oplist = oplist != null ? oplist : "0";
			System.out.println("oplist" + oplist);
			list = operatorRepository.getOperatorListByLcogroupIdOplist(lcogroupid, oplist);
		} catch (Exception e) {
			System.out.println("Exception in common class getOperatorListByLcogroupId:" + e.getMessage());
		}
		return list;
	}

	public boolean isServerConnected(String serverIp, int serverPort, int timeout) {
		try {
			Socket socket = new Socket();
//        	InetSocketAddress sa=new InetSocketAddress(serverIp, serverPort);
//        	socket.connect(sa, timeout);
			socket.connect(new java.net.InetSocketAddress(serverIp, serverPort), timeout);
			return true; // Server is reachable
		} catch (Exception e) {
			System.out.println("Connection timed out." + e.getMessage());
		}
		return false; // Server is unreachable
	}

	public String getOnlyAreaIdByopidAndRetailerId(int retailerid) {
		String area = "";
		try {
			Integer opid = retailermasterRepository.getOperatorId(retailerid);
			area = retailermasterRepository.getAreaidByRetailerId(retailerid).trim();
			System.out.println("areaid:" + area);
			if (area != null && area.contains("-1")) {
				if (opid != null) {
					area = areamstRepository.getAreaIdByOperatorId(opid).trim();
				}
			}

			if (area != null && area.endsWith(",")) {
				area = area.substring(0, area.length() - 1);
			}
			area = area != null ? area : "0";

		} catch (Exception e) {
			System.out.println("Exception in common class getonlyareaidbyopidandretailerid:" + e.getMessage());
		}

		return area;
	}

	public List<OperatorDashboardTotalDTO> getOperatorDashboardReport(int operatorid, boolean isreception,
			int useragent, int type, boolean isdistributor, boolean isoperator, String role) {
		List<OperatorDashboardTotalDTO> totallist = new ArrayList<>();
		try {
			String arealist = "";
			int opid = 0;
			if (useragent == 4) {
				opid = retailermasterRepository.getOperatorId(operatorid);// opertorid is retailerid
				arealist = getOnlyAreaIdByopidAndRetailerId(operatorid);
				System.out.println("arelist:" + arealist);

			}

			totallist = isreception
					? fetchReportReceptionBasedOnUserAgent(useragent, operatorid, opid, arealist, type, isdistributor,
							isoperator)
					: fetchReportAllBasedOnUserAgent(useragent, operatorid, opid, arealist, type, isdistributor,
							isoperator, role);

			System.out.println("totallist size:" + totallist.size());
		} catch (Exception e) {
			System.out.println("Exception in common class getOperatorDashboardReport:" + e.getMessage());
		}
		return totallist;
	}

	private List<OperatorDashboardTotalDTO> fetchReportReceptionBasedOnUserAgent(int useragent, int operatorid,
			int opid, String arealist, int type, boolean isdistributor, boolean isoperator) {
		if (useragent <= 3) {

			// new
			if (isdistributor && isoperator) {

				List<Integer> oplist = getOperatorListByDistributor(operatorid);

				return type == 1 // total connection
						? operatorRepository.getOperatorDashboarReceptionUseragentUptoThreeTotalReportDis(oplist)
						: operatorRepository.getOperatorDashboarReceptionNewUseragentUptoThreeTotalReportDis(oplist);

				// end new
			} else {
				return type == 1 // total connection
						? operatorRepository.getOperatorDashboarReceptionUseragentUptoThreeTotalReport(operatorid)
						: operatorRepository.getOperatorDashboarReceptionNewUseragentUptoThreeTotalReport(operatorid);
			}

		} else {
			return type == 1 ? operatorRepository.getOperatorDashboarReceptionUseragentFourTotalReport(opid, arealist)
					: operatorRepository.getOperatorDashboarReceptionNewUseragentFourTotalReport(opid, arealist);
		}
	}

	public List<Integer> getOperatorListByDistributor(int operatorid) {
		List<Integer> intoplist = new ArrayList<>();

		try {
			Operator op = operatorRepository.getOperatorByOperatorId(operatorid);

			if (op == null) {
				return intoplist;
			}

			int opid = op.getOperatorid();
			String oplist = op.getLcolist();

			if (oplist != null && oplist.endsWith(",")) {
				oplist = oplist.substring(0, oplist.length() - 1);
			}

			oplist = (oplist == null || oplist.isEmpty()) ? String.valueOf(opid) : oplist + "," + opid;

			if (op.isIsdistributor()) {
				intoplist = Arrays.stream(oplist.split(",")).map(String::trim).map(Integer::valueOf).filter(v -> v != 0)
						.collect(Collectors.toList());
			} else {
				intoplist.add(opid);
			}

			System.out.println("operatorid: " + opid + " oplist: " + oplist);

		} catch (Exception e) {
			System.out.println("Exception in getOperatorListByDistributor: " + e.getMessage());
		}

		return intoplist;
	}

	public boolean checkDistributor(int operatorid) {
		boolean result = false;
		try {
			result = operatorRepository.checkDistributor(operatorid) > 0;
		} catch (Exception e) {
			result = false;
			System.out.println("Exception in checkDistributor: " + e.getMessage());
		}
		return result;
	}

	private List<OperatorDashboardTotalDTO> fetchReportAllBasedOnUserAgent(int useragent, int operatorid, int opid,
			String arealist, int type, boolean isdistributor, boolean isoperator, String role) {
		if (useragent <= 3) {// new report
			// new
			if (isdistributor && isoperator) {

				List<Integer> intoplist = getOperatorListByDistributor(operatorid);

				return type == 1 ? operatorRepository.getOperatorDashboarAllUseragentUptoThreeTotalReportDis(intoplist)
						: operatorRepository.getOperatorDashboarAllNewUseragentUptoThreeTotalReportDis(intoplist);

			} else if (role.equalsIgnoreCase("ROLE_ADMIN")) {// Admin login shows only main card
				return type == 1 ? operatorRepository.getOperatorDashboarAllUseragentUptoThreeTotalReport(operatorid)
						: operatorRepository.getOperatorDashboarAllNewUserAdminReport(operatorid);
			}

			else {

				return type == 1 ? operatorRepository.getOperatorDashboarAllUseragentUptoThreeTotalReport(operatorid)
						: operatorRepository.getOperatorDashboarAllNewUseragentUptoThreeTotalReport(operatorid);

				// getOperatorDashboarAllNewUserAdminReport
			}
//end new
		}

		else {
			return type == 1 ? operatorRepository.getOperatorDashboarAllUseragentFourTotalReport(opid, arealist)
					: operatorRepository.getOperatorDashboarAllNewUseragentFourTotalReport(opid, arealist);
		}
	}

	public Map<String, Object> getproductwiseSubReport(int operatorid) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			List<OpDashboardProductWiseDTO> base = subscribermstRepository
					.getBaseProductwiseSubscriberByOperatorid(operatorid);
			List<OpDashboardProductWiseDTO> addon = subscribermstRepository
					.getAddonProductwiseSubscriberByOperatorid(operatorid);
			List<OpDashboardProductWiseDTO> alacarte = subscribermstRepository
					.getAlacarteProductwiseSubscriberByOperatorid(operatorid);
			Map<String, Object> basesub = new HashMap<>();
			Map<String, Object> addonsub = new HashMap<>();
			Map<String, Object> alacartesub = new HashMap<>();
			List<SubscriberCurrentPackDTO> subscriber_content = new ArrayList<>();

			for (OpDashboardProductWiseDTO sc : base) {
				subscriber_content = subscribermstRepository.getCurrentPackByOpidPackid(operatorid, sc.getPackageid());
				basesub.put("packagename", sc.getProductname());
				basesub.put("rate", sc.getRate());
				basesub.put("size", subscriber_content.size());
				basesub.put("subscriberdetails", subscriber_content);

			}
			for (OpDashboardProductWiseDTO sc : addon) {
				List<SubscriberCurrentPackDTO> subscriber_content1 = subscribermstRepository
						.getCurrentAddonPackByOpidPackid(operatorid, sc.getPackageid());

				addonsub.put("packagename", sc.getProductname());
				addonsub.put("rate", sc.getRate());
				addonsub.put("size", subscriber_content.size());
				addonsub.put("subscriberdetails", subscriber_content1);

			}
			for (OpDashboardProductWiseDTO sc : alacarte) {

				List<SubscriberCurrentPackDTO> subscriber_content2 = subscribermstRepository
						.getCurrentAlacartePackByOpidPackid(operatorid, sc.getPackageid());

				alacartesub.put("packagename", sc.getProductname());
				alacartesub.put("rate", sc.getRate());
				alacartesub.put("size", subscriber_content.size());
				alacartesub.put("subscriberdetails", subscriber_content2);

			}

//			responsemap.put("base", base);
			responsemap.put("base", basesub);
//			responsemap.put("addon", addon);
			responsemap.put("addon", addonsub);
//			responsemap.put("alacarte", alacarte);
			responsemap.put("alacarte", alacartesub);
			responsemap.put("operatorname", getoperatorname(operatorid));
		} catch (Exception e) {
			System.out.println("Exception in common class getproductwiseSubReport:" + e.getMessage());
		}
		return responsemap;
	}

	public Map<String, Object> getAreaWiseOpReport(int operatorid) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			List<AreaMstDTO> Arealist = getArealistByOpid(operatorid);
			Map<String, Object> resultmap = new HashMap<>();

			for (AreaMstDTO s : Arealist) {
				int allcount = getTotalCountByAreadOpid(operatorid, s.getId());
				System.out.println("allcount:***" + allcount + "areaname:****" + s.getName());
				if (allcount != 0) {
					responsemap.put("areaname", s.getName());
					for (StreetDTO ac : getStreetListByOpidAreaid(operatorid, s.getId())) {
						System.out.println("streetname:*******" + ac.getName());
						resultmap.put("streetname", ac.getName());
						int acount = getActiveOrDeactiveCountByOpidAreaStreet(operatorid, s.getId(), ac.getId(),
								pt.basetype);// pt.basetype;// 1 is active count
						int dcount = getActiveOrDeactiveCountByOpidAreaStreet(operatorid, s.getId(), ac.getId(),
								pt.addontype);// pt.basetype;// 1 is active count
						int total = acount + dcount;
						resultmap.put("activecount", acount);
						resultmap.put("deactive", dcount);
						resultmap.put("total", total);

					}
					int all_active_count = getTotalActiveOrDeactiveCountByAreadOpid(operatorid, s.getId(), pt.basetype);// 1
																														// for
																														// active

					int all_deactive_count = getTotalActiveOrDeactiveCountByAreadOpid(operatorid, s.getId(),
							pt.addontype);// 2
											// for
											// deactive

					responsemap.put("streetdetails", resultmap);
					responsemap.put("allactivecount", all_active_count);
					responsemap.put("alldeactivecount", all_deactive_count);
					responsemap.put("totalcount", allcount);
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getAreaWiseOpReport:" + e.getMessage());
		}
		return responsemap;
	}

	public List<OperatorDashboardRechargeDTO> getopdashboardrechargereport(boolean isreception, int operatorid,
			int month, int year, int type) {
		List<OperatorDashboardRechargeDTO> responselist = new ArrayList<>();
		try {
			responselist = isreception
					? rechargelogRepository.getOpDashboardRechargeReportReceptionByOpidMonthAndYear(month, year,
							operatorid)
					: rechargelogRepository.getOpDashboardRechargeReportAllByOpidMonthAndYear(month, year, operatorid);
			double recharge = 0, detection = 0, total = 0, cash = 0, online = 0;
			for (OperatorDashboardRechargeDTO object : responselist) {
				if (type != 3) {
					if (object.getType().equals("RECHARGE")) {
						recharge += object.getTotal().doubleValue();
//	                        System.out.println("transaction_id : " + object.getTransaction_id());
						if (object.getTransactionid() != null) {
							online += object.getTotal().doubleValue();
						} else {
							cash += object.getTotal().doubleValue();
						}
					} else {
						detection += object.getTotal().doubleValue();
					}
					total += object.getTotal().doubleValue();
				} else {

					if (object.getType().equals("RECHARGE")) {
						recharge += object.getTotal().doubleValue();
//	                        System.out.println("transaction_id : " + object.getTransaction_id());
						if (object.getTransactionid() != null) {
							online += object.getTotal().doubleValue();
						} else {
							cash += object.getTotal().doubleValue();
						}
					} else {
						detection += object.getTotal().doubleValue();
					}
					total = recharge - detection;
				}
				object.setCash(cash);
				object.setRecharge(recharge);
				object.setOnline(online);
				object.setDetection(detection);
				object.setTotalamount(total);
				object.setLastrow(responselist.size() - 1);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getopdashboardrechargereport:" + e.getMessage());
		}
		System.out.println("responselistsize:" + responselist.size());
		return responselist;
	}

	public SmartcardStatus getNetworkCount(int operatorid, boolean isreception, String date) {
		SmartcardStatus ss = new SmartcardStatus();
		try {
			date = date + is.endtime;
			System.out.println("date:" + date);
			int acount = 0;
			int dcount = 0;
			int notexpiry = 0;
			int expiry = 0;
			int bcount = 0;

			if (operatorid == 0) {
				acount = isreception ? smartcardallocationRepository.getTotalActiveCountReception()
						: smartcardallocationRepository.getTotalActiveCountAll();
				dcount = isreception ? smartcardallocationRepository.getTotalDeactiveCountReception()
						: smartcardallocationRepository.getTotalDeactiveCountAll();
				notexpiry = isreception ? smartcardallocationRepository.getNotExpiryReceptionCountByDate(date)
						: smartcardallocationRepository.getNotExpiryAllCountByDate(date);
				expiry = isreception ? smartcardallocationRepository.getExpiryReceptionCountByDate(date)
						: smartcardallocationRepository.getExpiryAllCountByDate(date);
				bcount = isreception ? smartcardallocationRepository.getTotalBlockCountReception()
						: smartcardallocationRepository.getTotalBlockCountAll();

			} else {
				acount = isreception ? smartcardallocationRepository.getTotalActiveCountReceptionByOpid(operatorid)
						: smartcardallocationRepository.getTotalActiveCountAllByOpid(operatorid);
				dcount = isreception ? smartcardallocationRepository.getTotalDeactiveCountReceptionByOpid(operatorid)
						: smartcardallocationRepository.getTotalDeactiveCountAllByOpid(operatorid);
				notexpiry = isreception
						? smartcardallocationRepository.getNotExpiryReceptionCountByDateOpid(date, operatorid)
						: smartcardallocationRepository.getNotExpiryAllCountByDateOpid(date, operatorid);
				expiry = isreception ? smartcardallocationRepository.getExpiryReceptionCountByDateOpid(date, operatorid)
						: smartcardallocationRepository.getExpiryAllCountByDateOpid(date, operatorid);
				bcount = isreception ? smartcardallocationRepository.getTotalBlockCountReceptionByOpid(operatorid)
						: smartcardallocationRepository.getTotalBlockCountAllByOpid(operatorid);

			}
			ss.setAcount(acount);
			ss.setDcount(dcount);
			ss.setNotexpirycount(notexpiry);
			ss.setExpirycount(expiry);
			ss.setBlockcount(bcount);

			System.out.println("activecount:" + acount + "dcount:" + dcount + "notexp:" + notexpiry + "expiry:" + expiry
					+ "bcount:" + bcount);

		} catch (Exception e) {
			System.out.println("Exception in common class getNetworkCount:" + e.getMessage());
		}
		return ss;
	}

	public NetworkSmartcard getOperatorwiseNetworkcount(boolean isreception, String date) {
		List<SmartcardStatus> content = new ArrayList<>();
		NetworkSmartcard object = new NetworkSmartcard();
		try {
			int tactive = 0, tdeactive = 0, tnotexpiry = 0, texpiry = 0, tblock = 0;
			for (OperatornameDTO op : operatorRepository.findByIsactive(is.issactivetrue)) {
				SmartcardStatus obj = new SmartcardStatus();
				obj.setOpeatorid(op.getOperatorid());
				obj.setOperatorname(op.getOperatorname());
				SmartcardStatus ss = getNetworkCount(op.getOperatorid(), isreception, date);

				obj.setAcount(ss.getAcount());
				obj.setDcount(ss.getDcount());
				obj.setNotexpirycount(ss.getNotexpirycount());
				obj.setExpirycount(ss.getExpirycount());
				obj.setBlockcount(ss.getBlockcount());
				tactive += ss.getAcount();
				tdeactive += ss.getDcount();
				tnotexpiry += ss.getNotexpirycount();
				texpiry += ss.getExpirycount();
				tblock += ss.getBlockcount();
				content.add(obj);
			}
			object.setSmartcardstatus(content);
			object.setTacount(tactive);
			object.setTdcount(tdeactive);
			object.setTnotexpirycount(tnotexpiry);
			object.setTexpirycount(texpiry);
			object.setTblockcount(tblock);

		} catch (Exception e) {
			System.out.println("Exception in common class getOperatorwiseNetworkcount:" + e.getMessage());
		}
		return object;
	}

	public String getCasName(int casType) {
		String casName = "";
		try {
			switch (casType) {
			case 1:
				casName = "RCAS";
				break;
			case 2:
				casName = "GOCAS";
				break;
			case 3:
				casName = "ABVCAS";
				break;
			case 4:
				casName = "TeleCast CAS";
				break;
			case 5:
				casName = "KVCAS";
				break;
			case 6:
				casName = "ICAS";
				break;
			case 7:
				casName = "EnsurityCAS";
				break;
			case 8:
				casName = "Fake CAS";
				break;
			default:
				casName = "Unknown CAS";
				break;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class retrieving CAS name for type: " + e.getMessage());
		}
		return casName;
	}

	public List<AreaMstDTO> getArealistByOpid(int operatorid) {
		List<AreaMstDTO> arealist = new ArrayList<>();
		try {
			arealist = areamstRepository.getAreaListbyOperatorId(operatorid);

		} catch (Exception e) {
			System.out.println("Exception in common class getArealistbyopid:" + e.getMessage());
		}
		return arealist;
	}

	public int getTotalCountByAreadOpid(int opid, int areaid) {
		int totalcount = 0;
		try {
			Integer total = areamstRepository.getAreawiseTotalCount(opid, areaid);
			if (total != null) {
				totalcount = total;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class getTotalCountByAreadOpid:" + e.getMessage());
		}
		return totalcount;
	}

	public List<StreetDTO> getStreetListByOpidAreaid(int operatorid, int areaID) {
		List<StreetDTO> streetlist = new ArrayList<>();
		try {
			streetlist = streetmstRepository.getAllStreetListByOpidAreaid(operatorid, areaID);

		} catch (Exception e) {
			System.out.println("Exception in common class getStreetListByOpidAreaid:" + e.getMessage());
		}
		return streetlist;
	}

	public int getActiveOrDeactiveCountByOpidAreaStreet(int opid, int areaid, int streetid, int status) {
		int totalcount = 0;
		try {
			Integer total = streetmstRepository.getActiveOrDeactiveCountByopAreaStrAndStatus(opid, areaid, streetid,
					status);// 1 for active count 2 for deactive

			if (total != null) {
				totalcount = total;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class getTotalCountByAreadOpid:" + e.getMessage());
		}
		return totalcount;
	}

	public int getTotalActiveOrDeactiveCountByAreadOpid(int opid, int areaid, int status) {
		int totalcount = 0;
		try {
			Integer total = areamstRepository.getTotalActiveOrDeactiveCountByOpidArea(opid, areaid, status);
			if (total != null) {
				totalcount = total;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class getTotalActiveOrDeactiveCountByAreadOpid:" + e.getMessage());
		}
		return totalcount;
	}

//	public List<RechargeLogHistoryDTO> getRechargeLogdetailsByDateOpid(String fromdate, String todate, int opid) {
//		List<RechargeLogHistoryDTO> rechargelist = new ArrayList<>();
//		try {
//			rechargelist = opid == 0 ? rechargelogRepository.getAllOperatorReLogByFromdateTodate(fromdate, todate)
//					: rechargelogRepository.getOperatorReLogByFromdateTodateOpid(fromdate, todate, opid);
//
//			if (rechargelist.size() > 0) {
//
//				for (RechargeLogHistoryDTO d : rechargelist) {
//					double sublcoamount = 0.00;
//					double sublconewbalance = 0.00;
//					double sublcooldbalance = 0.00;
//					double disamount = 0.00;
//					double disnewbalance = 0.00;
//					double disoldbalance = 0.00;
//
//					int retailerid = Integer.parseInt(d.getExtra1());
//					int useragent = Integer.parseInt(d.getExtra3());
//					if (retailerid > 0 && useragent == pt.userAgent4) {
//
//						SublcoDetails subd = retailerrecharlogRepository.getSublcoDetails(d.getReferenceid(),
//								d.getPackageid(), d.getType(), d.getTransactiondate(), d.getDays());
//						sublcoamount = subd.getSublcoamount().doubleValue();
//						sublconewbalance = subd.getSublconewbalance().doubleValue();
//						sublcooldbalance = subd.getSublcooldbalance().doubleValue();
//					}
//					if (d.isDistributor()) {
//						DistributorDetails dsub = distributorrecharlogRepository.getDistributorDetails(
//								d.getReferenceid(), d.getPackageid(), d.getTransactiondate(), d.getExpirydate(),
//								d.getDays());
//						disamount = dsub.getDisamount().doubleValue();
//						disnewbalance = dsub.getDisnewbalance().doubleValue();
//						disoldbalance = dsub.getDisoldbalance().doubleValue();
//
//					}
//					d.setDisamount(disamount);
//					d.setDisnewbalance(disnewbalance);
//					d.setDisoldbalance(disoldbalance);
//					d.setSublcoamount(sublcoamount);
//					d.setSublconewbalance(sublconewbalance);
//					d.setSublcooldbalance(sublcooldbalance);
//				}
//			}
//
//		} catch (Exception e) {
//			System.out.println("Exception in common class getRechargeLogdetailsByDateOpid:" + e.getMessage());
//		}
//		return rechargelist;
//
//	}

	public List<PackageMaster> getallBaseChannelsByCastypeOperatoridPackid(int castype, int operatorid, int type,
			int packageid) {
		List<PackageMaster> list = new ArrayList<>();
		try {
			String baselist = getAvailableproductByCastypeOperatorId(operatorid, type);

			list = packagemasterRepository.getAllBaseByCastypeTypeAndProductListPackid(castype, type, baselist,
					packageid);

		} catch (Exception e) {
			System.out
					.println("Exception in common class getallBaseChannelsByCastypeOperatoridPackid:" + e.getMessage());
		}
		return list;
	}

	public boolean checkBalanceRetailer(int retailerid, double amount) {
		boolean result = false;
		try {
			Integer value = retailermasterRepository.checkRetailerBalance(retailerid, amount);
			result = value != null && value > 0 ? true : false;

		} catch (Exception e) {
			System.out.println("Excetpion in common class check wallet balance:" + e.getMessage());
		}
		return result;
	}

	public String getpaytemp(int paymentmode) { // added by vj nov 19 2021
		String pay = "";
		switch (paymentmode) {
		case 0:
			pay = "ONLINE";
			break;
		case 1:
			pay = "CASH";
			break;
		case 2:
			pay = "ACCOUNT TRANSFER";
			break;
		case 3:
			pay = "CHEQUE";
			break;
		case 4:
			pay = "ALL";
			break;
		}
		return pay;
	}

	public int getBroadcasterId(int id) {
		int broadcasterid = 0;
		try {
			broadcasterid = addonpackRepository.findBroadcasterIdByOrderid(id);
		} catch (Exception e) {
			System.out.println("Error retrieving broadcasterid for type: " + id);
		}
		return broadcasterid;
	}

	public int getAddonId(int id) {
		int addonid = 0;
		try {
			addonid = addonpackRepository.findIdByOrderid(id);
		} catch (Exception e) {
			System.out.println("Error retrieving broadcasterid for type: " + id);
		}
		return addonid;
	}

	public String getaddon_Channellist(int id, int type) {
		String channellist = "";
		try {
			if (type == 1) { // addon int packagetype, int producttype, int packageid
				channellist = combopackageupdatehistoryRepository.getaddonchannellist(2, 1, id); // packagetype
																									// 2,product type 1

			} else { // alacarte
				channellist = combopackageupdatehistoryRepository.getaddonchannellist(2, 2, id); // packagetype
																									// 2,product type 2

			}
		} catch (Exception e) {
			System.out.println("Error retrieving broadcaster name for type: " + id);
		}
		return channellist;
	}

	public int getOrderIdByBroadcasterId(int id, int broadcaster_id) {
		int orderid = 0;
		try {
			orderid = addonpackRepository.getOrderIdByBroadcasterId(id, broadcaster_id);
		} catch (Exception e) {
			System.out.println("Error retrieving broadcasterid for type: " + id);
		}
		return orderid;
	}

	public String getchannellistbyAddonOrderid(int orderid) {
		String result = "";
		try {
			result = addonpackRepository.getChannellistByorderId(orderid).getAddon_channel_list();

		} catch (Exception e) {
			System.out.println("Exception in common class get channellist addon packageid:" + e.getMessage());
		}
		return result;
	}

	public String Channelnamefindinset(String orderid, int broadcasterid) {
		String result = "";
		try {
			result = channelRepository.Channelnamefindinset(broadcasterid, orderid);

		} catch (Exception e) {
			System.out.println("Exception in common class get channellist addon packageid:" + e.getMessage());
		}
		return result;
	}

	public String getchannelist_with_broadcaster(int id, int broadcasterid) {
		String addonlist = "0";

		try {

			addonlist = addonpackRepository.getchannelist_with_broadcaster(id, broadcasterid);
			String channel_name = channelRepository.Channelname(addonlist);
			System.out.println("chanell_name ==" + channel_name);
			if (addonlist.equals("0")) {
				channel_name = "0";
			}
			addonlist = channel_name;
			System.out.println("addon channellist" + addonlist);
		} catch (Exception e) {
			System.out.println("Exception in common class get channellist addon packageid:" + e.getMessage());
		}
		return addonlist;
	}

	public List<OverallReportDTO> getbroadcasterReport(int month, int year, int selectDate, int broadcasterid,
			int producttype, int reporttype, boolean isvisible) {

		System.out.println("selectdate:********" + selectDate + "producttype:" + producttype + "reporttype:"
				+ reporttype + "isvisible+" + isvisible);
		List<OverallReportDTO> PackList = new ArrayList<>();
		String sdate = "";
		String s1date = "";
		String s2date = "";
		String s3date = "";

		// Calculate dates
		if (reporttype == 3 || reporttype == 4 || reporttype == 2) {
			sdate = calculateDate(year, month, 7);
			s1date = calculateDate(year, month, 14);
			s2date = calculateDate(year, month, 21);
			s3date = calculateDate(year, month, 28);
		} else {
			sdate = calculateDate(year, month, 7);
			if (selectDate >= 2)
				s1date = calculateDate(year, month, 14);
			if (selectDate >= 3)
				s2date = calculateDate(year, month, 21);
			if (selectDate == 4)
				s3date = calculateDate(year, month, 28);

		}

		switch (reporttype) {
		case 0:
			if (isvisible) {
				if (producttype == 2) {
					PackList = getReportByAddonwise(month, year, broadcasterid, producttype, true);
				} else {
					PackList = getReportByGroupedCombined(month, year, selectDate, broadcasterid, producttype, true,
							sdate, s1date, s2date, s3date, 0);
				}
			} else {
				if (producttype == 2) {
					PackList = getReportByWeekOfMonthAddon(month, year, selectDate, broadcasterid, sdate, s1date,
							s2date, s3date);
				} else {
					PackList = getReportByWeekOfMonthAlacarte(month, year, selectDate, broadcasterid, sdate, s1date,
							s2date, s3date);
				}
			}

			break;
		case 1:
			if (producttype == 2) {
				PackList = getReportByAddonwise(month, year, broadcasterid, producttype, false);

			} else {
				PackList = getReportByGroupedCombined(month, year, selectDate, broadcasterid, producttype, false, sdate,
						s1date, s2date, s3date, 0);
			}

			break;
		case 2:
			PackList = getReportList(month, year, selectDate, broadcasterid, 3, false, sdate, s1date, s2date, s3date,
					false, reporttype); // 3 only 1 st false casgrouped 2nd false isdbo
			break;

		case 3:
			PackList = getReportList(month, year, selectDate, broadcasterid, 3, false, sdate, s1date, s2date, s3date,
					true, reporttype); // 3 only 1 st false casgrouped 2nd false isdbo
			break;
		case 4:

			PackList = getReportList(month, year, selectDate, broadcasterid, 3, false, sdate, s1date, s2date, s3date,
					false, reporttype); // 3 only 1 st false casgrouped 2nd false isdbo

			break;
		default:

		}

		return PackList;
	}

	private String calculateDate(int year, int month, int day) {
		return String.format("%d-%02d-%02d", year, month, day);
	}

	public List<OverallReportDTO> getReportByAddonwise(int month, int year, int broadcasterId, int type,
			boolean casgrouped) {
		List<OverallReportDTO> packagelist = new ArrayList<>();
		try {

			if (casgrouped) {
				packagelist = packagemasterRepository.getpackagelistGroupwise(month, year, broadcasterId, type); // 1
																													// means
																													// addon
			} else {
				packagelist = packagemasterRepository.getpackagelistCombined(month, year, broadcasterId, type); // 1
																												// means
																												// addon

			}
		} catch (Exception e) {
			System.err.println("Error in MonthEndReportService getReportByWeekOfMonth: " + e.getMessage());
		}
		return packagelist;
	}

	public List<OverallReportDTO> getReportByGroupedCombined(int month, int year, int selectDate, int broadcasterId,
			int type, boolean casgrouped, String d1, String d2, String d3, String d4, int castype) {
		List<OverallReportDTO> alacarteList = new ArrayList<>();
		try {

			String displayMonth = Dateformat.getmonth1(month);
			alacarteList = getReportByAddonCasewise(month, year, broadcasterId, type, castype, casgrouped);

			for (OverallReportDTO ovb : alacarteList) {
				System.out.println("alacarte name --" + ovb.getProductname());
				int count1 = ovb.getW1();
				int count2 = ovb.getW2();
				int count3 = ovb.getW3();
				int count4 = ovb.getW4();
				int checkCount = 0;
				int orderid = 0;

				switch (selectDate) {

				case 1:
					System.out.println("selectdate switch:" + selectDate);
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d1, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d1, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							System.out.println("combo package type " + combo.getProducttype());
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count1 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count1 += addonlist.getW1();
							}

						}
					}
					break;
				case 2:
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d1, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d1, 2);
						for (ComboPackageModificationDTO combo : comboList) {

							orderid = 0;
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count1 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count1 += addonlist.getW1();

							}

						}
					}
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d2, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d2, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							orderid = 0;
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count2 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count2 += addonlist.getW2();
							}

						}
					}
					break;
				case 3:
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d1, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d1, 2);
						for (ComboPackageModificationDTO combo : comboList) {

							orderid = 0;
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count1 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count1 += addonlist.getW1();
							}

						}
					}
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d2, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d2, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							orderid = 0;
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count2 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count2 += addonlist.getW2();
							}

						}
					}
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d3, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d3, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							orderid = 0;
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count3 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count3 += addonlist.getW3();

							}

						}
					}
					break;
				case 4:
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d1, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d1, 2);
						for (ComboPackageModificationDTO combo : comboList) {

							orderid = 0;
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count1 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count1 += addonlist.getW1();
							}

						}
					}
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d2, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d2, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							orderid = 0;
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count2 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count2 += addonlist.getW2();

							}

						}
					}
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d3, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d3, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							orderid = 0;
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count3 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count3 += addonlist.getW3();
							}

						}
					}
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d4, 2); // default value change
					if (checkCount > 0) {
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + ovb.getCasproductid() + ",%", d4, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							orderid = 0;
							int refid = combo.getProducttype() == 1
									? packagesRepository.findOrderidByPackageid(combo.getPackageid())
									: addonpackRepository.findOrderidById(combo.getPackageid());

							OverallReportDTO addonlist = getReportByAddonwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							if (addonlist == null) {
								count4 += 0;
							} else if (addonlist.getCasproductid() != 0) {
								count4 += addonlist.getW4();
							}

						}
					}
					break;
				}

				ovb.setW1(count1);
				ovb.setW2(count2);
				ovb.setW3(count3);
				ovb.setW4(count4);
				ovb.setCasname(getCasName(ovb.getCastype()));
//					ovb.setPackageDetails(alacarteList);
			}

		} catch (Exception e) {
			System.out.println("exception in monthend broadcaster report " + e.getMessage());

		}
		return alacarteList;

	}

	public List<ChannelAgeingDTO> getChannelAgeing() {
		List<ChannelAgeingDTO> responselist = new ArrayList<>();
		try {
			String yearstartdate = Dateformat.getCurrentyearStartdate();
			System.out.println("yearstartdate:" + yearstartdate);
			List<ChannelAgeingDTO> channelist = channelRepository.getAllAlacarteList();
			for (ChannelAgeingDTO ch : channelist) {
				List<AlacarteDaysDTO> alist = new ArrayList<>();
				int count1 = 0;
				int count2 = 0;
				int count3 = 0;
				int count4 = 0;
				int count5 = 0;
				int count6 = 0;
				int count7 = 0;
				int count8 = 0;
				int count9 = 0;
				int count10 = 0;
				int count11 = 0;

				int channelid = ch.getProductid();
				int castype = ch.getCastype();
				System.out.println("channelid:" + channelid);
				int checkcount = combopackageupdatehistoryRepository.getCountByChannelId("%," + channelid + ",%",
						is.usertype);// usertype 2 is package type
				System.out.println("checkcount::" + checkcount);
				if (checkcount > 0) {

					alist = alacartehistoryRepository.getAllDays(channelid, castype, yearstartdate);
					System.out.println("alist::" + alist.size());
					List<ComboPackageModificationDTO> cplist = combopackageupdatehistoryRepository
							.GetAllCombolist("%," + channelid + ",%", is.usertype);// usertype 2 is package type
					System.out.println("cplist::" + cplist.size());
					if (!cplist.isEmpty()) {
						for (ComboPackageModificationDTO c : cplist) {
							int rmcount = combopackageupdatehistoryRepository.getRemoveCountByChannelId(
									"%," + channelid + ",%", is.usertype, c.getLogdate(), c.getPackageid());
							System.out.println("removecount:" + rmcount);
							if (rmcount == 0) {
								if (c.getProducttype() == 1) {
									int orderid = packagesRepository.getOrderidByPackid(c.getPackageid());
									int id = packagemasterRepository.getIdByOrderidCasType(orderid, castype, is.msoid);// msoid
																														// is
																														// 1
																														// for
																														// base
																														// package

									List<AlacarteDaysDTO> baselist = alacartehistoryRepository.getBasePackAllDays(id,
											castype, yearstartdate);
									System.out.println("step 1 : " + baselist.size());
									alist.addAll(baselist);
								}
								if (c.getProducttype() == 2) {

									int orderid = addonpackRepository.getOrderIdById(c.getPackageid());
									int id = packagemasterRepository.getIdByOrderidCasType(orderid, castype,
											is.usertype);// usertype is 2 for addonpackage package
//									List<AlacarteDaysDTO> addonlist = alacartehistoryRepository.getAllDays(id, castype,
//											yearstartdate);
									List<AlacarteDaysDTO> addonlist = alacartehistoryRepository.getAllAddonDays(id,
											c.getLogdate(), yearstartdate);

									System.out.println("step 2 : " + addonlist.size());
									alist.addAll(addonlist);

								}

							} else {
								String rmdate = combopackageupdatehistoryRepository.getRemoveDate(
										"%," + channelid + ",%", is.usertype, c.getPackageid(), c.getLogdate());
								if (c.getProducttype() == 1) {
									int orderid = packagesRepository.getOrderidByPackid(c.getPackageid());
									int id = packagemasterRepository.getIdByOrderidCasType(orderid, castype, is.msoid);// msoid
																														// 1
																														// is
																														// base

									List<AlacarteDaysDTO> baselist = alacartehistoryRepository.getAllBaseDays(id,
											rmdate, castype, yearstartdate);
									System.out.println("step 3: " + baselist.size());
									alist.addAll(baselist);
								}
								if (c.getProducttype() == 2) {
									int orderid = addonpackRepository.getOrderIdById(c.getPackageid());
									int id = packagemasterRepository.getIdByOrderidCasType(orderid, castype,
											is.usertype);// usertype is 2 for addonpackage package
									List<AlacarteDaysDTO> addonlist = alacartehistoryRepository.getAllAlacarteDays(id,
											rmdate, castype, yearstartdate);
									System.out.println("step 4 : " + addonlist.size());
									alist.addAll(addonlist);

								}

							}

						}

						for (AlacarteDaysDTO al : alist) {
							// ======================================Alacarte
							// start==================================
							int j1 = Integer.valueOf(al.getDays());
							if (j1 <= 30) {
								count1 = count1 + 1;
							} else if (j1 > 30 && j1 <= 60) {
								count2 = count2 + 1;
							} else if (j1 > 60 && j1 <= 90) {
								count3 = count3 + 1;
							} else if (j1 > 90 && j1 <= 120) {
								count4 = count4 + 1;
							} else if (j1 > 120 && j1 <= 150) {
								count5 = count5 + 1;
							} else if (j1 > 150 && j1 <= 180) {
								count6 = count6 + 1;
							} else if (j1 > 180 && j1 <= 210) {
								count7 = count7 + 1;
							} else if (j1 > 210 && j1 <= 240) {
								count8 = count8 + 1;
							} else if (j1 > 240 && j1 <= 270) {
								count9 = count9 + 1;
							} else if (j1 > 270 && j1 <= 300) {
								count10 = count10 + 1;
							} else if (j1 > 300 && j1 <= 365) {
								count11 = count11 + 1;
							}
						}

					}

				} else {
					alist = alacartehistoryRepository.getAllDays(channelid, castype, yearstartdate);
					System.out.println("else alist:" + alist.size());
					int lk = 1;
					for (AlacarteDaysDTO al : alist) {

						System.out.print("days - " + al.getDays());
						System.out.println("index : " + lk);
						int j1 = Integer.valueOf(al.getDays());
						if (j1 <= 30) {
							count1 = count1 + 1;
						} else if (j1 > 30 && j1 <= 60) {
							count2 = count2 + 1;
						} else if (j1 > 60 && j1 <= 90) {
							count3 = count3 + 1;
						} else if (j1 > 90 && j1 <= 120) {
							count4 = count4 + 1;
						} else if (j1 > 120 && j1 <= 150) {
							count5 = count5 + 1;
						} else if (j1 > 150 && j1 <= 180) {
							count6 = count6 + 1;
						} else if (j1 > 180 && j1 <= 210) {
							count7 = count7 + 1;
						} else if (j1 > 210 && j1 <= 240) {
							count8 = count8 + 1;
						} else if (j1 > 240 && j1 <= 270) {
							count9 = count9 + 1;
						} else if (j1 > 270 && j1 <= 300) {
							count10 = count10 + 1;
						} else if (j1 > 300 && j1 <= 365) {
							count11 = count11 + 1;
						}
//	                        System.out.println(" count1 v: " + count1);
//	                        System.out.println(" count2 v: " + count2);
//	                        System.out.println(" count3 v: " + count3);
//	                        System.out.println(" count4 v: " + count4);
//	                        System.out.println(" count5 v: " + count5);
//	                        System.out.println(" count6 v: " + count6);
//	                        System.out.println(" count7 v: " + count7);
//	                        System.out.println(" count8 v: " + count8);
//	                    }
						lk++;
					}
				}

//				List<AlacarteDaysDTO> processedList = getalldays(alist);
//
//				if (processedList != null && processedList.size() >= 11) {
//					ch.setCount1(extractCount(processedList.get(0).getDays()));
//					ch.setCount2(extractCount(processedList.get(1).getDays()));
//					ch.setCount3(extractCount(processedList.get(2).getDays()));
//					ch.setCount4(extractCount(processedList.get(3).getDays()));
//					ch.setCount5(extractCount(processedList.get(4).getDays()));
//					ch.setCount6(extractCount(processedList.get(5).getDays()));
//					ch.setCount7(extractCount(processedList.get(6).getDays()));
//					ch.setCount8(extractCount(processedList.get(7).getDays()));
//					ch.setCount9(extractCount(processedList.get(8).getDays()));
//					ch.setCount10(extractCount(processedList.get(9).getDays()));
//					ch.setCount11(extractCount(processedList.get(10).getDays()));
//				}

				ch.setCount1(count1);
				ch.setCount2(count2);
				ch.setCount3(count3);
				ch.setCount4(count4);
				ch.setCount5(count5);
				ch.setCount6(count6);
				ch.setCount7(count7);
				ch.setCount8(count8);
				ch.setCount9(count9);
				ch.setCount10(count10);
				ch.setCount11(count11);

				System.out.println("channel ============= : " + ch.getProductname());
				System.out.println(" count1 v: " + count1);
				System.out.println(" count2 v: " + count2);
				System.out.println(" count3 v: " + count3);
				System.out.println(" count4 v: " + count4);
				System.out.println(" count5 v: " + count5);
				System.out.println(" count6 v: " + count6);
				System.out.println(" count7 v: " + count7);
				System.out.println(" count8 v: " + count8);
				responselist.add(ch);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getChannelAgeing" + e.getMessage());
		}

		return responselist;
	}

	public List<ChannelAgeingDTO> getPackageAgeing() {
		List<ChannelAgeingDTO> responselist = new ArrayList<>();
		try {
			String yearstartdate = Dateformat.getCurrentyearStartdate();
			String yearenddate = Dateformat.getCurrentyearEnddate();
			System.out.println("yearstartdate:" + yearstartdate + "yearenddate:" + yearenddate);

			List<ChannelAgeingDTO> list = channelRepository.getAllBaseList();

			for (ChannelAgeingDTO c : list) {
				List<AlacarteDaysDTO> alist = new ArrayList<>();
				int count1 = 0;
				int count2 = 0;
				int count3 = 0;
				int count4 = 0;
				int count5 = 0;
				int count6 = 0;
				int count7 = 0;
				int count8 = 0;
				int count9 = 0;
				int count10 = 0;
				int count11 = 0;

				if (c.getType() == 1) {
					alist = alacartehistoryRepository.getAllBasePackDays(c.getProductid(), yearstartdate, yearenddate);

				} else if (c.getType() == 2) {
					alist = alacartehistoryRepository.getAllAlacarteDays(c.getProductid(), yearstartdate,
							c.getCastype(), yearenddate);
				}

				List<AlacarteDaysDTO> processedList = getalldays(alist);

				if (processedList != null && processedList.size() >= 11) {
					c.setCount1(extractCount(processedList.get(0).getDays()));
					c.setCount2(extractCount(processedList.get(1).getDays()));
					c.setCount3(extractCount(processedList.get(2).getDays()));
					c.setCount4(extractCount(processedList.get(3).getDays()));
					c.setCount5(extractCount(processedList.get(4).getDays()));
					c.setCount6(extractCount(processedList.get(5).getDays()));
					c.setCount7(extractCount(processedList.get(6).getDays()));
					c.setCount8(extractCount(processedList.get(7).getDays()));
					c.setCount9(extractCount(processedList.get(8).getDays()));
					c.setCount10(extractCount(processedList.get(9).getDays()));
					c.setCount11(extractCount(processedList.get(10).getDays()));
				}
				System.out.println("channel ============= : " + c.getProductname());
				System.out.println(" count1 v: " + count1);
				System.out.println(" count2 v: " + count2);
				System.out.println(" count3 v: " + count3);
				System.out.println(" count4 v: " + count4);
				System.out.println(" count5 v: " + count5);
				System.out.println(" count6 v: " + count6);
				System.out.println(" count7 v: " + count7);
				System.out.println(" count8 v: " + count8);
				responselist.add(c);

			}

		} catch (Exception e) {
			System.out.println("Exception in getPackageAgeing:" + e.getMessage());
		}
		System.out.println("responselist:" + responselist);
		return responselist;
	}

	private int extractCount(int days) {
		try {
//	        if (daysString != null && daysString.contains(":")) {
//	            String[] parts = daysString.split(":");
//	            return Integer.parseInt(parts[1].trim());
//	        }

			return days;

		} catch (Exception e) {
			return 0;
			// log or ignore
		}

	}

	public void getChannelwisePackage() {
		try {

		} catch (Exception e) {
			System.out.println("Exception in channelwisepackage:" + e.getMessage());
		}
	}

	public List<AlacarteDaysDTO> getalldays(List<AlacarteDaysDTO> list) {
		Map<String, Integer> counts = new LinkedHashMap<>();

		// Define the ranges
		String[] ranges = { "0-30", "31-60", "61-90", "91-120", "121-150", "151-180", "181-210", "211-240", "241-270",
				"271-300", "301-365" };

		// Initialize counts
		for (String range : ranges) {
			counts.put(range, 0);
		}

		// Count how many days fall into each range
		for (AlacarteDaysDTO al : list) {

			int daysValue = al.getDays();

			if (daysValue <= 30) {
				System.out.println("counts.get" + counts.get("0-30"));
				counts.put("0-30", counts.get("0-30") + 1);
			} else if (daysValue > 30 && daysValue <= 60) {
				System.out.println("counts.get" + counts.get("31-60"));
				counts.put("31-60", counts.get("31-60") + 1);
			} else if (daysValue > 60 && daysValue <= 90) {
				System.out.println("counts.get" + counts.get("61-90"));
				counts.put("61-90", counts.get("61-90") + 1);
			} else if (daysValue > 90 && daysValue <= 120) {
				System.out.println("counts.get" + counts.get("91-120"));
				counts.put("91-120", counts.get("91-120") + 1);
			} else if (daysValue > 120 && daysValue <= 150) {
				System.out.println("counts.get" + counts.get("121-150"));
				counts.put("121-150", counts.get("121-150") + 1);
			} else if (daysValue > 150 && daysValue <= 180) {
				System.out.println("counts.get" + counts.get("151-180"));
				counts.put("151-180", counts.get("151-180") + 1);
			} else if (daysValue > 180 && daysValue <= 210) {
				System.out.println("counts.get" + counts.get("181-210"));
				counts.put("181-210", counts.get("181-210") + 1);
			} else if (daysValue > 210 && daysValue <= 240) {
				System.out.println("counts.get" + counts.get("211-240"));
				counts.put("211-240", counts.get("211-240") + 1);
			} else if (daysValue > 240 && daysValue <= 270) {
				System.out.println("counts.get" + counts.get("241-270"));
				counts.put("241-270", counts.get("241-270") + 1);
			} else if (daysValue > 270 && daysValue <= 300) {
				System.out.println("counts.get" + counts.get("271-300"));
				counts.put("271-300", counts.get("271-300") + 1);
			} else if (daysValue > 300 && daysValue <= 365) {
				System.out.println("counts.get" + counts.get("301-365"));
				counts.put("301-365", counts.get("301-365") + 1);
			}
		}

		// Prepare response list
		List<AlacarteDaysDTO> response = new ArrayList<>();
		for (String range : ranges) {
			AlacarteDaysDTO dto = new AlacarteDaysDTO();
			// Store as "range: count"
//	        dto.setDays(range + ": " + counts.get(range));
			dto.setDays(counts.get(range));
			response.add(dto);
		}
		System.out.println("response:" + response);
		return response;
	}

	public List<OverallReportDTO> getReportByWeekOfMonthAddon(int month, int year, int selectDate, int broadcasterId,
			String d1, String d2, String d3, String d4) {
		List<OverallReportDTO> packagelist = new ArrayList<>();
		try {
			String displayMonth = Dateformat.getmonth1(month);
			System.out.println("start --" + broadcasterId);
			List<AddonPackage> addonList = addonpackRepository.GetAllCasPackagesByBroadcasterid(broadcasterId);
			for (AddonPackage addon : addonList) {
				int count1 = 0, count2 = 0, count3 = 0, count4 = 0;
				int checkCount1 = 0;
				System.out.println("addon date " + d1);
				switch (selectDate) {
				case 1:
					checkCount1 = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + addon.getId() + ",%", d1, 1); // default
					// value
					// change
					if (checkCount1 > 0) {
						count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d1,
								addon.getCastype());
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + addon.getId() + ",%", d1, 1);
						for (ComboPackageModificationDTO combo : comboList) {
							Date dcv = parseDate(combo.getLogdate());
							Date pdt = parseDate(d1);

							int c1 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d1,
											dcv, pdt)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d1, dcv, pdt)
											: 0);
							count1 += c1;
						}
					} else {
						count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d1,
								addon.getCastype());

					}
					break;
				case 2:
					checkCount1 = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + addon.getId() + ",%", d2, 1); // default
					// value
					// change
					if (checkCount1 > 0) {
						count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d1,
								addon.getCastype());
						count2 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d2,
								addon.getCastype());
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + addon.getId() + ",%", d2, 1);
						for (ComboPackageModificationDTO combo : comboList) {
							Date dcv = parseDate(combo.getLogdate());
							Date pdt = parseDate(d1);
							Date pdt2 = parseDate(d2);
							int c1 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d1,
											dcv, pdt)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d1, dcv, pdt)
											: 0);
							int c2 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d2,
											dcv, pdt2)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d2, dcv, pdt2)
											: 0);
							count1 += c1;
							count2 += c2;
						}
					} else {
						count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d1,
								addon.getCastype());
						count2 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d2,
								addon.getCastype());

					}
					break;
				case 3:
					checkCount1 = combopackageupdatehistoryRepository.getCountByCombopackage("%," + addon.getId(),
							d3 + ",%", 1); // default
					// value
					// change
					if (checkCount1 > 0) {
						count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d1,
								addon.getCastype());
						count2 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d2,
								addon.getCastype());
						count3 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d3,
								addon.getCastype());

						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + addon.getId() + ",%", d3, 1);
						for (ComboPackageModificationDTO combo : comboList) {
							Date dcv = parseDate(combo.getLogdate());
							Date pdt = parseDate(d1);
							Date pdt2 = parseDate(d2);
							Date pdt3 = parseDate(d3);

							int c1 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d1,
											dcv, pdt)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d1, dcv, pdt)
											: 0);
							int c2 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d2,
											dcv, pdt2)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d2, dcv, pdt2)
											: 0);
							int c3 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d3,
											dcv, pdt3)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d3, dcv, pdt3)
											: 0);
							count1 += c1;
							count2 += c2;
							count3 += c3;

						}
					} else {
						count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d1,
								addon.getCastype());
						count2 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d2,
								addon.getCastype());
						count3 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d3,
								addon.getCastype());

					}
					break;

				case 4:
					checkCount1 = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + addon.getId() + ",%", d4, 1); // default
					// value
					// change
					if (checkCount1 > 0) {
						count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d1,
								addon.getCastype());
						count2 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d2,
								addon.getCastype());
						count3 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d3,
								addon.getCastype());
						count4 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d4,
								addon.getCastype());

						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + addon.getId() + ",%", d4, 1);
						for (ComboPackageModificationDTO combo : comboList) {
							Date dcv = parseDate(combo.getLogdate());
							Date pdt = parseDate(d1);
							Date pdt2 = parseDate(d2);
							Date pdt3 = parseDate(d3);
							Date pdt4 = parseDate(d4);

							int c1 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d1,
											dcv, pdt)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d1, dcv, pdt)
											: 0);
							int c2 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d2,
											dcv, pdt2)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d2, dcv, pdt2)
											: 0);
							int c3 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d3,
											dcv, pdt3)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d3, dcv, pdt3)
											: 0);
							int c4 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), addon.getCastype(), d4,
											dcv, pdt4)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													addon.getCastype(), d4, dcv, pdt4)
											: 0);
							count1 += c1;
							count2 += c2;
							count3 += c3;
							count4 += c4;
						}
					} else {
						count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d1,
								addon.getCastype());
						count2 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d2,
								addon.getCastype());
						count3 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d3,
								addon.getCastype());
						count4 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(addon.getPid(), d4,
								addon.getCastype());
					}
					break;
				}

				// Create a new OverallReportDTO instance for each AddonPackage
				OverallReportDTO ovb = new OverallReportDTO();
				ovb.setW1(count1);
				ovb.setW2(count2);
				ovb.setW3(count3);
				ovb.setW4(count4);
				ovb.setAvg((count1 + count2 + count3 + count4) / 4);
				ovb.setCasproductid(addon.getOrder_id());
				ovb.setProductname(addon.getAddon_package_name());
				System.out.println("addon pacakge name  00" + addon.getAddon_package_name());
				ovb.setCasname(addon.getCasname());
				ovb.setCastype(addon.getCastype());
				ovb.setMonthyear(displayMonth);
				// Add the newly created OverallReportDTO to the list
				packagelist.add(ovb);
			}
		} catch (Exception e) {
			System.err.println("Error in MonthEndReportService getReportByWeekOfMonth: " + e.getMessage());
		}
		return packagelist;
	}

	public List<OverallReportDTO> getReportByWeekOfMonthAlacarte(int month, int year, int selectDate, int broadcasterId,
			String d1, String d2, String d3, String d4) {
		List<OverallReportDTO> alacartepackagelist = new ArrayList<>();
		try {
			String edate = Dateformat.GetDateUsingMonthNumberByEndDate(year, month);
			String displayMonth = Dateformat.getmonth1(month);
			List<channel> alacarteList = channelRepository.GetAllCasChannelByBroadcasterId(broadcasterId);

			for (channel alacarte : alacarteList) {
				System.out.println("alacarte name --" + alacarte.getChannelname());
				int count1 = 0, count2 = 0, count3 = 0, count4 = 0;

				int checkCount = 0;

				switch (selectDate) {
				case 1:
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + alacarte.getChannelid() + ",%", d1, 2); // default value
																									// change
					if (checkCount > 0) {
						count1 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d1,
								alacarte.getCastype());

						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + alacarte.getChannelid() + ",%", d1, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							Date dcv = parseDate(combo.getLogdate());
							Date pdt = parseDate(d1);

							int c1 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d1,
											dcv, pdt)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d1, dcv, pdt)
											: 0);
							count1 += c1;
						}
					} else {
						count1 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d1,
								alacarte.getCastype());
					}
					break;
				case 2:
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + alacarte.getChannelid() + ",%", d2, 2); // default value
																									// change
					if (checkCount > 0) {
						count1 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d1,
								alacarte.getCastype());
						count2 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d2,
								alacarte.getCastype());
						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + alacarte.getChannelid() + ",%", d2, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							Date dcv = parseDate(combo.getLogdate());
							Date pdt = parseDate(d1);
							Date pdt2 = parseDate(d2);
							int c1 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d1,
											dcv, pdt)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d1, dcv, pdt)
											: 0);
							int c2 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d2,
											dcv, pdt2)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d2, dcv, pdt2)
											: 0);
							count1 += c1;
							count2 += c2;
						}
					} else {
						count1 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d1,
								alacarte.getCastype());
						count2 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d2,
								alacarte.getCastype());

					}
					break;
				case 3:
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + alacarte.getChannelid() + ",%", d3, 2); // default value
																									// change
					if (checkCount > 0) {
						count1 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d1,
								alacarte.getCastype());
						count2 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d2,
								alacarte.getCastype());
						count3 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d3,
								alacarte.getCastype());

						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + alacarte.getChannelid() + ",%", d3, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							Date dcv = parseDate(combo.getLogdate());
							Date pdt = parseDate(d1);
							Date pdt2 = parseDate(d2);
							Date pdt3 = parseDate(d3);

							int c1 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d1,
											dcv, pdt)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d1, dcv, pdt)
											: 0);
							int c2 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d2,
											dcv, pdt2)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d2, dcv, pdt2)
											: 0);
							int c3 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d3,
											dcv, pdt3)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d3, dcv, pdt3)
											: 0);
							count1 += c1;
							count2 += c2;
							count3 += c3;

						}
					} else {
						count1 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d1,
								alacarte.getCastype());
						count2 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d2,
								alacarte.getCastype());
						count3 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d3,
								alacarte.getCastype());

					}
					break;
				case 4:
					checkCount = combopackageupdatehistoryRepository
							.getCountByCombopackage("%," + alacarte.getChannelid() + ",%", d4, 2); // default value
																									// change
					if (checkCount > 0) {
						count1 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d1,
								alacarte.getCastype());
						count2 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d2,
								alacarte.getCastype());
						count3 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d3,
								alacarte.getCastype());
						count4 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d4,
								alacarte.getCastype());

						List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
								"%," + alacarte.getChannelid() + ",%", d4, 2);
						for (ComboPackageModificationDTO combo : comboList) {
							Date dcv = parseDate(combo.getLogdate());
							Date pdt = parseDate(d1);
							Date pdt2 = parseDate(d2);
							Date pdt3 = parseDate(d3);
							Date pdt4 = parseDate(d4);

							int c1 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d1,
											dcv, pdt)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d1, dcv, pdt)
											: 0);
							int c2 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d2,
											dcv, pdt2)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d2, dcv, pdt2)
											: 0);
							int c3 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d3,
											dcv, pdt3)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d3, dcv, pdt3)
											: 0);
							int c4 = combo.getProducttype() == 1
									? getBasePackageCountWithoutRemove(combo.getPackageid(), alacarte.getCastype(), d4,
											dcv, pdt3)
									: (checkIsDBO(combo.getPackageid()) != 0
											? getAddonPackageCountWithoutRemove(combo.getPackageid(),
													alacarte.getCastype(), d4, dcv, pdt4)
											: 0);
							count1 += c1;
							count2 += c2;
							count3 += c3;
							count4 += c4;

						}
					} else {
						count1 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d1,
								alacarte.getCastype());
						count2 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d2,
								alacarte.getCastype());
						count3 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d3,
								alacarte.getCastype());
						count4 = alacartehistoryRepository.getAlacarteCount(alacarte.getChannelid(), d4,
								alacarte.getCastype());

					}
					break;
				}

				OverallReportDTO ovb = new OverallReportDTO();

				ovb.setW1(count1);
				ovb.setW2(count2);
				ovb.setW3(count3);
				ovb.setW4(count4);
				ovb.setAvg(count1);
				ovb.setCasproductid(alacarte.getChannelid());
				ovb.setProductname(alacarte.getChannelname());
				ovb.setCasname(alacarte.getCasname());
				ovb.setCastype(alacarte.getCastype());
				alacartepackagelist.add(ovb);

			}

		} catch (Exception e) {
			System.err.println("Error in MonthEndReportService getReportByWeekOfMonth: " + e.getMessage());
		}
		return alacartepackagelist;
	}

	public List<OverallReportDTO> getReportList(int month, int year, int selectDate, int broadcasterId, int type,
			boolean casgrouped, String d1, String d2, String d3, String d4, boolean isdbo, int reporttype) {
		List<OverallReportDTO> content = new ArrayList<>();
		try {

			String displayMonth = Dateformat.getmonth1(month);
			List<OverallReportDTO> alacarteList = getReportByAddonwise(month, year, broadcasterId, type, casgrouped);
			System.out.println("d1 date " + d4);
			for (OverallReportDTO ovb : alacarteList) {
				System.out
						.println("alacarte name --" + ovb.getProductname() + "cas product id " + ovb.getCasproductid());
				int count1 = 0, count2 = 0, count3 = 0, count4 = 0;
				int checkCount = 0;
				int orderid = 0;

				checkCount = combopackageupdatehistoryRepository
						.getCountByCombopackage("%," + ovb.getCasproductid() + ",%", d4, 2); // default
				// value
				// change
				System.out.println("check count " + checkCount);
				if (checkCount > 0) {
					List<ComboPackageModificationDTO> comboList = combopackageupdatelist(
							"%," + ovb.getCasproductid() + ",%", d4, 2);
//					List<OverallReportDTO> plst 	= new ArrayList<>();
					int broadcaster_id = 0;
					for (ComboPackageModificationDTO combo : comboList) {
						List<OverallReportDTO> plst = new ArrayList<>();
						int refid = combo.getProducttype() == 1
								? packagesRepository.findOrderidByPackageid(combo.getPackageid())
								: addonpackRepository.findOrderidById(combo.getPackageid());
						broadcaster_id = combo.getProducttype() == 1 ? 0
								: addonpackRepository.findBroadcasterIdByPackageid(combo.getPackageid());
						if ((isdbo && broadcaster_id == 0) || !isdbo) {
							System.out.println("333333333333333333" + refid + "type  " + type + "  castype "
									+ ovb.getCastype() + "month " + month + "  year" + year);
							OverallReportDTO addonlist = getReportByChannelwiseOverall(month, year, refid,
									combo.getProducttype(), ovb.getCastype(), casgrouped);
							System.out.println("addonlist:" + addonlist);
							if (addonlist != null) {
								if (addonlist.getCasproductid() != 0) {

									plst.add(addonlist);

								}
							}

						}
						System.out.println("testing*********:" + plst);
						if (!plst.isEmpty()) {
							if (ovb.getPackageDetails() == null) {
								ovb.setPackageDetails(new ArrayList<OverallReportDTO>()); // Initialize packageDetails
																							// if null
							}
							ovb.getPackageDetails().addAll(plst); // Add all items
						}
					}

					System.out.println("finalpackagedetails*********:" + ovb.getPackageDetails());
				}

//				ovb.setW1(count1);
//				ovb.setW2(count2);
//				ovb.setW3(count3);
//				ovb.setW4(count4);
				ovb.setCasname(getCasName(ovb.getCastype()));
				content.add(ovb);
			}

		} catch (Exception e) {
			System.out.println("exception in report list " + e.getMessage());
		}
		return content;
	}

	public List<OverallReportDTO> getReportByAddonCasewise(int month, int year, int broadcasterId, int type,
			int castype, boolean casgrouped) {
		List<OverallReportDTO> packagelist = new ArrayList<>();
		try {
			if (casgrouped) {
				if (castype == 0) {
					packagelist = packagemasterRepository.getpackagelistGroupwise(month, year, broadcasterId, type); // 1
				} else {
					packagelist = packagemasterRepository.getpackagelistGroupCasewise(month, year, broadcasterId, type,
							castype); // 1 means addon

				}
			} else {
				if (castype == 0) {
					packagelist = packagemasterRepository.getpackagelistCombined(month, year, broadcasterId, type); // 1
				} else {
					packagelist = packagemasterRepository.getpackagelistCombinedCasewise(month, year, broadcasterId,
							type, castype); // 1 means addon

				}
			}

		} catch (Exception e) {
			System.err.println("Error in MonthEndReportService getReportByWeekOfMonth: " + e.getMessage());
		}
		return packagelist;
	}

	public List<ComboPackageModificationDTO> combopackageupdatelist(String id, String date, int type) {
		List<ComboPackageModificationDTO> comboList = new ArrayList<>();
		try {
			comboList = combopackageupdatehistoryRepository.GetAllPackageIdbyReferenceId(id, date, type);

		} catch (Exception e) {
			System.out.println("exception in combo list" + e.getMessage());
		}
		return comboList;
	}

	public OverallReportDTO getReportByAddonwiseOverall(int month, int year, int refid, int type, int castype,
			boolean casgrouped) {
		OverallReportDTO packagelist = new OverallReportDTO();
		System.out.println("overall data get --");
		try {
			if (casgrouped) {
				packagelist = packagemasterRepository.getaddonwiseGrouped(month, year, refid, type, castype); // 1 means
																												// addon
			} else {
				packagelist = packagemasterRepository.getaddonwiseCombined(month, year, refid, type); // 1 means addon

			}
		} catch (Exception e) {
			System.err.println("Error in MonthEndReportService getReportByWeekOfMonth: " + e.getMessage());
		}
		return packagelist;
	}

	public OverallReportDTO getReportByChannelwiseOverall(int month, int year, int refid, int type, int castype,
			boolean casgrouped) {
		OverallReportDTO packagelist = new OverallReportDTO();
		System.out.println("overall data get --");
		try {
			if (casgrouped) {
				packagelist = packagemasterRepository.getChannelwiseGrouped(month, year, refid, type, castype); // 1
																												// means
																												// addon
			} else {
				packagelist = packagemasterRepository.getChannelwiseCombined(month, year, refid, type); // 1 means addon

			}
		} catch (Exception e) {
			System.err.println("Error in MonthEndReportService getReportByWeekOfMonth: " + e.getMessage());
		}
		return packagelist;
	}

	private Date parseDate(String dateStr) {
		try {
			return new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
		} catch (ParseException e) {
			throw new RuntimeException("Error parsing date: " + dateStr, e);
		}
	}

	private int getBasePackageCountWithoutRemove(int packageId, int castype, String d1, Date dcv, Date pdt) {
		int count = 0;
		try {
			if (dcv.before(pdt)) {
				int orderid = packagesRepository.findOrderidByPackageid(packageId);
				PackageMaster pm = packagemasterRepository.GetByReferenceIdbytypename(orderid, 1, castype);
				count = subscriberpackagehistoryRepository.getbasepackagecount(pm.getId(), d1);
			}
		} catch (Exception e) {
			System.out.println("exception e" + e.getMessage());
		}
		return count;
	}

	private int getAddonPackageCountWithoutRemove(int packageId, int castype, String d1, Date dcv, Date pdt) {
		int count = 0;
		try {
			if (dcv.before(pdt)) {
				int orderid = addonpackRepository.findOrderidById(packageId);
				PackageMaster pm = packagemasterRepository.GetByReferenceIdbytypename(orderid, 2, castype);
				count = subscriberaddonpackhistoryRepository.getAddOnPackageCount(pm.getId(), d1, castype);
			}
		} catch (Exception e) {
			System.out.println("exception e" + e.getMessage());
		}
		return count;
	}

	private int checkIsDBO(int id) {
		int isdbo = 0;
		try {
			isdbo = addonpackRepository.checkisDBO(id);
		} catch (Exception e) {
			System.out.println("exception in dpo " + e.getMessage());
		}
		return isdbo;
	}

	public String getBroadcasterName(int id) {
		String broadcastername = "";
		try {

			broadcastername = broadcasterRepository.findBroadcasternameById(id);
			System.out.println("broadcastername--" + broadcastername);

		} catch (Exception e) {
			System.out.println("Error retrieving broadcaster name for type: " + id);
		}
		return broadcastername;
	}

	public String getChannellistByBroadcasterId(int broadcasterid) {
		String channellist = "";
		try {

			channellist = channelRepository.getChannelListByBroadcasterId(broadcasterid);

		} catch (Exception e) {
			System.out.println("Exception in common class get channellist addon packageid:" + e.getMessage());
		}
		return channellist;
	}

	public String getChannellistwiseReference_id(String channellist) {
		String referenceid = "";
		try {

			referenceid = combopackageRepository.getChannellistwiseReference_id(channellist);

		} catch (Exception e) {
			System.out.println("Exception in common class get channellist addon packageid:" + e.getMessage());
		}
		return referenceid;
	}

	public String getChannelNameByRefId(String refid) {
		String channellist = "";
		try {
			refid = refid.replaceAll(",$", "");

			channellist = channelRepository.getChannelNameByRefId(refid);

		} catch (Exception e) {
			System.out.println("Exception in common class get channellist addon packageid:" + e.getMessage());
		}
		return channellist;
	}

	public String getAddonchannellist(String addonname) {
		String channellist = "";
		try {

			channellist = addonpackRepository.addonpackagelist("%" + addonname + "%");
			channellist = channellist != null ? channellist : "0";

		} catch (Exception e) {
			System.out.println("Exception in common class get getAddonchannellist:" + e.getMessage());
		}
		return channellist;
	}

	public String FindCommonElements(String[] arr1, String[] arr2) {
		String s1 = "";
		// create hashsets
		Set<String> set1 = new HashSet<>();
		Set<String> set2 = new HashSet<>();

		// Adding elements from array1
		for (String i : arr1) {
			set1.add(i);
		}

		// Adding elements from array2
		for (String i : arr2) {
			set2.add(i);
		}

		// use retainAll() method to
		// find common elements
		set1.retainAll(set2);
		s1 = String.join(",", set1);
		System.out.println("s1*****" + s1);
		return s1;
	}

	public PackageInformation getPerDayAmountSublcogroup(int lcogroupid, int packid, int days) {
		PackageInformation result = new PackageInformation();

		try {
			result = packagemasterRepository.getPerDayAmountUnderSublcoGroup(lcogroupid, packid);
			double subcommission_value = 0;
			double mso_amount = 0;
			double customer_amount = 0;
			if (result != null) {

				subcommission_value = result.getSublcocommission();
				if (result.isIspercentage()) {
					// 300
					subcommission_value = (result.getCustomeramount().doubleValue() / 100)
							* result.getSublcocommission();

					mso_amount = (result.getCustomeramount().doubleValue() - subcommission_value) / 30;

				} else {
					mso_amount = (result.getCustomeramount().doubleValue() - subcommission_value) / 30;

				}
				customer_amount = result.getCustomeramount().doubleValue() / 30;
				subcommission_value = subcommission_value / 30;
				result.setDays(days);
				result.setCustomeramount(BigDecimal.valueOf(customer_amount));
				result.setMsoamount(BigDecimal.valueOf(mso_amount));
				result.setSublcocommission(subcommission_value);

			}
		} catch (Exception e) {
			System.out.println("Exception in common class getPerDayAmountSublcogroup:" + e.getMessage());
		}
		System.out.println("getpacageinformation*************:" + packid + days + "object");
		return result;
	}

	public List<OverallReportDTO> getbroadcasterReportCasewise(int month, int year, int selectDate, int broadcasterid,
			int producttype, int reporttype, int castype) {

		List<OverallReportDTO> PackList = new ArrayList<>();
		String sdate = "";
		String s1date = "";
		String s2date = "";
		String s3date = "";

		// Calculate dates
		sdate = calculateDate(year, month, 7);
		if (selectDate >= 2)
			s1date = calculateDate(year, month, 14);
		if (selectDate >= 3)
			s2date = calculateDate(year, month, 21);
		if (selectDate == 4)
			s3date = calculateDate(year, month, 28);

		switch (reporttype) {
		case 0:
			if (producttype == 2) {
				PackList = getReportByAddonCasewise(month, year, broadcasterid, producttype, castype, true);
			} else {
				PackList = getReportByGroupedCombined(month, year, selectDate, broadcasterid, producttype, true, sdate,
						s1date, s2date, s3date, castype);
			}

			break;
		case 1:
			if (producttype == 2) {

				PackList = getReportByAddonwiseGrouped(month, year, selectDate, broadcasterid, producttype, sdate,
						s1date, s2date, s3date, castype);
				PackList.sort(getComparator(selectDate));

			} else {
				PackList = getReportByAlacartewiseGrouped(month, year, selectDate, broadcasterid, producttype, sdate,
						s1date, s2date, s3date, castype);

			}

			break;
		default:

		}

		return PackList;
	}

	public List<OverallReportDTO> getReportByAlacartewiseGrouped(int month, int year, int selectDate, int broadcasterId,
			int type, String d1, String d2, String d3, String d4, int castype) {
		List<OverallReportDTO> alacartelist = new ArrayList<>();
		try {

			String displayMonth = Dateformat.getmonth1(month);
			if (castype == 0) {
				alacartelist = packagemasterRepository.getAddonlist(broadcasterId, type);
			} else {
				alacartelist = packagemasterRepository.getAddonlistCaswise(broadcasterId, type, castype);
			}

			for (OverallReportDTO ovb : alacartelist) {

				int count = 0;
				int count1 = 0;
				int count2 = 0;
				int count3 = 0;
				int avg = 0;
				switch (selectDate) {
				case 1:
					count = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d1, ovb.getCastype());
					ovb.setW1(count);
					ovb.setAvg(count);
					break;
				case 2:
					count = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d1, ovb.getCastype());
					count1 = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d2, ovb.getCastype());
					ovb.setW1(count);
					ovb.setW2(count1);
					avg = (count + count1) / 2;
					ovb.setAvg(avg);
					break;
				case 3:
					count = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d1, ovb.getCastype());
					count1 = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d2, ovb.getCastype());
					count2 = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d3, ovb.getCastype());
					ovb.setW1(count);
					ovb.setW2(count1);
					ovb.setW3(count2);
					avg = (count + count1 + count2) / 3;
					ovb.setAvg(avg);
					break;
				case 4:
					count = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d1, ovb.getCastype());
					count1 = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d2, ovb.getCastype());
					count2 = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d3, ovb.getCastype());
					count3 = alacartehistoryRepository.getAlacarteCount(ovb.getCasproductid(), d4, ovb.getCastype());

					ovb.setW1(count);
					ovb.setW2(count1);
					ovb.setW3(count2);
					ovb.setW4(count3);
					avg = (count + count1 + count2 + count3) / 4;
					ovb.setAvg(avg);
//      
					break;
				default:
					break;
				}

//				alacartelist.add(ovb);

			}

		} catch (Exception e) {
			System.err.println("Error in MonthEndReportService getReportByWeekOfMonth: " + e.getMessage());
		}
		return alacartelist;
	}

	private Comparator<OverallReportDTO> getComparator(int selectDate) {
		return (p1, p2) -> {
			switch (selectDate) {
			case 4:
				return Integer.compare(p2.getW4(), p1.getW4());
			case 3:
				return Integer.compare(p2.getW3(), p1.getW3());
			case 2:
				return Integer.compare(p2.getW2(), p1.getW2());
			default:
				return Integer.compare(p2.getW1(), p1.getW1());
			}
		};
	}

	public List<RechargeLogDTO> CalculateGST(List<RechargeLogDTO> list, int type) {
		System.out.println("this api called");
		List<RechargeLogDTO> includegst = new ArrayList<>();
		try {
			includegst = list;
			double recharge = 0, detection = 0, total = 0, cash = 0, online = 0;
			for (RechargeLogDTO rl : includegst) {
				if (type != 3) {
					if (rl.getTransactiongroupname().equals("RECHARGE")) {

//                 if (rl.getTransactiongrouptype() == 1) {
						recharge += rl.getTotal();
						if (rl.getTransactionid() != null) {
							online += rl.getTotal();
						} else {
							cash += rl.getTotal();
						}
					} else {
						detection += rl.getTotal();
					}
					total += rl.getTotal();
				} else {
					if (rl.getTransactiongroupname().equals("RECHARGE")) {

//                 if (rl.getTransactiongrouptype() == 1) {
						recharge += rl.getTotal();
						if (rl.getTransactionid() != null) {
							online += rl.getTotal();
						} else {
							cash += rl.getTotal();
						}
					} else {
						detection += rl.getTotal();
					}
					total = recharge - detection;
				}
				System.out.println("recharge  " + recharge + " deduction " + detection + "  total " + total);
				rl.setRecharge(recharge);
				rl.setCash(cash);
				rl.setOnline(online);
				rl.setDetection(detection);
				rl.setAmount(BigDecimal.valueOf(total));
//			 includegst.add(rl);

			}

		} catch (Exception e) {
			System.out.println("Exception in common class get cancel product details:" + e.getMessage());
		}
		return list;

	}

	public List<OverallReportDTO> getReportByAddonwiseGrouped(int month, int year, int selectDate, int broadcasterId,
			int type, String d1, String d2, String d3, String d4, int castype) {
		List<OverallReportDTO> addonlist = new ArrayList<>();
		try {

			String displayMonth = Dateformat.getmonth1(month);
			if (castype == 0) {
				addonlist = packagemasterRepository.getpackagelistCaswise(broadcasterId, type, castype);
			} else {
				addonlist = packagemasterRepository.getpackagelist(broadcasterId, type);
			}

			for (OverallReportDTO ovb : addonlist) {
				ovb.setCasname(getCasName(ovb.getCastype()));

				int count = 0;
				int count1 = 0;
				int count2 = 0;
				int count3 = 0;
				int avg = 0;
				switch (selectDate) {
				case 1:
					count = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d1,
							ovb.getCastype());
					ovb.setW1(count);
					ovb.setAvg(count);
					break;
				case 2:
					count = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d1,
							ovb.getCastype());
					count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d2,
							ovb.getCastype());
					ovb.setW1(count);
					ovb.setW2(count1);
					avg = (count + count1) / 2;
					ovb.setAvg(avg);
					break;
				case 3:
					count = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d1,
							ovb.getCastype());
					count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d2,
							ovb.getCastype());
					count2 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d3,
							ovb.getCastype());
					ovb.setW1(count);
					ovb.setW2(count1);
					ovb.setW3(count2);
					avg = (count + count1 + count2) / 3;
					ovb.setAvg(avg);
					break;
				case 4:
					count = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d1,
							ovb.getCastype());
					count1 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d2,
							ovb.getCastype());
					count2 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d3,
							ovb.getCastype());
					count3 = subscriberaddonpackhistoryRepository.getAddOnPackageCount(ovb.getCasproductid(), d4,
							ovb.getCastype());

					ovb.setW1(count);
					ovb.setW2(count1);
					ovb.setW3(count2);
					ovb.setW4(count3);
					avg = (count + count1 + count2 + count3) / 4;
					ovb.setAvg(avg);
//      
					break;
				default:
					break;
				}

				ovb.setCasname(getCasName(ovb.getCastype()));
//				addonlist.add(ovb);

			}

		} catch (Exception e) {
			System.err.println(
					"Excetion  in common class MonthEndReportService getReportByWeekOfMonth: " + e.getMessage());
		}
		return addonlist;
	}

	public PackagesDTO getPackageDetais(int packageid) {
		PackagesDTO pack = new PackagesDTO();
		try {
			pack = packagesRepository.getPackageDetailsById(packageid);
			int count1 = combopackageRepository.getComboCountByPackidPackagetype(pt.basetype, pack.getPackageid());
			int count2 = combopackageRepository.getComboCountByPackidPackagetype(pt.addontype, pack.getPackageid());
			int count3 = channelRepository.getcountbyFtachanlist(pack.getChannellist(), is.initial_integer_value);// ftachannels
			int count4 = channelRepository.getcountbychanlist(pack.getChannellist(), is.initial_integer_value);
			pack.setCount1(count1);
			pack.setCount2(count2);
			pack.setCount3(count3);
			pack.setCount4(count4);

		} catch (Exception e) {
			System.err.println("Exception in common class getPackageDetais: " + e.getMessage());
		}
		return pack;
	}

	public List<AddonPackDTO> getAddonDetais(String addon) {
		List<AddonPackDTO> addpack = new ArrayList<>();
		try {
			addpack = addonpackRepository.getAddonPackDetails(addon);

			for (AddonPackDTO a : addpack) {
				List<channel> temp = new ArrayList<>();
				String channel[] = {};
				if (a.getAddonchannellist() != null && !a.getAddonchannellist().isEmpty()) {
					channel = a.getAddonchannellist().split(",");
					System.out.println("addochanlist:" + a.getAddonchannellist());
				} else {
					System.out.println("No channels found for Addon: " + a.getAddonchannellist());
				}
				System.out.println("count:" + channel + "count***0" + channel.length);
				for (String s : channel) {
					try {

						channel chan = channelRepository.getchannelId(Integer.parseInt(s));
						if (chan != null) {
							temp.add(chan);
						}
					} catch (NumberFormatException e) {
						System.err.println("Invalid channel ID format: " + s);
					}
				}

				a.setAddonchannelname(temp);
				if (a.getAddonchannellist() != null && !a.getAddonchannellist().equals("0")) {
					a.setCount(channel.length);
				} else {
					a.setCount(0); // If no valid channels, count should be 0
				}

			}

		} catch (Exception e) {
			System.err.println("Exception in common class addpack: " + e.getMessage());
		}
		return addpack;
	}

	public List<AddonPackDTO> getAddonlistByCastype(int castype) {
		List<AddonPackDTO> addonlist = new ArrayList<>();
		try {

			addonlist = addonpackRepository.getAddonListByCastype(castype);
			for (AddonPackDTO a : addonlist) {
				List<ChannelDTO> cha = new ArrayList<>();
				if ((!a.getAddonchannellist().isEmpty()) && (a.getAddonchannellist().length() > 0)) {

					String addonchan = a.getAddonchannellist().endsWith(",")
							? a.getAddonchannellist().substring(0, a.getAddonchannellist().length() - 1)
							: a.getAddonchannellist();

					if (addonchan.length() > 0) {
						cha = channelRepository.getchanneldetails(addonchan);

						a.setChannellist(cha);
					}
				}

			}

		} catch (Exception e) {
			System.err.println("Exception in common class getAddonlistByCastype: " + e.getMessage());
		}
		return addonlist;
	}

	public List<PackagesDTO> getBaselistByCastype(int castype) {
		List<PackagesDTO> baselist = new ArrayList<>();
		try {

			baselist = packagesRepository.getBaselistByCastype(castype);
			System.out.println("baselist:" + baselist.size());
			for (PackagesDTO p : baselist) {
				List<ChannelDTO> cha = new ArrayList<>();
				System.out.println("commonclass:" + p.getChannellist());
				if ((!p.getChannellist().isEmpty()) && (p.getChannellist().length() > 0)
						&& p.getChannellist() != null) {

					String base = p.getChannellist().endsWith(",")
							? p.getChannellist().substring(0, p.getChannellist().length() - 1)
							: p.getChannellist();

					if (base.length() > 0) {
						cha = channelRepository.getchanneldetails(base);
						p.setChannellistname(cha);
					}

				}

			}

		} catch (Exception e) {
			System.err.println("Exception in common class getBaselistByCastype: " + e.getMessage());
		}
		return baselist;
	}

//	public List<AddonPackDTO> getAllAddonDetails(String id) {
//		List<AddonPackDTO> list = new ArrayList<>();
//		try {
//			list = addonpackRepository.getAllAddonDetails(id);
//			for (AddonPackDTO a : list) {
//				List<ChannelDTO> cha = new ArrayList<>();
//				if ((!a.getAddonchannellist().isEmpty()) && (a.getAddonchannellist().length() > 0)) {
//
//					String addonchan = a.getAddonchannellist().endsWith(",")
//							? a.getAddonchannellist().substring(0, a.getAddonchannellist().length() - 1)
//							: a.getAddonchannellist();
//
//					if (addonchan.length() > 0) {
//						cha = channelRepository.getchanneldetails(addonchan);
//						a.setChannellist(cha);
//					}
//				}
//
//			}
//
//		} catch (Exception e) {
//			System.err.println("Exception in common class getallAddonDetails: " + e.getMessage());
//		}
//		return list;
//	}

	public List<RechargeLogHistoryDTO> getRechargeReport(String fromdate, String todate, int session, String userAgent,
			String role, int operatorId, String smartcard, int retailerId, String checkdummyareacusno, int subid,
			int groupid) {
		List<RechargeLogHistoryDTO> listContent = null;
		try {
			System.out.println("user_agent is " + userAgent);
			boolean isreception = role.equals(pt.reception);

			if (session == 3) {
				listContent = getRechargeLogdetailsByDateOpid(fromdate, todate, operatorId, groupid);
			} else if (session == 4)// subscriber portal
			{

				if (subid != 0 && operatorId != 0) {

					if (groupid == 0) {
						listContent = rechargelogRepository.getReLogAllByOperatorSubidFromdateTodate(fromdate, todate,
								operatorId, subid);
					} else {

						listContent = rechargelogRepository.getReLogAllByOperatorSubidFromdateTodateTgroup(fromdate,
								todate, operatorId, subid, groupid);

					}

				} else if (!smartcard.equals("0") && subid == 0) {
					subid = smartcardallocationRepository.getBySmartcard(smartcard).getSubid();
					operatorId = smartcardallocationRepository.getBySmartcard(smartcard).getOperatorid();

					if (groupid == 0) {
						listContent = rechargelogRepository.getReLogAllByOperatorSubidFromdateTodate(fromdate, todate,
								operatorId, subid);
					} else {
						listContent = rechargelogRepository.getReLogAllByOperatorSubidFromdateTodateTgroup(fromdate,
								todate, operatorId, subid, groupid);
					}

				} else {

					if (groupid == 0) {
						listContent = rechargelogRepository.getSubReLogAllByOperatorFromdateTodate(fromdate, todate,
								operatorId);
					} else {
						listContent = rechargelogRepository.getSubReLogAllByOperatorFromdateTodateTgroup(fromdate,
								todate, operatorId, groupid);

					}
				}

				System.out.println("result:" + listContent);
			}

			else {
				if ("4".equals(userAgent)) {
					if (isreception && retailerId > 0) {
						if (groupid == 0) {
							listContent = rechargelogRepository.getReLogReceptionByFromdateTodateOpidRetailer(fromdate,
									todate, operatorId, retailerId);
						} else {

							listContent = rechargelogRepository.getReLogReceptionByFromdateTodateOpidRetailerTgroup(
									fromdate, todate, operatorId, retailerId, groupid);

						}

					} else if (retailerId > 0) {

						if (groupid == 0) {
							listContent = rechargelogRepository.getReLogAllByFromdateTodateOpidRetailer(fromdate,
									todate, operatorId, retailerId);

						} else {
							listContent = rechargelogRepository.getReLogAllByFromdateTodateOpidRetailerTgroup(fromdate,
									todate, operatorId, retailerId, groupid);

						}

					} else if (retailerId == 0 && operatorId == 0 && "Reception".equalsIgnoreCase(role)) {

						if (groupid == 0) {
							listContent = rechargelogRepository.getReLogReceptionByFromdateTodate(fromdate, todate);
						} else {
							listContent = rechargelogRepository.getReLogReceptionByFromdateTodateTgroup(fromdate,
									todate, groupid);
						}

					} else if (retailerId == 0 && operatorId == 0) {
						if (groupid == 0) {
							listContent = rechargelogRepository.getReLogAllByFromdateTodate(fromdate, todate);
						} else {
							listContent = rechargelogRepository.getReLogAllByFromdateTodateTgroup(fromdate, todate,
									groupid);
						}

					} else if ("Reception".equalsIgnoreCase(role) && retailerId == 0) {

						if (groupid == 0) {
							listContent = rechargelogRepository.getReLogReceptionByOperatorFromdateTodate(fromdate,
									todate, operatorId);
						} else {

							listContent = rechargelogRepository.getReLogReceptionByOperatorFromdateTodateTgroup(
									fromdate, todate, operatorId, groupid);

						}

					} else if (retailerId == 0) {

						if (groupid == 0) {

							listContent = rechargelogRepository.getReLogAllByOperatorFromdateTodate(fromdate, todate,
									operatorId);
						} else {

							listContent = rechargelogRepository.getReLogAllByOperatorFromdateTodateTgroup(fromdate,
									todate, operatorId, groupid);
						}

					}
				} else {
					listContent = getRechargeOperatorAndSmartcardWise(fromdate, todate, operatorId, userAgent,
							retailerId, isreception, smartcard, groupid);
				}
			}

			System.out.println("list content size: " + listContent.size());
			System.out.println("list content " + listContent);
		} catch (Exception e) {
			System.out.println("getReport for recharge history smartcard: " + e.getMessage());
		}

		return getRechargeLogDetails(listContent, operatorId, fromdate, todate, retailerId, userAgent);
	}

	public List<RechargeLogHistoryDTO> getRechargeLogDetails(List<RechargeLogHistoryDTO> listcontent, int operatorid,
			String fromdate, String todate, int retailerid, String useragent) {
		try {
			List<RechargeLogHistoryDTO> transactions = new ArrayList<>(listcontent); // Create a modifiable copy

			BigDecimal totalCredit = transactions.stream().map(RechargeLogHistoryDTO::getCreditamount)
					.filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);

			BigDecimal totalDebit = transactions.stream().map(RechargeLogHistoryDTO::getDebitamount)
					.filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);

			// Create a total row
			RechargeLogHistoryDTO totalRow = new RechargeLogHistoryDTO();

			totalRow.setExtra2(""); // or "TOTAL"
			totalRow.setType(0);
			totalRow.setPackageid(0);

			totalRow.setExtra1("");

			totalRow.setComment("");
			totalRow.setAreaname("");

			totalRow.setAddress("");
			totalRow.setExtra3("");

			totalRow.setRemarks2("");
			totalRow.setTransactiontype(0);
			totalRow.setCustomername("");

			totalRow.setReferenceid("");

			totalRow.setProductname("Total");

			totalRow.setDays(0);
			totalRow.setExpirydate("");
			totalRow.setTransactiondate("");
			totalRow.setOldbalance(BigDecimal.ZERO);

			totalRow.setLcoamount(BigDecimal.ZERO);
			totalRow.setCurrentbalance(BigDecimal.ZERO);
			totalRow.setTransactiongroup("");
			totalRow.setRemarks1("");

			totalRow.setRemarks("");

			totalRow.setUseragent("");

			totalRow.setOperatorid(0);
			totalRow.setOperatorname("");
			totalRow.setDisamount(0);
			totalRow.setSublcoamount(0);
			totalRow.setDisoldbalance(0);

			totalRow.setSublcooldbalance(0);
			totalRow.setDisnewbalance(0);
			totalRow.setSublconewbalance(0);
			totalRow.setIsrefund(false);
			totalRow.setTransactiongrouptype(0);
			totalRow.setCustomerno(0);
			totalRow.setDummyarea(0);
			totalRow.setBoxid("");
			totalRow.setCasformid("");
			totalRow.setCreditamount(totalCredit);
			totalRow.setDebitamount(totalDebit);
			totalRow.setDistributor(false);
			RechargeLogHistoryResponse res = getRechargeBalance(operatorid, fromdate, todate, useragent, retailerid);
			totalRow.setRechargeLogHistoryResponse(res);
			// Add it as the last row
			transactions.add(totalRow);

			return transactions;

		} catch (Exception e) {
			System.out.println("Exception in getRechargeLogDetails: " + e.getMessage());
			return listcontent; // fallback to original list
		}
	}

	public RechargeLogHistoryResponse getRechargeBalance(int operatorid, String fromdate, String todate,
			String useragent, int retailerid) {
		RechargeLogHistoryResponse rl = new RechargeLogHistoryResponse();
		try {
			BigDecimal opbalance = BigDecimal.ZERO;
			BigDecimal closingbalance = BigDecimal.ZERO;
			BigDecimal totalcre = BigDecimal.ZERO;
			BigDecimal totaldebit = BigDecimal.ZERO;
			if (useragent.equals("2")) {
				opbalance = rechargelogRepository.getOpeningBalance(fromdate, operatorid);
				closingbalance = rechargelogRepository.getClosingBalance(todate, operatorid);
				totalcre = rechargelogRepository.gettotalCredit(fromdate, todate, operatorid);
				totaldebit = rechargelogRepository.gettotalDebit(fromdate, todate, operatorid);
			} else if (useragent.equals("4")) {
				opbalance = retailerrecharlogRepository.getOpeningBalance(fromdate, retailerid);
				closingbalance = retailerrecharlogRepository.getClosingBalance(todate, retailerid);
				totalcre = retailerrecharlogRepository.gettotalCredit(fromdate, todate, retailerid);
				totaldebit = retailerrecharlogRepository.gettotalDebit(fromdate, todate, retailerid);
			}

			rl.setOpeningbalance(opbalance);
			rl.setClosingbalance(closingbalance);
			rl.setTotalcredit(totalcre);
			rl.setTotaldebit(totaldebit);

		} catch (Exception e) {
			System.out.println("Exception in getRechargeBalance" + e.getMessage());

		}
		return rl;
	}

	public List<RechargeLogHistoryDTO> getRechargeLogdetailsByDateOpid(String fromdate, String todate, int opid,
			int groupid) {
		List<RechargeLogHistoryDTO> rechargelist = new ArrayList<>();
		try {
			if (opid == 0) {
				rechargelist = rechargelogRepository.getAllOperatorReLogByFromdateTodate(fromdate, todate);
			} else {
				if (groupid == 0) {
					rechargelist = rechargelogRepository.getOperatorReLogByFromdateTodateOpid(fromdate, todate, opid);
				} else {

					rechargelist = rechargelogRepository.getOperatorReLogByFromdateTodateOpidTgroup(fromdate, todate,
							opid, groupid);
				}

			}

			if (!rechargelist.isEmpty()) {

				for (RechargeLogHistoryDTO d : rechargelist) {
					double sublcoamount = 0.00;
					double sublconewbalance = 0.00;
					double sublcooldbalance = 0.00;
					double disamount = 0.00;
					double disnewbalance = 0.00;
					double disoldbalance = 0.00;

					int retailerid = parseInteger(d.getExtra1());
					int useragent = parseInteger(d.getExtra3());
					if (retailerid > 0 && useragent == pt.userAgent4) {

						SublcoDetails subd = retailerrecharlogRepository.getSublcoDetails(d.getReferenceid(),
								d.getPackageid(), d.getType(), d.getTransactiondate(), d.getDays());
						if (subd != null) {
							sublcoamount = subd.getSublcoamount().doubleValue();
							sublconewbalance = subd.getSublconewbalance().doubleValue();
							sublcooldbalance = subd.getSublcooldbalance().doubleValue();
						}

						String retailer_name = retailermasterRepository.getByRetailerId(retailerid).getRetailerName();
						d.setUseragent(d.getUseragent() + "/" + retailer_name);
					}
					if (d.isDistributor() || d.isIsrefund()) {
						DistributorDetails dsub = distributorrecharlogRepository.getDistributorDetails(
								d.getReferenceid(), d.getPackageid(), d.getTransactiondate(),
								d.getExpirydate().substring(0, 10), d.getDays(), d.getTransactiongrouptype());
						if (dsub != null) {
							disamount = dsub.getDisamount().doubleValue();
							disnewbalance = dsub.getDisnewbalance().doubleValue();
							disoldbalance = dsub.getDisoldbalance().doubleValue();
						}

					}
					d.setDisamount(disamount);
					d.setDisnewbalance(disnewbalance);
					d.setDisoldbalance(disoldbalance);
					d.setSublcoamount(sublcoamount);
					d.setSublconewbalance(sublconewbalance);
					d.setSublcooldbalance(sublcooldbalance);
					System.out.println("useragent*********:" + d.getUseragent());
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getRechargeLogdetailsByDateOpid:" + e.getMessage());
		}
		return rechargelist;

	}

	private int parseInteger(String value) {
		try {
			return Integer.parseInt(value);
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	public List<RechargeLogHistoryDTO> getRechargeOperatorAndSmartcardWise(String fromdate, String todate, int opid,
			String useragent, int retailerid, boolean isreception, String smartcard, int groupid) {
		List<RechargeLogHistoryDTO> rechargelist = new ArrayList<>();
		try {
			System.out.println("fromdate " + fromdate + " todate " + todate + " opid " + opid + "  useragent "
					+ useragent + " retailerid " + retailerid + "  recep " + isreception + " smartcard " + smartcard);
			if (isreception) {

				rechargelist = rechargelogRepository.getallrechargeForReceptionOperator(smartcard, fromdate, todate,
						useragent, opid);

			} else {

				if (groupid == 0) {
					if (smartcard.equalsIgnoreCase("0") && useragent.equalsIgnoreCase("2")) {// mobile application
						rechargelist = rechargelogRepository.getOperatorUnderrechargeList(smartcard, fromdate, todate,
								opid);
					} else {
						rechargelist = rechargelogRepository.getallrechargeForOperatorlist(smartcard, fromdate, todate,
								useragent, opid);

					}
				} else {
					if (smartcard.equalsIgnoreCase("0") && useragent.equalsIgnoreCase("2")) {// mobile application

						if (groupid == 1) {
							rechargelist = rechargelogRepository.getOperatorRechargeByDateTgroup(fromdate, todate, opid,
									groupid);// mobile application

						}

						else if (groupid == 12) {

							rechargelist = rechargelogRepository.getOperatorPCTRechargeByDateOpid(fromdate, todate,
									opid);// mobile application

						} else if (groupid == 14) {

							rechargelist = rechargelogRepository.getOperatorWalletShareByDateOpid(fromdate, todate,
									opid);// mobile application wallet share
						}

						else {

							rechargelist = rechargelogRepository.getRechargeForOperatorDateTgroup(smartcard, fromdate,
									todate, opid, groupid);
						}
					} else {

						rechargelist = rechargelogRepository.getallrechargeForOperatorlistTgroup(smartcard, fromdate,
								todate, useragent, opid, groupid);
					}
				}

			}
			System.out.println("list size" + rechargelist.size());

			if (rechargelist.size() > 0) {
				for (RechargeLogHistoryDTO d : rechargelist) {

					int retid = Integer.parseInt(d.getExtra1());
					int uagent = Integer.parseInt(d.getExtra3());

					if (retid > 0 && uagent == pt.userAgent4) {

						String cas = d.getUseragent();
						String retailer_name = retailermasterRepository.getByRetailerId(retid).getRetailerName();
						d.setUseragent(cas + "/" + retailer_name);
					}
					System.out.println("useragent*********:" + d.getUseragent());
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getRechargeLogdetailsByDateOpid:" + e.getMessage());
		}
		return rechargelist;

	}

	public List<OnlinePaymentDTO> onlinepaymentHistory(int operatorid, int retailerid, String smartcard, int type,
			String role, String fromdate, String todate, boolean isreception, boolean isspecial, boolean isoperator,
			String username, int subid, MsoMaster msoobj) {
		List<OnlinePaymentDTO> onlinepaymentlist = new ArrayList<>();
		try {
			if (type == 1) {
				if (operatorid == 0) {
					if (isspecial) {
						onlinepaymentlist = onlinepaymentlogRepository.getAllOperatorOnlineHistorySpecial(fromdate,
								todate, is.gatewayid4);// gateway id 4
					} else {
						if (msoobj.getMsoName().contains("AJK")) {
							onlinepaymentlist = onlinepaymentlogRepository.getAllOperatorOnlineHistorySpecial(fromdate,
									todate, is.gatewayid5);// gateway id 4

						} else {

							onlinepaymentlist = onlinepaymentlogRepository.getAllOperatorOnlineHistory(fromdate,
									todate);// all
						}
					}
				} else {
					if (isspecial) {
						onlinepaymentlist = onlinepaymentlogRepository.getOperatorOnlineHistorySpecial(fromdate, todate,
								operatorid, is.gatewayid4);

					} else {
						if (msoobj.getMsoName().contains("AJK")) {
							onlinepaymentlist = onlinepaymentlogRepository.getOperatorOnlineHistorySpecial(fromdate,
									todate, operatorid, is.gatewayid5);
						} else {

							onlinepaymentlist = onlinepaymentlogRepository.getOperatorOnlineHistory(fromdate, todate,
									operatorid);
						}
					}

				}
			} else if (type == 2) {// retailer
				if (retailerid == 0 && operatorid == 0) {
					if (isspecial) {
						onlinepaymentlist = onlinepaymentlogRepository
								.getSublcoOnlineReportByFromdateTodateSpecial(fromdate, todate, is.gatewayid4);
					} else {

						if (msoobj.getMsoName().contains("AJK")) {
							onlinepaymentlist = onlinepaymentlogRepository
									.getSublcoOnlineReportByFromdateTodateSpecial(fromdate, todate, is.gatewayid5);
						} else {
							onlinepaymentlist = onlinepaymentlogRepository
									.getSublcoOnlineReportByFromdateTodate(fromdate, todate);
						}

					}
				} else if (retailerid == 0 && operatorid != 0) {
					if (isspecial) {
						onlinepaymentlist = onlinepaymentlogRepository.getSublcoOnlineReportByFromdateTodateOpidSpecial(
								fromdate, todate, operatorid, is.gatewayid4);
					} else {
						if (msoobj.getMsoName().contains("AJK")) {
							onlinepaymentlist = onlinepaymentlogRepository
									.getSublcoOnlineReportByFromdateTodateOpidSpecial(fromdate, todate, operatorid,
											is.gatewayid5);
						} else {

							onlinepaymentlist = onlinepaymentlogRepository
									.getSublcoOnlineReportByFromdateTodateOpid(fromdate, todate, operatorid);
						}

					}
				} else if (retailerid != 0) {

					if (isspecial) {
						onlinepaymentlist = onlinepaymentlogRepository
								.getSublcoOnlineReportByFromTodateOpidRetailerIdSpecial(fromdate, todate, operatorid,
										retailerid, is.gatewayid4);
					} else {
						if (msoobj.getMsoName().contains("AJK")) {
							onlinepaymentlist = onlinepaymentlogRepository
									.getSublcoOnlineReportByFromTodateOpidRetailerIdSpecial(fromdate, todate,
											operatorid, retailerid, is.gatewayid5);
						} else {

							onlinepaymentlist = onlinepaymentlogRepository
									.getSublcoOnlineReportByFromTodateOpidRetailerId(fromdate, todate, operatorid,
											retailerid);
						}
					}
				}
				for (OnlinePaymentDTO o : onlinepaymentlist) {
					o.setMobileno(Long.parseLong(o.getMobile()));
				}

			} else if (type == 3) {// subscriber

				if (isoperator) {
					Operator op = operatorRepository.getOperatorByUserid(username);
					operatorid = op != null ? op.getOperatorid() : 0;

				}

//				if (smartcard.equals("0")) {
//					subid = 0;
//				} else {
//					subid = smartcardallocationRepository.getBySmartcard(smartcard).getSubid();
//				}
				if (!smartcard.equals("0")) {
					subid = smartcardallocationRepository.getBySmartcard(smartcard).getSubid();
				}

				if (isreception) {
					onlinepaymentlist = onlinepaymentlogRepository.getAllSubscriberOnlinePaymentHistoryRecep(fromdate,
							todate, operatorid, subid);

				}

				else {
					onlinepaymentlist = onlinepaymentlogRepository.getAllSubscriberOnlinePaymentHistory(fromdate,
							todate, operatorid, subid);

				}
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return onlinepaymentlist;
	}

	public long getmaxbillno(int year, int month) {
		long count = 0;
		try {
			if (month <= is.thirdmonth) {
				count = rechargelogRepository.getMaxBillNo(year);

			} else {
				count = rechargelogRepository.getMaxBillNoWithinThreeMonth(year);
			}

			count = count > 0 ? count : 0;

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return count;
	}

	public String hashCal(String type, String str) {
		byte[] hashseq = str.getBytes();
		StringBuffer hexString = new StringBuffer();
		try {
			MessageDigest algorithm = MessageDigest.getInstance(type);
			algorithm.reset();
			algorithm.update(hashseq);
			byte messageDigest[] = algorithm.digest();
			for (int i = 0; i < messageDigest.length; i++) {
				String hex = Integer.toHexString(0xFF & messageDigest[i]);
				if (hex.length() == 1) {
					hexString.append("0");
				}
				hexString.append(hex);
			}

		} catch (NoSuchAlgorithmException nsae) {
		}
		return hexString.toString();
	}

	public String encryptThisString(String input) {
		try {

			// Calculate the SHA-512 hash
			MessageDigest md = MessageDigest.getInstance("SHA-512");
			byte[] hashBytes = md.digest(input.getBytes());

			// Convert the byte array to a hexadecimal string with leading zeros
			StringBuilder sb = new StringBuilder();
			for (byte b : hashBytes) {
				sb.append(String.format("%02x", b));
			}

			String formattedHash = sb.toString();
			System.out.println(formattedHash);

			return formattedHash;

		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
		}
	}

	public String getDataString(HashMap<String, String> params) throws UnsupportedEncodingException {
		StringBuilder result = new StringBuilder();
		boolean first = true;
		for (Map.Entry<String, String> entry : params.entrySet()) {
			if (first) {
				first = false;
			} else {
				result.append("&");
			}
			result.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
			result.append("=");
			result.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
		}
		return result.toString();
	}

	public boolean insertonlinepaymentlog(int operatorid, double amount, String transactionid, String remarks) {
		boolean result = false;
		try {

			int month = Dateformat.getCurrentMonth();

			int year = Dateformat.getcurrentyear();

			long bill_no = 0;
			try {
				bill_no = getmaxbillno(year, month);

			} catch (Exception e) {
				System.out.println("Exception on Bill No generate insertonlinepaymentlog: " + e.getMessage());
			} finally {
			}

			double opbalance = getOperatorBalance(operatorid);
			bill_no++;

			RechargeLog rol = new RechargeLog(is.msoid, is.msoid, amount, operatorid, String.valueOf(operatorid),
					opbalance, opbalance + amount, bill_no, is.transactionremarks + transactionid, remarks,
					transactionid, Dateformat.getcurrentdatetime());
			if (rechargelogRepository.save(rol) != null) {

				Operator op = getOperator(operatorid);
				op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() + amount));
				if (operatorRepository.save(op) != null) {

					OnlinePaymentLog opl = onlinepaymentlogRepository.getbytxnid(transactionid);
					if (opl != null) {
						opl.setLcoWalletUpdated(is.true_isactive);
						result = onlinepaymentlogRepository.save(opl) != null;

					} else {
						OnlinePaymentLog opp = onlinepaymentlogRepository.getbytxnid(transactionid);
						opp.setLcoWalletUpdated(is.false_isactive);
						result = onlinepaymentlogRepository.save(opp) != null;

					}

				} else {
					OnlinePaymentLog opl = onlinepaymentlogRepository.getbytxnid(transactionid);
					opl.setLcoWalletUpdated(is.false_isactive);
					result = onlinepaymentlogRepository.save(opl) != null;
				}

			} else {
				OnlinePaymentLog opl = onlinepaymentlogRepository.getbytxnid(transactionid);
				opl.setLcoWalletUpdated(is.false_isactive);
				result = onlinepaymentlogRepository.save(opl) != null;
			}

		} catch (Exception e) {
			System.out.println("Exception in insertonlinepaymentlog:" + e.getMessage());
		}
		return result;
	}

	public List<Map<String, Object>> getBulkRechargeList(int operatorid, int areaid, int streetid, int orderid,
			String fromdate, String todate) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {

			if (orderid == 0) {
				if (areaid == 0) {
					responselist = smartcardpackageRepository.getBaseExpirySmartcardListByOpidFdateTdate(operatorid,
							fromdate, todate);

				} else if (streetid == 0) {
					responselist = smartcardpackageRepository
							.getBaseExpirySmartcardListByOpidFdateTdateAreaid(operatorid, fromdate, todate, areaid);
				} else {
					responselist = smartcardpackageRepository.getBaseExpirySmartcardListByOpidFdateTdateAreaidStreetid(
							operatorid, fromdate, todate, areaid, streetid);
				}

			} else {
				if (areaid == 0) {
					responselist = smartcardpackageRepository
							.getBaseExpirySmartcardListByOpidFdateTdateOrderid(operatorid, fromdate, todate, orderid);
				} else if (streetid == 0) {
					responselist = smartcardpackageRepository.getBaseExpirySmartcardListByOpidFdateTdateAreaidOrderid(
							operatorid, fromdate, todate, areaid, orderid);
				} else {
					responselist = smartcardpackageRepository
							.getBaseExpirySmartcardListByOpidFdateTdateAreaidStreetidOrderid(operatorid, fromdate,
									todate, areaid, streetid, orderid);
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in getBulkRechargeList:" + e.getMessage());
			responselist = new ArrayList<>();
		}
		return responselist;
	}

//	public SubscriberBillDTO generateReport(String searchName, int month, int year, boolean isReception) {
//		SubscriberBillDTO report = new SubscriberBillDTO();
//		try {
//			Integer subscriberId = subscriberaccountsRepository.getSubIdBySmartcard(searchName);
//			subscriberId=subscriberId!=null?subscriberId:0;
//			report.setSubscriberid(subscriberId);
//
//			MsoMaster msoMaster = msomasterRepository.getMsoMasterDetails();
//			report.setMsoMaster(msoMaster);
//
//			List<String> smartcards = subscriberaccountsRepository.getSMARTCARDByLCO(subscriberId);
//			report.setSmartcards(smartcards);
//
//			SubscriberMst subscriber = subscribermstRepository.getSubById(subscriberId);
//			report.setSubscriber(subscriber);
//
//			Integer lcoId = subscribermstRepository.findOperatorIdBySubid(subscriberId);
//			lcoId=lcoId!=null?lcoId:0;
//			Operator operator = operatorRepository.findByOperatorids(lcoId);
//			report.setOperator(operator);
//
//			// Date calculations
//			LocalDate monthStart = LocalDate.of(year, month, 1).minusDays(1);
//			LocalDate monthEnd = monthStart.minusMonths(1).with(TemporalAdjusters.lastDayOfMonth());
//			DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//			DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
//			report.setFromDate(monthEnd.format(dateFormatter));
//			report.setToDate(monthStart.format(dateFormatter));
//			report.setRptDate(monthEnd.format(monthFormatter) + "-01");
//			report.setRptDate2(monthEnd.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
//			report.setMonthName(monthStart.getMonth().toString());
//
//			// Aggregations
//			double totalPackageAmount = 0.0;
//			double totalAddonAmount = 0.0;
//			double totalAlaCarteAmount = 0.0;
//			String yr = String.valueOf(year);
//			String mon = String.valueOf(month);
//			System.out.println("month -" + month + " year -" + year);
//			List<RechargeLogDTO> rechargeList = new ArrayList<>();
//			for (String smartcard : smartcards) {
//				
//				rechargeList.addAll(rechargeList(smartcard, month, year, isReception));
//System.out.println("rechargelist:"+rechargeList.size());
//				totalPackageAmount += rechargelogRepository.gettotalpackageamount(smartcard, yr, mon);
//				totalAddonAmount += rechargelogRepository.gettotalAddonamount(smartcard, yr, mon);
//				totalAlaCarteAmount += rechargelogRepository.gettotalAlacarteamount(smartcard, yr, mon);
//			}
//System.out.println("rechargelist:"+rechargeList);
//			double mrptemp = 0.0;
//			double taxtemp = 0.0;
//			double lcoamt = 0.0;
//			double totalmrp = 0.0;
//			double totaltax = 0.0;
//			double total = 0.0;
//			for (RechargeLogDTO r : rechargeList) {
//				mrptemp += r.getMrp().doubleValue();
//				taxtemp += r.getTax().doubleValue();
//				lcoamt += r.getAmount().doubleValue();
//			}
//			double temp = 0.0;
//			temp = (totalPackageAmount + totalAddonAmount + totalAlaCarteAmount);
//			System.out.println("TEMP " + temp);
//			totalmrp = Double.parseDouble(df2.format(mrptemp));
//			totaltax = Double.parseDouble(df2.format(taxtemp));
//			total = Double.parseDouble(
//					df2.format(rechargelogRepository.gettotalcustomeramountbysubid(month, year, subscriberId)));
//			String bill_no = year + "" + month + "" + lcoId + "" + subscriberId;
//
//			report.setRechargeList(rechargeList);
//			report.setTotalPackageAmount(totalPackageAmount);
//			report.setTotalAddonAmount(totalAddonAmount);
//			report.setTotalAlaCarteAmount(totalAlaCarteAmount);
//			report.setTotalCustomerAmount(total);
//			report.setBillNo(year + "" + month + "" + lcoId + "" + subscriberId);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new RuntimeException("Exception in common class generating report:" + e.getMessage());
//		}
//		return report;
//	}
	public SubscriberBillDTO generateReport(String searchName, String month, Integer year, boolean isReception) {
		SubscriberBillDTO report = new SubscriberBillDTO();
		try {

			System.out.println("month:***************" + month + "year:" + year);
			Integer subscriberId = subscriberaccountsRepository.getSubIdBySmartcard(searchName);
			subscriberId = (subscriberId != null) ? subscriberId : 0;
			report.setSubscriberid(subscriberId);

			MsoMaster msoMaster = msomasterRepository.getMsoMasterDetails();
			report.setMsoMaster(msoMaster);

			List<String> smartcards = subscriberaccountsRepository.getSMARTCARDByLCO(subscriberId);
			report.setSmartcards(smartcards);

			SubscriberMst subscriber = subscribermstRepository.getSubById(subscriberId);
			report.setSubscriber(subscriber);

			Integer lcoId = subscribermstRepository.findOperatorIdBySubid(subscriberId);
			lcoId = (lcoId != null) ? lcoId : 0;
			Operator operator = operatorRepository.getOperatorByOperatorId(lcoId);
			report.setOperator(operator);

			// Date calculations
			LocalDate monthStart = LocalDate.of(year, Integer.parseInt(month), 1);
			LocalDate monthEnd = monthStart.with(TemporalAdjusters.lastDayOfMonth());
			DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
			report.setFromDate(monthEnd.format(dateFormatter));
			report.setToDate(monthStart.format(dateFormatter));
			report.setRptDate(monthEnd.format(monthFormatter) + "-01");
			report.setRptDate2(monthEnd.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
			report.setMonthName(monthStart.getMonth().toString());

			// Aggregations
			double totalPackageAmount = 0.0;
			double totalAddonAmount = 0.0;
			double totalAlaCarteAmount = 0.0;
			String yr = String.valueOf(year);
			String mon = String.valueOf(month);

			List<RechargeLogDTO> rechargeList = new ArrayList<>();
			for (String smartcard : smartcards) {
				List<RechargeLogDTO> rech = rechargeList(smartcard, month, year, isReception);
				System.out.println("rech:" + rech);
				rechargeList.addAll(rech);
				totalPackageAmount += rechargelogRepository.gettotalpackageamount(smartcard, yr, mon);
				totalAddonAmount += rechargelogRepository.gettotalAddonamount(smartcard, yr, mon);
				totalAlaCarteAmount += rechargelogRepository.gettotalAlacarteamount(smartcard, yr, mon);
			}
			System.out.println("total*******************:");
			double mrptemp = 0.0, taxtemp = 0.0, lcoamt = 0.0, totalmrp = 0.0, totaltax = 0.0, total = 0.0;
			for (RechargeLogDTO r : rechargeList) {
				mrptemp += r.getMrp().doubleValue();
				taxtemp += r.getTax().doubleValue();
				lcoamt += r.getLcoamount().doubleValue();
			}

			totalmrp = Double.parseDouble(df2.format(mrptemp));
			totaltax = Double.parseDouble(df2.format(taxtemp));
			System.out.println("total*******************:" + total);
			total = Double.parseDouble(
					df2.format(rechargelogRepository.gettotalcustomeramountbysubid(month, year, subscriberId)));
			System.out.println("total:" + total);
			String billNo = String.format("%04d%02d%04d%08d", year != null ? year : 0,
					month != null ? Integer.parseInt(month) : 0, lcoId != null ? lcoId : 0,
					subscriberId != null ? subscriberId : 0);

			System.out.println("billNo:" + billNo);
			System.out.println("rechargelist:" + rechargeList);
			report.setRechargeList(rechargeList);
			report.setTotalPackageAmount(totalPackageAmount);
			report.setTotalAddonAmount(totalAddonAmount);
			report.setTotalAlaCarteAmount(totalAlaCarteAmount);
			report.setTotalCustomerAmount(total);
			report.setBillNo(billNo);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Exception in common class generating report: " + e.getMessage());
		}
		return report;
	}

	public List<RechargeLogDTO> rechargeList(String smartcard, String month, int year, boolean isreception) {
		List<RechargeLogDTO> rechargelist = new ArrayList<>();
		try {
			if (isreception) {
				rechargelist = rechargelogRepository.getRechargeLogBySmartcardreportRecep(month, year, smartcard);
			} else {
				System.out
						.println("testing***************" + "smartcard" + smartcard + "year" + year + "month:" + month);
				rechargelist = rechargelogRepository.getRechargeLogBySmartcardreport(month, year, smartcard);

			}
		} catch (Exception e) {
			System.out.println("Exception in common class recharge log list" + e.getMessage());
		}
		System.out.println("rechrgelist:" + rechargelist);
		return rechargelist;
	}

	public List<SmartcardPackageDTO> getCurrentPackage(String productlist) {
		List<SmartcardPackageDTO> rechargelist = new ArrayList<>();
		try {
			rechargelist = smartcardpackageRepository.getCurrentPackages(productlist);

		} catch (Exception e) {
			System.out.println("recharge log dto" + e.getMessage());
		}
		return rechargelist;
	}

	public channel getchannel(int channelid) {
		channel channellist = new channel();
		try {
			channellist = channelRepository.getChannellist(channelid);
		} catch (Exception e) {
			System.out.println("exception e" + e.getMessage());
		}
		return channellist;
	}

	public String channgellist(String productname) {
		String channellist = "";
		try {
			channellist = packagesRepository.channellist(productname);
		} catch (Exception e) {
			System.out.println("exception e" + e.getMessage());
		}
		return channellist;
	}

	public String getChannellistByAddonPackageName(String productname) {
		String channellist = "";
		try {
			channellist = addonpackRepository.addonpackagelist(productname);
		} catch (Exception e) {
			System.out.println("exception e" + e.getMessage());
		}
		return channellist;
	}

	public boolean checkOperatorInvoice(int month, int year, int opid) {
		boolean result = false;
		try {
			if (opInvoiceRepository.getOperatorInvoice(month, year, opid) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class check addon used or not:" + e.getMessage());
		}
		return result;
	}

	public boolean checkUseragentBalance(int useragent, String smartcard, String packageid, int retailerid,
			SubscriberInfo subinfo) {
		boolean checkbal = is.false_isactive;
		try {
			System.out.println("sublcoamount:" + subinfo.getSublcoAmount());
			boolean isretailer_wallet = is.false_isactive;
			SubscriberAccounts subs = subscriberaccountsRepository.getBySmartcard(smartcard);
			SubscriberMst s = getSubscriberMstDetailsbySubId(subs.getSubid());
			if (useragent == 4) {
				isretailer_wallet = checkWalletBalance(retailerid);
			}
			if (useragent == 4 && isretailer_wallet) {
				if (CheckSublcoDiscount(retailerid) == 0) {
					checkbal = checkBalanceRetailer(retailerid, packagemasterRepository.getCustomerAmount(packageid));
				} else {
					checkbal = checkBalanceRetailer(retailerid, subinfo.getSublcoAmount());
				}
			} else if (useragent == pt.userAgent5) {
				checkbal = checkSubscriberBalanceforUpdation(subs.getSubid(),
						packagemasterRepository.getCustomerAmount(packageid));
			} else if (useragent == is.initial_integer_value || useragent == pt.userAgent10) {
				checkbal = is.true_isactive;
			}

			else {
				checkbal = checkOperatorBalanceForUpdation(s.getOperatorid(), subinfo.getMsoAmount());
			}

		} catch (Exception e) {
			System.out.println("Exception in checkUseragentBalance" + e.getMessage());
		}
		return checkbal;
	}

	public String generateemail(String firstname, String lastname, String domain) {
		firstname = firstname.toLowerCase();
		lastname = lastname.toLowerCase();

		// Generate a random number for uniqueness

		String num = "0214357642";
		int length = 4;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = num.charAt(random.nextInt(num.length()));
		}
		firstname = firstname.replace(" ", "");

		String email = firstname.trim() + lastname.trim() + String.valueOf(ch) + "@" + domain;
		System.out.println("email*********:" + email);
		// Construct the email

		return email;
	}

	public String generateCasformid() {
		String num = "0214357642";
		int length = 8;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = num.charAt(random.nextInt(num.length()));
		}
		System.out.println("ch" + String.valueOf(ch));
		return String.valueOf(ch);

	}

	public String generateMobileNo() {

		String number = "0123456789";
		int length = 10;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = number.charAt(random.nextInt(number.length()));
		}
		return String.valueOf(ch);

	}

	public Map<String, Object> getSubscriberDetails(String smartcard, Long id, int type) {
		Map<String, Object> smartcarddetials = new HashMap<>();
		try {
			System.out.println("getsubscriberdetails:" + smartcard + "id:" + id);
			if (id == 0) {
				System.out.println("*************************testing");
				Integer status = servicelogRepository.checkStatusBySmartcard(smartcard);
				if (status != null && status == 3) {
					smartcarddetials = servicelogRepository.getsmartcardDetails(smartcard);
				}
//			else if(smartcard.equalsIgnoreCase("no smartcard")) {
//				smartcarddetials=servicelogRepository.getNoSmartcardDetails(smartcard);
//			}
				else {
					System.out.println("testinelse**********************");
					smartcarddetials = servicelogRepository.getDetails(smartcard);

				}
			} else {
				if (type == 0) {

					if (!smartcard.equalsIgnoreCase("no smartcard")) {
						smartcard = "no smartcard";
					}
				}
				if (smartcard.equalsIgnoreCase("no smartcard")) {
					smartcarddetials = servicelogRepository.getNoSmartcardDetails(smartcard, id);
				} else {
					smartcarddetials = servicelogRepository.getDetails(smartcard);
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getsubscriberdetials:" + e.getMessage());
		}
		return smartcarddetials;
	}

	public Map<String, Object> getSmartcardDetails(String smartcard, Long id, int type) {
		Map<String, Object> smartcarddetails = new HashMap<>();
		try {
			System.out.println("smartcard:" + smartcard + "id:" + id);
			Map<String, Object> sdetails = getSubscriberDetails(smartcard, id, type);
			System.out.println("smartcard************" + smartcard);
			System.out.println("sdetails in commsoncalss:" + sdetails);
			// Ensure the smartcarddetails map is mutable
			if (sdetails == null) {
				smartcarddetails = new HashMap<>(); // Create an empty mutable map if null
			} else {
				// If it is an immutable map (like TupleBackedMap), create a new mutable map
				smartcarddetails = new HashMap<>(sdetails);
			}
			String reference_number = "";
//			String curdate = Dateformat.getcurrentdate_ymd();
			int curmonth = Dateformat.getCurrentMonth();
			System.out.println("curmonth:" + curmonth);
			String curmon = String.format("%02d", curmonth);

			System.out.println("curmon" + curmon);
//			boolean outputtext = false;
//			String lastgenerateddate = servicelogRepository.getUpdatedDate(curdate);

			String lastgeneratemonth = servicelogRepository.getUpdatedMonth(curmon);
			System.out.println("lastgeneratedmonth:" + lastgeneratemonth);
			lastgeneratemonth = (lastgeneratemonth == null || lastgeneratemonth.trim().equals("NULL")) ? "-"
					: lastgeneratemonth;
			int msoid = 0;
			if (smartcarddetails != null && !smartcarddetails.isEmpty()) {
				msoid = Integer.parseInt(smartcarddetails.get("msoid").toString());

			}
			System.out.println("msoid:" + msoid);
			if (msoid == 0) {
				if ((curmon.equals(lastgeneratemonth))) {
					String reference = servicelogRepository.getReferenceNo();
					System.out.println("getlogreferenceno:" + reference);
					int number = Integer.parseInt(reference);
					number++;
					reference_number = String.valueOf(number);
					Long checktoken = servicelogRepository.checkTokenExists(reference_number);

					if (checktoken == 1) {
						number = Integer.parseInt(reference_number);
						number++;
						reference_number = String.valueOf(number);
					}
//				outputtext = true;
				} else {

					if (smartcarddetails != null && !smartcarddetails.isEmpty()) {
						reference_number = smartcarddetails.get("referencenumber").toString();
					}
					System.out.println("else:reference************" + reference_number);
//				outputtext = false;
//				reference_number = smartcarddetails.get("referencenumber").toString();
				}

				System.out.println("referencenumber:" + reference_number);
				// Modify the mutable copy of the map
				if (smartcarddetails != null && !smartcarddetails.isEmpty()) {
					smartcarddetails.put("referencenumber", reference_number);
				}
			}
			System.out.println("after!!!!!!!!!!!************" + smartcarddetails);

		} catch (Exception e) {
			System.out.println("Exception in common class getSmartcardDetails:" + e.getMessage());
		}
		System.out.println("smartcarddetails before return************" + smartcarddetails);
		return smartcarddetails;
	}

	public List<Map<String, Object>> getServiceHistory(String smart, String fromdate, String todate, int lcoid) {
		List<Map<String, Object>> content = new ArrayList<>();
		try {
			System.out.println("frodmate:" + fromdate + "todate:" + todate + "lcoid:" + lcoid + "smart" + smart);
			if (smart == null || "null".equalsIgnoreCase(smart)) {
				System.out.println("smartcard nul ------");
				if (lcoid == 0 && ((fromdate != null && !fromdate.equals("null"))
						&& (todate != null && !todate.equals("null")))) {
					content = servicelogRepository.getServicelistByFromdateTodate(fromdate, todate);
				} else if (lcoid != 0 && ((fromdate != null && !fromdate.equals("null"))
						&& (todate != null && !todate.equals("null")))) {

					content = servicelogRepository.getServicelistByFromdateTodateOpid(fromdate, todate, lcoid);
				} else if (lcoid != 0 && ((fromdate == null || fromdate.equals("null"))
						&& (todate == null || todate.equals("null")))) {

					content = servicelogRepository.getServicelistByOpid(lcoid);
				} else {

					content = servicelogRepository.getServicelist();
				}
			} else if (smart.contains("no smartcard")) {
				if (lcoid == 0 && ((fromdate != null && !fromdate.equals("null"))
						&& (todate != null && !todate.equals("null")))) {
					content = servicelogRepository.getServicelistByFromdateTodateNoSmart(fromdate, todate,
							"%" + smart + "%");
				} else {
					content = servicelogRepository.getServicelistByNoSmart("%" + smart + "%");
				}
			} else {
				if (lcoid == 0 && ((fromdate != null && !fromdate.equals("null"))
						&& (todate != null && !todate.equals("null")))) {
					content = servicelogRepository.getServicelistByFromdateTodateSmart(fromdate, todate,
							"%" + smart + "%");
				} else if (lcoid != 0 && ((fromdate != null && !fromdate.equals("null"))
						&& (todate != null && !todate.equals("null")))) {
					content = servicelogRepository.getServicelistByFromdateTodateOpidSmart(fromdate, todate, lcoid,
							"%" + smart + "%");
				} else if (lcoid != 0 && ((fromdate == null || fromdate.equals("null"))
						&& (todate == null || todate.equals("null")))) {

					content = servicelogRepository.getServicelistBySmartcardOpid("%" + smart + "%", lcoid);
				} else if (lcoid == 0 && ((fromdate == null || fromdate.equals("null"))
						&& (todate == null || todate.equals("null")))) {
					content = servicelogRepository.getServicelistBySmart("%" + smart + "%");
				} else {
					content = servicelogRepository.getServicelist();
				}

			}
		} catch (Exception e) {
			System.out.println("Exception in common class getServiceHistory:" + e.getMessage());
		}
		return content;

	}

	public boolean updateServiceLog(Long id, int problemid, int operatorid, String dispatchremarks,
			String deliveryremarks, double amount) {
		boolean result = false;
		try {

			System.out.println("id" + id + "problemid" + problemid + "operatorid" + operatorid + "dispatchremarks"
					+ dispatchremarks + "dispatchreamrks:" + deliveryremarks);
			ServiceLog sl = servicelogRepository.getServiceLogById(id);

			sl.setServiceId(String.valueOf(problemid));
			sl.setDispatch(deliveryremarks);
			sl.setRemarks(dispatchremarks);
			sl.setXml(String.valueOf(amount));
			sl.setOperatorId(operatorid);
			sl.setIntendTo(sl.getIntendTo());
			result = servicelogRepository.save(sl) != null;

		} catch (Exception e) {
			System.out.println("Exception in common class updateServiceLog:" + e.getMessage());
		}
		return result;
	}

	public void memoryclear() {
		try {
			int mb = 1024 * 1024;

			System.out.println(" Common API :BF memory:" + (runtime.totalMemory() - runtime.freeMemory()) / mb);
			System.out.println("Total Memory:" + runtime.totalMemory() / mb);
			runtime.gc();
			System.out.println("AfterUsed Memory:" + (runtime.totalMemory() - runtime.freeMemory()) / mb);

		} catch (Exception e) {
			System.out.print("Exception common class memoryclear" + e.getMessage());
		}
	}

	public boolean getOperatorSuspend(int operatorid) {
		boolean result = false;
		try {
			result = operatorRepository.getOperatorSuspend(operatorid);
		} catch (Exception e) {
			System.out.println("Exception in common getOperatorSuspend" + e.getMessage());
		}
		return result;
	}

	public List<Map<String, Object>> getPlanwiseDiscount(int opId, int lcoGroupId) {

		try {
			List<PackageInformation> packinfo = new ArrayList<>();
			List<Map<String, Object>> packlist = packagesRepository.getAllPackageList();
			if (!packlist.isEmpty()) {
				for (Map<String, Object> map : packlist) {

					if (lcoGroupId == 1) {
						Map<String, Object> packdet = packagemasterRepository.getPackageDetailsByReferenceid(
								Integer.parseInt(map.get("order_id").toString()),
								Integer.parseInt(map.get("castype").toString()), pt.basetype);

					} else {
						int ischecked = packagemasterRepository.checkPackUnderLcoGroup(lcoGroupId,
								Integer.parseInt(map.get("packid").toString()));
						if (ischecked > 0) {

						}
					}
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in common class getPlanwiseDiscount:" + e.getMessage());

		}
		return null;
	}

	public String getRole(String rolename) {
		String role = "";
		try {
			switch (rolename) {
			case "ROLE_ADMIN":
				role = is.admin;
				break;
			case "ROLE_SPECIAL":
				role = is.special;
				break;
			case "ROLE_INVENTORY":
				role = is.inventory;
				break;
			case "ROLE_RECEPTION":
				role = is.reception;
				break;
			case "ROLE_CUSSERVICE":
				role = is.cusservice;
				break;

			default:
				break;

			}

		} catch (Exception e) {
			System.out.println("Exception in getrole:" + e.getMessage());
		}
		return role;

	}

	public String getRoleName(String rolename) {
		String role = "";
		try {
			switch (rolename) {
			case "Admin":
				role = pt.admin;
				break;
			case "Special":
				role = pt.special;
				break;
			case "Inventory":
				role = pt.inventory;
				break;
			case "Reception":
				role = pt.reception;
				break;
			case "cus_service":
				role = pt.cusservice;
				break;
			case "Developer":
				role = pt.developer;
				break;

			case "service_center":
				role = pt.servicecenter;
				break;
			case "LCO":
				role = pt.lco;
				break;
			case "ROLE_INVENTORYUPLOAD":
				role = is.isinventoryupload;
				break;
			case "ROLE_TOPSUBSCRIPTION":
				role = is.istopsubscription;
				break;
			case "ROLE_LOGINSETTINGS":
				role = is.isloginsetting;
				break;
			case "ROLE_VERSION":
				role = is.isversion;
				break;
			default:
				break;

			}

		} catch (Exception e) {
			System.out.println("Exception in getrolename:" + e.getMessage());
		}
		return role;

	}

	public List<Map<String, Object>> getSubscriberRechargeListByOpidFromdateTodateUseragent(int operatorid,
			String fromdate, String todate, int useragent, String uagent, String username) {
		List<Map<String, Object>> responsemap = new ArrayList<>();
		try {
//			if (useragent == 4)// for sublco
//			{
//				RetailerMaster rm = retailermasterRepository.getRetailerByUsername(username);
//				operatorid = rm != null ? rm.getOperatorId() : 0;
//			}

			if (useragent == 2) {
				responsemap = subscribermstRepository.getTodayRechargeListByOpidFromdateTodate(operatorid, fromdate,
						todate);
			}

			else {
				responsemap = subscribermstRepository.getTodayRechargeListByOpidFromdateTodateUseragent(operatorid,
						fromdate, todate, uagent);
			}

		} catch (Exception e) {
			System.out.println("Exception in getSubscriberRechargeListByOpidFromdateTodateUseragent:" + e.getMessage());
		}
		return responsemap;
	}

	public List<Map<String, Object>> getrRechargeDetailsByOpidFromdateTodateUseragent(int operatorid, String fromdate,
			String todate, int useragent, String uagent, String smartcard, String username) {
		List<Map<String, Object>> responsemap = new ArrayList<>();
		try {
//			if (useragent == 4)// for sublco
//			{
//				RetailerMaster rm = retailermasterRepository.getRetailerByUsername(username);
//				operatorid = rm != null ? rm.getOperatorId() : 0;
//			}

			if (useragent == 2) {
				responsemap = rechargelogRepository.getTodayRechargeDetailsByOpidFdateTdateSmartcard(operatorid,
						fromdate, todate, smartcard);
			} else {
				responsemap = rechargelogRepository.getTodayRechargeDetailsByOpidFdateTdateSmartcardUseragent(
						operatorid, fromdate, todate, smartcard, uagent);
			}

		} catch (Exception e) {
			System.out.println("Exception in getrRechargeDetailsByOpidFromdateTodateUseragent:" + e.getMessage());
		}
		return responsemap;
	}

	public boolean checkDummyAreaCustomerno() {
		boolean result = false;
		try {

			SubscriberAccounts sa = subscriberaccountsRepository.checkDummyAreaCustomno();

			if (sa != null && sa.getDummyarea() != null && (sa.getCustomerno() != null)) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in checkDummyAreaCustomerno:" + e.getMessage());
			result = false;
		}
		return result;
	}

	public List<Map<String, Object>> getDiscountListOpidAreaidSmartcard(int operatorid, int areaid, String smartcard,
			boolean isdistributor, int lcogroupid, int discounttype, int packagetype) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {

			System.out.println("operatorid:" + operatorid + "areaid:" + areaid + "smartcared:" + smartcard
					+ "isdistributor:" + isdistributor + "lcogroupid:" + lcogroupid + "discounttype:" + discounttype);
			if (isdistributor) {
				if (smartcard == null || smartcard.trim().isEmpty() || "null".equals(smartcard)) {

					if (packagetype == 1) {
						responselist = discountmstRepository.getDiscountDetailsByOpidLcogroupAreaDis(operatorid, areaid,
								lcogroupid, discounttype, packagetype);
					} else {
						responselist = discountmstRepository.getAddonDiscountDetailsByOpidLcogroupAreaDis(operatorid,
								areaid, lcogroupid, discounttype, packagetype);
					}

				} else {
					if (packagetype == 1) {
						responselist = discountmstRepository.getDiscountDetailssmartcardDis(operatorid, lcogroupid,
								smartcard, discounttype, packagetype);
					} else {
						responselist = discountmstRepository.getAddonDiscountDetailssmartcardDis(operatorid, lcogroupid,
								smartcard, discounttype, packagetype);

					}
				}
			} else {
				if (smartcard == null || smartcard.trim().isEmpty() || "null".equals(smartcard)) {

					if (packagetype == 1) {

						responselist = discountmstRepository.getDiscountDetailsByOpidLcogroupArea(operatorid, areaid,
								lcogroupid, discounttype, packagetype);
					} else {
						responselist = discountmstRepository.getAddonDiscountDetailsByOpidLcogroupArea(operatorid,
								areaid, lcogroupid, discounttype, packagetype);

					}

				} else {
					if (packagetype == 1) {
						responselist = discountmstRepository.getDiscountDetailssmartcard(operatorid, lcogroupid,
								smartcard, discounttype, packagetype);
					} else {
						responselist = discountmstRepository.getAddonDiscountDetailssmartcard(operatorid, lcogroupid,
								smartcard, discounttype, packagetype);

					}
				}
			}

			boolean isDistributorUnderLco = operatorRepository.checkIsDistributorUnderLco(operatorid) > 0;
			double commission = 0.00;

			// Copy data to a modifiable Map (e.g., HashMap) and modify it
			List<Map<String, Object>> modifiedList = new ArrayList<>();
			for (Map<String, Object> map : responselist) {
				Map<String, Object> modifiableMap = new HashMap<>(map); // Copy the map to make it modifiable

				int packageId = Integer.parseInt(modifiableMap.get("package_id").toString());

				if (packagetype == 1) {// packagetype is base package type 2 no disctributor

					if (isDistributorUnderLco) {
						int distributorId = operatorRepository.getDistributorId(operatorid);
						boolean isChecked = distributorcommissionRepository.checkIsUsed(operatorid, distributorId,
								packageId) > 0;

						if (isChecked) {
							commission = distributorcommissionRepository.getDistributorCommission(operatorid,
									distributorId, packageId);
						}
					}
				}

				double msoAmount = Double.parseDouble(modifiableMap.get("mso_amount").toString()) + commission;
//				double commissionValue = Double.parseDouble(modifiableMap.get("lco_commission").toString())
//						- commission;

				double commissionValue = Double.parseDouble(modifiableMap.get("lco_commission").toString());
				double disvalue = Double.parseDouble(modifiableMap.get("discount_value").toString());
				if (disvalue > 0) {
					modifiableMap.put("discount_value", disvalue); // discount value
				} else {
					modifiableMap.put("discount_value", 0.0); // discount value
				}

				modifiableMap.put("package_commission", commissionValue); // lcocommission
				modifiableMap.put("mso_amount", msoAmount);
//				modifiableMap.put("new_commission_value",
//						commissionValue - Double.parseDouble(modifiableMap.get("discount_value").toString())); // rate

				double newcomm = 0;
				System.out.println("id:" + modifiableMap.get("did").toString());
				if (Integer.parseInt(modifiableMap.get("did").toString()) == 0) {
					newcomm = Double.parseDouble(modifiableMap.get("customer_amount").toString()) - msoAmount;
					newcomm = Math.round(newcomm);
				} else {
					newcomm = Double.parseDouble(modifiableMap.get("commission").toString());
				}
				modifiableMap.put("new_commission_value", newcomm);
				double cusdisprice = Double.parseDouble(modifiableMap.get("cusdiscprice").toString());
				System.out.println("cusdisprice:" + cusdisprice + "commission:"
						+ Double.parseDouble(modifiableMap.get("commission").toString()) + "newcomm:" + newcomm);
				modifiableMap.put("cusdiscprice", cusdisprice + commission);

				modifiedList.add(modifiableMap); // Add the modified map to the list
			}

			responselist = modifiedList; // Return the modified list

		} catch (Exception e) {
			System.out.println("Exception in getDiscountListOpidAreaidSmartcard: " + e.getMessage());
		}
		return responselist;
	}

	public List<Map<String, Object>> getOperatorwisePlanList(int operatorid, boolean ismso, int packagetype) {
		List<Map<String, Object>> lst = new ArrayList<>();

		try {

			Integer lcogrp = operatorRepository.getlcogroupid(operatorid);
			int lcogroupid = lcogrp != null ? lcogrp : 0;
			List<Map<String, Object>> content = new ArrayList<>();

			List<Map<String, Object>> plist = getPackageListBytype(packagetype);

			for (Map<String, Object> p : plist) {

				int orderid = Integer.parseInt(p.get("order_id").toString());

				int packid = getpackageIdByPackagetypeOrderIdCastype(orderid, 1, packagetype);

//				int packid = packagemasterRepository.GetByReferenceIdbytypename(orderid, 1, 1).getId();

				System.out.println("lcogroupid:" + lcogroupid + "orderid:" + orderid + "packid:" + packid);

				if (!ismso) {
					boolean checkdistributor = operatorRepository.checkIsDistributor(operatorid) > 0;
					System.out.println("isdistributor:" + checkdistributor);

					boolean isDistributorUnderLco = operatorRepository.checkIsDistributorUnderLco(operatorid) > 0;
					double commission = 0.00;
					if (isDistributorUnderLco) {
						int distributorId = operatorRepository.getDistributorId(operatorid);
						boolean isChecked = distributorcommissionRepository.checkIsUsed(operatorid, distributorId,
								packid) > 0;

						if (isChecked) {
							commission = distributorcommissionRepository.getDistributorCommission(operatorid,
									distributorId, packid);
						}
					}
					System.out.println("commission:" + commission);

					if (checkdistributor) {

						boolean isChecked = packagemasterRepository.checkThisPackIsUnderDistributorGroup(lcogroupid,
								packid) > 0;
						System.out.println("ischecked");
						if (isChecked) {
							Map<String, Object> data = packagemasterRepository.getPackageByLcogroupidPackid(lcogroupid,
									packid, commission);

							if (data != null && !data.isEmpty()) {
								System.out.println("ischeckddata");
								content.add(data);

							}
						} else {
//							Map<String, Object> data = packagemasterRepository
//									.getProductDetailsNotUnderLcoGroupByRefidCommission(orderid, commission);

							Map<String, Object> data = packagemasterRepository
									.getProductDetailsNotUnderLcoGroupByRefidComPacktype(orderid, commission,
											packagetype);

							if (data != null && !data.isEmpty()) {
								System.out.println("else ischeked");
								content.add(data);

							}
						}
					} else {

						if (lcogroupid == 1) {
							System.out.println("lcogroupid");
//							Map<String, Object> data = packagemasterRepository
//									.getProductDetailsNotUnderLcoGroupByRefidCommission(orderid, commission);

							Map<String, Object> data = packagemasterRepository
									.getProductDetailsNotUnderLcoGroupByRefidCommPackagetype(orderid, commission,
											packagetype);

							if (data != null && !"null".equals(data)) {
								System.out.println("data:" + data);
								content.add(data);
							}
						} else {

							Boolean isChec = checkPackageUnderLcoGroup(lcogroupid, packid);
							boolean isChecked = isChec != null ? isChec : is.false_isactive;
							if (isChecked) {
								System.out.println("else ischecked");
								Map<String, Object> data = getProductDetailsUnderLcoGroup(orderid, lcogroupid,
										commission);
								if (data != null && !"null".equals(data)) {
									content.add(data);
								}

							} else {
								System.out.println("else:***************");
//								Map<String, Object> data = packagemasterRepository
//										.getProductDetailsNotUnderLcoGroupByRefidCommission(orderid, commission);

								Map<String, Object> data = packagemasterRepository
										.getProductDetailsNotUnderLcoGroupByRefidCommPackagetype(orderid, commission,
												packagetype);

								if (data != null && !"null".equals(data)) {
									content.add(data);
								}
							}
						}
					}

				} else {
					// mso portal planwise discount

//					Map<String, Object> data = packagemasterRepository
//							.getProductDetailsNotUnderLcoGroupByRefid(orderid);
//					
					Map<String, Object> data = packagemasterRepository
							.getProductDetailsNotUnderLcoGroupByRefidPackagetype(orderid, packagetype);

					if (data != null && !"null".equals(data)) {
						content.add(data);
					}

				}

			}
			if (!content.isEmpty()) {

				for (Map<String, Object> s : content) {
					System.out.println("testing****************");
					if (s != null) {
//						System.out.println("sdata****************"+s);

						Map<String, Object> map = new HashMap<>();
						map.put("order_id", s.get("reference_id").toString());
//						System.out.println("testing1****************");
						map.put("package_name", s.get("product_name").toString());
//						System.out.println("testing2****************");
						map.put("customer_amount",
								Math.round(Double.parseDouble(s.get("customer_amount").toString()) * 30));
//						System.out.println("testin3****************");
//						System.out.println("commission:"+s.get("lco_commission").toString());
						map.put("lco_commission",
								Math.round(Double.parseDouble(s.get("lco_commission").toString()) * 30));
						System.out.println("testing4****************");
						double commission = Double.parseDouble(s.get("commission").toString());
						System.out.println("commission" + commission);
						System.out.println("msoamount:" + Double.parseDouble(s.get("mso_amount").toString()) * 30);
//						map.put("mso_amount", Math.round(Double.parseDouble(s.get("mso_amount").toString()) * 30));
						map.put("mso_amount",
								Math.round((Double.parseDouble(s.get("mso_amount").toString()) * 30) + commission));
						System.out.println("msoamount:"
								+ Math.round((Double.parseDouble(s.get("mso_amount").toString()) * 30) + commission));
//						System.out.println("testing5****************");
						lst.add(map);
					}

				}
			}
			return lst;

		} catch (Exception e) {
			System.out.println("Exception in getOperatorwisePlanList: " + e.getMessage());
			return Collections.emptyList(); // return an empty list in case of exception
		}

	}

	private Map<String, Object> getProductDetailsUnderLcoGroup(int referenceid, int lcogroupid, double commission) {
		Map<String, Object> result = null;
		try {

			result = packagemasterRepository.getProductDetailsUnderLcoGroupByRefLcoCom(referenceid, lcogroupid,
					commission);
			if (result != null && !result.isEmpty()) {
				double commissionValue = 0;
				double msoAmount = 0;
				double customerAmount = 0;

				Map<String, Object> modifiableResult = new HashMap<>(result); // Copy the result into a modifiable map

				if (modifiableResult.containsKey("commission_value") && modifiableResult.containsKey("is_percentage")
						&& modifiableResult.containsKey("customer_amount")) {
					commissionValue = Double.parseDouble(modifiableResult.get("commission_value").toString());
					customerAmount = Double.parseDouble(modifiableResult.get("customer_amount").toString());

					if (Boolean.parseBoolean(modifiableResult.get("is_percentage").toString())) {
						commissionValue = (customerAmount / 100) * commissionValue;
					}

					msoAmount = (customerAmount - commissionValue) / 30;

					commissionValue = commissionValue / 30;
					customerAmount = customerAmount / 30;

//					modifiableResult.put("mso_amount", msoAmount);
					modifiableResult.put("mso_amount", msoAmount);

					modifiableResult.put("lco_commission", commissionValue);
					modifiableResult.put("customer_amount", customerAmount);
				}

				// Return the updated modifiable map
				return modifiableResult;
			}
		} catch (Exception e) {
			System.out.println("Exception in common getProductDetailsUnderLcoGroup" + e.getMessage());
			return null;
		}
		return result;
	}

	public boolean is_valid_amount(double mrp, double discount_value, boolean is_percentage) {
		boolean result = false;
		try {

			if (is_percentage) { // given value as percentage

				double disvalue = mrp * (discount_value / 100);
				result = disvalue < mrp ? true : false;

			} else {
				result = discount_value < mrp ? true : false;
			}

		} catch (Exception e) {
			System.out.println("Exceptipn in common class is_valid_amount:" + e.getMessage());
		}
		return result;

	}

	public List<Map<String, Object>> getBillcollectionReport(int operatorid, int bill_type, int useragent,
			String fromdate, String todate, String searchname) {

		List<Map<String, Object>> lst1 = new ArrayList<>();

		try {
			String useragents = String.valueOf(useragent);
			// type 1 means - fully paid, 2 means- Un paid, 3 means excess,0 for all in
			// mobile application
			if (searchname.isEmpty() || searchname.equalsIgnoreCase("null")) {
				searchname = "nosearchname";
			}
			boolean is_search = false;
			if (!searchname.equals("nosearchname")) {
				is_search = true;
			}
			boolean date = false;
			if (fromdate != null && !"undefined".equals(fromdate) && !"undefined".equals(todate) && todate != null) {
				date = true;
			} else {
				fromdate = Dateformat.get40Daysbeforedaydate();
			}
			List<Map<String, Object>> responselist = new ArrayList<>();
			switch (bill_type) {
			case 0:
				if (is_search) {

					if (date) {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository.getBillCollReportByFoToDateReatilSearchUseragent(
									operatorid, fromdate, todate, "%" + searchname + "%", useragents);
						} else {
							responselist = smartbillPaymentRepository.getBillCollReportByFoToDateOpidSearchUseragent(
									operatorid, fromdate, todate, "%" + searchname + "%", useragents);
						}

					} else {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateRetailerSearchUseragent(operatorid, fromdate,
											"%" + searchname + "%", useragents);
						} else {

							responselist = smartbillPaymentRepository.getBillCollReportByBeforeDateOpidSearchUseragent(
									operatorid, fromdate, "%" + searchname + "%", useragents);
						}

					}
				} else {
					if (date) {

						if (useragent == 4) {

							responselist = smartbillPaymentRepository.getBillCollReportByFoToDateRetailidUseragent(
									operatorid, fromdate, todate, useragents);
						} else {

							responselist = smartbillPaymentRepository
									.getBillCollReportByFoToDateOpidUseragent(operatorid, fromdate, todate, useragents);
						}

					} else {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateRetailidUseragent(operatorid, fromdate, useragents);
						} else {

							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateOpidUseragent(operatorid, fromdate, useragents);
						}

					}
				}
				break;

			case 1:

				if (is_search) {

					if (date) {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository
									.getBillCollReportByFoToDateRetailidSearchUseragentFPaid(operatorid, fromdate,
											todate, "%" + searchname + "%", useragents);
						} else {
							responselist = smartbillPaymentRepository
									.getBillCollReportByFoToDateOpidSearchUseragentFPaid(operatorid, fromdate, todate,
											"%" + searchname + "%", useragents);
						}

					} else {
						if (useragent == 4) {
							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateRetailidSearchUseragentFPaid(operatorid, fromdate,
											"%" + searchname + "%", useragents);
						} else {

							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateOpidSearchUseragentFPaid(operatorid, fromdate,
											"%" + searchname + "%", useragents);
						}
					}
				} else {
					if (date) {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository.getBillCollReportByFoToDateRetailidUseragentFPaid(
									operatorid, fromdate, todate, useragents);
						} else {

							responselist = smartbillPaymentRepository.getBillCollReportByFoToDateOpidUseragentFPaid(
									operatorid, fromdate, todate, useragents);
						}
					} else {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateRetailidUseragentFPaid(operatorid, fromdate,
											useragents);
						} else {

							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateOpidUseragentFPaid(operatorid, fromdate, useragents);
						}
					}
				}
				break;
			case 2:

				if (is_search) {

					if (date) {

						if (useragent == 4) {

							responselist = smartbillPaymentRepository
									.getBillCollReportByFoToDateRetailidSearchUseragentUPaid(operatorid, fromdate,
											todate, "%" + searchname + "%", useragents);

						} else {

							responselist = smartbillPaymentRepository
									.getBillCollReportByFoToDateOpidSearchUseragentUPaid(operatorid, fromdate, todate,
											"%" + searchname + "%", useragents);
						}

					} else {

						if (useragent == 4) {

							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateRetailidSearchUseragentUPaid(operatorid, fromdate,
											"%" + searchname + "%", useragents);
						} else {

							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateOpidSearchUseragentUPaid(operatorid, fromdate,
											"%" + searchname + "%", useragents);
						}
					}
				} else {
					if (date) {
						if (useragent == 4) {
							responselist = smartbillPaymentRepository.getBillCollReportByFoToDateRetailidUseragentUPaid(
									operatorid, fromdate, todate, useragents);
						} else {

							responselist = smartbillPaymentRepository.getBillCollReportByFoToDateOpidUseragentUPaid(
									operatorid, fromdate, todate, useragents);
						}
					} else {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateRetailidUseragentUPaid(operatorid, fromdate,
											useragents);
						} else {
							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateOpidUseragentUPaid(operatorid, fromdate, useragents);
						}
					}
				}
				break;

			case 3:

				if (is_search) {

					if (date) {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository
									.getBillCollReportByFoToDateRetailidSearchUseragentEPaid(operatorid, fromdate,
											todate, "%" + searchname + "%", useragents);

						} else {
							responselist = smartbillPaymentRepository
									.getBillCollReportByFoToDateOpidSearchUseragentEPaid(operatorid, fromdate, todate,
											"%" + searchname + "%", useragents);
						}

					} else {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateRetailidSearchUseragentEPaid(operatorid, fromdate,
											"%" + searchname + "%", useragents);
						} else {

							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateOpidSearchUseragentEPaid(operatorid, fromdate,
											"%" + searchname + "%", useragents);
						}
					}
				} else {
					if (date) {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository.getBillCollReportByFoToDateRetailidUseragentEPaid(
									operatorid, fromdate, todate, useragents);
						} else {

							responselist = smartbillPaymentRepository.getBillCollReportByFoToDateOpidUseragentEPaid(
									operatorid, fromdate, todate, useragents);
						}
					} else {

						if (useragent == 4) {
							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateRetailidUseragentEPaid(operatorid, fromdate,
											useragents);

						} else {

							responselist = smartbillPaymentRepository
									.getBillCollReportByBeforeDateOpidUseragentEPaid(operatorid, fromdate, useragents);
						}
					}
				}
				break;

			}

			List<Map<String, Object>> lst = new ArrayList<>();

			double total_paid = 0;
			double total_recharge = 0;
			double total_unpaid = 0;
			double total_excess = 0;
			Map<String, Object> map1 = new HashMap<>();
			DecimalFormat df2 = new DecimalFormat(".##");
			System.out.println("response size:************" + responselist.size());
			if (!responselist.isEmpty()) {

				for (Map<String, Object> p : responselist) {

					Map<String, Object> map = new HashMap<>();
//					map.put("id", Integer.parseInt(p.get("id").toString()));
//
//					map.put("due_date", p.get("due_date") != null ? p.get("due_date").toString() : "");
//
//					map.put("collection_date", p.get("log_date").toString());
//
//					map.put("old_balance", p.get("old_balance").toString());
//
//					map.put("paid_amount", p.get("paid_amount").toString());
//
//					map.put("paid_totalamount_card", p.get("paid_amount").toString());
//
//					map.put("recharge_totalamount_card", p.get("due_amount").toString());
//
//					double newbalance = Double.parseDouble(p.get("new_balance").toString());

					map.put("id", Integer.parseInt(safeToString(p.get("id"))));
					map.put("due_date", safeToString(p.get("due_date")));
					map.put("collection_date", safeToString(p.get("log_date")));
					map.put("old_balance", safeToString(p.get("old_balance")));
					map.put("paid_amount", safeToString(p.get("paid_amount")));
					map.put("paid_totalamount_card", safeToString(p.get("paid_amount")));
					map.put("recharge_totalamount_card", safeToString(p.get("due_amount")));
					double newbalance = Double.parseDouble(safeToString(p.get("new_balance")));

					if (newbalance > 0) {
						total_unpaid += newbalance;
						map.put("new_balance", newbalance);
						map.put("extra_amount", 0);
					} else {
						newbalance = newbalance < 0 ? -newbalance : newbalance;
						total_excess += newbalance;
						map.put("extra_amount", newbalance);
						map.put("new_balance", 0);
					}
//					System.out.println("testing:******7******");
//					map.put("due_amount", p.get("due_amount").toString());
////					System.out.println("testing:******78*****");
//					map.put("packages", p.get("packages").toString());
////					System.out.println("testing:******9******");
//					map.put("expiry_status", p.get("expiry_status").toString());
//					System.out.println("testing:******10******");
//					map.put("smartcard", p.get("smartcard").toString());
//					System.out.println("testing:******11******");
//					map.put("customer_name", p.get("customer_name").toString());
//					System.out.println("testing:******12******");
//					map.put("expiry_date", p.get("expiry_date").toString());
//					System.out.println("testing:******13******");
//					map.put("status", p.get("overall_status").toString());
//					map.put("useragentid", p.get("useragentid").toString());
//					map.put("remarks", p.get("remarks").toString());

					map.put("due_amount", safeToString(p.get("due_amount")));
					map.put("packages", safeToString(p.get("packages")));
					map.put("expiry_status", safeToString(p.get("expiry_status")));
					map.put("smartcard", safeToString(p.get("smartcard")));
					map.put("customer_name", safeToString(p.get("customer_name")));
					map.put("expiry_date", safeToString(p.get("expiry_date")));
					map.put("status", safeToString(p.get("overall_status")));
					map.put("useragentid", safeToString(p.get("useragentid")));
					map.put("remarks", safeToString(p.get("remarks")));

					lst.add(map);

					total_paid += Double.parseDouble(safeToString(p.get("paid_amount")));
					total_recharge += Double.parseDouble(safeToString(p.get("due_amount")));
//					System.out.println("paidamount:******13******");
//					total_paid += Double.parseDouble(p.get("paid_amount").toString());
//					System.out.println("dueamount:******13******");
//					total_recharge += Double.parseDouble(p.get("due_amount").toString());

				}

				map1.put("list", lst);
				map1.put("total_paid", total_paid == 0 ? 0 : df2.format(total_paid));
				map1.put("total_recharge", total_recharge == 0 ? 0 : df2.format(total_recharge));
				map1.put("total_unpaid", total_unpaid == 0 ? 0 : df2.format(total_unpaid));
				map1.put("total_excess", total_excess == 0 ? 0 : df2.format(total_excess));

				lst1.add(map1);

			}

		} catch (Exception e) {
			System.out.println("Exceptipn in common class getBillcollectionReport:" + e.getMessage());
			new ArrayList<>();
		}
		System.out.println("listsize:" + lst1.size() + "list:" + lst1);
		return lst1;
	}

	public List<Map<String, Object>> getBillcollectionReportBySmartcard(int operatorid, String fromdate, String todate,
			String smartcard) {
		List<Map<String, Object>> lst = new ArrayList<>();
		try {

			List<Map<String, Object>> content = smartbillPaymentRepository.getBillPayBySmartcard(operatorid, smartcard,
					fromdate, todate);
			System.out.println("content in common:" + content);
			double total_paid_amount = smartbillPaymentRepository.getTotalPaidAmountForSmartcard(operatorid, smartcard,
					fromdate, todate);
			double new_balance = smartbillPaymentRepository.getTotalNewBalanceForSmartcard(operatorid, smartcard);

			if (!content.isEmpty()) {
				List<Map<String, Object>> lst1 = new ArrayList<>();
				for (Map<String, Object> m : content) {
					Map<String, Object> map = new HashMap<>();
					System.out.println("testin1:");
					map.put("id", Integer.parseInt(m.get("id").toString()));
					System.out.println("testin2:");
					map.put("collection_date", m.get("log_date").toString());
					System.out.println("testin3:");
					map.put("old_balance", m.get("old_balance").toString());
					System.out.println("testin4:");
					map.put("paid_amount", m.get("paid_amount").toString());
					System.out.println("testin5:");
					map.put("paid_totalamount_card", m.get("paid_totalamount_card").toString());
					System.out.println("testin6:");
					map.put("recharge_totalamount_card", m.get("recharge_totalamount_card").toString());
					System.out.println("testin7:");
					map.put("smartcard", m.get("smartcard").toString());
					System.out.println("testin8:");
					// due_date and expiry_date
					String dueDate = m.get("due_date") != null ? m.get("due_date").toString() : "-";
					System.out.println("testin9:");
					String expiryDate = m.get("expiry_date") != null ? m.get("expiry_date").toString() : "-";
					System.out.println("testin10:");
					if (!"-".equals(dueDate)) {
						map.put("due_date", dueDate + " to " + expiryDate);
					} else {
						map.put("due_date", dueDate);
					}
					map.put("expiry_date", expiryDate);
					map.put("packages", m.get("packages").toString());
					map.put("remarks", m.get("remarks").toString());
// new_balance
					double newBalance = 0;
					if (m.get("new_balance") != null) {
						try {
							newBalance = Double.parseDouble(m.get("new_balance").toString());
						} catch (NumberFormatException e) {
							newBalance = 0; // If parsing fails, set it to 0
						}
					}

					// new_balance and extra_amount
					if (newBalance > 0) {
						// If new_balance is positive, return it as is
						map.put("new_balance", String.valueOf(newBalance));
						map.put("extra_amount", 0);
					} else if (newBalance == 0) {
						// If new_balance is zero, return it as is
						map.put("new_balance", "0");
						map.put("extra_amount", 0);
					} else {
						// If new_balance is negative, set new_balance to 0 and track extra amount
						map.put("new_balance", "0");
						map.put("extra_amount", -newBalance);
					}

					lst1.add(map);
				}

				Map<String, Object> map1 = new HashMap<>();
				map1.put("list", lst1);
				map1.put("total_paid", total_paid_amount);

				// total unpaid and extra amounts based on new_balance
				if (new_balance > 0) {
					map1.put("total_unpaid", new_balance);
					map1.put("total_excess", 0);
				} else {
					map1.put("total_unpaid", 0);
					map1.put("total_excess", -new_balance);
				}

				lst.add(map1);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getBillcollectionReportBySmartcard:" + e.getMessage());
			new ArrayList<>();
		}
		System.out.println("return list" + lst);
		return lst;
	}

	public boolean insert_paybill(String smartcard, int subid, int operatorid, double dueamount, double paidamount,
			String packages, String expirydate, int useragent, String remarks, int retailerid, int status, int type) {
		boolean result = false;
		try {

			BigDecimal oldbalance = subscriberaccountsRepository.getBillBalance(smartcard);
			double old_balance = oldbalance.doubleValue();
			Long id = 0l;
			if (useragent == 4) {
				id = smartbillPaymentRepository.getIdBySmartcardUseragent(smartcard, retailerid);

			} else {
				id = smartbillPaymentRepository.getIdySmartOpid(smartcard, operatorid);
			}

			double new_balance = 0;
			System.out.println("Ol_balance");
			if (type == 0) {
				if (old_balance > 0) {
					new_balance = dueamount - paidamount;
				} else {
					new_balance = dueamount - paidamount;
				}
			} else {
				new_balance = dueamount;
			}
			System.out.println("new_balance:" + new_balance);
			int user_agent_id = 0;
			switch (useragent) {
			case 4:
				user_agent_id = retailerid;
				break;
			case 5:
				user_agent_id = subid;

				break;
			case 2:
			case 3:
				user_agent_id = operatorid;

				break;
			default:
				break;
			}

			SmartcardBillPayment sm = new SmartcardBillPayment(subid, operatorid, smartcard,
					Dateformat.getcurrentdatetime(), BigDecimal.valueOf(old_balance), BigDecimal.valueOf(dueamount),
					BigDecimal.valueOf(paidamount), BigDecimal.valueOf(new_balance), packages, status,
					String.valueOf(useragent), remarks, expirydate, user_agent_id);

			smartbillPaymentRepository.save(sm);
			if (sm != null) {
				SmartcardBillPayment sbp = smartbillPaymentRepository.getById(id);
				sbp.setStatus(status);
				if (smartbillPaymentRepository.save(sbp) != null) {
					SubscriberAccounts sa = subscriberaccountsRepository.getBySmartcard(smartcard);

					sa.setBillbalance(BigDecimal.valueOf(new_balance));
					result = subscriberaccountsRepository.save(sa) != null;

				}

			}

		} catch (Exception e) {
			System.out.println("Exceptipn in common class insert_paybill:" + e.getMessage());
			result = false;
		}
		return result;
	}

	public List<Map<String, Object>> getSublcoDiscountlist(int operatorid, int retailerid, boolean isdistributor,
			int lcogroupid) {

		List<Map<String, Object>> updatedResponseList = new ArrayList<>();

		try {
			List<Map<String, Object>> responselist = new ArrayList<>();

			System.out.println("lcogroupid:" + lcogroupid + "operatorid:" + operatorid + "retailerid:" + retailerid
					+ "isdistributor:" + isdistributor);
			if (isdistributor) {
				responselist = retailermasterRepository.getSublcoDiscountByOpidRetailidLcogroupidDis(operatorid,
						retailerid, lcogroupid);

			} else {
				responselist = retailermasterRepository.getSublcoDiscountByOpidRetailidLcogroupid(operatorid,
						retailerid, lcogroupid);
			}
			boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(operatorid) > 0;
			System.out.println("checkdisunserlco:" + checkdisunderlco);
			if (!responselist.isEmpty()) {

				for (Map<String, Object> s : responselist) {
					double commission = 0.00;
					if (checkdisunderlco) {
						int distributorid = operatorRepository.getDistributorId(operatorid);

						int order_id = Integer.parseInt(s.get("pack_id").toString());

						boolean ischecked = distributorcommissionRepository.checkIsUsed(operatorid, distributorid,
								order_id) > 0;

						if (ischecked) {
							commission = distributorcommissionRepository.getDistributorCommission(operatorid,
									distributorid, order_id);

						}
					}

					double sublcorate = 0.00;
					double mso_amount = 0.00;
					System.out.println("checkdisunserlco:1");
					System.out.println("sublcorate:" + s.get("sublco_rate"));
					System.out.println("commission:" + commission);
					sublcorate = Double.parseDouble(s.get("sublco_rate").toString()) + commission;

					mso_amount = Double.parseDouble(s.get("mso_amount").toString()) + commission;

					System.out.println("checkdisunserlco:2" + sublcorate + "msoamount:" + mso_amount);
					Map<String, Object> map = new HashMap<>(s);

					map.put("discount_value", sublcorate);
					map.put("mso_amount", mso_amount);
					updatedResponseList.add(map);

				}
				System.out.println("responselist:" + responselist);
			}
			System.out.println("responselist1:" + responselist);

		} catch (Exception e) {
			updatedResponseList = new ArrayList<>();
			System.out.println("Exceptipn in common class getSublcoDiscountlist:" + e.getMessage());
		}
		return updatedResponseList;
	}

	public String generateUserid(String firstname) {

		// Generate a random number for uniqueness

		String num = "0214357642";
		int length = 2;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = num.charAt(random.nextInt(num.length()));
		}
		if (firstname.length() > 20) {
			firstname = firstname.substring(0, 18);
		}
		System.out.println("firstname*****:" + firstname);
		System.out.println("userid*****:" + String.valueOf(ch));
		String userid = firstname + String.valueOf(ch);
		System.out.println("userid&&&&:" + userid);
		// Construct the email

		return userid;
	}

	public boolean sublcoOnlineRechargeLog(int retailer_id, double amount, String txnid, String remarks) {
		boolean result = false;
		try {

			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailer_id);
			int opid = rm != null ? rm.getOperatorId() : 0;

			double ret_oldbalance = rm.getBalance().doubleValue();
			double cur_bal = ret_oldbalance + amount;

			RetailerRechargeLog rrl = new RetailerRechargeLog(is.msoid, retailer_id, is.msoid, amount, opid,
					ret_oldbalance, cur_bal, is.sublcoTransactionRemarks + txnid, remarks, txnid, amount,
					Dateformat.getCurrentDatetime());
			if (retailrechargelogRepository.save(rrl) != null) {
				rm.setBalance(BigDecimal.valueOf(rm.getBalance().doubleValue() + amount));
				if (retailermasterRepository.save(rm) != null) {

					OnlinePaymentLog opl = onlinepaymentlogRepository.getbytxnid(txnid);
					if (opl != null) {
						opl.setLcoWalletUpdated(is.true_isactive);
						result = onlinepaymentlogRepository.save(opl) != null;

					} else {
						OnlinePaymentLog op = onlinepaymentlogRepository.getbytxnid(txnid);
						op.setLcoWalletUpdated(is.false_isactive);
						result = onlinepaymentlogRepository.save(op) != null;

					}
				}

			} else {
				OnlinePaymentLog opl = onlinepaymentlogRepository.getbytxnid(txnid);
				opl.setLcoWalletUpdated(is.false_isactive);
				result = onlinepaymentlogRepository.save(opl) != null;
			}
		} catch (Exception e) {
			System.out.println("Exception in retaielr online recharge log:" + e.getMessage());
		} finally {
		}
		System.out.println("Recharge log result:" + result);
		return result;
	}

	public String getretailername(int retailerid) {
		String retailername = "";
		try {
			retailername = retailermasterRepository.getRetailerName(retailerid);

			retailername = retailername != null ? retailername : "-";
		} catch (Exception e) {
			System.out.println("Exception in common class getretailername:" + e.getMessage());
		}
		return retailername;
	}

	public List<Map<String, Object>> getchipidForceOpList(int lcoid) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {
			if (lcoid == 0) {
				responselist = operatorRepository.getchipidForceOpListAll();

			} else {
				responselist = operatorRepository.getchipidForceListByOpid(lcoid);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getchipidForceOpList:" + e.getMessage());
		}
		return responselist;
	}

	public static String getcurrentdatesnew() {
		Date date = new Date();
		String currentDate = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(date);
		return currentDate;
	}

	public List<PackageInformation> getPerDayAmountBysublco(String Channellist, int days, int castype, int retailerId) {
		List<PackageInformation> pack = new ArrayList<>();
		try {
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerId);
			int op_id = rm != null ? rm.getOperatorId() : 0;
			int packid = packagemasterRepository.getBasedIdBychannelist(Channellist, pt.basetype);
			PackageMaster pm = packagemasterRepository.getByPackageId(packid);
			int new_order_id = pm != null ? pm.getReferenceid() : 0;
			Packages pk = packagesRepository.getByOrderid(new_order_id);
			int new_pack_id = pk != null ? pk.getPackageid() : 0;
			int lco_group_id = operatorRepository.getlcogroupid(op_id);
			Channellist = Channellist != null ? Channellist : "0";
			Channellist = Channellist.endsWith(",") ? Channellist.substring(0, Channellist.length() - 1) : Channellist;
			List<Integer> chanlist = Arrays.stream(Channellist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			int count = getsublcoPackCount(op_id, retailerId, new_pack_id);

			if (count == 0) {
				boolean isChecked = packagemasterRepository.checkPackUnderLcoGroup(lco_group_id, packid) > 0;
				if (isChecked) {
					pack = packagemasterRepository.getPerdaySublcoAmountLcoGroup(chanlist, lco_group_id, days);
				} else {
					pack = packagemasterRepository.getPerdaySublcoAmountNotInLcoGroup(chanlist, days);
				}

			} else {

				pack = packagemasterRepository.getPerdaySublcoAmountForOther(chanlist, retailerId, days);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getPerDayAmountBysublco:" + e.getMessage());
			new ArrayList<>();
		}
		return pack;

	}

	public void insert_subscriber_recharge_log(Double recharge_amount, int sub_id, String remarks,
			String transction_id) {
		try {
			SubscriberRechargeLog srl = new SubscriberRechargeLog();

			SubscriberMst content = subscribermstRepository.getSubscriberDetails(sub_id);
			double new_balance = (content.getBalance() + recharge_amount);
			srl.setSubId(sub_id);
			srl.setCustomerAmt(recharge_amount);
			srl.setTransactionGroupType(1);
			srl.setRemarks(remarks);
			srl.setExtra1(transction_id);
			srl.setLcoId(content.getOperatorid());
			srl.setOldBalance(content.getBalance());
			srl.setNewBalance(new_balance);

			if (operatorRepository.checkIsOnlineOperator(content.getOperatorid()) > 0) {
				srl.setExtra2("CREDIT TO LCO BANK"); // lco bank
			} else {
				srl.setExtra2("CREDIT TO MSO BANK"); // mso bank
			}

			int txncount = subrechargeLogRepository.countbytransactionid(transction_id);

			if (txncount == 0) {

				if (subrechargeLogRepository.save(srl) != null)

				{
					SubscriberMst sub = subscribermstRepository.getSubscriberById(sub_id);
					sub.setBalance(sub.getBalance() + recharge_amount);
					subscribermstRepository.save(sub);

				}

			}

		} catch (Exception e) {
			System.out.println("Exception in common class insert_subscriber_recharge_log:" + e.getMessage());
		}
	}

	public void generateQRCodeImage(String text, int width, int height, String filePath)
			throws WriterException, IOException {
		QRCodeWriter qrCodeWriter = new QRCodeWriter();
		BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, width, height);
		Path path = FileSystems.getDefault().getPath(filePath);
		MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path); // You can change "PNG" to other formats if needed

//	        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//	        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", baos);
//	        ByteArrayResource resource = new ByteArrayResource(baos.toByteArray());

	}

	public void generateQRCodeImage(String text, String label, int width, int height, String filePath)
			throws WriterException, IOException {
		try {
			// Step 1: Generate QR code
			QRCodeWriter qrCodeWriter = new QRCodeWriter();
			BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, width, height);

			BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(bitMatrix);

			// Step 2: Create new image with extra space for label
			int extraHeight = 40; // space for label text
			BufferedImage combined = new BufferedImage(width, height + extraHeight, BufferedImage.TYPE_INT_RGB);

			Graphics2D g = combined.createGraphics();

			// White background
			g.setColor(Color.WHITE);
			g.fillRect(0, 0, width, height + extraHeight);

			// Draw QR image
			g.drawImage(qrImage, 0, 0, null);

			// Step 3: Draw label text centered at bottom
			if (label != null && !label.trim().isEmpty()) {
				g.setColor(Color.BLACK);
				g.setFont(new Font("Arial", Font.BOLD, 18));

				FontMetrics fm = g.getFontMetrics();
				int textWidth = fm.stringWidth(label);
				int x = (width - textWidth) / 2;
				int y = height + ((extraHeight - fm.getHeight()) / 2) + fm.getAscent();

				g.drawString(label, x, y);
			}

			g.dispose();

			// Step 4: Save image
			Path path = FileSystems.getDefault().getPath(filePath);
			ImageIO.write(combined, "PNG", path.toFile());

		} catch (Exception e) {
			System.out.println("Exception in generateQRCodeImage: " + e.getMessage());
		}
	}

	public String generate_tid(int n) {

		// length is bounded by 256 Character
		byte[] array = new byte[256];
		new Random().nextBytes(array);

		String randomString = new String(array, Charset.forName("UTF-8"));

		// Create a StringBuffer to store the result
		StringBuilder r = new StringBuilder();

		// Append first 20 alphanumeric characters
		// from the generated random String into the result
		for (int k = 0; k < randomString.length(); k++) {

			char ch = randomString.charAt(k);

			if (((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')) && (n > 0)) {

				r.append(ch);
				n--;
			}
		}

		// return the resultant string
		return r.toString();
	}

	public boolean Success(String payment_id, String order_id, int opid, String status, String resp_msg, String remarks,
			int log_status, String signature, String generated_signature, int type) {
		boolean result = false;
		try {
			System.out.println("log_status: " + log_status);
			System.out.println("status: " + status);

			OnlinePaymentLog online_obj = onlinepaymentlogRepository.getOnlinePaymentLogByOrderId(order_id);

			OnlinePaymentLog oldobj = onlinepaymentlogRepository
					.getOnlinePaymentLogByTransactionIdStatus(online_obj.getTransactionId());
			String response = order_id + "|" + payment_id + "|" + generated_signature;
			oldobj.setStatus(status);
			oldobj.setRespMsg(resp_msg);
			oldobj.setErrorMsg(signature);
			oldobj.setExtra2(payment_id);
			oldobj.setResponse(response);
			oldobj.setRemarks(remarks);
			oldobj.setTEndTime(Dateformat.getCurrentDatetime());
			// update the new data
			if (onlinepaymentlogRepository.save(oldobj) != null) {

				boolean f = rechargelogRepository.checkExistingTransaction(online_obj.getUserId(),
						online_obj.getTransactionId(), online_obj.getAmount(), online_obj.getTransactionId()) > 0;

				if (log_status == 0 && !f) {
					result = recharge(opid, online_obj.getTransactionId(), remarks, type);
				} else if (log_status == 0) {
					result = true;

					String message = online_obj.getTransactionId() + ": LCO :" + opid;
					Dummy dm = new Dummy(message, is.razorpayRemarks, Dateformat.getCurrentDatetime());
					dummyRepository.save(dm);

				}
			} else {
				System.out.println("Already wallet updated");
			}

		} catch (Exception e) {
			System.out.println("Exception in common class Success:" + e.getMessage());
		}
		return result;
	}

	public List<Integer> getAreaList(int retailerid) {
		List<Integer> arealist = new ArrayList<>();
		try {
			String areaid = getOnlyAreaIdByopidAndRetailerId(retailerid);

			if (areaid != null && !areaid.isEmpty()) {
				arealist = Arrays.stream(areaid.split(",")).map(String::trim).map(Integer::parseInt)
						.collect(Collectors.toList());
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getAreaList:" + e.getMessage());
		}
		return arealist;
	}

	public List<?> getOpLoginReportList(int type, int operatorid, String role, String fromdate, String todate,
			String username, boolean issublco) {

		try {

			System.out.println("issublco:" + issublco);
			boolean isreception = role.equalsIgnoreCase(is.rolereception);
			int useragent = getUseragentByRole(role);
			List<Integer> arealist = new ArrayList<>();
			boolean isdistributor = checkDistributor(operatorid);
			boolean isoperator = role.equalsIgnoreCase(is.operator);
			int opid = 0;// for sublco
			int retailerid = 0;
			List<Integer> intoplist = issublco ? null : getOperatorListByDistributor(operatorid);

			RetailerMaster rm = null;

			if (issublco) {
				rm = retailermasterRepository.getRetailerByUsername(username);
				if (rm != null) {
					retailerid = rm.getRetailerId();
					opid = rm.getOperatorId();
					arealist = getAreaList(retailerid);
					System.out.println("arealist:" + arealist);
				}
			}
			switch (type) {
			case 1:// suspendlist
				if (issublco) {
					return subscribermstRepository.getSublcoSuspendList(arealist, opid);
				} else {

					return subscribermstRepository.getSuspendListByOpid(intoplist);
				}

			case 2:// active status list
				if (issublco) {
					return subscribermstRepository.getSublcoActiveList(arealist, opid);
				} else {

					return subscribermstRepository.getActiveStatusSubListByOpid(intoplist);
				}
			case 3:// deactive status list
				if (issublco) {
					return subscribermstRepository.getSublcoDeactiveList(arealist, opid);
				} else {

					return subscribermstRepository.getDeactiveStatusSubListByOpid(intoplist);
				}

			case 4:// todaty recharge list
			case 5:// yesterday recharge

				if (issublco) {
					return getRechargeDetailsforSublco(retailerid, role, fromdate, todate, username);
				} else {
					return getTodayRechargeReportByOperatorid(operatorid, role, fromdate, todate, username);
				}

			case 6:// today expiry
				if (issublco) {
					return subscribermstRepository.getSublcoTodayOrTomorrowExpiryList(arealist, opid, is.todayexpiry);
				} else {

					return subscribermstRepository.getExpirysublistOpidDays(intoplist, is.todayexpiry);
				}
			case 7:// tomorrow expiry
				if (issublco) {
					return subscribermstRepository.getSublcoTodayOrTomorrowExpiryList(arealist, opid,
							is.tomorrowexpiry);
				} else {

					return subscribermstRepository.getExpirysublistOpidDays(intoplist, is.tomorrowexpiry);
				}
			case 8:// yesterday expiry

				return subscribermstRepository.getExpirysublistOpidDays(intoplist, is.yesterdayexpiry);

			case 9:// area change
				if (issublco) {
					return subscribermstRepository.getSublcoArechangeList(arealist, opid);
				} else {

					return subscribermstRepository.getAreachangeListByOpid(intoplist);
				}

			case 10:// new subscriber
				if (issublco) {
					return subscribermstRepository.getSublcoNewSubscriberList(arealist, opid);
				} else {

					return subscribermstRepository.getNewSubscriberlistByOpid(intoplist);
				}

			case 11:// active subscription
				if (issublco) {
					return subscribermstRepository.getSublcoActiveSubscriptionList(arealist, opid);
				} else {

					return subscribermstRepository.getActiveSubscriptionListByOpid(intoplist);
				}
			case 12:// deactive subscription
				if (issublco) {
					return subscribermstRepository.getSublcoDeactiveSubscriptionList(arealist, opid);
				} else {

					return subscribermstRepository.getDeactiveSubscriptionListByOpid(intoplist);
				}

			case 13:// total connection
				// mobile application so type 1 for total connection
				type = 1;
				if (issublco) {
//					RetailerMaster rm = retailermasterRepository.getRetailerByUsername(username);
					if (rm != null) {
//						retailerid = rm.getRetailerId();
//						opid = rm.getOperatorId();
						return getOperatorDashboardReport(retailerid, isreception, useragent, type, isdistributor,
								isoperator, role);
					}
				} else {
					return getOperatorDashboardReport(operatorid, isreception, useragent, type, isdistributor,
							isoperator, role);
				}

			case 14:// first time activation
				// mobile application so type 4 is first time activation
				type = 4;
				if (issublco) {

					if (rm != null) {
//						retailerid = rm.getRetailerId();
//						opid = rm.getOperatorId();

						return getOperatorDashboardReport(retailerid, isreception, useragent, type, isdistributor,
								isoperator, role);
					}
				} else {
					return getOperatorDashboardReport(operatorid, isreception, useragent, type, isdistributor,
							isoperator, role);
				}
			default:
				throw new IllegalArgumentException("Invalid type");

			}

		} catch (Exception e) {
			System.out.println("Exception in getoplist:" + e.getMessage());
			return new ArrayList<>();
		}

	}

	private List<Map<String, Object>> getRechargeDetailsforSublco(int retailerid, String role, String fromdate,
			String todate, String username) {
		List<Map<String, Object>> lst = new ArrayList<>();
		try {
			boolean is_wallet = checkWalletBalance(retailerid);
			List<Map<String, Object>> lst3 = new ArrayList<>();
			List<Map<String, Object>> content = new ArrayList<>();
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			int opid = rm != null ? rm.getOperatorId() : 0;
			double total = 0.0;
			double base = 0.0;
			double addon = 0.0;
			double alacarte = 0.0;
			double TotalCustomerAMT = 0.0;
			if (is_wallet) {
				content = rechargelogRepository.getRetailerWalletRechargeList(fromdate, todate, opid, retailerid);
				total = rechargelogRepository.getRetailerRechargeWalletTotalAmount(fromdate, todate, opid, retailerid)
						.doubleValue();
				base = rechargelogRepository
						.getRetailerRechargeWalletCustomeramount(fromdate, todate, opid, retailerid, pt.addontype)
						.doubleValue();// type 2 for base
				addon = rechargelogRepository
						.getRetailerRechargeWalletCustomeramount(fromdate, todate, opid, retailerid, pt.channeltype)
						.doubleValue();// for addon type 3
				alacarte = rechargelogRepository
						.getRetailerRechargeWalletCustomeramount(fromdate, todate, opid, retailerid, pt.channellist)
						.doubleValue();// for type 4 alacarte
				TotalCustomerAMT = rechargelogRepository
						.getRetailerRechargeWalletTotalAmount(fromdate, todate, opid, retailerid).doubleValue();
			} else {
				content = rechargelogRepository.getRetailerRechargeList(fromdate, todate, opid, retailerid);
				total = rechargelogRepository.getRetailerRechargeTotalamount(fromdate, todate, opid, retailerid)
						.doubleValue();
				base = rechargelogRepository
						.getRetailerRechargeCustomeramount(fromdate, todate, opid, retailerid, pt.addontype)
						.doubleValue();// base type 2
				addon = rechargelogRepository
						.getRetailerRechargeCustomeramount(fromdate, todate, opid, retailerid, pt.channeltype)
						.doubleValue();// for addon type 3
				alacarte = rechargelogRepository
						.getRetailerRechargeCustomeramount(fromdate, todate, opid, retailerid, pt.channellist)
						.doubleValue();// for type 4 alacarte
				TotalCustomerAMT = rechargelogRepository
						.getRetailerRechargeTotalcustomeramount(fromdate, todate, opid, retailerid).doubleValue();
			}
			double TotalLcoAmt = 0.0;

			if (opid != 0 && opid > 0) {

				if (!content.isEmpty()) {
					Map<String, Object> map2 = new HashMap<>();
					for (Map<String, Object> s1 : content) {
						Map<String, Object> submap = new HashMap<>();
						String smartcard = s1.get("smartcard").toString();
						submap.put("smartcard", s1.get("smartcard").toString());
						submap.put("customername", s1.get("customername").toString());
						submap.put("mobileno", s1.get("mobileno").toString());

						List<Map<String, Object>> rechargelist = new ArrayList<>();
						if (is_wallet) {
							rechargelist = rechargelogRepository.getRetailerRechargeListWalletBySmartOpRetaielridDate(
									fromdate, todate, opid, retailerid, smartcard);
						} else {
							rechargelist = rechargelogRepository.getRetailerRecahrgeListBySmartOpRetaileridDate(
									fromdate, todate, opid, retailerid, smartcard);
						}

						double sum_of_mrp = 0.0;
						double sum_of_tax = 0.0;
						double sum_cus_amount = 0.0;
						double Lco_Amount_Total = 0.0;

						if (!rechargelist.isEmpty()) {
							List<Map<String, Object>> lst1 = new ArrayList<>();
							for (Map<String, Object> map1 : rechargelist) {

								Map<String, Object> rechargedet = new HashMap<>();
								Lco_Amount_Total += Double.parseDouble(map1.get("lcoamount").toString());
								rechargedet.put("transaction_date", map1.get("transactiondate").toString());
								rechargedet.put("packagename", map1.get("productname").toString());
								rechargedet.put("days", map1.get("days").toString());
								rechargedet.put("tax", map1.get("tax").toString());
								rechargedet.put("mrp", map1.get("mrp").toString());
								rechargedet.put("customer_amount", map1.get("customeramount").toString());
								rechargedet.put("lco_amount", map1.get("lcoamount").toString());
								rechargedet.put("lco_commission", map1.get("lcocommission").toString());
								rechargedet.put("expiry_date", map1.get("expiry_date").toString());
								rechargedet.put("is_refund", map1.get("isrefund").toString());
								rechargedet.put("package_type", map1.get("transactionremarks2"));
								lst1.add(rechargedet);

							}
							TotalLcoAmt += Lco_Amount_Total;
							submap.put("product", lst1);
							submap.put("boxid", s1.get("boxid").toString());
							submap.put("address", s1.get("address").toString());
							submap.put("sum_mrp", sum_of_mrp);
							submap.put("sum_tax", sum_of_tax);
							submap.put("sum_customer", sum_cus_amount);
							submap.put("sum_lco", Lco_Amount_Total);

							lst3.add(submap);
						}

					}
					map2.put("content", lst3);
					map2.put("lco_base_total", base);
					map2.put("lco_addon_total", addon);
					map2.put("lco_alacarte_total", alacarte);
					map2.put("lco_all_total", total);
					map2.put("total_cus_amt", TotalCustomerAMT);
					map2.put("total_lco_amt", TotalLcoAmt);
					map2.put("total_amount", base + addon + alacarte);
					lst.add(map2);

				}

			}

		} catch (Exception e) {
			return new ArrayList<>();
		}
		return lst;
	}

	// recharge details for current date
	private List<Map<String, Object>> getTodayRechargeReportByOperatorid(int operatorid, String role, String fromdate,
			String todate, String username) {
		List<Map<String, Object>> lst = new ArrayList<>();
		try {
			int useragent = getUseragentByRole(role);

			String uagent = "";
			if (useragent == 2) {
				uagent = "2,3";// for operator and distributor id
			} else {
				uagent = String.valueOf(useragent);

			}

			List<Map<String, Object>> lst3 = new ArrayList<>();
			List<Map<String, Object>> responsemap = getSubscriberRechargeListByOpidFromdateTodateUseragent(operatorid,
					fromdate, todate, useragent, uagent, username);
			DecimalFormat df2 = new DecimalFormat(".##");
			if (!responsemap.isEmpty()) {

				boolean isAreaCusNo = checkDummyAreaCustomerno();

				double sum_cus_amount = 0;
				double Lco_Amount_Total = 0;
				double lco_comission = 0;
				int count = 0;
				Map<String, Object> map2 = new HashMap<>();

				for (Map<String, Object> map : responsemap) {

					String smartcard = map.get("smartcard").toString();
					List<Map<String, Object>> rechargelist = getrRechargeDetailsByOpidFromdateTodateUseragent(
							operatorid, fromdate, todate, useragent, uagent, smartcard, username);

					System.out.println("rechargelist:" + rechargelist);
					if (!rechargelist.isEmpty()) {
						Map<String, Object> submap = new HashMap<>();
						submap.put("smartcard", smartcard);
						submap.put("customername", map.get("customername").toString());
						submap.put("mobileno", map.get("mobileno").toString());
						List<Map<String, Object>> lst1 = new ArrayList<>();
						count += 1;

						for (Map<String, Object> map1 : rechargelist) {
							Map<String, Object> rechargedet = new HashMap<>();

							Lco_Amount_Total = Boolean.parseBoolean(map1.get("isrefund").toString()) ? Lco_Amount_Total
									: (Lco_Amount_Total += Double.parseDouble(map1.get("lcoamount").toString()));
							//
							sum_cus_amount = Boolean.parseBoolean(map1.get("isrefund").toString()) ? sum_cus_amount
									: (sum_cus_amount += Double.parseDouble(map1.get("customeramount").toString()));
							//
							lco_comission = Boolean.parseBoolean(map1.get("isrefund").toString()) ? lco_comission
									: (lco_comission += Double.parseDouble(map1.get("lcocommission").toString()));

							String doneby = "";

							switch (map1.get("extra3").toString()) {
							case "1":
								doneby = "By MSO";
								break;
							case "2":
							case "3":
								doneby = "By LCO";
								break;
							case "4":
								doneby = "By SUBLCO";
								break;
							case "5":
								doneby = "By CUS";
								break;
							default:
								break;
							}

							rechargedet.put("transaction_date", map1.get("transactiondate").toString());
							rechargedet.put("packagename", map1.get("productname").toString());
							rechargedet.put("days", map1.get("days").toString());
							rechargedet.put("tax", map1.get("tax").toString());
							rechargedet.put("mrp", map1.get("mrp").toString());
							rechargedet.put("customer_amount", map1.get("customeramount").toString());
							rechargedet.put("lco_amount", map1.get("lcoamount").toString());
							rechargedet.put("lco_commission", map1.get("lcocommission").toString());
							rechargedet.put("expiry_date", map1.get("expiry_date").toString());
							rechargedet.put("is_refund", map1.get("isrefund").toString());

							if (useragent == 4) {
								RetailerMaster obj = retailermasterRepository
										.getRetailerMasterByRetailerId(Integer.parseInt(map1.get("extra1").toString()));
								rechargedet.put("package_type", map1.get("transactionremarks2") + " " + doneby + " ("
										+ obj.getRetailerName() + "-" + obj.getRetailerId() + ")");
							} else {
								rechargedet.put("package_type", map1.get("transactionremarks2") + " " + doneby);
							}
							lst1.add(rechargedet);
						}
						submap.put("product", lst1);
						submap.put("boxid", map.get("boxid").toString());
						if (!isAreaCusNo) {
							submap.put("address", map.get("address").toString());// <----------------------------------
						} else {
							SubscriberAccounts subacc = getDummyareaDetailsBySmartcard(smartcard);

							submap.put("address",
									"Area & Cus no (" + subacc.getDummyarea() + " - " + subacc.getCustomerno() + ")");
						}

						lst3.add(submap);
					}
				}
				map2.put("content", lst3);
				map2.put("mso_amt", df2.format(Lco_Amount_Total));// <------MSO AMT(UI) && GRAND TOTAL AMOUNT(REPORT)
				map2.put("lco_amt", df2.format(lco_comission));// <------LCO AMT(UI)
				map2.put("cus_amt", df2.format(sum_cus_amount));// <------CUS AMT(UI)
				map2.put("count", count);
				lst.add(map2);

				return lst;
			} else {
				return new ArrayList<>();
			}

		} catch (Exception e) {
			return new ArrayList<>();
		}

	}

	public List<?> getOpDashboardReportList(int type, boolean isreception, int operatorid, int month, int year,
			String fromdate, String todate, int useragent, boolean isoperator, String username, boolean isdistributor,
			String role) {
		System.out.println("month:" + month + "year:" + year + "fromdate:" + fromdate + "todate:" + todate);
		switch (type) {
		case 1:// connection
			if (useragent == 4) {
				RetailerMaster rm = retailermasterRepository.getRetailerByUsername(username);
				operatorid = rm != null ? rm.getRetailerId() : 0;

			}
			return getOperatorDashboardReport(operatorid, isreception, useragent, type, isdistributor, isoperator,
					role);
		case 2:// not expiry

			if (isdistributor && isoperator) {
				List<Integer> intoplist = getOperatorListByDistributor(operatorid);
				return operatorRepository.getOpDashboardReceptionActivePackageReportDis(intoplist);

			} else {

				return isreception ? operatorRepository.getOpDashboardReceptionActivePackageReport(operatorid)
						: operatorRepository.getOpDashboardAllActivePackageReport(operatorid);
			}

		case 3:// expiry

			if (isdistributor && isoperator) {
				List<Integer> intoplist = getOperatorListByDistributor(operatorid);

				return operatorRepository.getOpDashboardReceptionDeactivePackageReportDis(intoplist);

			} else {
				return isreception ? operatorRepository.getOpDashboardReceptionDeactivePackageReport(operatorid)
						: operatorRepository.getOpDashboardAllDeactivePackageReport(operatorid);
			}
		case 4:// new
			if (useragent == 4) {
				RetailerMaster rm = retailermasterRepository.getRetailerByUsername(username);
				operatorid = rm != null ? rm.getRetailerId() : 0;
				return getOperatorDashboardReport(operatorid, isreception, useragent, type, isdistributor, isoperator,
						role);
			} else {
				return getOperatorDashboardReport(operatorid, isreception, useragent, type, isdistributor, isoperator,
						role);
			}
		case 5:// block

			if (isdistributor && isoperator) {
				List<Integer> intoplist = getOperatorListByDistributor(operatorid);
				return operatorRepository.getOpDashboardReceptionBlockReportDis(intoplist);

			} else {
				return isreception ? operatorRepository.getOpDashboardReceptionBlockReport(operatorid)
						: operatorRepository.getOpDashboardAllBlockReport(operatorid);
			}

		case 6:// box in hand
			if (isoperator) {// check given role is isoperator
				Operator op = operatorRepository.getOperatorByUserid(username);
				int opid = op != null ? op.getOperatorid() : 0;
				List<Integer> intoplist = getOperatorListByDistributor(op.getOperatorid());
				return smartcardallocationRepository.getOperatorCartonBoxDetails(intoplist);
			} else {
				return isreception ? operatorRepository.getOpDashboardReceptionBoxInHand(operatorid)
						: operatorRepository.getOpDashboardAllBoxInHand(operatorid);
			}
		case 7:// total box

			if (isdistributor && isoperator) {
				List<Integer> intoplist = getOperatorListByDistributor(operatorid);
				return operatorRepository.getOpDashboardReceptionTotalBoxDis(intoplist);

			} else {

				return isreception ? operatorRepository.getOpDashboardReceptionTotalBox(operatorid)
						: operatorRepository.getOpDashboardAllTotalBox(operatorid);
			}

		case 8:// recharge report
			return getopdashboardrechargereport(isreception, operatorid, month, year, type);

		case 9:// retailer report
			return retailermasterRepository.getRetailerListByOperatorId(operatorid);

		case 10:// cancel subscription
			return rechargelogRepository.getCancelsubReportByFromdateTodateOpId(fromdate, todate, operatorid);
		case 11:// productwise report
			return new ArrayList<>();
		case 12:// area wise
			return new ArrayList<>();

		default:
			throw new IllegalArgumentException("Invalid type");
		}
	}

	public boolean recharge(int lco_id, String transac_id, String remarks, int type) {
		boolean result = false;
		try {

			int month = Dateformat.getduemonth();
			int year = Dateformat.getdueyear();
			long bill_no = getmaxbillno(year, month);
			bill_no = bill_no + 1;
			String remarks1 = "";
			if (type == 1)// web portal
			{
				remarks1 = "lco portal :: txnid:" + transac_id;
			} else {
				remarks1 = "online payment mobile :: txnid:" + transac_id;
			}

			OnlinePaymentLog ol = onlinepaymentlogRepository.getbytxnid(transac_id);
			double op_bal = getOperatorBalance(lco_id);
			double cur_bal = op_bal + ol.getAmount().doubleValue();
			RechargeLog content = new RechargeLog(is.msoid, is.msoid, ol.getAmount().doubleValue(), lco_id,
					String.valueOf(lco_id), op_bal, cur_bal, bill_no, remarks1, remarks, transac_id,
					Dateformat.getcurrentdatetime());

			if (rechargelogRepository.save(content) != null) {

				Operator op = operatorRepository.getOperatorByOperatorId(lco_id);
				op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() + ol.getAmount().doubleValue()));
				result = operatorRepository.save(op) != null;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class recharge:" + e.getMessage());
		}

		return result;
	}

	public void updatePaymentLog(OnlinePaymentLog ol, String response, String errorMsg, String respMsg, String remarks,
			String status) {
		if (ol != null) {
			ol.setResponse(response);
			ol.setErrorMsg(errorMsg);
			ol.setRespMsg(respMsg);
			ol.setRemarks(remarks);
			ol.setStatus(status);
			ol.setTEndTime(Dateformat.getcurrentdatetime());
			onlinepaymentlogRepository.save(ol);
		}
	}

	public boolean SublcoSuccess(String payment_id, String order_id, int opid, String status, String resp_msg,
			String remarks, int log_status, String signature, String generated_signature, int type, String android_id,
			String device_id) {
		boolean result = false;
		try {
			System.out.println("log_status: " + log_status);
			System.out.println("status: " + status);

			OnlinePaymentLog online_obj = onlinepaymentlogRepository.getOnlinePaymentLogByOrderId(order_id);

			OnlinePaymentLog oldobj = onlinepaymentlogRepository
					.getOnlinePaymentLogByTransactionIdStatus(online_obj.getTransactionId());
			String response = order_id + "|" + payment_id + "|" + generated_signature;
			oldobj.setStatus(status);
			oldobj.setRespMsg(resp_msg);
			oldobj.setErrorMsg(signature);
			oldobj.setExtra2(payment_id);
			oldobj.setResponse(response);
			oldobj.setRemarks(remarks);
			oldobj.setTEndTime(Dateformat.getCurrentDatetime());
			// update the new data
			if (onlinepaymentlogRepository.save(oldobj) != null) {

				boolean f = retailerrecharlogRepository.checkExistingTransaction(online_obj.getUserId(),
						online_obj.getTransactionId(), online_obj.getAmount(), online_obj.getTransactionId()) > 0;

				if (log_status == 0 && !f) {
					result = Sublcorecharge(opid, online_obj.getTransactionId(), remarks, type, android_id, device_id);
				} else if (log_status == 0) {
					result = true;

					String message = online_obj.getTransactionId() + ": LCO :" + opid;
					Dummy dm = new Dummy(message, is.razorpayRemarks, Dateformat.getCurrentDatetime());
					dummyRepository.save(dm);

				}
			} else {
				System.out.println("Already wallet updated");
			}

		} catch (Exception e) {
			System.out.println("Exception in common class Success:" + e.getMessage());
		}
		return result;
	}

	public boolean Sublcorecharge(int retailer_id, String transac_id, String remarks, int type, String android_id,
			String device_id) {
		boolean result = false;
		try {

			String remarks1 = "";
			if (type == 1) {
				remarks1 = is.sublcoTransactionRemarks + transac_id;
			} else {
				remarks1 = android_id + ":" + device_id;
			}
			OnlinePaymentLog ol = onlinepaymentlogRepository.getbytxnid(transac_id);
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailer_id);

			double oldret_balance = rm.getBalance().doubleValue();
			int opid = rm.getOperatorId();
			double cur_bal = oldret_balance + ol.getAmount().doubleValue();

			RetailerRechargeLog content = new RetailerRechargeLog(is.msoid, retailer_id, is.msoid,
					ol.getAmount().doubleValue(), opid, oldret_balance, cur_bal, remarks1, remarks, transac_id,
					ol.getAmount().doubleValue(), Dateformat.getcurrentdatetime());

			if (retailerrecharlogRepository.save(content) != null) {
				System.out.println("gointo retailer update----");
				rm.setBalance(BigDecimal.valueOf(cur_bal));

				result = retailermasterRepository.save(rm) != null;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class Retailerrecharge:" + e.getMessage());
		}

		return result;
	}

	public boolean SubscriberSuccess(String payment_id, String order_id, int subid, String status, String resp_msg,
			String remarks, int log_status, String signature, String generated_signature) {
		boolean result = false;
		try {
			System.out.println("log_status: " + log_status);
			System.out.println("status: " + status);

			SubscriberOnlinePaymentLog online_obj = subonlinePaymentLogRepository
					.getSubscriberOnlinePaymentLogByOrderid(order_id);

			SubscriberOnlinePaymentLog subol = subonlinePaymentLogRepository
					.getSubscriberOnlinePaymentLogByTransactionIdStatus(online_obj.getTransactionId());
			subol.setStatus(status);
			subol.setExtra2(payment_id);
			subol.setRespMsg(resp_msg);
			subol.setResponse(order_id + "|" + payment_id + "|" + generated_signature);
			subol.setRemarks(remarks);
			subol.setTEndTime(Dateformat.getCurrentDatetime());

			if (subonlinePaymentLogRepository.save(subol) != null) {
				int txncount = subrechargeLogRepository.countbytransactionid(online_obj.getTransactionId());

				if (log_status == 0 && txncount == 0) {
					System.out.println("gong to recharge");
					result = Subscriberrecharge(subid, online_obj.getTransactionId(), remarks);
				} else if (log_status == 0) {
					result = true;

					String message = online_obj.getTransactionId() + ": subscriber :" + subid;
					Dummy dm = new Dummy(message, is.razorpayRemarks, Dateformat.getCurrentDatetime());
					dummyRepository.save(dm);

				}
			} else {
				System.out.println("Already wallet updated");
			}

		} catch (Exception e) {
			System.out.println("Exception in common class SubscriberSuccess:" + e.getMessage());
		}
		return result;
	}

	public boolean Subscriberrecharge(int sub_id, String transaction_id, String remarks) {
		boolean result = false;
		try {

			SubscriberMst content = subscribermstRepository.getSubscriberById(sub_id);

			double recharge_amount = subonlinePaymentLogRepository.getAmount(sub_id, transaction_id).doubleValue();

			double new_balance = (content.getBalance() + recharge_amount);

			SubscriberRechargeLog srl = new SubscriberRechargeLog(sub_id, recharge_amount, is.msoid, remarks,
					transaction_id, content.getOperatorid(), content.getBalance(), new_balance,
					Dateformat.getcurrentdatetime());

			if (operatorRepository.checkIsOnlineOperator(content.getOperatorid()) > 0) {
				srl.setExtra2("CREDIT TO LCO BANK"); // lco bank
			} else {
				srl.setExtra2("CREDIT TO MSO BANK"); // mso bank
			}

			if (subrechargeLogRepository.save(srl) != null) {

				content.setBalance(new_balance);

				result = subscribermstRepository.save(content) != null;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class SubscriberSuccess:" + e.getMessage());
		}
		System.out.println("Recharge log SubscriberSuccess:" + result);
		return result;
	}

	public void updateSubscriberPaymentLog(SubscriberOnlinePaymentLog ol, String response, String errorMsg,
			String respMsg, String remarks, String status) {
		if (ol != null) {
			ol.setResponse(response);
			ol.setRespMsg(respMsg);
			ol.setRemarks(remarks);
			ol.setStatus(status);
			ol.setTEndTime(Dateformat.getcurrentdatetime());
			subonlinePaymentLogRepository.save(ol);
		}
	}

	public boolean agriPaysettransaction(int lco_id, String transaction_id, String resp_msg, String errormsg,
			String tspl_response, String remarks, String status_code, int type) {
		boolean result = false;
		try {
			if (transaction_id != null) {
				OnlinePaymentLog olp = onlinepaymentlogRepository
						.getOnlinePaymentLogByTransactionidUserid(transaction_id, String.valueOf(lco_id));
				olp.setRespMsg(resp_msg);
				olp.setResponse(tspl_response);
				olp.setErrorMsg(errormsg);
				olp.setRemarks(remarks);
				olp.setStatus(resp_msg);
				olp.setTEndTime(Dateformat.getcurrentdatetime());

				if (onlinepaymentlogRepository.save(olp) != null) {

					OnlinePaymentLog obj = onlinepaymentlogRepository.getbytxnid(transaction_id);

					if (obj.getId() > 0) {

						boolean f = rechargelogRepository.checkExistingTransaction(obj.getUserId(), transaction_id,
								obj.getAmount(), transaction_id) > 0;

						if (Integer.parseInt(status_code) == 0 && !f) {
							result = recharge(lco_id, transaction_id, remarks, type);
						} else if (Integer.parseInt(status_code) == 0) {

							Dummy dm = new Dummy(tspl_response, is.razorpayRemarks, Dateformat.getCurrentDatetime());
							dummyRepository.save(dm);
							result = true;
						}
					} else {
						Dummy dm = new Dummy(tspl_response, is.notGettingRemarks, Dateformat.getCurrentDatetime());
						dummyRepository.save(dm);

					}
				} else {
					Dummy dm = new Dummy(tspl_response, is.onlinePaymentNotUpdateRemarks,
							Dateformat.getCurrentDatetime());
					dummyRepository.save(dm);

				}
			} else {
				Dummy dm = new Dummy(tspl_response, is.transcationNullRemarks, Dateformat.getCurrentDatetime());
				dummyRepository.save(dm);

			}
		} catch (Exception e) {
			System.out.println("Exception in common class agriPaysettransaction:" + e.getMessage());
		} finally {
		}

		return result;
	}

	public boolean sublcoSetTransaction(int retid, String transaction_id, String resp_msg, String errormsg,
			String tspl_response, String remarks, String status_code, int type, String android_id, String device_id) {
		boolean result = false;
		try {

			OnlinePaymentLog olp = onlinepaymentlogRepository.getOnlinePaymentLogByTransactionidUserid(transaction_id,
					String.valueOf(retid));
			olp.setRespMsg(resp_msg);
			olp.setResponse(tspl_response);
			olp.setErrorMsg(errormsg);
			olp.setRemarks(remarks);
			olp.setStatus(resp_msg);
			olp.setTEndTime(Dateformat.getcurrentdatetime());
			onlinepaymentlogRepository.save(olp);

			System.out.println("repose code:" + status_code);
			if (Integer.parseInt(status_code) == 0) {
				System.out.println("gong to recharge");
				result = Sublcorecharge(retid, transaction_id, remarks, type, android_id, device_id);
			}
		} catch (Exception e) {
			System.out.println(" Exception in common class sublcoSetTransaction" + e.getMessage());
		}

		return result;
	}

	public List<Map<String, Object>> getFirstTimeActivationReportList(String fromdate, int month, int year, int type,
			int operatorid, int castype, int reportype, boolean isreception) {
		List<Map<String, Object>> responsemap = new ArrayList<>();
		try {

			if (type == 1) {// datewise
				if (operatorid == 0) {
					if (isreception) {
						responsemap = subscriberaccountsRepository.getFirsttimeIsreceptionReportByDateCastype(fromdate,
								castype);
					} else {
						responsemap = subscriberaccountsRepository.getFirsttimeAllReportByDateCastype(fromdate,
								castype);
					}
				} else {
					if (isreception) {
						responsemap = subscriberaccountsRepository
								.getFirsttimeIsreceptionReportByDateCastypeOpid(fromdate, castype, operatorid);
					} else {
						responsemap = subscriberaccountsRepository.getFirsttimeAllReportByDateCastypeOpid(fromdate,
								castype, operatorid);
					}
				}
			} else if (type == 2) {// monthwise
				if (operatorid == 0) {
					if (isreception) {
						responsemap = subscriberaccountsRepository
								.getFirsttimeIsreceptionReportByMonthYearCastype(month, year, castype);

					} else {
						responsemap = subscriberaccountsRepository.getFirsttimeAllReportByMonthYearCastype(month, year,
								castype);
					}
				} else {
					if (isreception) {
						responsemap = subscriberaccountsRepository
								.getFirsttimeIsreceptionReportByMonthYearCastypeOpid(month, year, castype, operatorid);
					} else {
						responsemap = subscriberaccountsRepository.getFirsttimeAllReportByMonthYearCastypeOpid(month,
								year, castype, operatorid);
					}
				}
			} else {// yearwise
				if (operatorid == 0) {
					if (isreception) {

						responsemap = subscriberaccountsRepository.getFirsttimeIsreceptionReportByYearCastype(year,
								castype);
					} else {
						responsemap = subscriberaccountsRepository.getFirsttimeAllReportByYearCastype(year, castype);
					}
				} else {
					if (isreception) {
						responsemap = subscriberaccountsRepository.getFirsttimeIsreceptionReportByYearCastypeOpid(year,
								castype, operatorid);
					} else {
						responsemap = subscriberaccountsRepository.getFirsttimeAllReportByYearCastypeOpid(year, castype,
								operatorid);
					}
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getFirstTimeActivationReportList:" + e.getMessage());
		}
		return responsemap;
	}

	public int getSubscriberAccountscastype(String smartcard) {
		int castype = 0;
		try {
			castype = subscriberaccountsRepository.findByCastype(smartcard);

		} catch (Exception e) {
			System.out.println("Exception in common class getSubscriberAccountscastype:" + e.getMessage());
		}
		return castype;
	}

	public int getBundlePackageIdByCasproductId(int casproductid) {
		int bundleid = 0;
		try {
			Integer bid = packagemasterRepository.getBundleCasproductId(casproductid);
			bundleid = bid != null ? bid : 0;

		} catch (Exception e) {
			System.out.println("Exception in getBundlePackageCasproductId" + e.getMessage());
		}
		return bundleid;
	}

	public int getPackageIdByCasproductIdType(int casproductid, int type) {
		int packageid = 0;
		try {
			Integer pid = packagemasterRepository.getPackageidByCasproductidAndType(casproductid, type);
			packageid = pid != null ? pid : 0;

		} catch (Exception e) {
			System.out.println("Exception in getBundlePackageCasproductId" + e.getMessage());
		}
		return packageid;
	}

	public String getCombopacklist(int packageid) {
		String combolist = "";
		try {
			combolist = combopackageRepository.getCombopackList(packageid);

		} catch (Exception e) {
			System.out.println("Exception in getcombopacklist:" + e.getMessage());
		}
		return combolist;
	}

	public int getCasproductIdByOrderidType(int orderid, int type, int castype) {
		int casproductid = 0;
		try {
			casproductid = packagemasterRepository.getCasproductidByOrderidAndcastypeAndAddonType(orderid, castype,
					type);
		} catch (Exception e) {
			System.out.println("Exception in common class getcasproductidbyorderidtype:" + e.getMessage());
		}
		return casproductid;
	}

	public List<NavigationMaster> getNotAvailableNavigationByLoginIdNavigationList(String navigationlist) {
		List<NavigationMaster> list = new ArrayList<>();
		try {
			if (navigationlist == null || navigationlist.equals("NULL")) {
				list = navRepository.getAllNavigationMasters();
			} else {
				list = navRepository.getNotAvailableNavigationListByNaviationList(navigationlist);

			}

		} catch (Exception e) {
			System.out
					.println("Exception in common class getavailable permissionmaster by retailerid:" + e.getMessage());
		}
		return list;
	}

	public boolean InsertBulkServiceHistory(int areaid, int street_id, String status, String smartcard,
			String remarks) {
		boolean result = false;
		try {

			BulkServiceHistory bsh = new BulkServiceHistory(smartcard, String.valueOf(areaid), remarks,
					Dateformat.getCurrentDatetime(), status, String.valueOf(street_id));

			bulkserhisRepository.save(bsh);
			result = bsh != null;

		} catch (Exception e) {
			System.out.println("Exception in common class InsertBulkServiceHistory:" + e.getMessage());
		}
		return result;

	}

	public int getMaxOperatorId() {
		int id = 0;
		try {
			id = operatorRepository.getMaxOpId();

		} catch (Exception e) {
			System.out.println("Exception getMaxOperatorId:" + e.getMessage());
		}
		return id;
	}

	public String generateidproofid() {
		String num = "0214357642";
		int length = 5;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = num.charAt(random.nextInt(num.length()));
		}
		System.out.println("ch" + String.valueOf(ch));
		return String.valueOf(ch);

	}

	public void saveResult(String smartcard, String result, String remarks, int packid) {
		BulkServiceHistory log = new BulkServiceHistory(smartcard, result, remarks, Dateformat.getcurrentdatetime(),
				packid);
		bulkserhisRepository.save(log);
	}

	public CommissionCalculation getcommissioncalculation(double rate, int type, int lcogroupid, int productid) {
		System.out.println("rate" + rate + "type" + type + "lcogroupid" + lcogroupid + "productid" + productid);
		CommissionCalculation cm = new CommissionCalculation();
		double tax = taxmasRepository.gettaxpercentage();
		LcoCommissionMaster lm = lcocommissionmasRepository.getcommissionvalue(type, productid,
				lcogroupRepository.getOneGroupId());
		if (lm != null) {
			System.out.println("lcmisper" + lm.isIspercentage());
			double lco_commission = 0.0;
			if (lm.isIspercentage()) {
				lco_commission = rate * (lm.getCommissionvalue() / 100);
			} else {
				lco_commission = lm.getCommissionvalue();
			}
			double tax_amount = tax * rate;
			double commission_amount = lco_commission;
			double customer_amount = rate + tax_amount;
			double mso_amount = customer_amount - lco_commission;
			System.out.println("mso amount " + mso_amount + "  customer amount " + customer_amount
					+ "  lco commission   " + commission_amount);
			cm = new CommissionCalculation();
			cm.setCommission_amount(commission_amount);
			cm.setCustomer_amount(customer_amount);
			cm.setMso_amount(mso_amount);
			cm.setTax(tax);
			cm.setTax_amount(tax_amount);
		} else {
			cm = new CommissionCalculation();
			cm.setCommission_amount(0.0);
			cm.setCustomer_amount(0.0);
			cm.setMso_amount(0.0);
			cm.setTax(tax);
			cm.setTax_amount(0.0);
		}
		return cm;

	}

	public HybridCheckResult checkhybridConfirmation(String userid, String mobileno, MsoMaster msoobj, String role,
			Long hybridid, boolean ishybrid) {
		try {
			if (msoobj.isIshybridmso() && !ishybrid) {
				ResponseEntity<?> response;

				if (hybridid == 0) { // create
					System.out.println("hybridcheckstart*********");
					response = hybridClient.getUserValidation(role, userid, mobileno);
				} else { // update
					System.out.println("hybridupdatekstart*********");
					response = hybridClient.getUserValidationByHybridid(role, userid, mobileno, hybridid);
				}

				if (response.getStatusCode() == HttpStatus.OK) {
					return new HybridCheckResult(true);
				} else {
// Return the error response (non-200)

					Map<String, Object> responsebody = (Map<String, Object>) response.getBody();
					String responsemsg = responsebody.get("message").toString();
					System.out.println("responsemsg" + responsemsg);
					return new HybridCheckResult(responsemsg);
				}
			} else {
// Not a hybrid MSO, treat as valid
				return new HybridCheckResult(true);
			}
		}

		catch (FeignException e) {
			try {
				String content = e.contentUTF8();
				ObjectMapper mapper = new ObjectMapper();
				JsonNode jsonNode = mapper.readTree(content);

				String message;
				if (jsonNode.isArray() && jsonNode.size() > 0) {
					message = jsonNode.get(0).get("message").asText();
				} else if (jsonNode.has("message")) {
					message = jsonNode.get("message").asText();
				} else {
					message = "Unknown error from API";
				}

				// SAFE HTTP STATUS HANDLING
				HttpStatus status = HttpStatus.resolve(e.status());
				if (status == null) {
					status = HttpStatus.SERVICE_UNAVAILABLE;
				}

				return new HybridCheckResult(
						ResponseEntity.status(status).body(Collections.singletonMap("message", message)));

			} catch (Exception ex) {
				ex.printStackTrace();
				return new HybridCheckResult(ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(Collections.singletonMap("message", "Failed to read error from API")));
			}
		}

//		catch (Exception e) {
//			System.out.println("Exception in checkhybrid: " + e.getMessage());
//			ResponseEntity<String> errorResponse = new ResponseEntity<>(
//					"Exception occurred during hybrid check: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
//			return new HybridCheckResult(errorResponse);
//		}

	}

//	public boolean checkhybridConfirmation(String userid, String password, String mobileno, MsoMaster msoobj,
//			String role, Long hybridid) {
//		boolean result = false;
//		try {
//
//			if (msoobj.isIshybridmso()) {
//				if (hybridid == 0)// create
//				{
//					System.out.println("hybridcheckstart*********");
//					ResponseEntity<?> response = hybridClient.getUserValidation(role, userid, mobileno);
//					System.out.println("response:" + response);
//					
//					
//					result = response.getStatusCode() == HttpStatus.OK;
//				} else// update
//				{
//
//					System.out.println("hybridupdatekstart*********");
//					ResponseEntity<?> response = hybridClient.getUserValidationByHybridid(role, userid, mobileno,
//							hybridid);
//					System.out.println("response:" + response);
//					result = response.getStatusCode() == HttpStatus.OK;
//				}
//
//			} else {
//				result = true;
//			}
//
//		} catch (Exception e) {
//			result = false;
//			System.out.println("Exception in checkhyrbid:" + e.getMessage());
//		}
//		return result;
//	}

	public Map<String, String> getUniqueChannelIdSourceMap(String rsms, String rcas) {
		Map<String, String> channelSourceMap = new LinkedHashMap<>();

		try {
			List<String> list1Items = Arrays.asList(rsms.split(","));
			List<String> list2Items = Arrays.asList(rcas.split(","));

			Set<String> set1 = new HashSet<>(list1Items);
			Set<String> set2 = new HashSet<>(list2Items);

			// Find common items
			Set<String> common = new HashSet<>(set1);
			common.retainAll(set2);

			// Add unique items from list1
			for (String id : list1Items) {
				if (!common.contains(id)) {
					channelSourceMap.put(id.trim(), "RSMS");
				}
			}

			// Add unique items from list2
			for (String id : list2Items) {
				if (!common.contains(id)) {
					channelSourceMap.put(id.trim(), "RCAS");
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getUniqueChannelIdSourceMap: " + e.getMessage());
		}

		return channelSourceMap;
	}

	public List<PackageInformation> getUnavailablelist(String rsmslist, String rcaslist) {
		List<PackageInformation> unalist = new ArrayList<>();
		try {
			Map<String, String> channelSourceMap = getUniqueChannelIdSourceMap(rsmslist, rcaslist);
			System.out.println("channelSourceMap:" + channelSourceMap);

			String channellist = String.join(",", channelSourceMap.keySet());
			System.out.println("channellist:" + channellist);
			unalist = packagemasterRepository.getListByCastype(channellist, pt.rcastype, pt.alacartetype);
			for (PackageInformation p : unalist) {

				int casproduct = p.getProductid();
				System.out.println("casproductid" + casproduct);
				String matchType = channelSourceMap.get(String.valueOf(casproduct));
				p.setMatchingType(matchType);
				System.out.println("mismatch type is ---" + matchType);
			}

		} catch (Exception e) {
			System.out.println(" Exception in common class getUnavailablelist: " + e.getMessage());
		}
		return unalist;

	}

	public List getReportButtonlist(int reportid, boolean isoperator) {
		List lst1 = new ArrayList();
		try {
			List lst2 = new ArrayList();
			Map m1 = new HashMap<>();
			MsoMaster mso = getMsoMaster();
			boolean isshiva = mso.isReportStatus();
			if (isoperator) {
				switch (reportid) {
				case 1:
					// LCO ACCOUNTS
					List<DynamicReportDTO> dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, true, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc : dr) {
						Map m2 = new HashMap<>();
						m2.put("Id", dc.getReport_id());
						m2.put("Name", dc.getReport_name());
						m2.put("isactive", dc.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					Map m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);

					m2.put("Name", "PDF");

					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}

					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("S.No", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dr.add(new DynamicReportDTO("Description", "#330C4C"));
					dr.add(new DynamicReportDTO("Remarks", "#330C4C"));
					dr.add(new DynamicReportDTO("Debit", "#330C4C"));
					dr.add(new DynamicReportDTO("Credit", "#330C4C"));
					dr.add(new DynamicReportDTO("Balance", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc.getReport_name());
						m2.put("back_color", dc.getColor());
						lst2.add(m2);
					}
					lst2.add(m2);
					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;
				case 2:
				case 3:
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, false, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, false, "#339bff"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc.getReport_id());
						m2.put("Name", dc.getReport_name());
						m2.put("isactive", dc.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}

					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);
					m1.put("Table", lst2); // table lst
					List<DynamicReportDTO> dc = new ArrayList<>();
					dc.add(new DynamicReportDTO("S.No", "#330C4C"));
					dc.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dc.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc.add(new DynamicReportDTO("Box ID", "#330C4C"));
					dc.add(new DynamicReportDTO("Package Name", "#330C4C"));
					dc.add(new DynamicReportDTO("Expiry Date", "#330C4C"));
					dc.add(new DynamicReportDTO("Package Status", "#330C4C"));
					dc.add(new DynamicReportDTO("Mobile No", "#330C4C"));
					lst2 = new ArrayList();
					for (DynamicReportDTO dc1 : dc) {
						m2 = new HashMap<>();
						m2.put("name", dc1.getReport_name());
						m2.put("back_color", dc1.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list
					lst1.add(m1);
					break;
				case 4:
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, false, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, false, "#f2ff33"));
					lst2 = new ArrayList();
					for (DynamicReportDTO dc2 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc2.getReport_id());
						m2.put("Name", dc2.getReport_name());
						m2.put("isactive", dc2.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", false);
					lst2.add(m2);
					m1.put("Button", lst2); // button list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					List<DynamicReportDTO> dc3 = new ArrayList<>();
					dc3.add(new DynamicReportDTO("S.No", "#330C4C"));
					dc3.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc3.add(new DynamicReportDTO("Box ID", "#330C4C"));
					dc3.add(new DynamicReportDTO("Carton Box", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc1 : dc3) {
						m2 = new HashMap<>();
						m2.put("name", dc1.getReport_name());
						m2.put("back_color", dc1.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;
				case 5:

					// MONTH WISE LCO ACTIVATION COUNT
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, true, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc1 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc1.getReport_id());
						m2.put("Name", dc1.getReport_name());
						m2.put("isactive", dc1.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Button", lst2); // button list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);
					m1.put("Spin", lst2); // spin list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 5);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);
					m1.put("Table", lst2); // table lst
					List<DynamicReportDTO> dc4 = new ArrayList<>();
					dc4.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dc4.add(new DynamicReportDTO("Operator Name", "#330C4C"));
					dc4.add(new DynamicReportDTO("Operator Id", "#330C4C"));
					dc4.add(new DynamicReportDTO("Contact Number", "#330C4C"));
					dc4.add(new DynamicReportDTO("Opening Count", "#330C4C"));
					dc4.add(new DynamicReportDTO("Closing Count", "#330C4C"));
					lst2 = new ArrayList();
					for (DynamicReportDTO p : dc4) {
						m2 = new HashMap<>();
						m2.put("name", p.getReport_name());
						m2.put("back_color", p.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 6:
					// SMARTCARD SUSPEND REPORT

					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, true, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc6 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc6.getReport_id());
						m2.put("Name", dc6.getReport_name());
						m2.put("isactive", dc6.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Button", lst2); // button list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("PDF", lst2); // PDF list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}

					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					m2.put("color", "#ff5733");
					lst2.add(m2);
					m1.put("Spin", lst2); // spin list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst
					List<DynamicReportDTO> dc2 = new ArrayList<>();
					dc2.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dc2.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dc2.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dc2.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc2.add(new DynamicReportDTO("Box ID", "#330C4C"));
					dc2.add(new DynamicReportDTO("CAS", "#330C4C"));
					dc2.add(new DynamicReportDTO("Package", "#330C4C"));
					dc2.add(new DynamicReportDTO("Suspend date", "#330C4C"));
					dc2.add(new DynamicReportDTO("Resume date", "#330C4C"));
					dc2.add(new DynamicReportDTO("Status", "#330C4C"));
					dc2.add(new DynamicReportDTO("Reason", "#330C4C"));
					dc2.add(new DynamicReportDTO("New Expiry Date", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO a : dc2) {
						m2 = new HashMap<>();
						m2.put("name", a.getReport_name());
						m2.put("back_color", a.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 7:
					// Expired Smartcard Report

					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, false, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, false, "#339bff"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc7 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc7.getReport_id());
						m2.put("Name", dc7.getReport_name());
						m2.put("isactive", dc7.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}

					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dr.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dr.add(new DynamicReportDTO("Box ID", "#330C4C"));
					dr.add(new DynamicReportDTO("CAS", "#330C4C"));
					dr.add(new DynamicReportDTO("Package", "#330C4C"));
					dr.add(new DynamicReportDTO("Expiry Date", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc8 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc8.getReport_name());
						m2.put("back_color", dc8.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 8:

					// ALLOGATED SMARTCARD
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc8 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc8.getReport_id());
						m2.put("Name", dc8.getReport_name());
						m2.put("isactive", dc8.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}

					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Address", "#330C4C"));
					dr.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dr.add(new DynamicReportDTO("Smartcard", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc9 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc9.getReport_name());
						m2.put("back_color", dc9.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 9:

					// Areawise LCO SUBSCRIBER
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, false, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, false, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc9 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc9.getReport_id());
						m2.put("Name", dc9.getReport_name());
						m2.put("isactive", dc9.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", false);

					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}

					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "Table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Address", "#330C4C"));
					dr.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dr.add(new DynamicReportDTO("Area_Name", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc10 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc10.getReport_name());
						m2.put("back_color", dc10.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;
				case 10:// subscriber online recharge report

					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc6 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc6.getReport_id());
						m2.put("Name", dc6.getReport_name());
						m2.put("isactive", dc6.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);

					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					List<DynamicReportDTO> dc21 = new ArrayList<>();
					dc21.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dc21.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dc21.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc21.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dc21.add(new DynamicReportDTO("Transaction ID", "#330C4C"));

					dc21.add(new DynamicReportDTO("Status", "#330C4C"));
					dc21.add(new DynamicReportDTO("Date", "#330C4C"));
					dc21.add(new DynamicReportDTO("Remarks", "#330C4C"));
					dc21.add(new DynamicReportDTO("Old Bal", "#330C4C"));
					dc21.add(new DynamicReportDTO("Amount", "#330C4C"));
					dc21.add(new DynamicReportDTO("New Bal", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO a : dc21) {
						m2 = new HashMap<>();
						m2.put("name", a.getReport_name());
						m2.put("back_color", a.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;
				case 11:// subscriber package recharge report

					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc6 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc6.getReport_id());
						m2.put("Name", dc6.getReport_name());
						m2.put("isactive", dc6.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", true);
					m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					List<DynamicReportDTO> dc22 = new ArrayList<>();
					dc22.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dc22.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dc22.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc22.add(new DynamicReportDTO("Product Name", "#330C4C"));
					dc22.add(new DynamicReportDTO("Action", "#330C4C"));

					dc22.add(new DynamicReportDTO("Transaction Type", "#330C4C"));
					dc22.add(new DynamicReportDTO("Days", "#330C4C"));
					dc22.add(new DynamicReportDTO("Old Bal", "#330C4C"));
					dc22.add(new DynamicReportDTO("Amount", "#330C4C"));
					dc22.add(new DynamicReportDTO("New Bal", "#330C4C"));
					dc22.add(new DynamicReportDTO("Transaction Date", "#330C4C"));

					dc22.add(new DynamicReportDTO("Expiry Date", "#330C4C"));

					dc22.add(new DynamicReportDTO("User Agent", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO a : dc22) {
						m2 = new HashMap<>();
						m2.put("name", a.getReport_name());
						m2.put("back_color", a.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 12:

					// Transacfer Smartcard details
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, true, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc9 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc9.getReport_id());
						m2.put("Name", dc9.getReport_name());
						m2.put("isactive", dc9.is_active());
//	                        m2.put("color", dc9.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
//	                    m2.put("color", "#49ff33");
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
//	                    m2.put("color", "#339bff");
					lst2.add(m2);
					//
					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "Table");
//	                    m2.put("color", "#49ff33");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dr.add(new DynamicReportDTO("Old Cust Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Old Lco Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Transfer Date", "#330C4C"));
					dr.add(new DynamicReportDTO("New Cust Name", "#330C4C"));
					dr.add(new DynamicReportDTO("New LCo Name", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc10 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc10.getReport_name());
						m2.put("back_color", dc10.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 13:// bill collection

					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc6 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc6.getReport_id());
						m2.put("Name", dc6.getReport_name());
						m2.put("isactive", dc6.is_active());
//	                        m2.put("color", dc6.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");

					lst2.add(m2);
//	                    m1.put("PDF", lst2); // PDF list

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

//	                    m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("Listtype", 1, false, "#f2ff33"));

					dr.add(new DynamicReportDTO("Listtype2", 5, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc6 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc6.getReport_id());
						m2.put("Name", dc6.getReport_name());
						m2.put("isactive", dc6.is_active());
						m2.put("color", dc6.getColor());
						lst2.add(m2);
					}

					m1.put("Spin", lst2); // spin list

//	                    lst2 = new ArrayList();
//	                    m2 = new HashMap<>();
//	                    m2.put("Id", 5);
//	                    m2.put("Name", "Listtype1");
//	                    m2.put("isactive", true);
//	                    m2.put("color", "#ff5733");
//	                    lst2.add(m2);
//	                    m1.put("Spin", lst2); // spin list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");

					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					// dr = new ArrayList<>();
					List<DynamicReportDTO> dc23 = new ArrayList<>();

					dc23.add(new DynamicReportDTO("S.NO", "#330C4C"));

					dc23.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dc23.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc23.add(new DynamicReportDTO("Due Amount", "#330C4C"));
					dc23.add(new DynamicReportDTO("Old Balance", "#330C4C"));
					dc23.add(new DynamicReportDTO("Paid Amount", "#330C4C"));
					dc23.add(new DynamicReportDTO("New Balance", "#330C4C"));

					dc23.add(new DynamicReportDTO("Extra Amount", "#330C4C"));

					dc23.add(new DynamicReportDTO("Due Date", "#330C4C"));
					dc23.add(new DynamicReportDTO("Collection Date", "#330C4C"));
					dc23.add(new DynamicReportDTO("Packages", "#330C4C"));
					dc23.add(new DynamicReportDTO("Bill Type", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO a : dc23) {
						m2 = new HashMap<>();
						m2.put("name", a.getReport_name());
						m2.put("back_color", a.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 14:

					// SUBLCO WALLET SHARE REPORT
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc8 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc8.getReport_id());
						m2.put("Name", dc8.getReport_name());
						m2.put("isactive", dc8.is_active());
//	                        m2.put("color", dc8.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", false);
//	                    m2.put("color", "#49ff33");
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
//	                    m2.put("color", "#49ff33");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Retailer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Transaction Date", "#330C4C"));
					dr.add(new DynamicReportDTO("Transaction Amount", "#330C4C"));
					dr.add(new DynamicReportDTO("Old Wallet Balance", "#330C4C"));
					dr.add(new DynamicReportDTO("New Wallet Balance", "#330C4C"));
					dr.add(new DynamicReportDTO("Mode", "#330C4C"));
					lst2 = new ArrayList();
					for (DynamicReportDTO dc9 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc9.getReport_name());
						m2.put("back_color", dc9.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;
				case 15:

					// WALLET SHARE REPORT
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc8 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc8.getReport_id());
						m2.put("Name", dc8.getReport_name());
						m2.put("isactive", dc8.is_active());
//	                        m2.put("color", dc8.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
//	                    m2.put("color", "#49ff33");
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
//	                    m2.put("color", "#49ff33");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Date", "#330C4C"));
					dr.add(new DynamicReportDTO("Operator", "#330C4C"));
					dr.add(new DynamicReportDTO("Type", "#330C4C"));
					dr.add(new DynamicReportDTO("Amount", "#330C4C"));
					dr.add(new DynamicReportDTO("Old Balance", "#330C4C"));
					dr.add(new DynamicReportDTO("New Balance", "#330C4C"));
					lst2 = new ArrayList();
					for (DynamicReportDTO dc9 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc9.getReport_name());
						m2.put("back_color", dc9.getColor());
						lst2.add(m2);
					}
					m1.put("Textview", lst2); // textview list
					lst1.add(m1);

					break;

				case 16:
					// USER RECAHRGE REPORT
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc8 : dr) {
						System.out.println("11111118989--" + dc8.getReport_id());

						m2 = new HashMap<>();
						m2.put("Id", dc8.getReport_id());
						m2.put("Name", dc8.getReport_name());
						m2.put("isactive", dc8.is_active());
//	                        m2.put("color", dc8.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
//	                    m2.put("color", "#49ff33");
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("isactive", true);

					}
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					if (isshiva) {
						m2.put("isactive", false);

					} else {
						m2.put("is_active", true);

					}
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
//	                    m2.put("color", "#49ff33");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dr.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dr.add(new DynamicReportDTO("Product Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Action", "#330C4C"));
					dr.add(new DynamicReportDTO("Days", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Amount", "#330C4C"));
					dr.add(new DynamicReportDTO("Lco Amount", "#330C4C"));
					dr.add(new DynamicReportDTO("Mso Amount", "#330C4C"));
					dr.add(new DynamicReportDTO("Log Date", "#330C4C"));
					dr.add(new DynamicReportDTO("Expiry Date", "#330C4C"));
					dr.add(new DynamicReportDTO("Operator Name", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc9 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc9.getReport_name());
						m2.put("back_color", dc9.getColor());
						lst2.add(m2);
					}
					m1.put("Textview", lst2); // textview list
					lst1.add(m1);

					break;
				case 17:
					// SUBSCRIBER RECHARGE REPORT
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
 
					dr.add(new DynamicReportDTO("From Date", 1, true, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));
 
					lst2 = new ArrayList();
					for (DynamicReportDTO dc8 : dr) {
						System.out.println("11111118989--" + dc8.getReport_id());
 
						m2 = new HashMap<>();
						m2.put("Id", dc8.getReport_id());
						m2.put("Name", dc8.getReport_name());
						m2.put("isactive", dc8.is_active());
//	                        m2.put("color", dc8.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst
 
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
//	                    m2.put("color", "#49ff33");
					lst2.add(m2);
 
					m1.put("Button", lst2); // button list
 
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
 
					m2.put("isactive", true);
 
//	                    m2.put("color", "#339bff");
					lst2.add(m2);
 
					m1.put("PDF", lst2); // PDF list
 
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Exc_Id", 3);
					m2.put("Exc_Name", "EXCEL");
					m2.put("is_active", true);
 
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);
					m1.put("EXCEL", lst2); // EXCEL list
 
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", true);
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);
 
					m1.put("Spin", lst2); // spin list
 
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
//	                    m2.put("color", "#49ff33");
					m2.put("isactive", true);
					lst2.add(m2);
 
					m1.put("Table", lst2); // table lst
 
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Address", "#330C4C"));
					dr.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dr.add(new DynamicReportDTO("Product Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Days", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Credit Amount", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Refund Amount", "#330C4C"));
					dr.add(new DynamicReportDTO("Log Date", "#330C4C"));
					dr.add(new DynamicReportDTO("Expiry Date", "#330C4C"));
					dr.add(new DynamicReportDTO("Area Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Credit Amount", "#330C4C"));
					dr.add(new DynamicReportDTO("Refund Amount", "#330C4C"));
					dr.add(new DynamicReportDTO("Balance Amount", "#330C4C"));
 
					lst2 = new ArrayList();
					for (DynamicReportDTO dc9 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc9.getReport_name());
						m2.put("back_color", dc9.getColor());
						lst2.add(m2);
					}
					m1.put("Textview", lst2); // textview list
					lst1.add(m1);
 
					break;
 
				default:
					break;
 
				}
			} else// sublco
			{

				switch (reportid) {
				case 1:
					// LCO ACCOUNTS
					List<DynamicReportDTO> dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, true, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc : dr) {
						Map m2 = new HashMap<>();
						m2.put("Id", dc.getReport_id());
						m2.put("Name", dc.getReport_name());
						m2.put("isactive", dc.is_active());
//	                        m2.put("color", dc.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					Map m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
//	                    m2.put("color", "#49ff33");
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", true);
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
//	                    m2.put("color", "#49ff33");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dr.add(new DynamicReportDTO("Description", "#330C4C"));
					dr.add(new DynamicReportDTO("Remarks", "#330C4C"));
					dr.add(new DynamicReportDTO("Debit", "#330C4C"));
					dr.add(new DynamicReportDTO("Credit", "#330C4C"));
					dr.add(new DynamicReportDTO("Balance", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc.getReport_name());
						m2.put("back_color", dc.getColor());
						lst2.add(m2);
					}
					lst2.add(m2);
					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;
				case 2:
				case 3:
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, false, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, false, "#339bff"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc.getReport_id());
						m2.put("Name", dc.getReport_name());
						m2.put("isactive", dc.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					List<DynamicReportDTO> dc = new ArrayList<>();
					dc.add(new DynamicReportDTO("S.No", "#330C4C"));
					dc.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dc.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc.add(new DynamicReportDTO("Box ID", "#330C4C"));
					dc.add(new DynamicReportDTO("Package Name", "#330C4C"));
					dc.add(new DynamicReportDTO("Expiry Date", "#330C4C"));
					dc.add(new DynamicReportDTO("Package Status", "#330C4C"));
					dc.add(new DynamicReportDTO("Mobile No", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc1 : dc) {
						m2 = new HashMap<>();
						m2.put("name", dc1.getReport_name());
						m2.put("back_color", dc1.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;
				case 4:
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, false, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, false, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc2 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc2.getReport_id());
						m2.put("Name", dc2.getReport_name());
						m2.put("isactive", dc2.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					List<DynamicReportDTO> dc3 = new ArrayList<>();
					dc3.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc3.add(new DynamicReportDTO("Box ID", "#330C4C"));
					dc3.add(new DynamicReportDTO("CAS", "#330C4C"));
					dc3.add(new DynamicReportDTO("Allocation Date", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc1 : dc3) {
						m2 = new HashMap<>();
						m2.put("name", dc1.getReport_name());
						m2.put("back_color", dc1.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;
				case 5:

					// MONTH WISE LCO ACTIVATION COUNT
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, true, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc1 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc1.getReport_id());
						m2.put("Name", dc1.getReport_name());
						m2.put("isactive", dc1.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Button", lst2); // button list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 5);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					List<DynamicReportDTO> dc4 = new ArrayList<>();
					dc4.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dc4.add(new DynamicReportDTO("Operator Name", "#330C4C"));
					dc4.add(new DynamicReportDTO("Operator Id", "#330C4C"));
					dc4.add(new DynamicReportDTO("Contact Number", "#330C4C"));
					dc4.add(new DynamicReportDTO("Opening Count", "#330C4C"));
					dc4.add(new DynamicReportDTO("Closing Count", "#330C4C"));
					dc4.add(new DynamicReportDTO("Created Date", "#330C4C"));
					lst2 = new ArrayList();
					for (DynamicReportDTO p : dc4) {
						m2 = new HashMap<>();
						m2.put("name", p.getReport_name());
						m2.put("back_color", p.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 6:
					// SMARTCARD SUSPEND REPORT

					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc6 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc6.getReport_id());
						m2.put("Name", dc6.getReport_name());
						m2.put("isactive", dc6.is_active());
//	                        m2.put("color", dc6.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");

					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");

					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					// dr = new ArrayList<>();
					List<DynamicReportDTO> dc2 = new ArrayList<>();
					dc2.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dc2.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dc2.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dc2.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc2.add(new DynamicReportDTO("Box ID", "#330C4C"));
					dc2.add(new DynamicReportDTO("CAS", "#330C4C"));
					dc2.add(new DynamicReportDTO("Package Name", "#330C4C"));
					dc2.add(new DynamicReportDTO("Subscription End Date", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO a : dc2) {
						m2 = new HashMap<>();
						m2.put("name", a.getReport_name());
						m2.put("back_color", a.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 7:
					// Expired Smartcard Report

					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, false, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, false, "#339bff"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc7 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc7.getReport_id());
						m2.put("Name", dc7.getReport_name());
						m2.put("isactive", dc7.is_active());
//	                        m2.put("color", dc7.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", false);
//	                    m2.put("color", "#49ff33");
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dr.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dr.add(new DynamicReportDTO("Box ID", "#330C4C"));
					dr.add(new DynamicReportDTO("CAS", "#330C4C"));
					dr.add(new DynamicReportDTO("Package", "#330C4C"));
					dr.add(new DynamicReportDTO("Expiry Date", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc8 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc8.getReport_name());
						m2.put("back_color", dc8.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 8:

					// ALLOGATED SMARTCARD
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc8 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc8.getReport_id());
						m2.put("Name", dc8.getReport_name());
						m2.put("isactive", dc8.is_active());
//	                        m2.put("color", dc8.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
//	                    m2.put("color", "#49ff33");
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
//	                    m2.put("color", "#49ff33");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Address", "#330C4C"));
					dr.add(new DynamicReportDTO("Mobile Number", "#330C4C"));
					dr.add(new DynamicReportDTO("Smartcard", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc9 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc9.getReport_name());
						m2.put("back_color", dc9.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;
//	                 
				case 9:

					// Areawise LCO SUBSCRIBER
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, false, "#ff5733"));
					dr.add(new DynamicReportDTO("Todate", 2, false, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc9 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc9.getReport_id());
						m2.put("Name", dc9.getReport_name());
						m2.put("isactive", dc9.is_active());
//	                        m2.put("color", dc9.getColor());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", false);
//	                    m2.put("color", "#49ff33");
					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");
					lst2.add(m2);
					//
					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
//	                    m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "Table");
//	                    m2.put("color", "#49ff33");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dr.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Area Name", "#330C4C"));
					dr.add(new DynamicReportDTO("Address", "#330C4C"));
					dr.add(new DynamicReportDTO("Mobile Number", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc10 : dr) {
						m2 = new HashMap<>();
						m2.put("name", dc10.getReport_name());
						m2.put("back_color", dc10.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 10:

					// MONTH WISE LCO ACTIVATION COUNT
					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();
					dr.add(new DynamicReportDTO("From Date", 1, true, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc1 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc1.getReport_id());
						m2.put("Name", dc1.getReport_name());
						m2.put("isactive", dc1.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Button", lst2); // button list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
//	                    m2.put("color", "#339bff");
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list
					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 5);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					List<DynamicReportDTO> dc10 = new ArrayList<>();
					dc10.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dc10.add(new DynamicReportDTO("Customer Name", "#330C4C"));
					dc10.add(new DynamicReportDTO("Package Name", "#330C4C"));
					dc10.add(new DynamicReportDTO("Smartcard", "#330C4C"));
					dc10.add(new DynamicReportDTO("No.Of Days", "#330C4C"));
					dc10.add(new DynamicReportDTO("Refund Amount", "#330C4C"));
					dc10.add(new DynamicReportDTO("Transaction Date", "#330C4C"));
					lst2 = new ArrayList();
					for (DynamicReportDTO p : dc10) {
						m2 = new HashMap<>();
						m2.put("name", p.getReport_name());
						m2.put("back_color", p.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				case 11:
					// MONTHLY PACKAGE REPORT

					m1 = new HashMap<>();
					lst1 = new ArrayList();
					dr = new ArrayList<>();

					dr.add(new DynamicReportDTO("From Date", 1, true, "#339bff"));
					dr.add(new DynamicReportDTO("Todate", 2, true, "#f2ff33"));

					lst2 = new ArrayList();
					for (DynamicReportDTO dc6 : dr) {
						m2 = new HashMap<>();
						m2.put("Id", dc6.getReport_id());
						m2.put("Name", dc6.getReport_name());
						m2.put("isactive", dc6.is_active());
						lst2.add(m2);
					}
					m1.put("Edittext", lst2); // Edit text lst

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Get");
					m2.put("isactive", true);

					lst2.add(m2);

					m1.put("Button", lst2); // button list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "PDF");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("PDF", lst2); // PDF list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 3);
					m2.put("Name", "Listtype");
					m2.put("isactive", false);
					m2.put("color", "#ff5733");
					lst2.add(m2);

					m1.put("Spin", lst2); // spin list

					lst2 = new ArrayList();
					m2 = new HashMap<>();
					m2.put("Id", 4);
					m2.put("Name", "table");
					m2.put("isactive", true);
					lst2.add(m2);

					m1.put("Table", lst2); // table lst

					// dr = new ArrayList<>();
					List<DynamicReportDTO> dc11 = new ArrayList<>();
					dc11.add(new DynamicReportDTO("S.NO", "#330C4C"));
					dc11.add(new DynamicReportDTO("Package Name", "#330C4C"));
					dc11.add(new DynamicReportDTO("Count", "#330C4C"));

					lst2 = new ArrayList();
					for (DynamicReportDTO a : dc11) {
						m2 = new HashMap<>();
						m2.put("name", a.getReport_name());
						m2.put("back_color", a.getColor());
						lst2.add(m2);
					}

					m1.put("Textview", lst2); // textview list

					lst1.add(m1);

					break;

				default:
					break;

				}

			}

		} catch (Exception e) {

			System.out.println(" Exception in common class getReportButtonlist: " + e.getMessage());
		}
		return lst1;
	}

	public boolean isImageFile(MultipartFile file) {
		try (InputStream is = file.getInputStream()) {
			byte[] header = new byte[8];
			is.read(header);

			// PNG: 89 50 4E 47 0D 0A 1A 0A
			if (header[0] == (byte) 0x89 && header[1] == 0x50 && header[2] == 0x4E && header[3] == 0x47
					&& header[4] == 0x0D && header[5] == 0x0A && header[6] == 0x1A && header[7] == 0x0A) {
				return true; // PNG
			}

			// JPG/JPEG: FF D8 FF
			if (header[0] == (byte) 0xFF && header[1] == (byte) 0xD8 && header[2] == (byte) 0xFF) {
				return true; // JPEG/JPG
			}

			// GIF: GIF87a or GIF89a
			if (header[0] == 'G' && header[1] == 'I' && header[2] == 'F') {
				return true; // GIF
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
		return false;
	}

	public List getDynamicReportList(int reporttype, String fromdate, String todate, int type, int tooperatorid,
			int operatorid, String role, String username, boolean issublco, int spinid) {
		List lst2 = new ArrayList();
		try {
			boolean isoperator = is.operator.equalsIgnoreCase(role);
			int useragent = getUseragentByRole(role);
			boolean isspecial = role.equals(pt.special);
			boolean isreception = is.reception.equalsIgnoreCase(role);
			boolean isdistributor = checkDistributor(operatorid);
			MsoMaster msoobj = getMsoMaster();
			boolean special = false;// for mobile app report
			if (isspecial && special) {// differentiate login for special login need to show gateway 4 and 5 so using
										// that
										// field special
				isspecial = is.false_isactive;
			}

			switch (reporttype) {

			case 2:// active status

			case 3:// deactive status
				lst2 = new ArrayList();
				int status = (reporttype == 2) ? 2 : 3; // 2 means active boxes report -------- 3 means deactive box
														// report

				List<?> sublist = getOpLoginReportList(status, operatorid, role, fromdate, todate, username, issublco);

				if (!sublist.isEmpty()) {
					int i = 1;
					for (Object dto : sublist) {
						if (dto instanceof Map) {
							Map<String, Object> ac = (Map<String, Object>) dto;
							if (ac != null) {
								Map m2 = new HashMap<>();
								m2.put("S.No", i);
								m2.put("Customer Name", ac.get("customername").toString());
								m2.put("Smartcard", ac.get("smartcard").toString());
								m2.put("Box ID", ac.get("boxid").toString());
								m2.put("Package Name", ac.get("productname").toString());
								m2.put("Expiry Date", ac.get("expirydate").toString());
								m2.put("Package Status", ac.get("statusdisplay").toString());
								m2.put("Mobile No", ac.get("mobileno").toString());
								lst2.add(m2);
							}
						}
						i++;
					}

				} else {
					Map m2 = new HashMap<>();
					m2.put("S.No", 0);
					m2.put("Customer Name", "No Data");
					m2.put("Smartcard", "No Data");
					m2.put("Box ID", "No Data");
					m2.put("Package Name", "No Data");
					m2.put("Expiry Date", "No Data");
					m2.put("Package Status", "No Data");
					m2.put("Mobile No", "No Data");
					lst2.add(m2);
				}

				return lst2;
			case 4:// inventroy
				lst2 = new ArrayList();
				type = 6;
				List<?> inventorylist = getOpDashboardReportList(type, isreception, operatorid, 0, 0, fromdate, todate,
						useragent, isoperator, username, isdistributor, role);
				System.out.println("contentsize: else:********" + inventorylist.size());
				if (!inventorylist.isEmpty()) {
					int i = 1;
					for (Object dto : inventorylist) {
						if (dto instanceof SmartcardAllocation) {// box in hand
							SmartcardAllocation sc = (SmartcardAllocation) dto;
							Map m2 = new HashMap<>();
							m2.put("S.No", i);
							m2.put("Smartcard", sc.getSmartcard());
							m2.put("Box ID", sc.getBoxid());
							m2.put("Cotton Box", sc.getCottonbox());
							lst2.add(m2);
						}
						i++;
					}

				} else {
					System.out.println("inventory else:********");
					Map m2 = new HashMap<>();
					m2.put("S.No", 0);
					m2.put("Smartcard", "No Data");
					m2.put("Box ID", "No Data");
					m2.put("Allocation Date", "No Data");
					lst2.add(m2);
				}
				return lst2;

			case 5:// MONTHIWISE LCO ACTIVATION

				lst2 = new ArrayList();
				List<MonthwiseOperatorReport> oplist = operatorRepository.getMonthwiseLcoReport(fromdate, todate,
						operatorid);

				if (!oplist.isEmpty()) {
					for (int i = 1; i <= oplist.size(); i++) {
						for (MonthwiseOperatorReport l : oplist) {
							Map m2 = new HashMap<>();
							m2.put("S.NO", String.valueOf(i));
							m2.put("Operator Name", l.getOperatorname());
							m2.put("Operator Id", l.getOperatorid());
							m2.put("Contact Number", l.getContactno());
							m2.put("Opening Count", l.getOpcount());
							m2.put("Closing Count", l.getCcount());
							lst2.add(m2);
							i++;
						}
					}
				} else {
					System.out.println("else******************");
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Operator Name", "NO DATA");
					m2.put("Operator Id", "NO DATA");
					m2.put("Contact Number", "NO DATA");
					m2.put("Opening Count", "NO DATA");
					m2.put("Closing Count", "NO DATA");
					lst2.add(m2);

				}

				return lst2;
			case 6:// SUSPEND

				lst2 = new ArrayList();
				status = 1;// suspendlist
				List<Map<String, Object>> suspendlist = subscribermstRepository
						.getSuspendListByFromToDateOpid(operatorid, fromdate, todate);

				if (!suspendlist.isEmpty()) {

					for (int i = 1; i <= suspendlist.size(); i++) {
						for (Map<String, Object> ac : suspendlist) {
							Map m2 = new HashMap<>();
							m2.put("S.NO", String.valueOf(i));
							m2.put("Customer Name", ac.get("customername").toString());
							m2.put("Mobile Number", ac.get("mobileno").toString());
							m2.put("Smartcard", ac.get("smartcard").toString());
							m2.put("Box ID", ac.get("boxid").toString());
							m2.put("CAS", ac.get("casname").toString());
							m2.put("Package Name", ac.get("productname").toString());
							m2.put("Suspend date", ac.get("createddate").toString());
							m2.put("Resume date", ac.get("resumedate").toString());
							m2.put("Status", ac.get("status").toString());
							m2.put("Reason", ac.get("reason").toString());
							m2.put("New Expiry Date", ac.get("expirydate").toString());

							lst2.add(m2);

							i++;
						}
					}
				} else {
					System.out.println("else******************");
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Customer Name", "NO DATA");
					m2.put("Mobile Number", "NO DATA");
					m2.put("Smartcard", "NO DATA");
					m2.put("Box ID", "NO DATA");
					m2.put("CAS", "NO DATA");
					m2.put("Package", "NO DATA");
					m2.put("Suspend date", "NO DATA");
					m2.put("Resume date", "NO DATA");
					m2.put("Status", "NO DATA");
					m2.put("Reason", "NO DATA");
					m2.put("New Expiry Date", "NO DATA");

					lst2.add(m2);
				}
				return lst2;

			case 7:
				lst2 = new ArrayList();
				status = 12;// expired
				List<?> expiresmartcard = getOpLoginReportList(status, operatorid, role, fromdate, todate, username,
						issublco);

				if (!expiresmartcard.isEmpty()) {
					for (int i = 1; i < expiresmartcard.size(); i++) {

						for (Object dto : expiresmartcard) {
							if (dto instanceof Map) {
								Map<String, Object> ac = (Map<String, Object>) dto;
								if (ac != null) {
									Map m2 = new HashMap<>();
									m2.put("S.NO", String.valueOf(i));
									m2.put("Customer Name", ac.get("customername").toString());
									m2.put("Mobile Number", ac.get("mobileno").toString());
									m2.put("Smartcard", ac.get("smartcard").toString());
									m2.put("Box ID", ac.get("boxid").toString());
									m2.put("CAS", ac.get("cas_name").toString());
									m2.put("Package", ac.get("product_name").toString());
									m2.put("Expiry Date", ac.get("expirydate").toString());
									lst2.add(m2);
								}
							}
							i++;

						}
					}
				} else {
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Customer Name", "NO DATA");
					m2.put("Mobile Number", "NO DATA");
					m2.put("Smartcard", "NO DATA");
					m2.put("Box ID", "NO DATA");
					m2.put("CAS", "NO DATA");
					m2.put("Package", "NO DATA");
					m2.put("Expiry Date", "NO DATA");
					lst2.add(m2);
				}
				return lst2;

			case 8:// allocated smartcard

				lst2 = new ArrayList();

				List<Map<String, Object>> list_content2 = subscribermstRepository
						.getAllocatedSmartByFromToDateOpid(fromdate, todate, operatorid);

				if (!list_content2.isEmpty()) {
					for (int i = 1; i < list_content2.size(); i++) {
						for (Map<String, Object> sa : list_content2) {

							Map m2 = new HashMap<>();
							m2.put("S.NO", String.valueOf(i));
							m2.put("Customer Name", sa.get("customer_name").toString());
							m2.put("Address", sa.get("address").toString());
							m2.put("Mobile Number", sa.get("mobile_no").toString());
							m2.put("Smartcard", sa.get("smartcard").toString());
							lst2.add(m2);
							i++;
						}
					}
				} else {
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Customer Name", "NO DATA");
					m2.put("Address", "NO DATA");
					m2.put("Mobile Number", "NO DATA");
					m2.put("Smartcard", "NO DATA");
					lst2.add(m2);

				}
				return lst2;

			case 9:// area change subscriber list

				lst2 = new ArrayList();
				List<Integer> intoplist = getOperatorListByDistributor(operatorid);
				List<AreaChangeDTO> list = subscribermstRepository.getAreaChangeListByOperatorId(intoplist);
				if (!list.isEmpty()) {
					for (int i = 1; i < list.size(); i++) {
						for (AreaChangeDTO sm : list) {

							Map m2 = new HashMap<>();
							m2.put("S.NO", String.valueOf(i));
							m2.put("Customer Name", sm.getCustomername());
							m2.put("Address", sm.getAddress());
							m2.put("Mobile Number", sm.getMobileno());
							m2.put("Area_Name", sm.getAreaname());

							lst2.add(m2);
							i++;
						}
					}
				} else {
					Map m2 = new HashMap<>();

					m2.put("S.NO", "NO DATA");
					m2.put("Customer Name", "NO DATA");
					m2.put("Address", "NO DATA");
					m2.put("Mobile Number", "NO DATA");
					m2.put("Area_Name", "NO DATA");
					lst2.add(m2);
				}
				return lst2;
			case 10:// subscriber online recharge
				lst2 = new ArrayList();
				int subid = 0;
				List<OnlinePaymentDTO> subrecordlist = onlinepaymentlogRepository
						.getAllSubscriberOnlinePaymentHistory(fromdate, todate, operatorid, subid);
				if (!subrecordlist.isEmpty()) {

					for (int i = 1; i < subrecordlist.size(); i++) {
						for (OnlinePaymentDTO su : subrecordlist) {

							Map m2 = new HashMap<>();
							m2.put("S.NO", String.valueOf(i));

							m2.put("Customer Name", su.getCustomername());
							m2.put("Smartcard", su.getSmartcard());
							m2.put("Mobile Number", su.getMobileno());
							m2.put("Transaction ID", su.getOrderid());
							m2.put("Status", su.getStatus());
							m2.put("Date", su.getStarttime());
							m2.put("Remarks", su.getRemarks());
							m2.put("Old Bal", su.getOldbalance());
							m2.put("Amount", su.getAmount());
							m2.put("New Bal", su.getNewbalance());
							lst2.add(m2);
							i++;
						}
					}
				} else {
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Customer Name", "NO DATA");
					m2.put("Smartcard", "NO DATA");
					m2.put("Mobile Number", "NO DATA");
					m2.put("Transaction ID", "NO DATA");

					m2.put("Status", "NO DATA");
					m2.put("Date", "NO DATA");
					m2.put("Remarks", "NO DATA");

					m2.put("New Bal", "NO DATA");
					m2.put("Amount", "NO DATA");
					m2.put("Old Bal", "NO DATA");

					lst2.add(m2);
				}

				return lst2;
			case 11:// subscriber package update history

				lst2 = new ArrayList();

				System.out.println("spin_id: " + spinid);

				List<RechargeLogHistoryDTO> subrecordlist1 = getSubscriberPackageRechargeLogdetailsByDateOpid(fromdate,
						todate, operatorid, spinid);

				if (!subrecordlist1.isEmpty()) {

					for (int i = 1; i < subrecordlist1.size(); i++) {
						for (RechargeLogHistoryDTO su : subrecordlist1) {

							Map m2 = new HashMap<>();
							m2.put("S.NO", String.valueOf(i));
							m2.put("Customer Name", su.getCustomername());
							m2.put("Smartcard", su.getReferenceid());
							m2.put("Product Name", su.getProductname());
							m2.put("Action", su.getRemarks2());
							m2.put("Transaction Type", su.getTransactiontype());
							m2.put("Days", su.getDays());
							m2.put("Old Bal", su.getOldbalance());
							m2.put("Amount", su.getLcoamount());
							m2.put("New Bal", su.getCurrentbalance());
							m2.put("Transaction Date", su.getTransactiondate());
							m2.put("Expiry Date", su.getExpirydate());
							m2.put("User Agent", su.getUseragent());

							lst2.add(m2);
							i++;
						}
					}
				} else {
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Customer Name", "NO DATA");
					m2.put("Smartcard", "NO DATA");
					m2.put("Product Name", "NO DATA");
					m2.put("Action", "NO DATA");
					m2.put("Transaction Type", "NO DATA");
					m2.put("Days", "NO DATA");
					m2.put("Old Bal", "NO DATA");
					m2.put("Amount", "NO DATA");
					m2.put("New Bal", "NO DATA");
					m2.put("Transaction Date", "NO DATA");

					m2.put("Expiry Date", "NO DATA");

					m2.put("User Agent", "NO DATA");

					lst2.add(m2);
				}

				return lst2;

			case 12:// lco transfer

				lst2 = new ArrayList();

				List<Map<String, Object>> smartcardlist = smartcardoperatorupdatehistoryRepository
						.getLcoTrasferDetailsByFromdateTodateOpid(fromdate, todate, operatorid);

				if (!smartcardlist.isEmpty()) {

					for (int i = 1; i < smartcardlist.size(); i++) {
						for (Map<String, Object> su : smartcardlist) {

							Map m2 = new HashMap<>();
							m2.put("S.NO", String.valueOf(i));
							m2.put("Smartcard", su.get("smartcard").toString());
							m2.put("Old Cust Name", su.get("oldcustomername"));
							m2.put("Old Lco Name", su.get("oldoperatorname").toString());
							m2.put("Transfer Date", su.get("logdate").toString());
							m2.put("New Cust Name", su.get("newcustomername").toString());
							m2.put("New LCo Name", su.get("newoperatorname").toString());

							lst2.add(m2);
							i++;
						}
					}
				} else {
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Smartcard", "NO DATA");
					m2.put("Old Cust Name", "NO DATA");
					m2.put("Old Lco Name", "NO DATA");
					m2.put("Transfer Date", "NO DATA");
					m2.put("New Cust Name", "NO DATA");
					m2.put("New LCo Name", "NO DATA");

					lst2.add(m2);
				}

				return lst2;
			case 13:// collection

				lst2 = new ArrayList();

//				List<Map<String, Object>> content_list = getBillcollectionReport(operatorid, spinid, useragent,
//						fromdate, todate, "null");

				List<Map<String, Object>> content_list = getBillCollectionDetails(operatorid, fromdate, todate, spinid);
				System.out.println("contentlist:" + content_list.size());
				if (!content_list.isEmpty()) {

					// Assuming the first element contains the keys like total_paid and list
//					Map<String, Object> outerMap = content_list.get(0);

					// Extract the inner list of records
//					List<Map<String, Object>> records = (List<Map<String, Object>>) outerMap.get("list");

//					if (records != null && !records.isEmpty()) {
					int i = 1;
					for (Map<String, Object> p : content_list) {
						Map<String, Object> map = new HashMap<>();
						map.put("S.NO", i);

						// Use safe calls to avoid NPE
						map.put("Smartcard", p.get("smartcard") != null ? p.get("smartcard").toString() : "");
						map.put("Due Amount", p.get("due_amount") != null ? p.get("due_amount").toString() : "0");
						map.put("Old Balance", p.get("old_balance") != null ? p.get("old_balance") : 0);
						map.put("Paid Amount", p.get("paid_amount") != null ? p.get("paid_amount") : 0);
						map.put("Customer Name",
								p.get("customer_name") != null ? p.get("customer_name").toString() : "");

						double newbalance = 0;
						try {
							newbalance = p.get("new_balance") != null
									? Double.parseDouble(p.get("new_balance").toString())
									: 0;
						} catch (NumberFormatException e) {
							// handle parsing error
							newbalance = 0;
						}

						if (newbalance > 0) {
							map.put("New Balance", newbalance);
							map.put("Extra Amount", 0);
						} else {
							map.put("New Balance", 0);
							map.put("Extra Amount", newbalance < 0 ? -newbalance : newbalance);
						}

						map.put("Due Date", p.get("due_date") != null ? p.get("due_date").toString() : "");
						map.put("Collection Date",
								p.get("collection_date") != null ? p.get("collection_date").toString() : "");
						map.put("Packages", p.get("packages") != null ? p.get("packages").toString() : "");
						map.put("Bill Type", p.get("status") != null ? p.get("status").toString() : "");

						lst2.add(map);
						i++;
					}
//					}
				} else {
					Map map = new HashMap();
					map.put("S.NO", "NO DATA");
					map.put("Customer Name", "NO DATA");
					map.put("Smartcard", "NO DATA");
					map.put("Due Amount", "NO DATA");
					map.put("Old Balance", "NO DATA");
					map.put("Paid Amount", "NO DATA");
					map.put("New Balance", "NO DATA");
					map.put("Extra Amount", "NO DATA");
					map.put("Due Date", "NO DATA");
					map.put("Collection Date", "NO DATA");
					map.put("Packages", "NO DATA");
					map.put("Bill Type", "NO DATA");

					lst2.add(map);
				}

				return lst2;

			case 14:// sublco wallet share report

				lst2 = new ArrayList();

				List<OfflinePaymentSublcoDTO> offline_list = sublcoWalletShartereportByFrToDateOpid(fromdate, todate,
						operatorid);

				if (!offline_list.isEmpty()) {
					int i = 1;
					for (OfflinePaymentSublcoDTO sa : offline_list) {
						Map m2 = new HashMap<>();
						m2.put("S.NO", String.valueOf(i));
						m2.put("Retailer Name", sa.getRetailername());
						m2.put("Transaction Date", sa.getTransactiondate());
						m2.put("Transaction Amount", sa.getLcoamount());
						m2.put("Old Wallet Balance", sa.getOldbalance());
						m2.put("New Wallet Balance", sa.getNewbalance());
						m2.put("Mode", sa.getTgroupname());
						lst2.add(m2);
						i++;
					}

				} else {
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Retailer Name", "NO DATA");
					m2.put("Transaction Date", "NO DATA");
					m2.put("Transaction Amount", "NO DATA");
					m2.put("Old Wallet Balance", "NO DATA");
					m2.put("New Wallet Balance", "NO DATA");
					m2.put("Mode", "NO DATA");
					lst2.add(m2);

				}
				return lst2;

			case 15:// operator wallet share
				if (type == 1) {
					lst2 = new ArrayList();

					List<Map<String, Object>> ws_content = operatorwalletshareRepository
							.getWalletShareReportByFromdateTodateOpid(fromdate, todate, operatorid);

					if (!ws_content.isEmpty()) {
						int i = 1;
						for (Map<String, Object> sa : ws_content) {
							Map m2 = new HashMap<>();
							m2.put("S.NO", i);
							m2.put("transferid", sa.get("id").toString());
							m2.put("Date", sa.get("logdate").toString());
							m2.put("Operator_Id", sa.get("operatorid").toString());
							m2.put("Operator", sa.get("operatorname") + " (" + sa.get("operatorid").toString() + ")");
							m2.put("Type", sa.get("type").toString());
							m2.put("Amount", sa.get("amount").toString());
							m2.put("Old Balance", sa.get("oldbalance").toString());
							m2.put("New Balance", sa.get("newbalance").toString());
							m2.put("isupdate", sa.get("isupdate").toString());
							m2.put("lcoid", sa.get("opid").toString());
							m2.put("mode", 1);
							lst2.add(m2);
							i++;
						}

					} else {
						Map m2 = new HashMap<>();
						m2.put("S.NO", "NO DATA");
						m2.put("transferid", "NO DATA");
						m2.put("Date", "NO DATA");
						m2.put("Operator_Id", "NO DATA");
						m2.put("Operator", "NO DATA");
						m2.put("Type", "NO DATA");
						m2.put("Amount", "NO DATA");
						m2.put("Old Balance", "NO DATA");
						m2.put("New Balance", "NO DATA");
						m2.put("isupdate", "NO DATA");
						m2.put("lcoid", "NO DATA");
						m2.put("mode", "NO DATA");
						lst2.add(m2);

					}
				}

				else if (type == 2) {
					lst2 = new ArrayList();

					List<Map<String, Object>> ws_content = retailerrecharlogRepository
							.getRetailerWalletShareReporByFrTodate(fromdate, todate);
					if (!ws_content.isEmpty()) {
						int i = 1;
						for (Map<String, Object> sa : ws_content) {
							Map m2 = new HashMap<>();
							m2.put("S.NO", i);
							m2.put("transferid", sa.get("id").toString());
							m2.put("Date", sa.get("transactiondate").toString());
							m2.put("Operator_Id", sa.get("operatorid").toString());
							m2.put("Operator", sa.get("retailername") + " (" + sa.get("operatorid").toString() + ")");
							m2.put("Type", sa.get("type").toString());
							m2.put("Amount", sa.get("lcoamount").toString());
							m2.put("Old Balance", sa.get("oldbalance").toString());
							m2.put("New Balance", sa.get("currentbalance").toString());
							m2.put("isupdate", sa.get("isupdate").toString());
							m2.put("lcoid", sa.get("operatorid").toString());
							m2.put("mode", 2);
							lst2.add(m2);
							i++;
						}

					} else {
						Map m2 = new HashMap<>();
						m2.put("S.NO", "NO DATA");
						m2.put("transferid", "NO DATA");

						m2.put("Date", "NO DATA");
						m2.put("Operator_Id", "NO DATA");
						m2.put("Operator", "NO DATA");
						m2.put("Type", "NO DATA");
						m2.put("Amount", "NO DATA");
						m2.put("Old Balance", "NO DATA");
						m2.put("New Balance", "NO DATA");
						m2.put("isupdate", "NO DATA");
						m2.put("lcoid", "NO DATA");
						m2.put("mode", "NO DATA");
						lst2.add(m2);

					}
				}

				else if (type == 3) {
					lst2 = new ArrayList();

					List<Map<String, Object>> ws_content = operatorwalletshareRepository
							.getOpWalletShareReportByFrToDateOpid(fromdate, todate, operatorid);

					if (!ws_content.isEmpty()) {
						int i = 1;
						for (Map<String, Object> sa : ws_content) {
							Map m2 = new HashMap<>();
							m2.put("S.NO", i);
							m2.put("transferid", sa.get("id").toString());
							m2.put("Date", sa.get("logdate").toString());
							m2.put("Operator_Id", sa.get("operatorid").toString());
							m2.put("Operator", sa.get("name") + " (" + sa.get("operatorid").toString() + ")");
							m2.put("Type", sa.get("type").toString());
							m2.put("Amount", sa.get("amount").toString());
							m2.put("Old Balance", sa.get("oldbalance").toString());
							m2.put("New Balance", sa.get("newbalance").toString());
							m2.put("isupdate", sa.get("isupdate").toString());
							m2.put("lcoid", sa.get("opid").toString());
							m2.put("mode", sa.get("mode").toString());
							lst2.add(m2);
							i++;
						}

					} else {
						Map m2 = new HashMap<>();
						m2.put("S.NO", "NO DATA");
						m2.put("transferid", "NO DATA");
						m2.put("Date", "NO DATA");
						m2.put("Operator_Id", "NO DATA");
						m2.put("Operator", "NO DATA");
						m2.put("Type", "NO DATA");
						m2.put("Amount", "NO DATA");
						m2.put("Old Balance", "NO DATA");
						m2.put("New Balance", "NO DATA");
						m2.put("isupdate", "NO DATA");
						m2.put("lcoid", "NO DATA");
						m2.put("mode", "NO DATA");
						lst2.add(m2);

					}
				}
				return lst2;

			case 16:// user rechargehistory

				lst2 = new ArrayList();

				List<Map<String, Object>> list1 = subrechargelogRepository.getUserRechargeReportByFrTodateOpid(fromdate,
						todate, operatorid);

				if (!list1.isEmpty()) {
					int i = 1;
					for (Map<String, Object> sa : list1) {

						Map m2 = new HashMap<>();
						m2.put("S.NO", String.valueOf(i));
						m2.put("Customer Name", sa.get("customername").toString());
						m2.put("Mobile Number", sa.get("mobileno").toString());
						m2.put("Smartcard", sa.get("smartcard").toString());
						m2.put("Product Name", sa.get("productname").toString());
						m2.put("Action", sa.get("extra1").toString());
						m2.put("Days", sa.get("days").toString());
						m2.put("Customer Amount", sa.get("customeramount").toString());
						m2.put("Lco Amount", sa.get("lcocommission").toString());
						m2.put("Mso Amount", sa.get("msocommission").toString());
						m2.put("Log Date", sa.get("logdate").toString());
						m2.put("Expiry Date", sa.get("expirydate").toString());
						m2.put("Operator Name", sa.get("operatorname").toString());

						lst2.add(m2);
						i++;
					}

				} else {
					System.out.println("else---------------------");
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Customer Name", "NO DATA");
					m2.put("Mobile Number", "NO DATA");
					m2.put("Smartcard", "NO DATA");
					m2.put("Product Name", "NO DATA");
					m2.put("Action", "NO DATA");
					m2.put("Days", "NO DATA");
					m2.put("Customer Amount", "NO DATA");
					m2.put("Lco Amount", "NO DATA");
					m2.put("Mso Amount", "NO DATA");
					m2.put("Log Date", "NO DATA");
					m2.put("Expiry Date", "NO DATA");
					m2.put("Operator Name", "NO DATA");

					lst2.add(m2);

				}
				return lst2;

			case 17:// all subscriber recharge report
				System.out.println("case 17-------");
				lst2 = new ArrayList();
				List<Map<String, Object>> rlist = getsubrechargelistIndividualCardDetails(fromdate, todate, operatorid,
						spinid);
 
//						rechargelogRepository.getAllSubPackRechReportByFrToDateOpid(fromdate,
//						todate, operatorid);
 
				if (!rlist.isEmpty()) {
					int i = 1;
					for (Map<String, Object> sa : rlist) {
 
						Map m2 = new HashMap<>();
						m2.put("S.NO", String.valueOf(i));
						m2.put("Smartcard", sa.get("referenceid").toString());
						m2.put("Customer Name", sa.get("customername").toString());
						m2.put("Address", sa.get("address").toString());
						m2.put("Mobile Number", sa.get("mobileno").toString());
						m2.put("Product Name", sa.get("productname").toString());
						m2.put("Days", sa.get("days").toString());
						m2.put("Customer Credit Amount", sa.get("packcusamount").toString());
						m2.put("Customer Refund Amount", sa.get("packdeductamount").toString());
						m2.put("Log Date", sa.get("transactiondate").toString());
						m2.put("Expiry Date", sa.get("expirydate").toString());
						m2.put("Area Name", sa.get("areaname").toString());
						m2.put("Credit Amount", sa.get("customeramount").toString());
						m2.put("Refund Amount", sa.get("totaldeductamount").toString());
						BigDecimal balance = new BigDecimal(sa.get("balance").toString());
 
						if (balance.compareTo(BigDecimal.ZERO) < 0) {
							m2.put("Balance Amount", sa.get("customeramount").toString());
						} else {
							m2.put("Balance Amount", sa.get("balance").toString());
						}
						lst2.add(m2);
						i++;
					}
 
				} else {
					System.out.println("else---------------------");
					Map m2 = new HashMap<>();
					m2.put("S.NO", "NO DATA");
					m2.put("Smartcard", "NO DATA");
					m2.put("Customer Name", "NO DATA");
					m2.put("Address", "NO DATA");
					m2.put("Mobile Number", "NO DATA");
					m2.put("Product Name", "NO DATA");
					m2.put("Days", "NO DATA");
					m2.put("Customer Credit Amount", "NO DATA");
					m2.put("Customer Refund Amount", "NO DATA");
					m2.put("Log Date", "NO DATA");
					m2.put("Expiry Date", "NO DATA");
					m2.put("Area Name", "NO DATA");
					m2.put("Credit Amount", "NO DATA");
					m2.put("Refund Amount", "NO DATA");
					m2.put("Balance Amount", "NO DATA");
 
					lst2.add(m2);
 
				}
				return lst2;
 
			default:
				return lst2;
			}

		} catch (Exception e) {
			System.out.println("Exception in getDynamicReportList:" + e.getMessage());
			return lst2;
		}

	}
	
	private List<Map<String, Object>> getsubrechargelistIndividualCardDetails(String fromdate, String todate,
			int operatorid, int type) {
		List<Map<String, Object>> res = new ArrayList<>();
		try {
			if (type == 0) {
				res = rechargelogRepository.getAllSubPackRechReportByFrToDateOpidIndividual(fromdate, todate,
						operatorid);
			} else {
 
				res = rechargelogRepository.getAllSubPackRechReportByFrToDateOpidAreaIndividual(fromdate, todate,
						operatorid, type);
 
			}
 
		} catch (Exception e) {
			System.out.println("Exception in getsubrechargelist:" + e.getMessage());
		}
		return res;
	}
	private List<Map<String, Object>> getsubrechargelist(String fromdate, String todate, int operatorid, int type) {
		List<Map<String, Object>> res = new ArrayList<>();
		try {
			if (type == 0) {
				res = rechargelogRepository.getAllSubPackRechReportByFrToDateOpid(fromdate, todate, operatorid);
			} else {

				res = rechargelogRepository.getAllSubPackRechReportByFrToDateOpidArea(fromdate, todate, operatorid,
						type);

			}

		} catch (Exception e) {
			System.out.println("Exception in getsubrechargelist:" + e.getMessage());
		}
		return res;
	}

	public List<RechargeLogHistoryDTO> getSubscriberPackageRechargeLogdetailsByDateOpid(String fromdate, String todate,
			int opid, int type) {
		List<RechargeLogHistoryDTO> rechargelist = new ArrayList<>();
		try {
			if (type == 0) {
				rechargelist = rechargelogRepository.getAllOperatorReLogByFromdateTodate(fromdate, todate);
			} else {
				rechargelist = rechargelogRepository.getSubPackRechReportByFrToDateOpid(fromdate, todate, opid);
			}

			if (!rechargelist.isEmpty()) {

				for (RechargeLogHistoryDTO d : rechargelist) {

					int retailerid = parseInteger(d.getExtra1());
					int useragent = parseInteger(d.getExtra3());
					if (retailerid > 0 && useragent == pt.userAgent4) {
						String retailer_name = retailermasterRepository.getByRetailerId(retailerid).getRetailerName();
						d.setUseragent(d.getUseragent() + "/" + retailer_name);
					}

				}
			}

		} catch (Exception e) {
			System.out.println(
					"Exception in common class getSubscriberPackageRechargeLogdetailsByDateOpid:" + e.getMessage());
		}
		return rechargelist;

	}

	public List<RecurringSubscriberDTO> getRecurringList(int operatorid, String searchname, int type) {
		List<RecurringSubscriberDTO> list = new ArrayList<>();
		try {

			if (type == 1) {
				if (searchname == null || searchname.equals("") || searchname.equals("0")) {
					list = subscribermstRepository.getRecurringSubscriberListByOperatorid(operatorid);
				} else {
					list = subscribermstRepository.getRecurringSubscriberListByOperatoridAndSearchname(operatorid,
							"%" + searchname + "%");
				}
			} else {

				boolean isrecurring = type == 2 ? true : false;

				if (searchname == null || searchname.equals("") || searchname.equals("0")) {
					list = subscribermstRepository.getRecurringSubscriberListByOperatoridAndIsrecuring(operatorid,
							isrecurring);
				} else {
					list = subscribermstRepository.getRecurringSubscriberListByOperatoridSearchnameAndIsrecuring(
							operatorid, "%" + searchname + "%", isrecurring);
				}

			}

			if (!list.isEmpty()) {
				for (RecurringSubscriberDTO s : list) {
					BigDecimal cusamount = packagemasterRepository
							.getAllPackageCustomerAmountBySmartcard(s.getSmartcard());
					s.setCustomeramount(cusamount);
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in getRecurringList:" + e.getMessage());
		}
		return list;
	}

	public List<OperatorWalletShare> walletsharelistFromdateTodate(String fromdate, String todate, int operatorid) {
		List<OperatorWalletShare> list = new ArrayList<>();
		try {

			list = operatorwalletshareRepository.walletsharelistFromdateTodate(fromdate, todate, operatorid);
			System.out.println("list size  " + list.size());
			for (OperatorWalletShare op : list) {
				op.setFromopname(operatorRepository.findOperatorNameByOpid(op.getFromopid()).toUpperCase() + " ("
						+ op.getFromopid() + ")");
				op.setToopname(operatorRepository.findOperatorNameByOpid(op.getToopid()).toUpperCase() + " ("
						+ op.getToopid() + ")");
			}

		} catch (Exception e) {
			System.out.println("Exception in common class walletsharelistFromdateTodate:" + e.getMessage());
		}
		return list;
	}

	public List<OfflinePaymentSublcoDTO> sublcoWalletShartereportByFrToDateOpid(String fromdate, String todate,
			int operatorid) {
		List<OfflinePaymentSublcoDTO> list = new ArrayList<>();
		try {

			list = retailerrecharlogRepository.sublcoWalletShartereportByFrToDateOpid(fromdate, todate, operatorid);
			System.out.println("list size  " + list.size());
			for (OfflinePaymentSublcoDTO op : list) {
				String tgroupname = gettgroupname(op.getTransactiongrouptype());
				op.setTgroupname(tgroupname);
			}

		} catch (Exception e) {
			System.out.println("Exception in common class sublcoWalletShartereportByFrToDateOpid:" + e.getMessage());
		}
		return list;
	}

	public String gettgroupname(int transaction_group_type) {
		String transaction_group_type_disply = "";
		try {
			if (transaction_group_type == 1) {
				transaction_group_type_disply = "LCO RECHARGE";
			} else if (transaction_group_type == 2) {
				transaction_group_type_disply = "BASE PACKAGE";
			} else if (transaction_group_type == 3) {
				transaction_group_type_disply = "ADDON";
			} else if (transaction_group_type == 4) {
				transaction_group_type_disply = "ALACARTE";
			} else if (transaction_group_type == 5) {
				transaction_group_type_disply = "REFUND";
			} else if (transaction_group_type == 6) {
				transaction_group_type_disply = "DEDUCTION";
			} else if (transaction_group_type == 7) {
				transaction_group_type_disply = "REFUND/AFTERSMARTCARD";
			} else if (transaction_group_type == 8) {
				transaction_group_type_disply = "SUB_PACKAGE_ADD";
			} else if (transaction_group_type == 9) {
				transaction_group_type_disply = "SUB_ADDON_ADD";
			} else if (transaction_group_type == 10) {
				transaction_group_type_disply = "SUB_ALACARTE_ADD";
			} else if (transaction_group_type == 11) {
				transaction_group_type_disply = "";
			}
			return transaction_group_type_disply;
		} catch (Exception e) {
			System.out.println("Exception in common class gettgroupname:" + e.getMessage());
		}
		return transaction_group_type_disply;
	}

	public List getSublcoDynamicReportList(int reporttype, String fromdate, String todate, String role, String username,
			boolean issublco) {
		List lst2 = new ArrayList();
		try {

			if (issublco) {
				RetailerMaster rm = retailermasterRepository.getRetailerByUsername(username);
				int opid = rm.getOperatorId();
				List<Integer> arealist = getAreaList(rm.getRetailerId());
				switch (reporttype) {
				case 2:

				case 3:
					lst2 = new ArrayList();
//					int status = (reporttype == 2) ? 12 : 11; // 12 means active subscription report -------- 11 means
					// expired subscription
					List<Map<String, Object>> sublist = new ArrayList<>();
					if (reporttype == 2) {
						sublist = subscribermstRepository.getSublcoActiveSubscriptionList(arealist, opid);
					} else {
						sublist = subscribermstRepository.getSublcoDeactiveSubscriptionList(arealist, opid);
					}

					if (!sublist.isEmpty()) {
						int i = 1;
						for (Map<String, Object> sa : sublist) {
							Map m2 = new HashMap<>();
							m2.put("S.No", String.valueOf(i));
							m2.put("Customer Name", sa.get("customername").toString());
							m2.put("Smartcard", sa.get("smartcard").toString());
							m2.put("Box ID", sa.get("boxid").toString());
							m2.put("Package Name", sa.get("product_name").toString());
							m2.put("Expiry Date", sa.get("expirydate").toString());
							m2.put("Package Status", sa.get("statusdisplay").toString());
							m2.put("Mobile No", sa.get("mobileno").toString());
							lst2.add(m2);
							i++;
						}
					} else {
						Map m2 = new HashMap<>();
						m2.put("S.No", "No Data");
						m2.put("Customer Name", "No Data");
						m2.put("Smartcard", "No Data");
						m2.put("Box ID", "No Data");
						m2.put("Package Name", "No Data");
						m2.put("Expiry Date", "No Data");
						m2.put("Package Status", "No Data");
						m2.put("Mobile No", "No Data");
						lst2.add(m2);
					}

					return lst2;

				case 6:// suspend

					lst2 = new ArrayList();

					List<Map<String, Object>> suspendlist = subscribermstRepository
							.getSublcoSuspendListByFrTodate(arealist, opid, fromdate, todate);

					if (!suspendlist.isEmpty()) {
						int i = 1;

						for (Map<String, Object> su : suspendlist) {

							Map m2 = new HashMap<>();
							m2.put("S.NO", String.valueOf(i));
							m2.put("Customer Name", su.get("customername").toString());
							m2.put("Mobile Number", su.get("mobileno"));
							m2.put("Smartcard", su.get("smartcard").toString());
							m2.put("Box ID", su.get("boxid").toString());
							m2.put("CAS", su.get("casname").toString());
							m2.put("Package Name", su.get("productname").toString());
							m2.put("Subscription End Date", su.get("createddate").toString());
							lst2.add(m2);
							i++;
						}

					} else {
						Map m2 = new HashMap<>();
						m2.put("S.NO", "NO DATA");
						m2.put("Customer Name", "NO DATA");
						m2.put("Mobile Number", "NO DATA");
						m2.put("Smartcard", "NO DATA");
						m2.put("Box ID", "NO DATA");
						m2.put("CAS", "NO DATA");
						m2.put("Package Name", "NO DATA");
						m2.put("Subscription End Date", "NO DATA");
						lst2.add(m2);
					}
					return lst2;

				case 9:// areawise subscriber

					lst2 = new ArrayList();

					List<Map<String, Object>> list = subscribermstRepository.getSublcoArechangeList(arealist, opid);

					if (!list.isEmpty()) {

						for (int i = 1; i < list.size(); i++) {
							for (Map<String, Object> sm : list) {

								Map m2 = new HashMap<>();
								m2.put("S.NO", String.valueOf(i));
								m2.put("Customer Name", sm.get("customername").toString());
								m2.put("Area Name", sm.get("areaname").toString());
								m2.put("Address", sm.get("address").toString());
								m2.put("Mobile Number", sm.get("mobileno").toString());
								lst2.add(m2);
								i++;
							}
						}
					} else {
						Map m2 = new HashMap<>();

						m2.put("S.NO", "NO DATA");
						m2.put("Customer Name", "NO DATA");
						m2.put("Area Name", "NO DATA");
						m2.put("Address", "NO DATA");
						m2.put("Mobile Number", "NO DATA");

						lst2.add(m2);
					}
					return lst2;

				case 11:// monthwise

					lst2 = new ArrayList();

					List<Map<String, Object>> content = packagemasterRepository
							.getDateWiseSublcoPackageActivationCount(fromdate, todate);

					if (!content.isEmpty()) {
						for (int i = 1; i < content.size(); i++) {
							for (Map<String, Object> sm : content) {

								Map m2 = new HashMap<>();
								m2.put("S.NO", String.valueOf(i));
								m2.put("Package Name", sm.get("productname").toString());
								m2.put("Count", sm.get("count").toString());

								lst2.add(m2);
								i++;
							}
						}

					} else {
						Map m2 = new HashMap<>();
						m2.put("S.NO", "NO DATA");
						m2.put("Package Name", "NO DATA");
						m2.put("Count", "NO DATA");
						lst2.add(m2);
					}
					return lst2;

				default:
					return lst2;
				}

			} else {
				return lst2;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class getSublcoDynamicReportList:" + e.getMessage());
			return lst2;
		}

	}

	public List<Map<String, Object>> getLcoAccountsRechargeDetails(String fromdate, String todate, String smartcard,
			int operatorid, int uagent, List<Integer> useragent, int status) {
		List<Map<String, Object>> response = new ArrayList<>();
		try {
			if (uagent == 0) {
				if (status == 0) {
					response = rechargelogRepository.getRechargeDetailsByFrTodateSmartcardOpid(fromdate, todate,
							smartcard, operatorid);
				} else if (status == 1) {

					response = rechargelogRepository.getRechargeDetailsByFrTodateSmartcardOpidStatus(fromdate, todate,
							smartcard, operatorid, true);
				} else {
					response = rechargelogRepository.getRechargeDetailsByFrTodateSmartcardOpidStatus(fromdate, todate,
							smartcard, operatorid, false);
				}
			} else {

				if (status == 0) {
					response = rechargelogRepository.getRechargeDetailsByFrTodateSmartOpidUseragent(fromdate, todate,
							smartcard, operatorid, useragent);
				} else if (status == 1) {

					response = rechargelogRepository.getRechargeDetailsByFrTodateSmartOpidUseragentStatus(fromdate,
							todate, smartcard, operatorid, useragent, true);
				} else {
					response = rechargelogRepository.getRechargeDetailsByFrTodateSmartOpidUseragentStatus(fromdate,
							todate, smartcard, operatorid, useragent, false);
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getLcoAccountsRechargeDetails:" + e.getMessage());
		}
		return response;

	}

	public List getDistributorRechargeReport1(int distributorid, int operatorid, String fromdate, String todate) {
		List lst1 = new ArrayList();
		try {
			List<Map<String, Object>> response = new ArrayList<>();
			if (operatorid == 0) {
				response = disrechargelogRepository.getDistributorRechargeLogByFrTodate(fromdate, todate,
						distributorid);
			} else {
				response = disrechargelogRepository.getDistributorRechargeLogByFrTodateOpid(fromdate, todate,
						distributorid, operatorid);
			}

			List lst2 = new ArrayList();
			if (!response.isEmpty()) {
				lst2 = new ArrayList();

				for (Map<String, Object> sm : response) {
					Map m2 = new HashMap<>();
					m2.put("Customer Name", safeToString(sm.get("customername")));
					m2.put("Smartcard", safeToString(sm.get("smartcard")));
					m2.put("Description", safeToString(sm.get("transactionremarks")));
					m2.put("Remarks", safeToString(sm.get("remarks")));
					m2.put("Debit", safeToString(sm.get("debit")));
					m2.put("Credit", safeToString(sm.get("credit")));
					m2.put("Balance", safeToString(sm.get("currentbalance")));
					m2.put("Old Balance", safeToString(sm.get("oldbalance"))); // fixed typo
					m2.put("Log date", safeToString(sm.get("logdate")));
					lst2.add(m2);
				}
//				for (Map<String, Object> sm : response) {
//
//					Map m2 = new HashMap<>();
//					m2.put("Customer Name", sm.get("customername").toString());
//					m2.put("Smartcard", sm.get("smartcard").toString());
//					m2.put("Description", sm.get("transactionremarks").toString());
//					m2.put("Remarks", sm.get("remarks").toString());
//					m2.put("Debit", sm.get("debit").toString());
//					m2.put("Credit", sm.get("credit").toString());
//					m2.put("Balance", sm.get("currentbalance").toString());
//					m2.put("Old Balance", sm.get("oldbalane").toString());
//					m2.put("Log date", sm.get("logdate").toString());
//					lst2.add(m2);
//				}
				Map m2 = new HashMap<>();
				m2.put("Customer Name", "");
				m2.put("Smartcard", "");
				m2.put("Description", "");
				m2.put("Remarks", "TOTAL");
				m2.put("Debit", String.format("%.2f", disrechargelogRepository
						.getCreditOrDebitAountByFrToDateStatus(distributorid, fromdate, todate, true)));
				m2.put("Credit", String.format("%.2f", disrechargelogRepository
						.getCreditOrDebitAountByFrToDateStatus(distributorid, fromdate, todate, false)));
				m2.put("Log date", "");

				lst2.add(m2);
				Map m1 = new HashMap<>();
				m1.put("lst1", lst2);
				lst1.add(m1);
				m1 = new HashMap<>();
				lst2 = new ArrayList();
				m2 = new HashMap<>();
				m2.put("Description", "Opening Balance");
				m2.put("Credit Amount", String.format("%.2f",
						disrechargelogRepository.getDistributorOpenBalance(distributorid, fromdate)));
				m2.put("Description1", "Closing Balance");
				m2.put("Debit Amount", String.format("%.2f",
						disrechargelogRepository.getDistributorClosingBalance(distributorid, todate)));
				lst2.add(m2);
				m2 = new HashMap<>();
				m2.put("Description", "Total Credit Amount");
				m2.put("Credit Amount", String.format("%.2f", disrechargelogRepository
						.getCreditOrDebitAountByFrToDateStatus(distributorid, fromdate, todate, false)));
				m2.put("Description1", "Total Debit Amount");
				m2.put("Debit Amount", String.format("%.2f", disrechargelogRepository
						.getCreditOrDebitAountByFrToDateStatus(distributorid, fromdate, todate, true)));
				lst2.add(m2);

				m1.put("lst2", lst2);
				lst1.add(m1);

			}

		} catch (Exception e) {
			System.out.println("Exception in common class getDistributorRechargeReport:" + e.getMessage());
		}
		return lst1;
	}

	public List<Map<String, Object>> getDistributorRechargeReport(int distributorid, int operatorid, String fromdate,
			String todate) {
		List<Map<String, Object>> resultList = new ArrayList<>();

		try {
			List<Map<String, Object>> response;

			if (operatorid == 0) {
				response = disrechargelogRepository.getDistributorRechargeLogByFrTodate(fromdate, todate,
						distributorid);
			} else {
				response = disrechargelogRepository.getDistributorRechargeLogByFrTodateOpid(fromdate, todate,
						distributorid, operatorid);
			}

//	        if (!response.isEmpty()) {
			for (Map<String, Object> sm : response) {
				Map<String, Object> record = new HashMap<>();

				record.put("customername", safeToString(sm.get("customername")));
				record.put("Smartcard", safeToString(sm.get("smartcard")));
				record.put("remarks2", safeToString(sm.get("transactionremarks")));
				record.put("productname", safeToString(sm.get("remarks")));
				record.put("remarks1", safeToString(sm.get("remarks1")));
				record.put("debitamount", Double.parseDouble((String) sm.get("debit")));
				record.put("creditamount", Double.parseDouble((String) sm.get("credit")));

				record.put("currentbalance", sm.get("currentbalance"));
				record.put("oldbalance", sm.get("oldbalance")); // fixed typo
				record.put("transactiondate", safeToString(sm.get("logdate")));
				record.put("rechargeLogHistoryResponse", null);

				resultList.add(record);
			}

			// Add final summary record with totals
			Map<String, Object> totalRecord = new HashMap<>();
			totalRecord.put("customername", "");
			totalRecord.put("Smartcard", "");
			totalRecord.put("remarks2", "");
			totalRecord.put("productname", "TOTAL");
			totalRecord.put("remarks1", "");
			totalRecord.put("transactiondate", "");
			totalRecord.put("oldbalance", 0.00);
			totalRecord.put("currentbalance", 0.00);

			BigDecimal totalDebit = disrechargelogRepository.getCreditOrDebitAountByFrToDateStatus(distributorid,
					fromdate, todate, true);
			BigDecimal totalCredit = disrechargelogRepository.getCreditOrDebitAountByFrToDateStatus(distributorid,
					fromdate, todate, false);
			System.out.println("total credit " + totalCredit + "total debit " + totalDebit);
			totalRecord.put("debitamount", totalDebit);
			totalRecord.put("creditamount", totalCredit);

			// Add rechargeLogHistoryResponse summary object
			Map<String, Object> summary = new HashMap<>();
			summary.put("openingbalance", disrechargelogRepository.getDistributorOpenBalance(distributorid, fromdate));
			summary.put("closingbalance", disrechargelogRepository.getDistributorClosingBalance(distributorid, todate));
			summary.put("totalcredit", totalCredit);
			summary.put("totaldebit", totalDebit);

			totalRecord.put("rechargeLogHistoryResponse", summary);

			resultList.add(totalRecord);
//	        }

		} catch (Exception e) {
			System.out.println("Exception in getDistributorRechargeReport: " + e.getMessage());
		}

		return resultList;
	}

	private String safeToString(Object obj) {
		return obj != null ? obj.toString() : "-";
	}

	public List getspinList(int operatorid, int reporttype) {
		List lst1 = new ArrayList();
		try {
			switch (reporttype) {
			case 0:
				List<TransactionGroupMaster> content = transgroupmasRepository.getAllActiveTransctionGroupList();

				Map m1 = new HashMap<>();
				m1.put("Id", 0);
				m1.put("Name", "All");
				lst1.add(m1);
				for (TransactionGroupMaster tg : content) {
					m1 = new HashMap<>();
					m1.put("Id", tg.getId());
					m1.put("Name", tg.getTransactionGroup());
					lst1.add(m1);
				}
				break;
			case 11:

				Map m2 = new HashMap<>();
				m2.put("Id", 0);
				m2.put("Name", "All");
				lst1.add(m2);
				m2 = new HashMap<>();
				m2.put("Id", 1);
				m2.put("Name", "SUB-ONLINE");

				lst1.add(m2);
				break;
			case 13:
				// bll type 1 means - fully paid, 2 means- Un paid, 3 means patial 4 means
				// excess
				Map m3 = new HashMap<>();

				m3.put("Id", 0);
				m3.put("Name", "All");
				lst1.add(m3);
				m3 = new HashMap<>();
				m3.put("Id", 1);
				m3.put("Name", "Paid");
				lst1.add(m3);
				m3 = new HashMap<>();
				m3.put("Id", 2);
				m3.put("Name", "UnPaid");
				lst1.add(m3);
				m3 = new HashMap<>();
				m3.put("Id", 3);
				m3.put("Name", "Partial");
				lst1.add(m3);
				m3 = new HashMap<>();
				m3.put("Id", 4);
				m3.put("Name", "Excess");
				lst1.add(m3);

				break;
			case 17:// AREA LIST

				List<AreaMstDTO> arealist = areamstRepository.getAreaListbyOperatorId(operatorid);

				Map m4 = new HashMap<>();
				m4.put("Id", 0);
				m4.put("Name", "All");
				lst1.add(m4);
				for (AreaMstDTO tg : arealist) {
					m4 = new HashMap<>();
					m4.put("Id", tg.getId());
					m4.put("Name", tg.getName());
					lst1.add(m4);
				}
				break;
			default:
				break;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getspinList:" + e.getMessage());

		}
		return lst1;
	}

	public Map<String, Object> getNewstatusDetailsbyHybridid(Long hybrid, int subid, String role, int uitype) {
		Map<String, Object> responseMap = new HashMap<>();
		try {

			int useragent = getUseragentByRole(role);
			System.out.println("smartcard search start:**********************" + subid);
			List<SmartcardDTO> smartcardList = new ArrayList<>();
			if (uitype == 1) {
				smartcardList = getSmartcardListBySubid(subid, useragent, hybrid);
			}
			List<String> pairsmartcardlist = getPairdSmartcardOrBoxidlist(pt.unpairsmartcard);// type 1 is smartcard
																								// pair list

			List<String> pairboxidlist = getPairdSmartcardOrBoxidlist(pt.unpairboxid);// type 2 is boxid pair list

			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(subid);

			System.out.println("status:" + sub.getCurrentstatus());

			System.out.println("smartcardlistsize:" + smartcardList.size());
			if (sub != null) {

				System.out.println("useragent:" + useragent);
				SmartcardDetails smartDet = new SmartcardDetails();
				// getting smartcard recharge information

				double sum_lco_amount = 0.00;
				PackageMaster packObj = new PackageMaster();

				System.out.println("sub:" + sub);
				int smartcount = 0;
				int boxcount = 0;
				boolean issuspend = false;

				System.out.println(
						"smartcount**********:" + smartcount + "boxcount:" + boxcount + "issuspend:" + issuspend);

				int base = 0;
				System.out.println("base:" + base);
				smartDet.setNewpackageid(0);

				boolean baseplan = false;
				int days = 0;
				System.out.println("days:" + days);
				String productlist = "0";

				List<PackageMasterDTO> managepacklist_notexp = new ArrayList<>();

				List<SmartcardPackage> cancel_product = new ArrayList<>();

				boolean expired = false;

				int castype = 0;
				boolean castypedis = false;

				MessageHistory msg = new MessageHistory();
				SubscriberPvrInfo pvrinfo = new SubscriberPvrInfo();

				boolean pvr = false;
				if (pvrinfo != null) {
					pvr = pvrinfo.isPvrsupport();

				}

				String pvrdisplay = "";
				if (pvr) {

					pvrdisplay = "Enable";
				} else {

					pvrdisplay = "Disable";
				}

				QuickOperationDetails qc = new QuickOperationDetails();

				qc.setSmartcard("No Smartcard");

				qc.setCustomername(sub.getCustomername());

				qc.setCasformid(sub.getCasformid());
				qc.setCustomernamelast(sub.getCustomernamelast());
				qc.setFathername(sub.getFathername());
				qc.setDateofbirth(sub.getDateofbirth());

				qc.setMobileno(sub.getMobileno());
				qc.setUsername(sub.getUsername());
				qc.setPassword(sub.getPassword());
				qc.setBalance(sub.getBalance());
				qc.setIslock(sub.isIslock());
				qc.setAddress(sub.getAddress());
				qc.setLandlineno(sub.getLandlineno());
				qc.setEmail(sub.getEmail());
				qc.setIdproof(sub.getIdproof());
				qc.setAreaid(sub.getAreaid());
				qc.setStreetid(sub.getStreetid());
				qc.setFormsubmissiondate(sub.getFormsubmissiondate());
				qc.setVerificationstatus(sub.getVerificationstatus());
				qc.setAddressproof(sub.getAddressproof());
				qc.setAddressprooftypeid(sub.getAddressprooftypeid());
				qc.setIdprooftypeid(sub.getIdprooftypeid());
				qc.setIslivetv(sub.isIslivetv());
				qc.setAreaname(sub.getAreaname());
				qc.setStreetname(sub.getStreetname());
				qc.setOperatorname(sub.getOperatorname());
				qc.setOperatorid(sub.getOperatorid());
//				System.out.println("testingquickoperation****");
				qc.setOpbalance(getOperatorBalance(sub.getOperatorid()));
				qc.setAddressproofname(sub.getProoftypename());
				qc.setIdproofname(sub.getAddresstypename());
				qc.setHybridid(sub.getHybridid());
//				System.out.println("testingquickoperation****1");
				qc.setInstalladdress(sub.getInstalladdress());

				qc.setIscollected(false);
				qc.setDummyarea(0);
				qc.setCustomerno(0);

				qc.setCastype(0);
				qc.setSubid(sub.getId());
				qc.setOperatorcontact(getOperator(sub.getOperatorid()).getContactnumber1());
				qc.setIssuspend(issuspend);
				qc.setPackageid(0);
				qc.setSmartpackagename("0");

				packObj.setId(base);

				int noOfDays = 0;

				qc.setNoofdays(0);
				qc.setMonthupstr("0");
				qc.setMonthexpstr("0");
				qc.setPackageupdateddate("-");
				qc.setDayup(0);
				qc.setYearup(0);
				qc.setDayexp(0);
				qc.setYearexp(0);

				qc.setStatus(0);
				qc.setBoxid("");
				qc.setIsboxblock(false);

				qc.setTcount(0);// addon total count
				qc.setAcount(0);// addon active count
				qc.setDcount(0);// addon deactive count

				qc.setTotalchannels(0);// alacarte total channels

				qc.setAchannels(0); // alacartye expiry channels
				qc.setDchannels(0);// alacarte not expiry paychannels
				qc.setActivationdate("");

				qc.setExpirydate("");

				qc.setPinnumber("");
				qc.setPvrdisplay("");
				qc.setPvrsupport(false);
				qc.setStatusdisplay("New_Sub");// for mobile application
				qc.setBoxstatus(false);
				qc.setCardbalance(0);

				qc.setIsrecuring(is.false_isactive);

				qc.setBaseplan(baseplan);

				qc.setCardbalance(0);
				qc.setSumlcoamount(sum_lco_amount);

				qc.setStatusSus(is.false_isactive);

				qc.setShowPairUnpair(is.false_isactive);

				qc.setShowPairUnpair(false);

				qc.setFirstTimeActivationDisable(1);

				qc.setSuspendstatus(0);
				qc.setPackage_status("New");

				qc.setPackageid(0);
				qc.setSmartpackagename("");

				qc.setCastypedisplay(false);

				qc.setOldexpirydate("");

				qc.setSmartcardlist(pairsmartcardlist);
				qc.setBoxidlist(pairboxidlist);
				responseMap.put("subscriberdetails", qc);
				responseMap.put("managepacklist_notexp", managepacklist_notexp);
				responseMap.put("smartcardlist", smartcardList);
				responseMap.put("pairedsmartcard", pairsmartcardlist);
				responseMap.put("pairedboxid", pairboxidlist);
				responseMap.put("message", msg);
				responseMap.put("cancelproduct", cancel_product);

			} else {
				responseMap.put("subscriberdetails", "");
				responseMap.put("managepacklist_notexp", "");
				responseMap.put("smartcardlist", "");
				responseMap.put("pairedsmartcard", "");
				responseMap.put("pairedboxid", "");
				responseMap.put("message", "");
				responseMap.put("cancelproduct", "");

			}

		} catch (Exception e) {
			System.out.println("Exception in common class getNewstatusDetailsbyHybridid:" + e.getMessage());
		}
		return responseMap;

	}

	public Long createhybriduserAndUpdatehybridid(SubscriberMst sub, String role, String username) {
		long id = 0l;
		try {
			int serviceid = 1;
			Operator op = operatorRepository.getOperatorByOperatorId(sub.getOperatorid());

			CreateHybridUserRequest chr = new CreateHybridUserRequest();
			chr.setUsername(sub.getUsername());
			chr.setPassword(sub.getPassword());
			chr.setMobileno(sub.getMobileno());
			chr.setRole(role);
			chr.setCreationbyusername(username);
			chr.setServices(String.valueOf(serviceid));
			chr.setArea(sub.getAreaname());
			chr.setCustomername(sub.getCustomername());
			chr.setOperatorid(op.getHybridid());

			ResponseEntity<MessageResponse> response = hybridClient.CreateUser(chr);
			String value = null;
			if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {

//				String body = (String) response.getBody(); // "updated succesfully:1234"
//
//				if (body != null && body.contains(":")) {
//					value = body.split(":")[1]; // result: "1234"
//				}
				MessageResponse body = response.getBody();
				if (body != null && body.getMessage().contains(":")) {
					value = body.getMessage().split(":")[1];
					System.out.println("Hybrid ID: " + value);

				}
				System.out.println("hybrid id: " + value);

			}
			id = Long.parseLong(value);

		} catch (Exception e) {
			System.out.println("Exception in createhybriduserAndUpdatehybridid:" + e.getMessage());
			return id = 0l;

		}
		return id;
	}

	public Long createhybridoperatorAndUpdatehybridid(Operator op, String role, String username) {
		long id = 0l;
		try {
			int serviceid = 1;

			CreateHybridUserRequest chr = new CreateHybridUserRequest();
			chr.setUsername(op.getUserid());
			chr.setPassword(op.getPassword());
			chr.setMobileno(op.getContactnumber1());
			chr.setRole(role);
			chr.setCreationbyusername(username);
			chr.setServices(String.valueOf(serviceid));
			chr.setArea(op.getArea());
			chr.setCustomername(op.getOperatorname());
			chr.setOperatorid(0l);

			ResponseEntity<MessageResponse> response = hybridClient.CreateUser(chr);
			String value = null;
			if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {

//				String body = (String) response.getBody(); // "updated succesfully:1234"
//
//				if (body != null && body.contains(":")) {
//					value = body.split(":")[1]; // result: "1234"
//				}
				MessageResponse body = response.getBody();
				if (body != null && body.getMessage().contains(":")) {
					value = body.getMessage().split(":")[1];
					System.out.println("Hybrid ID: " + value);

				}
				System.out.println("hybrid id: " + value);

			}
			id = Long.parseLong(value);

		} catch (Exception e) {
			System.out.println("Exception in createhybridoperatorAndUpdatehybridid:" + e.getMessage());
			return id = 0l;

		}
		return id;
	}

	public Long createhybridSublcoAndUpdatehybridid(RetailerMaster rm, String role, String username) {
		long id = 0l;
		try {
			int serviceid = 1;
			Operator op = operatorRepository.getOperatorByOperatorId(rm.getOperatorId());
//			List<Integer> arealist = getAreaList(rm.getRetailerId());
//			String areaname = areamstRepository.getAreanameByid(arealist);
			CreateHybridUserRequest chr = new CreateHybridUserRequest();
			chr.setUsername(rm.getUsername());
			chr.setPassword(rm.getPassword());
			chr.setMobileno(rm.getContactNo());
			chr.setRole(role);
			chr.setCreationbyusername(username);
			chr.setServices(String.valueOf(serviceid));
			chr.setArea(rm.getAddress());
			chr.setCustomername(rm.getRetailerName());
			chr.setOperatorid(op.getHybridid());

			ResponseEntity<MessageResponse> response = hybridClient.CreateUser(chr);
			String value = null;
			if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {

//				String body = (String) response.getBody(); // "updated succesfully:1234"
//
//				if (body != null && body.contains(":")) {
//					value = body.split(":")[1]; // result: "1234"
//				}
				MessageResponse body = response.getBody();
				if (body != null && body.getMessage().contains(":")) {
					value = body.getMessage().split(":")[1];
					System.out.println("Hybrid ID: " + value);

				}
				System.out.println("hybrid id: " + value);

			}
			id = Long.parseLong(value);

		} catch (Exception e) {
			System.out.println("Exception in createhybridSublcoAndUpdatehybridid:" + e.getMessage());
			return id = 0l;

		}
		return id;
	}

	public List<Map<String, Object>> getBillCollectionDetails(int operatorid, String fromdate, String todate,
			int billtype) {
		List<Map<String, Object>> response = new ArrayList<>();
		try {
			if (billtype == 0) {
				response = smartcardbillpaymentRepository.getBillPaymentByFrTodateOpid(fromdate, todate, operatorid);
			} else {
				response = smartcardbillpaymentRepository.getBillPaymentByFrTodateOpidBilltype(fromdate, todate,
						operatorid, billtype);
			}

		} catch (Exception e) {
			System.out.println("Exception in getBillCollectionDetails:" + e.getMessage());
		}
		return response;

	}

	public Image getSafeLogo(String logoPathFromDb) {
		try {
			File logoFile = new File(logoPathFromDb);
			if (logoFile.exists()) {
				return Image.getInstance(logoFile.getAbsolutePath());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			return Image.getInstance("/var/www/html/msologo/logo.png");
		} catch (Exception ex) {
			ex.printStackTrace();
			return null;
		}
	}

	public List<Map<String, Object>> getSublcodetailsbystatus(boolean is_wallet, String fromdate, String todate,
			String smartcard, int opid, int retailerid, int status) {
		List<Map<String, Object>> content1 = new ArrayList<>();
		try {

			if (is_wallet) {

				if (status == 0) {

					content1 = retailrechargelogRepository.getRechargeDetailsBySmartOpidFrToDate(fromdate, todate,
							smartcard, opid, retailerid);

				} else if (status == 1) {

					content1 = retailrechargelogRepository.getRechargeDetailsBySmartOpidFrToDateStatus(fromdate, todate,
							smartcard, opid, retailerid, false);

				} else {
					content1 = retailrechargelogRepository.getRechargeDetailsBySmartOpidFrToDateStatus(fromdate, todate,
							smartcard, opid, retailerid, true);
				}

			} else {

				if (status == 0) {
					content1 = retailrechargelogRepository.getRechargeDetailsBySmartOpidFrToDateUseragent(fromdate,
							todate, smartcard, opid, retailerid);
				} else if (status == 1) {

					content1 = retailrechargelogRepository.getRechargeDetailsBySmartOpidFrToDateUseragentStatus(
							fromdate, todate, smartcard, opid, retailerid, false);

				} else {
					content1 = retailrechargelogRepository.getRechargeDetailsBySmartOpidFrToDateUseragentStatus(
							fromdate, todate, smartcard, opid, retailerid, true);
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in common class:getSublcodetailsbystatus" + e.getMessage());
		}
		return content1;
	}

	public List<Map<String, Object>> getSublcoRechargeDetailsByStatus(boolean is_wallet, String fromdate, String todate,
			int opid, int retailerid, int status) {
		List<Map<String, Object>> content = new ArrayList<>();
		try {
			if (is_wallet) {
				if (status == 0) {
					content = retailrechargelogRepository.getRechargeLogDetailsByFrToDateOpidRetId(fromdate, todate,
							opid, retailerid);
				} else if (status == 1) {

					content = retailrechargelogRepository.getRechargeLogDetailsByFrToDateOpidRetIdStatus(fromdate,
							todate, opid, retailerid, false);
				} else {
					content = retailrechargelogRepository.getRechargeLogDetailsByFrToDateOpidRetIdStatus(fromdate,
							todate, opid, retailerid, true);
				}

			} else {
				if (status == 0) {
					content = retailrechargelogRepository.getRechargeDetailsByFrToDateOpidUserAgent(fromdate, todate,
							opid, retailerid);
				} else if (status == 1) {

					content = retailrechargelogRepository.getRechargeDetailsByFrToDateOpidUserAgentStatus(fromdate,
							todate, opid, retailerid, false);
				} else {
					content = retailrechargelogRepository.getRechargeDetailsByFrToDateOpidUserAgentStatus(fromdate,
							todate, opid, retailerid, true);
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in getSublcoRechargeDetailsByStatus:" + e.getMessage());
		}
		return content;
	}

	public double getSublcoBalance(int retailerid) {
		double balance = 0.0;
		try {
			balance = retailermasterRepository.getRetailerBalance(retailerid).doubleValue();
		} catch (Exception e) {
			System.out.println("Exception in common class get getSublcoBalance :" + e.getMessage());
			return balance;
		}
		return balance;

	}

	public boolean sendSms(double lcoamount, String opmobileno, String ip, Long userid, int rechargetype,
			String cusmobileno, String username, String smartcard) {
		boolean result = false;
		try {
			boolean msgresult = false;
			MsoMaster mso = msomasterRepository.getMsoMasterDetails();
			String msgkey = mso.getMsgApiKey() != null ? mso.getMsgApiKey() : "0";
			System.out.println("msgkey:" + msgkey);

			Long voucherno = 0l;
			String customername = "";
			String expirydate = "";
			String customerid = "";
			if (!smartcard.equals("nulll")) {
				SubscriberAccounts sub = subscriberaccountsRepository.getBySubAccountsSmartcard(smartcard);

				SubscriberMst s = subscribermstRepository.getSubscriberById(sub.getSubid());
				customername = s.getCustomername();
				SmartcardPackage sp = smartcardpackageRepository.getBySmartcard(smartcard);
				expirydate = sp.getExpirydate();
				voucherno = smartbillPaymentRepository.getIdBySmartcard(smartcard);
				customerid = s.getCasformid();
			} else {// operator
				Operator op = operatorRepository.getOperatorByUserid(username);
				customername = op.getOperatorname();
				expirydate = "";
				voucherno = 0l;
				customerid = "";
			}

			if (msgkey.contains(is.pink4sms)) {
				ResponseEntity<?> response = smsServiceimpl.sendPing4Sms(opmobileno, String.valueOf(lcoamount),
						rechargetype, cusmobileno, ip, username);
				System.out.println("response:" + response);
				msgresult = response.getStatusCode() == HttpStatus.OK;
			} else if (msgkey.contains(is.textsms)) {
				System.out.println("cusmobileno:" + cusmobileno + "lcoamount:" + lcoamount + "rechargetype:"
						+ rechargetype + "customername:" + customername + "customerid:" + customerid + "voucherno:"
						+ voucherno + "expairydate:" + expirydate);

				ResponseEntity<?> response = smsServiceimpl.sendTextSms(cusmobileno, String.valueOf(lcoamount),
						rechargetype, customername, "textsms", customerid, String.valueOf(voucherno), "0", expirydate,
						username, ip);
				System.out.println("msg response:" + response);
				msgresult = response.getStatusCode() == HttpStatus.OK;
			}

			System.out.println("msgresult:" + msgresult);

//			sendSmsOfficeNo(lcoamount, is.scnfOfficeno, ip, userid, rechargetype,cusmobileno,username,msgkey,customername,String.valueOf(voucherno),"0",expirydate,customerid);
		} catch (Exception e) {
			System.out.println("Exception in sendSms:" + e.getMessage());
		}
		return result;
	}

	public boolean sendSmsOfficeNo(double lcoamount, String mobileno, String ip, Long userid, int rechargetype,
			String cusmobileno, String username, String msgkey, String customername, String voucherno, String curbal,
			String expirydate, String customerid) {
		boolean result = false;
		try {

			boolean msgresult = false;
			if (msgkey.contains(is.pink4sms)) {
				ResponseEntity<?> response = smsServiceimpl.sendPing4Sms(mobileno, String.valueOf(lcoamount),
						rechargetype, cusmobileno, ip, username);
				System.out.println("response:" + response);
				msgresult = response.getStatusCode() == HttpStatus.OK;
			} else if (msgkey.contains(is.textsms)) {

				ResponseEntity<?> response = smsServiceimpl.sendTextSms(mobileno, String.valueOf(lcoamount),
						rechargetype, customername, "text sms", customerid, voucherno, curbal, expirydate, username,
						ip);
				System.out.println("response:" + response);
				msgresult = response.getStatusCode() == HttpStatus.OK;
			}

			System.out.println("msgresult:" + msgresult);

		} catch (Exception e) {
			System.out.println("Exception in sendSmsOfficeNo:" + e.getMessage());
		}
		return result;
	}

	public boolean updatemaster(String serverip, String port, int boxlength, int smartcardlength, int id) {
		boolean result = false;
		try {
			masterRepository.UpdateMaster(serverip, port, boxlength, smartcardlength, id);
			result = masterRepository.UpdateFcasMaster(serverip, port, boxlength, smartcardlength, 8) != null;// for
																												// fcas
																												// ip
																												// and
																												// cas
																												// version
																												// update
																												// for
																												// report
																												// and
																												// sms

		} catch (Exception e) {
			System.out.println("Exception in updatemaster:" + e.getMessage());
			result = false;
		}
		return result;
	}

	public String RechargeLimitCheck(String smartcard, int operatorid, String type, int useragent, int retailerid) {
		String result = "";
		try {
			MsoMaster mm = msomasterRepository.getMsoMasterDetailsByMsouseridAndMsomasterpassword(is.msouserid,
					is.msopassword);
			if (mm != null) {
				int count = 0;
				if (useragent == 2) {
					count = rechargelogRepository.getRechargeLimitCountByOpidType(operatorid, "%" + type + "%");

					if (count >= 10) {
						result = "YOUR LIMITS HAS BEEN EXCEEDED !!!";
					} else {
						int count_s = rechargelogRepository.getSmartcardRechargeLimitCountByOpidType(operatorid,
								"%" + type + "%", smartcard);

						if (count_s >= 2) {
							result = "Per day Limit Exceed for this smartcard " + type;
						} else {
							result = "Success";
						}
					}
				} else if (useragent == 4) {
					count = retailermasterRepository.getRetailerRechargeLimit(retailerid, "%" + type + "%");

					if (count >= 3000) {
						result = "YOUR LIMITS HAS BEEN EXCEEDED !!!";
					} else {
						int count_s = retailermasterRepository.getSmartcardRecahrgeLimitcountByRetaileridType(
								retailerid, "%" + type + "%", smartcard);

						if (count_s >= 100) {
							result = "Per day Limit Exceed for this smartcard " + type;
						} else {
							result = "Success";
						}
					}
				} else {
					result = "Success";
				}

			} else {
				result = "Success";
			}

		} catch (Exception e) {
			System.out.println("Exception in RechargeLimitCheck:" + e.getMessage());
		}
		return result;
	}

	public int getRechargeLogLcogroupid(int opid, String smartcard) {
		int lcogroupid = 0;
		try {
			Integer lcogid = rechargelogRepository.getRechargeLogLastLcogroupId(smartcard, opid);

			lcogroupid = lcogid != null ? lcogid : 0;
		} catch (Exception e) {
			System.out.println("getSmartcardRechargeLcogroupid:" + e.getMessage());
		}
		return lcogroupid;
	}

	public boolean checkPackageValid(String smartcard, int packageid) {
		boolean result = false;
		try {
			int castype = subscriberaccountsRepository.getCastypeBySmartcard(smartcard);
			int pcastype = packagemasterRepository.getCastypeByPackageid(packageid);
			System.out.println("castype:" + castype + "pcastype:" + pcastype);

			if (castype == pcastype) {
				result = true;
			}
		} catch (Exception e) {
			result = false;
			System.out.println("Exception in common class checkPackageValid:" + e.getMessage());
		}
		return result;
	}

	public List<Map<String, Object>> getPackageListBytype(int packagetype) {
		List<Map<String, Object>> plist = new ArrayList<>();
		try {
			plist = packagetype == 1 ? packagesRepository.getAllPackageList()
					: addonpackRepository.getAllAddonpackageList();

		} catch (Exception e) {
			System.out.println("Exception in common class getPackageListBytype:" + e.getMessage());
		}

		return plist;
	}

	public int getpackageIdByPackagetypeOrderIdCastype(int referenceid, int castype, int packagetype) {
		int id = 0;
		try {
			id = packagemasterRepository.getpackageId(referenceid, castype, packagetype);
		} catch (Exception e) {
			System.out.println("Exception in common class getpackageIdByPackagetypeOrderIdCastype:" + e.getMessage());
		}
		return id;

	}

	public int getPackageIdByOrderidPackagetype(int orderid, int packagetype) {
		int packageid = 0;
		try {
			if (orderid != 0) {

				if (packagetype == 1) {
					Packages pack = packagesRepository.getByOrderid(orderid);
					packageid = pack != null ? pack.getPackageid() : 0;
				} else {
					packageid = addonpackRepository.findIdByOrderid(orderid);

				}
			}
		} catch (Exception e) {
			System.out.println("Exception in common getPackageIdByOrderid" + e.getMessage());
		}
		return packageid;
	}

	public List<PackageMaster> getAddonListByChannellistType(String channellist, Integer type) {
		List<PackageMaster> pm = new ArrayList<>();
		try {
			if (channellist != null && type != null) {
				pm = packagemasterRepository.getAddonListBychannelistType(channellist, type);

			}
		} catch (Exception e) {
			pm = new ArrayList<>();
			System.out.println(
					"Exception in common class get package master getAddonListByChannellistType:" + e.getMessage());
		}
		return pm;
	}

	public int getAddonPackageIdByOrderid(int orderid) {
		int addpackageid = 0;
		try {
			if (orderid != 0) {
				AddonPackage pack = addonpackRepository.getAddonpackageByOrderId(orderid);
				addpackageid = pack != null ? pack.getId() : 0;
			}
		} catch (Exception e) {
			addpackageid = 0;
			System.out.println("Exception in common getAddonPackageIdByOrderid" + e.getMessage());
		}
		return addpackageid;
	}

	public double getPerDayAmountSublcoRefund(String channellist, String smartcard) {
		double msoamount = 0.00;
		try {
			System.out.println("channellist:**" + channellist);
			channellist = channellist.replaceAll(",$", "");
			List<Integer> chanvalue = Arrays.stream(channellist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());

			String maxIds = retailerrecharlogRepository.getMaxIdBySmartcardAndProductList(smartcard, chanvalue);

			maxIds = maxIds == null || maxIds.equals("") ? "0" : maxIds;
			maxIds = maxIds.endsWith(",") ? maxIds.substring(0, maxIds.length() - 1) : maxIds;
			System.out.println("maxIds:**" + maxIds);
			//
			List<Integer> idvalue = Arrays.stream(maxIds.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());

			System.out.println("idvalue:" + idvalue);
			Double msoa = retailerrecharlogRepository.getperdaymsoamount(idvalue);

			msoamount = msoa == null ? 0.00 : msoa;

			System.out.println("msoamount:" + msoamount);
		} catch (Exception e) {
			System.out.println("Exception in commong class per day amount refund by mso:" + e.getMessage());
		}
		return msoamount;
	}
	
	public String getHexDecimalColorvalueIPTV(int color) {
		String color_display = "";
		switch (color) {
		case 1:// red
			color_display = "#FF0000";
			break;
		case 2:// green
			color_display = "#008000";
			break;
		case 3:// blue
			color_display = "#0000FF";
			break;
		case 4:// yellow
			color_display = "#FFFF00";
			break;
		case 5:// pink
			color_display = "#EE66E9";
			break;
		case 6:// block
			color_display = "#000000";
			break;
		case 7:// white
			color_display = "#FFFFFF";
			break;
		case 8:// olive
			color_display = "#808000";
			break;
		case 9:// orange
			color_display = "#FF8000";
			break;
		case 10:// brown
			color_display = "#804000";
			break;

		default:
			break;

		}

		return color_display;
	}

	public boolean finger_print_logSchedule(String intend_id, String message, String position, String bg_color,
			String font_size, String font_color, String duration, String start_date, String end_date, String repeat_for,
			int castype, String time_gap, String transparancy, String fp_type, String type, String intend_to,
			boolean is_resend, boolean isforce, int service_id, String position_type, String x, String y,
			String show_style, String remarks, boolean isdelete,String nextfp) {
		boolean result = false;
		try {
			
			if (!font_color.contains("null") || !bg_color.contains("null") || !transparancy.contains("null")
					|| service_id != 0 || !font_size.contains("null") || !nextfp.contains("null")) {
				font_color = font_color;
				bg_color = bg_color;
				transparancy = transparancy;
				service_id = service_id;
				font_size = font_size;
				nextfp=nextfp;

			} else {
				font_color = "0";
				bg_color = "0";
				transparancy = "0";
				service_id = 0;
				font_size = "0";
				nextfp="0";
			}
			int s_id = Integer.valueOf(service_id);
			Fingerprint fpl = new Fingerprint(bg_color, duration, font_color, font_size, intend_id, message, position,
					repeat_for, start_date, end_date, castype, position_type, Integer.parseInt(x), Integer.parseInt(y),
					type, fp_type, time_gap, transparancy, isforce, s_id, intend_to, Dateformat.getcurrentdatetime(),
					isdelete,nextfp);

			fingerprintRepository.save(fpl);
			if (fpl != null) {
				result = true;

			}

		} catch (Exception e) {
			System.out.println("Eception in send log:" + e.getMessage());
		}
		return result;

	}
	
//
//	public List<Map<String, Object>> getDiscountListOpidAreaidSmartcard(int operatorid, int areaid, String smartcard,
//			boolean isdistributor, int lcogroupid) {
//		List<Map<String, Object>> responselist = new ArrayList<>();
//		try {
//
//			if (isdistributor) {
//				if (smartcard.isEmpty() || smartcard == null || smartcard.equals("null")) {
//					responselist = discountmstRepository.getDiscountDetailsByOpidLcogroupAreaDis(operatorid, areaid,
//							lcogroupid);
//				} else {
//					responselist = discountmstRepository.getDiscountDetailssmartcardDis(operatorid, lcogroupid,
//							smartcard);
//				}
//
//			} else {
//				if (smartcard.isEmpty() || smartcard == null || smartcard.equals("null")) {
//					responselist = discountmstRepository.getDiscountDetailsByOpidLcogroupArea(operatorid, areaid,
//							lcogroupid);
//				} else {
//					responselist = discountmstRepository.getDiscountDetailssmartcard(operatorid, lcogroupid, smartcard);
//				}
//			}
//			boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(operatorid) > 0;
//
//			double commission = 0.00;
//
//			for (Map<String, Object> map : responselist) {
//				int packageid = Integer.parseInt(map.get("package_id").toString());
//
//				if (checkdisunderlco) {
//					int distributorid = operatorRepository.getDistributorId(operatorid);
//
//					boolean ischecked = distributorcommissionRepository.checkIsUsed(operatorid, distributorid,
//							packageid) > 0;
//
//					if (ischecked) {
//						commission = distributorcommissionRepository.getDistributorCommission(operatorid, distributorid,
//								packageid);
//
//					}
//				}
//
//				double mso_amount = 0.00;
//				mso_amount = Double.parseDouble(map.get("mso_amount").toString()) + commission;
//
//				double commissionvalue = 0.00;
//				commissionvalue = Double.parseDouble(map.get("lco_commission").toString()) - commission;
//
//				map.put("package_commission", commissionvalue);// lcocommission
//				map.put("mso_amount", mso_amount);
//				map.put("new_commission_value",
//						commissionvalue - Double.parseDouble(map.get("discount_value").toString())); // rate
//
//			}
//
//		} catch (Exception e) {
//			System.out.println("Exception in getDiscountListOpidAreaidSmartcard:" + e.getMessage());
//		}
//		return responselist;
//	}
}
