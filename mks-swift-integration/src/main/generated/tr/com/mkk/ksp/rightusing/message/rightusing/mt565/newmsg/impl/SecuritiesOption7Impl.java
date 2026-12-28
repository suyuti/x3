/*
 * XML Type:  SecuritiesOption7
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML SecuritiesOption7(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class SecuritiesOption7Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesOption7Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CONDLQTY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CondlQty");
    private static final javax.xml.namespace.QName OVERANDABOVNRMLNSRDENTITLMNTQTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OverAndAbovNrmlNsrdEntitlmntQty");
    private static final javax.xml.namespace.QName INSTDORQTYTORCV$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "InstdOrQtyToRcv");
    
    
    /**
     * Gets the "CondlQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getCondlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(CONDLQTY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CondlQty" element
     */
    public boolean isSetCondlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONDLQTY$0) != 0;
        }
    }
    
    /**
     * Sets the "CondlQty" element
     */
    public void setCondlQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice condlQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(CONDLQTY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(CONDLQTY$0);
            }
            target.set(condlQty);
        }
    }
    
    /**
     * Appends and returns a new empty "CondlQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewCondlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(CONDLQTY$0);
            return target;
        }
    }
    
    /**
     * Unsets the "CondlQty" element
     */
    public void unsetCondlQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONDLQTY$0, 0);
        }
    }
    
    /**
     * Gets the "OverAndAbovNrmlNsrdEntitlmntQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getOverAndAbovNrmlNsrdEntitlmntQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(OVERANDABOVNRMLNSRDENTITLMNTQTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OverAndAbovNrmlNsrdEntitlmntQty" element
     */
    public boolean isSetOverAndAbovNrmlNsrdEntitlmntQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERANDABOVNRMLNSRDENTITLMNTQTY$2) != 0;
        }
    }
    
    /**
     * Sets the "OverAndAbovNrmlNsrdEntitlmntQty" element
     */
    public void setOverAndAbovNrmlNsrdEntitlmntQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice overAndAbovNrmlNsrdEntitlmntQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(OVERANDABOVNRMLNSRDENTITLMNTQTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(OVERANDABOVNRMLNSRDENTITLMNTQTY$2);
            }
            target.set(overAndAbovNrmlNsrdEntitlmntQty);
        }
    }
    
    /**
     * Appends and returns a new empty "OverAndAbovNrmlNsrdEntitlmntQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewOverAndAbovNrmlNsrdEntitlmntQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(OVERANDABOVNRMLNSRDENTITLMNTQTY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "OverAndAbovNrmlNsrdEntitlmntQty" element
     */
    public void unsetOverAndAbovNrmlNsrdEntitlmntQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERANDABOVNRMLNSRDENTITLMNTQTY$2, 0);
        }
    }
    
    /**
     * Gets the "InstdOrQtyToRcv" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice getInstdOrQtyToRcv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice)get_store().find_element_user(INSTDORQTYTORCV$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InstdOrQtyToRcv" element
     */
    public void setInstdOrQtyToRcv(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice instdOrQtyToRcv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice)get_store().find_element_user(INSTDORQTYTORCV$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice)get_store().add_element_user(INSTDORQTYTORCV$4);
            }
            target.set(instdOrQtyToRcv);
        }
    }
    
    /**
     * Appends and returns a new empty "InstdOrQtyToRcv" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice addNewInstdOrQtyToRcv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice)get_store().add_element_user(INSTDORQTYTORCV$4);
            return target;
        }
    }
}
