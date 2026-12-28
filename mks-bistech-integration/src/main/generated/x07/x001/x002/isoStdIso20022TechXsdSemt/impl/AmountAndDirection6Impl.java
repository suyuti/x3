/*
 * XML Type:  AmountAndDirection6
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML AmountAndDirection6(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class AmountAndDirection6Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6
{
    private static final long serialVersionUID = 1L;
    
    public AmountAndDirection6Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Amt");
    private static final javax.xml.namespace.QName SGN$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Sgn");
    
    
    /**
     * Gets the "Amt" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Amt" element
     */
    public void setAmt(x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(AMT$0);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount)get_store().add_element_user(AMT$0);
            return target;
        }
    }
    
    /**
     * Gets the "Sgn" element
     */
    public boolean getSgn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SGN$2, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Sgn" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PlusOrMinusIndicator xgetSgn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PlusOrMinusIndicator target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PlusOrMinusIndicator)get_store().find_element_user(SGN$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Sgn" element
     */
    public void setSgn(boolean sgn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SGN$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SGN$2);
            }
            target.setBooleanValue(sgn);
        }
    }
    
    /**
     * Sets (as xml) the "Sgn" element
     */
    public void xsetSgn(x07.x001.x002.isoStdIso20022TechXsdSemt.PlusOrMinusIndicator sgn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PlusOrMinusIndicator target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PlusOrMinusIndicator)get_store().find_element_user(SGN$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PlusOrMinusIndicator)get_store().add_element_user(SGN$2);
            }
            target.set(sgn);
        }
    }
}
