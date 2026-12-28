/*
 * XML Type:  AggregateBalancePerSafekeepingPlace24
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML AggregateBalancePerSafekeepingPlace24(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class AggregateBalancePerSafekeepingPlace24Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalancePerSafekeepingPlace24
{
    private static final long serialVersionUID = 1L;
    
    public AggregateBalancePerSafekeepingPlace24Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SFKPGPLC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "SfkpgPlc");
    private static final javax.xml.namespace.QName PLCOFLISTG$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "PlcOfListg");
    private static final javax.xml.namespace.QName PLDGEE$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Pldgee");
    private static final javax.xml.namespace.QName AGGTBAL$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AggtBal");
    private static final javax.xml.namespace.QName AVLBLBAL$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AvlblBal");
    private static final javax.xml.namespace.QName NOTAVLBLBAL$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "NotAvlblBal");
    private static final javax.xml.namespace.QName PRICDTLS$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "PricDtls");
    private static final javax.xml.namespace.QName FXDTLS$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "FXDtls");
    private static final javax.xml.namespace.QName DAYSACRD$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "DaysAcrd");
    private static final javax.xml.namespace.QName ACCTBASECCYAMTS$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AcctBaseCcyAmts");
    private static final javax.xml.namespace.QName INSTRMCCYAMTS$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "InstrmCcyAmts");
    private static final javax.xml.namespace.QName QTYBRKDWN$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "QtyBrkdwn");
    private static final javax.xml.namespace.QName XPSRTP$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "XpsrTp");
    private static final javax.xml.namespace.QName BALBRKDWN$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "BalBrkdwn");
    private static final javax.xml.namespace.QName ADDTLBALBRKDWN$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AddtlBalBrkdwn");
    private static final javax.xml.namespace.QName HLDGADDTLDTLS$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "HldgAddtlDtls");
    
    
    /**
     * Gets the "SfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$0);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$0);
            return target;
        }
    }
    
    /**
     * Gets the "PlcOfListg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice getPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice)get_store().find_element_user(PLCOFLISTG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PlcOfListg" element
     */
    public boolean isSetPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PLCOFLISTG$2) != 0;
        }
    }
    
    /**
     * Sets the "PlcOfListg" element
     */
    public void setPlcOfListg(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice plcOfListg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice)get_store().find_element_user(PLCOFLISTG$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice)get_store().add_element_user(PLCOFLISTG$2);
            }
            target.set(plcOfListg);
        }
    }
    
    /**
     * Appends and returns a new empty "PlcOfListg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice addNewPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification3Choice)get_store().add_element_user(PLCOFLISTG$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PlcOfListg" element
     */
    public void unsetPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PLCOFLISTG$2, 0);
        }
    }
    
    /**
     * Gets the "Pldgee" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice getPldgee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice)get_store().find_element_user(PLDGEE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Pldgee" element
     */
    public boolean isSetPldgee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PLDGEE$4) != 0;
        }
    }
    
    /**
     * Sets the "Pldgee" element
     */
    public void setPldgee(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice pldgee)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice)get_store().find_element_user(PLDGEE$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice)get_store().add_element_user(PLDGEE$4);
            }
            target.set(pldgee);
        }
    }
    
    /**
     * Appends and returns a new empty "Pldgee" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice addNewPldgee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice)get_store().add_element_user(PLDGEE$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Pldgee" element
     */
    public void unsetPldgee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PLDGEE$4, 0);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1)get_store().find_element_user(AGGTBAL$6, 0);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1)get_store().find_element_user(AGGTBAL$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1)get_store().add_element_user(AGGTBAL$6);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance1)get_store().add_element_user(AGGTBAL$6);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().find_element_user(AVLBLBAL$8, 0);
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
            return get_store().count_elements(AVLBLBAL$8) != 0;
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().find_element_user(AVLBLBAL$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().add_element_user(AVLBLBAL$8);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().add_element_user(AVLBLBAL$8);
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
            get_store().remove_element(AVLBLBAL$8, 0);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().find_element_user(NOTAVLBLBAL$10, 0);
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
            return get_store().count_elements(NOTAVLBLBAL$10) != 0;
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().find_element_user(NOTAVLBLBAL$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().add_element_user(NOTAVLBLBAL$10);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity5Choice)get_store().add_element_user(NOTAVLBLBAL$10);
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
            get_store().remove_element(NOTAVLBLBAL$10, 0);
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
            get_store().find_all_element_users(PRICDTLS$12, targetList);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5)get_store().find_element_user(PRICDTLS$12, i);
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
            return get_store().count_elements(PRICDTLS$12);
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
            arraySetterHelper(pricDtlsArray, PRICDTLS$12);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5)get_store().find_element_user(PRICDTLS$12, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5)get_store().insert_element_user(PRICDTLS$12, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5)get_store().add_element_user(PRICDTLS$12);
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
            get_store().remove_element(PRICDTLS$12, i);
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
            get_store().find_all_element_users(FXDTLS$14, targetList);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14)get_store().find_element_user(FXDTLS$14, i);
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
            return get_store().count_elements(FXDTLS$14);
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
            arraySetterHelper(fxDtlsArray, FXDTLS$14);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14)get_store().find_element_user(FXDTLS$14, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14)get_store().insert_element_user(FXDTLS$14, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ForeignExchangeTerms14)get_store().add_element_user(FXDTLS$14);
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
            get_store().remove_element(FXDTLS$14, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYSACRD$16, 0);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number)get_store().find_element_user(DAYSACRD$16, 0);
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
            return get_store().count_elements(DAYSACRD$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYSACRD$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAYSACRD$16);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number)get_store().find_element_user(DAYSACRD$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number)get_store().add_element_user(DAYSACRD$16);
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
            get_store().remove_element(DAYSACRD$16, 0);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().find_element_user(ACCTBASECCYAMTS$18, 0);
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
            return get_store().count_elements(ACCTBASECCYAMTS$18) != 0;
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().find_element_user(ACCTBASECCYAMTS$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().add_element_user(ACCTBASECCYAMTS$18);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().add_element_user(ACCTBASECCYAMTS$18);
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
            get_store().remove_element(ACCTBASECCYAMTS$18, 0);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().find_element_user(INSTRMCCYAMTS$20, 0);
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
            return get_store().count_elements(INSTRMCCYAMTS$20) != 0;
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().find_element_user(INSTRMCCYAMTS$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().add_element_user(INSTRMCCYAMTS$20);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3)get_store().add_element_user(INSTRMCCYAMTS$20);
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
            get_store().remove_element(INSTRMCCYAMTS$20, 0);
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
            get_store().find_all_element_users(QTYBRKDWN$22, targetList);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().find_element_user(QTYBRKDWN$22, i);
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
            return get_store().count_elements(QTYBRKDWN$22);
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
            arraySetterHelper(qtyBrkdwnArray, QTYBRKDWN$22);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().find_element_user(QTYBRKDWN$22, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().insert_element_user(QTYBRKDWN$22, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().add_element_user(QTYBRKDWN$22);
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
            get_store().remove_element(QTYBRKDWN$22, i);
        }
    }
    
    /**
     * Gets the "XpsrTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice getXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice)get_store().find_element_user(XPSRTP$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "XpsrTp" element
     */
    public boolean isSetXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(XPSRTP$24) != 0;
        }
    }
    
    /**
     * Sets the "XpsrTp" element
     */
    public void setXpsrTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice xpsrTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice)get_store().find_element_user(XPSRTP$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice)get_store().add_element_user(XPSRTP$24);
            }
            target.set(xpsrTp);
        }
    }
    
    /**
     * Appends and returns a new empty "XpsrTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice addNewXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ExposureType12Choice)get_store().add_element_user(XPSRTP$24);
            return target;
        }
    }
    
    /**
     * Unsets the "XpsrTp" element
     */
    public void unsetXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(XPSRTP$24, 0);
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
            get_store().find_all_element_users(BALBRKDWN$26, targetList);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11)get_store().find_element_user(BALBRKDWN$26, i);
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
            return get_store().count_elements(BALBRKDWN$26);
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
            arraySetterHelper(balBrkdwnArray, BALBRKDWN$26);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11)get_store().find_element_user(BALBRKDWN$26, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11)get_store().insert_element_user(BALBRKDWN$26, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11)get_store().add_element_user(BALBRKDWN$26);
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
            get_store().remove_element(BALBRKDWN$26, i);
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
            get_store().find_all_element_users(ADDTLBALBRKDWN$28, targetList);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().find_element_user(ADDTLBALBRKDWN$28, i);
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
            return get_store().count_elements(ADDTLBALBRKDWN$28);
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
            arraySetterHelper(addtlBalBrkdwnArray, ADDTLBALBRKDWN$28);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().find_element_user(ADDTLBALBRKDWN$28, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().insert_element_user(ADDTLBALBRKDWN$28, i);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().add_element_user(ADDTLBALBRKDWN$28);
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
            get_store().remove_element(ADDTLBALBRKDWN$28, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HLDGADDTLDTLS$30, 0);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text)get_store().find_element_user(HLDGADDTLDTLS$30, 0);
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
            return get_store().count_elements(HLDGADDTLDTLS$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HLDGADDTLDTLS$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HLDGADDTLDTLS$30);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text)get_store().find_element_user(HLDGADDTLDTLS$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text)get_store().add_element_user(HLDGADDTLDTLS$30);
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
            get_store().remove_element(HLDGADDTLDTLS$30, 0);
        }
    }
}
