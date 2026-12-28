/*
 * XML Type:  ModificationCancellationAllowed2Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ModificationCancellationAllowed2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML ModificationCancellationAllowed2Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class ModificationCancellationAllowed2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ModificationCancellationAllowed2Choice
{
    private static final long serialVersionUID = 1L;
    
    public ModificationCancellationAllowed2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName IND$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Ind");
    private static final javax.xml.namespace.QName PRTRY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Prtry");
    
    
    /**
     * Gets the "Ind" element
     */
    public boolean getInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IND$0, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ind" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator xgetInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(IND$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Ind" element
     */
    public boolean isSetInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IND$0) != 0;
        }
    }
    
    /**
     * Sets the "Ind" element
     */
    public void setInd(boolean ind)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IND$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IND$0);
            }
            target.setBooleanValue(ind);
        }
    }
    
    /**
     * Sets (as xml) the "Ind" element
     */
    public void xsetInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator ind)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(IND$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().add_element_user(IND$0);
            }
            target.set(ind);
        }
    }
    
    /**
     * Unsets the "Ind" element
     */
    public void unsetInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IND$0, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Prtry" element
     */
    public boolean isSetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRY$2) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25)get_store().add_element_user(PRTRY$2);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25)get_store().add_element_user(PRTRY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Prtry" element
     */
    public void unsetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRY$2, 0);
        }
    }
}
