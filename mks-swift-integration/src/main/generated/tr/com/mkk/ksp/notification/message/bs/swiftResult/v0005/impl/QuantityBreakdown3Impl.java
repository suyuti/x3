/*
 * XML Type:  QuantityBreakdown3
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityBreakdown3
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML QuantityBreakdown3(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class QuantityBreakdown3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityBreakdown3
{
    private static final long serialVersionUID = 1L;
    
    public QuantityBreakdown3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOTNB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "LotNb");
    private static final javax.xml.namespace.QName LOTQTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "LotQty");
    private static final javax.xml.namespace.QName LOTDTTM$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "LotDtTm");
    private static final javax.xml.namespace.QName LOTPRIC$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "LotPric");
    private static final javax.xml.namespace.QName TPOFPRIC$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TpOfPric");
    
    
    /**
     * Gets the "LotNb" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice getLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().find_element_user(LOTNB$0, 0);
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
    public void setLotNb(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice lotNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().find_element_user(LOTNB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().add_element_user(LOTNB$0);
            }
            target.set(lotNb);
        }
    }
    
    /**
     * Appends and returns a new empty "LotNb" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice addNewLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Number2Choice)get_store().add_element_user(LOTNB$0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice getLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().find_element_user(LOTQTY$2, 0);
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
    public void setLotQty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice lotQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().find_element_user(LOTQTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().add_element_user(LOTQTY$2);
            }
            target.set(lotQty);
        }
    }
    
    /**
     * Appends and returns a new empty "LotQty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice addNewLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().add_element_user(LOTQTY$2);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice getLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$4, 0);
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
    public void setLotDtTm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice lotDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$4);
            }
            target.set(lotDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "LotDtTm" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice addNewLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$4);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 getLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(LOTPRIC$6, 0);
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
    public void setLotPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 lotPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(LOTPRIC$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(LOTPRIC$6);
            }
            target.set(lotPric);
        }
    }
    
    /**
     * Appends and returns a new empty "LotPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 addNewLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(LOTPRIC$6);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice getTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$8, 0);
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
    public void setTpOfPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice tpOfPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$8);
            }
            target.set(tpOfPric);
        }
    }
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice addNewTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$8);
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
