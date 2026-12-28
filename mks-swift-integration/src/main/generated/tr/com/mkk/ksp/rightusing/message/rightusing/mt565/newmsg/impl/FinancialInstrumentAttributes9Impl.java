/*
 * XML Type:  FinancialInstrumentAttributes9
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML FinancialInstrumentAttributes9(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class FinancialInstrumentAttributes9Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9
{
    private static final long serialVersionUID = 1L;
    
    public FinancialInstrumentAttributes9Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTYID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "SctyId");
    private static final javax.xml.namespace.QName PLCOFLISTG$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PlcOfListg");
    private static final javax.xml.namespace.QName DAYCNTBSIS$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "DayCntBsis");
    private static final javax.xml.namespace.QName CLSSFCTNTP$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ClssfctnTp");
    private static final javax.xml.namespace.QName DNMTNCCY$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "DnmtnCcy");
    private static final javax.xml.namespace.QName NXTCPNDT$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "NxtCpnDt");
    private static final javax.xml.namespace.QName XPRYDT$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "XpryDt");
    private static final javax.xml.namespace.QName FLTGRATEFXGDT$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "FltgRateFxgDt");
    private static final javax.xml.namespace.QName MTRTYDT$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "MtrtyDt");
    private static final javax.xml.namespace.QName ISSEDT$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "IsseDt");
    private static final javax.xml.namespace.QName NXTCLLBLDT$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "NxtCllblDt");
    private static final javax.xml.namespace.QName PUTBLDT$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PutblDt");
    private static final javax.xml.namespace.QName DTDDT$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "DtdDt");
    private static final javax.xml.namespace.QName CONVSDT$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ConvsDt");
    private static final javax.xml.namespace.QName PRVSFCTR$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PrvsFctr");
    private static final javax.xml.namespace.QName NXTFCTR$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "NxtFctr");
    private static final javax.xml.namespace.QName INTRSTRATE$32 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "IntrstRate");
    private static final javax.xml.namespace.QName NXTINTRSTRATE$34 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "NxtIntrstRate");
    private static final javax.xml.namespace.QName MINNMNLQTY$36 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "MinNmnlQty");
    private static final javax.xml.namespace.QName MINEXRCBLQTY$38 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "MinExrcblQty");
    private static final javax.xml.namespace.QName MINEXRCBLMLTPLQTY$40 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "MinExrcblMltplQty");
    private static final javax.xml.namespace.QName CTRCTSZ$42 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CtrctSz");
    
    
    /**
     * Gets the "SctyId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 getSctyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12)get_store().find_element_user(SCTYID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctyId" element
     */
    public boolean isSetSctyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTYID$0) != 0;
        }
    }
    
    /**
     * Sets the "SctyId" element
     */
    public void setSctyId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 sctyId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12)get_store().find_element_user(SCTYID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12)get_store().add_element_user(SCTYID$0);
            }
            target.set(sctyId);
        }
    }
    
    /**
     * Appends and returns a new empty "SctyId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 addNewSctyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12)get_store().add_element_user(SCTYID$0);
            return target;
        }
    }
    
    /**
     * Unsets the "SctyId" element
     */
    public void unsetSctyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTYID$0, 0);
        }
    }
    
    /**
     * Gets the "PlcOfListg" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7 getPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7)get_store().find_element_user(PLCOFLISTG$2, 0);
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
            return get_store().count_elements(PLCOFLISTG$2) != 0;
        }
    }
    
    /**
     * Sets the "PlcOfListg" element
     */
    public void setPlcOfListg(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7 plcOfListg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7)get_store().find_element_user(PLCOFLISTG$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7)get_store().add_element_user(PLCOFLISTG$2);
            }
            target.set(plcOfListg);
        }
    }
    
    /**
     * Appends and returns a new empty "PlcOfListg" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7 addNewPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7)get_store().add_element_user(PLCOFLISTG$2);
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
            get_store().remove_element(PLCOFLISTG$2, 0);
        }
    }
    
    /**
     * Gets the "DayCntBsis" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice getDayCntBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice)get_store().find_element_user(DAYCNTBSIS$4, 0);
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
            return get_store().count_elements(DAYCNTBSIS$4) != 0;
        }
    }
    
    /**
     * Sets the "DayCntBsis" element
     */
    public void setDayCntBsis(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice dayCntBsis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice)get_store().find_element_user(DAYCNTBSIS$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice)get_store().add_element_user(DAYCNTBSIS$4);
            }
            target.set(dayCntBsis);
        }
    }
    
    /**
     * Appends and returns a new empty "DayCntBsis" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice addNewDayCntBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice)get_store().add_element_user(DAYCNTBSIS$4);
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
            get_store().remove_element(DAYCNTBSIS$4, 0);
        }
    }
    
    /**
     * Gets the "ClssfctnTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice getClssfctnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice)get_store().find_element_user(CLSSFCTNTP$6, 0);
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
            return get_store().count_elements(CLSSFCTNTP$6) != 0;
        }
    }
    
    /**
     * Sets the "ClssfctnTp" element
     */
    public void setClssfctnTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice clssfctnTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice)get_store().find_element_user(CLSSFCTNTP$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice)get_store().add_element_user(CLSSFCTNTP$6);
            }
            target.set(clssfctnTp);
        }
    }
    
    /**
     * Appends and returns a new empty "ClssfctnTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice addNewClssfctnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice)get_store().add_element_user(CLSSFCTNTP$6);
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
            get_store().remove_element(CLSSFCTNTP$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCCY$8, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveOrHistoricCurrencyCode xgetDnmtnCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveOrHistoricCurrencyCode)get_store().find_element_user(DNMTNCCY$8, 0);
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
            return get_store().count_elements(DNMTNCCY$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCCY$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DNMTNCCY$8);
            }
            target.setStringValue(dnmtnCcy);
        }
    }
    
    /**
     * Sets (as xml) the "DnmtnCcy" element
     */
    public void xsetDnmtnCcy(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveOrHistoricCurrencyCode dnmtnCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveOrHistoricCurrencyCode)get_store().find_element_user(DNMTNCCY$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveOrHistoricCurrencyCode)get_store().add_element_user(DNMTNCCY$8);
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
            get_store().remove_element(DNMTNCCY$8, 0);
        }
    }
    
    /**
     * Gets the "NxtCpnDt" element
     */
    public java.util.Calendar getNxtCpnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTCPNDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "NxtCpnDt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetNxtCpnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(NXTCPNDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "NxtCpnDt" element
     */
    public boolean isSetNxtCpnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NXTCPNDT$10) != 0;
        }
    }
    
    /**
     * Sets the "NxtCpnDt" element
     */
    public void setNxtCpnDt(java.util.Calendar nxtCpnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTCPNDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NXTCPNDT$10);
            }
            target.setCalendarValue(nxtCpnDt);
        }
    }
    
    /**
     * Sets (as xml) the "NxtCpnDt" element
     */
    public void xsetNxtCpnDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate nxtCpnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(NXTCPNDT$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().add_element_user(NXTCPNDT$10);
            }
            target.set(nxtCpnDt);
        }
    }
    
    /**
     * Unsets the "NxtCpnDt" element
     */
    public void unsetNxtCpnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NXTCPNDT$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(XPRYDT$12, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetXpryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(XPRYDT$12, 0);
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
            return get_store().count_elements(XPRYDT$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(XPRYDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(XPRYDT$12);
            }
            target.setCalendarValue(xpryDt);
        }
    }
    
    /**
     * Sets (as xml) the "XpryDt" element
     */
    public void xsetXpryDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xpryDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(XPRYDT$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().add_element_user(XPRYDT$12);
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
            get_store().remove_element(XPRYDT$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTGRATEFXGDT$14, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetFltgRateFxgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(FLTGRATEFXGDT$14, 0);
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
            return get_store().count_elements(FLTGRATEFXGDT$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTGRATEFXGDT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLTGRATEFXGDT$14);
            }
            target.setCalendarValue(fltgRateFxgDt);
        }
    }
    
    /**
     * Sets (as xml) the "FltgRateFxgDt" element
     */
    public void xsetFltgRateFxgDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate fltgRateFxgDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(FLTGRATEFXGDT$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().add_element_user(FLTGRATEFXGDT$14);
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
            get_store().remove_element(FLTGRATEFXGDT$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MTRTYDT$16, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetMtrtyDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(MTRTYDT$16, 0);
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
            return get_store().count_elements(MTRTYDT$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MTRTYDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MTRTYDT$16);
            }
            target.setCalendarValue(mtrtyDt);
        }
    }
    
    /**
     * Sets (as xml) the "MtrtyDt" element
     */
    public void xsetMtrtyDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate mtrtyDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(MTRTYDT$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().add_element_user(MTRTYDT$16);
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
            get_store().remove_element(MTRTYDT$16, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSEDT$18, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetIsseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(ISSEDT$18, 0);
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
            return get_store().count_elements(ISSEDT$18) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSEDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSEDT$18);
            }
            target.setCalendarValue(isseDt);
        }
    }
    
    /**
     * Sets (as xml) the "IsseDt" element
     */
    public void xsetIsseDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate isseDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(ISSEDT$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().add_element_user(ISSEDT$18);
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
            get_store().remove_element(ISSEDT$18, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTCLLBLDT$20, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetNxtCllblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(NXTCLLBLDT$20, 0);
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
            return get_store().count_elements(NXTCLLBLDT$20) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTCLLBLDT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NXTCLLBLDT$20);
            }
            target.setCalendarValue(nxtCllblDt);
        }
    }
    
    /**
     * Sets (as xml) the "NxtCllblDt" element
     */
    public void xsetNxtCllblDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate nxtCllblDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(NXTCLLBLDT$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().add_element_user(NXTCLLBLDT$20);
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
            get_store().remove_element(NXTCLLBLDT$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUTBLDT$22, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetPutblDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(PUTBLDT$22, 0);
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
            return get_store().count_elements(PUTBLDT$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUTBLDT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PUTBLDT$22);
            }
            target.setCalendarValue(putblDt);
        }
    }
    
    /**
     * Sets (as xml) the "PutblDt" element
     */
    public void xsetPutblDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate putblDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(PUTBLDT$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().add_element_user(PUTBLDT$22);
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
            get_store().remove_element(PUTBLDT$22, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTDDT$24, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetDtdDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(DTDDT$24, 0);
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
            return get_store().count_elements(DTDDT$24) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTDDT$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DTDDT$24);
            }
            target.setCalendarValue(dtdDt);
        }
    }
    
    /**
     * Sets (as xml) the "DtdDt" element
     */
    public void xsetDtdDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate dtdDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(DTDDT$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().add_element_user(DTDDT$24);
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
            get_store().remove_element(DTDDT$24, 0);
        }
    }
    
    /**
     * Gets the "ConvsDt" element
     */
    public java.util.Calendar getConvsDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONVSDT$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ConvsDt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetConvsDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(CONVSDT$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "ConvsDt" element
     */
    public boolean isSetConvsDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONVSDT$26) != 0;
        }
    }
    
    /**
     * Sets the "ConvsDt" element
     */
    public void setConvsDt(java.util.Calendar convsDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONVSDT$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONVSDT$26);
            }
            target.setCalendarValue(convsDt);
        }
    }
    
    /**
     * Sets (as xml) the "ConvsDt" element
     */
    public void xsetConvsDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate convsDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().find_element_user(CONVSDT$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate)get_store().add_element_user(CONVSDT$26);
            }
            target.set(convsDt);
        }
    }
    
    /**
     * Unsets the "ConvsDt" element
     */
    public void unsetConvsDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONVSDT$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVSFCTR$28, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetPrvsFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(PRVSFCTR$28, 0);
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
            return get_store().count_elements(PRVSFCTR$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVSFCTR$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRVSFCTR$28);
            }
            target.setBigDecimalValue(prvsFctr);
        }
    }
    
    /**
     * Sets (as xml) the "PrvsFctr" element
     */
    public void xsetPrvsFctr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate prvsFctr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(PRVSFCTR$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().add_element_user(PRVSFCTR$28);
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
            get_store().remove_element(PRVSFCTR$28, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTFCTR$30, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetNxtFctr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(NXTFCTR$30, 0);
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
            return get_store().count_elements(NXTFCTR$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTFCTR$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NXTFCTR$30);
            }
            target.setBigDecimalValue(nxtFctr);
        }
    }
    
    /**
     * Sets (as xml) the "NxtFctr" element
     */
    public void xsetNxtFctr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate nxtFctr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(NXTFCTR$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().add_element_user(NXTFCTR$30);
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
            get_store().remove_element(NXTFCTR$30, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRSTRATE$32, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(INTRSTRATE$32, 0);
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
            return get_store().count_elements(INTRSTRATE$32) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRSTRATE$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRSTRATE$32);
            }
            target.setBigDecimalValue(intrstRate);
        }
    }
    
    /**
     * Sets (as xml) the "IntrstRate" element
     */
    public void xsetIntrstRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate intrstRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(INTRSTRATE$32, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().add_element_user(INTRSTRATE$32);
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
            get_store().remove_element(INTRSTRATE$32, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTINTRSTRATE$34, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetNxtIntrstRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(NXTINTRSTRATE$34, 0);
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
            return get_store().count_elements(NXTINTRSTRATE$34) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTINTRSTRATE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NXTINTRSTRATE$34);
            }
            target.setBigDecimalValue(nxtIntrstRate);
        }
    }
    
    /**
     * Sets (as xml) the "NxtIntrstRate" element
     */
    public void xsetNxtIntrstRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate nxtIntrstRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(NXTINTRSTRATE$34, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().add_element_user(NXTINTRSTRATE$34);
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
            get_store().remove_element(NXTINTRSTRATE$34, 0);
        }
    }
    
    /**
     * Gets the "MinNmnlQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getMinNmnlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(MINNMNLQTY$36, 0);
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
            return get_store().count_elements(MINNMNLQTY$36) != 0;
        }
    }
    
    /**
     * Sets the "MinNmnlQty" element
     */
    public void setMinNmnlQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice minNmnlQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(MINNMNLQTY$36, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(MINNMNLQTY$36);
            }
            target.set(minNmnlQty);
        }
    }
    
    /**
     * Appends and returns a new empty "MinNmnlQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewMinNmnlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(MINNMNLQTY$36);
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
            get_store().remove_element(MINNMNLQTY$36, 0);
        }
    }
    
    /**
     * Gets the "MinExrcblQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getMinExrcblQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(MINEXRCBLQTY$38, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MinExrcblQty" element
     */
    public boolean isSetMinExrcblQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MINEXRCBLQTY$38) != 0;
        }
    }
    
    /**
     * Sets the "MinExrcblQty" element
     */
    public void setMinExrcblQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice minExrcblQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(MINEXRCBLQTY$38, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(MINEXRCBLQTY$38);
            }
            target.set(minExrcblQty);
        }
    }
    
    /**
     * Appends and returns a new empty "MinExrcblQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewMinExrcblQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(MINEXRCBLQTY$38);
            return target;
        }
    }
    
    /**
     * Unsets the "MinExrcblQty" element
     */
    public void unsetMinExrcblQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MINEXRCBLQTY$38, 0);
        }
    }
    
    /**
     * Gets the "MinExrcblMltplQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getMinExrcblMltplQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(MINEXRCBLMLTPLQTY$40, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MinExrcblMltplQty" element
     */
    public boolean isSetMinExrcblMltplQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MINEXRCBLMLTPLQTY$40) != 0;
        }
    }
    
    /**
     * Sets the "MinExrcblMltplQty" element
     */
    public void setMinExrcblMltplQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice minExrcblMltplQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(MINEXRCBLMLTPLQTY$40, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(MINEXRCBLMLTPLQTY$40);
            }
            target.set(minExrcblMltplQty);
        }
    }
    
    /**
     * Appends and returns a new empty "MinExrcblMltplQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewMinExrcblMltplQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(MINEXRCBLMLTPLQTY$40);
            return target;
        }
    }
    
    /**
     * Unsets the "MinExrcblMltplQty" element
     */
    public void unsetMinExrcblMltplQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MINEXRCBLMLTPLQTY$40, 0);
        }
    }
    
    /**
     * Gets the "CtrctSz" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getCtrctSz()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(CTRCTSZ$42, 0);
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
            return get_store().count_elements(CTRCTSZ$42) != 0;
        }
    }
    
    /**
     * Sets the "CtrctSz" element
     */
    public void setCtrctSz(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice ctrctSz)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(CTRCTSZ$42, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(CTRCTSZ$42);
            }
            target.set(ctrctSz);
        }
    }
    
    /**
     * Appends and returns a new empty "CtrctSz" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewCtrctSz()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(CTRCTSZ$42);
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
            get_store().remove_element(CTRCTSZ$42, 0);
        }
    }
}
