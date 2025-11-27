package com.ridsys.rsms.RCAS;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.Node;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.repository.ComboPacakgeUpdateHistoryRepository;
import com.ridsys.rsms.repository.ComboPackagesRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.service.ProductTypeService;

import net.bytebuddy.dynamic.scaffold.MethodGraph.NodeList;
@Component
public class SafeViewAPI {

	@Autowired
	private CommonClass c;
	@Autowired
	private PackageMasterRepository packmasterRepository;
	@Autowired
	private ProductTypeService pt;

	@Autowired
	private ComboPackagesRepository combopackRepository;

	@Autowired
	private differentcastype dc;

	public String Deactivation(String smcid, List<Integer> pack_info, int castype, int operationtype) { // operationtype
																										// 0 actve , 2
																										// deactivation
		String responce = "";

		try {
			List<Integer> idlist = new ArrayList<>();
			int productsize = 25;
			Integer[][] product = null;
			for (Integer pack : pack_info) {

				System.out.println("pack info --" + pack);

				PackageMaster pc = packmasterRepository.getByPackageId(pack);
				int bundlepackage = Integer
						.parseInt(packmasterRepository.getBundlePackageByCasproductId(pc.getCasproductid()));

				if (pc.getType() == 1 && bundlepackage == 1) {
					int packageid = packmasterRepository.getPackageidByCasproductidAndType(pc.getCasproductid(),
							pt.basetype);

					String referenceIds = combopackRepository.getCombopackList(packageid);

					String[] refIdArray = referenceIds.split(",");

					for (String refId : refIdArray) {
						refId = refId.trim(); // Remove unnecessary spaces
						System.out.println("Processing reference ID: " + refId);

						try {
							int referenceId = Integer.parseInt(refId); // Convert to integer
							System.out.println("reference id here --" + referenceId);
							int casproduct_id = packmasterRepository.getCasproductidByPackidTypeCastype(referenceId,
									pt.addontype, dc.safeview);

							System.out.println("casproduct id --" + casproduct_id);
							if (casproduct_id > 0) {
								idlist.add(casproduct_id); // Add cas_product_id to the list
							}
						} catch (NumberFormatException e) {
							System.out.println("Invalid reference ID: " + refId); // Handle invalid IDs
						}
					}

				} else {
					idlist.add(pc.getCasproductid());
				}

				for (Integer id : idlist) {
					// Process each id one by one
					System.out.println("Processing ID: " + id);

					responce = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\">\n" + "<s:Body>\n"
							+ "<purchase xmlns=\"http://service.SMSservice.secuenzia.com\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\">\n"
							+ "<operationType>" + operationtype + "</operationType>\n" + "<SMCid>" + smcid
							+ "</SMCid>\n" + "<productId i:nil=\"true\"/>\n" + "<subscriptionId>0" + id
							+ "</subscriptionId>\n" + "</purchase>\n" + "</s:Body>\n" + "</s:Envelope>";
					responce = post(responce, castype);

				}

			}

			System.out.println("Input:" + responce);
			if (responce.contains("OK")) {
				responce = "Success";
			}

		} catch (Exception e) {
			System.out.println("EXception at Deactive:" + e.getMessage());
		}

		return responce;
	}

	public String PurchaseOrDeactivation(String smcid, List<PackageInformation> pack_info, int castype,
			int operationtype) { // operationtype 0 actve , 2 deactivation
		String responce = "";

		try {
			List<Integer> idlist = new ArrayList<>();
			int productsize = 25;
			Integer[][] product = null;
			for (PackageInformation pc : pack_info) {
				System.out.println("pack info --" + pc.getCasproductid());
				int bundlepackage =Integer.parseInt(packmasterRepository.getBundlePackageByCasproductId(pc.getCasproductid()));
						
				if (pc.getProducttype() == 1 && bundlepackage == 1) {
					int packageid = packmasterRepository.getPackageidByCasproductidAndType(pc.getCasproductid(),pt.basetype);
							
					String referenceIds =combopackRepository.getCombopackList(packageid);
							
					String[] refIdArray = referenceIds.split(",");

					for (String refId : refIdArray) {
						refId = refId.trim(); // Remove unnecessary spaces
						System.out.println("Processing reference ID: " + refId);

						try {
							int referenceId = Integer.parseInt(refId); // Convert to integer
							System.out.println("reference id here --" + referenceId);
							int casproduct_id = packmasterRepository.getCasproductidByPackidTypeCastype(referenceId, pt.addontype, dc.safeview);
						
							System.out.println("casproduct id --" + casproduct_id);
							if (casproduct_id > 0) {
								idlist.add(casproduct_id); // Add cas_product_id to the list
							}
						} catch (NumberFormatException e) {
							System.out.println("Invalid reference ID: " + refId); // Handle invalid IDs
						}
					}

				} else {
					idlist.add(pc.getCasproductid());
				}

				for (Integer id : idlist) {
					// Process each id one by one
					System.out.println("Processing ID: " + id);

					responce = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\">\n" + "<s:Body>\n"
							+ "<purchase xmlns=\"http://service.SMSservice.secuenzia.com\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\">\n"
							+ "<operationType>" + operationtype + "</operationType>\n" + "<SMCid>" + smcid
							+ "</SMCid>\n" + "<productId i:nil=\"true\"/>\n" + "<subscriptionId>0" + id
							+ "</subscriptionId>\n" + "</purchase>\n" + "</s:Body>\n" + "</s:Envelope>";
					responce = post(responce, castype);

				}

			}

			System.out.println("Input:" + responce);
			if (responce.contains("OK")) {
				responce = "Success";
			}

		} catch (Exception e) {
			System.out.println("EXception at PurchaseOrDeactivation:" + e.getMessage());
		}

		return responce;
	}

	public Integer[][] block_data(Integer[] data_array, int chunk_size) {
		int block_count = 0;
		Integer[][] output = null;
		if (data_array.length % chunk_size == 0) {
			block_count = (data_array.length / chunk_size);
			output = new Integer[block_count][];
			for (int i = 0; i < block_count; i++) {
				int start = i * chunk_size;
				int length = Math.min(data_array.length - start, chunk_size);

				Integer[] temp = new Integer[length];
				System.arraycopy(data_array, start, temp, 0, length);
				output[i] = temp;
			}
			return output;
		} else {
			block_count = (data_array.length / chunk_size) + 1;
			output = new Integer[block_count][];
			for (int i = 0; i < block_count; i++) {
				int start = i * chunk_size;
				int length = Math.min(data_array.length - start, chunk_size);

				Integer[] temp = new Integer[length];
				System.arraycopy(data_array, start, temp, 0, length);
				output[i] = temp;
			}
			return output;
		}
	}

	public String post(String xml, int castype) {
		String responce = "";
		try {

			Master m = c.getmaster(castype);

			String ip = m.getServerIp();
			int port = Integer.parseInt(m.getServerPort());
			String url = "http://" + ip + ":" + port + "/SMSservicioCAS/services/WebServiceCAS_eng";

			URL obj = new URL(url);
			HttpURLConnection con = (HttpURLConnection) obj.openConnection();
			con.setRequestMethod("POST");
			con.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			con.setDoOutput(true);
			DataOutputStream wr = new DataOutputStream(con.getOutputStream());
			wr.writeBytes(xml);
			System.out.println("post data --" + xml);
			wr.flush();
			wr.close();
			String responseStatus = con.getResponseMessage();
			System.out.println(responseStatus);
			BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
			String inputLine;
			StringBuffer response = new StringBuffer();
			while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			}

			in.close();
			System.out.println("response:" + response.toString());

			responce = parseResponse(response.toString(), "resultMsg");

		} catch (Exception e) {
			System.out.println("exception in post" + e.getMessage());
		}
		return responce;
	}

	public String parseResponse(String responce_xml, String tag_name) {
		String responce = "";
		try {

			Document xmlDoc = loadXMLString(responce_xml);
			org.w3c.dom.NodeList nodeList = xmlDoc.getElementsByTagName(tag_name);
			for (int i = 0; i < nodeList.getLength(); i++) {
				org.w3c.dom.Node x = nodeList.item(i);
				responce = nodeList.item(i).getFirstChild().getNodeValue();
			}

		} catch (Exception e) {
		}
		return responce;
	}

	public Document loadXMLString(String response) throws Exception {
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		InputSource is = new InputSource(new StringReader(response));
		return db.parse(is);
	}

	public String refreshSA(String smcid, int castype) {
		String responce = "";

		try {

			responce = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\"\n"
					+ "xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n"
					+ "xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\">\n" + "<soap:Body>\n"
					+ "<refreshRights xmlns=\"http://service.SMSservice.secuenzia.com\">\n" + "<SMCid>" + smcid
					+ "</SMCid>\n" + "</refreshRights>\n" + "</soap:Body>\n" + "</soap:Envelope>";
			responce = post(responce, castype);

			if (responce.contains("OK")) {
				responce = "Success";
			}

		} catch (Exception e) {
			System.out.println("EXception at refresh:" + e.getMessage());
		}

		return responce;
	}

	public String forcetunning(String smcid, int castype) {
		String responce = "";

		try {

			responce = " <soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\"\n"
					+ "xmlns:ser=\"http://service.SMSservice.secuenzia.com\">\n" + "<soapenv:Header/>\n"
					+ "<soapenv:Body>\n" + "<ser:forceTune>\n" + "<ser:SMCid>" + smcid + "</ser:SMCid>\n"
					+ "</ser:forceTune>\n" + "</soapenv:Body>\n" + "</soapenv:Envelope>";
			responce = post(responce, castype);

			if (responce.contains("OK")) {
				responce = "Success";
			}

		} catch (Exception e) {
			System.out.println("EXception at force tunning:" + e.getMessage());
		}

		return responce;
	}

	public String SmartcardUnpair(String smcid, int operationtype, int castype) { // operation type 1-activation
																					// 2-deactivation,3-smartcard lock
		String responce = "";

		try {

			responce = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\"\n"
					+ "xmlns:ser=\"http://servicio.SMSservicio.secuenzia.com\">\n" + "<soapenv:Header/>\n"
					+ "<soapenv:Body>\n" + "<ser1:activateSMC xmlns:ser1=\"http://service.SMSservice.secuenzia.com\">\n"
					+ "<ser1:SMCid>" + smcid + "</ser1:SMCid>\n" + "<ser1:operationType>" + operationtype
					+ "</ser1:operationType>\n" + "</ser1:activateSMC>\n" + "</soapenv:Body>\n" + "</soapenv:Envelope>";
			responce = post(responce, castype);

			if (responce.contains("OK")) {
				responce = "Success";
			}

		} catch (Exception e) {
			System.out.println("EXception at unpair:" + e.getMessage());
		}

		return responce;
	}

	public String SmartcardPair(String smcid, String boxid, int castype) {
		String responce = "";

		try {

			responce = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\"\n"
					+ "xmlns:ser=\"http://service.SMSservice.secuenzia.com\">\n" + "<soapenv:Header/>\n"
					+ "<soapenv:Body>\n" + "<ser:pairingBarcode>\n" + "<ser:SMCid>" + smcid + "</ser:SMCid>\n"
					+ "<ser:barCode>" + boxid + "</ser:barCode>\n" + "</ser:pairingBarcode>\n" + "</soapenv:Body>\n"
					+ "</soapenv:Envelope>";
			responce = post(responce, castype);

			if (responce.contains("OK")) {
				responce = "Success";
			}

		} catch (Exception e) {
			System.out.println("EXception at pair:" + e.getMessage());
		}

		return responce;
	}
}
