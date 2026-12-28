/*
 * XML Type:  BasicCollateralValuation1Details
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML BasicCollateralValuation1Details(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class BasicCollateralValuation1DetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BasicCollateralValuation1Details
{
    private static final long serialVersionUID = 1L;
    
    public BasicCollateralValuation1DetailsImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName VALTNHRCUT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "ValtnHrcut");
    private static final javax.xml.namespace.QName HRCUTSRC$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "HrcutSrc");
    
    
    /**
     * Gets the "ValtnHrcut" element
     */
    public java.math.BigDecimal getValtnHrcut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALTNHRCUT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "ValtnHrcut" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PercentageRate xgetValtnHrcut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PercentageRate target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PercentageRate)get_store().find_element_user(VALTNHRCUT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ValtnHrcut" element
     */
    public void setValtnHrcut(java.math.BigDecimal valtnHrcut)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALTNHRCUT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALTNHRCUT$0);
            }
            target.setBigDecimalValue(valtnHrcut);
        }
    }
    
    /**
     * Sets (as xml) the "ValtnHrcut" element
     */
    public void xsetValtnHrcut(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PercentageRate valtnHrcut)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PercentageRate target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PercentageRate)get_store().find_element_user(VALTNHRCUT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PercentageRate)get_store().add_element_user(VALTNHRCUT$0);
            }
            target.set(valtnHrcut);
        }
    }
    
    /**
     * Gets the "HrcutSrc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15 getHrcutSrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15)get_store().find_element_user(HRCUTSRC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "HrcutSrc" element
     */
    public boolean isSetHrcutSrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HRCUTSRC$2) != 0;
        }
    }
    
    /**
     * Sets the "HrcutSrc" element
     */
    public void setHrcutSrc(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15 hrcutSrc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15)get_store().find_element_user(HRCUTSRC$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15)get_store().add_element_user(HRCUTSRC$2);
            }
            target.set(hrcutSrc);
        }
    }
    
    /**
     * Appends and returns a new empty "HrcutSrc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15 addNewHrcutSrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification15)get_store().add_element_user(HRCUTSRC$2);
            return target;
        }
    }
    
    /**
     * Unsets the "HrcutSrc" element
     */
    public void unsetHrcutSrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HRCUTSRC$2, 0);
        }
    }
}
