/*
 * XML Type:  Number4Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Number4Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML Number4Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class Number4ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Number4Choice
{
    private static final long serialVersionUID = 1L;
    
    public Number4ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SHRT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Shrt");
    private static final javax.xml.namespace.QName LNG$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Lng");
    
    
    /**
     * Gets the "Shrt" element
     */
    public java.lang.String getShrt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Shrt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Exact3NumericText xgetShrt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Exact3NumericText)get_store().find_element_user(SHRT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Shrt" element
     */
    public boolean isSetShrt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHRT$0) != 0;
        }
    }
    
    /**
     * Sets the "Shrt" element
     */
    public void setShrt(java.lang.String shrt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHRT$0);
            }
            target.setStringValue(shrt);
        }
    }
    
    /**
     * Sets (as xml) the "Shrt" element
     */
    public void xsetShrt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Exact3NumericText shrt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Exact3NumericText)get_store().find_element_user(SHRT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Exact3NumericText)get_store().add_element_user(SHRT$0);
            }
            target.set(shrt);
        }
    }
    
    /**
     * Unsets the "Shrt" element
     */
    public void unsetShrt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHRT$0, 0);
        }
    }
    
    /**
     * Gets the "Lng" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18 getLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18)get_store().find_element_user(LNG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Lng" element
     */
    public boolean isSetLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LNG$2) != 0;
        }
    }
    
    /**
     * Sets the "Lng" element
     */
    public void setLng(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18 lng)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18)get_store().find_element_user(LNG$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18)get_store().add_element_user(LNG$2);
            }
            target.set(lng);
        }
    }
    
    /**
     * Appends and returns a new empty "Lng" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18 addNewLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification18)get_store().add_element_user(LNG$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Lng" element
     */
    public void unsetLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LNG$2, 0);
        }
    }
}
