/*
 * XML Type:  CorporateActionRate9
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionRate9(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionRate9Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionRate9Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PROPSDRATE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PropsdRate");
    private static final javax.xml.namespace.QName OVRSBCPTRATE$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OvrsbcptRate");
    private static final javax.xml.namespace.QName REQDTAXTNRATE$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ReqdTaxtnRate");
    
    
    /**
     * Gets the "PropsdRate" element
     */
    public java.math.BigDecimal getPropsdRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROPSDRATE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "PropsdRate" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetPropsdRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(PROPSDRATE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PropsdRate" element
     */
    public boolean isSetPropsdRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROPSDRATE$0) != 0;
        }
    }
    
    /**
     * Sets the "PropsdRate" element
     */
    public void setPropsdRate(java.math.BigDecimal propsdRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROPSDRATE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROPSDRATE$0);
            }
            target.setBigDecimalValue(propsdRate);
        }
    }
    
    /**
     * Sets (as xml) the "PropsdRate" element
     */
    public void xsetPropsdRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate propsdRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(PROPSDRATE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().add_element_user(PROPSDRATE$0);
            }
            target.set(propsdRate);
        }
    }
    
    /**
     * Unsets the "PropsdRate" element
     */
    public void unsetPropsdRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROPSDRATE$0, 0);
        }
    }
    
    /**
     * Gets the "OvrsbcptRate" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice getOvrsbcptRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice)get_store().find_element_user(OVRSBCPTRATE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OvrsbcptRate" element
     */
    public boolean isSetOvrsbcptRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVRSBCPTRATE$2) != 0;
        }
    }
    
    /**
     * Sets the "OvrsbcptRate" element
     */
    public void setOvrsbcptRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice ovrsbcptRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice)get_store().find_element_user(OVRSBCPTRATE$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice)get_store().add_element_user(OVRSBCPTRATE$2);
            }
            target.set(ovrsbcptRate);
        }
    }
    
    /**
     * Appends and returns a new empty "OvrsbcptRate" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice addNewOvrsbcptRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice)get_store().add_element_user(OVRSBCPTRATE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "OvrsbcptRate" element
     */
    public void unsetOvrsbcptRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVRSBCPTRATE$2, 0);
        }
    }
    
    /**
     * Gets the "ReqdTaxtnRate" element
     */
    public java.math.BigDecimal getReqdTaxtnRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQDTAXTNRATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReqdTaxtnRate" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetReqdTaxtnRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(REQDTAXTNRATE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReqdTaxtnRate" element
     */
    public boolean isSetReqdTaxtnRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REQDTAXTNRATE$4) != 0;
        }
    }
    
    /**
     * Sets the "ReqdTaxtnRate" element
     */
    public void setReqdTaxtnRate(java.math.BigDecimal reqdTaxtnRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQDTAXTNRATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REQDTAXTNRATE$4);
            }
            target.setBigDecimalValue(reqdTaxtnRate);
        }
    }
    
    /**
     * Sets (as xml) the "ReqdTaxtnRate" element
     */
    public void xsetReqdTaxtnRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate reqdTaxtnRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(REQDTAXTNRATE$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().add_element_user(REQDTAXTNRATE$4);
            }
            target.set(reqdTaxtnRate);
        }
    }
    
    /**
     * Unsets the "ReqdTaxtnRate" element
     */
    public void unsetReqdTaxtnRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REQDTAXTNRATE$4, 0);
        }
    }
}
