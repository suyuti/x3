/*
 * XML Type:  AmountAndDirection12
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML AmountAndDirection12(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class AmountAndDirection12Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12
{
    private static final long serialVersionUID = 1L;
    
    public AmountAndDirection12Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Amt");
    private static final javax.xml.namespace.QName CDTDBTIND$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "CdtDbtInd");
    private static final javax.xml.namespace.QName ORGNLCCYANDORDRDAMT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "OrgnlCcyAndOrdrdAmt");
    
    
    /**
     * Gets the "Amt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Amt" element
     */
    public void setAmt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount)get_store().add_element_user(AMT$0);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveCurrencyAndAmount)get_store().add_element_user(AMT$0);
            return target;
        }
    }
    
    /**
     * Gets the "CdtDbtInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode.Enum getCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CDTDBTIND$2, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode xgetCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CdtDbtInd" element
     */
    public void setCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode.Enum cdtDbtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CDTDBTIND$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CDTDBTIND$2);
            }
            target.setEnumValue(cdtDbtInd);
        }
    }
    
    /**
     * Sets (as xml) the "CdtDbtInd" element
     */
    public void xsetCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode cdtDbtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CreditDebitCode)get_store().add_element_user(CDTDBTIND$2);
            }
            target.set(cdtDbtInd);
        }
    }
    
    /**
     * Gets the "OrgnlCcyAndOrdrdAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OrgnlCcyAndOrdrdAmt" element
     */
    public boolean isSetOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGNLCCYANDORDRDAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "OrgnlCcyAndOrdrdAmt" element
     */
    public void setOrgnlCcyAndOrdrdAmt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
            }
            target.set(orgnlCcyAndOrdrdAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "OrgnlCcyAndOrdrdAmt" element
     */
    public void unsetOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGNLCCYANDORDRDAMT$4, 0);
        }
    }
}
