/*
 * XML Type:  AmountAndDirection2
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML AmountAndDirection2(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class AmountAndDirection2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2
{
    private static final long serialVersionUID = 1L;
    
    public AmountAndDirection2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACRDINTRSTIND$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AcrdIntrstInd");
    private static final javax.xml.namespace.QName STMPDTYIND$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "StmpDtyInd");
    private static final javax.xml.namespace.QName AMT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Amt");
    private static final javax.xml.namespace.QName CDTDBTIND$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CdtDbtInd");
    private static final javax.xml.namespace.QName ORGNLCCYANDORDRDAMT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OrgnlCcyAndOrdrdAmt");
    private static final javax.xml.namespace.QName FXDTLS$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FXDtls");
    private static final javax.xml.namespace.QName VALDT$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ValDt");
    
    
    /**
     * Gets the "AcrdIntrstInd" element
     */
    public boolean getAcrdIntrstInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACRDINTRSTIND$0, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcrdIntrstInd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetAcrdIntrstInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(ACRDINTRSTIND$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcrdIntrstInd" element
     */
    public boolean isSetAcrdIntrstInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACRDINTRSTIND$0) != 0;
        }
    }
    
    /**
     * Sets the "AcrdIntrstInd" element
     */
    public void setAcrdIntrstInd(boolean acrdIntrstInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACRDINTRSTIND$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACRDINTRSTIND$0);
            }
            target.setBooleanValue(acrdIntrstInd);
        }
    }
    
    /**
     * Sets (as xml) the "AcrdIntrstInd" element
     */
    public void xsetAcrdIntrstInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator acrdIntrstInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(ACRDINTRSTIND$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(ACRDINTRSTIND$0);
            }
            target.set(acrdIntrstInd);
        }
    }
    
    /**
     * Unsets the "AcrdIntrstInd" element
     */
    public void unsetAcrdIntrstInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACRDINTRSTIND$0, 0);
        }
    }
    
    /**
     * Gets the "StmpDtyInd" element
     */
    public boolean getStmpDtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STMPDTYIND$2, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "StmpDtyInd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetStmpDtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(STMPDTYIND$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "StmpDtyInd" element
     */
    public boolean isSetStmpDtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STMPDTYIND$2) != 0;
        }
    }
    
    /**
     * Sets the "StmpDtyInd" element
     */
    public void setStmpDtyInd(boolean stmpDtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STMPDTYIND$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STMPDTYIND$2);
            }
            target.setBooleanValue(stmpDtyInd);
        }
    }
    
    /**
     * Sets (as xml) the "StmpDtyInd" element
     */
    public void xsetStmpDtyInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator stmpDtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(STMPDTYIND$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(STMPDTYIND$2);
            }
            target.set(stmpDtyInd);
        }
    }
    
    /**
     * Unsets the "StmpDtyInd" element
     */
    public void unsetStmpDtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STMPDTYIND$2, 0);
        }
    }
    
    /**
     * Gets the "Amt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount)get_store().find_element_user(AMT$4, 0);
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
    public void setAmt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount)get_store().find_element_user(AMT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount)get_store().add_element_user(AMT$4);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyAndAmount)get_store().add_element_user(AMT$4);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CDTDBTIND$6, 0);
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
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode)get_store().find_element_user(CDTDBTIND$6, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CDTDBTIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CDTDBTIND$6);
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
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode)get_store().find_element_user(CDTDBTIND$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CreditDebitCode)get_store().add_element_user(CDTDBTIND$6);
            }
            target.set(cdtDbtInd);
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
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$8, 0);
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
            return get_store().count_elements(ORGNLCCYANDORDRDAMT$8) != 0;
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
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$8);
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
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$8);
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
            get_store().remove_element(ORGNLCCYANDORDRDAMT$8, 0);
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
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11)get_store().find_element_user(FXDTLS$10, 0);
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
            return get_store().count_elements(FXDTLS$10) != 0;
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
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11)get_store().find_element_user(FXDTLS$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11)get_store().add_element_user(FXDTLS$10);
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
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ForeignExchangeTerms11)get_store().add_element_user(FXDTLS$10);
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
            get_store().remove_element(FXDTLS$10, 0);
        }
    }
    
    /**
     * Gets the "ValDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice getValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(VALDT$12, 0);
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
            return get_store().count_elements(VALDT$12) != 0;
        }
    }
    
    /**
     * Sets the "ValDt" element
     */
    public void setValDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice valDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(VALDT$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(VALDT$12);
            }
            target.set(valDt);
        }
    }
    
    /**
     * Appends and returns a new empty "ValDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice addNewValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(VALDT$12);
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
            get_store().remove_element(VALDT$12, 0);
        }
    }
}
