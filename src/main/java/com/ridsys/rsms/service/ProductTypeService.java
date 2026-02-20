package com.ridsys.rsms.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class ProductTypeService {
public int basetype=1;
public int addontype=2;
public int channeltype=3;
public int channellist=4;//for upload channelist
public String active="Active";
public String deactive="Deactive";
public String all="All";
public String alacarte="Alacarte";
public String addon="Addon Package";
public int rcastype=1;
public int alacartetype=3;
public int msgid=1;
public String message="1";
public int gocastype=2;
public int abvastype=3;
public int telecastype=4;
public int kvcastype=5;
public int icastype=6;
public int fcastype=8;
public int enscurity=7;
public int telecaschannelid=1;
public int msgidzero=0;
public String reception="ROLE_RECEPTION";
public String admin="ROLE_ADMIN";
public String cusservice="ROLE_CUSSERVICE";
public String special="ROLE_SPECIAL";
public String inventory="ROLE_INVENTORY";
public String developer="ROLE_DEVELOPER";
public String servicecenter="ROLE_SERVICECENTER";
public String lco="ROLE_LCO";
public String fcasname="FCAS";
public int unpairsmartcard=1;
public int unpairboxid=2;
public double bulkperdayemiAmount=1.833;
public int transactionbasetype=2;
public int transactionaddontype=3;
public int transactionalacartetype=4;
public int rechargetype=1;
public int cashpaymenttype=1;
public int transactiontype=0;
public int rechargetransactiontype=1;
public int deductiontransactiontype=6;
public String ajkmsoname="AJK";
public int refundtransactiontype=5;
public String refundrole="ROLE_MSO";
public int refundtypeone=1;
public int refundtypetwo=2;
public int notinmembership=1;
public String chanuploadfilepath = "/var/www/html/channel/";
public String smartrechargeRemarks="Firstime Card insert";
public int activestatus=1;
public int deactivestatus=2;
public int expirystatus=0;
public String transferremarks="LCO TRANSFER";
public int islog1=1;
public int islog0=0;
public String isenabled="1";
public int packageauthenticationtype=1;//for mso
public int packageauthenticationtypelco=2;//for lco
public int dashboardtype=4;
public int subDiscountType=3;
public int managecaltypeforexpiry=11;
public int managechangebasetypeexpiry=9;
public int basepackagetype=1;//base
public int addonpackagetype=2;
public int addonprodutype=1;
public int alacarteproducttype=2;
public int msoAmountDebitTransactionType=2;//package master mso amount
public int lcoCommissionCreditTransactionType=5;//lco commission credit
public int msoAmountCreditTransactionType=3;//mso amount credit
public String bulkAddonfilterRemarks="addon_add";
public String bulkAlacartefilterRemarks="alacarte_add";
public String bulkAddonActivationRemarks="BULK ADDON ACTIVATION";
public String bulkAlacarteActivationRemarks="BULK ALACARTE ACTIVATION";
public String bulkAddonRemovefilterRemarks="addon_remove";
public String bulkAlacarteRemovefilterRemarks="alacarte_remove";
public String bulkAddonRemoveRemarks="UI Bulk Addon Remove";
public String bulkAlacarteRemoveRemarks="UI Alacarte remove Bulk";
public String bulkSubscriptionExtendFilterRemarks="update_subscription";
public String bulkSubscriptionExtendRemarks="Subscription Extend";
public String bulkBaseChangeFilterRemarks="Bulk Base Change";
public String bulkBaseChangeRemarks="Base Change B@";
public String bulkSubscriptionCancelFilterRemarks="cancel_subscription";
public String bulkSubscriptionCancelRemarks="AS PER THE CLIENT REQUEST";
public String localchannelname="local";
public int userAgent4=4;
public int userAgent5=5;
public int userAgent10=10;
public int userAgent2=2;
public int commandid6=6;
public int commandid10=10;
public int commandid0=0;
public int commandid3=3;
public byte areacode=1;
public String ppid="180501";
public int inventoryauthenticationtype=3;
public int opgridauthenticationtype=7;
public int Signouttype=8;

public String fta="Fta";
public String Pay="Pay";


}
