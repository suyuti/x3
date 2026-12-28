/*
 * XML Type:  AlternatePartyIdentification2
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML AlternatePartyIdentification2(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class AlternatePartyIdentification2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2
{
    private static final long serialVersionUID = 1L;
    
    public AlternatePartyIdentification2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName IDTP$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "IdTp");
    private static final javax.xml.namespace.QName CTRY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Ctry");
    private static final javax.xml.namespace.QName ALTRNID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "AltrnId");
    
    
    /**
     * Gets the "IdTp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice getIdTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice)get_store().find_element_user(IDTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "IdTp" element
     */
    public void setIdTp(x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice idTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice)get_store().find_element_user(IDTP$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice)get_store().add_element_user(IDTP$0);
            }
            target.set(idTp);
        }
    }
    
    /**
     * Appends and returns a new empty "IdTp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice addNewIdTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.IdentificationType4Choice)get_store().add_element_user(IDTP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Ctry" element
     */
    public java.lang.String getCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ctry" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode)get_store().find_element_user(CTRY$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Ctry" element
     */
    public void setCtry(java.lang.String ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRY$2);
            }
            target.setStringValue(ctry);
        }
    }
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    public void xsetCtry(x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode)get_store().find_element_user(CTRY$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode)get_store().add_element_user(CTRY$2);
            }
            target.set(ctry);
        }
    }
    
    /**
     * Gets the "AltrnId" element
     */
    public java.lang.String getAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ALTRNID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AltrnId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ALTRNID$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AltrnId" element
     */
    public void setAltrnId(java.lang.String altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ALTRNID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ALTRNID$4);
            }
            target.setStringValue(altrnId);
        }
    }
    
    /**
     * Sets (as xml) the "AltrnId" element
     */
    public void xsetAltrnId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ALTRNID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ALTRNID$4);
            }
            target.set(altrnId);
        }
    }
}
