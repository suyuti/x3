/*
 * XML Type:  TransactionDetails35
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast.impl;
/**
 * An XML TransactionDetails35(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public class TransactionDetails35Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35
{
    private static final long serialVersionUID = 1L;
    
    public TransactionDetails35Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTOWNR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "SfkpgAcct");
    private static final javax.xml.namespace.QName FININSTRMID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "FinInstrmId");
    private static final javax.xml.namespace.QName STTLMQTY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "SttlmQty");
    private static final javax.xml.namespace.QName STTLMAMT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "SttlmAmt");
    private static final javax.xml.namespace.QName TRADDT$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "TradDt");
    private static final javax.xml.namespace.QName STTLMDT$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "SttlmDt");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName INVSTR$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Invstr");
    
    
    /**
     * Gets the "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$0, 0);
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
    public void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$0);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$2, 0);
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
    public void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$2);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$2);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15)get_store().find_element_user(FININSTRMID$4, 0);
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
    public void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15)get_store().find_element_user(FININSTRMID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15)get_store().add_element_user(FININSTRMID$4);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15)get_store().add_element_user(FININSTRMID$4);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice getSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice)get_store().find_element_user(STTLMQTY$6, 0);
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
    public void setSttlmQty(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice sttlmQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice)get_store().find_element_user(STTLMQTY$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice)get_store().add_element_user(STTLMQTY$6);
            }
            target.set(sttlmQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice addNewSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice)get_store().add_element_user(STTLMQTY$6);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12)get_store().find_element_user(STTLMAMT$8, 0);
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
    public void setSttlmAmt(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12)get_store().find_element_user(STTLMAMT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12)get_store().add_element_user(STTLMAMT$8);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12)get_store().add_element_user(STTLMAMT$8);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice getTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice)get_store().find_element_user(TRADDT$10, 0);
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
    public void setTradDt(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice tradDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice)get_store().find_element_user(TRADDT$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice)get_store().add_element_user(TRADDT$10);
            }
            target.set(tradDt);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice addNewTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice)get_store().add_element_user(TRADDT$10);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice getSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice)get_store().find_element_user(STTLMDT$12, 0);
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
    public void setSttlmDt(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice sttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice)get_store().find_element_user(STTLMDT$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice)get_store().add_element_user(STTLMDT$12);
            }
            target.set(sttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice addNewSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice)get_store().add_element_user(STTLMDT$12);
            return target;
        }
    }
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21)get_store().find_element_user(DLVRGSTTLMPTIES$14, 0);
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
    public void setDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21)get_store().find_element_user(DLVRGSTTLMPTIES$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21)get_store().add_element_user(DLVRGSTTLMPTIES$14);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21)get_store().add_element_user(DLVRGSTTLMPTIES$14);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21)get_store().find_element_user(RCVGSTTLMPTIES$16, 0);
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
    public void setRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21)get_store().find_element_user(RCVGSTTLMPTIES$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21)get_store().add_element_user(RCVGSTTLMPTIES$16);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21)get_store().add_element_user(RCVGSTTLMPTIES$16);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice getInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice)get_store().find_element_user(INVSTR$18, 0);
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
    public void setInvstr(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice invstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice)get_store().find_element_user(INVSTR$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice)get_store().add_element_user(INVSTR$18);
            }
            target.set(invstr);
        }
    }
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice addNewInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice)get_store().add_element_user(INVSTR$18);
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
