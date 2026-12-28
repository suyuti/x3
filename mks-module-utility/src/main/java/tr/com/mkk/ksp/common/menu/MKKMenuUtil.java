package tr.com.mkk.ksp.common.menu;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.menu.orm.MkkMenu;
import tr.com.mkk.ksp.common.menu.orm.MkkMenuPage;
import tr.com.mkk.ksp.common.menu.orm.MkkMenuPageFunc;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public final class MKKMenuUtil implements KSPConstants {

	public static MkkMenu getMkkMenu(String objid) throws Exception {
		Session session = null;
		Iterator<?> iter = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mkkMenu from MkkMenu as mkkMenu where mkkMenu.objid =:objid");
			query.setParameter("objid", objid);
			iter = query.iterate();
			if (iter.hasNext()) {
				return (MkkMenu) iter.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);
		}
		return null;
	}

	public static List<MkkMenuPage> getMkkMenuPages(String mkkMenuOid, Vector<MkkMenuPage> pageVector) throws KSPException {
		try {
			List<MkkMenuPage> mkkMenuPageList = new ArrayList<MkkMenuPage>();
			for (int i = 0; i < pageVector.size(); i++) {
				MkkMenuPage mkkMenuPage = pageVector.get(i);

				if (mkkMenuPage.getMkkMenu() != null && mkkMenuPage.getMkkMenu().getObjid().equals(mkkMenuOid))
					mkkMenuPageList.add(mkkMenuPage);
			}
			return mkkMenuPageList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static List<MkkMenu> getChildMkkMenus(String parentOID, Vector<MkkMenu> allMenu) throws KSPException {
		try {
			List<MkkMenu> mkkMenuList = new ArrayList<MkkMenu>();
			for (int i = 0; i < allMenu.size(); i++) {
				MkkMenu mkkMenu = allMenu.get(i);

				if (mkkMenu.getParentOID() != null && mkkMenu.getParentOID().equals(parentOID))
					mkkMenuList.add(mkkMenu);
			}
			return mkkMenuList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * @param menu
	 * @throws CSException
	 */
	public static SP deleteMenu(String oid) throws CSException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			MkkMenu menu = session.get(MkkMenu.class, oid);

			if (menu != null) {

				// cleanup the message function references
				Query<MkkMenuPageFunc> query;
				// cleanup the children
				query = session.createQuery("select mkkMenu from MkkMenu as mkkMenu where mkkMenu.parentOID = :objid");
				query.setParameter("objid", menu.getObjid());
				List<?> subMenus = query.list();
				for (int i = 0; i < subMenus.size(); ++i) {
					MkkMenu subMenu = (MkkMenu) subMenus.get(i);
					deleteMenu(subMenu.getObjid());
				}

				if (subMenus.isEmpty()) {
					query = session.createQuery("select page from MkkMenuPage as page where page.mkkMenu.objid = :objid");
					query.setParameter("objid", menu.getObjid());

					List<?> pages = query.list();
					for (int i = 0; i < pages.size(); ++i) {
						MkkMenuPage mkkMenuPage = (MkkMenuPage) pages.get(i);
						mkkMenuPage.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(mkkMenuPage);
						session.flush();

						query = session.createQuery("select pgf from MkkMenuPageFunc pgf where pgf.mkkMenuPage.objid = :pageOid ");
						query.setParameter("pageOid", mkkMenuPage.getObjid());
						@SuppressWarnings("unchecked")
						List<MkkMenuPageFunc> list = query.list();
						for (MkkMenuPageFunc menuPageFunc : list) {
							menuPageFunc.setRecordStatus(KSPConstants.STATUS_DELETED);
							session.update(menuPageFunc);
							session.flush();
						}

					}
				}

				// cleanup the menu itself
				menu.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(menu);
				session.flush();

				SP deletedSP = new SP();
				deletedSP.put("NAME", menu.getName());
				deletedSP.put("PAGE_NAME", menu.getPageName());
				return deletedSP;
			}
			else {

				MkkMenuPage mkkMenuPage = session.get(MkkMenuPage.class, oid);

				if (mkkMenuPage != null) {
					mkkMenuPage.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(mkkMenuPage);
					session.flush();

					Query<MkkMenuPageFunc> query = session.createQuery("select pgf from MkkMenuPageFunc pgf where pgf.mkkMenuPage.objid = :pageOid ");
					query.setParameter("pageOid", mkkMenuPage.getObjid());
					@SuppressWarnings("unchecked")
					List<MkkMenuPageFunc> list = query.list();
					for (MkkMenuPageFunc menuPageFunc : list) {
						menuPageFunc.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(menuPageFunc);
						session.flush();
					}

					SP deletedSP = new SP();
					deletedSP.put("NAME", mkkMenuPage.getName());
					deletedSP.put("PAGE_NAME", mkkMenuPage.getPageName());
					return deletedSP;
				}

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * 
	 * @param menuOid
	 * @return
	 */
	public static List<?> getDefinedMsgFuncsByMenuOid(String menuOid) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select func from MsgFunction as func where func.menuOid =:menuOid ");
			query.setParameter("menuOid", menuOid);

			return query.list();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		finally {

		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static String getMenuParentOid(String oid) throws KSPException {

		try {

			Session session = HibernateUtil.getSession();

			Query<String> query = session.createQuery("select distinct parentOID from MkkMenu m where m.objid=:oid ");
			query.setParameter("oid", oid);

			List<String> list = query.list();

			if (!list.isEmpty())
				return list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;

	}

	/**
	 * getMsgFunctionEntriesByMsgTypeFuncCode Menüye bağlı olan bütün mesaj işlevlerini getirir.
	 * 
	 * @return List
	 * @throws KSPException
	 */
	public static List<?> getDefinedMsgFuncs() throws KSPException {
		Session session = null;
		List<?> list = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select func from MsgFunction as func where func.menuOid is not null");
			list = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return list;
	}

	public static List<String> getMbrUserAuthForMenu(String userCode, String mbrCode) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<String> query = session.createQuery("select auth.msgFunction.msgFunction || '#' || auth.msgFunction.msgType.msgType  from MbrUserAuth as auth, Member as mbr, MkkMenuPage p " +
					"where auth.mbrUser.mbrUsercode =:mbrUsercode and mbr.objid = auth.memberIdOid " +
					"and mbr.mbrId like :mbrCode and auth.msgFunction.msgType.msgType = p.msgType and auth.msgFunction.msgFunction = p.msgPurpose " +
					" order by mbr.mbrId, auth.msgFunction.msgType.msgType, auth.msgFunction.msgFunction");
			query.setParameter("mbrUsercode", userCode);
			query.setParameter("mbrCode", mbrCode);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}
}