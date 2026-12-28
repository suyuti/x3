package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LANGUAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MENU_ITEM_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_APPLICATION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LANGUAGE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TABLE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Translator;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.enums.Language;
import tr.com.mkk.ksp.common.enums.TranslatedTable;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.menu.model.MenuItem;
import tr.com.mkk.ksp.common.menu.model.MenuPage;
import tr.com.mkk.ksp.common.menu.orm.MkkMenu;
import tr.com.mkk.ksp.common.menu.orm.MkkMenuPage;
import tr.com.mkk.ksp.common.orm.I18N;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MkkMenuPageModel;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.AccessControl)
public class MenuOperations {
	
	private MenuOperations() {}

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_USER_MENU)
	public static SP getUserMenu(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		String userCode = spIn.getAsString(PARAM_KEY_USER_CODE);
		String mbrId    = spIn.getAsString(PARAM_KEY_MEMBER_ID);
		String language = spIn.getAsString(PARAM_KEY_LANGUAGE);
		
		// Finds List of pages to which the user is authorized
		Map<MkkMenu, List<MkkMenuPage>> userMenuPageMap = getUserMenuPageMap(userCode, mbrId, language);
		if(userMenuPageMap.isEmpty())
			return spOut;
		
		// Finds List of menu to which the user is authorized
		Map<String, MkkMenu> userMenuMap = getUserMkkMenuMap(userMenuPageMap.keySet());
		
		// Finds main menu items based on pages to which the user is authorized
		List<MkkMenu> mkkMainMenuList    = getMkkMainMenuList(userMenuMap);
		
		Map<String, String> menuTranslationMap = Translator.getTranslationMap(TranslatedTable.MKK_MENU, Language.getLanguageFromDBValue(language));
		
		List<MenuItem> menuItemList = new ArrayList<>();
		for (MkkMenu mkkMenu : mkkMainMenuList) {
			MenuItem menuItem = new MenuItem(menuTranslationMap.getOrDefault(mkkMenu.getPageName(), mkkMenu.getName()), mkkMenu.getPageName(), mkkMenu.getSequenceNo().intValueExact());

			fillMenuItem(mkkMenu, menuItem, userMenuPageMap, userMenuMap, menuTranslationMap);
			
			  // Sorts by sequenceNo
            menuItem.sortSubMenuItems();
            
			menuItemList.add(menuItem);
		}
		
		 // Sorts by sequenceNo
        menuItemList.sort(Comparator.comparingInt(MenuItem::getSequenceNo));
        
        spOut.putObject(PARAM_KEY_MENU_ITEM_LIST, menuItemList);
        return spOut;
	}
	
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_MENU_PAGE_TITLE)
	public static SP getMenuPageTitle(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		String pageName = spIn.getAsString(PARAM_KEY_PAGE_NAME);
		String language = spIn.getAsString(PARAM_KEY_LANGUAGE);
		
		String menuPageTitle = "";
		Language lang = Language.getLanguageFromDBValue(language);
		if (lang.equals(Language.TURKISH)) {
			MkkMenuPage menuPage = new MkkMenuPageModel().findByPageName(pageName);
			if(menuPage != null)
				menuPageTitle = menuPage.getName();
		}
		else
			menuPageTitle = Translator.translateMenuPage(pageName, language);
		
        spOut.put(PARAM_KEY_TITLE, menuPageTitle);
        return spOut;
	}
	
	private static void fillMenuItem(MkkMenu mkkMenu, MenuItem menuItem, Map<MkkMenu, List<MkkMenuPage>> pageListMap, Map<String, MkkMenu> allMenuMap, Map<String, String> menuTranslationMap) {
		List<MkkMenuPage> mkkMenuPageList = pageListMap.get(mkkMenu);
		if(mkkMenuPageList != null)
			mkkMenuPageList.forEach(e -> menuItem.addMenuPage(new MenuPage(e.getName(), e.getPageName(), e.getSequenceNo().intValueExact())));

		List<MkkMenu> mkkSubMenuList = getMkkSubMenuList(mkkMenu.getObjid(), allMenuMap.values());
		for (MkkMenu subMkkMenu : mkkSubMenuList) {
			MenuItem subMenuItem = new MenuItem(menuTranslationMap.getOrDefault(subMkkMenu.getPageName(), subMkkMenu.getName()), subMkkMenu.getPageName(),  subMkkMenu.getSequenceNo().intValueExact());
			
			fillMenuItem(subMkkMenu, subMenuItem, pageListMap, allMenuMap, menuTranslationMap);
			
			menuItem.addSubMenuItem(subMenuItem);
		}
	}

	private static List<MkkMenu> getMkkMainMenuList(Map<String, MkkMenu> menuMap) {
		return menuMap.values().stream()
				.filter(e -> e.getParentSequenceNo().compareTo(BigDecimal.ZERO) == 0)
				.collect(Collectors.toList());
	}
	
	private static List<MkkMenu> getMkkSubMenuList(String parentOid, Collection<MkkMenu> allMenuList) {
		return allMenuList.stream()
				.filter(e -> e.getParentOID().equals(parentOid))
				.collect(Collectors.toList());
	}
	
	@SuppressWarnings("unchecked")
	private static Map<MkkMenu, List<MkkMenuPage>> getUserMenuPageMap(String userCode, String mbrId, String language) throws KSPException {
		Map<MkkMenu, List<MkkMenuPage>> menuPageMap = new HashMap<>();

		try {
			Session session = HibernateUtil.getSession();

			Member member = new MemberModel().findByMbrId(mbrId);
			if (member == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");

			String mbrIdOid = member.getObjid();
			
			Map<String, String> menuPageTranslationMap = getMenuTranslations(userCode, mbrIdOid, language);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pf.mkkMenuPage								 					");
			queryBuilder.append("  from MkkMenuPageFunc pf, MbrUserAuth auth 		 	 				");
			queryBuilder.append(" where auth.msgFunction.msgType.msgType = pf.mkkMenuPage.msgType      	");
			queryBuilder.append("   and auth.msgFunction.msgFunction     = pf.mkkMenuPage.msgPurpose   	");
			queryBuilder.append("   and auth.mbrUser.mbrUsercode         = :userCode					");
			queryBuilder.append("   and auth.memberIdOid                 = :mbrIdOid		 			");
			queryBuilder.append("   and pf.mkkMenuPage.application      <> :application        	        ");
			queryBuilder.append(" order by pf.mkkMenuPage.mkkMenu.objid, pf.mkkMenuPage.mkkMenu.parentSequenceNo, pf.mkkMenuPage.mkkMenu.sequenceNo, pf.mkkMenuPage.sequenceNo, pf.mkkMenuPage.name ");

			Query<MkkMenuPage> query = session.createQuery(queryBuilder.toString());
			query.setReadOnly(true);
			query.setParameter(QUERY_PARAM_USER_CODE   , userCode);
			query.setParameter(QUERY_PARAM_MBR_ID_OID  , mbrIdOid);
			query.setParameter(QUERY_PARAM_APPLICATION , KSPConstants.APPLICATION_DESKTOP);

			List<MkkMenuPage> menuPageList = query.list();
			// For unique result
			Set<MkkMenuPage> menuPageSet = new HashSet<>(menuPageList);
			
			for (MkkMenuPage mkkMenuPage : menuPageSet) {
				// Translates menuPage names
				mkkMenuPage.setName(menuPageTranslationMap.getOrDefault(mkkMenuPage.getPageName(), mkkMenuPage.getName()));
				menuPageMap.computeIfAbsent(mkkMenuPage.getMkkMenu(), k -> new ArrayList<MkkMenuPage>()).add(mkkMenuPage);
			}							
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return menuPageMap;
	}
	
	private static Map<String, MkkMenu> getUserMkkMenuMap(Set<MkkMenu> mkkMenuSet) throws KSPException {
		Map<String, MkkMenu> mkkMenuMap = new HashMap<>();
		for (MkkMenu userMenu : mkkMenuSet) {
			mkkMenuMap.put(userMenu.getObjid(), userMenu);

			addParentMenu(mkkMenuMap, userMenu);
		}

		return mkkMenuMap;
	}

	private static Map<String, MkkMenu> addParentMenu(Map<String, MkkMenu> mkkMenuMap, MkkMenu userMenu) throws KSPException {
		try {
			if (userMenu.getParentSequenceNo().compareTo(BigDecimal.ZERO) != 0 && userMenu.getParentOID() != null) {
				MkkMenu parentMenu = HibernateUtil.getSession().get(MkkMenu.class, userMenu.getParentOID());
				mkkMenuMap.put(parentMenu.getObjid(), parentMenu);

				addParentMenu(mkkMenuMap, parentMenu);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return mkkMenuMap;
	}

	@SuppressWarnings("unchecked")
	private static Map<String, String> getMenuTranslations(String userCode, String mbrIdOid, String language) throws KSPException {
		try {
			if (Language.TURKISH.getDbValue().equals(language))
				return Collections.emptyMap();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select i								 								");
			queryBuilder.append("  from MkkMenuPageFunc pf, MbrUserAuth auth, I18N i	 				");
			queryBuilder.append(" where auth.msgFunction.msgType.msgType = pf.mkkMenuPage.msgType      	");
			queryBuilder.append("   and auth.msgFunction.msgFunction     = pf.mkkMenuPage.msgPurpose   	");
			queryBuilder.append("   and i.keyCode                        = pf.mkkMenuPage.pageName      ");
			queryBuilder.append("   and auth.mbrUser.mbrUsercode         = :userCode					");
			queryBuilder.append("   and auth.memberIdOid                 = :mbrIdOid		 			");
			queryBuilder.append("   and pf.mkkMenuPage.application      <> :application        	        ");
			queryBuilder.append("   and i.tableName 					 = :tableName        	        ");
			queryBuilder.append("   and i.language 						 = :language        	        ");
			queryBuilder.append(" order by pf.mkkMenuPage.mkkMenu.objid, pf.mkkMenuPage.mkkMenu.parentSequenceNo, pf.mkkMenuPage.mkkMenu.sequenceNo, pf.mkkMenuPage.sequenceNo, pf.mkkMenuPage.name ");

			Query<I18N> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setReadOnly(true);
			query.setParameter(QUERY_PARAM_USER_CODE	, userCode);
			query.setParameter(QUERY_PARAM_MBR_ID_OID	, mbrIdOid);
			query.setParameter(QUERY_PARAM_TABLE_NAME	, TranslatedTable.MKK_MENU_PAGES.name());
			query.setParameter(QUERY_PARAM_LANGUAGE		, language);
			query.setParameter(QUERY_PARAM_APPLICATION	, KSPConstants.APPLICATION_DESKTOP);
			
			List<I18N> list = query.list();
			
			if(!list.isEmpty())
				return list.stream().collect(Collectors.toMap(I18N::getKeyCode, I18N::getText, (i1, i2) -> i1));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyMap();
	}
}