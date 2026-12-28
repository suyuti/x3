/*
 * Created on 16.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_APPLICATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AURORA_CACHE_REFRESH_SERVICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_CACHE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_EDITABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_HASAUTH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_IMAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_MENUKEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_PAGENAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_PARENTOID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ROOT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SEQUENCENO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_TREE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEVLER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEVLER2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSCaller;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.menu.MKKMenuUtil;
import tr.com.mkk.ksp.common.menu.orm.MkkMenu;
import tr.com.mkk.ksp.common.menu.orm.MkkMenuPage;
import tr.com.mkk.ksp.common.menu.orm.MkkMenuPageFunc;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * YT20 Menu Tanımlama ve Güncelleme Ekranı
 * 
 * @author bsavurur, surav, cparlak
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */

public class YT20AU extends AuroraScreenUI {

	private static final String CORE_DOMAIN_NAME = KSPConstants.MKK_CODE;
	private static final String TRANSACTION_SUCCESS_MESSAGE = "İşleminiz başarılı bir şekilde gerçekleştirilmiştir.";

	/**
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT20_GET_RELATED_PURPOSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT20_GET_RELATED_PURPOSES)
	public static CSBag getRelatedPurposes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String menuOid = inBag.get("MENUOID").toString();

			Session session = HibernateUtil.getSession();

			MkkMenuPage mkkMenuPage = session.get(MkkMenuPage.class, menuOid);

			if (mkkMenuPage != null) {
				MsgFunction msgFunction = new MsgFunctionModel().findByTypeAndMsgFunction(mkkMenuPage.getMsgType(), mkkMenuPage.getMsgPurpose());

				if (msgFunction != null) {
					outBag.put(PARAM_KEY_ISLEVLER, 0, "OID", msgFunction.getObjid());
					outBag.put(PARAM_KEY_ISLEVLER, 0, "FUNCTION", mkkMenuPage.getMsgPurpose());
					outBag.put(PARAM_KEY_ISLEVLER, 0, "TYPE", mkkMenuPage.getMsgType());
				}

				Query<MkkMenuPageFunc> query = session.createQuery("select pgf from MkkMenuPageFunc pgf where pgf.mkkMenuPage.objid = :pageOid ");
				query.setParameter("pageOid", mkkMenuPage.getObjid());
				List<MkkMenuPageFunc> list = query.list();
				int index = 0;
				for (MkkMenuPageFunc menuPageFunc : list) {
					MsgFunction msgFunctionPage = new MsgFunctionModel().findByTypeAndMsgFunction(menuPageFunc.getMsgType(), menuPageFunc.getMsgPurpose());
					if (msgFunctionPage != null) {
						outBag.put(PARAM_KEY_ISLEVLER2, index, "OID", msgFunctionPage.getObjid());
						outBag.put(PARAM_KEY_ISLEVLER2, index, "FUNCTION", menuPageFunc.getMsgPurpose());
						outBag.put(PARAM_KEY_ISLEVLER2, index, "TYPE", menuPageFunc.getMsgType());
						index++;
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service: MKK_YT20_CREATE_000
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT20_CREATE_000)
	public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		if (inBag.get(PARAM_KEY_CORE_NAME).toString().equals("")) {
			ExceptionHandler.throwCSException(new CSException(0, "\"Menu Adı\" alanı dolu olmalıdır."));
		}

		try {
			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_MENU_DEFINITION);

			SP spin = new SP();
			spin.putAll(spout);
			spin.put("NAME", inBag.get(PARAM_KEY_CORE_NAME).toString());
			spin.put(PARAM_KEY_PAGE_NAME, inBag.get(PARAM_KEY_CORE_PAGENAME).toString());
			spin.put(PARAM_KEY_PROCESS, AccessControlConstants.OP_ENTER);
			session = HibernateUtil.getSession();

			if (StringUtils.isBlank(inBag.get(PARAM_KEY_CORE_PAGENAME).toString())) {

				MkkMenu menu = new MkkMenu();
				menu.setDomainOID(KSPConstants.CORE_DOMAIN_OID);
				menu.setParentOID(inBag.get(PARAM_KEY_CORE_PARENTOID).toString());
				menu.setParentSequenceNo(new BigDecimal(inBag.get("CORE_PARENTSEQUENCENO").toInteger()));
				menu.setName(inBag.get(PARAM_KEY_CORE_NAME).toString());
				menu.setSequenceNo(new BigDecimal(inBag.get(PARAM_KEY_CORE_SEQUENCENO).toInteger()));
				menu.setImageName(inBag.get(PARAM_KEY_CORE_IMAGE).toString());
				menu.setMenuKey(inBag.get(PARAM_KEY_CORE_MENUKEY).toString());
				menu.setStatus("1");

				if (menu.getParentOID().trim().length() == 0) {
					menu.setParentOID(menu.getDomainOID());
				}

				session.save(menu);
				session.flush();

				int menuLevel = 0;

				String parentOid = "";
				String menuOid = menu.getObjid();

				while (true) {
					parentOid = MKKMenuUtil.getMenuParentOid(menuOid);
					if (parentOid == null)
						break;
					else {
						if (!parentOid.equals(menuOid)) {
							menuLevel++;
							menuOid = parentOid;
						}
					}
				}

				menu.setMenuLevel(Integer.valueOf(menuLevel));
				session.update(menu);
				session.flush();

				outBag.put(PARAM_KEY_CORE_OID, menu.getObjid());

			}
			else {

				if (inBag.getSize("ISLEVLER_YENI") == 0) {
					ExceptionHandler.throwCSException(new CSException(0, "En az bir \"Mesaj İşlevi\" seçilmiş olmalıdır."));
				}

				if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_CORE_PARENTOID).toString())) {

					MsgFunction function = session.get(MsgFunction.class, inBag.get("ISLEVLER_YENI", 0, "OID").toString());

					MkkMenu mkkMenu = session.get(MkkMenu.class, inBag.get(PARAM_KEY_CORE_PARENTOID).toString());
					MkkMenuPage mkkMenuPage = new MkkMenuPage();
					mkkMenuPage.setImageName(inBag.get(PARAM_KEY_CORE_IMAGE).toString());
					mkkMenuPage.setMenuKey(inBag.get(PARAM_KEY_CORE_MENUKEY).toString());
					mkkMenuPage.setHasAuth(inBag.get(PARAM_KEY_CORE_HASAUTH).toString());
					mkkMenuPage.setMkkMenu(mkkMenu);
					mkkMenuPage.setSequenceNo(new BigDecimal(inBag.get("CORE_PARENTSEQUENCENO").toInteger()));
					mkkMenuPage.setMsgPurpose(function.getMsgFunction());
					mkkMenuPage.setMsgType(function.getMsgType().getMsgType());
					mkkMenuPage.setName(inBag.get(PARAM_KEY_CORE_NAME).toString());
					mkkMenuPage.setPageName(inBag.get(PARAM_KEY_CORE_PAGENAME).toString());
					mkkMenuPage.setApplication(inBag.get(PARAM_KEY_CORE_APPLICATION).toString());
					mkkMenuPage.setStatus("1");
					session.save(mkkMenuPage);
					session.flush();

					for (int i = 0; i < inBag.getSize("ISLEVLER2_YENI"); i++) {
						function = session.get(MsgFunction.class, inBag.get("ISLEVLER2_YENI", i, "OID").toString());
						MkkMenuPageFunc mkkMenuPageFunc = new MkkMenuPageFunc();
						mkkMenuPageFunc.setMkkMenuPage(mkkMenuPage);
						mkkMenuPageFunc.setMsgPurpose(function.getMsgFunction());
						mkkMenuPageFunc.setMsgType(function.getMsgType().getMsgType());
						EntityUtil.saveOrUpdateEntity(mkkMenuPageFunc);
					}
					session.flush();

					outBag.put(PARAM_KEY_CORE_OID, mkkMenuPage.getObjid());

				}
			}

			CSBag tmpBag = new CSBag();

			MkkLogger.log(MkkLevel.INFO, "Menu ekleme islemi yapildigindan dolayi kullanimda olan tum menuler siliniyor... Eklenen menu : " + inBag.get(PARAM_KEY_CORE_NAME).toString());

			tmpBag.put(PARAM_KEY_CORE_CACHE, "MENU");
			CSCaller.call(PARAM_KEY_AURORA_CACHE_REFRESH_SERVICE, tmpBag);

			createScreenMessage(outBag, TRANSACTION_SUCCESS_MESSAGE);

			makeNotification(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE, "0", true);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service: MKK_YT20_LIST_FOR_TREE
	 * 
	 * @param 	inBag
	 * @return
	 * @throws	CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT20_LIST_FOR_TREE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT20_LIST_FOR_TREE)
	public static CSBag listForTree(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			int row = 0;

			// The root node
			outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_OID, KSPConstants.CORE_DOMAIN_OID);
			outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_NAME, CORE_DOMAIN_NAME);
			outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_EDITABLE, "0");
			outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_SEQUENCENO, "0");
			outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_ROOT, "1");
			outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_IMAGE, "core/Domain.jpg");
			row++;

			session = HibernateUtil.getSession();

			StringBuilder sb = new StringBuilder("");

			sb.append(" select l.objid from (");
			sb.append(" SELECT m.* ");
			sb.append(" FROM MKK_MENU m where m.record_status = 'A' ");
			sb.append("  ) l  order by l.parent_oid, l.menu_seq_no");

			Query<String> query = session.createSQLQuery(sb.toString());
			List<String> list = query.list();

			for (String mkkMenuOid : list) {
				MkkMenu mkkMenu = session.get(MkkMenu.class, mkkMenuOid);
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_OID, mkkMenu.getObjid());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_PARENTOID, mkkMenu.getParentOID());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_NAME, mkkMenu.getName());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_PAGENAME, "");
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_SEQUENCENO, mkkMenu.getSequenceNo().toString());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_IMAGE, mkkMenu.getImageName());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_MENUKEY, mkkMenu.getMenuKey());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_EDITABLE, "1");
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_ROOT, "0");

				++row;
			}
			session = HibernateUtil.getSession();
			Query<MkkMenuPage> query2 = session.createQuery("select page from MkkMenuPage as page order by page.mkkMenu.objid , page.sequenceNo");
			List<MkkMenuPage> list2 = query2.list();
			for (MkkMenuPage mkkMenuPage : list2) {
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_OID, mkkMenuPage.getObjid());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_PARENTOID, mkkMenuPage.getMkkMenu().getObjid());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_NAME, mkkMenuPage.getName());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_HASAUTH, mkkMenuPage.getHasAuth());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_PAGENAME, mkkMenuPage.getPageName());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_SEQUENCENO, mkkMenuPage.getSequenceNo().toString());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_IMAGE, mkkMenuPage.getImageName());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_MENUKEY, mkkMenuPage.getMenuKey());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_APPLICATION, mkkMenuPage.getApplication());
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_EDITABLE, "1");
				outBag.put(PARAM_KEY_CORE_TREE, row, PARAM_KEY_CORE_ROOT, "0");

				++row;
			}

			outBag.put(PARAM_KEY_CORE_OID, KSPConstants.CORE_DOMAIN_OID);
			outBag.put("MENU_DOMAIN_OID", KSPConstants.CORE_DOMAIN_OID);

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service: MKK_YT20_DELETE_000
	 * 
	 * @param 	iBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT20_DELETE_000)
	public static CSBag delete(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();

		try {
			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(iBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_MENU_DEFINITION);
			SP spin = new SP();
			spin.putAll(spout);
			SP deletedMenuSP = MKKMenuUtil.deleteMenu(iBag.get(PARAM_KEY_CORE_OID).toString());
			spin.put("NAME", deletedMenuSP.getAsString("NAME"));
			spin.put(PARAM_KEY_PAGE_NAME, deletedMenuSP.getAsString(PARAM_KEY_PAGE_NAME));
			spin.put(PARAM_KEY_PROCESS, AccessControlConstants.OP_CANCEL);

			MkkLogger.log(MkkLevel.INFO, "Menu silme islemi yapildigindan dolayi kullanimda olan tum menuler siliniyor... Silinen menu : " + deletedMenuSP.getAsString("NAME"));

			CSBag tmpBag = new CSBag();
			tmpBag.put(PARAM_KEY_CORE_CACHE, "MENU");
			CSCaller.call(PARAM_KEY_AURORA_CACHE_REFRESH_SERVICE, tmpBag);

			createScreenMessage(oBag, TRANSACTION_SUCCESS_MESSAGE);

			makeNotification(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE, "0", true);
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	/**
	 * Service: MKK_YT20_UPDATE_000
	 * 
	 * @param 	iBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT20_UPDATE_000)
	public static CSBag update(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();
		Session session = null;

		try {
			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(iBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_MENU_DEFINITION);
			SP spin = new SP();
			spin.putAll(spout);
			session = HibernateUtil.getSession();

			MkkMenu menu = MKKMenuUtil.getMkkMenu(iBag.get(PARAM_KEY_CORE_OID).toString());

			if (menu != null) {
				menu.setName(iBag.get(PARAM_KEY_CORE_NAME).toString());
				menu.setSequenceNo(new BigDecimal(iBag.get(PARAM_KEY_CORE_SEQUENCENO).toInteger()));
				menu.setImageName(iBag.get(PARAM_KEY_CORE_IMAGE).toString());
				menu.setMenuKey(iBag.get(PARAM_KEY_CORE_MENUKEY).toString());

				session.update(menu);
				session.flush();

				spin.put("NAME", menu.getName());
				spin.put(PARAM_KEY_PAGE_NAME, menu.getPageName());
				spin.put(PARAM_KEY_PROCESS, AccessControlConstants.OP_UPDATE);
			}

			MkkMenuPage menuPage = session.get(MkkMenuPage.class, iBag.get(PARAM_KEY_CORE_OID).toString());

			if (menuPage != null) {
				menuPage.setName(iBag.get(PARAM_KEY_CORE_NAME).toString());
				menuPage.setPageName(iBag.get(PARAM_KEY_CORE_PAGENAME).toString());
				menuPage.setHasAuth(iBag.get(PARAM_KEY_CORE_HASAUTH).toString());
				menuPage.setSequenceNo(new BigDecimal(iBag.get(PARAM_KEY_CORE_SEQUENCENO).toInteger()));
				menuPage.setImageName(iBag.get(PARAM_KEY_CORE_IMAGE).toString());
				menuPage.setMenuKey(iBag.get(PARAM_KEY_CORE_MENUKEY).toString());
				menuPage.setApplication(iBag.get(PARAM_KEY_CORE_APPLICATION).toString());

				session.update(menuPage);
				session.flush();

				spin.put("NAME", menuPage.getName());
				spin.put(PARAM_KEY_PAGE_NAME, menuPage.getPageName());
				spin.put(PARAM_KEY_PROCESS, AccessControlConstants.OP_UPDATE);
			}

			MkkLogger.log(MkkLevel.INFO, "Menu guncelleme islemi yapildigindan dolayi kullanimda olan tum menuler siliniyor... Guncellenen menu : " + spin.getAsString("NAME"));

			CSBag tmpBag = new CSBag();
			tmpBag.put(PARAM_KEY_CORE_CACHE, "MENU");
			CSCaller.call(PARAM_KEY_AURORA_CACHE_REFRESH_SERVICE, tmpBag);

			createScreenMessage(oBag, TRANSACTION_SUCCESS_MESSAGE);

			makeNotification(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE, "0", true);
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}
}