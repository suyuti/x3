/*
 * XML Type:  MarketIdentification2Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML MarketIdentification2Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class MarketIdentification2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification2Choice
{
    private static final long serialVersionUID = 1L;
    
    public MarketIdentification2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MKTIDRCD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "MktIdrCd");
    private static final javax.xml.namespace.QName DESC$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Desc");
    
    
    /**
     * Gets the "MktIdrCd" element
     */
    public java.lang.String getMktIdrCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTIDRCD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MktIdrCd" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MICIdentifier xgetMktIdrCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MICIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MICIdentifier)get_store().find_element_user(MKTIDRCD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "MktIdrCd" element
     */
    public boolean isSetMktIdrCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTIDRCD$0) != 0;
        }
    }
    
    /**
     * Sets the "MktIdrCd" element
     */
    public void setMktIdrCd(java.lang.String mktIdrCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTIDRCD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKTIDRCD$0);
            }
            target.setStringValue(mktIdrCd);
        }
    }
    
    /**
     * Sets (as xml) the "MktIdrCd" element
     */
    public void xsetMktIdrCd(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MICIdentifier mktIdrCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MICIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MICIdentifier)get_store().find_element_user(MKTIDRCD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MICIdentifier)get_store().add_element_user(MKTIDRCD$0);
            }
            target.set(mktIdrCd);
        }
    }
    
    /**
     * Unsets the "MktIdrCd" element
     */
    public void unsetMktIdrCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTIDRCD$0, 0);
        }
    }
    
    /**
     * Gets the "Desc" element
     */
    public java.lang.String getDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Desc" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text)get_store().find_element_user(DESC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Desc" element
     */
    public boolean isSetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESC$2) != 0;
        }
    }
    
    /**
     * Sets the "Desc" element
     */
    public void setDesc(java.lang.String desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$2);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text)get_store().find_element_user(DESC$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text)get_store().add_element_user(DESC$2);
            }
            target.set(desc);
        }
    }
    
    /**
     * Unsets the "Desc" element
     */
    public void unsetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESC$2, 0);
        }
    }
}
