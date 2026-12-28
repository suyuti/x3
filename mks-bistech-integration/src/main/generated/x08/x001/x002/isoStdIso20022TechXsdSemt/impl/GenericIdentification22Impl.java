/*
 * XML Type:  GenericIdentification22
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML GenericIdentification22(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class GenericIdentification22Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22
{
    private static final long serialVersionUID = 1L;
    
    public GenericIdentification22Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Id");
    private static final javax.xml.namespace.QName ISSR$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Issr");
    private static final javax.xml.namespace.QName SCHMENM$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "SchmeNm");
    private static final javax.xml.namespace.QName BAL$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Bal");
    
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Id" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Exact4AlphaNumericText xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Exact4AlphaNumericText target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Exact4AlphaNumericText)get_store().find_element_user(ID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(java.lang.String id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(x08.x001.x002.isoStdIso20022TechXsdSemt.Exact4AlphaNumericText id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Exact4AlphaNumericText target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Exact4AlphaNumericText)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Exact4AlphaNumericText)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Gets the "Issr" element
     */
    public java.lang.String getIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Issr" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text xgetIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().find_element_user(ISSR$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Issr" element
     */
    public void setIssr(java.lang.String issr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSR$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSR$2);
            }
            target.setStringValue(issr);
        }
    }
    
    /**
     * Sets (as xml) the "Issr" element
     */
    public void xsetIssr(x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text issr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().find_element_user(ISSR$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().add_element_user(ISSR$2);
            }
            target.set(issr);
        }
    }
    
    /**
     * Gets the "SchmeNm" element
     */
    public java.lang.String getSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHMENM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SchmeNm" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text xgetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().find_element_user(SCHMENM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "SchmeNm" element
     */
    public boolean isSetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCHMENM$4) != 0;
        }
    }
    
    /**
     * Sets the "SchmeNm" element
     */
    public void setSchmeNm(java.lang.String schmeNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHMENM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCHMENM$4);
            }
            target.setStringValue(schmeNm);
        }
    }
    
    /**
     * Sets (as xml) the "SchmeNm" element
     */
    public void xsetSchmeNm(x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text schmeNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().find_element_user(SCHMENM$4, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().add_element_user(SCHMENM$4);
            }
            target.set(schmeNm);
        }
    }
    
    /**
     * Unsets the "SchmeNm" element
     */
    public void unsetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCHMENM$4, 0);
        }
    }
    
    /**
     * Gets the "Bal" element
     */
    public java.math.BigDecimal getBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BAL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Bal" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.DecimalNumber xgetBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.DecimalNumber target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DecimalNumber)get_store().find_element_user(BAL$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Bal" element
     */
    public void setBal(java.math.BigDecimal bal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BAL$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BAL$6);
            }
            target.setBigDecimalValue(bal);
        }
    }
    
    /**
     * Sets (as xml) the "Bal" element
     */
    public void xsetBal(x08.x001.x002.isoStdIso20022TechXsdSemt.DecimalNumber bal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.DecimalNumber target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DecimalNumber)get_store().find_element_user(BAL$6, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DecimalNumber)get_store().add_element_user(BAL$6);
            }
            target.set(bal);
        }
    }
}
