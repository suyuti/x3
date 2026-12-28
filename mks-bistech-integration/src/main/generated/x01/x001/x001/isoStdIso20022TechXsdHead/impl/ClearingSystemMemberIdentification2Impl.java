/*
 * XML Type:  ClearingSystemMemberIdentification2
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML ClearingSystemMemberIdentification2(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class ClearingSystemMemberIdentification2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2
{
    private static final long serialVersionUID = 1L;
    
    public ClearingSystemMemberIdentification2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CLRSYSID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "ClrSysId");
    private static final javax.xml.namespace.QName MMBID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "MmbId");
    
    
    /**
     * Gets the "ClrSysId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice getClrSysId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice)get_store().find_element_user(CLRSYSID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ClrSysId" element
     */
    public boolean isSetClrSysId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLRSYSID$0) != 0;
        }
    }
    
    /**
     * Sets the "ClrSysId" element
     */
    public void setClrSysId(x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice clrSysId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice)get_store().find_element_user(CLRSYSID$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice)get_store().add_element_user(CLRSYSID$0);
            }
            target.set(clrSysId);
        }
    }
    
    /**
     * Appends and returns a new empty "ClrSysId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice addNewClrSysId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemIdentification2Choice)get_store().add_element_user(CLRSYSID$0);
            return target;
        }
    }
    
    /**
     * Unsets the "ClrSysId" element
     */
    public void unsetClrSysId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLRSYSID$0, 0);
        }
    }
    
    /**
     * Gets the "MmbId" element
     */
    public java.lang.String getMmbId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MMBID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MmbId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetMmbId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(MMBID$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "MmbId" element
     */
    public void setMmbId(java.lang.String mmbId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MMBID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MMBID$2);
            }
            target.setStringValue(mmbId);
        }
    }
    
    /**
     * Sets (as xml) the "MmbId" element
     */
    public void xsetMmbId(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text mmbId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(MMBID$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(MMBID$2);
            }
            target.set(mmbId);
        }
    }
}
