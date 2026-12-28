/*
 * XML Type:  SecuritiesFinancingTransactionDetails9
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML SecuritiesFinancingTransactionDetails9(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class SecuritiesFinancingTransactionDetails9Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesFinancingTransactionDetails9Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESFINCGTRADID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SctiesFincgTradId");
    private static final javax.xml.namespace.QName CLSGLEGID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "ClsgLegId");
    private static final javax.xml.namespace.QName TERMNTNDT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TermntnDt");
    private static final javax.xml.namespace.QName RATETP$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "RateTp");
    private static final javax.xml.namespace.QName LGLFRMWK$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "LglFrmwk");
    private static final javax.xml.namespace.QName MTRTYDTMOD$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "MtrtyDtMod");
    private static final javax.xml.namespace.QName INTRSTPMT$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "IntrstPmt");
    private static final javax.xml.namespace.QName VARBLRATESPPRT$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "VarblRateSpprt");
    private static final javax.xml.namespace.QName RPRATE$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "RpRate");
    private static final javax.xml.namespace.QName TXCALLDELY$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TxCallDely");
    private static final javax.xml.namespace.QName ACRDINTRSTAMT$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "AcrdIntrstAmt");
    private static final javax.xml.namespace.QName TERMNTNTXAMT$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TermntnTxAmt");
    private static final javax.xml.namespace.QName SCNDLEGNRRTV$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "ScndLegNrrtv");
    
    
    /**
     * Gets the "SctiesFincgTradId" element
     */
    public java.lang.String getSctiesFincgTradId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESFINCGTRADID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesFincgTradId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text xgetSctiesFincgTradId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESFINCGTRADID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "SctiesFincgTradId" element
     */
    public boolean isSetSctiesFincgTradId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESFINCGTRADID$0) != 0;
        }
    }
    
    /**
     * Sets the "SctiesFincgTradId" element
     */
    public void setSctiesFincgTradId(java.lang.String sctiesFincgTradId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESFINCGTRADID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESFINCGTRADID$0);
            }
            target.setStringValue(sctiesFincgTradId);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesFincgTradId" element
     */
    public void xsetSctiesFincgTradId(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text sctiesFincgTradId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESFINCGTRADID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(SCTIESFINCGTRADID$0);
            }
            target.set(sctiesFincgTradId);
        }
    }
    
    /**
     * Unsets the "SctiesFincgTradId" element
     */
    public void unsetSctiesFincgTradId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESFINCGTRADID$0, 0);
        }
    }
    
    /**
     * Gets the "ClsgLegId" element
     */
    public java.lang.String getClsgLegId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLSGLEGID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClsgLegId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text xgetClsgLegId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CLSGLEGID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClsgLegId" element
     */
    public boolean isSetClsgLegId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLSGLEGID$2) != 0;
        }
    }
    
    /**
     * Sets the "ClsgLegId" element
     */
    public void setClsgLegId(java.lang.String clsgLegId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLSGLEGID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLSGLEGID$2);
            }
            target.setStringValue(clsgLegId);
        }
    }
    
    /**
     * Sets (as xml) the "ClsgLegId" element
     */
    public void xsetClsgLegId(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text clsgLegId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CLSGLEGID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(CLSGLEGID$2);
            }
            target.set(clsgLegId);
        }
    }
    
    /**
     * Unsets the "ClsgLegId" element
     */
    public void unsetClsgLegId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLSGLEGID$2, 0);
        }
    }
    
    /**
     * Gets the "TermntnDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice getTermntnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice)get_store().find_element_user(TERMNTNDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TermntnDt" element
     */
    public boolean isSetTermntnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TERMNTNDT$4) != 0;
        }
    }
    
    /**
     * Sets the "TermntnDt" element
     */
    public void setTermntnDt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice termntnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice)get_store().find_element_user(TERMNTNDT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice)get_store().add_element_user(TERMNTNDT$4);
            }
            target.set(termntnDt);
        }
    }
    
    /**
     * Appends and returns a new empty "TermntnDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice addNewTermntnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice)get_store().add_element_user(TERMNTNDT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "TermntnDt" element
     */
    public void unsetTermntnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TERMNTNDT$4, 0);
        }
    }
    
    /**
     * Gets the "RateTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice getRateTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice)get_store().find_element_user(RATETP$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RateTp" element
     */
    public boolean isSetRateTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATETP$6) != 0;
        }
    }
    
    /**
     * Sets the "RateTp" element
     */
    public void setRateTp(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice rateTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice)get_store().find_element_user(RATETP$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice)get_store().add_element_user(RATETP$6);
            }
            target.set(rateTp);
        }
    }
    
    /**
     * Appends and returns a new empty "RateTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice addNewRateTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice)get_store().add_element_user(RATETP$6);
            return target;
        }
    }
    
    /**
     * Unsets the "RateTp" element
     */
    public void unsetRateTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATETP$6, 0);
        }
    }
    
    /**
     * Gets the "LglFrmwk" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice getLglFrmwk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice)get_store().find_element_user(LGLFRMWK$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LglFrmwk" element
     */
    public boolean isSetLglFrmwk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LGLFRMWK$8) != 0;
        }
    }
    
    /**
     * Sets the "LglFrmwk" element
     */
    public void setLglFrmwk(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice lglFrmwk)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice)get_store().find_element_user(LGLFRMWK$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice)get_store().add_element_user(LGLFRMWK$8);
            }
            target.set(lglFrmwk);
        }
    }
    
    /**
     * Appends and returns a new empty "LglFrmwk" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice addNewLglFrmwk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice)get_store().add_element_user(LGLFRMWK$8);
            return target;
        }
    }
    
    /**
     * Unsets the "LglFrmwk" element
     */
    public void unsetLglFrmwk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LGLFRMWK$8, 0);
        }
    }
    
    /**
     * Gets the "MtrtyDtMod" element
     */
    public boolean getMtrtyDtMod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MTRTYDTMOD$10, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "MtrtyDtMod" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator xgetMtrtyDtMod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator)get_store().find_element_user(MTRTYDTMOD$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "MtrtyDtMod" element
     */
    public boolean isSetMtrtyDtMod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MTRTYDTMOD$10) != 0;
        }
    }
    
    /**
     * Sets the "MtrtyDtMod" element
     */
    public void setMtrtyDtMod(boolean mtrtyDtMod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MTRTYDTMOD$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MTRTYDTMOD$10);
            }
            target.setBooleanValue(mtrtyDtMod);
        }
    }
    
    /**
     * Sets (as xml) the "MtrtyDtMod" element
     */
    public void xsetMtrtyDtMod(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator mtrtyDtMod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator)get_store().find_element_user(MTRTYDTMOD$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator)get_store().add_element_user(MTRTYDTMOD$10);
            }
            target.set(mtrtyDtMod);
        }
    }
    
    /**
     * Unsets the "MtrtyDtMod" element
     */
    public void unsetMtrtyDtMod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MTRTYDTMOD$10, 0);
        }
    }
    
    /**
     * Gets the "IntrstPmt" element
     */
    public boolean getIntrstPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRSTPMT$12, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntrstPmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator xgetIntrstPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator)get_store().find_element_user(INTRSTPMT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntrstPmt" element
     */
    public boolean isSetIntrstPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRSTPMT$12) != 0;
        }
    }
    
    /**
     * Sets the "IntrstPmt" element
     */
    public void setIntrstPmt(boolean intrstPmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRSTPMT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRSTPMT$12);
            }
            target.setBooleanValue(intrstPmt);
        }
    }
    
    /**
     * Sets (as xml) the "IntrstPmt" element
     */
    public void xsetIntrstPmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator intrstPmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator)get_store().find_element_user(INTRSTPMT$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator)get_store().add_element_user(INTRSTPMT$12);
            }
            target.set(intrstPmt);
        }
    }
    
    /**
     * Unsets the "IntrstPmt" element
     */
    public void unsetIntrstPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRSTPMT$12, 0);
        }
    }
    
    /**
     * Gets the "VarblRateSpprt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2 getVarblRateSpprt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2)get_store().find_element_user(VARBLRATESPPRT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "VarblRateSpprt" element
     */
    public boolean isSetVarblRateSpprt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VARBLRATESPPRT$14) != 0;
        }
    }
    
    /**
     * Sets the "VarblRateSpprt" element
     */
    public void setVarblRateSpprt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2 varblRateSpprt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2)get_store().find_element_user(VARBLRATESPPRT$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2)get_store().add_element_user(VARBLRATESPPRT$14);
            }
            target.set(varblRateSpprt);
        }
    }
    
    /**
     * Appends and returns a new empty "VarblRateSpprt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2 addNewVarblRateSpprt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2)get_store().add_element_user(VARBLRATESPPRT$14);
            return target;
        }
    }
    
    /**
     * Unsets the "VarblRateSpprt" element
     */
    public void unsetVarblRateSpprt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VARBLRATESPPRT$14, 0);
        }
    }
    
    /**
     * Gets the "RpRate" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2 getRpRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2)get_store().find_element_user(RPRATE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RpRate" element
     */
    public boolean isSetRpRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RPRATE$16) != 0;
        }
    }
    
    /**
     * Sets the "RpRate" element
     */
    public void setRpRate(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2 rpRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2)get_store().find_element_user(RPRATE$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2)get_store().add_element_user(RPRATE$16);
            }
            target.set(rpRate);
        }
    }
    
    /**
     * Appends and returns a new empty "RpRate" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2 addNewRpRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2)get_store().add_element_user(RPRATE$16);
            return target;
        }
    }
    
    /**
     * Unsets the "RpRate" element
     */
    public void unsetRpRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RPRATE$16, 0);
        }
    }
    
    /**
     * Gets the "TxCallDely" element
     */
    public java.lang.String getTxCallDely()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXCALLDELY$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TxCallDely" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Exact3NumericText xgetTxCallDely()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Exact3NumericText)get_store().find_element_user(TXCALLDELY$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "TxCallDely" element
     */
    public boolean isSetTxCallDely()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TXCALLDELY$18) != 0;
        }
    }
    
    /**
     * Sets the "TxCallDely" element
     */
    public void setTxCallDely(java.lang.String txCallDely)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXCALLDELY$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TXCALLDELY$18);
            }
            target.setStringValue(txCallDely);
        }
    }
    
    /**
     * Sets (as xml) the "TxCallDely" element
     */
    public void xsetTxCallDely(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Exact3NumericText txCallDely)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Exact3NumericText)get_store().find_element_user(TXCALLDELY$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Exact3NumericText)get_store().add_element_user(TXCALLDELY$18);
            }
            target.set(txCallDely);
        }
    }
    
    /**
     * Unsets the "TxCallDely" element
     */
    public void unsetTxCallDely()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TXCALLDELY$18, 0);
        }
    }
    
    /**
     * Gets the "AcrdIntrstAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 getAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13)get_store().find_element_user(ACRDINTRSTAMT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcrdIntrstAmt" element
     */
    public boolean isSetAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACRDINTRSTAMT$20) != 0;
        }
    }
    
    /**
     * Sets the "AcrdIntrstAmt" element
     */
    public void setAcrdIntrstAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 acrdIntrstAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13)get_store().find_element_user(ACRDINTRSTAMT$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13)get_store().add_element_user(ACRDINTRSTAMT$20);
            }
            target.set(acrdIntrstAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "AcrdIntrstAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 addNewAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13)get_store().add_element_user(ACRDINTRSTAMT$20);
            return target;
        }
    }
    
    /**
     * Unsets the "AcrdIntrstAmt" element
     */
    public void unsetAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACRDINTRSTAMT$20, 0);
        }
    }
    
    /**
     * Gets the "TermntnTxAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 getTermntnTxAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13)get_store().find_element_user(TERMNTNTXAMT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TermntnTxAmt" element
     */
    public boolean isSetTermntnTxAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TERMNTNTXAMT$22) != 0;
        }
    }
    
    /**
     * Sets the "TermntnTxAmt" element
     */
    public void setTermntnTxAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 termntnTxAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13)get_store().find_element_user(TERMNTNTXAMT$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13)get_store().add_element_user(TERMNTNTXAMT$22);
            }
            target.set(termntnTxAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "TermntnTxAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 addNewTermntnTxAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13)get_store().add_element_user(TERMNTNTXAMT$22);
            return target;
        }
    }
    
    /**
     * Unsets the "TermntnTxAmt" element
     */
    public void unsetTermntnTxAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TERMNTNTXAMT$22, 0);
        }
    }
    
    /**
     * Gets the "ScndLegNrrtv" element
     */
    public java.lang.String getScndLegNrrtv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCNDLEGNRRTV$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ScndLegNrrtv" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax140Text xgetScndLegNrrtv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax140Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax140Text)get_store().find_element_user(SCNDLEGNRRTV$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "ScndLegNrrtv" element
     */
    public boolean isSetScndLegNrrtv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCNDLEGNRRTV$24) != 0;
        }
    }
    
    /**
     * Sets the "ScndLegNrrtv" element
     */
    public void setScndLegNrrtv(java.lang.String scndLegNrrtv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCNDLEGNRRTV$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCNDLEGNRRTV$24);
            }
            target.setStringValue(scndLegNrrtv);
        }
    }
    
    /**
     * Sets (as xml) the "ScndLegNrrtv" element
     */
    public void xsetScndLegNrrtv(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax140Text scndLegNrrtv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax140Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax140Text)get_store().find_element_user(SCNDLEGNRRTV$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax140Text)get_store().add_element_user(SCNDLEGNRRTV$24);
            }
            target.set(scndLegNrrtv);
        }
    }
    
    /**
     * Unsets the "ScndLegNrrtv" element
     */
    public void unsetScndLegNrrtv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCNDLEGNRRTV$24, 0);
        }
    }
}
