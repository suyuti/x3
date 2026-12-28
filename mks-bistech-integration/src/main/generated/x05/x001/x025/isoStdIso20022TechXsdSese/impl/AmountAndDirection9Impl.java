/*
 * XML Type:  AmountAndDirection9
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection9
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML AmountAndDirection9(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class AmountAndDirection9Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection9
{
    private static final long serialVersionUID = 1L;
    
    public AmountAndDirection9Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Amt");
    private static final javax.xml.namespace.QName CDTDBTIND$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "CdtDbtInd");
    private static final javax.xml.namespace.QName ORGNLCCYANDORDRDAMT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "OrgnlCcyAndOrdrdAmt");
    private static final javax.xml.namespace.QName FXDTLS$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "FXDtls");
    
    
    /**
     * Gets the "Amt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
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
    public void setAmt(x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(AMT$0);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(AMT$0);
            return target;
        }
    }
    
    /**
     * Gets the "CdtDbtInd" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode.Enum getCdtDbtInd()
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
            return (x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode xgetCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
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
    public void setCdtDbtInd(x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode.Enum cdtDbtInd)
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
    public void xsetCdtDbtInd(x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode cdtDbtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.CreditDebitCode)get_store().add_element_user(CDTDBTIND$2);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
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
    public void setOrgnlCcyAndOrdrdAmt(x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
            }
            target.set(orgnlCcyAndOrdrdAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 getFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11)get_store().find_element_user(FXDTLS$6, 0);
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
    public void setFXDtls(x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 fxDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11)get_store().find_element_user(FXDTLS$6, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11)get_store().add_element_user(FXDTLS$6);
            }
            target.set(fxDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "FXDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 addNewFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ForeignExchangeTerms11)get_store().add_element_user(FXDTLS$6);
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
