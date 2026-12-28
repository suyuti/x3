/*
 * XML Type:  GenericIdentification1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML GenericIdentification1(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class GenericIdentification1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1
{
    private static final long serialVersionUID = 1L;
    
    public GenericIdentification1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Id");
    private static final javax.xml.namespace.QName SCHMENM$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SchmeNm");
    private static final javax.xml.namespace.QName ISSR$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Issr");
    
    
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$0, 0);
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
    public void xsetId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ID$0);
            }
            target.set(id);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHMENM$2, 0);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(SCHMENM$2, 0);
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
            return get_store().count_elements(SCHMENM$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHMENM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCHMENM$2);
            }
            target.setStringValue(schmeNm);
        }
    }
    
    /**
     * Sets (as xml) the "SchmeNm" element
     */
    public void xsetSchmeNm(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text schmeNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(SCHMENM$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(SCHMENM$2);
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
            get_store().remove_element(SCHMENM$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSR$4, 0);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ISSR$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Issr" element
     */
    public boolean isSetIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSR$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSR$4);
            }
            target.setStringValue(issr);
        }
    }
    
    /**
     * Sets (as xml) the "Issr" element
     */
    public void xsetIssr(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text issr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ISSR$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ISSR$4);
            }
            target.set(issr);
        }
    }
    
    /**
     * Unsets the "Issr" element
     */
    public void unsetIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSR$4, 0);
        }
    }
}
