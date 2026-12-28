package tr.com.mkk.ksp.common.menu;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Vector;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.connection.CoreConnectionManager;
import tr.com.mkk.aurora.utility.xml.XMLElement;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.menu.orm.MkkMenu;
import tr.com.mkk.ksp.common.menu.orm.MkkMenuPage;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MKKMenu {
	private static String TRUE = "1";
	private static String FALSE = "0";
	private static String menuEbml = "";
	private Set<String> authPageSet;

	public MKKMenu(String user, String member) throws Exception {
		authPageSet = new HashSet<>();
		setMenuEbml(toMenuXml(user, member).toString());
	}

	public String getMenuEbml() {
		return menuEbml;
	}

	public String getAuthMenuStr() {
		return StringUtils.join(authPageSet, ",").toString();
	}

	private void addAuthPage(String pageName) {
		authPageSet.add(pageName);
	}

	private XMLElement createMenuBean(MkkMenu menu) {

		XMLElement bean = new XMLElement();
		bean.setTagName("bean");
		bean.addProperty("class", "tr.com.mkk.aurora.ebml.bean.swing.JCSMenu");
		String title2 = menu.getParentOID() + "." + menu.getObjid();
		bean.addProperty("id", title2);
		XMLElement style4 = bean.addChild("style");
		XMLElement p5 = style4.addChild("p");
		p5.addProperty("name", "text");
		p5.setContent(menu.getName());
		XMLElement p6 = style4.addChild("p");
		p6.addProperty("name", "level");
		p6.setContent("1");
		if (menu.getImageName() != null) {
			XMLElement px = style4.addChild("p");
			px.addProperty("name", "icon");
			px.setContent(menu.getImageName());
		}

		return bean;

	}

	private XMLElement createMenuItemBean(MkkMenuPage menuPage) {

		XMLElement bean = new XMLElement();
		bean.setTagName("bean");

		bean.addProperty("class", "tr.com.mkk.aurora.ebml.bean.swing.JCSMenuItem");
		String title2 = menuPage.getMkkMenu().getObjid() + "." + menuPage.getObjid();
		bean.addProperty("id", title2);
		XMLElement style4 = bean.addChild("style");
		XMLElement p5 = style4.addChild("p");
		p5.addProperty("name", "text");
		p5.setContent(menuPage.getName());

		if (menuPage.getImageName() != null) {
			XMLElement px = style4.addChild("p");
			px.addProperty("name", "icon");
			px.setContent(menuPage.getImageName());
		}
		if (menuPage.getMenuKey() != null) {
			XMLElement px = style4.addChild("p");
			px.addProperty("name", "shortCut");
			px.setContent(menuPage.getMenuKey());
		}

		XMLElement p6 = style4.addChild("p");
		p6.addProperty("name", "level");
		p6.setContent("1");
		XMLElement p7 = style4.addChild("p");
		p7.addProperty("name", "page");
		p7.setContent(menuPage.getPageName());

		return bean;

	}

	private XMLElement fillMenu(MkkMenu menu, Vector<MkkMenu> menuVector, Vector<MkkMenuPage> pageVector, String mbrId, String userCode, String mbrIdOid, List<String> auth) throws KSPException {

		boolean hasChild = false;

		XMLElement bean = createMenuBean(menu);

		MkkLogger.log(MkkLevel.WARN, "userCode: " + userCode + " mbrIdOid: " + mbrIdOid + " menu.getObjid:  " + menu.getObjid());

		List<MkkMenuPage> mkkMenuPageList = MKKMenuUtil.getMkkMenuPages(menu.getObjid(), pageVector);

		if (mkkMenuPageList != null && !mkkMenuPageList.isEmpty()) {

			for (MkkMenuPage mkkMenuPage : mkkMenuPageList) {

				String authKey = mkkMenuPage.getMsgPurpose() + "#" + mkkMenuPage.getMsgType();

				if (mkkMenuPage.getPageName() != null
						&& (mkkMenuPage.getHasAuth().equals(FALSE) || (mkkMenuPage.getHasAuth().equals(TRUE) && auth.contains(authKey)))) {
					XMLElement beanChild = createMenuItemBean(mkkMenuPage);
					addAuthPage(mkkMenuPage.getPageName());

					if (auth.contains(authKey))
						auth.remove(authKey);

					bean.addChild(beanChild);
					hasChild = true;
				}

			}

		}

		List<MkkMenu> childMkkMenuList = MKKMenuUtil.getChildMkkMenus(menu.getObjid(), menuVector);

		if (childMkkMenuList != null && !childMkkMenuList.isEmpty()) {

			for (MkkMenu childMkkMenu : childMkkMenuList) {
				XMLElement childMenu = fillMenu(childMkkMenu, menuVector, pageVector, mbrId, userCode, mbrIdOid, auth);
				if (childMenu != null) {
					hasChild = true;
					bean.addChild(childMenu);
				}
			}

		}

		if (hasChild) {
			return bean;
		}

		return null;

	}

	public static void setMenuEbml(String menuEbml) {
		MKKMenu.menuEbml = menuEbml;
	}

	private XMLElement toMenuXml(String userCode, String mbrCode) throws Exception {
		Session session = null;
		XMLElement ebml = CoreConnectionManager.getInstance().getEbml("page", "MKK_MENU.ebml");

		XMLElement bean1 = ebml.getChild("interface").getChild("structure").getChild(0);

		XMLElement bean2 = bean1.addChild("bean");
		bean2.addProperty("class", "javax.swing.JMenuBar");
		bean2.addProperty("id", "Page.MenuBar");
		bean2.addChild("style");

		try {
			SP memberSp = new SP();
			SP mbrSP = new SP();
			SP mbrSPOut;
			mbrSP.put("MEMBER_ID", mbrCode);
			mbrSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSPOut = ServiceExecuter.execute(mbrSP);
			mbrSP.putAll(mbrSPOut);
			memberSp.put("OID", mbrSP.getAsString("MBR_OID"));
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp = ServiceExecuter.execute(memberSp);
			String mbrId = memberSp.getAsString("MBR_ID");

			session = HibernateUtil.getSession();
			Query<?> query;
			query = session.createQuery("select menu from MkkMenu as menu order by menu.parentOID, menu.sequenceNo ");

			Vector<MkkMenu> menuVector = new Vector<MkkMenu>();
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MkkMenu mkkMenu = (MkkMenu) list.get(i);
				menuVector.add(mkkMenu);
			}

			Vector<MkkMenuPage> pageVector = new Vector<MkkMenuPage>();
			query = session.createQuery("select page from MkkMenuPage as page order by page.mkkMenu.objid, page.sequenceNo asc");
			list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MkkMenuPage mkkMenuPage = (MkkMenuPage) list.get(i);
				pageVector.add(mkkMenuPage);
			}

			Vector baseVector = new Vector();

			List<String> authList = MKKMenuUtil.getMbrUserAuthForMenu(userCode, mbrId);
			if (authList.size() == 0) {
				ExceptionHandler.throwCSException("Lütfen kurum seçiminde ekrana gelen ve yetkinizin olduğu bir kurum seçiniz.");
			}

			for (int i = 0; i < menuVector.size(); ++i) { // en temel olanlar sıraya konuyor.
				MkkMenu mkkMenu = (MkkMenu) menuVector.get(i);
				if (mkkMenu.getParentOID().equals(KSPConstants.CORE_DOMAIN_OID)) {
					baseVector.add(mkkMenu);
				}
			}

			Collections.sort(baseVector, new MKKMenuSequenceComparator());
			String mbrIdOid = mbrSP.getAsString("MBR_OID");

			for (int i = 0; i < baseVector.size(); ++i) {
				MkkMenu mkkMenu = (MkkMenu) baseVector.get(i);
				XMLElement subMenu = fillMenu(mkkMenu, menuVector, pageVector, mbrId, userCode, mbrIdOid, authList);
				if (subMenu != null) {
					bean2.addChild(subMenu);
				}
			}

			// AUTH_PAGE_LIST isimli degiskene yetkili olunan sayfa listesi set ediliyor.
			XMLElement dataElement = ebml.getChild("data");
			XMLElement authPageListElement = dataElement.getChildWithProperty("var", "id", "AUTH_PAGE_LIST");
			authPageListElement.setContent(getAuthMenuStr());
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return ebml;
	}
}