/*
 * XML Type:  TransactionDetails28
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML TransactionDetails28(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public class TransactionDetails28Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28
{
    private static final long serialVersionUID = 1L;
    
    public TransactionDetails28Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FININSTRMID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "FinInstrmId");
    private static final javax.xml.namespace.QName TRADDT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "TradDt");
    private static final javax.xml.namespace.QName STTLMDT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "SttlmDt");
    private static final javax.xml.namespace.QName STTLMQTY$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "SttlmQty");
    private static final javax.xml.namespace.QName STTLMAMT$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "SttlmAmt");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName INVSTR$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "Invstr");
    
    
    /**
     * Gets the "FinInstrmId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FinInstrmId" element
     */
    public void setFinInstrmId(x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$0, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$0);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$0);
            return target;
        }
    }
    
    /**
     * Gets the "TradDt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice getTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().find_element_user(TRADDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TradDt" element
     */
    public boolean isSetTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRADDT$2) != 0;
        }
    }
    
    /**
     * Sets the "TradDt" element
     */
    public void setTradDt(x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice tradDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().find_element_user(TRADDT$2, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().add_element_user(TRADDT$2);
            }
            target.set(tradDt);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice addNewTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().add_element_user(TRADDT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "TradDt" element
     */
    public void unsetTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRADDT$2, 0);
        }
    }
    
    /**
     * Gets the "SttlmDt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice getSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice)get_store().find_element_user(STTLMDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SttlmDt" element
     */
    public void setSttlmDt(x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice sttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice)get_store().find_element_user(STTLMDT$4, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice)get_store().add_element_user(STTLMDT$4);
            }
            target.set(sttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice addNewSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice)get_store().add_element_user(STTLMDT$4);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmQty" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice getSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLMQTY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SttlmQty" element
     */
    public void setSttlmQty(x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice sttlmQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLMQTY$6, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLMQTY$6);
            }
            target.set(sttlmQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice addNewSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLMQTY$6);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmAmt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().find_element_user(STTLMAMT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttlmAmt" element
     */
    public boolean isSetSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMAMT$8) != 0;
        }
    }
    
    /**
     * Sets the "SttlmAmt" element
     */
    public void setSttlmAmt(x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().find_element_user(STTLMAMT$8, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().add_element_user(STTLMAMT$8);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().add_element_user(STTLMAMT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "SttlmAmt" element
     */
    public void unsetSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMAMT$8, 0);
        }
    }
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12)get_store().find_element_user(DLVRGSTTLMPTIES$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    public boolean isSetDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DLVRGSTTLMPTIES$10) != 0;
        }
    }
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    public void setDlvrgSttlmPties(x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12)get_store().find_element_user(DLVRGSTTLMPTIES$10, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12)get_store().add_element_user(DLVRGSTTLMPTIES$10);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12)get_store().add_element_user(DLVRGSTTLMPTIES$10);
            return target;
        }
    }
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    public void unsetDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DLVRGSTTLMPTIES$10, 0);
        }
    }
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12)get_store().find_element_user(RCVGSTTLMPTIES$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    public boolean isSetRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RCVGSTTLMPTIES$12) != 0;
        }
    }
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    public void setRcvgSttlmPties(x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12)get_store().find_element_user(RCVGSTTLMPTIES$12, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12)get_store().add_element_user(RCVGSTTLMPTIES$12);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12)get_store().add_element_user(RCVGSTTLMPTIES$12);
            return target;
        }
    }
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    public void unsetRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RCVGSTTLMPTIES$12, 0);
        }
    }
    
    /**
     * Gets the "Invstr" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice getInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().find_element_user(INVSTR$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Invstr" element
     */
    public boolean isSetInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INVSTR$14) != 0;
        }
    }
    
    /**
     * Sets the "Invstr" element
     */
    public void setInvstr(x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice invstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().find_element_user(INVSTR$14, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().add_element_user(INVSTR$14);
            }
            target.set(invstr);
        }
    }
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice addNewInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().add_element_user(INVSTR$14);
            return target;
        }
    }
    
    /**
     * Unsets the "Invstr" element
     */
    public void unsetInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INVSTR$14, 0);
        }
    }
}
