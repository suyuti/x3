/*
 * XML Type:  CurrencyToBuyOrSell1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML CurrencyToBuyOrSell1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class CurrencyToBuyOrSell1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice
{
    private static final long serialVersionUID = 1L;
    
    public CurrencyToBuyOrSell1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CCYTOBUY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CcyToBuy");
    private static final javax.xml.namespace.QName CCYTOSELL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CcyToSell");
    
    
    /**
     * Gets the "CcyToBuy" element
     */
    public java.lang.String getCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOBUY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CcyToBuy" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode xgetCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().find_element_user(CCYTOBUY$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CcyToBuy" element
     */
    public boolean isSetCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCYTOBUY$0) != 0;
        }
    }
    
    /**
     * Sets the "CcyToBuy" element
     */
    public void setCcyToBuy(java.lang.String ccyToBuy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOBUY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCYTOBUY$0);
            }
            target.setStringValue(ccyToBuy);
        }
    }
    
    /**
     * Sets (as xml) the "CcyToBuy" element
     */
    public void xsetCcyToBuy(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode ccyToBuy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().find_element_user(CCYTOBUY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().add_element_user(CCYTOBUY$0);
            }
            target.set(ccyToBuy);
        }
    }
    
    /**
     * Unsets the "CcyToBuy" element
     */
    public void unsetCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCYTOBUY$0, 0);
        }
    }
    
    /**
     * Gets the "CcyToSell" element
     */
    public java.lang.String getCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOSELL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CcyToSell" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode xgetCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().find_element_user(CCYTOSELL$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CcyToSell" element
     */
    public boolean isSetCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCYTOSELL$2) != 0;
        }
    }
    
    /**
     * Sets the "CcyToSell" element
     */
    public void setCcyToSell(java.lang.String ccyToSell)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOSELL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCYTOSELL$2);
            }
            target.setStringValue(ccyToSell);
        }
    }
    
    /**
     * Sets (as xml) the "CcyToSell" element
     */
    public void xsetCcyToSell(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode ccyToSell)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().find_element_user(CCYTOSELL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveCurrencyCode)get_store().add_element_user(CCYTOSELL$2);
            }
            target.set(ccyToSell);
        }
    }
    
    /**
     * Unsets the "CcyToSell" element
     */
    public void unsetCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCYTOSELL$2, 0);
        }
    }
}
