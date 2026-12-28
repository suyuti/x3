/*
 * XML Type:  Quantity6Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Quantity6Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML Quantity6Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class Quantity6ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Quantity6Choice
{
    private static final long serialVersionUID = 1L;
    
    public Quantity6ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName QTY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Qty");
    private static final javax.xml.namespace.QName ORGNLANDCURFACE$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OrgnlAndCurFace");
    
    
    /**
     * Gets the "Qty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().find_element_user(QTY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Qty" element
     */
    public boolean isSetQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTY$0) != 0;
        }
    }
    
    /**
     * Sets the "Qty" element
     */
    public void setQty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().find_element_user(QTY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().add_element_user(QTY$0);
            }
            target.set(qty);
        }
    }
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice addNewQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice)get_store().add_element_user(QTY$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Qty" element
     */
    public void unsetQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTY$0, 0);
        }
    }
    
    /**
     * Gets the "OrgnlAndCurFace" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1 getOrgnlAndCurFace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1)get_store().find_element_user(ORGNLANDCURFACE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OrgnlAndCurFace" element
     */
    public boolean isSetOrgnlAndCurFace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGNLANDCURFACE$2) != 0;
        }
    }
    
    /**
     * Sets the "OrgnlAndCurFace" element
     */
    public void setOrgnlAndCurFace(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1 orgnlAndCurFace)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1)get_store().find_element_user(ORGNLANDCURFACE$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1)get_store().add_element_user(ORGNLANDCURFACE$2);
            }
            target.set(orgnlAndCurFace);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlAndCurFace" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1 addNewOrgnlAndCurFace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OriginalAndCurrentQuantities1)get_store().add_element_user(ORGNLANDCURFACE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "OrgnlAndCurFace" element
     */
    public void unsetOrgnlAndCurFace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGNLANDCURFACE$2, 0);
        }
    }
}
