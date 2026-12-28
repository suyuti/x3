/*
 * XML Type:  QuantityAndAccount28
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML QuantityAndAccount28(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class QuantityAndAccount28Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28
{
    private static final long serialVersionUID = 1L;
    
    public QuantityAndAccount28Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STTLDQTY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SttldQty");
    private static final javax.xml.namespace.QName PREVSLYSTTLDQTY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PrevslySttldQty");
    private static final javax.xml.namespace.QName RMNGTOBESTTLDQTY$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "RmngToBeSttldQty");
    private static final javax.xml.namespace.QName PREVSLYSTTLDAMT$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PrevslySttldAmt");
    private static final javax.xml.namespace.QName RMNGTOBESTTLDAMT$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "RmngToBeSttldAmt");
    private static final javax.xml.namespace.QName DNMTNCHC$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "DnmtnChc");
    private static final javax.xml.namespace.QName ACCTOWNR$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SfkpgAcct");
    private static final javax.xml.namespace.QName CSHACCT$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "CshAcct");
    private static final javax.xml.namespace.QName QTYBRKDWN$18 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "QtyBrkdwn");
    private static final javax.xml.namespace.QName SFKPGPLC$20 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SfkpgPlc");
    
    
    /**
     * Gets the "SttldQty" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice getSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLDQTY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SttldQty" element
     */
    public void setSttldQty(x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice sttldQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLDQTY$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLDQTY$0);
            }
            target.set(sttldQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttldQty" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice addNewSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLDQTY$0);
            return target;
        }
    }
    
    /**
     * Gets the "PrevslySttldQty" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getPrevslySttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(PREVSLYSTTLDQTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrevslySttldQty" element
     */
    public boolean isSetPrevslySttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREVSLYSTTLDQTY$2) != 0;
        }
    }
    
    /**
     * Sets the "PrevslySttldQty" element
     */
    public void setPrevslySttldQty(x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice prevslySttldQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(PREVSLYSTTLDQTY$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(PREVSLYSTTLDQTY$2);
            }
            target.set(prevslySttldQty);
        }
    }
    
    /**
     * Appends and returns a new empty "PrevslySttldQty" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewPrevslySttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(PREVSLYSTTLDQTY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PrevslySttldQty" element
     */
    public void unsetPrevslySttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREVSLYSTTLDQTY$2, 0);
        }
    }
    
    /**
     * Gets the "RmngToBeSttldQty" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getRmngToBeSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(RMNGTOBESTTLDQTY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RmngToBeSttldQty" element
     */
    public boolean isSetRmngToBeSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RMNGTOBESTTLDQTY$4) != 0;
        }
    }
    
    /**
     * Sets the "RmngToBeSttldQty" element
     */
    public void setRmngToBeSttldQty(x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice rmngToBeSttldQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(RMNGTOBESTTLDQTY$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(RMNGTOBESTTLDQTY$4);
            }
            target.set(rmngToBeSttldQty);
        }
    }
    
    /**
     * Appends and returns a new empty "RmngToBeSttldQty" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewRmngToBeSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(RMNGTOBESTTLDQTY$4);
            return target;
        }
    }
    
    /**
     * Unsets the "RmngToBeSttldQty" element
     */
    public void unsetRmngToBeSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RMNGTOBESTTLDQTY$4, 0);
        }
    }
    
    /**
     * Gets the "PrevslySttldAmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 getPrevslySttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7)get_store().find_element_user(PREVSLYSTTLDAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrevslySttldAmt" element
     */
    public boolean isSetPrevslySttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREVSLYSTTLDAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "PrevslySttldAmt" element
     */
    public void setPrevslySttldAmt(x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 prevslySttldAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7)get_store().find_element_user(PREVSLYSTTLDAMT$6, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7)get_store().add_element_user(PREVSLYSTTLDAMT$6);
            }
            target.set(prevslySttldAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "PrevslySttldAmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 addNewPrevslySttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7)get_store().add_element_user(PREVSLYSTTLDAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "PrevslySttldAmt" element
     */
    public void unsetPrevslySttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREVSLYSTTLDAMT$6, 0);
        }
    }
    
    /**
     * Gets the "RmngToBeSttldAmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 getRmngToBeSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7)get_store().find_element_user(RMNGTOBESTTLDAMT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RmngToBeSttldAmt" element
     */
    public boolean isSetRmngToBeSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RMNGTOBESTTLDAMT$8) != 0;
        }
    }
    
    /**
     * Sets the "RmngToBeSttldAmt" element
     */
    public void setRmngToBeSttldAmt(x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 rmngToBeSttldAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7)get_store().find_element_user(RMNGTOBESTTLDAMT$8, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7)get_store().add_element_user(RMNGTOBESTTLDAMT$8);
            }
            target.set(rmngToBeSttldAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "RmngToBeSttldAmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 addNewRmngToBeSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7)get_store().add_element_user(RMNGTOBESTTLDAMT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "RmngToBeSttldAmt" element
     */
    public void unsetRmngToBeSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RMNGTOBESTTLDAMT$8, 0);
        }
    }
    
    /**
     * Gets the "DnmtnChc" element
     */
    public java.lang.String getDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCHC$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DnmtnChc" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max210Text xgetDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(DNMTNCHC$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "DnmtnChc" element
     */
    public boolean isSetDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DNMTNCHC$10) != 0;
        }
    }
    
    /**
     * Sets the "DnmtnChc" element
     */
    public void setDnmtnChc(java.lang.String dnmtnChc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCHC$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DNMTNCHC$10);
            }
            target.setStringValue(dnmtnChc);
        }
    }
    
    /**
     * Sets (as xml) the "DnmtnChc" element
     */
    public void xsetDnmtnChc(x05.x001.x025.isoStdIso20022TechXsdSese.Max210Text dnmtnChc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(DNMTNCHC$10, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max210Text)get_store().add_element_user(DNMTNCHC$10);
            }
            target.set(dnmtnChc);
        }
    }
    
    /**
     * Unsets the "DnmtnChc" element
     */
    public void unsetDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DNMTNCHC$10, 0);
        }
    }
    
    /**
     * Gets the "AcctOwnr" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctOwnr" element
     */
    public boolean isSetAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTOWNR$12) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnr" element
     */
    public void setAcctOwnr(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$12, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$12);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$12);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctOwnr" element
     */
    public void unsetAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTOWNR$12, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SfkpgAcct" element
     */
    public void setSfkpgAcct(x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$14, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$14);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$14);
            return target;
        }
    }
    
    /**
     * Gets the "CshAcct" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice getCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(CSHACCT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CshAcct" element
     */
    public boolean isSetCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CSHACCT$16) != 0;
        }
    }
    
    /**
     * Sets the "CshAcct" element
     */
    public void setCshAcct(x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice cshAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(CSHACCT$16, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(CSHACCT$16);
            }
            target.set(cshAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice addNewCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(CSHACCT$16);
            return target;
        }
    }
    
    /**
     * Unsets the "CshAcct" element
     */
    public void unsetCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CSHACCT$16, 0);
        }
    }
    
    /**
     * Gets array of all "QtyBrkdwn" elements
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16[] getQtyBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(QTYBRKDWN$18, targetList);
            x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16[] result = new x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 getQtyBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16)get_store().find_element_user(QTYBRKDWN$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "QtyBrkdwn" element
     */
    public int sizeOfQtyBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTYBRKDWN$18);
        }
    }
    
    /**
     * Sets array of all "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16[] qtyBrkdwnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(qtyBrkdwnArray, QTYBRKDWN$18);
        }
    }
    
    /**
     * Sets ith "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(int i, x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 qtyBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16)get_store().find_element_user(QTYBRKDWN$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(qtyBrkdwn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "QtyBrkdwn" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 insertNewQtyBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16)get_store().insert_element_user(QTYBRKDWN$18, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 addNewQtyBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16)get_store().add_element_user(QTYBRKDWN$18);
            return target;
        }
    }
    
    /**
     * Removes the ith "QtyBrkdwn" element
     */
    public void removeQtyBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTYBRKDWN$18, i);
        }
    }
    
    /**
     * Gets the "SfkpgPlc" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SfkpgPlc" element
     */
    public boolean isSetSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SFKPGPLC$20) != 0;
        }
    }
    
    /**
     * Sets the "SfkpgPlc" element
     */
    public void setSfkpgPlc(x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice sfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$20, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$20);
            }
            target.set(sfkpgPlc);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice addNewSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$20);
            return target;
        }
    }
    
    /**
     * Unsets the "SfkpgPlc" element
     */
    public void unsetSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SFKPGPLC$20, 0);
        }
    }
}
