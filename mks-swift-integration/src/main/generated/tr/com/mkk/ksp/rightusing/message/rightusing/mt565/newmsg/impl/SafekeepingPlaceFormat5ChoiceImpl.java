/*
 * XML Type:  SafekeepingPlaceFormat5Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML SafekeepingPlaceFormat5Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class SafekeepingPlaceFormat5ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice
{
    private static final long serialVersionUID = 1L;
    
    public SafekeepingPlaceFormat5ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Id");
    private static final javax.xml.namespace.QName CTRY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Ctry");
    private static final javax.xml.namespace.QName TPANDID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "TpAndId");
    private static final javax.xml.namespace.QName PRTRY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Prtry");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5 getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5)get_store().find_element_user(ID$0, 0);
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
            return get_store().count_elements(ID$0) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5 id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5 addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndText5)get_store().add_element_user(ID$0);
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
            get_store().remove_element(ID$0, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().find_element_user(CTRY$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Ctry" element
     */
    public boolean isSetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CTRY$2) != 0;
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
    public void xsetCtry(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().find_element_user(CTRY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().add_element_user(CTRY$2);
            }
            target.set(ctry);
        }
    }
    
    /**
     * Unsets the "Ctry" element
     */
    public void unsetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CTRY$2, 0);
        }
    }
    
    /**
     * Gets the "TpAndId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1 getTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1)get_store().find_element_user(TPANDID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TpAndId" element
     */
    public boolean isSetTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TPANDID$4) != 0;
        }
    }
    
    /**
     * Sets the "TpAndId" element
     */
    public void setTpAndId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1 tpAndId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1)get_store().find_element_user(TPANDID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1)get_store().add_element_user(TPANDID$4);
            }
            target.set(tpAndId);
        }
    }
    
    /**
     * Appends and returns a new empty "TpAndId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1 addNewTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1)get_store().add_element_user(TPANDID$4);
            return target;
        }
    }
    
    /**
     * Unsets the "TpAndId" element
     */
    public void unsetTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TPANDID$4, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26)get_store().find_element_user(PRTRY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Prtry" element
     */
    public boolean isSetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRY$6) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26)get_store().find_element_user(PRTRY$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26)get_store().add_element_user(PRTRY$6);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification26)get_store().add_element_user(PRTRY$6);
            return target;
        }
    }
    
    /**
     * Unsets the "Prtry" element
     */
    public void unsetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRY$6, 0);
        }
    }
}
