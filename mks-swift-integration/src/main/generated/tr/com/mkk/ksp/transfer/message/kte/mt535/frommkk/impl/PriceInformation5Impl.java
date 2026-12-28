/*
 * XML Type:  PriceInformation5
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML PriceInformation5(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class PriceInformation5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceInformation5
{
    private static final long serialVersionUID = 1L;
    
    public PriceInformation5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Tp");
    private static final javax.xml.namespace.QName VAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Val");
    private static final javax.xml.namespace.QName VALTP$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "ValTp");
    private static final javax.xml.namespace.QName SRCOFPRIC$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "SrcOfPric");
    private static final javax.xml.namespace.QName QTNDT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "QtnDt");
    
    
    /**
     * Gets the "Tp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Tp" element
     */
    public void setTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice)get_store().add_element_user(TP$0);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice4Choice)get_store().add_element_user(TP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Val" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice getVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice)get_store().find_element_user(VAL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Val" element
     */
    public void setVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice val)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice)get_store().find_element_user(VAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice)get_store().add_element_user(VAL$2);
            }
            target.set(val);
        }
    }
    
    /**
     * Appends and returns a new empty "Val" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice addNewVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice)get_store().add_element_user(VAL$2);
            return target;
        }
    }
    
    /**
     * Gets the "ValTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice getValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice)get_store().find_element_user(VALTP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ValTp" element
     */
    public void setValTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice valTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice)get_store().find_element_user(VALTP$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice)get_store().add_element_user(VALTP$4);
            }
            target.set(valTp);
        }
    }
    
    /**
     * Appends and returns a new empty "ValTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice addNewValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YieldedOrValueType1Choice)get_store().add_element_user(VALTP$4);
            return target;
        }
    }
    
    /**
     * Gets the "SrcOfPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6 getSrcOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6)get_store().find_element_user(SRCOFPRIC$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SrcOfPric" element
     */
    public boolean isSetSrcOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SRCOFPRIC$6) != 0;
        }
    }
    
    /**
     * Sets the "SrcOfPric" element
     */
    public void setSrcOfPric(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6 srcOfPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6)get_store().find_element_user(SRCOFPRIC$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6)get_store().add_element_user(SRCOFPRIC$6);
            }
            target.set(srcOfPric);
        }
    }
    
    /**
     * Appends and returns a new empty "SrcOfPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6 addNewSrcOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MarketIdentification6)get_store().add_element_user(SRCOFPRIC$6);
            return target;
        }
    }
    
    /**
     * Unsets the "SrcOfPric" element
     */
    public void unsetSrcOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SRCOFPRIC$6, 0);
        }
    }
    
    /**
     * Gets the "QtnDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice getQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().find_element_user(QTNDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "QtnDt" element
     */
    public boolean isSetQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTNDT$8) != 0;
        }
    }
    
    /**
     * Sets the "QtnDt" element
     */
    public void setQtnDt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice qtnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().find_element_user(QTNDT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().add_element_user(QTNDT$8);
            }
            target.set(qtnDt);
        }
    }
    
    /**
     * Appends and returns a new empty "QtnDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice addNewQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().add_element_user(QTNDT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "QtnDt" element
     */
    public void unsetQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTNDT$8, 0);
        }
    }
}
