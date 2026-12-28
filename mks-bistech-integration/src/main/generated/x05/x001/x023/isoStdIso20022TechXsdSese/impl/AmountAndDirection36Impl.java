/*
 * XML Type:  AmountAndDirection36
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML AmountAndDirection36(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class AmountAndDirection36Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36
{
    private static final long serialVersionUID = 1L;
    
    public AmountAndDirection36Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACRDINTRSTIND$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "AcrdIntrstInd");
    private static final javax.xml.namespace.QName STMPDTYIND$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "StmpDtyInd");
    private static final javax.xml.namespace.QName BRKRGAMTIND$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "BrkrgAmtInd");
    private static final javax.xml.namespace.QName AMT$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Amt");
    private static final javax.xml.namespace.QName CDTDBTIND$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CdtDbtInd");
    private static final javax.xml.namespace.QName ORGNLCCYANDORDRDAMT$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "OrgnlCcyAndOrdrdAmt");
    private static final javax.xml.namespace.QName FXDTLS$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "FXDtls");
    private static final javax.xml.namespace.QName VALDT$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "ValDt");
    
    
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetAcrdIntrstInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(ACRDINTRSTIND$0, 0);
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
    public void xsetAcrdIntrstInd(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator acrdIntrstInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(ACRDINTRSTIND$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().add_element_user(ACRDINTRSTIND$0);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetStmpDtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(STMPDTYIND$2, 0);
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
    public void xsetStmpDtyInd(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator stmpDtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(STMPDTYIND$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().add_element_user(STMPDTYIND$2);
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
     * Gets the "BrkrgAmtInd" element
     */
    public boolean getBrkrgAmtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRKRGAMTIND$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "BrkrgAmtInd" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetBrkrgAmtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(BRKRGAMTIND$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "BrkrgAmtInd" element
     */
    public boolean isSetBrkrgAmtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRKRGAMTIND$4) != 0;
        }
    }
    
    /**
     * Sets the "BrkrgAmtInd" element
     */
    public void setBrkrgAmtInd(boolean brkrgAmtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRKRGAMTIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRKRGAMTIND$4);
            }
            target.setBooleanValue(brkrgAmtInd);
        }
    }
    
    /**
     * Sets (as xml) the "BrkrgAmtInd" element
     */
    public void xsetBrkrgAmtInd(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator brkrgAmtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(BRKRGAMTIND$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().add_element_user(BRKRGAMTIND$4);
            }
            target.set(brkrgAmtInd);
        }
    }
    
    /**
     * Unsets the "BrkrgAmtInd" element
     */
    public void unsetBrkrgAmtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRKRGAMTIND$4, 0);
        }
    }
    
    /**
     * Gets the "Amt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().find_element_user(AMT$6, 0);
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
    public void setAmt(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().find_element_user(AMT$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().add_element_user(AMT$6);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().add_element_user(AMT$6);
            return target;
        }
    }
    
    /**
     * Gets the "CdtDbtInd" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode.Enum getCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CDTDBTIND$8, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode xgetCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode)get_store().find_element_user(CDTDBTIND$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CdtDbtInd" element
     */
    public void setCdtDbtInd(x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode.Enum cdtDbtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CDTDBTIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CDTDBTIND$8);
            }
            target.setEnumValue(cdtDbtInd);
        }
    }
    
    /**
     * Sets (as xml) the "CdtDbtInd" element
     */
    public void xsetCdtDbtInd(x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode cdtDbtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode)get_store().find_element_user(CDTDBTIND$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode)get_store().add_element_user(CDTDBTIND$8);
            }
            target.set(cdtDbtInd);
        }
    }
    
    /**
     * Gets the "OrgnlCcyAndOrdrdAmt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$10, 0);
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
            return get_store().count_elements(ORGNLCCYANDORDRDAMT$10) != 0;
        }
    }
    
    /**
     * Sets the "OrgnlCcyAndOrdrdAmt" element
     */
    public void setOrgnlCcyAndOrdrdAmt(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$10, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$10);
            }
            target.set(orgnlCcyAndOrdrdAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$10);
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
            get_store().remove_element(ORGNLCCYANDORDRDAMT$10, 0);
        }
    }
    
    /**
     * Gets the "FXDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 getFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11)get_store().find_element_user(FXDTLS$12, 0);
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
            return get_store().count_elements(FXDTLS$12) != 0;
        }
    }
    
    /**
     * Sets the "FXDtls" element
     */
    public void setFXDtls(x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 fxDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11)get_store().find_element_user(FXDTLS$12, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11)get_store().add_element_user(FXDTLS$12);
            }
            target.set(fxDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "FXDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 addNewFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11)get_store().add_element_user(FXDTLS$12);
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
            get_store().remove_element(FXDTLS$12, 0);
        }
    }
    
    /**
     * Gets the "ValDt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(VALDT$14, 0);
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
            return get_store().count_elements(VALDT$14) != 0;
        }
    }
    
    /**
     * Sets the "ValDt" element
     */
    public void setValDt(x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice valDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(VALDT$14, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(VALDT$14);
            }
            target.set(valDt);
        }
    }
    
    /**
     * Appends and returns a new empty "ValDt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(VALDT$14);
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
            get_store().remove_element(VALDT$14, 0);
        }
    }
}
