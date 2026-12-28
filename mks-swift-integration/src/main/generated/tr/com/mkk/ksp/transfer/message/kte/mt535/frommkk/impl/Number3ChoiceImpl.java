/*
 * XML Type:  Number3Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML Number3Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class Number3ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice
{
    private static final long serialVersionUID = 1L;
    
    public Number3ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SHRT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Shrt");
    private static final javax.xml.namespace.QName LNG$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Lng");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact3NumericText xgetShrt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact3NumericText)get_store().find_element_user(SHRT$0, 0);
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
    public void xsetShrt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact3NumericText shrt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact3NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact3NumericText)get_store().find_element_user(SHRT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact3NumericText)get_store().add_element_user(SHRT$0);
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
    public java.lang.String getLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LNG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Lng" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact5NumericText xgetLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact5NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact5NumericText)get_store().find_element_user(LNG$2, 0);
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
    public void setLng(java.lang.String lng)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LNG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LNG$2);
            }
            target.setStringValue(lng);
        }
    }
    
    /**
     * Sets (as xml) the "Lng" element
     */
    public void xsetLng(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact5NumericText lng)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact5NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact5NumericText)get_store().find_element_user(LNG$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Exact5NumericText)get_store().add_element_user(LNG$2);
            }
            target.set(lng);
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
