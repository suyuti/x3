/*
 * XML Type:  Linkages1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML Linkages1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class Linkages1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1
{
    private static final long serialVersionUID = 1L;
    
    public Linkages1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRCGPOS$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PrcgPos");
    private static final javax.xml.namespace.QName MSGNB$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MsgNb");
    private static final javax.xml.namespace.QName REF$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Ref");
    private static final javax.xml.namespace.QName LKDQTY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "LkdQty");
    
    
    /**
     * Gets the "PrcgPos" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice getPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice)get_store().find_element_user(PRCGPOS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrcgPos" element
     */
    public boolean isSetPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCGPOS$0) != 0;
        }
    }
    
    /**
     * Sets the "PrcgPos" element
     */
    public void setPrcgPos(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice prcgPos)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice)get_store().find_element_user(PRCGPOS$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice)get_store().add_element_user(PRCGPOS$0);
            }
            target.set(prcgPos);
        }
    }
    
    /**
     * Appends and returns a new empty "PrcgPos" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice addNewPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ProcessingPosition1Choice)get_store().add_element_user(PRCGPOS$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PrcgPos" element
     */
    public void unsetPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCGPOS$0, 0);
        }
    }
    
    /**
     * Gets the "MsgNb" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice getMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice)get_store().find_element_user(MSGNB$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgNb" element
     */
    public boolean isSetMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGNB$2) != 0;
        }
    }
    
    /**
     * Sets the "MsgNb" element
     */
    public void setMsgNb(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice msgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice)get_store().find_element_user(MSGNB$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice)get_store().add_element_user(MSGNB$2);
            }
            target.set(msgNb);
        }
    }
    
    /**
     * Appends and returns a new empty "MsgNb" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice addNewMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DocumentNumber1Choice)get_store().add_element_user(MSGNB$2);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgNb" element
     */
    public void unsetMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGNB$2, 0);
        }
    }
    
    /**
     * Gets the "Ref" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice getRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice)get_store().find_element_user(REF$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Ref" element
     */
    public void setRef(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice ref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice)get_store().find_element_user(REF$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice)get_store().add_element_user(REF$4);
            }
            target.set(ref);
        }
    }
    
    /**
     * Appends and returns a new empty "Ref" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice addNewRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice)get_store().add_element_user(REF$4);
            return target;
        }
    }
    
    /**
     * Gets the "LkdQty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice getLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice)get_store().find_element_user(LKDQTY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LkdQty" element
     */
    public boolean isSetLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LKDQTY$6) != 0;
        }
    }
    
    /**
     * Sets the "LkdQty" element
     */
    public void setLkdQty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice lkdQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice)get_store().find_element_user(LKDQTY$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice)get_store().add_element_user(LKDQTY$6);
            }
            target.set(lkdQty);
        }
    }
    
    /**
     * Appends and returns a new empty "LkdQty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice addNewLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PairedOrTurnedQuantity1Choice)get_store().add_element_user(LKDQTY$6);
            return target;
        }
    }
    
    /**
     * Unsets the "LkdQty" element
     */
    public void unsetLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LKDQTY$6, 0);
        }
    }
}
