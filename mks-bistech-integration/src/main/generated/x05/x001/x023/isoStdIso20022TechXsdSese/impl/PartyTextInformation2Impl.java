/*
 * XML Type:  PartyTextInformation2
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PartyTextInformation2(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class PartyTextInformation2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2
{
    private static final long serialVersionUID = 1L;
    
    public PartyTextInformation2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DCLRTNDTLS$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "DclrtnDtls");
    private static final javax.xml.namespace.QName PTYCTCTDTLS$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "PtyCtctDtls");
    
    
    /**
     * Gets the "DclrtnDtls" element
     */
    public java.lang.String getDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DCLRTNDTLS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DclrtnDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text xgetDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text)get_store().find_element_user(DCLRTNDTLS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "DclrtnDtls" element
     */
    public boolean isSetDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DCLRTNDTLS$0) != 0;
        }
    }
    
    /**
     * Sets the "DclrtnDtls" element
     */
    public void setDclrtnDtls(java.lang.String dclrtnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DCLRTNDTLS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DCLRTNDTLS$0);
            }
            target.setStringValue(dclrtnDtls);
        }
    }
    
    /**
     * Sets (as xml) the "DclrtnDtls" element
     */
    public void xsetDclrtnDtls(x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text dclrtnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text)get_store().find_element_user(DCLRTNDTLS$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text)get_store().add_element_user(DCLRTNDTLS$0);
            }
            target.set(dclrtnDtls);
        }
    }
    
    /**
     * Unsets the "DclrtnDtls" element
     */
    public void unsetDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DCLRTNDTLS$0, 0);
        }
    }
    
    /**
     * Gets the "PtyCtctDtls" element
     */
    public java.lang.String getPtyCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PTYCTCTDTLS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PtyCtctDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max140Text xgetPtyCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max140Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max140Text)get_store().find_element_user(PTYCTCTDTLS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PtyCtctDtls" element
     */
    public boolean isSetPtyCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PTYCTCTDTLS$2) != 0;
        }
    }
    
    /**
     * Sets the "PtyCtctDtls" element
     */
    public void setPtyCtctDtls(java.lang.String ptyCtctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PTYCTCTDTLS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PTYCTCTDTLS$2);
            }
            target.setStringValue(ptyCtctDtls);
        }
    }
    
    /**
     * Sets (as xml) the "PtyCtctDtls" element
     */
    public void xsetPtyCtctDtls(x05.x001.x023.isoStdIso20022TechXsdSese.Max140Text ptyCtctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max140Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max140Text)get_store().find_element_user(PTYCTCTDTLS$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max140Text)get_store().add_element_user(PTYCTCTDTLS$2);
            }
            target.set(ptyCtctDtls);
        }
    }
    
    /**
     * Unsets the "PtyCtctDtls" element
     */
    public void unsetPtyCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PTYCTCTDTLS$2, 0);
        }
    }
}
