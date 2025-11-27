package com.ridsys.rsms.comm;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.razorpay.Payment;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.ridsys.rsms.DTO.SubscriberDTO;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.OnlinePaymentLog;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PaymentGatewayMaster;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.RetailerRechargeLog;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.SubscriberOnlinePaymentLog;
import com.ridsys.rsms.models.SubscriberRechargeLog;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.MsoMasterRepository;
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
import com.ridsys.rsms.repository.userlogRepository;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

import io.jsonwebtoken.io.IOException;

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

	@Autowired
	private MsoMasterRepository msomasterRepository;

	@Autowired
	private ProductTypeService pt;
	@Autowired
	private IsactiveService is;

	@Autowired
	private CASAPI casapi;

	@Autowired
	private userlogRepository userLogRepository;

	public String call_refresh_easebuzz(String transaction_id, int type, HttpServletRequest request,Long userid,String username) {
		String responce = "";
		try {
			if (type == 3) {//subscriber
				String useragent = subscriberonlinepaymentlogRepository.getUseragentBytransactionId(transaction_id);
				if (useragent.equals("10")) {
					responce = call_request_easebuzz_User(transaction_id, useragent, request,userid,username);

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

	public String call_request_easebuzz_User(String transactionid, String useragent, HttpServletRequest request,Long userid,String username) {
		String responce = "Failed";
		try {

			OnlinePaymentLog opobj = new OnlinePaymentLog();
			SubscriberOnlinePaymentLog subobj = new SubscriberOnlinePaymentLog();
			PaymentGatewayMaster payobj = new PaymentGatewayMaster();
			Operator op = new Operator();
			SubscriberMst sm = new SubscriberMst();

			int operatorid = 0;
//			RetailerMaster retdata = retailermasterRepository.getByRetailerId(opobj.getUserId());
//			operatorid = retdata.getOperatorId();
//			payobj = paymentgatewayRepository.activePayment(operatorid);
//			op = operatorRepository.findByOperatorids(operatorid);
//			opobj = onlinepaymentlogRepository.getbytxnid(transactionid);

			subobj = subscriberonlinepaymentlogRepository.getbytxnid(transactionid);
			sm = subscribermstRepository.getSubById(subobj.getSubid());

			MsoMaster master = msomasterRepository.getMsoMasterDetails();
			String msoLable = master.getLabelmso();
//			String mobileno = subscriberonlinepaymentlogRepository.getMobileNo(transactionid);
			int user_id = Integer.parseInt(subscriberonlinepaymentlogRepository.getUserid(transactionid));
			if (msoLable == null) {

				payobj = paymentgatewayRepository.activePayment(subobj.getOperatorid());

			} else {
				payobj = paymentgatewayRepository.activePayment("EASEBUZZ_SPLIT");

			}
			opobj.setStatus(subobj.getStatus());
			

			String s1 = "";
			s1 = payobj.getApikey().trim() + "|" + transactionid.trim() + "|" + subobj.getAmount().doubleValue()
					+ "|nomail@gmail.com|" + sm.getMobileno().trim() + "|" + payobj.getIv().trim();
			System.out.println("s1 data  ----------------------" + s1);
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
					System.out.println("api responce --" + apiresponse);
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
					String res_msg = "";
					if (status1.equals("success")) {
						res_msg = "Refresh option via  Success";
					} else {
						res_msg = "Refresh option via Failure";
					}

					int count = 0;
					if (useragent.equals("10")) {
						subscriberonlinepaymentlogRepository.updatetransactionDetails(transactionid, subobj.getSubid(),status1,
								 res_msg, extra);
					} else {
						subscriberonlinepaymentlogRepository.updatetransaction(transactionid, subobj.getSubid(),
								status1, res_msg, extra);

					}
//                     log_update(status1, error, res_msg, transactionid, opobj.getUserId()); for testing purpose hide
					if (status1.equals("success")) {

						if (!useragent.equals("10")) {
							subscriberonlinepaymentlogRepository.updatetransactionUser(transactionid, res_msg, user_id,
									"Transaction Success", status1);
						}
						count = subscriberrechargelogRepository.checkExistingTransaction(subobj.getSubid(),
								subobj.getAmount().abs(), "%" + transactionid + "%");
						int chek_wallet_already_recharged = subscriberrechargelogRepository
								.countbytransactionid(transactionid);
						status1 = chek_wallet_already_recharged > 0
								? "Already amount credited your wallet for this transaction"
								: status1;

						boolean checkresult = true;
						if (count == 1) {
							checkresult = false;
						}
						if ((!opobj.getStatus().equals("success")) && checkresult
								&& chek_wallet_already_recharged == 0) {
							if (useragent.equals("10")) {
								responce = recharge_subscriberQR(user_id, transactionid, "Onlinepayment refersh-User",
										subobj);
								String package_list = "";
								smartcardRecharge smart_info = commonclass.getSmartcardInfo(subobj.getSmartcard(),
										pt.userAgent10);

								int base = smart_info.getNewBase();
								if (base == 0) {

									package_list = commonclass.GetCardoldChannellist(subobj.getSmartcard());
								} else {
									package_list = commonclass.GetCardCurrentChannellist(subobj.getSmartcard(), 10);
								}

								String[] pac = package_list.split(",");
								List<Integer> plist = new ArrayList<>();
								String newproductList = ""; // make comma separated string
								for (String s : pac) {
									newproductList += s + ",";
									plist.add(Integer.parseInt(s));

								}

								package_list = package_list.endsWith(",")
										? package_list.substring(0, package_list.length() - 1)
										: package_list;
								newproductList = newproductList.endsWith(",")
										? newproductList.substring(0, newproductList.length() - 1)
										: newproductList;
								AmountCalculationByPlan acplan = commonclass.getAmountCalculationByPlan(1, package_list,
										subobj.getCasresponse(), 1, "", subobj.getSmartcard());
								double amount = acplan.getAmount();
								String comment = is.comment;
								if (commonclass.checkSmartcardExpiryStatus(subobj.getSmartcard())) {

									responce = casapi.NotExpiryManagagePackageUpdation(subobj.getSmartcard(), plist,
											amount, 10, "USER APP", 0, 10, true, request.getRemoteAddr(),
											acplan.getDayperview(), acplan.getViewabledays(), user_id, 1,
											subobj.getCasresponse(), comment, amount, amount, 1,userid,username);// true means
									// customepayment
									// true 1 for fully paid

								} else {

									responce = casapi.ExpiryManagePackageUpdation(subobj.getSmartcard(), plist, amount,
											10, "USER APP", 0, true, 11, request.getRemoteAddr(),
											acplan.getViewabledays(), acplan.getDayperview(), user_id, 1,
											subobj.getCasresponse(), comment, amount, amount, 1,userid,username); // true means
									// customepayment
									// true,1 for fully paid

								}
							} else
								responce = recharge_subscriber(subobj.getSubid(), transactionid,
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

	public String call_request_easebuzz(String transactionid, int type) {
		String responce = "Failed";
		try {

			OnlinePaymentLog opobj = new OnlinePaymentLog();
			SubscriberOnlinePaymentLog subobj = new SubscriberOnlinePaymentLog();
			PaymentGatewayMaster payobj = new PaymentGatewayMaster();
			Operator op = new Operator();
			SubscriberMst sm = new SubscriberMst();
			System.out.println("type here   " + type);
			int operatorid = 0;
			if (type == 2) {//sublco
				opobj = onlinepaymentlogRepository.getbyTrnOrOrderid(transactionid);
				RetailerMaster retdata = retailermasterRepository.getByRetailerId(opobj.getUserId());
				operatorid = retdata.getOperatorId();
				payobj = paymentgatewayRepository.activePayment(operatorid);
				op = operatorRepository.getOperatorByOperatorId(operatorid);

			} else if (type == 1) {//lco
				opobj = onlinepaymentlogRepository.getbyTrnOrOrderid(transactionid);
				payobj = paymentgatewayRepository.activePayment(opobj.getUserId());
				op = operatorRepository.getOperatorByOperatorId(opobj.getUserId());

			} else if (type == 3) {//subscriber
				String useragent = subscriberonlinepaymentlogRepository.getUseragentBytransactionId(transactionid);
				System.out.println("user agent --" + useragent);
				if (useragent.equals("10")) {
					System.out.println("user agent 10--" + useragent);

					payobj = paymentgatewayRepository.activePayment("EASEBUZZ_SPLIT");

				} else {
					System.out.println("user agent not 10--" + useragent);

					subobj = subscriberonlinepaymentlogRepository.getbytxnid(transactionid);
					payobj = paymentgatewayRepository.activePayment(subobj.getOperatorid());
					sm = subscribermstRepository.getSubById(subobj.getSubid());
				}

			}
			String s1 = "";

			if (type == 3) {
				s1 = payobj.getApikey().trim() + "|" + transactionid.trim() + "|" + subobj.getAmount().doubleValue()
						+ "|" + sm.getEmail().trim() + "|" + subobj.getContact().trim() + "|" + payobj.getIv().trim();

			} else {
				s1 = payobj.getApikey().trim() + "|" + transactionid.trim() + "|" + opobj.getAmount().doubleValue()
						+ "|" + op.getMail().trim() + "|" + opobj.getContact().trim() + "|" + payobj.getIv().trim();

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
				if (type == 3) {
					opobj.setStatus(subobj.getStatus());
				}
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
					String res_msg = "";
					if (status1.equals("success")) {
						res_msg = "Refresh option via  Success";
					} else {
						res_msg = "Refresh option via Failure";
					}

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
							count = subscriberrechargelogRepository.checkExistingTransaction(subobj.getSubid(),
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
								responce = recharge_subscriber(subobj.getSubid(), transactionid,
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
			content.setTransactionDate(Dateformat.getCurrentDatetime());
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
			srl.setLogdate(Dateformat.getcurrentdatetime());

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
			log.setLogDate(Dateformat.getCurrentDatetime());
			if (subscriberrechargelogRepository.save(log) != null) {
				subscribermstRepository.creditBalance(amount, subid);
				result = "Success";
			}
		} catch (Exception e) {
			System.out.println("recharge () method  bug:" + e.getMessage());
		}
		return result;
	}

	public String recharge_subscriberQR(int userid, String transac_id, String remarks,
			SubscriberOnlinePaymentLog subobj) {
		String result = "failed";
		try {

			SubscriberRechargeLog srl = new SubscriberRechargeLog();
//			double sub_blnce = subscribermstRepository.getSubById(subid).getBalance();

			double amount = subobj.getAmount().doubleValue();
//			double cur_balance = sub_blnce + amount;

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
			srl.setExtra2(String.valueOf(userid)); // user id
			srl.setSmartcard(subobj.getSmartcard());
			srl.setProductName(subobj.getExtra1());
			srl.setCasResponse("Payment Success");
			srl.setLogDate(Dateformat.getCurrentDatetime());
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

	public String call_razorpay(String transaction_id, int op_id, int retailer_id) {
		String result = "something went wrong please try again";
		try {
			PaymentGatewayMaster payobj = new PaymentGatewayMaster();
			OnlinePaymentLog obj = new OnlinePaymentLog();
			payobj = paymentgatewayRepository.activePayment(op_id);
			RazorpayClient razorpay = new RazorpayClient(payobj.getIv(), payobj.getApikey());// ("<YOUR_KEY_ID>",
																								// "<YOUR_KEY_SECRET>");
			obj = onlinepaymentlogRepository.getbytxnid(transaction_id);
			try {
				org.json.JSONObject captureRequest = new org.json.JSONObject();
				captureRequest.put("amount", obj.getAmount());
				captureRequest.put("currency", payobj.getCurrencycode());
				System.out.println("Payment Id:" + obj.getExtra2());
				Payment payment = razorpay.payments.capture(obj.getExtra2(), captureRequest);

				System.out.println("Result 1:" + payment.get("status"));
				System.out.println("Result 2 ;" + payment.toString());

			} catch (RazorpayException e) {
				System.out.println("RazorpayException:" + e.getMessage());
			}
		} catch (Exception e) {
			System.out.println(" call_razorpay E:" + e.getMessage());
		}
		return result;
	}

	public String call_request_aggreepay(String transaction_id, int op_id, int type) {
		String result = "failed";
		try {
			HttpClient httpclient = getNewHttpClient();
			PaymentGatewayMaster payobj = new PaymentGatewayMaster();
			OnlinePaymentLog obj = new OnlinePaymentLog();
			payobj = paymentgatewayRepository.activePayment(op_id);
			obj = onlinepaymentlogRepository.getbytxnid(transaction_id);
			HttpPost httppost = new HttpPost(payobj.getPaymentstatus());
			String origresponseText = "";
			try {
				List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();

				String salt = payobj.getIv();// "e0f315cbbff49b1510099db8ac9e0329b1c07c51";
				String hash_data = salt;
				String[] hash_columns = { "api_key", "order_id" };
				String[] hash_columns_data = { payobj.getApikey().trim(), transaction_id };
				for (int i = 0; i < hash_columns.length; i++) {
					if (hash_columns_data[i].length() > 0) {
						hash_data += '|' + hash_columns_data[i];
					}

				}
				String hash = "";
				try {
					hash = getHashCodeFromString(hash_data);
				} catch (NoSuchAlgorithmException e) {
					System.out.println("bye code change:" + e.getMessage());
				}
				nameValuePairs.add(new BasicNameValuePair("hash", hash));
				nameValuePairs.add(new BasicNameValuePair("api_key", payobj.getApikey()));
				nameValuePairs.add(new BasicNameValuePair("order_id", transaction_id));
				httppost.setEntity(new UrlEncodedFormEntity(nameValuePairs));
				httppost.setEntity(new UrlEncodedFormEntity(nameValuePairs));
				HttpResponse response = httpclient.execute(httppost);
				origresponseText = readContent(response);
				origresponseText = origresponseText.replace(",", "&");

				String[] Str1 = origresponseText.split("&");
				String response_code = "";
				String response_message = "";

				for (int i = 0; i < Str1.length; i++) {
					System.out.println("\n" + Str1[i]);

					String st2 = Str1[i];
					String[] St3 = st2.split(":");
					for (int j = 0; j < St3.length; j++) {
						if ((St3[j].contains("response_code") || St3[j].contains("code"))
								&& !St3[j].contains("bcank_code")) {

							response_code = St3[++j];
						} else if (St3[j].contains("response_message") || St3[j].contains("message")) {
							response_message = St3[++j];
						}

					}
				}
				onlinepaymentlogRepository.updatetransaction(transaction_id, obj.getUserId(), response_code,
						response_message, origresponseText, "", "Using refresh option");
				int count = 0;
				if (response_code.equals("success")) {

					if (type == 2) {// sublco
						count = retailerrechargelogRepository.checkExistingTransaction(obj.getUserId(), transaction_id,
								obj.getAmount().abs(), "%" + transaction_id + "%");

					} else if (type == 1) {// lco
						count = rechargelogRepository.checkExistingTransaction(obj.getUserId(), transaction_id,
								obj.getAmount().abs(), "%" + transaction_id + "%");

					}
					boolean checkresult = true;
					if (count == 1) {
						checkresult = false;
					}
					if ((!obj.getStatus().equals("success")) && checkresult) {
						if (type == 2) {
							result = recharge_log_Sublco(obj.getUserId(), obj.getAmount().doubleValue(), transaction_id,
									"Online payment refresh", op_id);
						} else if (type == 1) {
							result = recharge(obj.getUserId(), transaction_id, "Easebuzz Online payment refresh");
						}
					}
					result = response_code;
				} else {
					System.out.println("url call failture modify ============");
					result = response_code;
				}

			} catch (IOException e) {
				System.out.println("exception pay123:" + e.getMessage());
			}
		} catch (Exception e) {

			System.out.println("exception pay678:" + e.getMessage());
		}
		return result;
	}

	public HttpClient getNewHttpClient() {
		try {
			KeyStore trustStore = KeyStore.getInstance(KeyStore.getDefaultType());
			trustStore.load(null, null);

			org.apache.http.conn.ssl.SSLSocketFactory sf = new org.apache.http.conn.ssl.SSLSocketFactory(trustStore);
			sf.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);

			HttpParams params = new BasicHttpParams();
			HttpProtocolParams.setVersion(params, HttpVersion.HTTP_1_1);
			SchemeRegistry registry = new SchemeRegistry();
			registry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
			registry.register(new Scheme("https", sf, 443));

			ClientConnectionManager ccm = new ThreadSafeClientConnManager(params, registry);

			return new DefaultHttpClient(ccm, params);
		} catch (Exception e) {
			return new DefaultHttpClient();
		}
	}

	private static String getHashCodeFromString(String str)
			throws NoSuchAlgorithmException, UnsupportedEncodingException {

		MessageDigest md = MessageDigest.getInstance("SHA-512");
		md.update(str.getBytes("UTF-8"));
		byte byteData[] = md.digest();

		// convert the byte to hex format method 1
		StringBuffer hashCodeBuffer = new StringBuffer();
		for (int i = 0; i < byteData.length; i++) {
			hashCodeBuffer.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16).substring(1));
		}
		return hashCodeBuffer.toString().toUpperCase();
	}

	static String readContent(HttpResponse response) throws UnsupportedOperationException, java.io.IOException {
		String text = "";
		InputStream in = null;

		try {
			in = response.getEntity().getContent();
			BufferedReader reader = new BufferedReader(new InputStreamReader(in));
			StringBuilder sb = new StringBuilder();
			String line = null;
			while ((line = reader.readLine()) != null) {
				sb.append(line + "\n");
			}
			text = sb.toString();
		} catch (IllegalStateException e) {
			e.printStackTrace();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {

				in.close();
			} catch (Exception ex) {
			}
		}

		return text;
	}
//

	public String callaggreepay(String transaction_id, int opid, int retailer_id) {
		String result = "";
		try {
//            payment_gateway_master payobj = new payment_gateway_masterDB().activepayment();
			PaymentGatewayMaster payobj = paymentgatewayRepository.activePayment(opid);

			HttpPost httppost = new HttpPost(payobj.getPaymentstatus());
			String origresponseText = "";
			List<NameValuePair> nameValuePairs = new ArrayList<>();

			String salt = payobj.getIv();// "e0f315cbbff49b1510099db8ac9e0329b1c07c51";
			String hash_data = salt;
			String[] hash_columns = { "api_key", "order_id" };
			String[] hash_columns_data = { payobj.getApikey().trim(), transaction_id };

			for (int i = 0; i < hash_columns.length; i++) {
				if (hash_columns_data[i].length() > 0) {
					hash_data += '|' + hash_columns_data[i];
//                            System.out.println(i + " " + hash_columns_data[i]);
				}

			}
			String hash = "";
			try {
				hash = getHashCodeFromString(hash_data);
			} catch (NoSuchAlgorithmException e) {
				// TODO Auto-generated catch block
//                    System.out.println("bye code change:" + e.getMessage());
			}

			nameValuePairs.add(new BasicNameValuePair("hash", hash));
			nameValuePairs.add(new BasicNameValuePair("api_key", payobj.getApikey()));
			nameValuePairs.add(new BasicNameValuePair("order_id", transaction_id));
			httppost.setEntity(new UrlEncodedFormEntity(nameValuePairs));
			HttpClient httpclient = getNewHttpClient();
			HttpResponse response1 = httpclient.execute(httppost);
			origresponseText = readContent(response1);
			System.out.println("RESPONSE:" + origresponseText);
			origresponseText = origresponseText.replace(",", "&");

			String[] Str1 = origresponseText.split("&");
			String response_code = "";
			String response_message = "";

			for (int i = 0; i < Str1.length; i++) {
				System.out.println("\n" + Str1[i]);

				String st2 = Str1[i];
				String[] St3 = st2.split(":");
				for (int j = 0; j < St3.length; j++) {
					if ((St3[j].contains("response_code") || St3[j].contains("code"))
							&& !St3[j].contains("bcank_code")) {

						response_code = St3[++j];
					} else if (St3[j].contains("response_message") || St3[j].contains("message")) {
						response_message = St3[++j];
					}

				}
			}

			System.out.println("resposnse code:" + response_code + "response message=" + response_message + "");
			result = log_update(response_code, response_message, origresponseText, transaction_id, opid, retailer_id);
			System.out.println("Response: " + result);
		} catch (Exception e) {
			System.out.println("Exception at callaggreepay: " + e.getMessage());
		}
		return result;
	}

	public String log_update(String responsecode, String response_msg, String resp_all_msg, String transaction_id,
			int operator_id, int retailer_id) {
		String response = "something went wrong please try again";
		try {

			OnlinePaymentLog obj = onlinepaymentlogRepository.getbytxnid(transaction_id);

			if (responsecode.equals(obj.getStatus())) {
				response = "No changes in Result";

			} else {

				OnlinePaymentLog onlinelog = onlinepaymentlogRepository
						.getOnlinePaymentLogByTransactionidUserid(transaction_id, String.valueOf(retailer_id));

				onlinelog.setStatus(responsecode);
				onlinelog.setRespMsg(response_msg);
				onlinelog.setResponse(resp_all_msg);
				onlinelog.setErrorMsg("");
				onlinelog.setTEndTime(Dateformat.getcurrentdatetime());
				onlinelog.setRemarks("Using refresh option");

				onlinepaymentlogRepository.save(onlinelog);

				obj = onlinepaymentlogRepository.getbytxnid(transaction_id);

				boolean check_result = rechargelogRepository.checkExistingTransaction(operator_id, transaction_id,
						obj.getAmount(), "%" + transaction_id + "%") > 0;

				if (Integer.valueOf(responsecode) == 0 && !check_result) {
					recharge(operator_id, transaction_id, "Onlinepayment refresh-SUBLCO", retailer_id);
					response = "Your Wallet Credited";
				} else {
					response = response_msg;
				}
			}
		} catch (Exception e) {
			System.out.println("recharge :" + e.getMessage());
		}
		return response;
	}

	public boolean recharge(int lco_id, String transac_id, String remarks, int retailer_id) {
		boolean result = false;
		try {

			double cur_bal;
			RetailerRechargeLog content = new RetailerRechargeLog();

			double ret_oldbalance = retailermasterRepository.getBalance(retailer_id).doubleValue();

			content.setTransactiongrouptype(1);
			content.setRetailerid(retailer_id);

			OnlinePaymentLog onlinelog = onlinepaymentlogRepository.getbytxnid(transac_id);
			double amount = onlinelog.getAmount().doubleValue();

			cur_bal = ret_oldbalance + amount;
			content.setLcoamount(amount);
			content.setLcoid(lco_id);
			content.setOldBalance(ret_oldbalance);
			content.setNewbalance(cur_bal);
			content.setTransactiontype(1);
			content.setTransactionremark("Sublco portal :: txnid:" + transac_id);
			content.setRemarks(remarks);
			content.setTransactionid(transac_id);

			if (retailerrechargelogRepository.save(content) != null) {

				RetailerMaster rl = retailermasterRepository.getRetailerByRetailerid(retailer_id);
				rl.setBalance(BigDecimal.valueOf(amount));
				retailermasterRepository.save(rl);

			}
		} catch (Exception e) {
			System.out.println("recharge () method  bug:" + e.getMessage());
		}
		return result;
	}

	public String call_request_subscriber(String transaction_id, int subid) {
		System.out.println("transaction_id: " + transaction_id + "::subid: " + subid);
		String result = "";
		try {

			PaymentGatewayMaster payobj = paymentgatewayRepository
					.getPaymentGatewayDetailsBytransactionId(transaction_id);

			HttpPost httppost = new HttpPost(payobj.getPaymentstatus());
			String origresponseText = "";
			List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();

			String salt = payobj.getIv();// "e0f315cbbff49b1510099db8ac9e0329b1c07c51";
			String hash_data = salt;
			String[] hash_columns = { "api_key", "order_id" };
			String[] hash_columns_data = { payobj.getApikey().trim(), transaction_id };

			for (int i = 0; i < hash_columns.length; i++) {
				if (hash_columns_data[i].length() > 0) {
					hash_data += '|' + hash_columns_data[i];
					System.out.println(i + " " + hash_columns_data[i]);
				}

			}
			String hash = "";
			System.out.println("hash:" + hash);
			try {
				hash = getHashCodeFromString(hash_data);
				System.out.println("hash:" + hash);

			} catch (NoSuchAlgorithmException e) {

			}

			nameValuePairs.add(new BasicNameValuePair("hash", hash));
			nameValuePairs.add(new BasicNameValuePair("api_key", payobj.getApikey()));
			nameValuePairs.add(new BasicNameValuePair("order_id", transaction_id));
			httppost.setEntity(new UrlEncodedFormEntity(nameValuePairs));
			HttpClient httpclient = getNewHttpClient();
			HttpResponse response1 = httpclient.execute(httppost);
			System.out.println("response1:" + response1);
			origresponseText = readContent(response1);
			System.out.println("RESPONSE:" + origresponseText);
			origresponseText = origresponseText.replace(",", "&");

			String[] Str1 = origresponseText.split("&");
			String response_code = "";
			String response_message = "";

			for (int i = 0; i < Str1.length; i++) {
				System.out.println("\n" + Str1[i]);

				String st2 = Str1[i];
				String[] St3 = st2.split(":");
				for (int j = 0; j < St3.length; j++) {
					if ((St3[j].contains("response_code") || St3[j].contains("code"))
							&& !St3[j].contains("bcank_code")) {

						response_code = St3[++j];

					} else if (St3[j].contains("response_message") || St3[j].contains("message")) {

						response_message = St3[++j];
					}

				}
			}

			System.out.println("resposnse code:" + response_code + "response message=" + response_message + "");
			result = log_update_sub(response_code, response_message, origresponseText, transaction_id, subid);

			System.out.println("Response: " + result);
		} catch (Exception e) {
			System.out.println("Exception at callaggreepay: " + e.getMessage());
		}
		return result;
	}

	public String log_update_sub(String responsecode, String response_msg, String resp_all_msg, String transaction_id,
			int subid) {
		String response = "something went wrong please try again";
		try {

			SubscriberOnlinePaymentLog obj = subscriberonlinepaymentlogRepository.getbytxnid(transaction_id);
			System.out.println("RESPONCE CODE---" + responsecode);
			System.out.println("obj.getStatus() " + obj.getStatus());
			if (responsecode.equals(obj.getStatus())) {
				response = "No changes in Result";
			} else {
				SubscriberOnlinePaymentLog sublog = subscriberonlinepaymentlogRepository
						.getSubscriberOnlinePaymentByTransactionIdSubId(transaction_id, subid);
				sublog.setStatus(responsecode);
				sublog.setRespMsg(response_msg);
				sublog.setResponse(resp_all_msg);
				sublog.setTEndTime(Dateformat.getCurrentDatetime());
				sublog.setRemarks("Using refresh option");

				subscriberonlinepaymentlogRepository.save(sublog);

				obj = subscriberonlinepaymentlogRepository.getbytxnid(transaction_id);

				boolean check_result = subscriberrechargelogRepository.checkExistingTransaction(subid, obj.getAmount(),
						"%" + transaction_id + "%") > 0;

				int chek_wallet_already_recharged = subscriberrechargelogRepository
						.countbytransactionid(transaction_id);

				response_msg = chek_wallet_already_recharged > 0
						? "Already amount credited your wallet for this transaction"
						: response_msg;
				if (Integer.valueOf(responsecode) == 0 && !check_result) {
					recharge1(subid, transaction_id, "Onlinepayment refersh-Subscriber");
					response = "Your Wallet Credited";
				} else {
					response = response_msg;
				}

			}

		} catch (Exception e) {
			System.out.println("recharge :" + e.getMessage());
		}
		return response;
	}

	public boolean recharge1(int subid, String transac_id, String remarks) {
		boolean result = false;
		try {
			System.out.println("recharge start ---------");
			SubscriberRechargeLog log = new SubscriberRechargeLog();
			SubscriberMst sub = subscribermstRepository.getSubscriberById(subid);
			double sub_balance = subscribermstRepository.getSubscriberBalance(subid).doubleValue();

			System.out.println("OLD BALANCE--" + sub_balance);
			SubscriberOnlinePaymentLog sublog = subscriberonlinepaymentlogRepository.getbytxnid(transac_id);
			double amount = sublog.getAmount().doubleValue();

			log.setOldBalance(sub_balance);
			double cur_balance = sub_balance + amount;
			log.setNewBalance(cur_balance);
			log.setCustomerAmt(amount);
			log.setExtra2(remarks);
			log.setExtra1(transac_id);
			log.setRemarks("Createdit to mso bank");
			log.setIsActive(true);
			log.setLcoId(sub.getOperatorid());
			log.setSubId(subid);
			log.setLogDate(Dateformat.getCurrentDatetime());

			if (subscriberrechargelogRepository.save(log) != null) {
				sub.setBalance(cur_balance);
				subscribermstRepository.save(sub);
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in recharge1:" + e.getMessage());
		}
		return result;
	}

	public void call_razorpay(String transaction_id, int op_id) {
		try {

			PaymentGatewayMaster pay_obj = paymentgatewayRepository.activePayment(transaction_id);

			RazorpayClient razorpay = new RazorpayClient(pay_obj.getIv(), pay_obj.getApikey());// ("<YOUR_KEY_ID>",
																								// "<YOUR_KEY_SECRET>");
			OnlinePaymentLog obj = onlinepaymentlogRepository.getbytxnid(transaction_id);

			try {
				org.json.JSONObject captureRequest = new org.json.JSONObject();
				captureRequest.put("amount", obj.getAmount());
				captureRequest.put("currency", pay_obj.getCurrencycode());

				Payment payment = razorpay.payments.capture(obj.getExtra2(), captureRequest);

				System.out.println("Result 1:" + payment.get("status"));
				System.out.println("Result 2 ;" + payment.toString());

			} catch (RazorpayException e) {
				System.out.println("RazorpayException:" + e.getMessage());
			}
		} catch (Exception e) {
			System.out.println("Exception in call_razorpay:" + e.getMessage());
		}
	}

	public String call_razorpayRetailer(String transaction_id, int op_id, int retailer_id) {
		String result = "something went wrong please try again";
		try {

			PaymentGatewayMaster pay_obj = paymentgatewayRepository.activePayment(retailer_id);

			RazorpayClient razorpay = new RazorpayClient(pay_obj.getIv(), pay_obj.getApikey());// ("<YOUR_KEY_ID>",
																								// "<YOUR_KEY_SECRET>");

			OnlinePaymentLog obj = onlinepaymentlogRepository.getbytxnid(transaction_id);

			try {
				org.json.JSONObject captureRequest = new org.json.JSONObject();
				captureRequest.put("amount", obj.getAmount());
				captureRequest.put("currency", pay_obj.getCurrencycode());
				System.out.println("Payment Id:" + obj.getExtra2());
				Payment payment = razorpay.payments.capture(obj.getExtra2(), captureRequest);

				System.out.println("Result 1:" + payment.get("status"));
				System.out.println("Result 2 ;" + payment.toString());

			} catch (RazorpayException e) {
				// Handle Exception
				System.out.println("RazorpayException:" + e.getMessage());
			}
		} catch (Exception e) {
			System.out.println(" call_razorpay E:" + e.getMessage());
		}
		return result;
	}

	public void call_request_aggreepay(String transaction_id, int op_id) {
		try {
			HttpClient httpclient = getNewHttpClient();
			System.out.println("Transaction :" + transaction_id + " LCO id:" + op_id);
			PaymentGatewayMaster payobj = paymentgatewayRepository.activePayment(transaction_id);

			HttpPost httppost = new HttpPost(payobj.getPaymentstatus());
			String origresponseText = "";
			try {
				List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();

				String salt = payobj.getIv();// "e0f315cbbff49b1510099db8ac9e0329b1c07c51";
				String hash_data = salt;
				String[] hash_columns = { "api_key", "order_id" };
				String[] hash_columns_data = { payobj.getApikey().trim(), transaction_id };
				for (int i = 0; i < hash_columns.length; i++) {
					if (hash_columns_data[i].length() > 0) {
						hash_data += '|' + hash_columns_data[i];
					}

				}
				String hash = "";
				try {
					hash = getHashCodeFromString(hash_data);
				} catch (NoSuchAlgorithmException e) {
					System.out.println("bye code change:" + e.getMessage());
				}
				nameValuePairs.add(new BasicNameValuePair("hash", hash));
				nameValuePairs.add(new BasicNameValuePair("api_key", payobj.getApikey()));
				nameValuePairs.add(new BasicNameValuePair("order_id", transaction_id));
				httppost.setEntity(new UrlEncodedFormEntity(nameValuePairs));
				httppost.setEntity(new UrlEncodedFormEntity(nameValuePairs));
				HttpResponse response = httpclient.execute(httppost);
				origresponseText = readContent(response);

				origresponseText = origresponseText.replace(",", "&");

				String[] Str1 = origresponseText.split("&");
				String response_code = "";
				String response_message = "";

				for (int i = 0; i < Str1.length; i++) {
					System.out.println("\n" + Str1[i]);

					String st2 = Str1[i];
					String[] St3 = st2.split(":");
					for (int j = 0; j < St3.length; j++) {
						if ((St3[j].contains("response_code") || St3[j].contains("code"))
								&& !St3[j].contains("bcank_code")) {

							response_code = St3[++j];

						} else if (St3[j].contains("response_message") || St3[j].contains("message")) {

							response_message = St3[++j];
						}

					}
				}
				log_update(response_code, response_message, origresponseText, transaction_id, op_id);

			} catch (IOException e) {
				System.out.println("exception pay123:" + e.getMessage());
			}
		} catch (Exception e) {

			System.out.println("exception pay678:" + e.getMessage());
		}
	}

}