package com.ridsys.rsms.comm;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.OnlinePaymentLog;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PaymentGatewayMaster;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.RetailerRechargeLog;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.SubscriberOnlinePaymentLog;
import com.ridsys.rsms.models.SubscriberRechargeLog;
import com.ridsys.rsms.repository.OnlinePaymentLogRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackagePlanRepository;
import com.ridsys.rsms.repository.PaymentGatewayMasterRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RetailerRechargeLogRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.SubscriberOnlinePaymentLogRepository;
import com.ridsys.rsms.repository.SubscriberRechargeLogRepository;

@Service
public class RefreshHistory {
	@Autowired
	private PaymentGatewayMasterRepository paymentgatewayRepository;

	@Autowired
	private OnlinePaymentLogRepository onlinepaymentlogRepository;
	@Autowired
	private RechargeLogRepository rechargelogRepository;
	@Autowired
	private OperatorRepository operatorRepository;

	@Autowired
	private RetailerMasterRepository retailermasterRepository;
	@Autowired
	private CommonClass commonclass;
	@Autowired
	private RetailerRechargeLogRepository retailerrechargelogRepository;
	@Autowired
	private SubscriberOnlinePaymentLogRepository subscriberonlinepaymentlogRepository;

	@Autowired
	private SubscriberMstRepository subscribermstRepository;

	@Autowired
	private SubscriberRechargeLogRepository subscriberrechargelogRepository;
	@Autowired
	private PackagePlanRepository packageplanRepository;

	public String call_refresh_easebuzz(String transaction_id, int type) {
		String responce = "";
		try {
			if (type == 3) {
				String useragent = subscriberonlinepaymentlogRepository.getUseragentBytransactionId(transaction_id);
				if (useragent.equals("10")) {
					responce = call_request_easebuzz_User(transaction_id, useragent);

				} else {
					responce = call_request_easebuzz(transaction_id, type);

				}

			} else {
				responce = call_request_easebuzz(transaction_id, type);
			}
		} catch (Exception e) {

			System.out.println("exception pay678:" + e.getMessage());
		}
		return responce;
	}

//	    
	public String call_request_easebuzz(String transactionid, int type) {
		String responce = "Failed";
		try {

			OnlinePaymentLog opobj = new OnlinePaymentLog();
			SubscriberOnlinePaymentLog subobj = new SubscriberOnlinePaymentLog();
			PaymentGatewayMaster payobj = new PaymentGatewayMaster();
			Operator op = new Operator();
			SubscriberMst sm = new SubscriberMst();

			int operatorid = 0;
			if (type == 2) {
				RetailerMaster retdata = retailermasterRepository.getByRetailerId(opobj.getUserId());
				operatorid = retdata.getOperatorId();
				payobj = paymentgatewayRepository.activePayment(operatorid);
				op = operatorRepository.findByOperatorids(operatorid);
				opobj = onlinepaymentlogRepository.getbytxnid(transactionid);

			} else if (type == 1) {
				opobj = onlinepaymentlogRepository.getbytxnid(transactionid);
				payobj = paymentgatewayRepository.activePayment(opobj.getUserId());
				op = operatorRepository.findByOperatorids(opobj.getUserId());
			

			} else if (type == 3) {
				String useragent = subscriberonlinepaymentlogRepository.getUseragentBytransactionId(transactionid);
				if (useragent.equals("10")) {
					payobj = paymentgatewayRepository.activePayment("EASEBUZZ_SPLIT");

				} else {
					subobj = subscriberonlinepaymentlogRepository.getbytxnid(transactionid);
					payobj = paymentgatewayRepository.activePayment(subobj.getOperatorid());
					sm = subscribermstRepository.getSubById(subobj.getSubid());
				}

			}
			String s1 = "";

			if (type == 3) {
				s1 = payobj.getApikey().trim() + "|" + transactionid.trim() + "|" + subobj.getAmount().doubleValue() + "|"
						+ sm.getEmail().trim() + "|" + subobj.getContact().trim() + "|" + payobj.getIv().trim();

			} else {
				s1 = payobj.getApikey().trim() + "|" + transactionid.trim() + "|" + opobj.getAmount().doubleValue() + "|"
						+ op.getMail().trim() + "|" + opobj.getContact().trim() + "|" + payobj.getIv().trim();

			}
			String hash = encryptThisString(s1);

			HashMap<String, String> m = new HashMap<>();
			if (type == 3) {
				m.put("key", payobj.getApikey());
				m.put("txnid", transactionid);
				m.put("amount", String.valueOf(subobj.getAmount()));
				m.put("email", sm.getEmail());
				m.put("phone", subobj.getContact());
				m.put("hash", hash);
			} else {
				m.put("key", payobj.getApikey());
				m.put("txnid", transactionid);
				m.put("amount", String.valueOf(opobj.getAmount()));
				m.put("email", op.getMail());
				m.put("phone", opobj.getContact());
				m.put("hash", hash);
			}

			String url_param = getDataString(m);

			try {

				if (opobj.getStatus().equals("success")) {
					System.out.println("no change success =============");
					responce = "No Changes";

				} else {
					byte[] postData = url_param.getBytes(StandardCharsets.UTF_8);
					int postDataLength = postData.length;
//                     String request_url = "https://testdashboard.easebuzz.in/transaction/v1/retrieve";  // for test
					String request_url = " https://dashboard.easebuzz.in/transaction/v1/retrieve "; // for live
					URL url = new URL(request_url);
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setInstanceFollowRedirects(false);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
					conn.setRequestProperty("charset", "utf-8");
					conn.setRequestProperty("Content-Length", Integer.toString(postDataLength));
					conn.setUseCaches(false);
					try (DataOutputStream wr = new DataOutputStream(conn.getOutputStream())) {
						wr.write(postData);
					}

					String apiresponse = "";
					try (BufferedReader br = new BufferedReader(
							new InputStreamReader(conn.getInputStream(), "utf-8"))) {
						StringBuilder response_data = new StringBuilder();
						String responseLine = null;
						while ((responseLine = br.readLine()) != null) {
							response_data.append(responseLine.trim());
						}
						apiresponse = response_data.toString();

					}

					Object obj1 = new JSONParser().parse(apiresponse);
					JSONObject jo = (JSONObject) obj1;

					Object msg = jo.get("msg");
					String status1 = "";
					String error = "";

					if (msg instanceof JSONObject) {
						// When `msg` is a JSON object
						JSONObject msgObject = (JSONObject) msg;
						status1 = msgObject.get("status").toString(); // Convert to String if needed
						error = msgObject.get("error") != null ? msgObject.get("error").toString() : "No error";

						System.out.println("Transaction Status: " + status1);
						System.out.println("Error Message: " + error);
					} else if (msg instanceof String) {
						status1 = msg.toString();
						error = status1; // Assign `msg` as the error message in this case
						System.out.println("Transaction Status: " + status1);
						System.out.println("Message: " + error);
					} else {
						System.out.println("Unexpected `msg` format: " + msg);
					}
					String extra = "Payment via Refresh Option";
					String res_msg = "Refresh option via  Success";
					int count = 0;
					if (type == 3) {
						subscriberonlinepaymentlogRepository.updatetransaction(transactionid, subobj.getSubid(),
								status1, res_msg, "Transaction Success");
					} else {
						onlinepaymentlogRepository.updatetransaction(transactionid, opobj.getUserId(), status1, res_msg,
								status1, error, extra);

					}
//                     log_update(status1, error, res_msg, transactionid, opobj.getUserId()); for testing purpose hide
					if (status1.equals("success")) {

						if (type == 2) {
							count = retailerrechargelogRepository.checkExistingTransaction(opobj.getUserId(),
									transactionid, opobj.getAmount().abs(), "%" + transactionid + "%");

						} else if (type == 1) {
							count = rechargelogRepository.checkExistingTransaction(opobj.getUserId(), transactionid,
									opobj.getAmount().abs(), "%" + transactionid + "%");

						} else if (type == 3) {
							count = subscriberrechargelogRepository.checkExistingTransaction(opobj.getUserId(),
									opobj.getAmount().abs(), "%" + transactionid + "%");
							int chek_wallet_already_recharged = subscriberrechargelogRepository
									.countbytransactionid(transactionid);
							status1 = chek_wallet_already_recharged > 0
									? "Already amount credited your wallet for this transaction"
									: status1;
						}
						boolean checkresult = true;
						if (count == 1) {
							checkresult = false;
						}
						if ((!opobj.getStatus().equals("success")) && checkresult) {
							if (type == 2) {
								responce = recharge_log_Sublco(opobj.getUserId(), opobj.getAmount().doubleValue(),
										transactionid, "Online payment refresh", operatorid);
							} else if (type == 1) {
								responce = recharge(opobj.getUserId(), transactionid,
										"Easebuzz Online payment refresh");
							} else if (type == 3) {
								responce = recharge_subscriber(opobj.getUserId(), transactionid,
										"Onlinepayment refersh-Subscriber", subobj);
							}
						}
						responce = status1;
					} else {
						System.out.println("url call failture modify ============");
						responce = status1;
					}

				}

			} catch (Exception e) {
				System.out.println("refresh online recharge  :" + e.getMessage());
			}
		} catch (Exception e) {
			System.out.println("operator refresh " + e.getMessage());
		}
		return responce;
	}

	public String call_request_easebuzz_User(String transactionid, String useragent) {
		String responce = "Failed";
		try {

			OnlinePaymentLog opobj = new OnlinePaymentLog();
			SubscriberOnlinePaymentLog subobj = new SubscriberOnlinePaymentLog();
			PaymentGatewayMaster payobj = new PaymentGatewayMaster();
			Operator op = new Operator();
			SubscriberMst sm = new SubscriberMst();

			int operatorid = 0;
			RetailerMaster retdata = retailermasterRepository.getByRetailerId(opobj.getUserId());
			operatorid = retdata.getOperatorId();
			payobj = paymentgatewayRepository.activePayment(operatorid);
			op = operatorRepository.findByOperatorids(operatorid);
			opobj = onlinepaymentlogRepository.getbytxnid(transactionid);

			subobj = subscriberonlinepaymentlogRepository.getbytxnid(transactionid);
			sm = subscribermstRepository.getSubById(subobj.getSubid());

			if (useragent.equals("10")) {
				payobj = paymentgatewayRepository.activePayment("EASEBUZZ_SPLIT");
				String mobileno = subscriberonlinepaymentlogRepository.getMobileNo(transactionid);
			} else {
				payobj = paymentgatewayRepository.activePayment(subobj.getOperatorid());
			}

			String s1 = "";
			s1 = payobj.getApikey().trim() + "|" + transactionid.trim() + "|" + subobj.getAmount().doubleValue() + "|"
					+ sm.getEmail().trim() + "|" + subobj.getContact().trim() + "|" + payobj.getIv().trim();

			String hash = encryptThisString(s1);

			HashMap<String, String> m = new HashMap<>();
			m.put("key", payobj.getApikey());
			m.put("txnid", transactionid);
			m.put("amount", String.valueOf(subobj.getAmount()));
			if (useragent.equals("10")) {
				m.put("email", "nomail@gmail.com");
			} else {
				m.put("email", sm.getEmail());
			}

			m.put("phone", subobj.getContact());
			m.put("hash", hash);

			String url_param = getDataString(m);

			try {

				if (opobj.getStatus().equals("success")) {
					System.out.println("no change success =============");
					responce = "No Changes";

				} else {
					byte[] postData = url_param.getBytes(StandardCharsets.UTF_8);
					int postDataLength = postData.length;
//                     String request_url = "https://testdashboard.easebuzz.in/transaction/v1/retrieve";  // for test
					String request_url = " https://dashboard.easebuzz.in/transaction/v1/retrieve "; // for live
					URL url = new URL(request_url);
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setInstanceFollowRedirects(false);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
					conn.setRequestProperty("charset", "utf-8");
					conn.setRequestProperty("Content-Length", Integer.toString(postDataLength));
					conn.setUseCaches(false);
					try (DataOutputStream wr = new DataOutputStream(conn.getOutputStream())) {
						wr.write(postData);
					}

					String apiresponse = "";
					try (BufferedReader br = new BufferedReader(
							new InputStreamReader(conn.getInputStream(), "utf-8"))) {
						StringBuilder response_data = new StringBuilder();
						String responseLine = null;
						while ((responseLine = br.readLine()) != null) {
							response_data.append(responseLine.trim());
						}
						apiresponse = response_data.toString();

					}

					Object obj1 = new org.json.simple.parser.JSONParser().parse(apiresponse);
					JSONObject jo = (JSONObject) obj1;

					Object msg = jo.get("msg");
					String status1 = "";
					String error = "";

					if (msg instanceof org.json.simple.JSONObject) {
						// When `msg` is a JSON object
						JSONObject msgObject = (JSONObject) msg;
						status1 = msgObject.get("status").toString(); // Convert to String if needed
						error = msgObject.get("error") != null ? msgObject.get("error").toString() : "No error";

						System.out.println("Transaction Status: " + status1);
						System.out.println("Error Message: " + error);
					} else if (msg instanceof String) {
						status1 = msg.toString();
						error = status1; // Assign `msg` as the error message in this case
						System.out.println("Transaction Status: " + status1);
						System.out.println("Message: " + error);
					} else {
						System.out.println("Unexpected `msg` format: " + msg);
					}
					String extra = "Payment via Refresh Option";
					String res_msg = "Refresh option via  Success";
					int count = 0;
					if (useragent.equals("10")) {
						subscriberonlinepaymentlogRepository.updatetransaction(transactionid, subobj.getSubid(),
								status1, res_msg, extra);
					} else {
						subscriberonlinepaymentlogRepository.updatetransaction(transactionid, subobj.getSubid(),
								status1, res_msg, extra);

					}
//                     log_update(status1, error, res_msg, transactionid, opobj.getUserId()); for testing purpose hide
					if (status1.equals("success")) {

						if (!useragent.equals("10")) {
							subscriberonlinepaymentlogRepository.updatetransaction(transactionid, subobj.getSubid(),
									status1, res_msg, "Transaction Success");
						}
						count = subscriberrechargelogRepository.checkExistingTransaction(opobj.getUserId(),
								opobj.getAmount().abs(), "%" + transactionid + "%");
						int chek_wallet_already_recharged = subscriberrechargelogRepository
								.countbytransactionid(transactionid);
						status1 = chek_wallet_already_recharged > 0
								? "Already amount credited your wallet for this transaction"
								: status1;

						boolean checkresult = true;
						if (count == 1) {
							checkresult = false;
						}
						if ((!opobj.getStatus().equals("success")) && checkresult) {
							if (useragent.equals("10")) {
								responce = recharge_subscriberQR(opobj.getUserId(), transactionid,
										"Onlinepayment refersh-User", subobj);
							} else
								responce = recharge_subscriber(opobj.getUserId(), transactionid,
										"Onlinepayment refersh-Subscriber", subobj);
						}
						responce = status1;
					} else {
						System.out.println("url call failture modify ============");
						responce = status1;
					}

				}

			} catch (Exception e) {
				System.out.println("refresh online recharge  :" + e.getMessage());
			}
		} catch (Exception e) {
			System.out.println("operator refresh " + e.getMessage());
		}
		return responce;
	}

	public static String encryptThisString(String input) {
		try {

			MessageDigest md = MessageDigest.getInstance("SHA-512");
			byte[] hashBytes = md.digest(input.getBytes());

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

//	    
	public String log_update(String responsecode, String response_msg, String resp_all_msg, String transactionid,
			int operator_id) {
		String result = "failed";
		try {
			OnlinePaymentLog obj = onlinepaymentlogRepository.getbytxnid(transactionid);
			if (responsecode.equals(obj.getStatus())) {
				result = "No Changed in Status";
			} else {
				int count = rechargelogRepository.checkExistingTransaction(operator_id, transactionid,
						obj.getAmount().abs(), "%" + transactionid + "%");
				boolean checkresult = true;
				if (count == 1) {
					checkresult = false;
				}
				onlinepaymentlogRepository.updatetransaction(transactionid, operator_id, responsecode, response_msg,
						resp_all_msg, "", "Using refresh option");
				if (Integer.valueOf(responsecode) == 0 && checkresult) {
					result = recharge(operator_id, transactionid, "Onlinepayment refresh");
				}
			}
		} catch (Exception e) {
			System.out.println("recharge :" + e.getMessage());
		}
		return result;
	}

	public String recharge(int lco_id, String transac_id, String remarks) {
		String result = "failed";
		try {

			int month = Dateformat.getduemonth();
			int year = Dateformat.getdueyear();

			long bill_no = commonclass.getmaxbillno(year, month);
			double cur_bal;
			RechargeLog content = new RechargeLog();
			double op_bal = operatorRepository.getOperatorBalance(lco_id);
			content.setTransactionGroupType(1);
			content.setTransactionType(1);
			double amount = onlinepaymentlogRepository.getbytxnid(transac_id).getAmount().doubleValue();
			cur_bal = op_bal + amount;
			content.setLcoAmount(amount);
			content.setOperatorId(lco_id);
			content.setReferenceId(String.valueOf(content.getOperatorId()));
			content.setOldBalance(op_bal);
			content.setCurrentBalance(cur_bal);
			content.setBillNo((bill_no + 1));
			content.setTransactionRemarks1("lco portal :: txnid:" + transac_id);
			content.setTransactionRemarks2(remarks);
			content.setExtra3("1");
			content.setTransactionId(transac_id);
			if (rechargelogRepository.save(content) != null) {
				operatorRepository.creditBalance(lco_id, amount);
				result = "Success";

			}
		} catch (Exception e) {
			System.out.println("recharge () method  bug:" + e.getMessage());
		}
		return result;
	}

	public String recharge_log_Sublco(int retailer_id, double amount, String txnid, String remarks, int opid) {
		String responce = "failed";
		try {
			boolean result = false;
			RetailerRechargeLog srl = new RetailerRechargeLog();
			srl.setTransactiongrouptype(1);
			srl.setRetailerid(retailer_id);

			srl.setTransactiontype(1);
			srl.setLcoamount(amount);
			srl.setLcoid(opid);
			double ret_oldbalance = retailermasterRepository.getByRetailerId(retailer_id).getBalance().doubleValue();

			double cur_bal = ret_oldbalance + amount;
			srl.setOldBalance(ret_oldbalance);
			srl.setNewbalance(cur_bal);
			srl.setTransactionremark("Sublco portal :: txnid: " + txnid);
			srl.setRemarks(remarks);
			srl.setTransactionid(txnid);
			srl.setCustomeramt(amount);

			if (retailerrechargelogRepository.save(srl) != null) {
				int retbalance = retailermasterRepository.CreditBalance(retailer_id, amount);
				if (retbalance > 0) {
					result = onlinepaymentlogRepository.updateWalletStatus(txnid, true);
					responce = "Success";

				} else {
					result = onlinepaymentlogRepository.updateWalletStatus(txnid, false);
				}
			} else {
				result = onlinepaymentlogRepository.updateWalletStatus(txnid, false);
			}
		} catch (Exception e) {
			System.out.println("recharge () method  bug:" + e.getMessage());
		} finally {
		}
		System.out.println("Recharge log result:" + responce);
		return responce;
	}

	public String recharge_subscriber(int subid, String transac_id, String remarks, SubscriberOnlinePaymentLog subobj) {
		String result = "failed";
		try {

			SubscriberRechargeLog log = new SubscriberRechargeLog();
			double sub_blnce = subscribermstRepository.getSubById(subid).getBalance();

			double amount = subobj.getAmount().doubleValue();
			log.setOldBalance(sub_blnce);
			double cur_balance = sub_blnce + amount;
			log.setNewBalance(cur_balance);
			log.setCustomerAmt(amount);
			log.setExtra2(remarks);
			log.setExtra1(transac_id);
			log.setRemarks("Createdit to mso bank");
			log.setIsActive(true);
			log.setLcoId(subobj.getOperatorid());
			log.setSubId(subid);
			if (subscriberrechargelogRepository.save(log) != null) {
				subscribermstRepository.creditBalance(amount, subid);
				result = "Success";
			}
		} catch (Exception e) {
			System.out.println("recharge () method  bug:" + e.getMessage());
		}
		return result;
	}

	public String recharge_subscriberQR(int subid, String transac_id, String remarks,
			SubscriberOnlinePaymentLog subobj) {
		String result = "failed";
		try {

			SubscriberRechargeLog srl = new SubscriberRechargeLog();
			double sub_blnce = subscribermstRepository.getSubById(subid).getBalance();

			double amount = subobj.getAmount().doubleValue();
			double cur_balance = sub_blnce + amount;

			srl.setSubId(subobj.getSubid());
			srl.setCustomerAmt(amount);
			srl.setTransactionGroupType(1);
			srl.setRemarks(remarks);
			srl.setExtra1(transac_id);
			srl.setLcoId(subobj.getOperatorid());
			srl.setOldBalance(0);
			srl.setNewBalance(0);
			srl.setLcoCommission(subobj.getLcocommission().doubleValue());
			srl.setMsoCommission(subobj.getMsocommission().doubleValue());
			srl.setExtra2(String.valueOf(subid)); // user id
			srl.setSmartcard(subobj.getSmartcard());
			srl.setProductName(subobj.getExtra1());
			srl.setCasResponse("Payment Success");
			int days = packageplanRepository.getPackagePlan(Integer.parseInt(subobj.getCasresponse())).getDays();
			srl.setDays(days);
			srl.setStatus(10);

			int txncount = subscriberrechargelogRepository.countbytransactionid(transac_id);
			if (txncount == 0) {
				subscriberrechargelogRepository.save(srl);
				result = "Success";
			}

		} catch (Exception e) {
			System.out.println("recharge () method  bug:" + e.getMessage());
		}
		return result;
	}

	public static String getDataString(HashMap<String, String> params) throws UnsupportedEncodingException {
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

}
