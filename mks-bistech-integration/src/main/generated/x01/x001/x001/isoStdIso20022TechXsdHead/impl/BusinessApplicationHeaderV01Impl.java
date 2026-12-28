/*
 * XML Type:  BusinessApplicationHeaderV01
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML BusinessApplicationHeaderV01(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class BusinessApplicationHeaderV01Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01
{
    private static final long serialVersionUID = 1L;
    
    public BusinessApplicationHeaderV01Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHARSET$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "CharSet");
    private static final javax.xml.namespace.QName FR$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Fr");
    private static final javax.xml.namespace.QName TO$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "To");
    private static final javax.xml.namespace.QName BIZMSGIDR$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "BizMsgIdr");
    private static final javax.xml.namespace.QName MSGDEFIDR$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "MsgDefIdr");
    private static final javax.xml.namespace.QName BIZSVC$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "BizSvc");
    private static final javax.xml.namespace.QName CREDT$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "CreDt");
    private static final javax.xml.namespace.QName CPYDPLCT$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "CpyDplct");
    private static final javax.xml.namespace.QName PSSBLDPLCT$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "PssblDplct");
    private static final javax.xml.namespace.QName PRTY$18 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Prty");
    private static final javax.xml.namespace.QName SGNTR$20 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Sgntr");
    private static final javax.xml.namespace.QName RLTD$22 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Rltd");
    
    
    /**
     * Gets the "CharSet" element
     */
    public java.lang.String getCharSet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARSET$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CharSet" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.UnicodeChartsCode xgetCharSet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.UnicodeChartsCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.UnicodeChartsCode)get_store().find_element_user(CHARSET$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CharSet" element
     */
    public boolean isSetCharSet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARSET$0) != 0;
        }
    }
    
    /**
     * Sets the "CharSet" element
     */
    public void setCharSet(java.lang.String charSet)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARSET$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARSET$0);
            }
            target.setStringValue(charSet);
        }
    }
    
    /**
     * Sets (as xml) the "CharSet" element
     */
    public void xsetCharSet(x01.x001.x001.isoStdIso20022TechXsdHead.UnicodeChartsCode charSet)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.UnicodeChartsCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.UnicodeChartsCode)get_store().find_element_user(CHARSET$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.UnicodeChartsCode)get_store().add_element_user(CHARSET$0);
            }
            target.set(charSet);
        }
    }
    
    /**
     * Unsets the "CharSet" element
     */
    public void unsetCharSet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARSET$0, 0);
        }
    }
    
    /**
     * Gets the "Fr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice getFr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice)get_store().find_element_user(FR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Fr" element
     */
    public void setFr(x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice fr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice)get_store().find_element_user(FR$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice)get_store().add_element_user(FR$2);
            }
            target.set(fr);
        }
    }
    
    /**
     * Appends and returns a new empty "Fr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice addNewFr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice)get_store().add_element_user(FR$2);
            return target;
        }
    }
    
    /**
     * Gets the "To" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice getTo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice)get_store().find_element_user(TO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "To" element
     */
    public void setTo(x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice to)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice)get_store().find_element_user(TO$4, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice)get_store().add_element_user(TO$4);
            }
            target.set(to);
        }
    }
    
    /**
     * Appends and returns a new empty "To" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice addNewTo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice)get_store().add_element_user(TO$4);
            return target;
        }
    }
    
    /**
     * Gets the "BizMsgIdr" element
     */
    public java.lang.String getBizMsgIdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIZMSGIDR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BizMsgIdr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetBizMsgIdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(BIZMSGIDR$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "BizMsgIdr" element
     */
    public void setBizMsgIdr(java.lang.String bizMsgIdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIZMSGIDR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIZMSGIDR$6);
            }
            target.setStringValue(bizMsgIdr);
        }
    }
    
    /**
     * Sets (as xml) the "BizMsgIdr" element
     */
    public void xsetBizMsgIdr(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text bizMsgIdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(BIZMSGIDR$6, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(BIZMSGIDR$6);
            }
            target.set(bizMsgIdr);
        }
    }
    
    /**
     * Gets the "MsgDefIdr" element
     */
    public java.lang.String getMsgDefIdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MSGDEFIDR$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MsgDefIdr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetMsgDefIdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(MSGDEFIDR$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "MsgDefIdr" element
     */
    public void setMsgDefIdr(java.lang.String msgDefIdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MSGDEFIDR$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MSGDEFIDR$8);
            }
            target.setStringValue(msgDefIdr);
        }
    }
    
    /**
     * Sets (as xml) the "MsgDefIdr" element
     */
    public void xsetMsgDefIdr(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text msgDefIdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(MSGDEFIDR$8, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(MSGDEFIDR$8);
            }
            target.set(msgDefIdr);
        }
    }
    
    /**
     * Gets the "BizSvc" element
     */
    public java.lang.String getBizSvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIZSVC$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BizSvc" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetBizSvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(BIZSVC$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "BizSvc" element
     */
    public boolean isSetBizSvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BIZSVC$10) != 0;
        }
    }
    
    /**
     * Sets the "BizSvc" element
     */
    public void setBizSvc(java.lang.String bizSvc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIZSVC$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIZSVC$10);
            }
            target.setStringValue(bizSvc);
        }
    }
    
    /**
     * Sets (as xml) the "BizSvc" element
     */
    public void xsetBizSvc(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text bizSvc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(BIZSVC$10, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(BIZSVC$10);
            }
            target.set(bizSvc);
        }
    }
    
    /**
     * Unsets the "BizSvc" element
     */
    public void unsetBizSvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BIZSVC$10, 0);
        }
    }
    
    /**
     * Gets the "CreDt" element
     */
    public java.util.Calendar getCreDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreDt" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.ISONormalisedDateTime xgetCreDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ISONormalisedDateTime target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ISONormalisedDateTime)get_store().find_element_user(CREDT$12, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CreDt" element
     */
    public void setCreDt(java.util.Calendar creDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDT$12);
            }
            target.setCalendarValue(creDt);
        }
    }
    
    /**
     * Sets (as xml) the "CreDt" element
     */
    public void xsetCreDt(x01.x001.x001.isoStdIso20022TechXsdHead.ISONormalisedDateTime creDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.ISONormalisedDateTime target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.ISONormalisedDateTime)get_store().find_element_user(CREDT$12, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.ISONormalisedDateTime)get_store().add_element_user(CREDT$12);
            }
            target.set(creDt);
        }
    }
    
    /**
     * Gets the "CpyDplct" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code.Enum getCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CPYDPLCT$14, 0);
            if (target == null)
            {
                return null;
            }
            return (x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CpyDplct" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code xgetCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code)get_store().find_element_user(CPYDPLCT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CpyDplct" element
     */
    public boolean isSetCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CPYDPLCT$14) != 0;
        }
    }
    
    /**
     * Sets the "CpyDplct" element
     */
    public void setCpyDplct(x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code.Enum cpyDplct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CPYDPLCT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CPYDPLCT$14);
            }
            target.setEnumValue(cpyDplct);
        }
    }
    
    /**
     * Sets (as xml) the "CpyDplct" element
     */
    public void xsetCpyDplct(x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code cpyDplct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code)get_store().find_element_user(CPYDPLCT$14, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code)get_store().add_element_user(CPYDPLCT$14);
            }
            target.set(cpyDplct);
        }
    }
    
    /**
     * Unsets the "CpyDplct" element
     */
    public void unsetCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CPYDPLCT$14, 0);
        }
    }
    
    /**
     * Gets the "PssblDplct" element
     */
    public boolean getPssblDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PSSBLDPLCT$16, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "PssblDplct" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.YesNoIndicator xgetPssblDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.YesNoIndicator target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.YesNoIndicator)get_store().find_element_user(PSSBLDPLCT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "PssblDplct" element
     */
    public boolean isSetPssblDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PSSBLDPLCT$16) != 0;
        }
    }
    
    /**
     * Sets the "PssblDplct" element
     */
    public void setPssblDplct(boolean pssblDplct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PSSBLDPLCT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PSSBLDPLCT$16);
            }
            target.setBooleanValue(pssblDplct);
        }
    }
    
    /**
     * Sets (as xml) the "PssblDplct" element
     */
    public void xsetPssblDplct(x01.x001.x001.isoStdIso20022TechXsdHead.YesNoIndicator pssblDplct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.YesNoIndicator target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.YesNoIndicator)get_store().find_element_user(PSSBLDPLCT$16, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.YesNoIndicator)get_store().add_element_user(PSSBLDPLCT$16);
            }
            target.set(pssblDplct);
        }
    }
    
    /**
     * Unsets the "PssblDplct" element
     */
    public void unsetPssblDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PSSBLDPLCT$16, 0);
        }
    }
    
    /**
     * Gets the "Prty" element
     */
    public java.lang.String getPrty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTY$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Prty" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BusinessMessagePriorityCode xgetPrty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessMessagePriorityCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessMessagePriorityCode)get_store().find_element_user(PRTY$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "Prty" element
     */
    public boolean isSetPrty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTY$18) != 0;
        }
    }
    
    /**
     * Sets the "Prty" element
     */
    public void setPrty(java.lang.String prty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTY$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRTY$18);
            }
            target.setStringValue(prty);
        }
    }
    
    /**
     * Sets (as xml) the "Prty" element
     */
    public void xsetPrty(x01.x001.x001.isoStdIso20022TechXsdHead.BusinessMessagePriorityCode prty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessMessagePriorityCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessMessagePriorityCode)get_store().find_element_user(PRTY$18, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessMessagePriorityCode)get_store().add_element_user(PRTY$18);
            }
            target.set(prty);
        }
    }
    
    /**
     * Unsets the "Prty" element
     */
    public void unsetPrty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTY$18, 0);
        }
    }
    
    /**
     * Gets the "Sgntr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope getSgntr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope)get_store().find_element_user(SGNTR$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Sgntr" element
     */
    public boolean isSetSgntr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SGNTR$20) != 0;
        }
    }
    
    /**
     * Sets the "Sgntr" element
     */
    public void setSgntr(x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope sgntr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope)get_store().find_element_user(SGNTR$20, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope)get_store().add_element_user(SGNTR$20);
            }
            target.set(sgntr);
        }
    }
    
    /**
     * Appends and returns a new empty "Sgntr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope addNewSgntr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope)get_store().add_element_user(SGNTR$20);
            return target;
        }
    }
    
    /**
     * Unsets the "Sgntr" element
     */
    public void unsetSgntr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SGNTR$20, 0);
        }
    }
    
    /**
     * Gets the "Rltd" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1 getRltd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1)get_store().find_element_user(RLTD$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Rltd" element
     */
    public boolean isSetRltd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RLTD$22) != 0;
        }
    }
    
    /**
     * Sets the "Rltd" element
     */
    public void setRltd(x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1 rltd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1)get_store().find_element_user(RLTD$22, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1)get_store().add_element_user(RLTD$22);
            }
            target.set(rltd);
        }
    }
    
    /**
     * Appends and returns a new empty "Rltd" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1 addNewRltd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1)get_store().add_element_user(RLTD$22);
            return target;
        }
    }
    
    /**
     * Unsets the "Rltd" element
     */
    public void unsetRltd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RLTD$22, 0);
        }
    }
}
