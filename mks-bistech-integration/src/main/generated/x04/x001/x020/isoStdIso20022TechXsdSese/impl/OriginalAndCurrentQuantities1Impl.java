/*
 * XML Type:  OriginalAndCurrentQuantities1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.OriginalAndCurrentQuantities1
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML OriginalAndCurrentQuantities1(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public class OriginalAndCurrentQuantities1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x04.x001.x020.isoStdIso20022TechXsdSese.OriginalAndCurrentQuantities1
{
    private static final long serialVersionUID = 1L;
    
    public OriginalAndCurrentQuantities1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FACEAMT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "FaceAmt");
    private static final javax.xml.namespace.QName AMTSDVAL$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "AmtsdVal");
    
    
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
    public x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount xgetFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount)get_store().find_element_user(FACEAMT$0, 0);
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
    public void xsetFaceAmt(x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount faceAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount)get_store().find_element_user(FACEAMT$0, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount)get_store().add_element_user(FACEAMT$0);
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
    public x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount xgetAmtsdVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount)get_store().find_element_user(AMTSDVAL$2, 0);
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
    public void xsetAmtsdVal(x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount amtsdVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount)get_store().find_element_user(AMTSDVAL$2, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.ImpliedCurrencyAndAmount)get_store().add_element_user(AMTSDVAL$2);
            }
            target.set(amtsdVal);
        }
    }
}
