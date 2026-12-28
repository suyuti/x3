/*
 * XML Type:  TotalValueInPageAndStatement1
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TotalValueInPageAndStatement1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML TotalValueInPageAndStatement1(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class TotalValueInPageAndStatement1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TotalValueInPageAndStatement1
{
    private static final long serialVersionUID = 1L;
    
    public TotalValueInPageAndStatement1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TTLHLDGSVALOFPG$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "TtlHldgsValOfPg");
    private static final javax.xml.namespace.QName TTLHLDGSVALOFSTMT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "TtlHldgsValOfStmt");
    private static final javax.xml.namespace.QName TTLBOOKVALOFSTMT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "TtlBookValOfStmt");
    private static final javax.xml.namespace.QName TTLELGBLCOLLVAL$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "TtlElgblCollVal");
    
    
    /**
     * Gets the "TtlHldgsValOfPg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getTtlHldgsValOfPg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(TTLHLDGSVALOFPG$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TtlHldgsValOfPg" element
     */
    public boolean isSetTtlHldgsValOfPg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TTLHLDGSVALOFPG$0) != 0;
        }
    }
    
    /**
     * Sets the "TtlHldgsValOfPg" element
     */
    public void setTtlHldgsValOfPg(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 ttlHldgsValOfPg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(TTLHLDGSVALOFPG$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(TTLHLDGSVALOFPG$0);
            }
            target.set(ttlHldgsValOfPg);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlHldgsValOfPg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewTtlHldgsValOfPg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(TTLHLDGSVALOFPG$0);
            return target;
        }
    }
    
    /**
     * Unsets the "TtlHldgsValOfPg" element
     */
    public void unsetTtlHldgsValOfPg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TTLHLDGSVALOFPG$0, 0);
        }
    }
    
    /**
     * Gets the "TtlHldgsValOfStmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getTtlHldgsValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(TTLHLDGSVALOFSTMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TtlHldgsValOfStmt" element
     */
    public void setTtlHldgsValOfStmt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 ttlHldgsValOfStmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(TTLHLDGSVALOFSTMT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(TTLHLDGSVALOFSTMT$2);
            }
            target.set(ttlHldgsValOfStmt);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlHldgsValOfStmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewTtlHldgsValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(TTLHLDGSVALOFSTMT$2);
            return target;
        }
    }
    
    /**
     * Gets the "TtlBookValOfStmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getTtlBookValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(TTLBOOKVALOFSTMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TtlBookValOfStmt" element
     */
    public boolean isSetTtlBookValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TTLBOOKVALOFSTMT$4) != 0;
        }
    }
    
    /**
     * Sets the "TtlBookValOfStmt" element
     */
    public void setTtlBookValOfStmt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 ttlBookValOfStmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(TTLBOOKVALOFSTMT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(TTLBOOKVALOFSTMT$4);
            }
            target.set(ttlBookValOfStmt);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlBookValOfStmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewTtlBookValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(TTLBOOKVALOFSTMT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "TtlBookValOfStmt" element
     */
    public void unsetTtlBookValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TTLBOOKVALOFSTMT$4, 0);
        }
    }
    
    /**
     * Gets the "TtlElgblCollVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getTtlElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(TTLELGBLCOLLVAL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TtlElgblCollVal" element
     */
    public boolean isSetTtlElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TTLELGBLCOLLVAL$6) != 0;
        }
    }
    
    /**
     * Sets the "TtlElgblCollVal" element
     */
    public void setTtlElgblCollVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 ttlElgblCollVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().find_element_user(TTLELGBLCOLLVAL$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(TTLELGBLCOLLVAL$6);
            }
            target.set(ttlElgblCollVal);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlElgblCollVal" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewTtlElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6)get_store().add_element_user(TTLELGBLCOLLVAL$6);
            return target;
        }
    }
    
    /**
     * Unsets the "TtlElgblCollVal" element
     */
    public void unsetTtlElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TTLELGBLCOLLVAL$6, 0);
        }
    }
}
