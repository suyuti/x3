/*
 * XML Type:  Linkages24
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML Linkages24(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class Linkages24Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24
{
    private static final long serialVersionUID = 1L;
    
    public Linkages24Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRCGPOS$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "PrcgPos");
    private static final javax.xml.namespace.QName MSGNB$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "MsgNb");
    private static final javax.xml.namespace.QName REF$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Ref");
    private static final javax.xml.namespace.QName LKDQTY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "LkdQty");
    private static final javax.xml.namespace.QName REFOWNR$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "RefOwnr");
    
    
    /**
     * Gets the "PrcgPos" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice getPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice)get_store().find_element_user(PRCGPOS$0, 0);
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
    public void setPrcgPos(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice prcgPos)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice)get_store().find_element_user(PRCGPOS$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice)get_store().add_element_user(PRCGPOS$0);
            }
            target.set(prcgPos);
        }
    }
    
    /**
     * Appends and returns a new empty "PrcgPos" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice addNewPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice)get_store().add_element_user(PRCGPOS$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice getMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice)get_store().find_element_user(MSGNB$2, 0);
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
    public void setMsgNb(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice msgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice)get_store().find_element_user(MSGNB$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice)get_store().add_element_user(MSGNB$2);
            }
            target.set(msgNb);
        }
    }
    
    /**
     * Appends and returns a new empty "MsgNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice addNewMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice)get_store().add_element_user(MSGNB$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice getRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice)get_store().find_element_user(REF$4, 0);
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
    public void setRef(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice ref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice)get_store().find_element_user(REF$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice)get_store().add_element_user(REF$4);
            }
            target.set(ref);
        }
    }
    
    /**
     * Appends and returns a new empty "Ref" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice addNewRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice)get_store().add_element_user(REF$4);
            return target;
        }
    }
    
    /**
     * Gets the "LkdQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice getLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice)get_store().find_element_user(LKDQTY$6, 0);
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
    public void setLkdQty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice lkdQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice)get_store().find_element_user(LKDQTY$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice)get_store().add_element_user(LKDQTY$6);
            }
            target.set(lkdQty);
        }
    }
    
    /**
     * Appends and returns a new empty "LkdQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice addNewLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice)get_store().add_element_user(LKDQTY$6);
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
    
    /**
     * Gets the "RefOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice getRefOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice)get_store().find_element_user(REFOWNR$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RefOwnr" element
     */
    public boolean isSetRefOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFOWNR$8) != 0;
        }
    }
    
    /**
     * Sets the "RefOwnr" element
     */
    public void setRefOwnr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice refOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice)get_store().find_element_user(REFOWNR$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice)get_store().add_element_user(REFOWNR$8);
            }
            target.set(refOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "RefOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice addNewRefOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice)get_store().add_element_user(REFOWNR$8);
            return target;
        }
    }
    
    /**
     * Unsets the "RefOwnr" element
     */
    public void unsetRefOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFOWNR$8, 0);
        }
    }
}
