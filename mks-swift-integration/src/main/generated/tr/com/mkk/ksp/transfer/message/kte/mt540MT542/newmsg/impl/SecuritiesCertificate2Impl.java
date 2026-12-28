/*
 * XML Type:  SecuritiesCertificate2
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesCertificate2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML SecuritiesCertificate2(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class SecuritiesCertificate2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesCertificate2
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesCertificate2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Nb");
    private static final javax.xml.namespace.QName ISSR$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Issr");
    private static final javax.xml.namespace.QName SCHMENM$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SchmeNm");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax30Text xgetNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax30Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax30Text)get_store().find_element_user(NB$0, 0);
            return target;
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
    public void xsetNb(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax30Text nb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax30Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax30Text)get_store().find_element_user(NB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax30Text)get_store().add_element_user(NB$0);
            }
            target.set(nb);
        }
    }
    
    /**
     * Gets the "Issr" element
     */
    public java.lang.String getIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Issr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText xgetIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText)get_store().find_element_user(ISSR$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Issr" element
     */
    public boolean isSetIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSR$2) != 0;
        }
    }
    
    /**
     * Sets the "Issr" element
     */
    public void setIssr(java.lang.String issr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSR$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSR$2);
            }
            target.setStringValue(issr);
        }
    }
    
    /**
     * Sets (as xml) the "Issr" element
     */
    public void xsetIssr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText issr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText)get_store().find_element_user(ISSR$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText)get_store().add_element_user(ISSR$2);
            }
            target.set(issr);
        }
    }
    
    /**
     * Unsets the "Issr" element
     */
    public void unsetIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSR$2, 0);
        }
    }
    
    /**
     * Gets the "SchmeNm" element
     */
    public java.lang.String getSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHMENM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SchmeNm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText xgetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText)get_store().find_element_user(SCHMENM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "SchmeNm" element
     */
    public boolean isSetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCHMENM$4) != 0;
        }
    }
    
    /**
     * Sets the "SchmeNm" element
     */
    public void setSchmeNm(java.lang.String schmeNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHMENM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCHMENM$4);
            }
            target.setStringValue(schmeNm);
        }
    }
    
    /**
     * Sets (as xml) the "SchmeNm" element
     */
    public void xsetSchmeNm(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText schmeNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText)get_store().find_element_user(SCHMENM$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Max4AlphaNumericText)get_store().add_element_user(SCHMENM$4);
            }
            target.set(schmeNm);
        }
    }
    
    /**
     * Unsets the "SchmeNm" element
     */
    public void unsetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCHMENM$4, 0);
        }
    }
}
