package tr.com.mkk.ksp.income;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import jxl.Workbook;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.orm.MkkKurumDevir;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
@Component(name = MksComponent.Income)
public class GE30 {

	private static final String messageSubject = "MKK Kurum Devir Listesi";

	/**
	 * <b>Servis adi: </b>INCOME_SEND_EMAIL_MKK_KURUM_DEVIR <br>
	 * <b>Amac: </b>MkkKurumDevir tablosundan gelen data csv formatında belirlenen GE160_MAIL_ADRESS parametresinde yer alan mail adreslerine gönderilir.Periyodik işlemin sonunda FUNC_FLAG ve
	 * ISLEM_TAR alanları güncellenir. <br>
	 * <b>Spec: </b>GE160 Kurum Devir Aktarımı Periyodik İşlemi <br>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings({ "unchecked" })
	@MksService(serviceName = MksServiceEnum.INCOME_SEND_EMAIL_MKK_KURUM_DEVIR)
	public SP sendEmailMessage(SP spIn) throws KSPException {
		Session session = null;
		Query<MkkKurumDevir> query = null;
		WritableWorkbook myFirstWbook = null;
		try {
			String[] emailList = CacheUtil.getGeneralParamValue("GE160_MAIL_ADDRESS", "").split(";");
			List<String> funcCodeList = Arrays.asList(CacheUtil.getGeneralParamValue("GE160_NOT_FUNC_CODE", "").split(","));
			
			if (emailList.length == 0)
				throw new KSPException(ErrorConstants.GE102_errorCode, "Tanımlı mail adresi bulunmamaktadır.");

			String islemTarihi;
			if (spIn.existsAndNotBlank("MONTH")) {
				try {
					int islemTarihAy = spIn.get("MONTH").toInteger();
					if (islemTarihAy > 0 && islemTarihAy < 13)
						islemTarihi = MKKDateTimeUtil.getLastDateOfMonth(islemTarihAy).toFormatedString(MKKDateTimeFormat.Date_Dot);
					else
						throw new KSPException(ErrorConstants.GE100_errorCode, "1 ile 12 arasında bir değer olmalıdır.");
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.GE101_errorCode, "Girilen Ay aralığı rakam olmalıdır.(1 ile 12 arasında bir değer)");
				}
			}
			else
				islemTarihi = MKKDateTimeUtil.getLastDateOfPreviousMonth().toFormatedString(MKKDateTimeFormat.Date_Dot);

			session = HibernateUtil.getSession();
		
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("select mkkd from MkkKurumDevir mkkd ");
			sqlStr.append(" where mkkd.recordStatus='A' ");
			sqlStr.append("   and mkkd.accNo1='6000' ");
			sqlStr.append("   and mkkd.islemTar = :islemTarihi ");

			if (!funcCodeList.isEmpty())
				sqlStr.append(" and mkkd.funcCode not in(:funcCodeList)");

			query = session.createQuery(sqlStr.toString());

			query.setParameter("islemTarihi", islemTarihi);

			if (!funcCodeList.isEmpty())
				query.setParameter("funcCodeList", funcCodeList);

			List<MkkKurumDevir> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			MkkKurumDevir mkkDevir = null;

			String message = "";
			ByteArrayOutputStream baos = null;
			String adres = islemTarihi + "_MKK_KURUM_DEVIR.xls";

			try {
				message = "Hesaplaması yapılan aya ait kurum devir listesi  ektedir.";
				baos = new ByteArrayOutputStream();
				myFirstWbook = Workbook.createWorkbook(baos);
				WritableSheet excelSheet = myFirstWbook.createSheet("MKK_KURUM_DEVIR", 0);

				Label label = new Label(0, 0, "FUNC_CODE");
				excelSheet.addCell(label);
				label = new Label(1, 0, "FUNC_DATE");
				excelSheet.addCell(label);
				label = new Label(2, 0, "SEQUENCE");
				excelSheet.addCell(label);
				label = new Label(3, 0, "FUNC_FLAG");
				excelSheet.addCell(label);
				label = new Label(4, 0, "IDX");
				excelSheet.addCell(label);
				label = new Label(5, 0, "ISLEM_TAR");
				excelSheet.addCell(label);
				label = new Label(6, 0, "VALOR_TAR");
				excelSheet.addCell(label);
				label = new Label(7, 0, "ACCNO1");
				excelSheet.addCell(label);
				label = new Label(8, 0, "ACCNO2");
				excelSheet.addCell(label);
				label = new Label(9, 0, "ACCNO3");
				excelSheet.addCell(label);
				label = new Label(10, 0, "ACCNO4");
				excelSheet.addCell(label);
				label = new Label(11, 0, "DEPTNO");
				excelSheet.addCell(label);
				label = new Label(12, 0, "EMPNO");
				excelSheet.addCell(label);
				label = new Label(13, 0, "ISLEM_TURU");
				excelSheet.addCell(label);
				label = new Label(14, 0, "FIS_NO");
				excelSheet.addCell(label);
				label = new Label(15, 0, "TITLE");
				excelSheet.addCell(label);
				label = new Label(16, 0, "TITLE_TALI_1");
				excelSheet.addCell(label);
				label = new Label(17, 0, "TITLE_TALI_2");
				excelSheet.addCell(label);
				label = new Label(18, 0, "BORC");
				excelSheet.addCell(label);
				label = new Label(19, 0, "ALACAK");
				excelSheet.addCell(label);
				label = new Label(20, 0, "MALIYET");
				excelSheet.addCell(label);
				label = new Label(21, 0, "MATRAH");
				excelSheet.addCell(label);

				for (int i = 0; i < list.size(); i++) {
					mkkDevir = list.get(i);
						label = new Label(0, (i + 1), mkkDevir.getFuncCode());
						excelSheet.addCell(label);
						label = new Label(1, (i + 1), mkkDevir.getFuncDate() == null ? "" : mkkDevir.getFuncDate().toString());
						excelSheet.addCell(label);
						label = new Label(2, (i + 1), mkkDevir.getSequence() == null ? "" : mkkDevir.getSequence().toString());
						excelSheet.addCell(label);
						label = new Label(3, (i + 1), mkkDevir.getFuncFlag());
						excelSheet.addCell(label);
						label = new Label(4, (i + 1), mkkDevir.getIdx());
						excelSheet.addCell(label);
						label = new Label(5, (i + 1), mkkDevir.getIslemTar());
						excelSheet.addCell(label);
						label = new Label(6, (i + 1), mkkDevir.getValorTar());
						excelSheet.addCell(label);
						label = new Label(7, (i + 1), mkkDevir.getAccNo1());
						excelSheet.addCell(label);
						label = new Label(8, (i + 1), mkkDevir.getAccNo2());
						excelSheet.addCell(label);
						label = new Label(9, (i + 1), mkkDevir.getAccNo3());
						excelSheet.addCell(label);
						label = new Label(10, (i + 1), mkkDevir.getAccNo4());
						excelSheet.addCell(label);
						label = new Label(11, (i + 1), mkkDevir.getDeptNo() == null ? "" : mkkDevir.getDeptNo().toString());
						excelSheet.addCell(label);
						label = new Label(12, (i + 1), mkkDevir.getEmpNo() == null ? "" : mkkDevir.getEmpNo().toString());
						excelSheet.addCell(label);
						label = new Label(13, (i + 1), mkkDevir.getIslemTuru());
						excelSheet.addCell(label);
						label = new Label(14, (i + 1), mkkDevir.getFisNo());
						excelSheet.addCell(label);
						label = new Label(15, (i + 1), mkkDevir.getTitle());
						excelSheet.addCell(label);
						label = new Label(16, (i + 1), mkkDevir.getTitleTali1());
						excelSheet.addCell(label);
						label = new Label(17, (i + 1), mkkDevir.getTitleTali2());
						excelSheet.addCell(label);
						label = new Label(18, (i + 1), mkkDevir.getBorc());
						excelSheet.addCell(label);
						label = new Label(19, (i + 1), mkkDevir.getAlacak());
						excelSheet.addCell(label);
						label = new Label(20, (i + 1), mkkDevir.getMaliyet() == null ? "" : mkkDevir.getMaliyet().toString());
						excelSheet.addCell(label);
						label = new Label(21, (i + 1), mkkDevir.getMatrah() == null ? "" : mkkDevir.getMatrah().toString());
						excelSheet.addCell(label);
				}
				
				myFirstWbook.write();

				String sqlStr1 = "select mkkd from MkkKurumDevir mkkd where mkkd.recordStatus='A' and mkkd.islemTar = :islemTarihi";
				Query<MkkKurumDevir> query1 = session.createQuery(sqlStr1);
				query1.setParameter("islemTarihi", islemTarihi);
				List<MkkKurumDevir> list1 = query1.list();

				for (MkkKurumDevir mkkKurumDevir : list1) {
					mkkKurumDevir.setFuncFlag(KSPConstants.STATUS_F);
					mkkKurumDevir.setIslemTar(islemTarihi);
					
					EntityUtil.saveOrUpdateEntity(mkkKurumDevir);
				}
				
				session.flush();
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
			}

			finally {

				if (myFirstWbook != null) {
					try {
						myFirstWbook.close();
						String base64EncodedStr;
						SP attachFileSP = new SP();

						base64EncodedStr = Base64Util.getBase64Encoder(baos.toByteArray());
						attachFileSP.put("ATTACHMENT_LIST", 0, "FILE_NAME", adres);
						attachFileSP.put("ATTACHMENT_LIST", 0, "FILE_CONTENT", base64EncodedStr);
						new MailUtil().postMail(emailList, messageSubject, message, attachFileSP, TemplateRendererType.VELOCITY);
					}
					catch (Exception e) {
						ExceptionHandler.throwException(e);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spIn;
	}
}