/*
 * XML Type:  PriceFormat17Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML PriceFormat17Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class PriceFormat17ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice
{
    private static final long serialVersionUID = 1L;
    
    public PriceFormat17ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PCTGPRIC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PctgPric");
    private static final javax.xml.namespace.QName AMTPRIC$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AmtPric");
    
    
    /**
     * Gets the "PctgPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1 getPctgPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1)get_store().find_element_user(PCTGPRIC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PctgPric" element
     */
    public boolean isSetPctgPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PCTGPRIC$0) != 0;
        }
    }
    
    /**
     * Sets the "PctgPric" element
     */
    public void setPctgPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1 pctgPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1)get_store().find_element_user(PCTGPRIC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1)get_store().add_element_user(PCTGPRIC$0);
            }
            target.set(pctgPric);
        }
    }
    
    /**
     * Appends and returns a new empty "PctgPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1 addNewPctgPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1)get_store().add_element_user(PCTGPRIC$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PctgPric" element
     */
    public void unsetPctgPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PCTGPRIC$0, 0);
        }
    }
    
    /**
     * Gets the "AmtPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5 getAmtPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5)get_store().find_element_user(AMTPRIC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AmtPric" element
     */
    public boolean isSetAmtPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMTPRIC$2) != 0;
        }
    }
    
    /**
     * Sets the "AmtPric" element
     */
    public void setAmtPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5 amtPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5)get_store().find_element_user(AMTPRIC$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5)get_store().add_element_user(AMTPRIC$2);
            }
            target.set(amtPric);
        }
    }
    
    /**
     * Appends and returns a new empty "AmtPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5 addNewAmtPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5)get_store().add_element_user(AMTPRIC$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AmtPric" element
     */
    public void unsetAmtPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMTPRIC$2, 0);
        }
    }
}
