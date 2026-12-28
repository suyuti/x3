package tr.com.mkk.ksp.account.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_QUALIFIED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_QUERY_VALUE;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Account)
public class TH66WS {

	/**
	 * <b>Servis adi: </b>OI_GET_INVESTORS_INFO <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile yatırımcı bilgilerini çekmek için kullanılacaktır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX, choice : MERNIS, TAX_NO ,
	 * MEMBER_ID ve ACC_NO, <br>
	 * <b>Output: LIST (REG_NO,MERNIS,TAX_NO,FIRST_NAME,LAST_NAME, BIRTH_DATE,
	 * TITLE,GERCEK_TUZEL,FOREIGN_FLAG,FATHER_NAME,INV_STAT TAX_DEPARTMENT)</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_GET_INVESTORS_INFO)
	public SP getInvestorsInfo(SP spIn) throws KSPException {
		Session session = null;
		try {
			SP spOut = new SP();

			spOut.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));

			if (spIn.existsAndNotEmpty("MERNIS")) {
				spIn.put("INV_STAT", KSPConstants.HEPSI);
				spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
			} else if (spIn.existsAndNotEmpty("TAX_NO")) {
				spIn.put("INV_STAT", KSPConstants.HEPSI);
				spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_TAX_NO);
			} else if (spIn.existsAndNotEmpty("MEMBER_ID") && spIn.existsAndNotEmpty("ACC_NO")) {
				spIn.put("MEMBER_ID", spIn.getAsString("SENDER_MEMBER"));
				spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			}

			SP spTmp = ServiceExecuter.execute(spIn);

			if (spIn.existsAndNotEmpty("MERNIS") || spIn.existsAndNotEmpty("TAX_NO")) {
				if (!spTmp.existsAndNotEmpty("REG_NO")) {
					throw new KSPException(ErrorConstants.TM994_errorCode, "Sicil bulunamadı");
				} else {
					SP acidSP = new SP();
					acidSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT_IDENTITY_INFO);
					acidSP.put("REGISTRY_NO", spTmp.getAsString("REG_NO"));
					acidSP = ServiceExecuter.execute(acidSP);
					boolean checkMember = false;

					// Burada Cumhurbaşkanlığı ofisi için özel bir durum kontrolü yapıldı. checkMember değeri şartları
					// sağlıyorsa true setlenmektedir.
					// Cumhurbaşkanlığı ofisinden gelmiyorsa istek bu kontrole hiç girmeden eski yapının aynen devam
					// etmesi sağlandı.
					// Günveli kontrol için sadece sender member yeterli olmayacağından ilgili message_oid üzerinden de
					// kontroller sağlandı.
					if (StringUtils.equals(spIn.getAsString("SENDER_MEMBER"), KSPConstants.CMBFO)
									&& acidSP.getSize("ACCOUNT_TABLE") > 0) {
						session = HibernateUtil.getSession();
						Message message = session.get(Message.class, spIn.getAsString("MESSAGE_OID"));
						Member member = CacheHelper.getCacheByOid(message.getSdrMbrIdOid(), Member.class);
						if (member != null && StringUtils.equals(member.getMbrId(), KSPConstants.CMBFO)
										&& StringUtils.equals(message.getMsgChannel(),
														String.valueOf(BaseConstants.CHANNEL_ONLINE_INTEGRATION))) {
							checkMember = true;
						}

					}

					if (!checkMember) {
						for (int a = 0; a < acidSP.getSize("ACCOUNT_TABLE"); a++) {
							if (StringUtils.equals(spIn.getAsString("MERNIS"),
											acidSP.getAsString("ACCOUNT_TABLE", a, "MERNIS"))
											|| StringUtils.equals(spIn.getAsString("TAX_NO"),
															acidSP.getAsString("ACCOUNT_TABLE", a, "TAX_NO"))) {
								if (StringUtils.equals(spIn.getAsString("SENDER_MEMBER"),
												acidSP.getAsString("ACCOUNT_TABLE", a, "MBR_ID"))) {
									checkMember = true;
									break;
								}
							}
						}
					}

					if (!checkMember) {
						throw new KSPException(ErrorConstants.TM994_errorCode, "Sicil bulunamadı");
					}

					spOut.put("LIST", 0, "REG_NO", spTmp.getAsString("REG_NO"));
					spOut.put("LIST", 0, "MERNIS", spTmp.getAsString("MERNIS"));
					spOut.put("LIST", 0, "TAX_NO", spTmp.getAsString("TAX_NO"));
					spOut.put("LIST", 0, "FIRST_NAME", spTmp.getAsString("FIRST_NAME"));
					spOut.put("LIST", 0, "LAST_NAME", spTmp.getAsString("LAST_NAME"));
					spOut.put("LIST", 0, "BIRTH_DATE", spTmp.getAsString("BIRTH_DATE"));
					spOut.put("LIST", 0, "TITLE", spTmp.getAsString("TITLE"));
					spOut.put("LIST", 0, "GERCEK_TUZEL", spTmp.getAsString("GERCEK_TUZEL"));
					spOut.put("LIST", 0, "FOREIGN_FLAG", spTmp.getAsString("FOREIGN_FLAG"));// yerli,
																							// yabancı
					spOut.put("LIST", 0, "FATHER_NAME", spTmp.getAsString("FATHER_NAME"));
					spOut.put("LIST", 0, "INV_STAT", spTmp.getAsString("INV_STAT"));
					spOut.put("LIST", 0, "TAX_DEPARTMENT", spTmp.getAsString("TAX_DEPARTMENT"));
					spOut.put("LIST", 0, "QUALIFICATION_STAT", spTmp.getAsString("QUALIFICATION_STAT"));
				}
			} else {
				if (spTmp.existsKey("ACCOUNT_NOT_EXISTS"))
					throw new KSPException(ErrorConstants.TM992_errorCode, "Hesap Numarası MKS sisteminde bulunamadı");
				else if (spTmp.getSize("LIST") < 1)
					throw new KSPException(ErrorConstants.TM993_errorCode,
									"	Hesaba ait eşleşmiş bir sicil bulunamadı");
				else {
					spOut.putAll(spTmp);
					for (int i = 0; i < spOut.getSize("LIST"); i++) {
						spOut.remove("LIST", i, "INV_OID");
						spOut.remove("LIST", i, "TAX_PAYER_TYPE");
						spOut.remove("LIST", i, "PARTNER_PCT");
						spOut.remove("LIST", i, "ACC_PARTNERSHIP_TYPE");
						spOut.remove("LIST", i, "ACC_TYPE");

						if (spOut.existsAndNotEmpty("LIST", i, "JOINT_ACC"))
							spOut.remove("LIST", i, "JOINT_ACC");
					}
				}
			}

			return spOut;

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>OI_GET_INV_QUALIFICATION_INFO <br>
	 * <b>Amac: </b>5.1 Yatırımcı Niteliklilik Bilgisi Sorgulama Servisi <br>
	 * <b>Input: </b> QUERY_TYPE, QUERY_VALUE <br>
	 * <b>Output: QUERY_VALUE </b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author skilic
	 */
	@SuppressWarnings("unchecked")
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_GET_INV_QUALIFICATION_INFO)
	public SP getInvQualificationInfo(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;

		try {

			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			String mbrCodesFromGp = CacheUtil.getGeneralParamByKeyCode("MBR_CODES_FOR_BIST_INV_QUERY", "")
							.getKeyValue();
			List<String> memberList = Arrays.asList(mbrCodesFromGp.trim().split(","));

			if (!memberList.contains(senderMember)) {
				throw new KSPException(ErrorConstants.Y355_errorCode,
								"İstek atan üye kodu ile sorgulama yapılmamaktadır.");
			}

			String queryType = spIn.getAsString(PARAM_KEY_QUERY_TYPE);
			String queryValue = spIn.getAsString(PARAM_KEY_QUERY_VALUE);
						
			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select inv ");
			queryBuilder.append("   from Investor inv ");

			switch (queryType) {
			case KSPConstants.QUERY_TYPE_1:
				queryBuilder.append(" where  inv.mernis = :queryValue ");
				break;
			case KSPConstants.QUERY_TYPE_2:
				queryBuilder.append(" where  inv.taxNo = :queryValue ");
				break;
			case KSPConstants.QUERY_TYPE_3:
				queryBuilder.append(" where  inv.registryNo = :queryValue ");
				break;
			default:
	             throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");
			}

			Query<Investor> query = session.createQuery(queryBuilder.toString());
			

			switch (queryType) {
			case KSPConstants.QUERY_TYPE_1:
				query.setParameter(QUERY_PARAM_QUERY_VALUE, new BigDecimal(queryValue));
				break;
			case KSPConstants.QUERY_TYPE_2:
				query.setParameter(QUERY_PARAM_QUERY_VALUE, queryValue);
				break;
			case KSPConstants.QUERY_TYPE_3:
				query.setParameter(QUERY_PARAM_QUERY_VALUE, Integer.parseInt(queryValue));
				break;
			default:
	             throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");
			}

			List<Investor> investorList = query.list();
			if (!investorList.isEmpty()) {
				Investor investor = investorList.get(0);
				spOut.put(PARAM_KEY_IS_QUALIFIED, investor.getQualificationStat());
			} else {
				throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");
			}

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

}