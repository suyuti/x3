/*
 * XML Type:  DocumentIdentification18
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML DocumentIdentification18(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class DocumentIdentification18Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18
{
    private static final long serialVersionUID = 1L;
    
    public DocumentIdentification18Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Id");
    private static final javax.xml.namespace.QName CREDTTM$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CreDtTm");
    private static final javax.xml.namespace.QName CPYDPLCT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CpyDplct");
    private static final javax.xml.namespace.QName CHNGINSTRIND$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ChngInstrInd");
    
    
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ID$0, 0);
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
    public void xsetId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Gets the "CreDtTm" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice getCreDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice)get_store().find_element_user(CREDTTM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreDtTm" element
     */
    public boolean isSetCreDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDTTM$2) != 0;
        }
    }
    
    /**
     * Sets the "CreDtTm" element
     */
    public void setCreDtTm(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice creDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice)get_store().find_element_user(CREDTTM$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice)get_store().add_element_user(CREDTTM$2);
            }
            target.set(creDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "CreDtTm" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice addNewCreDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice)get_store().add_element_user(CREDTTM$2);
            return target;
        }
    }
    
    /**
     * Unsets the "CreDtTm" element
     */
    public void unsetCreDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDTTM$2, 0);
        }
    }
    
    /**
     * Gets the "CpyDplct" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code.Enum getCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CPYDPLCT$4, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CpyDplct" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code xgetCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code)get_store().find_element_user(CPYDPLCT$4, 0);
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
            return get_store().count_elements(CPYDPLCT$4) != 0;
        }
    }
    
    /**
     * Sets the "CpyDplct" element
     */
    public void setCpyDplct(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code.Enum cpyDplct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CPYDPLCT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CPYDPLCT$4);
            }
            target.setEnumValue(cpyDplct);
        }
    }
    
    /**
     * Sets (as xml) the "CpyDplct" element
     */
    public void xsetCpyDplct(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code cpyDplct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code)get_store().find_element_user(CPYDPLCT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CopyDuplicate1Code)get_store().add_element_user(CPYDPLCT$4);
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
            get_store().remove_element(CPYDPLCT$4, 0);
        }
    }
    
    /**
     * Gets the "ChngInstrInd" element
     */
    public boolean getChngInstrInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHNGINSTRIND$6, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChngInstrInd" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator xgetChngInstrInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator)get_store().find_element_user(CHNGINSTRIND$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChngInstrInd" element
     */
    public boolean isSetChngInstrInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHNGINSTRIND$6) != 0;
        }
    }
    
    /**
     * Sets the "ChngInstrInd" element
     */
    public void setChngInstrInd(boolean chngInstrInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHNGINSTRIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHNGINSTRIND$6);
            }
            target.setBooleanValue(chngInstrInd);
        }
    }
    
    /**
     * Sets (as xml) the "ChngInstrInd" element
     */
    public void xsetChngInstrInd(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator chngInstrInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator)get_store().find_element_user(CHNGINSTRIND$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator)get_store().add_element_user(CHNGINSTRIND$6);
            }
            target.set(chngInstrInd);
        }
    }
    
    /**
     * Unsets the "ChngInstrInd" element
     */
    public void unsetChngInstrInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHNGINSTRIND$6, 0);
        }
    }
}
