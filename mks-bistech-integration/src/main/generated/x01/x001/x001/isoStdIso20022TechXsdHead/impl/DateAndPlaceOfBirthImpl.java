/*
 * XML Type:  DateAndPlaceOfBirth
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML DateAndPlaceOfBirth(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class DateAndPlaceOfBirthImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth
{
    private static final long serialVersionUID = 1L;
    
    public DateAndPlaceOfBirthImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BIRTHDT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "BirthDt");
    private static final javax.xml.namespace.QName PRVCOFBIRTH$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "PrvcOfBirth");
    private static final javax.xml.namespace.QName CITYOFBIRTH$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "CityOfBirth");
    private static final javax.xml.namespace.QName CTRYOFBIRTH$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "CtryOfBirth");
    
    
    /**
     * Gets the "BirthDt" element
     */
    public java.util.Calendar getBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.ISODate xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ISODate target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ISODate)get_store().find_element_user(BIRTHDT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "BirthDt" element
     */
    public void setBirthDt(java.util.Calendar birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$0);
            }
            target.setCalendarValue(birthDt);
        }
    }
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    public void xsetBirthDt(x01.x001.x001.isoStdIso20022TechXsdHead.ISODate birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ISODate target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ISODate)get_store().find_element_user(BIRTHDT$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.ISODate)get_store().add_element_user(BIRTHDT$0);
            }
            target.set(birthDt);
        }
    }
    
    /**
     * Gets the "PrvcOfBirth" element
     */
    public java.lang.String getPrvcOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVCOFBIRTH$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrvcOfBirth" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetPrvcOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(PRVCOFBIRTH$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrvcOfBirth" element
     */
    public boolean isSetPrvcOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRVCOFBIRTH$2) != 0;
        }
    }
    
    /**
     * Sets the "PrvcOfBirth" element
     */
    public void setPrvcOfBirth(java.lang.String prvcOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVCOFBIRTH$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRVCOFBIRTH$2);
            }
            target.setStringValue(prvcOfBirth);
        }
    }
    
    /**
     * Sets (as xml) the "PrvcOfBirth" element
     */
    public void xsetPrvcOfBirth(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text prvcOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(PRVCOFBIRTH$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(PRVCOFBIRTH$2);
            }
            target.set(prvcOfBirth);
        }
    }
    
    /**
     * Unsets the "PrvcOfBirth" element
     */
    public void unsetPrvcOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRVCOFBIRTH$2, 0);
        }
    }
    
    /**
     * Gets the "CityOfBirth" element
     */
    public java.lang.String getCityOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITYOFBIRTH$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CityOfBirth" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetCityOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(CITYOFBIRTH$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CityOfBirth" element
     */
    public void setCityOfBirth(java.lang.String cityOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITYOFBIRTH$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITYOFBIRTH$4);
            }
            target.setStringValue(cityOfBirth);
        }
    }
    
    /**
     * Sets (as xml) the "CityOfBirth" element
     */
    public void xsetCityOfBirth(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text cityOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(CITYOFBIRTH$4, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(CITYOFBIRTH$4);
            }
            target.set(cityOfBirth);
        }
    }
    
    /**
     * Gets the "CtryOfBirth" element
     */
    public java.lang.String getCtryOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYOFBIRTH$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CtryOfBirth" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode xgetCtryOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode)get_store().find_element_user(CTRYOFBIRTH$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CtryOfBirth" element
     */
    public void setCtryOfBirth(java.lang.String ctryOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYOFBIRTH$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRYOFBIRTH$6);
            }
            target.setStringValue(ctryOfBirth);
        }
    }
    
    /**
     * Sets (as xml) the "CtryOfBirth" element
     */
    public void xsetCtryOfBirth(x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode ctryOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode)get_store().find_element_user(CTRYOFBIRTH$6, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode)get_store().add_element_user(CTRYOFBIRTH$6);
            }
            target.set(ctryOfBirth);
        }
    }
}
