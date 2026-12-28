/*
 * XML Type:  AmountAndDirection9
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection9
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML AmountAndDirection9(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class AmountAndDirection9Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection9
{
    private static final long serialVersionUID = 1L;
    
    public AmountAndDirection9Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Amt");
    private static final javax.xml.namespace.QName CDTDBTIND$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CdtDbtInd");
    private static final javax.xml.namespace.QName ORGNLCCYANDORDRDAMT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OrgnlCcyAndOrdrdAmt");
    private static final javax.xml.namespace.QName FXDTLS$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FXDtls");
    
    
    /**
     * Gets the "Amt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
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
    public void setAmt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(AMT$0);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(AMT$0);
            return target;
        }
    }
    
    /**
     * Gets the "CdtDbtInd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode.Enum getCdtDbtInd()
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
            return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode xgetCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CdtDbtInd" element
     */
    public boolean isSetCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CDTDBTIND$2) != 0;
        }
    }
    
    /**
     * Sets the "CdtDbtInd" element
     */
    public void setCdtDbtInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode.Enum cdtDbtInd)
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
    public void xsetCdtDbtInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode cdtDbtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode)get_store().add_element_user(CDTDBTIND$2);
            }
            target.set(cdtDbtInd);
        }
    }
    
    /**
     * Unsets the "CdtDbtInd" element
     */
    public void unsetCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CDTDBTIND$2, 0);
        }
    }
    
    /**
     * Gets the "OrgnlCcyAndOrdrdAmt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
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
    public void setOrgnlCcyAndOrdrdAmt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
            }
            target.set(orgnlCcyAndOrdrdAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11 getFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11)get_store().find_element_user(FXDTLS$6, 0);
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
    public void setFXDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11 fxDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11)get_store().find_element_user(FXDTLS$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11)get_store().add_element_user(FXDTLS$6);
            }
            target.set(fxDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "FXDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11 addNewFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11)get_store().add_element_user(FXDTLS$6);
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
}
