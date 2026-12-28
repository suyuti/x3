/*
 * XML Type:  ContactDetails2
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML ContactDetails2(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class ContactDetails2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.ContactDetails2
{
    private static final long serialVersionUID = 1L;
    
    public ContactDetails2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NMPRFX$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "NmPrfx");
    private static final javax.xml.namespace.QName NM$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Nm");
    private static final javax.xml.namespace.QName PHNENB$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "PhneNb");
    private static final javax.xml.namespace.QName MOBNB$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "MobNb");
    private static final javax.xml.namespace.QName FAXNB$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "FaxNb");
    private static final javax.xml.namespace.QName EMAILADR$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "EmailAdr");
    private static final javax.xml.namespace.QName OTHR$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Othr");
    
    
    /**
     * Gets the "NmPrfx" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code.Enum getNmPrfx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NMPRFX$0, 0);
            if (target == null)
            {
                return null;
            }
            return (x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "NmPrfx" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code xgetNmPrfx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code)get_store().find_element_user(NMPRFX$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "NmPrfx" element
     */
    public boolean isSetNmPrfx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NMPRFX$0) != 0;
        }
    }
    
    /**
     * Sets the "NmPrfx" element
     */
    public void setNmPrfx(x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code.Enum nmPrfx)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NMPRFX$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NMPRFX$0);
            }
            target.setEnumValue(nmPrfx);
        }
    }
    
    /**
     * Sets (as xml) the "NmPrfx" element
     */
    public void xsetNmPrfx(x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code nmPrfx)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code)get_store().find_element_user(NMPRFX$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.NamePrefix1Code)get_store().add_element_user(NMPRFX$0);
            }
            target.set(nmPrfx);
        }
    }
    
    /**
     * Unsets the "NmPrfx" element
     */
    public void unsetNmPrfx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NMPRFX$0, 0);
        }
    }
    
    /**
     * Gets the "Nm" element
     */
    public java.lang.String getNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$2, 0);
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
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text)get_store().find_element_user(NM$2, 0);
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
            return get_store().count_elements(NM$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NM$2);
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
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text)get_store().find_element_user(NM$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text)get_store().add_element_user(NM$2);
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
            get_store().remove_element(NM$2, 0);
        }
    }
    
    /**
     * Gets the "PhneNb" element
     */
    public java.lang.String getPhneNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHNENB$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PhneNb" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber xgetPhneNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber)get_store().find_element_user(PHNENB$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PhneNb" element
     */
    public boolean isSetPhneNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHNENB$4) != 0;
        }
    }
    
    /**
     * Sets the "PhneNb" element
     */
    public void setPhneNb(java.lang.String phneNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHNENB$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PHNENB$4);
            }
            target.setStringValue(phneNb);
        }
    }
    
    /**
     * Sets (as xml) the "PhneNb" element
     */
    public void xsetPhneNb(x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber phneNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber)get_store().find_element_user(PHNENB$4, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber)get_store().add_element_user(PHNENB$4);
            }
            target.set(phneNb);
        }
    }
    
    /**
     * Unsets the "PhneNb" element
     */
    public void unsetPhneNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHNENB$4, 0);
        }
    }
    
    /**
     * Gets the "MobNb" element
     */
    public java.lang.String getMobNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOBNB$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MobNb" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber xgetMobNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber)get_store().find_element_user(MOBNB$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "MobNb" element
     */
    public boolean isSetMobNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MOBNB$6) != 0;
        }
    }
    
    /**
     * Sets the "MobNb" element
     */
    public void setMobNb(java.lang.String mobNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOBNB$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MOBNB$6);
            }
            target.setStringValue(mobNb);
        }
    }
    
    /**
     * Sets (as xml) the "MobNb" element
     */
    public void xsetMobNb(x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber mobNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber)get_store().find_element_user(MOBNB$6, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber)get_store().add_element_user(MOBNB$6);
            }
            target.set(mobNb);
        }
    }
    
    /**
     * Unsets the "MobNb" element
     */
    public void unsetMobNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MOBNB$6, 0);
        }
    }
    
    /**
     * Gets the "FaxNb" element
     */
    public java.lang.String getFaxNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAXNB$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FaxNb" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber xgetFaxNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber)get_store().find_element_user(FAXNB$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "FaxNb" element
     */
    public boolean isSetFaxNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FAXNB$8) != 0;
        }
    }
    
    /**
     * Sets the "FaxNb" element
     */
    public void setFaxNb(java.lang.String faxNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAXNB$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FAXNB$8);
            }
            target.setStringValue(faxNb);
        }
    }
    
    /**
     * Sets (as xml) the "FaxNb" element
     */
    public void xsetFaxNb(x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber faxNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber)get_store().find_element_user(FAXNB$8, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.PhoneNumber)get_store().add_element_user(FAXNB$8);
            }
            target.set(faxNb);
        }
    }
    
    /**
     * Unsets the "FaxNb" element
     */
    public void unsetFaxNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FAXNB$8, 0);
        }
    }
    
    /**
     * Gets the "EmailAdr" element
     */
    public java.lang.String getEmailAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADR$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmailAdr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max2048Text xgetEmailAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max2048Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max2048Text)get_store().find_element_user(EMAILADR$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmailAdr" element
     */
    public boolean isSetEmailAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMAILADR$10) != 0;
        }
    }
    
    /**
     * Sets the "EmailAdr" element
     */
    public void setEmailAdr(java.lang.String emailAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADR$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAILADR$10);
            }
            target.setStringValue(emailAdr);
        }
    }
    
    /**
     * Sets (as xml) the "EmailAdr" element
     */
    public void xsetEmailAdr(x01.x001.x001.isoStdIso20022TechXsdHead.Max2048Text emailAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max2048Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max2048Text)get_store().find_element_user(EMAILADR$10, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max2048Text)get_store().add_element_user(EMAILADR$10);
            }
            target.set(emailAdr);
        }
    }
    
    /**
     * Unsets the "EmailAdr" element
     */
    public void unsetEmailAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMAILADR$10, 0);
        }
    }
    
    /**
     * Gets the "Othr" element
     */
    public java.lang.String getOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHR$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Othr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(OTHR$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Othr" element
     */
    public boolean isSetOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHR$12) != 0;
        }
    }
    
    /**
     * Sets the "Othr" element
     */
    public void setOthr(java.lang.String othr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHR$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHR$12);
            }
            target.setStringValue(othr);
        }
    }
    
    /**
     * Sets (as xml) the "Othr" element
     */
    public void xsetOthr(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text othr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(OTHR$12, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(OTHR$12);
            }
            target.set(othr);
        }
    }
    
    /**
     * Unsets the "Othr" element
     */
    public void unsetOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHR$12, 0);
        }
    }
}
