/*
 * XML Type:  OriginalAndCurrentQuantities1
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.OriginalAndCurrentQuantities1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML OriginalAndCurrentQuantities1(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class OriginalAndCurrentQuantities1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.OriginalAndCurrentQuantities1
{
    private static final long serialVersionUID = 1L;
    
    public OriginalAndCurrentQuantities1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FACEAMT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "FaceAmt");
    private static final javax.xml.namespace.QName AMTSDVAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AmtsdVal");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount xgetFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount)get_store().find_element_user(FACEAMT$0, 0);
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
    public void xsetFaceAmt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount faceAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount)get_store().find_element_user(FACEAMT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount)get_store().add_element_user(FACEAMT$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount xgetAmtsdVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount)get_store().find_element_user(AMTSDVAL$2, 0);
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
    public void xsetAmtsdVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount amtsdVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount)get_store().find_element_user(AMTSDVAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ImpliedCurrencyAndAmount)get_store().add_element_user(AMTSDVAL$2);
            }
            target.set(amtsdVal);
        }
    }
}
