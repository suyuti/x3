package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FULL_PATH;

import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;

@Component(name = MksComponent.Instruction)
public class TM61 {

	private static final String TM61_FILE_EXTENSION = ".csv";

	public TM61() {
		super();
	}

	@MksService(serviceName = MksServiceEnum.MKK_INST_PROCESS_TM61)
	public SP processTM61batch(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			SP csvSp = new SP();
			csvSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_TM61CSV);
			SP csvSpOut = ServiceExecuter.execute(csvSp);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, csvSp.getIntOrZero(KSPConstants.JOB_QUERY_SIZE));

			String fromFilePathWithName = csvSpOut.getAsString(PARAM_KEY_FULL_PATH);

			String fileName = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.addDays(-1).getTime()) + "2359" + TM61_FILE_EXTENSION;

			FtpUtil.copyFileToFTP(FtpParams.FTP_HOST_TAKASBANK_SITE_INST_TM60_PTH, fromFilePathWithName, fileName, false);

			spOut.put("RETURN", "OK");

		}
		catch (Exception e) {
			InstructionUtil.call_NOTIFICATION(spIn, "1", new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.MKK_INST_CREATE_TM61CSV)
	public SP createCsvFiles(SP spin) throws KSPException {
		SP spout = new SP();
		String sqlStr = generateSQLString();

		String tempDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
		Date yesterday = MKKDateTimeUtil.addDays(-1).getTime();
		int recordSize = 0;

		String fileUniqueName = MKKDateTimeUtil.formatAsMKKDate(yesterday) + "2359" + TM61_FILE_EXTENSION;
		String fileName = "TM61_" + fileUniqueName;
		String zipFileDestination = tempDir + fileName;

		try (FileOutputStream fos = new FileOutputStream(zipFileDestination)) {

			Session session = HibernateUtil.getSession();

			String detClassCodeGeneralParam = CacheUtil.getGeneralParamByKeyCode("TM61_DET_CLASS_CODE_PARAMS", "").getKeyValue();
			List<String> detClassCodeGeneralParamList = Arrays.asList(detClassCodeGeneralParam.split(","));

			@SuppressWarnings("unchecked")
			NativeQuery<Object[]> query = session.createNativeQuery(sqlStr);
			query.setParameterList("detClassCodeGeneralParamList", detClassCodeGeneralParamList);
			query.setParameter("yesterday", yesterday);
			List<Object[]> list = query.getResultList();

			String exchCode = null;
			String groupCode = null;
			String str = null;
			BigDecimal totalAmount = new BigDecimal(0);
			StringBuilder csvStr = new StringBuilder();

			for (Object[] listItem : list) {
				
				if ((exchCode != null && !StringUtils.equals(exchCode, Tools.defaultEmptyIfNull(listItem[0]))) || (groupCode != null && !StringUtils.equals(groupCode, Tools.defaultEmptyIfNull(listItem[1])))) {
					str = exchCode + "," + groupCode + ",TOPLAM," + totalAmount + "\n" + Tools.defaultEmptyIfNull(listItem[0]);
					totalAmount = new BigDecimal(0);
				}
				else {
					str = Tools.defaultEmptyIfNull(listItem[0]);
				}

				csvStr.append(str);

				for (int j = 1; j < 4; j++)
					csvStr.append("," + Tools.defaultEmptyIfNull(listItem[j]));

				csvStr.append("\n");

				totalAmount = totalAmount.add(new BigDecimal(Tools.defaultEmptyIfNull(listItem[3])));
				exchCode = Tools.defaultEmptyIfNull(listItem[0]);
				groupCode = Tools.defaultEmptyIfNull(listItem[1]);
			}

			str = exchCode + "," + groupCode + ",TOPLAM," + totalAmount + "\r" + "\n";
			csvStr.append(str);
			
			recordSize = list.size();
			
			byte[] b = csvStr.toString().getBytes(StandardCharsets.UTF_8);
			fos.write(b);
			fos.flush();

			session.flush();

			spout.put(PARAM_KEY_FULL_PATH, zipFileDestination);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, recordSize);
		}

		return spout;
	}

	public static String generateSQLString() {
		StringBuilder sqlStr = new StringBuilder();
		String sqlHint = CacheUtil.getGeneralParamByKeyCode("XB_TM61_HINT", "").getKeyValue();
		String sqlHint3 = CacheUtil.getGeneralParamByKeyCode("XB_TM61_HINT3", "").getKeyValue();
		String sqlHint4 = CacheUtil.getGeneralParamByKeyCode("XB_TM61_HINT4", "").getKeyValue();
		String sqlHint5 = CacheUtil.getGeneralParamByKeyCode("XB_TM61_HINT5", "").getKeyValue();

		sqlStr.append(" SELECT exch_code borsa_kodu, group_code takas_grup_kodu, mbr_id uye_kodu,SUM (balance) bakiye ");
		sqlStr.append(" FROM (SELECT " + sqlHint3 + "  bw.exch_code exch_code, bw.group_code group_code,DECODE (cl.ch_mbr_code,NULL,mbrs.mbr_id,cl.ch_mbr_code) mbr_id,");
		sqlStr.append(" SUM (bw.balance) balance FROM (SELECT ");
		sqlStr.append(sqlHint4);
		sqlStr.append(sqlHint);
		sqlStr.append(" b.mbr_id_oid, b.csd_acc_id_oid,im.exch_code exch_code, im.group_code group_code,SUM (balance) balance");
		sqlStr.append(" FROM balances b,isins_mics im,isins i,sec_additional_defs add_def,mics mcs");
		sqlStr.append(" WHERE add_def.record_status = 'A' AND im.record_status = 'A' AND i.record_status = 'A' AND mcs.record_status = 'A'");
		sqlStr.append(" AND b.isin_mic_oid = im.objid AND b.add_def_code_oid = add_def.objid AND i.objid = im.isin_oid AND im.mic_oid = mcs.objid");
		sqlStr.append(" AND add_def.open_close_flag = 'Y' AND i.det_class_code IN ( :detClassCodeGeneralParamList ) AND mcs.mic = 'XIST' ");
		sqlStr.append(" AND b.balance > 0 AND b.bal_tarih <= :yesterday AND b.valid_until > :yesterday");
		sqlStr.append(" GROUP BY b.mbr_id_oid,b.csd_acc_id_oid,im.exch_code,im.group_code) bw, (SELECT ");
		sqlStr.append(sqlHint5);
		sqlStr.append(" aim.csd_acc_id_oid, ch_mbr_code FROM accounts accs, account_classes ac,accs_in_mbrs aim WHERE aim.record_status = 'A'");
		sqlStr.append(" AND accs.acc_class_oid = ac.objid AND aim.csd_acc_id_oid = accs.objid AND accs.record_status = 'A' AND ac.record_status = 'A'");
		sqlStr.append(" AND ac.acc_class IN ('3', '10')) cl, members mbrs, member_classes mc, member_types mt ");
		sqlStr.append(" WHERE mbrs.record_status = 'A' AND mt.record_status = 'A' AND mc.record_status = 'A' AND bw.csd_acc_id_oid = cl.csd_acc_id_oid(+)");
		sqlStr.append(" AND mbrs.mbr_type_code_oid = mt.objid AND mbrs.mbr_class_code_oid = mc.objid and mbrs.mbr_id NOT LIKE '%TEST%' and bw.mbr_id_oid = mbrs.objid AND mt.mbr_type_code != '8'");
		sqlStr.append(" AND mc.mbr_class_code != 'IH' ");
		sqlStr.append(" GROUP BY exch_code, group_code, ch_mbr_code, mbr_id)");
		sqlStr.append(" GROUP BY exch_code, group_code, mbr_id ORDER BY exch_code, group_code, mbr_id");
		return sqlStr.toString();

	}
}