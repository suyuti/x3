/*
 * XML Type:  PartyIdentification42
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML PartyIdentification42(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class PartyIdentification42Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification42Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NM$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Nm");
    private static final javax.xml.namespace.QName PSTLADR$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "PstlAdr");
    private static final javax.xml.namespace.QName ID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Id");
    private static final javax.xml.namespace.QName CTRYOFRES$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "CtryOfRes");
    private static final javax.xml.namespace.QName CTCTDTLS$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "CtctDtls");
    
    
    /**
     * Gets the "Nm" element
     */
    public java.lang.String getNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nm" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text xgetNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text)get_store().find_element_user(NM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Nm" element
     */
    public boolean isSetNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NM$0) != 0;
        }
    }
    
    /**
     * Sets the "Nm" element
     */
    public void setNm(java.lang.String nm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NM$0);
            }
            target.setStringValue(nm);
        }
    }
    
    /**
     * Sets (as xml) the "Nm" element
     */
    public void xsetNm(x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text nm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text)get_store().find_element_user(NM$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text)get_store().add_element_user(NM$0);
            }
            target.set(nm);
        }
    }
    
    /**
     * Unsets the "Nm" element
     */
    public void unsetNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NM$0, 0);
        }
    }
    
    /**
     * Gets the "PstlAdr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6 getPstlAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6)get_store().find_element_user(PSTLADR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PstlAdr" element
     */
    public boolean isSetPstlAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PSTLADR$2) != 0;
        }
    }
    
    /**
     * Sets the "PstlAdr" element
     */
    public void setPstlAdr(x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6 pstlAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6)get_store().find_element_user(PSTLADR$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6)get_store().add_element_user(PSTLADR$2);
            }
            target.set(pstlAdr);
        }
    }
    
    /**
     * Appends and returns a new empty "PstlAdr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6 addNewPstlAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6)get_store().add_element_user(PSTLADR$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PstlAdr" element
     */
    public void unsetPstlAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PSTLADR$2, 0);
        }
    }
    
    /**
     * Gets the "Id" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice)get_store().find_element_user(ID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Id" element
     */
    public boolean isSetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ID$4) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice)get_store().find_element_user(ID$4, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice)get_store().add_element_user(ID$4);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice)get_store().add_element_user(ID$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Id" element
     */
    public void unsetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ID$4, 0);
        }
    }
    
    /**
     * Gets the "CtryOfRes" element
     */
    public java.lang.String getCtryOfRes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYOFRES$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CtryOfRes" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode xgetCtryOfRes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode)get_store().find_element_user(CTRYOFRES$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "CtryOfRes" element
     */
    public boolean isSetCtryOfRes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CTRYOFRES$6) != 0;
        }
    }
    
    /**
     * Sets the "CtryOfRes" element
     */
    public void setCtryOfRes(java.lang.String ctryOfRes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYOFRES$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRYOFRES$6);
            }
            target.setStringValue(ctryOfRes);
        }
    }
    
    /**
     * Sets (as xml) the "CtryOfRes" element
     */
    public void xsetCtryOfRes(x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode ctryOfRes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode)get_store().find_element_user(CTRYOFRES$6, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode)get_store().add_element_user(CTRYOFRES$6);
            }
            target.set(ctryOfRes);
        }
    }
    
    /**
     * Unsets the "CtryOfRes" element
     */
    public void unsetCtryOfRes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CTRYOFRES$6, 0);
        }
    }
    
    /**
     * Gets the "CtctDtls" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2 getCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2)get_store().find_element_user(CTCTDTLS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CtctDtls" element
     */
    public boolean isSetCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CTCTDTLS$8) != 0;
        }
    }
    
    /**
     * Sets the "CtctDtls" element
     */
    public void setCtctDtls(x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2 ctctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2)get_store().find_element_user(CTCTDTLS$8, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2)get_store().add_element_user(CTCTDTLS$8);
            }
            target.set(ctctDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "CtctDtls" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2 addNewCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2)get_store().add_element_user(CTCTDTLS$8);
            return target;
        }
    }
    
    /**
     * Unsets the "CtctDtls" element
     */
    public void unsetCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CTCTDTLS$8, 0);
        }
    }
}
