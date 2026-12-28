/*
 * XML Type:  TransactionDetails44
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML TransactionDetails44(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class TransactionDetails44Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44
{
    private static final long serialVersionUID = 1L;
    
    public TransactionDetails44Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FININSTRMID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "FinInstrmId");
    private static final javax.xml.namespace.QName TRADDT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "TradDt");
    private static final javax.xml.namespace.QName STTLMDT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SttlmDt");
    private static final javax.xml.namespace.QName STTLMQTY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SttlmQty");
    private static final javax.xml.namespace.QName STTLMAMT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SttlmAmt");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName INVSTR$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Invstr");
    
    
    /**
     * Gets the "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15)get_store().find_element_user(FININSTRMID$0, 0);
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
    public void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15)get_store().find_element_user(FININSTRMID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15)get_store().add_element_user(FININSTRMID$0);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecurityIdentification15)get_store().add_element_user(FININSTRMID$0);
            return target;
        }
    }
    
    /**
     * Gets the "TradDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice getTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice)get_store().find_element_user(TRADDT$2, 0);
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
    public void setTradDt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice tradDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice)get_store().find_element_user(TRADDT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice)get_store().add_element_user(TRADDT$2);
            }
            target.set(tradDt);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice addNewTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TradeDate2Choice)get_store().add_element_user(TRADDT$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice getSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice)get_store().find_element_user(STTLMDT$4, 0);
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
    public void setSttlmDt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice sttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice)get_store().find_element_user(STTLMDT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice)get_store().add_element_user(STTLMDT$4);
            }
            target.set(sttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice addNewSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementDate4Choice)get_store().add_element_user(STTLMDT$4);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice getSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice)get_store().find_element_user(STTLMQTY$6, 0);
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
    public void setSttlmQty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice sttlmQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice)get_store().find_element_user(STTLMQTY$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice)get_store().add_element_user(STTLMQTY$6);
            }
            target.set(sttlmQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice addNewSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.Quantity10Choice)get_store().add_element_user(STTLMQTY$6);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12)get_store().find_element_user(STTLMAMT$8, 0);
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
    public void setSttlmAmt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12)get_store().find_element_user(STTLMAMT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12)get_store().add_element_user(STTLMAMT$8);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AmountAndDirection12)get_store().add_element_user(STTLMAMT$8);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21)get_store().find_element_user(DLVRGSTTLMPTIES$10, 0);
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
    public void setDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21)get_store().find_element_user(DLVRGSTTLMPTIES$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21)get_store().add_element_user(DLVRGSTTLMPTIES$10);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21)get_store().add_element_user(DLVRGSTTLMPTIES$10);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21)get_store().find_element_user(RCVGSTTLMPTIES$12, 0);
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
    public void setRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21)get_store().find_element_user(RCVGSTTLMPTIES$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21)get_store().add_element_user(RCVGSTTLMPTIES$12);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21)get_store().add_element_user(RCVGSTTLMPTIES$12);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice getInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice)get_store().find_element_user(INVSTR$14, 0);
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
    public void setInvstr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice invstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice)get_store().find_element_user(INVSTR$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice)get_store().add_element_user(INVSTR$14);
            }
            target.set(invstr);
        }
    }
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice addNewInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice)get_store().add_element_user(INVSTR$14);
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
