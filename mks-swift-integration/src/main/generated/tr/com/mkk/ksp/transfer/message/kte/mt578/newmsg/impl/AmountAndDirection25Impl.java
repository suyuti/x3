/*
 * XML Type:  AmountAndDirection25
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML AmountAndDirection25(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class AmountAndDirection25Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25
{
    private static final long serialVersionUID = 1L;
    
    public AmountAndDirection25Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "Amt");
    private static final javax.xml.namespace.QName CDTDBTIND$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "CdtDbtInd");
    private static final javax.xml.namespace.QName ORGNLCCYANDORDRDAMT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "OrgnlCcyAndOrdrdAmt");
    private static final javax.xml.namespace.QName FXDTLS$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "FXDtls");
    private static final javax.xml.namespace.QName VALDT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "ValDt");
    
    
    /**
     * Gets the "Amt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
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
    public void setAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount)get_store().add_element_user(AMT$0);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveCurrencyAndAmount)get_store().add_element_user(AMT$0);
            return target;
        }
    }
    
    /**
     * Gets the "CdtDbtInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode.Enum getCdtDbtInd()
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
            return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode xgetCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CdtDbtInd" element
     */
    public void setCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode.Enum cdtDbtInd)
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
    public void xsetCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode cdtDbtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode)get_store().add_element_user(CDTDBTIND$2);
            }
            target.set(cdtDbtInd);
        }
    }
    
    /**
     * Gets the "OrgnlCcyAndOrdrdAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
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
    public void setOrgnlCcyAndOrdrdAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
            }
            target.set(orgnlCcyAndOrdrdAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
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
    
    /**
     * Gets the "FXDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12 getFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12)get_store().find_element_user(FXDTLS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FXDtls" element
     */
    public boolean isSetFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FXDTLS$6) != 0;
        }
    }
    
    /**
     * Sets the "FXDtls" element
     */
    public void setFXDtls(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12 fxDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12)get_store().find_element_user(FXDTLS$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12)get_store().add_element_user(FXDTLS$6);
            }
            target.set(fxDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "FXDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12 addNewFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12)get_store().add_element_user(FXDTLS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "FXDtls" element
     */
    public void unsetFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FXDTLS$6, 0);
        }
    }
    
    /**
     * Gets the "ValDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice getValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice)get_store().find_element_user(VALDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ValDt" element
     */
    public boolean isSetValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALDT$8) != 0;
        }
    }
    
    /**
     * Sets the "ValDt" element
     */
    public void setValDt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice valDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice)get_store().find_element_user(VALDT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice)get_store().add_element_user(VALDT$8);
            }
            target.set(valDt);
        }
    }
    
    /**
     * Appends and returns a new empty "ValDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice addNewValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice)get_store().add_element_user(VALDT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "ValDt" element
     */
    public void unsetValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALDT$8, 0);
        }
    }
}
