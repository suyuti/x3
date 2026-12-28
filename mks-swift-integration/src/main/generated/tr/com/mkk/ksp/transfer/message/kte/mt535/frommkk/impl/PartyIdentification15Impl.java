/*
 * XML Type:  PartyIdentification15
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML PartyIdentification15(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class PartyIdentification15Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification15Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CTRY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Ctry");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Id");
    
    
    /**
     * Gets the "Ctry" element
     */
    public java.lang.String getCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$0, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().find_element_user(CTRY$0, 0);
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
            return get_store().count_elements(CTRY$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRY$0);
            }
            target.setStringValue(ctry);
        }
    }
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    public void xsetCtry(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().find_element_user(CTRY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().add_element_user(CTRY$0);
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
            get_store().remove_element(CTRY$0, 0);
        }
    }
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(ID$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().add_element_user(ID$2);
            }
            target.set(id);
        }
    }
}
