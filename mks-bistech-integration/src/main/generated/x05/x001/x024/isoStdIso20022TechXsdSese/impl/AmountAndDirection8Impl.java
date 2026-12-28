/*
 * XML Type:  AmountAndDirection8
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML AmountAndDirection8(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class AmountAndDirection8Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8
{
    private static final long serialVersionUID = 1L;
    
    public AmountAndDirection8Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Amt");
    private static final javax.xml.namespace.QName CDTDBTIND$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "CdtDbtInd");
    private static final javax.xml.namespace.QName ORGNLCCYANDORDRDAMT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "OrgnlCcyAndOrdrdAmt");
    
    
    /**
     * Gets the "Amt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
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
    public void setAmt(x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().add_element_user(AMT$0);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount)get_store().add_element_user(AMT$0);
            return target;
        }
    }
    
    /**
     * Gets the "CdtDbtInd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode.Enum getCdtDbtInd()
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
            return (x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode xgetCdtDbtInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CdtDbtInd" element
     */
    public void setCdtDbtInd(x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode.Enum cdtDbtInd)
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
    public void xsetCdtDbtInd(x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode cdtDbtInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode)get_store().find_element_user(CDTDBTIND$2, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.CreditDebitCode)get_store().add_element_user(CDTDBTIND$2);
            }
            target.set(cdtDbtInd);
        }
    }
    
    /**
     * Gets the "OrgnlCcyAndOrdrdAmt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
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
    public void setOrgnlCcyAndOrdrdAmt(x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(ORGNLCCYANDORDRDAMT$4, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
            }
            target.set(orgnlCcyAndOrdrdAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(ORGNLCCYANDORDRDAMT$4);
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
