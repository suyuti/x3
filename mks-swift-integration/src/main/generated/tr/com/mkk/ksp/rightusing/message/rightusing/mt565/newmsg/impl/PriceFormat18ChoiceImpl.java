/*
 * XML Type:  PriceFormat18Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML PriceFormat18Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class PriceFormat18ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice
{
    private static final long serialVersionUID = 1L;
    
    public PriceFormat18ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PCTGPRIC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PctgPric");
    private static final javax.xml.namespace.QName AMTPRIC$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AmtPric");
    private static final javax.xml.namespace.QName NOTSPCFDPRIC$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "NotSpcfdPric");
    private static final javax.xml.namespace.QName AMTPRICPERFININSTRMQTY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AmtPricPerFinInstrmQty");
    private static final javax.xml.namespace.QName AMTPRICPERAMT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AmtPricPerAmt");
    
    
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
    
    /**
     * Gets the "NotSpcfdPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code.Enum getNotSpcfdPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTSPCFDPRIC$4, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "NotSpcfdPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code xgetNotSpcfdPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code)get_store().find_element_user(NOTSPCFDPRIC$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "NotSpcfdPric" element
     */
    public boolean isSetNotSpcfdPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NOTSPCFDPRIC$4) != 0;
        }
    }
    
    /**
     * Sets the "NotSpcfdPric" element
     */
    public void setNotSpcfdPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code.Enum notSpcfdPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTSPCFDPRIC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NOTSPCFDPRIC$4);
            }
            target.setEnumValue(notSpcfdPric);
        }
    }
    
    /**
     * Sets (as xml) the "NotSpcfdPric" element
     */
    public void xsetNotSpcfdPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code notSpcfdPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code)get_store().find_element_user(NOTSPCFDPRIC$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code)get_store().add_element_user(NOTSPCFDPRIC$4);
            }
            target.set(notSpcfdPric);
        }
    }
    
    /**
     * Unsets the "NotSpcfdPric" element
     */
    public void unsetNotSpcfdPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NOTSPCFDPRIC$4, 0);
        }
    }
    
    /**
     * Gets the "AmtPricPerFinInstrmQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4 getAmtPricPerFinInstrmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4)get_store().find_element_user(AMTPRICPERFININSTRMQTY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AmtPricPerFinInstrmQty" element
     */
    public boolean isSetAmtPricPerFinInstrmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMTPRICPERFININSTRMQTY$6) != 0;
        }
    }
    
    /**
     * Sets the "AmtPricPerFinInstrmQty" element
     */
    public void setAmtPricPerFinInstrmQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4 amtPricPerFinInstrmQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4)get_store().find_element_user(AMTPRICPERFININSTRMQTY$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4)get_store().add_element_user(AMTPRICPERFININSTRMQTY$6);
            }
            target.set(amtPricPerFinInstrmQty);
        }
    }
    
    /**
     * Appends and returns a new empty "AmtPricPerFinInstrmQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4 addNewAmtPricPerFinInstrmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4)get_store().add_element_user(AMTPRICPERFININSTRMQTY$6);
            return target;
        }
    }
    
    /**
     * Unsets the "AmtPricPerFinInstrmQty" element
     */
    public void unsetAmtPricPerFinInstrmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMTPRICPERFININSTRMQTY$6, 0);
        }
    }
    
    /**
     * Gets the "AmtPricPerAmt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3 getAmtPricPerAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3)get_store().find_element_user(AMTPRICPERAMT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AmtPricPerAmt" element
     */
    public boolean isSetAmtPricPerAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMTPRICPERAMT$8) != 0;
        }
    }
    
    /**
     * Sets the "AmtPricPerAmt" element
     */
    public void setAmtPricPerAmt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3 amtPricPerAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3)get_store().find_element_user(AMTPRICPERAMT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3)get_store().add_element_user(AMTPRICPERAMT$8);
            }
            target.set(amtPricPerAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "AmtPricPerAmt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3 addNewAmtPricPerAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3)get_store().add_element_user(AMTPRICPERAMT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "AmtPricPerAmt" element
     */
    public void unsetAmtPricPerAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMTPRICPERAMT$8, 0);
        }
    }
}
