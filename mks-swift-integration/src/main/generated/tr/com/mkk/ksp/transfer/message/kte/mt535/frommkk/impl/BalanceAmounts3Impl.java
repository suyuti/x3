/*
 * XML Type:  BalanceAmounts3
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML BalanceAmounts3(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class BalanceAmounts3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3
{
    private static final long serialVersionUID = 1L;
    
    public BalanceAmounts3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HLDGVAL$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "HldgVal");
    private static final javax.xml.namespace.QName PRVSHLDGVAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "PrvsHldgVal");
    private static final javax.xml.namespace.QName BOOKVAL$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "BookVal");
    private static final javax.xml.namespace.QName ELGBLCOLLVAL$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "ElgblCollVal");
    private static final javax.xml.namespace.QName ACRDINTRSTAMT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AcrdIntrstAmt");
    
    
    /**
     * Gets the "HldgVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getHldgVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(HLDGVAL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "HldgVal" element
     */
    public boolean isSetHldgVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HLDGVAL$0) != 0;
        }
    }
    
    /**
     * Sets the "HldgVal" element
     */
    public void setHldgVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 hldgVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(HLDGVAL$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(HLDGVAL$0);
            }
            target.set(hldgVal);
        }
    }
    
    /**
     * Appends and returns a new empty "HldgVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewHldgVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(HLDGVAL$0);
            return target;
        }
    }
    
    /**
     * Unsets the "HldgVal" element
     */
    public void unsetHldgVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HLDGVAL$0, 0);
        }
    }
    
    /**
     * Gets the "PrvsHldgVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getPrvsHldgVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(PRVSHLDGVAL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrvsHldgVal" element
     */
    public boolean isSetPrvsHldgVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRVSHLDGVAL$2) != 0;
        }
    }
    
    /**
     * Sets the "PrvsHldgVal" element
     */
    public void setPrvsHldgVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 prvsHldgVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(PRVSHLDGVAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(PRVSHLDGVAL$2);
            }
            target.set(prvsHldgVal);
        }
    }
    
    /**
     * Appends and returns a new empty "PrvsHldgVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewPrvsHldgVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(PRVSHLDGVAL$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PrvsHldgVal" element
     */
    public void unsetPrvsHldgVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRVSHLDGVAL$2, 0);
        }
    }
    
    /**
     * Gets the "BookVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getBookVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(BOOKVAL$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BookVal" element
     */
    public boolean isSetBookVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BOOKVAL$4) != 0;
        }
    }
    
    /**
     * Sets the "BookVal" element
     */
    public void setBookVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 bookVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(BOOKVAL$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(BOOKVAL$4);
            }
            target.set(bookVal);
        }
    }
    
    /**
     * Appends and returns a new empty "BookVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewBookVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(BOOKVAL$4);
            return target;
        }
    }
    
    /**
     * Unsets the "BookVal" element
     */
    public void unsetBookVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BOOKVAL$4, 0);
        }
    }
    
    /**
     * Gets the "ElgblCollVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(ELGBLCOLLVAL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ElgblCollVal" element
     */
    public boolean isSetElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ELGBLCOLLVAL$6) != 0;
        }
    }
    
    /**
     * Sets the "ElgblCollVal" element
     */
    public void setElgblCollVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 elgblCollVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(ELGBLCOLLVAL$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(ELGBLCOLLVAL$6);
            }
            target.set(elgblCollVal);
        }
    }
    
    /**
     * Appends and returns a new empty "ElgblCollVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(ELGBLCOLLVAL$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ElgblCollVal" element
     */
    public void unsetElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ELGBLCOLLVAL$6, 0);
        }
    }
    
    /**
     * Gets the "AcrdIntrstAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(ACRDINTRSTAMT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcrdIntrstAmt" element
     */
    public boolean isSetAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACRDINTRSTAMT$8) != 0;
        }
    }
    
    /**
     * Sets the "AcrdIntrstAmt" element
     */
    public void setAcrdIntrstAmt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 acrdIntrstAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(ACRDINTRSTAMT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(ACRDINTRSTAMT$8);
            }
            target.set(acrdIntrstAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "AcrdIntrstAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(ACRDINTRSTAMT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "AcrdIntrstAmt" element
     */
    public void unsetAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACRDINTRSTAMT$8, 0);
        }
    }
}
