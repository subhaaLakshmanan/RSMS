package com.ridsys.rsms.service.Impl;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PaymentChannelAmountInfo;
import com.ridsys.rsms.DTO.PaymentChannelDTO;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PaymentChannel;
import com.ridsys.rsms.models.PaymentChannelPayConfirmation;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.LcoBusinessRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PaymentChannelRepository;
import com.ridsys.rsms.repository.TaxMasterRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.request.LocalChannelCreateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.LocalChannelService;

@Service
public class LocalChannelServiceImpl implements LocalChannelService {

	@Autowired
	private PaymentChannelRepository paymentchannelRepository;

	@Autowired
	private TaxMasterRepository taxmasterRepository;

	@Autowired
	private ChannelRepository channelRepository;
	@Autowired
	private OperatorRepository opertorRepository;

	@Autowired
	IsactiveService is;

	@Autowired
	private PackageManage pm;

	@Autowired
	private CommonClass c;

	@Autowired
	private OperatorRepository operatorRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private LcoBusinessRepository lcobusinessRepository;

	@Autowired
	private LcoGroupMasterRepository lcogroupmasterRepository;

	DecimalFormat df2 = new DecimalFormat(".##");

	@Override
	public ResponseEntity<?> getAllLocalChannelList() {
		List<PaymentChannelDTO> list = new ArrayList<>();
		try {
//			System.out.println("list:");
			list = paymentchannelRepository.getAllPaymentChannelList();
//			System.out.println("list:" + list);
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
	public ResponseEntity<?> getLocalChannelList() {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			responseMap = c.getLocalChannellist();
			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			} else {
				return ResponseEntity.ok(responseMap);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getLocalChannelOperatorlist() {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			responseMap = c.getLocalChannelOperatorList();
			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No Content"));
			} else {
				return ResponseEntity.ok(responseMap);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getLocalCreationAmountDetails(double channelRate, boolean isTax) {
		try {
			PaymentChannelAmountInfo amountInfo = new PaymentChannelAmountInfo();
			double tax = 0.0;
			double calculatedTax = 0.0;
			double sellingPrice = 0.0;

			if (isTax) {
				tax = taxmasterRepository.getLocalChannelPercentage();

				System.out.println("Tax percentage: " + tax);

				// Calculate the tax and selling price
				calculatedTax = Double.valueOf(df2.format(channelRate * tax));
				sellingPrice = Double.valueOf(df2.format(channelRate + calculatedTax));

				System.out.println("Calculated tax: " + calculatedTax);
				amountInfo.setLcoprice(sellingPrice);
				amountInfo.setTax(calculatedTax);
			} else {
				amountInfo.setLcoprice(channelRate);
				amountInfo.setTax(0.0);
			}

			System.out.println("Final tax: " + tax);
			System.out.println("Selling price: " + sellingPrice);

			return ResponseEntity.ok(amountInfo);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Error: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createLocalChannel(int channelid, int operatorid, double tax, double lcoprice,
			boolean istax, double channelrate, int lcn) {
		try {
			channel chan = channelRepository.getbyChannelid(channelid);
			PaymentChannel pay = new PaymentChannel(chan.getChannelid(), chan.getChannelname(), chan.getServiceid(),
					lcn, operatorid, BigDecimal.valueOf(lcoprice), BigDecimal.valueOf(tax),
					BigDecimal.valueOf(channelrate), is.true_isactive, Dateformat.getcurrentdatetime());
			paymentchannelRepository.save(pay);
			if (pay != null) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Local Channel Created Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Local Channel Creation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateLocalChannel(Long id, int channelId, int operatorId, double tax, double lcoPrice,
			boolean isTax, double channelRate, int lcn, boolean isActive) {
		try {
// Retrieve the channel and payment channel details
			channel channel = channelRepository.getbyChannelid(channelId);
			PaymentChannel paymentChannel = paymentchannelRepository.getPayChanById(id);

// Update the operator for the local channel
			operatorRepository.updateLocalChannelOperator(operatorId);

// Set the payment channel properties
			paymentChannel.setChannelName(channel.getChannelname());
			paymentChannel.setChannelRate(BigDecimal.valueOf(channelRate));
			paymentChannel.setServiceId(channel.getServiceid());
			paymentChannel.setChannelId(channel.getChannelid());
			paymentChannel.setTax(BigDecimal.valueOf(tax));
			paymentChannel.setLcoPrice(BigDecimal.valueOf(lcoPrice));
			paymentChannel.setIsActive(isActive);

// Determine the status based on isActive
			int status = isActive ? 1 : 0;
			System.out.println("isActive:" + isActive);
// Retrieve the expiry date and manage the local channel
			String expiryDate = paymentchannelRepository.getPaymentChannelExpirydate(operatorId,
					paymentChannel.getServiceId());
			System.out.println("expirydate:**********"+expiryDate);
			PackageInformation pinfo = pm.localChannelCalculationExpiry(channel.getServiceid(), expiryDate, status);
			int opid = paymentchannelRepository.getPaymentChannelBySeriviceId(channel.getServiceid()).getOperatorid();
			MsoMaster m = c.getMsoMaster();

			String result = pm.expiry_local_channelForBossSMS(channel.getServiceid(), expiryDate, status, pinfo, opid,
					m.getMsoUserid(), m.getMsoMasterPassword());

			if (result.contains("Success")) {
				// Save the updated payment channel
				paymentchannelRepository.save(paymentChannel);

				return ResponseEntity.ok(new MessageResponse("Payment Channel Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Error: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getLocalChannelByServiceid(int serviceid) {
		PaymentChannelDTO pm = new PaymentChannelDTO();
		try {
			pm = paymentchannelRepository.getPaymentChannelBySeriviceId(serviceid);
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Invalid local channel"));
			}
			return ResponseEntity.ok(pm);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getLocalChannelPayConfirmation(double paidAmount, int serviceId, boolean isCredit) {
		PaymentChannelPayConfirmation pc = new PaymentChannelPayConfirmation();

		try {
			// Retrieve payment channel information
			PaymentChannelDTO paymentChannel = paymentchannelRepository.getPaymentChannelBySeriviceId(serviceId);
			double lcoPrice = paymentChannel.getLcoprice().doubleValue();
			double pricePerDay = lcoPrice / 30;

			System.out.println("Price per day: " + pricePerDay + " Paid amount: " + paidAmount);

			// Validate paid amount
			if (pricePerDay < paidAmount) {
				double totalAmount = 0.00;
				int days = 0;
				double fixedAmount = 0.0;
				double calcAmount = 0.00;
				String newExpiryDate = "";
				String oldExpiryDate = paymentChannel.getExpirydate().substring(0, 10);

				// Calculate new expiry date based on payment type
				if (isCredit) {
					totalAmount = paidAmount;
				} else {
					totalAmount = paymentChannel.getBalance() + paidAmount;
				}

				// Calculate the number of days and the fixed amount
				if (totalAmount > 0) {
					double decimalDays = Double.valueOf(df2.format(totalAmount / pricePerDay));
					days = (int) decimalDays;
					calcAmount = days * pricePerDay;

					if (calcAmount < totalAmount) {
						fixedAmount = Double.valueOf(df2.format(totalAmount - calcAmount));
					}

					// Update expiry date
					newExpiryDate = c.updateExpiryDate(oldExpiryDate, days) + " 23:59:59";
				} else {
					pc.setIsdays(true); // or is.false_isactive as needed
				}

				// Set the response values
				pc.setNewexpirydate(newExpiryDate);
				pc.setDays(days);
				pc.setShownewexpirydate(true);
				return ResponseEntity.ok(pc);

			} else {
				pc.setDays(0);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please provide an amount greater than the channel rate."));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Error: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> payLocalChannel(double paidamount, boolean iscredit, int serviceid, String role, int days,
			String newexpirydate)

	{
		String result = "";
		try {
			MsoMaster m = c.getMsoMaster();
			int userAgent = c.getUseragentByRole(role);
			result = pm.balanceUpdate(serviceid, paidamount, userAgent, iscredit, m.getMsoUserid(),
					m.getMsoMasterPassword(), days, newexpirydate);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getAllLocalChannelBroadcasterList() {
		List<Operator> list = new ArrayList<>();
		try {
			System.out.println("list:");
			list = operatorRepository.getLocalChannelOperatorList();
			System.out.println("list:" + list);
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
	public ResponseEntity<?> createLocalChannelLTB(LocalChannelCreateRequest lc) {
		try {
			// Check if user ID and contact number already exist
			boolean userExists = operatorRepository.existsByUserid(lc.getUserid());
			boolean contactExists = operatorRepository.existsByContactnumber1(lc.getMobileno());

			// Log the existence checks
			System.out.println("User exists: " + userExists);
			System.out.println("Contact exists: " + contactExists);

			// Handle existing user ID and contact number
			if (contactExists && userExists) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator Contact Number and UserId Already Exists"));
			}
			if (contactExists) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator Contact Number is Already Exists"));
			}
			if (userExists) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator UserId is Already Exists"));
			}

			// Validate user ID and password
			if (lc.getUserid().isEmpty() || lc.getPassword().isEmpty()) {
				return ResponseEntity.badRequest().body(new MessageResponse("User ID or password cannot be empty."));
			}
			if (lc.getUserid().length() < 5 || lc.getUserid().length() > 10) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("The username length should be between 5 and 10 characters."));
			}
			if (lc.getPassword().length() < 6 || lc.getPassword().length() > 12) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("The password length should be between 6 and 12 characters."));
			}

			// Additional existence checks in other repositories
			if (userRepository.existsByUsername(lc.getUserid())) {
				return ResponseEntity.badRequest().body(new MessageResponse("Username is already taken."));
			}
			if (userRepository.existsByEmail(lc.getMail())) {
				return ResponseEntity.badRequest().body(new MessageResponse("Mail Id is already in use."));
			}

			// Create the operator if all checks pass
			int lcobusinessid = lcobusinessRepository.getOnelcoBusinessId();
			int lcogroupid = lcogroupmasterRepository.getOneGroupId();

			Operator operator = new Operator(lc.getOperatorname(), lc.getAddress(), lc.getArea(), lc.getState(),
					lc.getPincode(), lc.getMobileno(), lc.getMail(), Dateformat.getCurrentDatetime(), is.issactivetrue,
					lc.getUserid(), lc.getPassword(), lc.getNameheader(), is.true_isactive, lcobusinessid, lcogroupid,lc.getMobileno());// `isactive'
																														// true,vlan
																														// value
																														// is
																														// 0,//
																														// `isactivetrue'
																														// string
																														// value

			operatorRepository.save(operator);

			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Operator Created Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

}
