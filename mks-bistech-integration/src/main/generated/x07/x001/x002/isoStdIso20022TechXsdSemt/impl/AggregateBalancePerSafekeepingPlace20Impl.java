/*
 * XML Type:  AggregateBalancePerSafekeepingPlace20
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalancePerSafekeepingPlace20
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML AggregateBalancePerSafekeepingPlace20(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class AggregateBalancePerSafekeepingPlace20Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalancePerSafekeepingPlace20
{
    private static final long serialVersionUID = 1L;
    
    public AggregateBalancePerSafekeepingPlace20Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SFKPGPLC$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "SfkpgPlc");
    private static final javax.xml.namespace.QName PLCOFLISTG$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "PlcOfListg");
    private static final javax.xml.namespace.QName AGGTBAL$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "AggtBal");
    private static final javax.xml.namespace.QName AVLBLBAL$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "AvlblBal");
    private static final javax.xml.namespace.QName NOTAVLBLBAL$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "NotAvlblBal");
    private static final javax.xml.namespace.QName PRICDTLS$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "PricDtls");
    private static final javax.xml.namespace.QName FXDTLS$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "FXDtls");
    private static final javax.xml.namespace.QName DAYSACRD$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "DaysAcrd");
    private static final javax.xml.namespace.QName ACCTBASECCYAMTS$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "AcctBaseCcyAmts");
    private static final javax.xml.namespace.QName INSTRMCCYAMTS$18 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "InstrmCcyAmts");
    private static final javax.xml.namespace.QName QTYBRKDWN$20 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "QtyBrkdwn");
    private static final javax.xml.namespace.QName BALBRKDWN$22 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "BalBrkdwn");
    private static final javax.xml.namespace.QName ADDTLBALBRKDWN$24 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "AddtlBalBrkdwn");
    private static final javax.xml.namespace.QName HLDGADDTLDTLS$26 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "HldgAddtlDtls");
    
    
    /**
     * Gets the "SfkpgPlc" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$0, 0);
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
    public void setSfkpgPlc(x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice sfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$0);
            }
            target.set(sfkpgPlc);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice addNewSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$0);
            return target;
        }
    }
    
    /**
     * Gets the "PlcOfListg" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice getPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice)get_store().find_element_user(PLCOFLISTG$2, 0);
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
    public void setPlcOfListg(x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice plcOfListg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice)get_store().find_element_user(PLCOFLISTG$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice)get_store().add_element_user(PLCOFLISTG$2);
            }
            target.set(plcOfListg);
        }
    }
    
    /**
     * Appends and returns a new empty "PlcOfListg" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice addNewPlcOfListg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification3Choice)get_store().add_element_user(PLCOFLISTG$2);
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
     * Gets the "AggtBal" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1 getAggtBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1)get_store().find_element_user(AGGTBAL$4, 0);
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
    public void setAggtBal(x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1 aggtBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1)get_store().find_element_user(AGGTBAL$4, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1)get_store().add_element_user(AGGTBAL$4);
            }
            target.set(aggtBal);
        }
    }
    
    /**
     * Appends and returns a new empty "AggtBal" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1 addNewAggtBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Balance1)get_store().add_element_user(AGGTBAL$4);
            return target;
        }
    }
    
    /**
     * Gets the "AvlblBal" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice getAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice)get_store().find_element_user(AVLBLBAL$6, 0);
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
            return get_store().count_elements(AVLBLBAL$6) != 0;
        }
    }
    
    /**
     * Sets the "AvlblBal" element
     */
    public void setAvlblBal(x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice avlblBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice)get_store().find_element_user(AVLBLBAL$6, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice)get_store().add_element_user(AVLBLBAL$6);
            }
            target.set(avlblBal);
        }
    }
    
    /**
     * Appends and returns a new empty "AvlblBal" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice addNewAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice)get_store().add_element_user(AVLBLBAL$6);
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
            get_store().remove_element(AVLBLBAL$6, 0);
        }
    }
    
    /**
     * Gets the "NotAvlblBal" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice getNotAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice)get_store().find_element_user(NOTAVLBLBAL$8, 0);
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
            return get_store().count_elements(NOTAVLBLBAL$8) != 0;
        }
    }
    
    /**
     * Sets the "NotAvlblBal" element
     */
    public void setNotAvlblBal(x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice notAvlblBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice)get_store().find_element_user(NOTAVLBLBAL$8, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice)get_store().add_element_user(NOTAVLBLBAL$8);
            }
            target.set(notAvlblBal);
        }
    }
    
    /**
     * Appends and returns a new empty "NotAvlblBal" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice addNewNotAvlblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice)get_store().add_element_user(NOTAVLBLBAL$8);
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
            get_store().remove_element(NOTAVLBLBAL$8, 0);
        }
    }
    
    /**
     * Gets array of all "PricDtls" elements
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5[] getPricDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PRICDTLS$10, targetList);
            x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5[] result = new x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PricDtls" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 getPricDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5)get_store().find_element_user(PRICDTLS$10, i);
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
            return get_store().count_elements(PRICDTLS$10);
        }
    }
    
    /**
     * Sets array of all "PricDtls" element
     */
    public void setPricDtlsArray(x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5[] pricDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(pricDtlsArray, PRICDTLS$10);
        }
    }
    
    /**
     * Sets ith "PricDtls" element
     */
    public void setPricDtlsArray(int i, x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 pricDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5)get_store().find_element_user(PRICDTLS$10, i);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 insertNewPricDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5)get_store().insert_element_user(PRICDTLS$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PricDtls" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 addNewPricDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5)get_store().add_element_user(PRICDTLS$10);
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
            get_store().remove_element(PRICDTLS$10, i);
        }
    }
    
    /**
     * Gets array of all "FXDtls" elements
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14[] getFXDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FXDTLS$12, targetList);
            x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14[] result = new x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "FXDtls" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 getFXDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14)get_store().find_element_user(FXDTLS$12, i);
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
            return get_store().count_elements(FXDTLS$12);
        }
    }
    
    /**
     * Sets array of all "FXDtls" element
     */
    public void setFXDtlsArray(x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14[] fxDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fxDtlsArray, FXDTLS$12);
        }
    }
    
    /**
     * Sets ith "FXDtls" element
     */
    public void setFXDtlsArray(int i, x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 fxDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14)get_store().find_element_user(FXDTLS$12, i);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 insertNewFXDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14)get_store().insert_element_user(FXDTLS$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FXDtls" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 addNewFXDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14)get_store().add_element_user(FXDTLS$12);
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
            get_store().remove_element(FXDTLS$12, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYSACRD$14, 0);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Number xgetDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Number target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Number)get_store().find_element_user(DAYSACRD$14, 0);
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
            return get_store().count_elements(DAYSACRD$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYSACRD$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAYSACRD$14);
            }
            target.setLongValue(daysAcrd);
        }
    }
    
    /**
     * Sets (as xml) the "DaysAcrd" element
     */
    public void xsetDaysAcrd(x07.x001.x002.isoStdIso20022TechXsdSemt.Number daysAcrd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Number target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Number)get_store().find_element_user(DAYSACRD$14, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Number)get_store().add_element_user(DAYSACRD$14);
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
            get_store().remove_element(DAYSACRD$14, 0);
        }
    }
    
    /**
     * Gets the "AcctBaseCcyAmts" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 getAcctBaseCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3)get_store().find_element_user(ACCTBASECCYAMTS$16, 0);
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
            return get_store().count_elements(ACCTBASECCYAMTS$16) != 0;
        }
    }
    
    /**
     * Sets the "AcctBaseCcyAmts" element
     */
    public void setAcctBaseCcyAmts(x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 acctBaseCcyAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3)get_store().find_element_user(ACCTBASECCYAMTS$16, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3)get_store().add_element_user(ACCTBASECCYAMTS$16);
            }
            target.set(acctBaseCcyAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctBaseCcyAmts" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 addNewAcctBaseCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3)get_store().add_element_user(ACCTBASECCYAMTS$16);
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
            get_store().remove_element(ACCTBASECCYAMTS$16, 0);
        }
    }
    
    /**
     * Gets the "InstrmCcyAmts" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 getInstrmCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3)get_store().find_element_user(INSTRMCCYAMTS$18, 0);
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
            return get_store().count_elements(INSTRMCCYAMTS$18) != 0;
        }
    }
    
    /**
     * Sets the "InstrmCcyAmts" element
     */
    public void setInstrmCcyAmts(x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 instrmCcyAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3)get_store().find_element_user(INSTRMCCYAMTS$18, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3)get_store().add_element_user(INSTRMCCYAMTS$18);
            }
            target.set(instrmCcyAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "InstrmCcyAmts" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 addNewInstrmCcyAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3)get_store().add_element_user(INSTRMCCYAMTS$18);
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
            get_store().remove_element(INSTRMCCYAMTS$18, 0);
        }
    }
    
    /**
     * Gets array of all "QtyBrkdwn" elements
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23[] getQtyBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(QTYBRKDWN$20, targetList);
            x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23[] result = new x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 getQtyBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23)get_store().find_element_user(QTYBRKDWN$20, i);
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
            return get_store().count_elements(QTYBRKDWN$20);
        }
    }
    
    /**
     * Sets array of all "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23[] qtyBrkdwnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(qtyBrkdwnArray, QTYBRKDWN$20);
        }
    }
    
    /**
     * Sets ith "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(int i, x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 qtyBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23)get_store().find_element_user(QTYBRKDWN$20, i);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 insertNewQtyBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23)get_store().insert_element_user(QTYBRKDWN$20, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 addNewQtyBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23)get_store().add_element_user(QTYBRKDWN$20);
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
            get_store().remove_element(QTYBRKDWN$20, i);
        }
    }
    
    /**
     * Gets array of all "BalBrkdwn" elements
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11[] getBalBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BALBRKDWN$22, targetList);
            x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11[] result = new x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "BalBrkdwn" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 getBalBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11)get_store().find_element_user(BALBRKDWN$22, i);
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
            return get_store().count_elements(BALBRKDWN$22);
        }
    }
    
    /**
     * Sets array of all "BalBrkdwn" element
     */
    public void setBalBrkdwnArray(x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11[] balBrkdwnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(balBrkdwnArray, BALBRKDWN$22);
        }
    }
    
    /**
     * Sets ith "BalBrkdwn" element
     */
    public void setBalBrkdwnArray(int i, x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 balBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11)get_store().find_element_user(BALBRKDWN$22, i);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 insertNewBalBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11)get_store().insert_element_user(BALBRKDWN$22, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalBrkdwn" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 addNewBalBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11)get_store().add_element_user(BALBRKDWN$22);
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
            get_store().remove_element(BALBRKDWN$22, i);
        }
    }
    
    /**
     * Gets array of all "AddtlBalBrkdwn" elements
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11[] getAddtlBalBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDTLBALBRKDWN$24, targetList);
            x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11[] result = new x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AddtlBalBrkdwn" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 getAddtlBalBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11)get_store().find_element_user(ADDTLBALBRKDWN$24, i);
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
            return get_store().count_elements(ADDTLBALBRKDWN$24);
        }
    }
    
    /**
     * Sets array of all "AddtlBalBrkdwn" element
     */
    public void setAddtlBalBrkdwnArray(x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11[] addtlBalBrkdwnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addtlBalBrkdwnArray, ADDTLBALBRKDWN$24);
        }
    }
    
    /**
     * Sets ith "AddtlBalBrkdwn" element
     */
    public void setAddtlBalBrkdwnArray(int i, x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 addtlBalBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11)get_store().find_element_user(ADDTLBALBRKDWN$24, i);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 insertNewAddtlBalBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11)get_store().insert_element_user(ADDTLBALBRKDWN$24, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AddtlBalBrkdwn" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 addNewAddtlBalBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11)get_store().add_element_user(ADDTLBALBRKDWN$24);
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
            get_store().remove_element(ADDTLBALBRKDWN$24, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HLDGADDTLDTLS$26, 0);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Max350Text xgetHldgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Max350Text target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max350Text)get_store().find_element_user(HLDGADDTLDTLS$26, 0);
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
            return get_store().count_elements(HLDGADDTLDTLS$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HLDGADDTLDTLS$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HLDGADDTLDTLS$26);
            }
            target.setStringValue(hldgAddtlDtls);
        }
    }
    
    /**
     * Sets (as xml) the "HldgAddtlDtls" element
     */
    public void xsetHldgAddtlDtls(x07.x001.x002.isoStdIso20022TechXsdSemt.Max350Text hldgAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Max350Text target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max350Text)get_store().find_element_user(HLDGADDTLDTLS$26, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max350Text)get_store().add_element_user(HLDGADDTLDTLS$26);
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
            get_store().remove_element(HLDGADDTLDTLS$26, 0);
        }
    }
}
