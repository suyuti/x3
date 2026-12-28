/*
 * XML Type:  FinancialInstitutionIdentification8
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML FinancialInstitutionIdentification8(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class FinancialInstitutionIdentification8Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8
{
    private static final long serialVersionUID = 1L;
    
    public FinancialInstitutionIdentification8Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BICFI$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "BICFI");
    private static final javax.xml.namespace.QName CLRSYSMMBID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "ClrSysMmbId");
    private static final javax.xml.namespace.QName NM$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Nm");
    private static final javax.xml.namespace.QName PSTLADR$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "PstlAdr");
    private static final javax.xml.namespace.QName OTHR$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Othr");
    
    
    /**
     * Gets the "BICFI" element
     */
    public java.lang.String getBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BICFI$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BICFI" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BICFIIdentifier xgetBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BICFIIdentifier target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BICFIIdentifier)get_store().find_element_user(BICFI$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BICFI" element
     */
    public boolean isSetBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BICFI$0) != 0;
        }
    }
    
    /**
     * Sets the "BICFI" element
     */
    public void setBICFI(java.lang.String bicfi)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BICFI$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BICFI$0);
            }
            target.setStringValue(bicfi);
        }
    }
    
    /**
     * Sets (as xml) the "BICFI" element
     */
    public void xsetBICFI(x01.x001.x001.isoStdIso20022TechXsdHead.BICFIIdentifier bicfi)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BICFIIdentifier target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BICFIIdentifier)get_store().find_element_user(BICFI$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.BICFIIdentifier)get_store().add_element_user(BICFI$0);
            }
            target.set(bicfi);
        }
    }
    
    /**
     * Unsets the "BICFI" element
     */
    public void unsetBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BICFI$0, 0);
        }
    }
    
    /**
     * Gets the "ClrSysMmbId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2 getClrSysMmbId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2)get_store().find_element_user(CLRSYSMMBID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ClrSysMmbId" element
     */
    public boolean isSetClrSysMmbId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLRSYSMMBID$2) != 0;
        }
    }
    
    /**
     * Sets the "ClrSysMmbId" element
     */
    public void setClrSysMmbId(x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2 clrSysMmbId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2)get_store().find_element_user(CLRSYSMMBID$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2)get_store().add_element_user(CLRSYSMMBID$2);
            }
            target.set(clrSysMmbId);
        }
    }
    
    /**
     * Appends and returns a new empty "ClrSysMmbId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2 addNewClrSysMmbId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ClearingSystemMemberIdentification2)get_store().add_element_user(CLRSYSMMBID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "ClrSysMmbId" element
     */
    public void unsetClrSysMmbId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLRSYSMMBID$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$4, 0);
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
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text)get_store().find_element_user(NM$4, 0);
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
            return get_store().count_elements(NM$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NM$4);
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
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text)get_store().find_element_user(NM$4, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text)get_store().add_element_user(NM$4);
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
            get_store().remove_element(NM$4, 0);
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
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6)get_store().find_element_user(PSTLADR$6, 0);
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
            return get_store().count_elements(PSTLADR$6) != 0;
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
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6)get_store().find_element_user(PSTLADR$6, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6)get_store().add_element_user(PSTLADR$6);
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
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6)get_store().add_element_user(PSTLADR$6);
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
            get_store().remove_element(PSTLADR$6, 0);
        }
    }
    
    /**
     * Gets the "Othr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1 getOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1)get_store().find_element_user(OTHR$8, 0);
            if (target == null)
            {
                return null;
            }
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
            return get_store().count_elements(OTHR$8) != 0;
        }
    }
    
    /**
     * Sets the "Othr" element
     */
    public void setOthr(x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1 othr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1)get_store().find_element_user(OTHR$8, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1)get_store().add_element_user(OTHR$8);
            }
            target.set(othr);
        }
    }
    
    /**
     * Appends and returns a new empty "Othr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1 addNewOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericFinancialIdentification1)get_store().add_element_user(OTHR$8);
            return target;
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
            get_store().remove_element(OTHR$8, 0);
        }
    }
}
