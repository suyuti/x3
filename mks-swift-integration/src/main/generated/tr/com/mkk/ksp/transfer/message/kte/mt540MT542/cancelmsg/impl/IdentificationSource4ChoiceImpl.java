/*
 * XML Type:  IdentificationSource4Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.IdentificationSource4Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML IdentificationSource4Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class IdentificationSource4ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.IdentificationSource4Choice
{
    private static final long serialVersionUID = 1L;
    
    public IdentificationSource4ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Cd");
    private static final javax.xml.namespace.QName PRTRY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Prtry");
    
    
    /**
     * Gets the "Cd" element
     */
    public java.lang.String getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ExternalFinancialInstrumentIdentificationType1Code xgetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ExternalFinancialInstrumentIdentificationType1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ExternalFinancialInstrumentIdentificationType1Code)get_store().find_element_user(CD$0, 0);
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
            return get_store().count_elements(CD$0) != 0;
        }
    }
    
    /**
     * Sets the "Cd" element
     */
    public void setCd(java.lang.String cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CD$0);
            }
            target.setStringValue(cd);
        }
    }
    
    /**
     * Sets (as xml) the "Cd" element
     */
    public void xsetCd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ExternalFinancialInstrumentIdentificationType1Code cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ExternalFinancialInstrumentIdentificationType1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ExternalFinancialInstrumentIdentificationType1Code)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ExternalFinancialInstrumentIdentificationType1Code)get_store().add_element_user(CD$0);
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
            get_store().remove_element(CD$0, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINExact2Text xgetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINExact2Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINExact2Text)get_store().find_element_user(PRTRY$2, 0);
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
    public void xsetPrtry(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINExact2Text prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINExact2Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINExact2Text)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINExact2Text)get_store().add_element_user(PRTRY$2);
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
