/*
 * XML Type:  ForeignExchangeTerms11
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML ForeignExchangeTerms11(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class ForeignExchangeTerms11Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11
{
    private static final long serialVersionUID = 1L;
    
    public ForeignExchangeTerms11Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UNITCCY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "UnitCcy");
    private static final javax.xml.namespace.QName QTDCCY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "QtdCcy");
    private static final javax.xml.namespace.QName XCHGRATE$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "XchgRate");
    private static final javax.xml.namespace.QName RSLTGAMT$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "RsltgAmt");
    
    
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode xgetUnitCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_element_user(UNITCCY$0, 0);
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
    public void xsetUnitCcy(x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode unitCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_element_user(UNITCCY$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().add_element_user(UNITCCY$0);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode xgetQtdCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_element_user(QTDCCY$2, 0);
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
    public void xsetQtdCcy(x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode qtdCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_element_user(QTDCCY$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().add_element_user(QTDCCY$2);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.BaseOneRate xgetXchgRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.BaseOneRate target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.BaseOneRate)get_store().find_element_user(XCHGRATE$4, 0);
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
    public void xsetXchgRate(x05.x001.x025.isoStdIso20022TechXsdSese.BaseOneRate xchgRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.BaseOneRate target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.BaseOneRate)get_store().find_element_user(XCHGRATE$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.BaseOneRate)get_store().add_element_user(XCHGRATE$4);
            }
            target.set(xchgRate);
        }
    }
    
    /**
     * Gets the "RsltgAmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount getRsltgAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().find_element_user(RSLTGAMT$6, 0);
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
    public void setRsltgAmt(x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount rsltgAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().find_element_user(RSLTGAMT$6, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().add_element_user(RSLTGAMT$6);
            }
            target.set(rsltgAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "RsltgAmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount addNewRsltgAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().add_element_user(RSLTGAMT$6);
            return target;
        }
    }
}
