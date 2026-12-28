/*
 * XML Type:  ProprietaryQuantity5
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML ProprietaryQuantity5(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class ProprietaryQuantity5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5
{
    private static final long serialVersionUID = 1L;
    
    public ProprietaryQuantity5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SHRTLNGPOS$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ShrtLngPos");
    private static final javax.xml.namespace.QName QTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Qty");
    private static final javax.xml.namespace.QName QTYTP$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "QtyTp");
    private static final javax.xml.namespace.QName ISSR$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Issr");
    private static final javax.xml.namespace.QName SCHMENM$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "SchmeNm");
    
    
    /**
     * Gets the "ShrtLngPos" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code.Enum getShrtLngPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTLNGPOS$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ShrtLngPos" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code xgetShrtLngPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code)get_store().find_element_user(SHRTLNGPOS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ShrtLngPos" element
     */
    public boolean isSetShrtLngPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHRTLNGPOS$0) != 0;
        }
    }
    
    /**
     * Sets the "ShrtLngPos" element
     */
    public void setShrtLngPos(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code.Enum shrtLngPos)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTLNGPOS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHRTLNGPOS$0);
            }
            target.setEnumValue(shrtLngPos);
        }
    }
    
    /**
     * Sets (as xml) the "ShrtLngPos" element
     */
    public void xsetShrtLngPos(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code shrtLngPos)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code)get_store().find_element_user(SHRTLNGPOS$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code)get_store().add_element_user(SHRTLNGPOS$0);
            }
            target.set(shrtLngPos);
        }
    }
    
    /**
     * Unsets the "ShrtLngPos" element
     */
    public void unsetShrtLngPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHRTLNGPOS$0, 0);
        }
    }
    
    /**
     * Gets the "Qty" element
     */
    public java.math.BigDecimal getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Qty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINDecimalNumber xgetQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINDecimalNumber target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINDecimalNumber)get_store().find_element_user(QTY$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Qty" element
     */
    public void setQty(java.math.BigDecimal qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QTY$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(QTY$2);
            }
            target.setBigDecimalValue(qty);
        }
    }
    
    /**
     * Sets (as xml) the "Qty" element
     */
    public void xsetQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINDecimalNumber qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINDecimalNumber target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINDecimalNumber)get_store().find_element_user(QTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINDecimalNumber)get_store().add_element_user(QTY$2);
            }
            target.set(qty);
        }
    }
    
    /**
     * Gets the "QtyTp" element
     */
    public java.lang.String getQtyTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QTYTP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "QtyTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact4AlphaNumericText xgetQtyTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact4AlphaNumericText)get_store().find_element_user(QTYTP$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "QtyTp" element
     */
    public void setQtyTp(java.lang.String qtyTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QTYTP$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(QTYTP$4);
            }
            target.setStringValue(qtyTp);
        }
    }
    
    /**
     * Sets (as xml) the "QtyTp" element
     */
    public void xsetQtyTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact4AlphaNumericText qtyTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact4AlphaNumericText)get_store().find_element_user(QTYTP$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact4AlphaNumericText)get_store().add_element_user(QTYTP$4);
            }
            target.set(qtyTp);
        }
    }
    
    /**
     * Gets the "Issr" element
     */
    public java.lang.String getIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Issr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText xgetIssr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText)get_store().find_element_user(ISSR$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Issr" element
     */
    public void setIssr(java.lang.String issr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSR$6);
            }
            target.setStringValue(issr);
        }
    }
    
    /**
     * Sets (as xml) the "Issr" element
     */
    public void xsetIssr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText issr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText)get_store().find_element_user(ISSR$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText)get_store().add_element_user(ISSR$6);
            }
            target.set(issr);
        }
    }
    
    /**
     * Gets the "SchmeNm" element
     */
    public java.lang.String getSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHMENM$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SchmeNm" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText xgetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText)get_store().find_element_user(SCHMENM$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "SchmeNm" element
     */
    public boolean isSetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCHMENM$8) != 0;
        }
    }
    
    /**
     * Sets the "SchmeNm" element
     */
    public void setSchmeNm(java.lang.String schmeNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHMENM$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCHMENM$8);
            }
            target.setStringValue(schmeNm);
        }
    }
    
    /**
     * Sets (as xml) the "SchmeNm" element
     */
    public void xsetSchmeNm(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText schmeNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText)get_store().find_element_user(SCHMENM$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText)get_store().add_element_user(SCHMENM$8);
            }
            target.set(schmeNm);
        }
    }
    
    /**
     * Unsets the "SchmeNm" element
     */
    public void unsetSchmeNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCHMENM$8, 0);
        }
    }
}
