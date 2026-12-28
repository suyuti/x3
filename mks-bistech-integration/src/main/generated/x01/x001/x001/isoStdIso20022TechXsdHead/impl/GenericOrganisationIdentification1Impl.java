/*
 * XML Type:  GenericOrganisationIdentification1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML GenericOrganisationIdentification1(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class GenericOrganisationIdentification1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1
{
    private static final long serialVersionUID = 1L;
    
    public GenericOrganisationIdentification1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Id");
    private static final javax.xml.namespace.QName SCHMENM$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "SchmeNm");
    private static final javax.xml.namespace.QName ISSR$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Issr");
    
    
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
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(ID$0, 0);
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
    public void xsetId(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Gets the "SchmeNm" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice getSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice)get_store().find_element_user(SCHMENM$2, 0);
            if (target == null)
            {
                return null;
            }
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
    public void setSchmeNm(x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice schmeNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice)get_store().find_element_user(SCHMENM$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice)get_store().add_element_user(SCHMENM$2);
            }
            target.set(schmeNm);
        }
    }
    
    /**
     * Appends and returns a new empty "SchmeNm" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice addNewSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentificationSchemeName1Choice)get_store().add_element_user(SCHMENM$2);
            return target;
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
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(ISSR$4, 0);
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
    public void xsetIssr(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text issr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(ISSR$4, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(ISSR$4);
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
