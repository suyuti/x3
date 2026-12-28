/*
 * XML Type:  OptionNumber1Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML OptionNumber1Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class OptionNumber1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice
{
    private static final long serialVersionUID = 1L;
    
    public OptionNumber1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Nb");
    private static final javax.xml.namespace.QName CD$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Cd");
    
    
    /**
     * Gets the "Nb" element
     */
    public java.lang.String getNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nb" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText xgetNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText)get_store().find_element_user(NB$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Nb" element
     */
    public boolean isSetNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NB$0) != 0;
        }
    }
    
    /**
     * Sets the "Nb" element
     */
    public void setNb(java.lang.String nb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NB$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NB$0);
            }
            target.setStringValue(nb);
        }
    }
    
    /**
     * Sets (as xml) the "Nb" element
     */
    public void xsetNb(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText nb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText)get_store().find_element_user(NB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact3NumericText)get_store().add_element_user(NB$0);
            }
            target.set(nb);
        }
    }
    
    /**
     * Unsets the "Nb" element
     */
    public void unsetNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NB$0, 0);
        }
    }
    
    /**
     * Gets the "Cd" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code.Enum getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CD$2, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Cd" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code xgetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code)get_store().find_element_user(CD$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Cd" element
     */
    public boolean isSetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CD$2) != 0;
        }
    }
    
    /**
     * Sets the "Cd" element
     */
    public void setCd(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code.Enum cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CD$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CD$2);
            }
            target.setEnumValue(cd);
        }
    }
    
    /**
     * Sets (as xml) the "Cd" element
     */
    public void xsetCd(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code)get_store().find_element_user(CD$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Code)get_store().add_element_user(CD$2);
            }
            target.set(cd);
        }
    }
    
    /**
     * Unsets the "Cd" element
     */
    public void unsetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CD$2, 0);
        }
    }
}
