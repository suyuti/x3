/*
 * XML Type:  DocumentNumber2Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML DocumentNumber2Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class DocumentNumber2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice
{
    private static final long serialVersionUID = 1L;
    
    public DocumentNumber2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SHRTNB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ShrtNb");
    private static final javax.xml.namespace.QName LNGNB$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "LngNb");
    private static final javax.xml.namespace.QName PRTRYNB$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PrtryNb");
    
    
    /**
     * Gets the "ShrtNb" element
     */
    public java.lang.String getShrtNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ShrtNb" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText xgetShrtNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText)get_store().find_element_user(SHRTNB$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ShrtNb" element
     */
    public boolean isSetShrtNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHRTNB$0) != 0;
        }
    }
    
    /**
     * Sets the "ShrtNb" element
     */
    public void setShrtNb(java.lang.String shrtNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTNB$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHRTNB$0);
            }
            target.setStringValue(shrtNb);
        }
    }
    
    /**
     * Sets (as xml) the "ShrtNb" element
     */
    public void xsetShrtNb(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText shrtNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText)get_store().find_element_user(SHRTNB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText)get_store().add_element_user(SHRTNB$0);
            }
            target.set(shrtNb);
        }
    }
    
    /**
     * Unsets the "ShrtNb" element
     */
    public void unsetShrtNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHRTNB$0, 0);
        }
    }
    
    /**
     * Gets the "LngNb" element
     */
    public java.lang.String getLngNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LNGNB$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LngNb" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISO20022MessageIdentificationText xgetLngNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISO20022MessageIdentificationText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISO20022MessageIdentificationText)get_store().find_element_user(LNGNB$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "LngNb" element
     */
    public boolean isSetLngNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LNGNB$2) != 0;
        }
    }
    
    /**
     * Sets the "LngNb" element
     */
    public void setLngNb(java.lang.String lngNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LNGNB$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LNGNB$2);
            }
            target.setStringValue(lngNb);
        }
    }
    
    /**
     * Sets (as xml) the "LngNb" element
     */
    public void xsetLngNb(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISO20022MessageIdentificationText lngNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISO20022MessageIdentificationText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISO20022MessageIdentificationText)get_store().find_element_user(LNGNB$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISO20022MessageIdentificationText)get_store().add_element_user(LNGNB$2);
            }
            target.set(lngNb);
        }
    }
    
    /**
     * Unsets the "LngNb" element
     */
    public void unsetLngNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LNGNB$2, 0);
        }
    }
    
    /**
     * Gets the "PrtryNb" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 getPrtryNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23)get_store().find_element_user(PRTRYNB$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrtryNb" element
     */
    public boolean isSetPrtryNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRYNB$4) != 0;
        }
    }
    
    /**
     * Sets the "PrtryNb" element
     */
    public void setPrtryNb(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 prtryNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23)get_store().find_element_user(PRTRYNB$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23)get_store().add_element_user(PRTRYNB$4);
            }
            target.set(prtryNb);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryNb" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 addNewPrtryNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23)get_store().add_element_user(PRTRYNB$4);
            return target;
        }
    }
    
    /**
     * Unsets the "PrtryNb" element
     */
    public void unsetPrtryNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRYNB$4, 0);
        }
    }
}
