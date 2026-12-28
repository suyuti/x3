/*
 * XML Type:  SecuritiesAccount11
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesAccount11
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML SecuritiesAccount11(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class SecuritiesAccount11Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesAccount11
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesAccount11Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Id");
    private static final javax.xml.namespace.QName TP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Tp");
    private static final javax.xml.namespace.QName NM$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Nm");
    private static final javax.xml.namespace.QName DSGNT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Dsgnt");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(ID$0, 0);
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
    public void xsetId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Gets the "Tp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice)get_store().find_element_user(TP$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Tp" element
     */
    public boolean isSetTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TP$2) != 0;
        }
    }
    
    /**
     * Sets the "Tp" element
     */
    public void setTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice)get_store().find_element_user(TP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice)get_store().add_element_user(TP$2);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PurposeCode1Choice)get_store().add_element_user(TP$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Tp" element
     */
    public void unsetTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TP$2, 0);
        }
    }
    
    /**
     * Gets the "Nm" element
     */
    public java.lang.String getNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max70Text xgetNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max70Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max70Text)get_store().find_element_user(NM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Nm" element
     */
    public boolean isSetNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NM$4) != 0;
        }
    }
    
    /**
     * Sets the "Nm" element
     */
    public void setNm(java.lang.String nm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NM$4);
            }
            target.setStringValue(nm);
        }
    }
    
    /**
     * Sets (as xml) the "Nm" element
     */
    public void xsetNm(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max70Text nm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max70Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max70Text)get_store().find_element_user(NM$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max70Text)get_store().add_element_user(NM$4);
            }
            target.set(nm);
        }
    }
    
    /**
     * Unsets the "Nm" element
     */
    public void unsetNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NM$4, 0);
        }
    }
    
    /**
     * Gets the "Dsgnt" element
     */
    public java.lang.String getDsgnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DSGNT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Dsgnt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text xgetDsgnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(DSGNT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Dsgnt" element
     */
    public boolean isSetDsgnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DSGNT$6) != 0;
        }
    }
    
    /**
     * Sets the "Dsgnt" element
     */
    public void setDsgnt(java.lang.String dsgnt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DSGNT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DSGNT$6);
            }
            target.setStringValue(dsgnt);
        }
    }
    
    /**
     * Sets (as xml) the "Dsgnt" element
     */
    public void xsetDsgnt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text dsgnt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(DSGNT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().add_element_user(DSGNT$6);
            }
            target.set(dsgnt);
        }
    }
    
    /**
     * Unsets the "Dsgnt" element
     */
    public void unsetDsgnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DSGNT$6, 0);
        }
    }
}
