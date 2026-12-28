/*
 * XML Type:  QuantityAndAccount37
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML QuantityAndAccount37(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class QuantityAndAccount37Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37
{
    private static final long serialVersionUID = 1L;
    
    public QuantityAndAccount37Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STTLDQTY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "SttldQty");
    private static final javax.xml.namespace.QName PREVSLYSTTLDQTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "PrevslySttldQty");
    private static final javax.xml.namespace.QName RMNGTOBESTTLDQTY$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "RmngToBeSttldQty");
    private static final javax.xml.namespace.QName PREVSLYSTTLDAMT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "PrevslySttldAmt");
    private static final javax.xml.namespace.QName RMNGTOBESTTLDAMT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "RmngToBeSttldAmt");
    private static final javax.xml.namespace.QName DNMTNCHC$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "DnmtnChc");
    private static final javax.xml.namespace.QName ACCTOWNR$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "SfkpgAcct");
    private static final javax.xml.namespace.QName CSHACCT$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "CshAcct");
    private static final javax.xml.namespace.QName QTYBRKDWN$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "QtyBrkdwn");
    private static final javax.xml.namespace.QName SFKPGPLC$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "SfkpgPlc");
    
    
    /**
     * Gets the "SttldQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice getSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice)get_store().find_element_user(STTLDQTY$0, 0);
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
    public void setSttldQty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice sttldQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice)get_store().find_element_user(STTLDQTY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice)get_store().add_element_user(STTLDQTY$0);
            }
            target.set(sttldQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttldQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice addNewSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice)get_store().add_element_user(STTLDQTY$0);
            return target;
        }
    }
    
    /**
     * Gets the "PrevslySttldQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice getPrevslySttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(PREVSLYSTTLDQTY$2, 0);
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
    public void setPrevslySttldQty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice prevslySttldQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(PREVSLYSTTLDQTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(PREVSLYSTTLDQTY$2);
            }
            target.set(prevslySttldQty);
        }
    }
    
    /**
     * Appends and returns a new empty "PrevslySttldQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice addNewPrevslySttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(PREVSLYSTTLDQTY$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice getRmngToBeSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(RMNGTOBESTTLDQTY$4, 0);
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
    public void setRmngToBeSttldQty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice rmngToBeSttldQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(RMNGTOBESTTLDQTY$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(RMNGTOBESTTLDQTY$4);
            }
            target.set(rmngToBeSttldQty);
        }
    }
    
    /**
     * Appends and returns a new empty "RmngToBeSttldQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice addNewRmngToBeSttldQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(RMNGTOBESTTLDQTY$4);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 getPrevslySttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15)get_store().find_element_user(PREVSLYSTTLDAMT$6, 0);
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
    public void setPrevslySttldAmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 prevslySttldAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15)get_store().find_element_user(PREVSLYSTTLDAMT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15)get_store().add_element_user(PREVSLYSTTLDAMT$6);
            }
            target.set(prevslySttldAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "PrevslySttldAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 addNewPrevslySttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15)get_store().add_element_user(PREVSLYSTTLDAMT$6);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 getRmngToBeSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15)get_store().find_element_user(RMNGTOBESTTLDAMT$8, 0);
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
    public void setRmngToBeSttldAmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 rmngToBeSttldAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15)get_store().find_element_user(RMNGTOBESTTLDAMT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15)get_store().add_element_user(RMNGTOBESTTLDAMT$8);
            }
            target.set(rmngToBeSttldAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "RmngToBeSttldAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 addNewRmngToBeSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15)get_store().add_element_user(RMNGTOBESTTLDAMT$8);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax210Text xgetDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax210Text)get_store().find_element_user(DNMTNCHC$10, 0);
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
    public void xsetDnmtnChc(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax210Text dnmtnChc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax210Text)get_store().find_element_user(DNMTNCHC$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax210Text)get_store().add_element_user(DNMTNCHC$10);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$12, 0);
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
    public void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$12);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$12);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$14, 0);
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
    public void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$14);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$14);
            return target;
        }
    }
    
    /**
     * Gets the "CshAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice getCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(CSHACCT$16, 0);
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
    public void setCshAcct(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice cshAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(CSHACCT$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(CSHACCT$16);
            }
            target.set(cshAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice addNewCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(CSHACCT$16);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21[] getQtyBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(QTYBRKDWN$18, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21[] result = new tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 getQtyBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21)get_store().find_element_user(QTYBRKDWN$18, i);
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
    public void setQtyBrkdwnArray(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21[] qtyBrkdwnArray)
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
    public void setQtyBrkdwnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 qtyBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21)get_store().find_element_user(QTYBRKDWN$18, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 insertNewQtyBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21)get_store().insert_element_user(QTYBRKDWN$18, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 addNewQtyBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21)get_store().add_element_user(QTYBRKDWN$18);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice)get_store().find_element_user(SFKPGPLC$20, 0);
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
    public void setSfkpgPlc(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice sfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice)get_store().find_element_user(SFKPGPLC$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice)get_store().add_element_user(SFKPGPLC$20);
            }
            target.set(sfkpgPlc);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice addNewSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice)get_store().add_element_user(SFKPGPLC$20);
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
