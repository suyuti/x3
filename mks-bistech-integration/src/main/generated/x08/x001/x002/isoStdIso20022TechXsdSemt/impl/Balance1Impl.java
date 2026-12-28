/*
 * XML Type:  Balance1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.Balance1
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML Balance1(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class Balance1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.Balance1
{
    private static final long serialVersionUID = 1L;
    
    public Balance1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SHRTLNGIND$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "ShrtLngInd");
    private static final javax.xml.namespace.QName QTY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Qty");
    
    
    /**
     * Gets the "ShrtLngInd" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code.Enum getShrtLngInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTLNGIND$0, 0);
            if (target == null)
            {
                return null;
            }
            return (x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ShrtLngInd" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code xgetShrtLngInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code)get_store().find_element_user(SHRTLNGIND$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ShrtLngInd" element
     */
    public void setShrtLngInd(x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code.Enum shrtLngInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTLNGIND$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHRTLNGIND$0);
            }
            target.setEnumValue(shrtLngInd);
        }
    }
    
    /**
     * Sets (as xml) the "ShrtLngInd" element
     */
    public void xsetShrtLngInd(x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code shrtLngInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code)get_store().find_element_user(SHRTLNGIND$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.ShortLong1Code)get_store().add_element_user(SHRTLNGIND$0);
            }
            target.set(shrtLngInd);
        }
    }
    
    /**
     * Gets the "Qty" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice)get_store().find_element_user(QTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Qty" element
     */
    public void setQty(x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice)get_store().find_element_user(QTY$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice)get_store().add_element_user(QTY$2);
            }
            target.set(qty);
        }
    }
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice addNewQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity4Choice)get_store().add_element_user(QTY$2);
            return target;
        }
    }
}
