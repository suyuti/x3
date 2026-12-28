/*
 * XML Type:  PartyIdentification46
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification46
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PartyIdentification46(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class PartyIdentification46Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification46
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification46Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Id");
    private static final javax.xml.namespace.QName PRCGID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "PrcgId");
    
    
    /**
     * Gets the "Id" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification44Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "PrcgId" element
     */
    public java.lang.String getPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrcgId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text xgetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCGID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrcgId" element
     */
    public boolean isSetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCGID$2) != 0;
        }
    }
    
    /**
     * Sets the "PrcgId" element
     */
    public void setPrcgId(java.lang.String prcgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRCGID$2);
            }
            target.setStringValue(prcgId);
        }
    }
    
    /**
     * Sets (as xml) the "PrcgId" element
     */
    public void xsetPrcgId(x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text prcgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCGID$2, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(PRCGID$2);
            }
            target.set(prcgId);
        }
    }
    
    /**
     * Unsets the "PrcgId" element
     */
    public void unsetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCGID$2, 0);
        }
    }
}
