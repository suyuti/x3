/*
 * XML Type:  Quantity9Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML Quantity9Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class Quantity9ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice
{
    private static final long serialVersionUID = 1L;
    
    public Quantity9ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ORGNLANDCURFACEAMT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OrgnlAndCurFaceAmt");
    private static final javax.xml.namespace.QName SGNDQTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "SgndQty");
    
    
    /**
     * Gets the "OrgnlAndCurFaceAmt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3 getOrgnlAndCurFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3)get_store().find_element_user(ORGNLANDCURFACEAMT$0, 0);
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
            return get_store().count_elements(ORGNLANDCURFACEAMT$0) != 0;
        }
    }
    
    /**
     * Sets the "OrgnlAndCurFaceAmt" element
     */
    public void setOrgnlAndCurFaceAmt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3 orgnlAndCurFaceAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3)get_store().find_element_user(ORGNLANDCURFACEAMT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3)get_store().add_element_user(ORGNLANDCURFACEAMT$0);
            }
            target.set(orgnlAndCurFaceAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlAndCurFaceAmt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3 addNewOrgnlAndCurFaceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OriginalAndCurrentQuantities3)get_store().add_element_user(ORGNLANDCURFACEAMT$0);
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
            get_store().remove_element(ORGNLANDCURFACEAMT$0, 0);
        }
    }
    
    /**
     * Gets the "SgndQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 getSgndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().find_element_user(SGNDQTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SgndQty" element
     */
    public boolean isSetSgndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SGNDQTY$2) != 0;
        }
    }
    
    /**
     * Sets the "SgndQty" element
     */
    public void setSgndQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 sgndQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().find_element_user(SGNDQTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().add_element_user(SGNDQTY$2);
            }
            target.set(sgndQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SgndQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 addNewSgndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().add_element_user(SGNDQTY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "SgndQty" element
     */
    public void unsetSgndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SGNDQTY$2, 0);
        }
    }
}
