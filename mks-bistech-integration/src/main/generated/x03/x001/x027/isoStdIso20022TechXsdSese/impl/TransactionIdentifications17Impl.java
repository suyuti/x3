/*
 * XML Type:  TransactionIdentifications17
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML TransactionIdentifications17(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class TransactionIdentifications17Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17
{
    private static final long serialVersionUID = 1L;
    
    public TransactionIdentifications17Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTSVCRTXID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "AcctSvcrTxId");
    private static final javax.xml.namespace.QName MKTINFRSTRCTRTXID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "MktInfrstrctrTxId");
    private static final javax.xml.namespace.QName PRCRTXID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "PrcrTxId");
    private static final javax.xml.namespace.QName ACCTOWNRTXID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "AcctOwnrTxId");
    
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    public java.lang.String getAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctSvcrTxId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text xgetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctSvcrTxId" element
     */
    public boolean isSetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSVCRTXID$0) != 0;
        }
    }
    
    /**
     * Sets the "AcctSvcrTxId" element
     */
    public void setAcctSvcrTxId(java.lang.String acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTSVCRTXID$0);
            }
            target.setStringValue(acctSvcrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "AcctSvcrTxId" element
     */
    public void xsetAcctSvcrTxId(x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ACCTSVCRTXID$0);
            }
            target.set(acctSvcrTxId);
        }
    }
    
    /**
     * Unsets the "AcctSvcrTxId" element
     */
    public void unsetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSVCRTXID$0, 0);
        }
    }
    
    /**
     * Gets the "MktInfrstrctrTxId" element
     */
    public java.lang.String getMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTINFRSTRCTRTXID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MktInfrstrctrTxId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text xgetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "MktInfrstrctrTxId" element
     */
    public boolean isSetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTINFRSTRCTRTXID$2) != 0;
        }
    }
    
    /**
     * Sets the "MktInfrstrctrTxId" element
     */
    public void setMktInfrstrctrTxId(java.lang.String mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTINFRSTRCTRTXID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKTINFRSTRCTRTXID$2);
            }
            target.setStringValue(mktInfrstrctrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "MktInfrstrctrTxId" element
     */
    public void xsetMktInfrstrctrTxId(x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$2, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(MKTINFRSTRCTRTXID$2);
            }
            target.set(mktInfrstrctrTxId);
        }
    }
    
    /**
     * Unsets the "MktInfrstrctrTxId" element
     */
    public void unsetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTINFRSTRCTRTXID$2, 0);
        }
    }
    
    /**
     * Gets the "PrcrTxId" element
     */
    public java.lang.String getPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCRTXID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrcrTxId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text xgetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCRTXID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrcrTxId" element
     */
    public boolean isSetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCRTXID$4) != 0;
        }
    }
    
    /**
     * Sets the "PrcrTxId" element
     */
    public void setPrcrTxId(java.lang.String prcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCRTXID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRCRTXID$4);
            }
            target.setStringValue(prcrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "PrcrTxId" element
     */
    public void xsetPrcrTxId(x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text prcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCRTXID$4, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(PRCRTXID$4);
            }
            target.set(prcrTxId);
        }
    }
    
    /**
     * Unsets the "PrcrTxId" element
     */
    public void unsetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCRTXID$4, 0);
        }
    }
    
    /**
     * Gets the "AcctOwnrTxId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice getAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice)get_store().find_element_user(ACCTOWNRTXID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AcctOwnrTxId" element
     */
    public void setAcctOwnrTxId(x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice)get_store().find_element_user(ACCTOWNRTXID$6, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice)get_store().add_element_user(ACCTOWNRTXID$6);
            }
            target.set(acctOwnrTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnrTxId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice addNewAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.References22Choice)get_store().add_element_user(ACCTOWNRTXID$6);
            return target;
        }
    }
}
