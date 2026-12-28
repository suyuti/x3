/*
 * XML Type:  TotalValueInPageAndStatement1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML TotalValueInPageAndStatement1(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class TotalValueInPageAndStatement1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1
{
    private static final long serialVersionUID = 1L;
    
    public TotalValueInPageAndStatement1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TTLHLDGSVALOFPG$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "TtlHldgsValOfPg");
    private static final javax.xml.namespace.QName TTLHLDGSVALOFSTMT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "TtlHldgsValOfStmt");
    private static final javax.xml.namespace.QName TTLBOOKVALOFSTMT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "TtlBookValOfStmt");
    private static final javax.xml.namespace.QName TTLELGBLCOLLVAL$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "TtlElgblCollVal");
    
    
    /**
     * Gets the "TtlHldgsValOfPg" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getTtlHldgsValOfPg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().find_element_user(TTLHLDGSVALOFPG$0, 0);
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
    public void setTtlHldgsValOfPg(x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 ttlHldgsValOfPg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().find_element_user(TTLHLDGSVALOFPG$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().add_element_user(TTLHLDGSVALOFPG$0);
            }
            target.set(ttlHldgsValOfPg);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlHldgsValOfPg" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewTtlHldgsValOfPg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().add_element_user(TTLHLDGSVALOFPG$0);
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
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getTtlHldgsValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().find_element_user(TTLHLDGSVALOFSTMT$2, 0);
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
    public void setTtlHldgsValOfStmt(x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 ttlHldgsValOfStmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().find_element_user(TTLHLDGSVALOFSTMT$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().add_element_user(TTLHLDGSVALOFSTMT$2);
            }
            target.set(ttlHldgsValOfStmt);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlHldgsValOfStmt" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewTtlHldgsValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().add_element_user(TTLHLDGSVALOFSTMT$2);
            return target;
        }
    }
    
    /**
     * Gets the "TtlBookValOfStmt" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getTtlBookValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().find_element_user(TTLBOOKVALOFSTMT$4, 0);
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
    public void setTtlBookValOfStmt(x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 ttlBookValOfStmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().find_element_user(TTLBOOKVALOFSTMT$4, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().add_element_user(TTLBOOKVALOFSTMT$4);
            }
            target.set(ttlBookValOfStmt);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlBookValOfStmt" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewTtlBookValOfStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().add_element_user(TTLBOOKVALOFSTMT$4);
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
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getTtlElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().find_element_user(TTLELGBLCOLLVAL$6, 0);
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
    public void setTtlElgblCollVal(x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 ttlElgblCollVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().find_element_user(TTLELGBLCOLLVAL$6, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().add_element_user(TTLELGBLCOLLVAL$6);
            }
            target.set(ttlElgblCollVal);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlElgblCollVal" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewTtlElgblCollVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6)get_store().add_element_user(TTLELGBLCOLLVAL$6);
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
