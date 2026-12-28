/*
 * XML Type:  QuantityBreakdown23
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML QuantityBreakdown23(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class QuantityBreakdown23Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23
{
    private static final long serialVersionUID = 1L;
    
    public QuantityBreakdown23Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOTNB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "LotNb");
    private static final javax.xml.namespace.QName LOTQTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "LotQty");
    private static final javax.xml.namespace.QName LOTDTTM$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "LotDtTm");
    private static final javax.xml.namespace.QName LOTPRIC$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "LotPric");
    private static final javax.xml.namespace.QName TPOFPRIC$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "TpOfPric");
    
    
    /**
     * Gets the "LotNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37 getLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37)get_store().find_element_user(LOTNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LotNb" element
     */
    public boolean isSetLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOTNB$0) != 0;
        }
    }
    
    /**
     * Sets the "LotNb" element
     */
    public void setLotNb(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37 lotNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37)get_store().find_element_user(LOTNB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37)get_store().add_element_user(LOTNB$0);
            }
            target.set(lotNb);
        }
    }
    
    /**
     * Appends and returns a new empty "LotNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37 addNewLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification37)get_store().add_element_user(LOTNB$0);
            return target;
        }
    }
    
    /**
     * Unsets the "LotNb" element
     */
    public void unsetLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOTNB$0, 0);
        }
    }
    
    /**
     * Gets the "LotQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4 getLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4)get_store().find_element_user(LOTQTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LotQty" element
     */
    public boolean isSetLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOTQTY$2) != 0;
        }
    }
    
    /**
     * Sets the "LotQty" element
     */
    public void setLotQty(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4 lotQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4)get_store().find_element_user(LOTQTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4)get_store().add_element_user(LOTQTY$2);
            }
            target.set(lotQty);
        }
    }
    
    /**
     * Appends and returns a new empty "LotQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4 addNewLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4)get_store().add_element_user(LOTQTY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LotQty" element
     */
    public void unsetLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOTQTY$2, 0);
        }
    }
    
    /**
     * Gets the "LotDtTm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice getLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LotDtTm" element
     */
    public boolean isSetLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOTDTTM$4) != 0;
        }
    }
    
    /**
     * Sets the "LotDtTm" element
     */
    public void setLotDtTm(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice lotDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$4);
            }
            target.set(lotDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "LotDtTm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice addNewLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$4);
            return target;
        }
    }
    
    /**
     * Unsets the "LotDtTm" element
     */
    public void unsetLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOTDTTM$4, 0);
        }
    }
    
    /**
     * Gets the "LotPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2 getLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2)get_store().find_element_user(LOTPRIC$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LotPric" element
     */
    public boolean isSetLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOTPRIC$6) != 0;
        }
    }
    
    /**
     * Sets the "LotPric" element
     */
    public void setLotPric(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2 lotPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2)get_store().find_element_user(LOTPRIC$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2)get_store().add_element_user(LOTPRIC$6);
            }
            target.set(lotPric);
        }
    }
    
    /**
     * Appends and returns a new empty "LotPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2 addNewLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Price2)get_store().add_element_user(LOTPRIC$6);
            return target;
        }
    }
    
    /**
     * Unsets the "LotPric" element
     */
    public void unsetLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOTPRIC$6, 0);
        }
    }
    
    /**
     * Gets the "TpOfPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice getTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TpOfPric" element
     */
    public boolean isSetTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TPOFPRIC$8) != 0;
        }
    }
    
    /**
     * Sets the "TpOfPric" element
     */
    public void setTpOfPric(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice tpOfPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$8);
            }
            target.set(tpOfPric);
        }
    }
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice addNewTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$8);
            return target;
        }
    }
    
    /**
     * Unsets the "TpOfPric" element
     */
    public void unsetTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TPOFPRIC$8, 0);
        }
    }
}
