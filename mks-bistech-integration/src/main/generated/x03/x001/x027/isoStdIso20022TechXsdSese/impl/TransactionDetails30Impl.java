/*
 * XML Type:  TransactionDetails30
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML TransactionDetails30(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class TransactionDetails30Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30
{
    private static final long serialVersionUID = 1L;
    
    public TransactionDetails30Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTOWNR$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "SfkpgAcct");
    private static final javax.xml.namespace.QName FININSTRMID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "FinInstrmId");
    private static final javax.xml.namespace.QName STTLMQTY$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "SttlmQty");
    private static final javax.xml.namespace.QName STTLMAMT$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "SttlmAmt");
    private static final javax.xml.namespace.QName TRADDT$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "TradDt");
    private static final javax.xml.namespace.QName STTLMDT$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "SttlmDt");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName INVSTR$18 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Invstr");
    
    
    /**
     * Gets the "AcctOwnr" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$0, 0);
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
            return get_store().count_elements(ACCTOWNR$0) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnr" element
     */
    public void setAcctOwnr(x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$0);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$0);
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
            get_store().remove_element(ACCTOWNR$0, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$2, 0);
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
    public void setSfkpgAcct(x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$2, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$2);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$2);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$4, 0);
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
    public void setFinInstrmId(x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$4, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$4);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$4);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmQty" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice getSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLMQTY$6, 0);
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
    public void setSttlmQty(x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice sttlmQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLMQTY$6, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLMQTY$6);
            }
            target.set(sttlmQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice addNewSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLMQTY$6);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmAmt" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().find_element_user(STTLMAMT$8, 0);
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
    public void setSttlmAmt(x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().find_element_user(STTLMAMT$8, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().add_element_user(STTLMAMT$8);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().add_element_user(STTLMAMT$8);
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
     * Gets the "TradDt" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice getTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().find_element_user(TRADDT$10, 0);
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
            return get_store().count_elements(TRADDT$10) != 0;
        }
    }
    
    /**
     * Sets the "TradDt" element
     */
    public void setTradDt(x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice tradDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().find_element_user(TRADDT$10, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().add_element_user(TRADDT$10);
            }
            target.set(tradDt);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice addNewTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().add_element_user(TRADDT$10);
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
            get_store().remove_element(TRADDT$10, 0);
        }
    }
    
    /**
     * Gets the "SttlmDt" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice getSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice)get_store().find_element_user(STTLMDT$12, 0);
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
    public void setSttlmDt(x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice sttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice)get_store().find_element_user(STTLMDT$12, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice)get_store().add_element_user(STTLMDT$12);
            }
            target.set(sttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice addNewSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice)get_store().add_element_user(STTLMDT$12);
            return target;
        }
    }
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13)get_store().find_element_user(DLVRGSTTLMPTIES$14, 0);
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
            return get_store().count_elements(DLVRGSTTLMPTIES$14) != 0;
        }
    }
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    public void setDlvrgSttlmPties(x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13)get_store().find_element_user(DLVRGSTTLMPTIES$14, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13)get_store().add_element_user(DLVRGSTTLMPTIES$14);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13)get_store().add_element_user(DLVRGSTTLMPTIES$14);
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
            get_store().remove_element(DLVRGSTTLMPTIES$14, 0);
        }
    }
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13)get_store().find_element_user(RCVGSTTLMPTIES$16, 0);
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
            return get_store().count_elements(RCVGSTTLMPTIES$16) != 0;
        }
    }
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    public void setRcvgSttlmPties(x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13)get_store().find_element_user(RCVGSTTLMPTIES$16, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13)get_store().add_element_user(RCVGSTTLMPTIES$16);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13)get_store().add_element_user(RCVGSTTLMPTIES$16);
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
            get_store().remove_element(RCVGSTTLMPTIES$16, 0);
        }
    }
    
    /**
     * Gets the "Invstr" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice getInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().find_element_user(INVSTR$18, 0);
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
            return get_store().count_elements(INVSTR$18) != 0;
        }
    }
    
    /**
     * Sets the "Invstr" element
     */
    public void setInvstr(x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice invstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().find_element_user(INVSTR$18, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().add_element_user(INVSTR$18);
            }
            target.set(invstr);
        }
    }
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice addNewInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().add_element_user(INVSTR$18);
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
            get_store().remove_element(INVSTR$18, 0);
        }
    }
}
