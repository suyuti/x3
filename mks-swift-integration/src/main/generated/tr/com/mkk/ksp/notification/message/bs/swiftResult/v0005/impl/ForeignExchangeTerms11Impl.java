/*
 * XML Type:  ForeignExchangeTerms11
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML ForeignExchangeTerms11(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class ForeignExchangeTerms11Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11
{
    private static final long serialVersionUID = 1L;
    
    public ForeignExchangeTerms11Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UNITCCY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "UnitCcy");
    private static final javax.xml.namespace.QName QTDCCY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "QtdCcy");
    private static final javax.xml.namespace.QName XCHGRATE$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "XchgRate");
    private static final javax.xml.namespace.QName RSLTGAMT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "RsltgAmt");
    
    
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode xgetUnitCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().find_element_user(UNITCCY$0, 0);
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
    public void xsetUnitCcy(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode unitCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().find_element_user(UNITCCY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().add_element_user(UNITCCY$0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode xgetQtdCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().find_element_user(QTDCCY$2, 0);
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
    public void xsetQtdCcy(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode qtdCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().find_element_user(QTDCCY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().add_element_user(QTDCCY$2);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate xgetXchgRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().find_element_user(XCHGRATE$4, 0);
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
    public void xsetXchgRate(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate xchgRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().find_element_user(XCHGRATE$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BaseOneRate)get_store().add_element_user(XCHGRATE$4);
            }
            target.set(xchgRate);
        }
    }
    
    /**
     * Gets the "RsltgAmt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount getRsltgAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount)get_store().find_element_user(RSLTGAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RsltgAmt" element
     */
    public void setRsltgAmt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount rsltgAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount)get_store().find_element_user(RSLTGAMT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount)get_store().add_element_user(RSLTGAMT$6);
            }
            target.set(rsltgAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "RsltgAmt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount addNewRsltgAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount)get_store().add_element_user(RSLTGAMT$6);
            return target;
        }
    }
}
