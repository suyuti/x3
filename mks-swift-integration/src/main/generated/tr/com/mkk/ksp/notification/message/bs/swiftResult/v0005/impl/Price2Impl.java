/*
 * XML Type:  Price2
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML Price2(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class Price2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2
{
    private static final long serialVersionUID = 1L;
    
    public Price2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Tp");
    private static final javax.xml.namespace.QName VAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Val");
    
    
    /**
     * Gets the "Tp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Tp" element
     */
    public void setTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice)get_store().add_element_user(TP$0);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice)get_store().add_element_user(TP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Val" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice getVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice)get_store().find_element_user(VAL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Val" element
     */
    public void setVal(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice val)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice)get_store().find_element_user(VAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice)get_store().add_element_user(VAL$2);
            }
            target.set(val);
        }
    }
    
    /**
     * Appends and returns a new empty "Val" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice addNewVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice)get_store().add_element_user(VAL$2);
            return target;
        }
    }
}
