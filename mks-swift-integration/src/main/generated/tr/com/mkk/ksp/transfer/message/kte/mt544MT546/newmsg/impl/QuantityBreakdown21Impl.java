/*
 * XML Type:  QuantityBreakdown21
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML QuantityBreakdown21(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class QuantityBreakdown21Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21
{
    private static final long serialVersionUID = 1L;
    
    public QuantityBreakdown21Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOTNB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "LotNb");
    private static final javax.xml.namespace.QName LOTQTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "LotQty");
    private static final javax.xml.namespace.QName SCTIESSUBBALTP$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "SctiesSubBalTp");
    private static final javax.xml.namespace.QName LOTDTTM$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "LotDtTm");
    private static final javax.xml.namespace.QName LOTPRIC$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "LotPric");
    private static final javax.xml.namespace.QName TPOFPRIC$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "TpOfPric");
    
    
    /**
     * Gets the "LotNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39 getLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39)get_store().find_element_user(LOTNB$0, 0);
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
    public void setLotNb(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39 lotNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39)get_store().find_element_user(LOTNB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39)get_store().add_element_user(LOTNB$0);
            }
            target.set(lotNb);
        }
    }
    
    /**
     * Appends and returns a new empty "LotNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39 addNewLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39)get_store().add_element_user(LOTNB$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice getLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(LOTQTY$2, 0);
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
    public void setLotQty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice lotQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(LOTQTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(LOTQTY$2);
            }
            target.set(lotQty);
        }
    }
    
    /**
     * Appends and returns a new empty "LotQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice addNewLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(LOTQTY$2);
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
     * Gets the "SctiesSubBalTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 getSctiesSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25)get_store().find_element_user(SCTIESSUBBALTP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesSubBalTp" element
     */
    public boolean isSetSctiesSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESSUBBALTP$4) != 0;
        }
    }
    
    /**
     * Sets the "SctiesSubBalTp" element
     */
    public void setSctiesSubBalTp(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 sctiesSubBalTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25)get_store().find_element_user(SCTIESSUBBALTP$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25)get_store().add_element_user(SCTIESSUBBALTP$4);
            }
            target.set(sctiesSubBalTp);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSubBalTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 addNewSctiesSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25)get_store().add_element_user(SCTIESSUBBALTP$4);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesSubBalTp" element
     */
    public void unsetSctiesSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESSUBBALTP$4, 0);
        }
    }
    
    /**
     * Gets the "LotDtTm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice getLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$6, 0);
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
            return get_store().count_elements(LOTDTTM$6) != 0;
        }
    }
    
    /**
     * Sets the "LotDtTm" element
     */
    public void setLotDtTm(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice lotDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$6);
            }
            target.set(lotDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "LotDtTm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice addNewLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$6);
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
            get_store().remove_element(LOTDTTM$6, 0);
        }
    }
    
    /**
     * Gets the "LotPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3 getLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3)get_store().find_element_user(LOTPRIC$8, 0);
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
            return get_store().count_elements(LOTPRIC$8) != 0;
        }
    }
    
    /**
     * Sets the "LotPric" element
     */
    public void setLotPric(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3 lotPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3)get_store().find_element_user(LOTPRIC$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3)get_store().add_element_user(LOTPRIC$8);
            }
            target.set(lotPric);
        }
    }
    
    /**
     * Appends and returns a new empty "LotPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3 addNewLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3)get_store().add_element_user(LOTPRIC$8);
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
            get_store().remove_element(LOTPRIC$8, 0);
        }
    }
    
    /**
     * Gets the "TpOfPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice getTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice)get_store().find_element_user(TPOFPRIC$10, 0);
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
            return get_store().count_elements(TPOFPRIC$10) != 0;
        }
    }
    
    /**
     * Sets the "TpOfPric" element
     */
    public void setTpOfPric(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice tpOfPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice)get_store().find_element_user(TPOFPRIC$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice)get_store().add_element_user(TPOFPRIC$10);
            }
            target.set(tpOfPric);
        }
    }
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice addNewTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice)get_store().add_element_user(TPOFPRIC$10);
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
            get_store().remove_element(TPOFPRIC$10, 0);
        }
    }
}
