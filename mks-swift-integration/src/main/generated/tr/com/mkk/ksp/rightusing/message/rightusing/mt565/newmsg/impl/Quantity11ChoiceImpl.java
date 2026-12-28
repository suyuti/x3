/*
 * XML Type:  Quantity11Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML Quantity11Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class Quantity11ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice
{
    private static final long serialVersionUID = 1L;
    
    public Quantity11ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Cd");
    private static final javax.xml.namespace.QName ORGNLANDCURFACEAMT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OrgnlAndCurFaceAmt");
    private static final javax.xml.namespace.QName QTY$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Qty");
    
    
    /**
     * Gets the "Cd" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code.Enum getCd()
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
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Cd" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code xgetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code)get_store().find_element_user(CD$0, 0);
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
    public void setCd(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code.Enum cd)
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
    public void xsetCd(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity1Code)get_store().add_element_user(CD$0);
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
     * Gets the "OrgnlAndCurFaceAmt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4 getOrgnlAndCurFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4)get_store().find_element_user(ORGNLANDCURFACEAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OrgnlAndCurFaceAmt" element
     */
    public boolean isSetOrgnlAndCurFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGNLANDCURFACEAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "OrgnlAndCurFaceAmt" element
     */
    public void setOrgnlAndCurFaceAmt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4 orgnlAndCurFaceAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4)get_store().find_element_user(ORGNLANDCURFACEAMT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4)get_store().add_element_user(ORGNLANDCURFACEAMT$2);
            }
            target.set(orgnlAndCurFaceAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlAndCurFaceAmt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4 addNewOrgnlAndCurFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities4)get_store().add_element_user(ORGNLANDCURFACEAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "OrgnlAndCurFaceAmt" element
     */
    public void unsetOrgnlAndCurFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGNLANDCURFACEAMT$2, 0);
        }
    }
    
    /**
     * Gets the "Qty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(QTY$4, 0);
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
            return get_store().count_elements(QTY$4) != 0;
        }
    }
    
    /**
     * Sets the "Qty" element
     */
    public void setQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(QTY$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(QTY$4);
            }
            target.set(qty);
        }
    }
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(QTY$4);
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
            get_store().remove_element(QTY$4, 0);
        }
    }
}
