/*
 * XML Type:  SettlementDate5Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementDate5Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML SettlementDate5Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class SettlementDate5ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementDate5Choice
{
    private static final long serialVersionUID = 1L;
    
    public SettlementDate5ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "Dt");
    private static final javax.xml.namespace.QName DTCD$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "DtCd");
    
    
    /**
     * Gets the "Dt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice getDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Dt" element
     */
    public boolean isSetDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DT$0) != 0;
        }
    }
    
    /**
     * Sets the "Dt" element
     */
    public void setDt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice dt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
            }
            target.set(dt);
        }
    }
    
    /**
     * Appends and returns a new empty "Dt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice addNewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Dt" element
     */
    public void unsetDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DT$0, 0);
        }
    }
    
    /**
     * Gets the "DtCd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 getDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25)get_store().find_element_user(DTCD$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DtCd" element
     */
    public boolean isSetDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTCD$2) != 0;
        }
    }
    
    /**
     * Sets the "DtCd" element
     */
    public void setDtCd(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 dtCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25)get_store().find_element_user(DTCD$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25)get_store().add_element_user(DTCD$2);
            }
            target.set(dtCd);
        }
    }
    
    /**
     * Appends and returns a new empty "DtCd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 addNewDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25)get_store().add_element_user(DTCD$2);
            return target;
        }
    }
    
    /**
     * Unsets the "DtCd" element
     */
    public void unsetDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTCD$2, 0);
        }
    }
}
