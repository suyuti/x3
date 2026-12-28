/*
 * XML Type:  ProprietaryReason1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML ProprietaryReason1(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class ProprietaryReason1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1
{
    private static final long serialVersionUID = 1L;
    
    public ProprietaryReason1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RSN$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Rsn");
    private static final javax.xml.namespace.QName ADDTLRSNINF$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "AddtlRsnInf");
    
    
    /**
     * Gets the "Rsn" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 getRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(RSN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Rsn" element
     */
    public boolean isSetRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RSN$0) != 0;
        }
    }
    
    /**
     * Sets the "Rsn" element
     */
    public void setRsn(x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 rsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(RSN$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(RSN$0);
            }
            target.set(rsn);
        }
    }
    
    /**
     * Appends and returns a new empty "Rsn" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 addNewRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(RSN$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Rsn" element
     */
    public void unsetRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RSN$0, 0);
        }
    }
    
    /**
     * Gets the "AddtlRsnInf" element
     */
    public java.lang.String getAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddtlRsnInf" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text xgetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(ADDTLRSNINF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddtlRsnInf" element
     */
    public boolean isSetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLRSNINF$2) != 0;
        }
    }
    
    /**
     * Sets the "AddtlRsnInf" element
     */
    public void setAddtlRsnInf(java.lang.String addtlRsnInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDTLRSNINF$2);
            }
            target.setStringValue(addtlRsnInf);
        }
    }
    
    /**
     * Sets (as xml) the "AddtlRsnInf" element
     */
    public void xsetAddtlRsnInf(x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text addtlRsnInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text)get_store().add_element_user(ADDTLRSNINF$2);
            }
            target.set(addtlRsnInf);
        }
    }
    
    /**
     * Unsets the "AddtlRsnInf" element
     */
    public void unsetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLRSNINF$2, 0);
        }
    }
}
