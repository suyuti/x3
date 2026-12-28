/*
 * XML Type:  ForeignExchangeTerms14
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML ForeignExchangeTerms14(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class ForeignExchangeTerms14Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14
{
    private static final long serialVersionUID = 1L;
    
    public ForeignExchangeTerms14Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UNITCCY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "UnitCcy");
    private static final javax.xml.namespace.QName QTDCCY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "QtdCcy");
    private static final javax.xml.namespace.QName XCHGRATE$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "XchgRate");
    private static final javax.xml.namespace.QName QTNDT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "QtnDt");
    private static final javax.xml.namespace.QName QTGINSTN$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "QtgInstn");
    
    
    /**
     * Gets the "UnitCcy" element
     */
    public java.lang.String getUnitCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNITCCY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "UnitCcy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode xgetUnitCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode)get_store().find_element_user(UNITCCY$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "UnitCcy" element
     */
    public void setUnitCcy(java.lang.String unitCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNITCCY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UNITCCY$0);
            }
            target.setStringValue(unitCcy);
        }
    }
    
    /**
     * Sets (as xml) the "UnitCcy" element
     */
    public void xsetUnitCcy(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode unitCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode)get_store().find_element_user(UNITCCY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode)get_store().add_element_user(UNITCCY$0);
            }
            target.set(unitCcy);
        }
    }
    
    /**
     * Gets the "QtdCcy" element
     */
    public java.lang.String getQtdCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QTDCCY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "QtdCcy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode xgetQtdCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode)get_store().find_element_user(QTDCCY$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "QtdCcy" element
     */
    public void setQtdCcy(java.lang.String qtdCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QTDCCY$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(QTDCCY$2);
            }
            target.setStringValue(qtdCcy);
        }
    }
    
    /**
     * Sets (as xml) the "QtdCcy" element
     */
    public void xsetQtdCcy(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode qtdCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode)get_store().find_element_user(QTDCCY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode)get_store().add_element_user(QTDCCY$2);
            }
            target.set(qtdCcy);
        }
    }
    
    /**
     * Gets the "XchgRate" element
     */
    public java.math.BigDecimal getXchgRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(XCHGRATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "XchgRate" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BaseOneRate xgetXchgRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BaseOneRate)get_store().find_element_user(XCHGRATE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "XchgRate" element
     */
    public void setXchgRate(java.math.BigDecimal xchgRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(XCHGRATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(XCHGRATE$4);
            }
            target.setBigDecimalValue(xchgRate);
        }
    }
    
    /**
     * Sets (as xml) the "XchgRate" element
     */
    public void xsetXchgRate(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BaseOneRate xchgRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BaseOneRate)get_store().find_element_user(XCHGRATE$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BaseOneRate)get_store().add_element_user(XCHGRATE$4);
            }
            target.set(xchgRate);
        }
    }
    
    /**
     * Gets the "QtnDt" element
     */
    public java.util.Calendar getQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QTNDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "QtnDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ISODateTime xgetQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ISODateTime target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ISODateTime)get_store().find_element_user(QTNDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "QtnDt" element
     */
    public boolean isSetQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTNDT$6) != 0;
        }
    }
    
    /**
     * Sets the "QtnDt" element
     */
    public void setQtnDt(java.util.Calendar qtnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QTNDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(QTNDT$6);
            }
            target.setCalendarValue(qtnDt);
        }
    }
    
    /**
     * Sets (as xml) the "QtnDt" element
     */
    public void xsetQtnDt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ISODateTime qtnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ISODateTime target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ISODateTime)get_store().find_element_user(QTNDT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ISODateTime)get_store().add_element_user(QTNDT$6);
            }
            target.set(qtnDt);
        }
    }
    
    /**
     * Unsets the "QtnDt" element
     */
    public void unsetQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTNDT$6, 0);
        }
    }
    
    /**
     * Gets the "QtgInstn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice getQtgInstn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().find_element_user(QTGINSTN$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "QtgInstn" element
     */
    public boolean isSetQtgInstn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTGINSTN$8) != 0;
        }
    }
    
    /**
     * Sets the "QtgInstn" element
     */
    public void setQtgInstn(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice qtgInstn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().find_element_user(QTGINSTN$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().add_element_user(QTGINSTN$8);
            }
            target.set(qtgInstn);
        }
    }
    
    /**
     * Appends and returns a new empty "QtgInstn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice addNewQtgInstn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().add_element_user(QTGINSTN$8);
            return target;
        }
    }
    
    /**
     * Unsets the "QtgInstn" element
     */
    public void unsetQtgInstn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTGINSTN$8, 0);
        }
    }
}
