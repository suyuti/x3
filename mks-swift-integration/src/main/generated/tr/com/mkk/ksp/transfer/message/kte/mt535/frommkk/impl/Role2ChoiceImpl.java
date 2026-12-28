/*
 * XML Type:  Role2Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML Role2Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class Role2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice
{
    private static final long serialVersionUID = 1L;
    
    public Role2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Cd");
    private static final javax.xml.namespace.QName PRTRY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Prtry");
    private static final javax.xml.namespace.QName TXT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Txt");
    
    
    /**
     * Gets the "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code.Enum getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code xgetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code)get_store().find_element_user(CD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Cd" element
     */
    public boolean isSetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CD$0) != 0;
        }
    }
    
    /**
     * Sets the "Cd" element
     */
    public void setCd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code.Enum cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CD$0);
            }
            target.setEnumValue(cd);
        }
    }
    
    /**
     * Sets (as xml) the "Cd" element
     */
    public void xsetCd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.InvestmentFundRole2Code)get_store().add_element_user(CD$0);
            }
            target.set(cd);
        }
    }
    
    /**
     * Unsets the "Cd" element
     */
    public void unsetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CD$0, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Prtry" element
     */
    public boolean isSetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRY$2) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20)get_store().add_element_user(PRTRY$2);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification20)get_store().add_element_user(PRTRY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Prtry" element
     */
    public void unsetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRY$2, 0);
        }
    }
    
    /**
     * Gets the "Txt" element
     */
    public java.lang.String getTxt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Txt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text xgetTxt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text)get_store().find_element_user(TXT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Txt" element
     */
    public boolean isSetTxt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TXT$4) != 0;
        }
    }
    
    /**
     * Sets the "Txt" element
     */
    public void setTxt(java.lang.String txt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TXT$4);
            }
            target.setStringValue(txt);
        }
    }
    
    /**
     * Sets (as xml) the "Txt" element
     */
    public void xsetTxt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text txt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text)get_store().find_element_user(TXT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max350Text)get_store().add_element_user(TXT$4);
            }
            target.set(txt);
        }
    }
    
    /**
     * Unsets the "Txt" element
     */
    public void unsetTxt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TXT$4, 0);
        }
    }
}
