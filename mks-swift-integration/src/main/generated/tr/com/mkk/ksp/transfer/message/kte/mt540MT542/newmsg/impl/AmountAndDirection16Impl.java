/*
 * XML Type:  AmountAndDirection16
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML AmountAndDirection16(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class AmountAndDirection16Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16
{
    private static final long serialVersionUID = 1L;
    
    public AmountAndDirection16Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACRDINTRSTIND$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "AcrdIntrstInd");
    private static final javax.xml.namespace.QName STMPDTYIND$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "StmpDtyInd");
    private static final javax.xml.namespace.QName AMT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Amt");
    private static final javax.xml.namespace.QName CDTDBTIND$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "CdtDbtInd");
    private static final javax.xml.namespace.QName ORGNLCCYANDORDRDAMT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "OrgnlCcyAndOrdrdAmt");
    private static final javax.xml.namespace.QName FXDTLS$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "FXDtls");
    private static final javax.xml.namespace.QName VALDT$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "ValDt");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator xgetAcrdIntrstInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(ACRDINTRSTIND$0, 0);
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
    public void xsetAcrdIntrstInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator acrdIntrstInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(ACRDINTRSTIND$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().add_element_user(ACRDINTRSTIND$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator xgetStmpDtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(STMPDTYIND$2, 0);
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
    public void xsetStmpDtyInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator stmpDtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(STMPDTYIND$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().add_element_user(STMPDTYIND$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount)get_store().find_element_user(AMT$4, 0);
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
    public void setAmt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount)get_store().find_element_user(AMT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount)get_store().add_element_user(AMT$4);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveCurrencyAndAmount)get_store().add_element_user(AMT$4);
            return target;
        }
    }
    
    /**
     * Gets the "CdtDbtInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode.Enum getCdtDbtInd()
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
            return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode xgetCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode)get_store().find_element_user(CDTDBTIND$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CdtDbtInd" element
     */
    public void setCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode.Enum cdtDbtInd)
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
    public void xsetCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode cdtDbtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode)get_store().find_element_user(CDTDBTIND$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CreditDebitCode)get_store().add_element_user(CDTDBTIND$6);
            }
            target.set(cdtDbtInd);
        }
    }
    
    /**
     * Gets the "OrgnlCcyAndOrdrdAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$8, 0);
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
    public void setOrgnlCcyAndOrdrdAmt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$8);
            }
            target.set(orgnlCcyAndOrdrdAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$8);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12 getFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12)get_store().find_element_user(FXDTLS$10, 0);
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
    public void setFXDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12 fxDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12)get_store().find_element_user(FXDTLS$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12)get_store().add_element_user(FXDTLS$10);
            }
            target.set(fxDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "FXDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12 addNewFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ForeignExchangeTerms12)get_store().add_element_user(FXDTLS$10);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice getValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice)get_store().find_element_user(VALDT$12, 0);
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
    public void setValDt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice valDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice)get_store().find_element_user(VALDT$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice)get_store().add_element_user(VALDT$12);
            }
            target.set(valDt);
        }
    }
    
    /**
     * Appends and returns a new empty "ValDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice addNewValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DateAndDateTimeChoice)get_store().add_element_user(VALDT$12);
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
