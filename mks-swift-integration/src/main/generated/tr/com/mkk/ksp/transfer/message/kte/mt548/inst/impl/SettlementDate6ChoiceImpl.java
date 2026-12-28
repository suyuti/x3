/*
 * XML Type:  SettlementDate6Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML SettlementDate6Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class SettlementDate6ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice
{
    private static final long serialVersionUID = 1L;
    
    public SettlementDate6ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Dt");
    private static final javax.xml.namespace.QName DTCD$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "DtCd");
    
    
    /**
     * Gets the "Dt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice getDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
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
    public void setDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice dt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
            }
            target.set(dt);
        }
    }
    
    /**
     * Appends and returns a new empty "Dt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice addNewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice getDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice)get_store().find_element_user(DTCD$2, 0);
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
    public void setDtCd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice dtCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice)get_store().find_element_user(DTCD$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice)get_store().add_element_user(DTCD$2);
            }
            target.set(dtCd);
        }
    }
    
    /**
     * Appends and returns a new empty "DtCd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice addNewDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDateCode4Choice)get_store().add_element_user(DTCD$2);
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
