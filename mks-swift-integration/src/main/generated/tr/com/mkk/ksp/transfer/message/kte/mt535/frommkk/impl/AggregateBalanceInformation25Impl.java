/*
 * XML Type:  AggregateBalanceInformation25
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML AggregateBalanceInformation25(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class AggregateBalanceInformation25Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25
{
    private static final long serialVersionUID = 1L;
    
    public AggregateBalanceInformation25Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FININSTRMID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "FinInstrmId");
    private static final javax.xml.namespace.QName FININSTRMATTRBTS$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "FinInstrmAttrbts");
    private static final javax.xml.namespace.QName INVSTMTFNDSFININSTRMATTRBTS$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "InvstmtFndsFinInstrmAttrbts");
    private static final javax.xml.namespace.QName VALTNHRCUTDTLS$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "ValtnHrcutDtls");
    private static final javax.xml.namespace.QName AGGTBAL$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AggtBal");
    private static final javax.xml.namespace.QName AVLBLBAL$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AvlblBal");
    private static final javax.xml.namespace.QName NOTAVLBLBAL$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "NotAvlblBal");
    private static final javax.xml.namespace.QName SFKPGPLC$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "SfkpgPlc");
    private static final javax.xml.namespace.QName CORPACTNOPTNTP$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "CorpActnOptnTp");
    private static final javax.xml.namespace.QName PRICDTLS$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "PricDtls");
    private static final javax.xml.namespace.QName FXDTLS$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "FXDtls");
    private static final javax.xml.namespace.QName DAYSACRD$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "DaysAcrd");
    private static final javax.xml.namespace.QName ACCTBASECCYAMTS$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AcctBaseCcyAmts");
    private static final javax.xml.namespace.QName INSTRMCCYAMTS$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "InstrmCcyAmts");
    private static final javax.xml.namespace.QName QTYBRKDWN$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "QtyBrkdwn");
    private static final javax.xml.namespace.QName BALBRKDWN$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "BalBrkdwn");
    private static final javax.xml.namespace.QName ADDTLBALBRKDWN$32 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AddtlBalBrkdwn");
    private static final javax.xml.namespace.QName BALATSFKPGPLC$34 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "BalAtSfkpgPlc");
    private static final javax.xml.namespace.QName HLDGADDTLDTLS$36 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "HldgAddtlDtls");
    private static final javax.xml.namespace.QName SPLMTRYDATA$38 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "SplmtryData");
    
    
    /**
     * Gets the "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14)get_store().find_element_user(FININSTRMID$0, 0);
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
    public void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14)get_store().find_element_user(FININSTRMID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14)get_store().add_element_user(FININSTRMID$0);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecurityIdentification14)get_store().add_element_user(FININSTRMID$0);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35 getFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35)get_store().find_element_user(FININSTRMATTRBTS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FinInstrmAttrbts" element
     */
    public boolean isSetFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FININSTRMATTRBTS$2) != 0;
        }
    }
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    public void setFinInstrmAttrbts(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35 finInstrmAttrbts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35)get_store().find_element_user(FININSTRMATTRBTS$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35)get_store().add_element_user(FININSTRMATTRBTS$2);
            }
            target.set(finInstrmAttrbts);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35 addNewFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentAttributes35)get_store().add_element_user(FININSTRMATTRBTS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "FinInstrmAttrbts" element
     */
    public void unsetFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FININSTRMATTRBTS$2, 0);
        }
    }
    
    /**
     * Gets the "InvstmtFndsFinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21 getInvstmtFndsFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21)get_store().find_element_user(INVSTMTFNDSFININSTRMATTRBTS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InvstmtFndsFinInstrmAttrbts" element
     */
    public boolean isSetInvstmtFndsFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INVSTMTFNDSFININSTRMATTRBTS$4) != 0;
        }
    }
    
    /**
     * Sets the "InvstmtFndsFinInstrmAttrbts" element
     */
    public void setInvstmtFndsFinInstrmAttrbts(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21 invstmtFndsFinInstrmAttrbts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21)get_store().find_element_user(INVSTMTFNDSFININSTRMATTRBTS$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21)get_store().add_element_user(INVSTMTFNDSFININSTRMATTRBTS$4);
            }
            target.set(invstmtFndsFinInstrmAttrbts);
        }
    }
    
    /**
     * Appends and returns a new empty "InvstmtFndsFinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21 addNewInvstmtFndsFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21)get_store().add_element_user(INVSTMTFNDSFININSTRMATTRBTS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "InvstmtFndsFinInstrmAttrbts" element
     */
    public void unsetInvstmtFndsFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INVSTMTFNDSFININSTRMATTRBTS$4, 0);
        }
    }
    
    /**
     * Gets the "ValtnHrcutDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details getValtnHrcutDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details)get_store().find_element_user(VALTNHRCUTDTLS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ValtnHrcutDtls" element
     */
    public boolean isSetValtnHrcutDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALTNHRCUTDTLS$6) != 0;
        }
    }
    
    /**
     * Sets the "ValtnHrcutDtls" element
     */
    public void setValtnHrcutDtls(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details valtnHrcutDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details)get_store().find_element_user(VALTNHRCUTDTLS$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details)get_store().add_element_user(VALTNHRCUTDTLS$6);
            }
            target.set(valtnHrcutDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "ValtnHrcutDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details addNewValtnHrcutDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details)get_store().add_element_user(VALTNHRCUTDTLS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ValtnHrcutDtls" element
     */
    public void unsetValtnHrcutDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALTNHRCUTDTLS$6, 0);
        }
    }
    
    /**
     * Gets the "AggtBal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1 getAggtBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1)get_store().find_element_user(AGGTBAL$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AggtBal" element
     */
    public void setAggtBal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1 aggtBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1)get_store().find_element_user(AGGTBAL$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1)get_store().add_element_user(AGGTBAL$8);
            }
            target.set(aggtBal);
        }
    }
    
    /**
     * Appends and returns a new empty "AggtBal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1 addNewAggtBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1)get_store().add_element_user(AGGTBAL$8);
            return target;
        }
    }
    
    /**
     * Gets the "AvlblBal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice getAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().find_element_user(AVLBLBAL$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AvlblBal" element
     */
    public boolean isSetAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVLBLBAL$10) != 0;
        }
    }
    
    /**
     * Sets the "AvlblBal" element
     */
    public void setAvlblBal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice avlblBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().find_element_user(AVLBLBAL$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().add_element_user(AVLBLBAL$10);
            }
            target.set(avlblBal);
        }
    }
    
    /**
     * Appends and returns a new empty "AvlblBal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice addNewAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().add_element_user(AVLBLBAL$10);
            return target;
        }
    }
    
    /**
     * Unsets the "AvlblBal" element
     */
    public void unsetAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVLBLBAL$10, 0);
        }
    }
    
    /**
     * Gets the "NotAvlblBal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice getNotAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().find_element_user(NOTAVLBLBAL$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NotAvlblBal" element
     */
    public boolean isSetNotAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NOTAVLBLBAL$12) != 0;
        }
    }
    
    /**
     * Sets the "NotAvlblBal" element
     */
    public void setNotAvlblBal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice notAvlblBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().find_element_user(NOTAVLBLBAL$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().add_element_user(NOTAVLBLBAL$12);
            }
            target.set(notAvlblBal);
        }
    }
    
    /**
     * Appends and returns a new empty "NotAvlblBal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice addNewNotAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().add_element_user(NOTAVLBLBAL$12);
            return target;
        }
    }
    
    /**
     * Unsets the "NotAvlblBal" element
     */
    public void unsetNotAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NOTAVLBLBAL$12, 0);
        }
    }
    
    /**
     * Gets the "SfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$14, 0);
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
            return get_store().count_elements(SFKPGPLC$14) != 0;
        }
    }
    
    /**
     * Sets the "SfkpgPlc" element
     */
    public void setSfkpgPlc(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice sfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$14);
            }
            target.set(sfkpgPlc);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice addNewSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$14);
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
            get_store().remove_element(SFKPGPLC$14, 0);
        }
    }
    
    /**
     * Gets the "CorpActnOptnTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code.Enum getCorpActnOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNOPTNTP$16, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CorpActnOptnTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code xgetCorpActnOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code)get_store().find_element_user(CORPACTNOPTNTP$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "CorpActnOptnTp" element
     */
    public boolean isSetCorpActnOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPACTNOPTNTP$16) != 0;
        }
    }
    
    /**
     * Sets the "CorpActnOptnTp" element
     */
    public void setCorpActnOptnTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code.Enum corpActnOptnTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNOPTNTP$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORPACTNOPTNTP$16);
            }
            target.setEnumValue(corpActnOptnTp);
        }
    }
    
    /**
     * Sets (as xml) the "CorpActnOptnTp" element
     */
    public void xsetCorpActnOptnTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code corpActnOptnTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code)get_store().find_element_user(CORPACTNOPTNTP$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CorporateActionOption5Code)get_store().add_element_user(CORPACTNOPTNTP$16);
            }
            target.set(corpActnOptnTp);
        }
    }
    
    /**
     * Unsets the "CorpActnOptnTp" element
     */
    public void unsetCorpActnOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPACTNOPTNTP$16, 0);
        }
    }
    
    /**
     * Gets array of all "PricDtls" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5[] getPricDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PRICDTLS$18, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PricDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5 getPricDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5)get_store().find_element_user(PRICDTLS$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PricDtls" element
     */
    public int sizeOfPricDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRICDTLS$18);
        }
    }
    
    /**
     * Sets array of all "PricDtls" element
     */
    public void setPricDtlsArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5[] pricDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(pricDtlsArray, PRICDTLS$18);
        }
    }
    
    /**
     * Sets ith "PricDtls" element
     */
    public void setPricDtlsArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5 pricDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5)get_store().find_element_user(PRICDTLS$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(pricDtls);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PricDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5 insertNewPricDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5)get_store().insert_element_user(PRICDTLS$18, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PricDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5 addNewPricDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5)get_store().add_element_user(PRICDTLS$18);
            return target;
        }
    }
    
    /**
     * Removes the ith "PricDtls" element
     */
    public void removePricDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRICDTLS$18, i);
        }
    }
    
    /**
     * Gets array of all "FXDtls" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14[] getFXDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FXDTLS$20, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "FXDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14 getFXDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14)get_store().find_element_user(FXDTLS$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "FXDtls" element
     */
    public int sizeOfFXDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FXDTLS$20);
        }
    }
    
    /**
     * Sets array of all "FXDtls" element
     */
    public void setFXDtlsArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14[] fxDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fxDtlsArray, FXDTLS$20);
        }
    }
    
    /**
     * Sets ith "FXDtls" element
     */
    public void setFXDtlsArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14 fxDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14)get_store().find_element_user(FXDTLS$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(fxDtls);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FXDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14 insertNewFXDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14)get_store().insert_element_user(FXDTLS$20, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FXDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14 addNewFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14)get_store().add_element_user(FXDTLS$20);
            return target;
        }
    }
    
    /**
     * Removes the ith "FXDtls" element
     */
    public void removeFXDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FXDTLS$20, i);
        }
    }
    
    /**
     * Gets the "DaysAcrd" element
     */
    public long getDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYSACRD$22, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "DaysAcrd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number xgetDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number)get_store().find_element_user(DAYSACRD$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "DaysAcrd" element
     */
    public boolean isSetDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DAYSACRD$22) != 0;
        }
    }
    
    /**
     * Sets the "DaysAcrd" element
     */
    public void setDaysAcrd(long daysAcrd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYSACRD$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAYSACRD$22);
            }
            target.setLongValue(daysAcrd);
        }
    }
    
    /**
     * Sets (as xml) the "DaysAcrd" element
     */
    public void xsetDaysAcrd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number daysAcrd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number)get_store().find_element_user(DAYSACRD$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number)get_store().add_element_user(DAYSACRD$22);
            }
            target.set(daysAcrd);
        }
    }
    
    /**
     * Unsets the "DaysAcrd" element
     */
    public void unsetDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DAYSACRD$22, 0);
        }
    }
    
    /**
     * Gets the "AcctBaseCcyAmts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 getAcctBaseCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().find_element_user(ACCTBASECCYAMTS$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctBaseCcyAmts" element
     */
    public boolean isSetAcctBaseCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTBASECCYAMTS$24) != 0;
        }
    }
    
    /**
     * Sets the "AcctBaseCcyAmts" element
     */
    public void setAcctBaseCcyAmts(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 acctBaseCcyAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().find_element_user(ACCTBASECCYAMTS$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().add_element_user(ACCTBASECCYAMTS$24);
            }
            target.set(acctBaseCcyAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctBaseCcyAmts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 addNewAcctBaseCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().add_element_user(ACCTBASECCYAMTS$24);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctBaseCcyAmts" element
     */
    public void unsetAcctBaseCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTBASECCYAMTS$24, 0);
        }
    }
    
    /**
     * Gets the "InstrmCcyAmts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 getInstrmCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().find_element_user(INSTRMCCYAMTS$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InstrmCcyAmts" element
     */
    public boolean isSetInstrmCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTRMCCYAMTS$26) != 0;
        }
    }
    
    /**
     * Sets the "InstrmCcyAmts" element
     */
    public void setInstrmCcyAmts(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 instrmCcyAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().find_element_user(INSTRMCCYAMTS$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().add_element_user(INSTRMCCYAMTS$26);
            }
            target.set(instrmCcyAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "InstrmCcyAmts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 addNewInstrmCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().add_element_user(INSTRMCCYAMTS$26);
            return target;
        }
    }
    
    /**
     * Unsets the "InstrmCcyAmts" element
     */
    public void unsetInstrmCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTRMCCYAMTS$26, 0);
        }
    }
    
    /**
     * Gets array of all "QtyBrkdwn" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[] getQtyBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(QTYBRKDWN$28, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 getQtyBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().find_element_user(QTYBRKDWN$28, i);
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
            return get_store().count_elements(QTYBRKDWN$28);
        }
    }
    
    /**
     * Sets array of all "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[] qtyBrkdwnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(qtyBrkdwnArray, QTYBRKDWN$28);
        }
    }
    
    /**
     * Sets ith "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 qtyBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().find_element_user(QTYBRKDWN$28, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 insertNewQtyBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().insert_element_user(QTYBRKDWN$28, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 addNewQtyBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().add_element_user(QTYBRKDWN$28);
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
            get_store().remove_element(QTYBRKDWN$28, i);
        }
    }
    
    /**
     * Gets array of all "BalBrkdwn" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11[] getBalBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BALBRKDWN$30, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "BalBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 getBalBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11)get_store().find_element_user(BALBRKDWN$30, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "BalBrkdwn" element
     */
    public int sizeOfBalBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALBRKDWN$30);
        }
    }
    
    /**
     * Sets array of all "BalBrkdwn" element
     */
    public void setBalBrkdwnArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11[] balBrkdwnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(balBrkdwnArray, BALBRKDWN$30);
        }
    }
    
    /**
     * Sets ith "BalBrkdwn" element
     */
    public void setBalBrkdwnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 balBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11)get_store().find_element_user(BALBRKDWN$30, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(balBrkdwn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 insertNewBalBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11)get_store().insert_element_user(BALBRKDWN$30, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 addNewBalBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11)get_store().add_element_user(BALBRKDWN$30);
            return target;
        }
    }
    
    /**
     * Removes the ith "BalBrkdwn" element
     */
    public void removeBalBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALBRKDWN$30, i);
        }
    }
    
    /**
     * Gets array of all "AddtlBalBrkdwn" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[] getAddtlBalBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDTLBALBRKDWN$32, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AddtlBalBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 getAddtlBalBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().find_element_user(ADDTLBALBRKDWN$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AddtlBalBrkdwn" element
     */
    public int sizeOfAddtlBalBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLBALBRKDWN$32);
        }
    }
    
    /**
     * Sets array of all "AddtlBalBrkdwn" element
     */
    public void setAddtlBalBrkdwnArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[] addtlBalBrkdwnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addtlBalBrkdwnArray, ADDTLBALBRKDWN$32);
        }
    }
    
    /**
     * Sets ith "AddtlBalBrkdwn" element
     */
    public void setAddtlBalBrkdwnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 addtlBalBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().find_element_user(ADDTLBALBRKDWN$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(addtlBalBrkdwn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AddtlBalBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 insertNewAddtlBalBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().insert_element_user(ADDTLBALBRKDWN$32, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AddtlBalBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 addNewAddtlBalBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().add_element_user(ADDTLBALBRKDWN$32);
            return target;
        }
    }
    
    /**
     * Removes the ith "AddtlBalBrkdwn" element
     */
    public void removeAddtlBalBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLBALBRKDWN$32, i);
        }
    }
    
    /**
     * Gets array of all "BalAtSfkpgPlc" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24[] getBalAtSfkpgPlcArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BALATSFKPGPLC$34, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "BalAtSfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24 getBalAtSfkpgPlcArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24)get_store().find_element_user(BALATSFKPGPLC$34, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "BalAtSfkpgPlc" element
     */
    public int sizeOfBalAtSfkpgPlcArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALATSFKPGPLC$34);
        }
    }
    
    /**
     * Sets array of all "BalAtSfkpgPlc" element
     */
    public void setBalAtSfkpgPlcArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24[] balAtSfkpgPlcArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(balAtSfkpgPlcArray, BALATSFKPGPLC$34);
        }
    }
    
    /**
     * Sets ith "BalAtSfkpgPlc" element
     */
    public void setBalAtSfkpgPlcArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24 balAtSfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24)get_store().find_element_user(BALATSFKPGPLC$34, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(balAtSfkpgPlc);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalAtSfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24 insertNewBalAtSfkpgPlc(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24)get_store().insert_element_user(BALATSFKPGPLC$34, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalAtSfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24 addNewBalAtSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24)get_store().add_element_user(BALATSFKPGPLC$34);
            return target;
        }
    }
    
    /**
     * Removes the ith "BalAtSfkpgPlc" element
     */
    public void removeBalAtSfkpgPlc(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALATSFKPGPLC$34, i);
        }
    }
    
    /**
     * Gets the "HldgAddtlDtls" element
     */
    public java.lang.String getHldgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HLDGADDTLDTLS$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HldgAddtlDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text xgetHldgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text)get_store().find_element_user(HLDGADDTLDTLS$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "HldgAddtlDtls" element
     */
    public boolean isSetHldgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HLDGADDTLDTLS$36) != 0;
        }
    }
    
    /**
     * Sets the "HldgAddtlDtls" element
     */
    public void setHldgAddtlDtls(java.lang.String hldgAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HLDGADDTLDTLS$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HLDGADDTLDTLS$36);
            }
            target.setStringValue(hldgAddtlDtls);
        }
    }
    
    /**
     * Sets (as xml) the "HldgAddtlDtls" element
     */
    public void xsetHldgAddtlDtls(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text hldgAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text)get_store().find_element_user(HLDGADDTLDTLS$36, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text)get_store().add_element_user(HLDGADDTLDTLS$36);
            }
            target.set(hldgAddtlDtls);
        }
    }
    
    /**
     * Unsets the "HldgAddtlDtls" element
     */
    public void unsetHldgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HLDGADDTLDTLS$36, 0);
        }
    }
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$38, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SplmtryData" element
     */
    public int sizeOfSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPLMTRYDATA$38);
        }
    }
    
    /**
     * Sets array of all "SplmtryData" element
     */
    public void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1[] splmtryDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(splmtryDataArray, SPLMTRYDATA$38);
        }
    }
    
    /**
     * Sets ith "SplmtryData" element
     */
    public void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(splmtryData);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$38, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$38);
            return target;
        }
    }
    
    /**
     * Removes the ith "SplmtryData" element
     */
    public void removeSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPLMTRYDATA$38, i);
        }
    }
}
