/*
 * XML Type:  FinancialInstrumentQuantity1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML FinancialInstrumentQuantity1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class FinancialInstrumentQuantity1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentQuantity1Choice
{
    private static final long serialVersionUID = 1L;
    
    public FinancialInstrumentQuantity1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UNIT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Unit");
    private static final javax.xml.namespace.QName FACEAMT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FaceAmt");
    private static final javax.xml.namespace.QName AMTSDVAL$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AmtsdVal");
    
    
    /**
     * Gets the "Unit" element
     */
    public java.math.BigDecimal getUnit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNIT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Unit" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DecimalNumber xgetUnit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DecimalNumber target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DecimalNumber)get_store().find_element_user(UNIT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Unit" element
     */
    public boolean isSetUnit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UNIT$0) != 0;
        }
    }
    
    /**
     * Sets the "Unit" element
     */
    public void setUnit(java.math.BigDecimal unit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNIT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UNIT$0);
            }
            target.setBigDecimalValue(unit);
        }
    }
    
    /**
     * Sets (as xml) the "Unit" element
     */
    public void xsetUnit(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DecimalNumber unit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DecimalNumber target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DecimalNumber)get_store().find_element_user(UNIT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DecimalNumber)get_store().add_element_user(UNIT$0);
            }
            target.set(unit);
        }
    }
    
    /**
     * Unsets the "Unit" element
     */
    public void unsetUnit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UNIT$0, 0);
        }
    }
    
    /**
     * Gets the "FaceAmt" element
     */
    public java.math.BigDecimal getFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACEAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "FaceAmt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount xgetFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount)get_store().find_element_user(FACEAMT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "FaceAmt" element
     */
    public boolean isSetFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FACEAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "FaceAmt" element
     */
    public void setFaceAmt(java.math.BigDecimal faceAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACEAMT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FACEAMT$2);
            }
            target.setBigDecimalValue(faceAmt);
        }
    }
    
    /**
     * Sets (as xml) the "FaceAmt" element
     */
    public void xsetFaceAmt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount faceAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount)get_store().find_element_user(FACEAMT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount)get_store().add_element_user(FACEAMT$2);
            }
            target.set(faceAmt);
        }
    }
    
    /**
     * Unsets the "FaceAmt" element
     */
    public void unsetFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FACEAMT$2, 0);
        }
    }
    
    /**
     * Gets the "AmtsdVal" element
     */
    public java.math.BigDecimal getAmtsdVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTSDVAL$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "AmtsdVal" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount xgetAmtsdVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount)get_store().find_element_user(AMTSDVAL$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "AmtsdVal" element
     */
    public boolean isSetAmtsdVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMTSDVAL$4) != 0;
        }
    }
    
    /**
     * Sets the "AmtsdVal" element
     */
    public void setAmtsdVal(java.math.BigDecimal amtsdVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTSDVAL$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMTSDVAL$4);
            }
            target.setBigDecimalValue(amtsdVal);
        }
    }
    
    /**
     * Sets (as xml) the "AmtsdVal" element
     */
    public void xsetAmtsdVal(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount amtsdVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount)get_store().find_element_user(AMTSDVAL$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ImpliedCurrencyAndAmount)get_store().add_element_user(AMTSDVAL$4);
            }
            target.set(amtsdVal);
        }
    }
    
    /**
     * Unsets the "AmtsdVal" element
     */
    public void unsetAmtsdVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMTSDVAL$4, 0);
        }
    }
}
