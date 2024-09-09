package com.ridsys.rsms.service.Impl;

import java.util.ArrayList;
import java.util.List;

//import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.Broadcaster;
import com.ridsys.rsms.models.CategoryMaster;
import com.ridsys.rsms.models.ChannelTypeMaster;
import com.ridsys.rsms.models.DistributorMaster;
import com.ridsys.rsms.repository.BroadcasterRepository;
import com.ridsys.rsms.repository.CategoryRepository;
import com.ridsys.rsms.repository.ChannelTypeRepository;
import com.ridsys.rsms.repository.DistributorRepository;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.MasterService;
import com.ridsys.rsms.service.ProductTypeService;

import jakarta.security.auth.message.callback.PrivateKeyCallback.IssuerSerialNumRequest;
import jakarta.transaction.Transactional;

@Service
public class MasterServiceImpl implements MasterService {

	@Autowired
	BroadcasterRepository broadcasterRepository;

	@Autowired
	DistributorRepository distributorRepository;
	@Autowired
	ChannelTypeRepository channeltypeRepository;
	@Autowired
	CategoryRepository categoryRepository;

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

	public ResponseEntity<?> deleteCategory(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		IsactiveService iss = new IsactiveService();
		if (id.size() > 0) {

			for (int i = 0; i < id.size(); i++) {
				if (categoryRepository.getcountbyid(id.get(i)) > 0) {
					CategoryMaster cm = categoryRepository.getById(id.get(i));
					cm.setId(id.get(i));
					cm.setUpdateddate(Dateformat.getCurrentDatetime());
					cm.setIsactive(iss.false_isactive);
					categoryRepository.save(cm);

				}

			}

			return ResponseEntity.ok(new MessageResponse("Category Deleted Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Please Select atleast one Category for Delete"));
		}
	}

	public ResponseEntity<?> multiSelectCategoryActive(List<Integer> id) {
		try {

			IsactiveService iss = new IsactiveService();
			if (id.size() > 0) {

				for (int i = 0; i < id.size(); i++) {
					if (categoryRepository.getcountbyid(id.get(i)) > 0) {
						CategoryMaster cm = categoryRepository.getById(id.get(i));
						cm.setId(id.get(i));
						cm.setUpdateddate(Dateformat.getCurrentDatetime());
						cm.setIsactive(iss.true_isactive);
						categoryRepository.save(cm);

					}

				}

				return ResponseEntity.ok(new MessageResponse("Category Actived Successfully"));
			} else {
				return ResponseEntity.ok(new MessageResponse("Please Select atleast one Category for Active"));
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> deleteBroadcaster(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {

		IsactiveService iss = new IsactiveService();

		if (id.size() > 0) {
			for (int i = 0; i < id.size(); i++) {
				int idd = id.get(i);
				if (broadcasterRepository.existsById(idd) > 0) {
					Broadcaster bm = broadcasterRepository.getById(id.get(i));
					bm.setIsactive(iss.false_isactive);
					bm.setId(id.get(i));
					bm.setUpdateddate(Dateformat.getCurrentDatetime());
					broadcasterRepository.save(bm);
				}
			}
			return ResponseEntity.ok(new MessageResponse("Broadcaster Deleted Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Please Select atleast one Broadcaster for Delete"));
		}

	}

	public ResponseEntity<?> multiSelectActiveForBroadcaster(List<Integer> id) {
		try {
			IsactiveService iss = new IsactiveService();

			if (id.size() > 0) {
				for (int i = 0; i < id.size(); i++) {
					int idd = id.get(i);
					if (broadcasterRepository.existsById(idd) > 0) {
						Broadcaster bm = broadcasterRepository.getById(id.get(i));
						bm.setIsactive(iss.true_isactive);
						bm.setId(id.get(i));
						bm.setUpdateddate(Dateformat.getCurrentDatetime());
						broadcasterRepository.save(bm);
					}
				}
				return ResponseEntity.ok(new MessageResponse("Broadcaster Actived Successfully"));
			} else {
				return ResponseEntity.ok(new MessageResponse("Please Select atleast one Broadcaster for Active"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> deleteChanneltype(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		IsactiveService iss = new IsactiveService();

		if (id.size() > 0) {
			for (int i = 0; i < id.size(); i++) {

				if (channeltypeRepository.getcountbyId(id.get(i)) > 0) {
					ChannelTypeMaster ctm = channeltypeRepository.getById(id.get(i));
					ctm.setId(id.get(i));
					ctm.setUpdateddate(Dateformat.getCurrentDatetime());
					ctm.setIsactive(iss.false_isactive);
					channeltypeRepository.save(ctm);
				}
			}
			return ResponseEntity.ok(new MessageResponse("Channel Type Deleted Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Please Select atleast one Channel Type for Delete"));
		}
	}

	public ResponseEntity<?> multiSelectActiveForChannelType(List<Integer> id) {
		try {
			IsactiveService iss = new IsactiveService();

			if (id.size() > 0) {
				for (int i = 0; i < id.size(); i++) {

					if (channeltypeRepository.getcountbyId(id.get(i)) > 0) {
						ChannelTypeMaster ctm = channeltypeRepository.getById(id.get(i));
						ctm.setId(id.get(i));
						ctm.setUpdateddate(Dateformat.getCurrentDatetime());
						ctm.setIsactive(iss.true_isactive);
						channeltypeRepository.save(ctm);
					}
				}
				return ResponseEntity.ok(new MessageResponse("Channel Type Actived Successfully"));
			} else {
				return ResponseEntity.ok(new MessageResponse("Please Select atleast one Channel Type for Active"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> deleteDistributor(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		IsactiveService iss = new IsactiveService();

		if (id.size() > 0) {
			for (int i = 0; i < id.size(); i++) {
				if (distributorRepository.getcountById(id.get(i)) > 0) {
					DistributorMaster dm = distributorRepository.getById(id.get(i));
					dm.setId(id.get(i));
					dm.setUpdateddate(Dateformat.getCurrentDatetime());
					dm.setIsactive(iss.false_isactive);
					distributorRepository.save(dm);
				}
			}
			return ResponseEntity.ok(new MessageResponse("Distributor Deleted Successfully"));
		} else {
			return ResponseEntity.ok(new MessageResponse("Please Select atleast one Distributor for Delete"));
		}

	}

	public ResponseEntity<?> multiSelectActiveForDistributor(List<Integer> id) {

		try {

			IsactiveService iss = new IsactiveService();

			if (id.size() > 0) {
				for (int i = 0; i < id.size(); i++) {
					if (distributorRepository.getcountById(id.get(i)) > 0) {
						DistributorMaster dm = distributorRepository.getById(id.get(i));
						dm.setId(id.get(i));
						dm.setUpdateddate(Dateformat.getCurrentDatetime());
						dm.setIsactive(iss.true_isactive);
						distributorRepository.save(dm);
					}
				}
				return ResponseEntity.ok(new MessageResponse("Distributor Actived Successfully"));
			} else {
				return ResponseEntity.ok(new MessageResponse("Please Select atleast one Distributor for Active"));
			}

		} catch (Exception e) {
			System.out.println();
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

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
}
