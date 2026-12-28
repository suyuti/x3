/*
 * XML Type:  FinancialInstrumentAttributes8
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML FinancialInstrumentAttributes8(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class FinancialInstrumentAttributes8Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8
{
    private static final long serialVersionUID = 1L;
    
    public FinancialInstrumentAttributes8Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PLCOFLISTG$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PlcOfListg");
    private static final javax.xml.namespace.QName DAYCNTBSIS$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DayCntBsis");
    private static final javax.xml.namespace.QName REGNFORM$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "RegnForm");
    private static final javax.xml.namespace.QName PMTFRQCY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PmtFrqcy");
    private static final javax.xml.namespace.QName PMTSTS$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PmtSts");
    private static final javax.xml.namespace.QName PMTDRCTN$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PmtDrctn");
    private static final javax.xml.namespace.QName VARBLRATECHNGFRQCY$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "VarblRateChngFrqcy");
    private static final javax.xml.namespace.QName PREFTOINCM$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PrefToIncm");
    private static final javax.xml.namespace.QName CLSSFCTNTP$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ClssfctnTp");
    private static final javax.xml.namespace.QName OPTNSTYLE$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OptnStyle");
    private static final javax.xml.namespace.QName OPTNTP$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OptnTp");
    private static final javax.xml.namespace.QName DNMTNCCY$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DnmtnCcy");
    private static final javax.xml.namespace.QName CPNDT$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CpnDt");
    private static final javax.xml.namespace.QName XPRYDT$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "XpryDt");
    private static final javax.xml.namespace.QName FLTGRATEFXGDT$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FltgRateFxgDt");
    private static final javax.xml.namespace.QName MTRTYDT$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MtrtyDt");
    private static final javax.xml.namespace.QName ISSEDT$32 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "IsseDt");
    private static final javax.xml.namespace.QName NXTCLLBLDT$34 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "NxtCllblDt");
    private static final javax.xml.namespace.QName PUTBLDT$36 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PutblDt");
    private static final javax.xml.namespace.QName DTDDT$38 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DtdDt");
    private static final javax.xml.namespace.QName FRSTPMTDT$40 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FrstPmtDt");
    private static final javax.xml.namespace.QName PRVSFCTR$42 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PrvsFctr");
    private static final javax.xml.namespace.QName CURFCTR$44 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CurFctr");
    private static final javax.xml.namespace.QName NXTFCTR$46 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "NxtFctr");
    private static final javax.xml.namespace.QName INTRSTRATE$48 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "IntrstRate");
    private static final javax.xml.namespace.QName NXTINTRSTRATE$50 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "NxtIntrstRate");
    private static final javax.xml.namespace.QName INDXRATEBSIS$52 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "IndxRateBsis");
    private static final javax.xml.namespace.QName CPNATTCHDNB$54 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CpnAttchdNb");
    private static final javax.xml.namespace.QName POOLNB$56 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PoolNb");
    private static final javax.xml.namespace.QName VARBLRATEIND$58 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "VarblRateInd");
    private static final javax.xml.namespace.QName CLLBLIND$60 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CllblInd");
    private static final javax.xml.namespace.QName PUTBLIND$62 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PutblInd");
    private static final javax.xml.namespace.QName MKTORINDCTVPRIC$64 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MktOrIndctvPric");
    private static final javax.xml.namespace.QName EXRCPRIC$66 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ExrcPric");
    private static final javax.xml.namespace.QName SBCPTPRIC$68 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SbcptPric");
    private static final javax.xml.namespace.QName CONVSPRIC$70 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ConvsPric");
    private static final javax.xml.namespace.QName STRKPRIC$72 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "StrkPric");
    private static final javax.xml.namespace.QName MINNMNLQTY$74 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MinNmnlQty");
    private static final javax.xml.namespace.QName CTRCTSZ$76 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CtrctSz");
    private static final javax.xml.namespace.QName UNDRLYGFININSTRMID$78 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "UndrlygFinInstrmId");
    private static final javax.xml.namespace.QName FININSTRMATTRADDTLDTLS$80 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FinInstrmAttrAddtlDtls");
    
    
    /**
     * Gets the "PlcOfListg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5 getPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5)get_store().find_element_user(PLCOFLISTG$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PlcOfListg" element
     */
    public boolean isSetPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PLCOFLISTG$0) != 0;
        }
    }
    
    /**
     * Sets the "PlcOfListg" element
     */
    public void setPlcOfListg(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5 plcOfListg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5)get_store().find_element_user(PLCOFLISTG$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5)get_store().add_element_user(PLCOFLISTG$0);
            }
            target.set(plcOfListg);
        }
    }
    
    /**
     * Appends and returns a new empty "PlcOfListg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5 addNewPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5)get_store().add_element_user(PLCOFLISTG$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PlcOfListg" element
     */
    public void unsetPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PLCOFLISTG$0, 0);
        }
    }
    
    /**
     * Gets the "DayCntBsis" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice getDayCntBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice)get_store().find_element_user(DAYCNTBSIS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DayCntBsis" element
     */
    public boolean isSetDayCntBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DAYCNTBSIS$2) != 0;
        }
    }
    
    /**
     * Sets the "DayCntBsis" element
     */
    public void setDayCntBsis(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice dayCntBsis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice)get_store().find_element_user(DAYCNTBSIS$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice)get_store().add_element_user(DAYCNTBSIS$2);
            }
            target.set(dayCntBsis);
        }
    }
    
    /**
     * Appends and returns a new empty "DayCntBsis" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice addNewDayCntBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InterestComputationMethodFormat1Choice)get_store().add_element_user(DAYCNTBSIS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "DayCntBsis" element
     */
    public void unsetDayCntBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DAYCNTBSIS$2, 0);
        }
    }
    
    /**
     * Gets the "RegnForm" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice getRegnForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice)get_store().find_element_user(REGNFORM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RegnForm" element
     */
    public boolean isSetRegnForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGNFORM$4) != 0;
        }
    }
    
    /**
     * Sets the "RegnForm" element
     */
    public void setRegnForm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice regnForm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice)get_store().find_element_user(REGNFORM$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice)get_store().add_element_user(REGNFORM$4);
            }
            target.set(regnForm);
        }
    }
    
    /**
     * Appends and returns a new empty "RegnForm" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice addNewRegnForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FormOfSecurity2Choice)get_store().add_element_user(REGNFORM$4);
            return target;
        }
    }
    
    /**
     * Unsets the "RegnForm" element
     */
    public void unsetRegnForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGNFORM$4, 0);
        }
    }
    
    /**
     * Gets the "PmtFrqcy" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice getPmtFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice)get_store().find_element_user(PMTFRQCY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PmtFrqcy" element
     */
    public boolean isSetPmtFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTFRQCY$6) != 0;
        }
    }
    
    /**
     * Sets the "PmtFrqcy" element
     */
    public void setPmtFrqcy(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice pmtFrqcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice)get_store().find_element_user(PMTFRQCY$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice)get_store().add_element_user(PMTFRQCY$6);
            }
            target.set(pmtFrqcy);
        }
    }
    
    /**
     * Appends and returns a new empty "PmtFrqcy" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice addNewPmtFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice)get_store().add_element_user(PMTFRQCY$6);
            return target;
        }
    }
    
    /**
     * Unsets the "PmtFrqcy" element
     */
    public void unsetPmtFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTFRQCY$6, 0);
        }
    }
    
    /**
     * Gets the "PmtSts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice getPmtSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice)get_store().find_element_user(PMTSTS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PmtSts" element
     */
    public boolean isSetPmtSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTSTS$8) != 0;
        }
    }
    
    /**
     * Sets the "PmtSts" element
     */
    public void setPmtSts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice pmtSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice)get_store().find_element_user(PMTSTS$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice)get_store().add_element_user(PMTSTS$8);
            }
            target.set(pmtSts);
        }
    }
    
    /**
     * Appends and returns a new empty "PmtSts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice addNewPmtSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesPaymentStatus2Choice)get_store().add_element_user(PMTSTS$8);
            return target;
        }
    }
    
    /**
     * Unsets the "PmtSts" element
     */
    public void unsetPmtSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTSTS$8, 0);
        }
    }
    
    /**
     * Gets the "PmtDrctn" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice getPmtDrctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice)get_store().find_element_user(PMTDRCTN$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PmtDrctn" element
     */
    public boolean isSetPmtDrctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTDRCTN$10) != 0;
        }
    }
    
    /**
     * Sets the "PmtDrctn" element
     */
    public void setPmtDrctn(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice pmtDrctn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice)get_store().find_element_user(PMTDRCTN$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice)get_store().add_element_user(PMTDRCTN$10);
            }
            target.set(pmtDrctn);
        }
    }
    
    /**
     * Appends and returns a new empty "PmtDrctn" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice addNewPmtDrctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PaymentDirection2Choice)get_store().add_element_user(PMTDRCTN$10);
            return target;
        }
    }
    
    /**
     * Unsets the "PmtDrctn" element
     */
    public void unsetPmtDrctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTDRCTN$10, 0);
        }
    }
    
    /**
     * Gets the "VarblRateChngFrqcy" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice getVarblRateChngFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice)get_store().find_element_user(VARBLRATECHNGFRQCY$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "VarblRateChngFrqcy" element
     */
    public boolean isSetVarblRateChngFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VARBLRATECHNGFRQCY$12) != 0;
        }
    }
    
    /**
     * Sets the "VarblRateChngFrqcy" element
     */
    public void setVarblRateChngFrqcy(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice varblRateChngFrqcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice)get_store().find_element_user(VARBLRATECHNGFRQCY$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice)get_store().add_element_user(VARBLRATECHNGFRQCY$12);
            }
            target.set(varblRateChngFrqcy);
        }
    }
    
    /**
     * Appends and returns a new empty "VarblRateChngFrqcy" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice addNewVarblRateChngFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Frequency3Choice)get_store().add_element_user(VARBLRATECHNGFRQCY$12);
            return target;
        }
    }
    
    /**
     * Unsets the "VarblRateChngFrqcy" element
     */
    public void unsetVarblRateChngFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VARBLRATECHNGFRQCY$12, 0);
        }
    }
    
    /**
     * Gets the "PrefToIncm" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice getPrefToIncm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice)get_store().find_element_user(PREFTOINCM$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrefToIncm" element
     */
    public boolean isSetPrefToIncm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREFTOINCM$14) != 0;
        }
    }
    
    /**
     * Sets the "PrefToIncm" element
     */
    public void setPrefToIncm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice prefToIncm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice)get_store().find_element_user(PREFTOINCM$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice)get_store().add_element_user(PREFTOINCM$14);
            }
            target.set(prefToIncm);
        }
    }
    
    /**
     * Appends and returns a new empty "PrefToIncm" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice addNewPrefToIncm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PreferenceToIncome2Choice)get_store().add_element_user(PREFTOINCM$14);
            return target;
        }
    }
    
    /**
     * Unsets the "PrefToIncm" element
     */
    public void unsetPrefToIncm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREFTOINCM$14, 0);
        }
    }
    
    /**
     * Gets the "ClssfctnTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice getClssfctnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice)get_store().find_element_user(CLSSFCTNTP$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ClssfctnTp" element
     */
    public boolean isSetClssfctnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLSSFCTNTP$16) != 0;
        }
    }
    
    /**
     * Sets the "ClssfctnTp" element
     */
    public void setClssfctnTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice clssfctnTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice)get_store().find_element_user(CLSSFCTNTP$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice)get_store().add_element_user(CLSSFCTNTP$16);
            }
            target.set(clssfctnTp);
        }
    }
    
    /**
     * Appends and returns a new empty "ClssfctnTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice addNewClssfctnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ClassificationType2Choice)get_store().add_element_user(CLSSFCTNTP$16);
            return target;
        }
    }
    
    /**
     * Unsets the "ClssfctnTp" element
     */
    public void unsetClssfctnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLSSFCTNTP$16, 0);
        }
    }
    
    /**
     * Gets the "OptnStyle" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice getOptnStyle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice)get_store().find_element_user(OPTNSTYLE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OptnStyle" element
     */
    public boolean isSetOptnStyle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OPTNSTYLE$18) != 0;
        }
    }
    
    /**
     * Sets the "OptnStyle" element
     */
    public void setOptnStyle(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice optnStyle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice)get_store().find_element_user(OPTNSTYLE$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice)get_store().add_element_user(OPTNSTYLE$18);
            }
            target.set(optnStyle);
        }
    }
    
    /**
     * Appends and returns a new empty "OptnStyle" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice addNewOptnStyle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionStyle4Choice)get_store().add_element_user(OPTNSTYLE$18);
            return target;
        }
    }
    
    /**
     * Unsets the "OptnStyle" element
     */
    public void unsetOptnStyle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OPTNSTYLE$18, 0);
        }
    }
    
    /**
     * Gets the "OptnTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice getOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice)get_store().find_element_user(OPTNTP$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OptnTp" element
     */
    public boolean isSetOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OPTNTP$20) != 0;
        }
    }
    
    /**
     * Sets the "OptnTp" element
     */
    public void setOptnTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice optnTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice)get_store().find_element_user(OPTNTP$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice)get_store().add_element_user(OPTNTP$20);
            }
            target.set(optnTp);
        }
    }
    
    /**
     * Appends and returns a new empty "OptnTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice addNewOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OptionType2Choice)get_store().add_element_user(OPTNTP$20);
            return target;
        }
    }
    
    /**
     * Unsets the "OptnTp" element
     */
    public void unsetOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OPTNTP$20, 0);
        }
    }
    
    /**
     * Gets the "DnmtnCcy" element
     */
    public java.lang.String getDnmtnCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCCY$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DnmtnCcy" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyCode xgetDnmtnCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyCode)get_store().find_element_user(DNMTNCCY$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "DnmtnCcy" element
     */
    public boolean isSetDnmtnCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DNMTNCCY$22) != 0;
        }
    }
    
    /**
     * Sets the "DnmtnCcy" element
     */
    public void setDnmtnCcy(java.lang.String dnmtnCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCCY$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DNMTNCCY$22);
            }
            target.setStringValue(dnmtnCcy);
        }
    }
    
    /**
     * Sets (as xml) the "DnmtnCcy" element
     */
    public void xsetDnmtnCcy(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyCode dnmtnCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyCode)get_store().find_element_user(DNMTNCCY$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyCode)get_store().add_element_user(DNMTNCCY$22);
            }
            target.set(dnmtnCcy);
        }
    }
    
    /**
     * Unsets the "DnmtnCcy" element
     */
    public void unsetDnmtnCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DNMTNCCY$22, 0);
        }
    }
    
    /**
     * Gets the "CpnDt" element
     */
    public java.util.Calendar getCpnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CPNDT$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "CpnDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetCpnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(CPNDT$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "CpnDt" element
     */
    public boolean isSetCpnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CPNDT$24) != 0;
        }
    }
    
    /**
     * Sets the "CpnDt" element
     */
    public void setCpnDt(java.util.Calendar cpnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CPNDT$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CPNDT$24);
            }
            target.setCalendarValue(cpnDt);
        }
    }
    
    /**
     * Sets (as xml) the "CpnDt" element
     */
    public void xsetCpnDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate cpnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(CPNDT$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(CPNDT$24);
            }
            target.set(cpnDt);
        }
    }
    
    /**
     * Unsets the "CpnDt" element
     */
    public void unsetCpnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CPNDT$24, 0);
        }
    }
    
    /**
     * Gets the "XpryDt" element
     */
    public java.util.Calendar getXpryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(XPRYDT$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "XpryDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetXpryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(XPRYDT$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "XpryDt" element
     */
    public boolean isSetXpryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(XPRYDT$26) != 0;
        }
    }
    
    /**
     * Sets the "XpryDt" element
     */
    public void setXpryDt(java.util.Calendar xpryDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(XPRYDT$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(XPRYDT$26);
            }
            target.setCalendarValue(xpryDt);
        }
    }
    
    /**
     * Sets (as xml) the "XpryDt" element
     */
    public void xsetXpryDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xpryDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(XPRYDT$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(XPRYDT$26);
            }
            target.set(xpryDt);
        }
    }
    
    /**
     * Unsets the "XpryDt" element
     */
    public void unsetXpryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(XPRYDT$26, 0);
        }
    }
    
    /**
     * Gets the "FltgRateFxgDt" element
     */
    public java.util.Calendar getFltgRateFxgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTGRATEFXGDT$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FltgRateFxgDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetFltgRateFxgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(FLTGRATEFXGDT$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "FltgRateFxgDt" element
     */
    public boolean isSetFltgRateFxgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FLTGRATEFXGDT$28) != 0;
        }
    }
    
    /**
     * Sets the "FltgRateFxgDt" element
     */
    public void setFltgRateFxgDt(java.util.Calendar fltgRateFxgDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTGRATEFXGDT$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLTGRATEFXGDT$28);
            }
            target.setCalendarValue(fltgRateFxgDt);
        }
    }
    
    /**
     * Sets (as xml) the "FltgRateFxgDt" element
     */
    public void xsetFltgRateFxgDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate fltgRateFxgDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(FLTGRATEFXGDT$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(FLTGRATEFXGDT$28);
            }
            target.set(fltgRateFxgDt);
        }
    }
    
    /**
     * Unsets the "FltgRateFxgDt" element
     */
    public void unsetFltgRateFxgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FLTGRATEFXGDT$28, 0);
        }
    }
    
    /**
     * Gets the "MtrtyDt" element
     */
    public java.util.Calendar getMtrtyDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MTRTYDT$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "MtrtyDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetMtrtyDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(MTRTYDT$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "MtrtyDt" element
     */
    public boolean isSetMtrtyDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MTRTYDT$30) != 0;
        }
    }
    
    /**
     * Sets the "MtrtyDt" element
     */
    public void setMtrtyDt(java.util.Calendar mtrtyDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MTRTYDT$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MTRTYDT$30);
            }
            target.setCalendarValue(mtrtyDt);
        }
    }
    
    /**
     * Sets (as xml) the "MtrtyDt" element
     */
    public void xsetMtrtyDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate mtrtyDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(MTRTYDT$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(MTRTYDT$30);
            }
            target.set(mtrtyDt);
        }
    }
    
    /**
     * Unsets the "MtrtyDt" element
     */
    public void unsetMtrtyDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MTRTYDT$30, 0);
        }
    }
    
    /**
     * Gets the "IsseDt" element
     */
    public java.util.Calendar getIsseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSEDT$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsseDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetIsseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(ISSEDT$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "IsseDt" element
     */
    public boolean isSetIsseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSEDT$32) != 0;
        }
    }
    
    /**
     * Sets the "IsseDt" element
     */
    public void setIsseDt(java.util.Calendar isseDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSEDT$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSEDT$32);
            }
            target.setCalendarValue(isseDt);
        }
    }
    
    /**
     * Sets (as xml) the "IsseDt" element
     */
    public void xsetIsseDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate isseDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(ISSEDT$32, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(ISSEDT$32);
            }
            target.set(isseDt);
        }
    }
    
    /**
     * Unsets the "IsseDt" element
     */
    public void unsetIsseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSEDT$32, 0);
        }
    }
    
    /**
     * Gets the "NxtCllblDt" element
     */
    public java.util.Calendar getNxtCllblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTCLLBLDT$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "NxtCllblDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetNxtCllblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(NXTCLLBLDT$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "NxtCllblDt" element
     */
    public boolean isSetNxtCllblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NXTCLLBLDT$34) != 0;
        }
    }
    
    /**
     * Sets the "NxtCllblDt" element
     */
    public void setNxtCllblDt(java.util.Calendar nxtCllblDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTCLLBLDT$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NXTCLLBLDT$34);
            }
            target.setCalendarValue(nxtCllblDt);
        }
    }
    
    /**
     * Sets (as xml) the "NxtCllblDt" element
     */
    public void xsetNxtCllblDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate nxtCllblDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(NXTCLLBLDT$34, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(NXTCLLBLDT$34);
            }
            target.set(nxtCllblDt);
        }
    }
    
    /**
     * Unsets the "NxtCllblDt" element
     */
    public void unsetNxtCllblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NXTCLLBLDT$34, 0);
        }
    }
    
    /**
     * Gets the "PutblDt" element
     */
    public java.util.Calendar getPutblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUTBLDT$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PutblDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetPutblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(PUTBLDT$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "PutblDt" element
     */
    public boolean isSetPutblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PUTBLDT$36) != 0;
        }
    }
    
    /**
     * Sets the "PutblDt" element
     */
    public void setPutblDt(java.util.Calendar putblDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUTBLDT$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PUTBLDT$36);
            }
            target.setCalendarValue(putblDt);
        }
    }
    
    /**
     * Sets (as xml) the "PutblDt" element
     */
    public void xsetPutblDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate putblDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(PUTBLDT$36, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(PUTBLDT$36);
            }
            target.set(putblDt);
        }
    }
    
    /**
     * Unsets the "PutblDt" element
     */
    public void unsetPutblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PUTBLDT$36, 0);
        }
    }
    
    /**
     * Gets the "DtdDt" element
     */
    public java.util.Calendar getDtdDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTDDT$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DtdDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetDtdDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(DTDDT$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "DtdDt" element
     */
    public boolean isSetDtdDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTDDT$38) != 0;
        }
    }
    
    /**
     * Sets the "DtdDt" element
     */
    public void setDtdDt(java.util.Calendar dtdDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTDDT$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DTDDT$38);
            }
            target.setCalendarValue(dtdDt);
        }
    }
    
    /**
     * Sets (as xml) the "DtdDt" element
     */
    public void xsetDtdDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate dtdDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(DTDDT$38, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(DTDDT$38);
            }
            target.set(dtdDt);
        }
    }
    
    /**
     * Unsets the "DtdDt" element
     */
    public void unsetDtdDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTDDT$38, 0);
        }
    }
    
    /**
     * Gets the "FrstPmtDt" element
     */
    public java.util.Calendar getFrstPmtDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRSTPMTDT$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FrstPmtDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetFrstPmtDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(FRSTPMTDT$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "FrstPmtDt" element
     */
    public boolean isSetFrstPmtDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FRSTPMTDT$40) != 0;
        }
    }
    
    /**
     * Sets the "FrstPmtDt" element
     */
    public void setFrstPmtDt(java.util.Calendar frstPmtDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRSTPMTDT$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRSTPMTDT$40);
            }
            target.setCalendarValue(frstPmtDt);
        }
    }
    
    /**
     * Sets (as xml) the "FrstPmtDt" element
     */
    public void xsetFrstPmtDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate frstPmtDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(FRSTPMTDT$40, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(FRSTPMTDT$40);
            }
            target.set(frstPmtDt);
        }
    }
    
    /**
     * Unsets the "FrstPmtDt" element
     */
    public void unsetFrstPmtDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FRSTPMTDT$40, 0);
        }
    }
    
    /**
     * Gets the "PrvsFctr" element
     */
    public java.math.BigDecimal getPrvsFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVSFCTR$42, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrvsFctr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate xgetPrvsFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().find_element_user(PRVSFCTR$42, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrvsFctr" element
     */
    public boolean isSetPrvsFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRVSFCTR$42) != 0;
        }
    }
    
    /**
     * Sets the "PrvsFctr" element
     */
    public void setPrvsFctr(java.math.BigDecimal prvsFctr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVSFCTR$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRVSFCTR$42);
            }
            target.setBigDecimalValue(prvsFctr);
        }
    }
    
    /**
     * Sets (as xml) the "PrvsFctr" element
     */
    public void xsetPrvsFctr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate prvsFctr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().find_element_user(PRVSFCTR$42, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().add_element_user(PRVSFCTR$42);
            }
            target.set(prvsFctr);
        }
    }
    
    /**
     * Unsets the "PrvsFctr" element
     */
    public void unsetPrvsFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRVSFCTR$42, 0);
        }
    }
    
    /**
     * Gets the "CurFctr" element
     */
    public java.math.BigDecimal getCurFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURFCTR$44, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurFctr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate xgetCurFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().find_element_user(CURFCTR$44, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurFctr" element
     */
    public boolean isSetCurFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURFCTR$44) != 0;
        }
    }
    
    /**
     * Sets the "CurFctr" element
     */
    public void setCurFctr(java.math.BigDecimal curFctr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURFCTR$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURFCTR$44);
            }
            target.setBigDecimalValue(curFctr);
        }
    }
    
    /**
     * Sets (as xml) the "CurFctr" element
     */
    public void xsetCurFctr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate curFctr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().find_element_user(CURFCTR$44, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().add_element_user(CURFCTR$44);
            }
            target.set(curFctr);
        }
    }
    
    /**
     * Unsets the "CurFctr" element
     */
    public void unsetCurFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURFCTR$44, 0);
        }
    }
    
    /**
     * Gets the "NxtFctr" element
     */
    public java.math.BigDecimal getNxtFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTFCTR$46, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "NxtFctr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate xgetNxtFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().find_element_user(NXTFCTR$46, 0);
            return target;
        }
    }
    
    /**
     * True if has "NxtFctr" element
     */
    public boolean isSetNxtFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NXTFCTR$46) != 0;
        }
    }
    
    /**
     * Sets the "NxtFctr" element
     */
    public void setNxtFctr(java.math.BigDecimal nxtFctr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTFCTR$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NXTFCTR$46);
            }
            target.setBigDecimalValue(nxtFctr);
        }
    }
    
    /**
     * Sets (as xml) the "NxtFctr" element
     */
    public void xsetNxtFctr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate nxtFctr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().find_element_user(NXTFCTR$46, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().add_element_user(NXTFCTR$46);
            }
            target.set(nxtFctr);
        }
    }
    
    /**
     * Unsets the "NxtFctr" element
     */
    public void unsetNxtFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NXTFCTR$46, 0);
        }
    }
    
    /**
     * Gets the "IntrstRate" element
     */
    public java.math.BigDecimal getIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRSTRATE$48, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntrstRate" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate xgetIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().find_element_user(INTRSTRATE$48, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntrstRate" element
     */
    public boolean isSetIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRSTRATE$48) != 0;
        }
    }
    
    /**
     * Sets the "IntrstRate" element
     */
    public void setIntrstRate(java.math.BigDecimal intrstRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRSTRATE$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRSTRATE$48);
            }
            target.setBigDecimalValue(intrstRate);
        }
    }
    
    /**
     * Sets (as xml) the "IntrstRate" element
     */
    public void xsetIntrstRate(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate intrstRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().find_element_user(INTRSTRATE$48, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().add_element_user(INTRSTRATE$48);
            }
            target.set(intrstRate);
        }
    }
    
    /**
     * Unsets the "IntrstRate" element
     */
    public void unsetIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRSTRATE$48, 0);
        }
    }
    
    /**
     * Gets the "NxtIntrstRate" element
     */
    public java.math.BigDecimal getNxtIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTINTRSTRATE$50, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "NxtIntrstRate" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate xgetNxtIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().find_element_user(NXTINTRSTRATE$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "NxtIntrstRate" element
     */
    public boolean isSetNxtIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NXTINTRSTRATE$50) != 0;
        }
    }
    
    /**
     * Sets the "NxtIntrstRate" element
     */
    public void setNxtIntrstRate(java.math.BigDecimal nxtIntrstRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTINTRSTRATE$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NXTINTRSTRATE$50);
            }
            target.setBigDecimalValue(nxtIntrstRate);
        }
    }
    
    /**
     * Sets (as xml) the "NxtIntrstRate" element
     */
    public void xsetNxtIntrstRate(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate nxtIntrstRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().find_element_user(NXTINTRSTRATE$50, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().add_element_user(NXTINTRSTRATE$50);
            }
            target.set(nxtIntrstRate);
        }
    }
    
    /**
     * Unsets the "NxtIntrstRate" element
     */
    public void unsetNxtIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NXTINTRSTRATE$50, 0);
        }
    }
    
    /**
     * Gets the "IndxRateBsis" element
     */
    public java.math.BigDecimal getIndxRateBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INDXRATEBSIS$52, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "IndxRateBsis" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate xgetIndxRateBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().find_element_user(INDXRATEBSIS$52, 0);
            return target;
        }
    }
    
    /**
     * True if has "IndxRateBsis" element
     */
    public boolean isSetIndxRateBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INDXRATEBSIS$52) != 0;
        }
    }
    
    /**
     * Sets the "IndxRateBsis" element
     */
    public void setIndxRateBsis(java.math.BigDecimal indxRateBsis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INDXRATEBSIS$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INDXRATEBSIS$52);
            }
            target.setBigDecimalValue(indxRateBsis);
        }
    }
    
    /**
     * Sets (as xml) the "IndxRateBsis" element
     */
    public void xsetIndxRateBsis(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate indxRateBsis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().find_element_user(INDXRATEBSIS$52, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().add_element_user(INDXRATEBSIS$52);
            }
            target.set(indxRateBsis);
        }
    }
    
    /**
     * Unsets the "IndxRateBsis" element
     */
    public void unsetIndxRateBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INDXRATEBSIS$52, 0);
        }
    }
    
    /**
     * Gets the "CpnAttchdNb" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice getCpnAttchdNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().find_element_user(CPNATTCHDNB$54, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CpnAttchdNb" element
     */
    public boolean isSetCpnAttchdNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CPNATTCHDNB$54) != 0;
        }
    }
    
    /**
     * Sets the "CpnAttchdNb" element
     */
    public void setCpnAttchdNb(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice cpnAttchdNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().find_element_user(CPNATTCHDNB$54, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().add_element_user(CPNATTCHDNB$54);
            }
            target.set(cpnAttchdNb);
        }
    }
    
    /**
     * Appends and returns a new empty "CpnAttchdNb" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice addNewCpnAttchdNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().add_element_user(CPNATTCHDNB$54);
            return target;
        }
    }
    
    /**
     * Unsets the "CpnAttchdNb" element
     */
    public void unsetCpnAttchdNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CPNATTCHDNB$54, 0);
        }
    }
    
    /**
     * Gets the "PoolNb" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice getPoolNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().find_element_user(POOLNB$56, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PoolNb" element
     */
    public boolean isSetPoolNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POOLNB$56) != 0;
        }
    }
    
    /**
     * Sets the "PoolNb" element
     */
    public void setPoolNb(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice poolNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().find_element_user(POOLNB$56, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().add_element_user(POOLNB$56);
            }
            target.set(poolNb);
        }
    }
    
    /**
     * Appends and returns a new empty "PoolNb" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice addNewPoolNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().add_element_user(POOLNB$56);
            return target;
        }
    }
    
    /**
     * Unsets the "PoolNb" element
     */
    public void unsetPoolNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POOLNB$56, 0);
        }
    }
    
    /**
     * Gets the "VarblRateInd" element
     */
    public boolean getVarblRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VARBLRATEIND$58, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "VarblRateInd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetVarblRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(VARBLRATEIND$58, 0);
            return target;
        }
    }
    
    /**
     * True if has "VarblRateInd" element
     */
    public boolean isSetVarblRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VARBLRATEIND$58) != 0;
        }
    }
    
    /**
     * Sets the "VarblRateInd" element
     */
    public void setVarblRateInd(boolean varblRateInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VARBLRATEIND$58, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VARBLRATEIND$58);
            }
            target.setBooleanValue(varblRateInd);
        }
    }
    
    /**
     * Sets (as xml) the "VarblRateInd" element
     */
    public void xsetVarblRateInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator varblRateInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(VARBLRATEIND$58, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(VARBLRATEIND$58);
            }
            target.set(varblRateInd);
        }
    }
    
    /**
     * Unsets the "VarblRateInd" element
     */
    public void unsetVarblRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VARBLRATEIND$58, 0);
        }
    }
    
    /**
     * Gets the "CllblInd" element
     */
    public boolean getCllblInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLLBLIND$60, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CllblInd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetCllblInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(CLLBLIND$60, 0);
            return target;
        }
    }
    
    /**
     * True if has "CllblInd" element
     */
    public boolean isSetCllblInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLLBLIND$60) != 0;
        }
    }
    
    /**
     * Sets the "CllblInd" element
     */
    public void setCllblInd(boolean cllblInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLLBLIND$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLLBLIND$60);
            }
            target.setBooleanValue(cllblInd);
        }
    }
    
    /**
     * Sets (as xml) the "CllblInd" element
     */
    public void xsetCllblInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator cllblInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(CLLBLIND$60, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(CLLBLIND$60);
            }
            target.set(cllblInd);
        }
    }
    
    /**
     * Unsets the "CllblInd" element
     */
    public void unsetCllblInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLLBLIND$60, 0);
        }
    }
    
    /**
     * Gets the "PutblInd" element
     */
    public boolean getPutblInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUTBLIND$62, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "PutblInd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetPutblInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(PUTBLIND$62, 0);
            return target;
        }
    }
    
    /**
     * True if has "PutblInd" element
     */
    public boolean isSetPutblInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PUTBLIND$62) != 0;
        }
    }
    
    /**
     * Sets the "PutblInd" element
     */
    public void setPutblInd(boolean putblInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUTBLIND$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PUTBLIND$62);
            }
            target.setBooleanValue(putblInd);
        }
    }
    
    /**
     * Sets (as xml) the "PutblInd" element
     */
    public void xsetPutblInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator putblInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(PUTBLIND$62, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(PUTBLIND$62);
            }
            target.set(putblInd);
        }
    }
    
    /**
     * Unsets the "PutblInd" element
     */
    public void unsetPutblInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PUTBLIND$62, 0);
        }
    }
    
    /**
     * Gets the "MktOrIndctvPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice getMktOrIndctvPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice)get_store().find_element_user(MKTORINDCTVPRIC$64, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MktOrIndctvPric" element
     */
    public boolean isSetMktOrIndctvPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTORINDCTVPRIC$64) != 0;
        }
    }
    
    /**
     * Sets the "MktOrIndctvPric" element
     */
    public void setMktOrIndctvPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice mktOrIndctvPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice)get_store().find_element_user(MKTORINDCTVPRIC$64, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice)get_store().add_element_user(MKTORINDCTVPRIC$64);
            }
            target.set(mktOrIndctvPric);
        }
    }
    
    /**
     * Appends and returns a new empty "MktOrIndctvPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice addNewMktOrIndctvPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice)get_store().add_element_user(MKTORINDCTVPRIC$64);
            return target;
        }
    }
    
    /**
     * Unsets the "MktOrIndctvPric" element
     */
    public void unsetMktOrIndctvPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTORINDCTVPRIC$64, 0);
        }
    }
    
    /**
     * Gets the "ExrcPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 getExrcPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(EXRCPRIC$66, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ExrcPric" element
     */
    public boolean isSetExrcPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXRCPRIC$66) != 0;
        }
    }
    
    /**
     * Sets the "ExrcPric" element
     */
    public void setExrcPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 exrcPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(EXRCPRIC$66, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(EXRCPRIC$66);
            }
            target.set(exrcPric);
        }
    }
    
    /**
     * Appends and returns a new empty "ExrcPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 addNewExrcPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(EXRCPRIC$66);
            return target;
        }
    }
    
    /**
     * Unsets the "ExrcPric" element
     */
    public void unsetExrcPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXRCPRIC$66, 0);
        }
    }
    
    /**
     * Gets the "SbcptPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 getSbcptPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(SBCPTPRIC$68, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SbcptPric" element
     */
    public boolean isSetSbcptPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SBCPTPRIC$68) != 0;
        }
    }
    
    /**
     * Sets the "SbcptPric" element
     */
    public void setSbcptPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 sbcptPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(SBCPTPRIC$68, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(SBCPTPRIC$68);
            }
            target.set(sbcptPric);
        }
    }
    
    /**
     * Appends and returns a new empty "SbcptPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 addNewSbcptPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(SBCPTPRIC$68);
            return target;
        }
    }
    
    /**
     * Unsets the "SbcptPric" element
     */
    public void unsetSbcptPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SBCPTPRIC$68, 0);
        }
    }
    
    /**
     * Gets the "ConvsPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 getConvsPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(CONVSPRIC$70, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ConvsPric" element
     */
    public boolean isSetConvsPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONVSPRIC$70) != 0;
        }
    }
    
    /**
     * Sets the "ConvsPric" element
     */
    public void setConvsPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 convsPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(CONVSPRIC$70, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(CONVSPRIC$70);
            }
            target.set(convsPric);
        }
    }
    
    /**
     * Appends and returns a new empty "ConvsPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 addNewConvsPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(CONVSPRIC$70);
            return target;
        }
    }
    
    /**
     * Unsets the "ConvsPric" element
     */
    public void unsetConvsPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONVSPRIC$70, 0);
        }
    }
    
    /**
     * Gets the "StrkPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 getStrkPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(STRKPRIC$72, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StrkPric" element
     */
    public boolean isSetStrkPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STRKPRIC$72) != 0;
        }
    }
    
    /**
     * Sets the "StrkPric" element
     */
    public void setStrkPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 strkPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(STRKPRIC$72, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(STRKPRIC$72);
            }
            target.set(strkPric);
        }
    }
    
    /**
     * Appends and returns a new empty "StrkPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 addNewStrkPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(STRKPRIC$72);
            return target;
        }
    }
    
    /**
     * Unsets the "StrkPric" element
     */
    public void unsetStrkPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STRKPRIC$72, 0);
        }
    }
    
    /**
     * Gets the "MinNmnlQty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice getMinNmnlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().find_element_user(MINNMNLQTY$74, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MinNmnlQty" element
     */
    public boolean isSetMinNmnlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MINNMNLQTY$74) != 0;
        }
    }
    
    /**
     * Sets the "MinNmnlQty" element
     */
    public void setMinNmnlQty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice minNmnlQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().find_element_user(MINNMNLQTY$74, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().add_element_user(MINNMNLQTY$74);
            }
            target.set(minNmnlQty);
        }
    }
    
    /**
     * Appends and returns a new empty "MinNmnlQty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice addNewMinNmnlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().add_element_user(MINNMNLQTY$74);
            return target;
        }
    }
    
    /**
     * Unsets the "MinNmnlQty" element
     */
    public void unsetMinNmnlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MINNMNLQTY$74, 0);
        }
    }
    
    /**
     * Gets the "CtrctSz" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice getCtrctSz()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().find_element_user(CTRCTSZ$76, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CtrctSz" element
     */
    public boolean isSetCtrctSz()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CTRCTSZ$76) != 0;
        }
    }
    
    /**
     * Sets the "CtrctSz" element
     */
    public void setCtrctSz(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice ctrctSz)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().find_element_user(CTRCTSZ$76, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().add_element_user(CTRCTSZ$76);
            }
            target.set(ctrctSz);
        }
    }
    
    /**
     * Appends and returns a new empty "CtrctSz" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice addNewCtrctSz()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().add_element_user(CTRCTSZ$76);
            return target;
        }
    }
    
    /**
     * Unsets the "CtrctSz" element
     */
    public void unsetCtrctSz()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CTRCTSZ$76, 0);
        }
    }
    
    /**
     * Gets array of all "UndrlygFinInstrmId" elements
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11[] getUndrlygFinInstrmIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(UNDRLYGFININSTRMID$78, targetList);
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11[] result = new tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "UndrlygFinInstrmId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 getUndrlygFinInstrmIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11)get_store().find_element_user(UNDRLYGFININSTRMID$78, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "UndrlygFinInstrmId" element
     */
    public int sizeOfUndrlygFinInstrmIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UNDRLYGFININSTRMID$78);
        }
    }
    
    /**
     * Sets array of all "UndrlygFinInstrmId" element
     */
    public void setUndrlygFinInstrmIdArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11[] undrlygFinInstrmIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(undrlygFinInstrmIdArray, UNDRLYGFININSTRMID$78);
        }
    }
    
    /**
     * Sets ith "UndrlygFinInstrmId" element
     */
    public void setUndrlygFinInstrmIdArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 undrlygFinInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11)get_store().find_element_user(UNDRLYGFININSTRMID$78, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(undrlygFinInstrmId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "UndrlygFinInstrmId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 insertNewUndrlygFinInstrmId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11)get_store().insert_element_user(UNDRLYGFININSTRMID$78, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "UndrlygFinInstrmId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 addNewUndrlygFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11)get_store().add_element_user(UNDRLYGFININSTRMID$78);
            return target;
        }
    }
    
    /**
     * Removes the ith "UndrlygFinInstrmId" element
     */
    public void removeUndrlygFinInstrmId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UNDRLYGFININSTRMID$78, i);
        }
    }
    
    /**
     * Gets the "FinInstrmAttrAddtlDtls" element
     */
    public java.lang.String getFinInstrmAttrAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FININSTRMATTRADDTLDTLS$80, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FinInstrmAttrAddtlDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text xgetFinInstrmAttrAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(FININSTRMATTRADDTLDTLS$80, 0);
            return target;
        }
    }
    
    /**
     * True if has "FinInstrmAttrAddtlDtls" element
     */
    public boolean isSetFinInstrmAttrAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FININSTRMATTRADDTLDTLS$80) != 0;
        }
    }
    
    /**
     * Sets the "FinInstrmAttrAddtlDtls" element
     */
    public void setFinInstrmAttrAddtlDtls(java.lang.String finInstrmAttrAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FININSTRMATTRADDTLDTLS$80, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FININSTRMATTRADDTLDTLS$80);
            }
            target.setStringValue(finInstrmAttrAddtlDtls);
        }
    }
    
    /**
     * Sets (as xml) the "FinInstrmAttrAddtlDtls" element
     */
    public void xsetFinInstrmAttrAddtlDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text finInstrmAttrAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(FININSTRMATTRADDTLDTLS$80, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().add_element_user(FININSTRMATTRADDTLDTLS$80);
            }
            target.set(finInstrmAttrAddtlDtls);
        }
    }
    
    /**
     * Unsets the "FinInstrmAttrAddtlDtls" element
     */
    public void unsetFinInstrmAttrAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FININSTRMATTRADDTLDTLS$80, 0);
        }
    }
}
