/*
 * XML Type:  SettlementDate1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML SettlementDate1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class SettlementDate1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice
{
    private static final long serialVersionUID = 1L;
    
    public SettlementDate1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Dt");
    private static final javax.xml.namespace.QName DTCD$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DtCd");
    
    
    /**
     * Gets the "Dt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice getDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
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
    public void setDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice dt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
            }
            target.set(dt);
        }
    }
    
    /**
     * Appends and returns a new empty "Dt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice addNewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice getDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice)get_store().find_element_user(DTCD$2, 0);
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
    public void setDtCd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice dtCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice)get_store().find_element_user(DTCD$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice)get_store().add_element_user(DTCD$2);
            }
            target.set(dtCd);
        }
    }
    
    /**
     * Appends and returns a new empty "DtCd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice addNewDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDateCode1Choice)get_store().add_element_user(DTCD$2);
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
