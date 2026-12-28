/*
 * XML Type:  SettlementStandingInstructionDatabase1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML SettlementStandingInstructionDatabase1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class SettlementStandingInstructionDatabase1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice
{
    private static final long serialVersionUID = 1L;
    
    public SettlementStandingInstructionDatabase1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Cd");
    private static final javax.xml.namespace.QName PRTRY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Prtry");
    
    
    /**
     * Gets the "Cd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code.Enum getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Cd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code xgetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code)get_store().find_element_user(CD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Cd" element
     */
    public boolean isSetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CD$0) != 0;
        }
    }
    
    /**
     * Sets the "Cd" element
     */
    public void setCd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code.Enum cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CD$0);
            }
            target.setEnumValue(cd);
        }
    }
    
    /**
     * Sets (as xml) the "Cd" element
     */
    public void xsetCd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Code)get_store().add_element_user(CD$0);
            }
            target.set(cd);
        }
    }
    
    /**
     * Unsets the "Cd" element
     */
    public void unsetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CD$0, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().find_element_user(PRTRY$2, 0);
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
    public void setPrtry(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().add_element_user(PRTRY$2);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().add_element_user(PRTRY$2);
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
