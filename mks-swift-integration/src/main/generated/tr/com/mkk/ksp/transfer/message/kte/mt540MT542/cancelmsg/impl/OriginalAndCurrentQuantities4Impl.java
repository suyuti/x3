/*
 * XML Type:  OriginalAndCurrentQuantities4
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.OriginalAndCurrentQuantities4
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML OriginalAndCurrentQuantities4(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class OriginalAndCurrentQuantities4Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.OriginalAndCurrentQuantities4
{
    private static final long serialVersionUID = 1L;
    
    public OriginalAndCurrentQuantities4Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FACEAMT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "FaceAmt");
    private static final javax.xml.namespace.QName AMTSDVAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "AmtsdVal");
    
    
    /**
     * Gets the "FaceAmt" element
     */
    public java.math.BigDecimal getFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACEAMT$0, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount xgetFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount)get_store().find_element_user(FACEAMT$0, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACEAMT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FACEAMT$0);
            }
            target.setBigDecimalValue(faceAmt);
        }
    }
    
    /**
     * Sets (as xml) the "FaceAmt" element
     */
    public void xsetFaceAmt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount faceAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount)get_store().find_element_user(FACEAMT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount)get_store().add_element_user(FACEAMT$0);
            }
            target.set(faceAmt);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTSDVAL$2, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount xgetAmtsdVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount)get_store().find_element_user(AMTSDVAL$2, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTSDVAL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMTSDVAL$2);
            }
            target.setBigDecimalValue(amtsdVal);
        }
    }
    
    /**
     * Sets (as xml) the "AmtsdVal" element
     */
    public void xsetAmtsdVal(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount amtsdVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount)get_store().find_element_user(AMTSDVAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINImpliedCurrencyAndAmount)get_store().add_element_user(AMTSDVAL$2);
            }
            target.set(amtsdVal);
        }
    }
}
