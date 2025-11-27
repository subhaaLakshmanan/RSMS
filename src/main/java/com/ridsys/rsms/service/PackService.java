package com.ridsys.rsms.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.models.Fingerprint;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.request.AddonRequest;
import com.ridsys.rsms.request.ChannelRequest;
import com.ridsys.rsms.request.ChannelUpdateRequest;
import com.ridsys.rsms.request.PackageRequest;
import com.ridsys.rsms.request.RateRequest;

public interface PackService {
	ResponseEntity<?> getpackagelist(String role,String username);

	ResponseEntity<?> getpackageListforbulk(String role,String username);

	ResponseEntity<?> getaddonpackagelist(String role,String username);
	
	ResponseEntity<?>getAddonListforbulk();
	
	ResponseEntity<?>getAlacarteListforbulk();

	ResponseEntity<?> deletechannels(String role, String username, List<Integer> id);

	ResponseEntity<?> multiSelectChannelActive(List<Integer> id);

//ResponseEntity<?>createchannelservice(String channelname,MultipartFile file,String channeldesc,double channelfreq,int tsid,int serviceid,
//		int broadcasterrate,int broadcasterid,int categoryid,int distributorid,int channeltypeid,
//		double inramt,boolean ispaid,boolean ispercentage,int productid,double customeramount,String role);
	ResponseEntity<?> createchannelservice(ChannelRequest chanreq);

//ResponseEntity<?>updatechannelservice(String channelname,double inramt,int broadcasterid,int serviceid,int categoryid,int channeltypeid,boolean isactive,int productid,boolean ispercentage,
//		double customeramount,int channelid);

	ResponseEntity<?> updatechannelservice(ChannelUpdateRequest chanreq);

	ResponseEntity<?> getchanneldetailsbyChanid(int chanid);

	ResponseEntity<?> getpackagemasterdetails(String role, String username);

	ResponseEntity<?> getpackagemasterbasedetails(String role, String username, int type, int castype);

	ResponseEntity<?> updatePackageMaster(String role, String username, List<Integer> id, boolean type);

	ResponseEntity<?> createpackageservice(String package_name, String package_desc, double package_rate,
			MultipartFile file, int order_id, double tax_amount, double commission, double customer_amount,
			double mso_amount, boolean ispercentage, String role, String username);

	ResponseEntity<?> createaddonpackservice(AddonRequest addonreq);

	ResponseEntity<?> updateaddonservice(AddonRequest addonreq);

	ResponseEntity<RateRequest> gettaxdetails(double rate);

	ResponseEntity<?> getpercentagevalue(double commission, boolean ispercentage, double customer_amount);

	ResponseEntity<?> getcommissionvalue(double commission, double customer_amount);

	ResponseEntity<?> updatepackages(String package_name, String package_desc, double package_rate, double commission,
			int package_id, boolean ispercentage, int order_id);

	ResponseEntity<?> createclonepackage(int packageid, String packagename, String package_desc, double package_rate,
			int order_id, String role);

	ResponseEntity<?> getchannellistbyPackage(int packageid, String type);

	ResponseEntity<?> getchannelistbyAddonpackage(int packageid);

	ResponseEntity<?> managepackages(int packageid);

	ResponseEntity<?> manageaddonpackage(int id);

	ResponseEntity<?> getaddonlistByPackage(int packageid, int packagetype);

	ResponseEntity<?> getrcaschannelist(int packageid, int type);

	ResponseEntity<?> AddingdAlacarteToPackage(int packageid, String selectedchannellist, boolean modified);

	ResponseEntity<?> AddingdAlacarteToAddonPackage(int packageid, String selectedchannellist, boolean modified);

	ResponseEntity<?> AddingBouquetToPackage(int packageid, String selectedbouquetlist, boolean modifed,
			String removedchannellist);

	ResponseEntity<?> AddingBouquetToAddonPackage(int packageid, String selectedbouquetlist, boolean modifed,
			String removedchannellist);

	ResponseEntity<?> targetaddingalacartelistbypackage(int packageid, String selectedchanlist);

	ResponseEntity<?> targetaddingbouquetlistbypackage(int packageid, String selectedbouquetlist);

	ResponseEntity<?> targetaddingalacartelistbyAddonpackage(int packageid, String selectedchanlist);

	ResponseEntity<?> targetaddingbouquetlistbyAddonpackage(int packageid, String selectedbouquetlist);

	String savechannellistfile(MultipartFile file);

	ResponseEntity<?> saveuploadchannelist(String path);

	ResponseEntity<?> getAllsubscriptionDetails(String role);

	ResponseEntity<?> getallchannelist(String type,String role,String username);

	ResponseEntity<?> getCasListforPackage();

	ResponseEntity<?> getBaseProductReferenceDetails(int castype);

	ResponseEntity<?> getAddonProductReferenceDetails(int castype);

	ResponseEntity<?> getAlacarteProductReferenceDetails(int castype);

	ResponseEntity<?> saveReferenceDetails(List<PackageMasterDTO> baselist, int castype, int type);

	ResponseEntity<?> getProductTypeList();

	ResponseEntity<?> getProductListforOperator(int type);

	ResponseEntity<?> getOperatorProductListByTypeAndProductid(int type, int productid);

	ResponseEntity<?> addingOperatorListforProduct(int type, int productid, String oplist);

	ResponseEntity<?> getBasePackageByPackageId(int packageid);

	ResponseEntity<?> getAddonPackDetailsByAddonId(int packageid);

	ResponseEntity<?> getServiceList();
	
	

//	ResponseEntity<?>getPackageMasterDetailsByCastype(int castype);

}
