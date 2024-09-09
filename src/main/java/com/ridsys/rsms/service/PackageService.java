package com.ridsys.rsms.service;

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
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AddonPackageUpdateHistory;
import com.ridsys.rsms.models.Broadcaster;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.CategoryMaster;
import com.ridsys.rsms.models.ChannelTypeMaster;
import com.ridsys.rsms.models.ChannelUpdateHistory;
import com.ridsys.rsms.models.CommissionCalculation;
import com.ridsys.rsms.models.DistributorMaster;
import com.ridsys.rsms.models.LcoCommissionMaster;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.PackageMasterUpdateHistory;
import com.ridsys.rsms.models.PackageUpdateHistory;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.addonpackage;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.repository.AddonPackageUpdateHistoryRepository;
import com.ridsys.rsms.repository.BroadcasterRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.CategoryRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.ChannelTypeRepository;
import com.ridsys.rsms.repository.ChannelUpdateHistoryRepository;
import com.ridsys.rsms.repository.DistributorRepository;
import com.ridsys.rsms.repository.LcoCommissionMasterRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackageMasterUpdateHistoryRepository;
import com.ridsys.rsms.repository.PackageUpdateHistoryRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.TaxMasterRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.request.AddonRequest;
import com.ridsys.rsms.request.ChannelRequest;
import com.ridsys.rsms.request.PackageRequest;
import com.ridsys.rsms.responce.MessageResponse;

import jakarta.transaction.Transactional;
@Service
public class PackageService {
	
	@Autowired
	PackagesRepository packageRepository;
	@Autowired
	addonpackageRepository addonpackrespository;
	@Autowired
	PackageUpdateHistoryRepository packageupdatehistoryRepository;
	@Autowired
	LcoCommissionMasterRepository lcocommissionmasterRepository;
	@Autowired
	TaxMasterRepository taxmasterRepository;
	@Autowired
	CasMasterRepository casmasterRepository;
	@Autowired
	LcoGroupMasterRepository lcogroupmasterReposiory;
	@Autowired
	PackageMasterRepository packagemasterRepository;
	@Autowired
	PackageMasterUpdateHistoryRepository packagemasterupdatehistoryRepository;
	@Autowired
	ChannelRepository channelRepository;
	@Autowired
	UserRepository userRepository;
	@Autowired
	AddonPackageUpdateHistoryRepository addonpackageupdatehistoryRepository;
	@Autowired
	ChannelUpdateHistoryRepository channelupdatehistoryRepository;
	@Autowired
	CategoryRepository categoryRepository;
	@Autowired
	DistributorRepository distributorRepository;
	@Autowired
	ChannelTypeRepository channeltypeRepository;
	@Autowired
	BroadcasterRepository broadcasterRepository;
	
	
	




public String savelogo(MultipartFile file,int packageid,int type)
{
	String filepath="";
	ProductTypeService pt=new ProductTypeService();
	try
	{
	String fileName = StringUtils.cleanPath(file.getOriginalFilename());

	String uploadDir="";
	if(type==pt.basetype)
	{
uploadDir = "/var/www/html/package/" + packageid;
filepath=uploadDir+"/"+fileName;
packageRepository.updatepacklogo(filepath,packageid);
	}
	if(type==pt.addontype)
	
	{
		uploadDir = "/var/www/html/addonpackage/" + packageid;
		filepath=uploadDir+"/"+fileName;
		addonpackrespository.updateaddonlogo(filepath, packageid);
		
	}
	if(type==pt.channeltype)
	{
		uploadDir = "/var/www/html/channel/" + packageid;
		filepath=uploadDir+"/"+fileName;
		channelRepository.updatechanlogo(filepath,packageid);
	}
	if(type==pt.channellist)
	{
		uploadDir = "/var/www/html/channel";
		filepath=uploadDir+"/"+fileName;
	}

	saveFile(uploadDir, fileName, file);
	
		
	}
	catch(Exception e)
	{
		System.out.println("Exeption:"+e.getMessage());
	}
	return filepath;
}
public static void saveFile(String uploadDir, String fileName, MultipartFile multipartFile) throws IOException {
	Path uploadPath = Paths.get(uploadDir);
	System.out.println("path:"+uploadPath);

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

	
	
	
	
	
//	
//	public boolean updatepackagemaster(int productid,int type,double rate,String packagename)
//	{
//		boolean result=false;
//		Dateformat datef=new Dateformat();
//		LcoCommissionMaster lcm   = lcocommissionmasterRepository.getcommissionvalue(type, productid, lcogroupmasterReposiory.getOneGroupId());
//		   double lco_commission=0.0;
//		   if(lcm.is_percentage())
//		   {
//			   lco_commission=rate*(lcm.getCommission_value()/100);
//		   }
//		   else
//		   {
//			   lco_commission=lcm.getCommission_value();
//		   }
//		 double tax = taxmasterRepository.gettaxpercentage();
////         System.out.println("lco_commision:::" + lco_commision);
////         System.out.println("   TAX  :" + tax);
////         System.out.println("product_id*************" + product_id);
//         double tax_amount = tax * rate;
//         double commission_amount = lco_commission;
//         double customer_amount = rate + tax_amount;
//         double mso_amount = customer_amount - commission_amount;
//         
//         for(PackageMaster pm:packagemasterRepository.findallbyReferenceIdAndType(productid, type))
//         {
//        	 PackageMaster pkm=packagemasterRepository.getbyReferenceCasAndType(productid, pm.getCastype(), type);
//        	 PackageMasterUpdateHistory pmuh=new PackageMasterUpdateHistory(pkm.getProductname(), packagename, pkm.getReferenceid(), productid, pkm.getRate(), rate, pkm.getCastype(), pkm.getCastype(),
//        			 pkm.getType(), type, pkm.isIsdefault_package(), pkm.isIsdefault_package(), datef.getCurrentDatetime(), pkm.getId(), pkm.getCasproductid(),
//        			 productid, pkm.getTax(), tax_amount, pkm.getLcocommission(), commission_amount);
//        	 packagemasterupdatehistoryRepository.save(pmuh);
//        	 if(pmuh.getId()!=0)
//        	 {
//        		         		 
//        		  packagemasterRepository.updatepackagedata(rate,datef.getCurrentDatetime(),productid,packagename,tax_amount,
//        	        		lco_commission,customer_amount,mso_amount,pkm.getReferenceid(),pm.getCastype(),type);
//        		 
//        		 
//        	 }
//        	 
//         }
//         return result;
//	}
//	
	
	
	
	
	
		
}
