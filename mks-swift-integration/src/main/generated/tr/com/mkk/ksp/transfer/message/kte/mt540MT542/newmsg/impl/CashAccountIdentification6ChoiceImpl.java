/*
 * XML Type:  CashAccountIdentification6Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML CashAccountIdentification6Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class CashAccountIdentification6ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice
{
    private static final long serialVersionUID = 1L;
    
    public CashAccountIdentification6ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName IBAN$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "IBAN");
    private static final javax.xml.namespace.QName PRTRY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Prtry");
    
    
    /**
     * Gets the "IBAN" element
     */
    public java.lang.String getIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IBAN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IBAN" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.IBAN2007Identifier xgetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.IBAN2007Identifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.IBAN2007Identifier)get_store().find_element_user(IBAN$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "IBAN" element
     */
    public boolean isSetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IBAN$0) != 0;
        }
    }
    
    /**
     * Sets the "IBAN" element
     */
    public void setIBAN(java.lang.String iban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IBAN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IBAN$0);
            }
            target.setStringValue(iban);
        }
    }
    
    /**
     * Sets (as xml) the "IBAN" element
     */
    public void xsetIBAN(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.IBAN2007Identifier iban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.IBAN2007Identifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.IBAN2007Identifier)get_store().find_element_user(IBAN$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.IBAN2007Identifier)get_store().add_element_user(IBAN$0);
            }
            target.set(iban);
        }
    }
    
    /**
     * Unsets the "IBAN" element
     */
    public void unsetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IBAN$0, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public java.lang.String getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINX2Max34Text xgetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINX2Max34Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINX2Max34Text)get_store().find_element_user(PRTRY$2, 0);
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
            return get_store().count_elements(PRTRY$2) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(java.lang.String prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRTRY$2);
            }
            target.setStringValue(prtry);
        }
    }
    
    /**
     * Sets (as xml) the "Prtry" element
     */
    public void xsetPrtry(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINX2Max34Text prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINX2Max34Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINX2Max34Text)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINX2Max34Text)get_store().add_element_user(PRTRY$2);
            }
            target.set(prtry);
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
            get_store().remove_element(PRTRY$2, 0);
        }
    }
}
