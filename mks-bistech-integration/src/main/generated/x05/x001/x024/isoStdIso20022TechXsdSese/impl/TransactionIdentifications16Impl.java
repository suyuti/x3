/*
 * XML Type:  TransactionIdentifications16
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML TransactionIdentifications16(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class TransactionIdentifications16Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16
{
    private static final long serialVersionUID = 1L;
    
    public TransactionIdentifications16Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTOWNRTXID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "AcctOwnrTxId");
    private static final javax.xml.namespace.QName ACCTSVCRTXID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "AcctSvcrTxId");
    private static final javax.xml.namespace.QName MKTINFRSTRCTRTXID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "MktInfrstrctrTxId");
    private static final javax.xml.namespace.QName PRCRTXID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "PrcrTxId");
    private static final javax.xml.namespace.QName CMONID$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "CmonId");
    private static final javax.xml.namespace.QName NETGSVCPRVDRID$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "NetgSvcPrvdrId");
    
    
    /**
     * Gets the "AcctOwnrTxId" element
     */
    public java.lang.String getAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTOWNRTXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctOwnrTxId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTOWNRTXID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctOwnrTxId" element
     */
    public void setAcctOwnrTxId(java.lang.String acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTOWNRTXID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTOWNRTXID$0);
            }
            target.setStringValue(acctOwnrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "AcctOwnrTxId" element
     */
    public void xsetAcctOwnrTxId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTOWNRTXID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ACCTOWNRTXID$0);
            }
            target.set(acctOwnrTxId);
        }
    }
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    public java.lang.String getAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$2, 0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$2, 0);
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
            return get_store().count_elements(ACCTSVCRTXID$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTSVCRTXID$2);
            }
            target.setStringValue(acctSvcrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "AcctSvcrTxId" element
     */
    public void xsetAcctSvcrTxId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$2, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ACCTSVCRTXID$2);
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
            get_store().remove_element(ACCTSVCRTXID$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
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
            return get_store().count_elements(MKTINFRSTRCTRTXID$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKTINFRSTRCTRTXID$4);
            }
            target.setStringValue(mktInfrstrctrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "MktInfrstrctrTxId" element
     */
    public void xsetMktInfrstrctrTxId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(MKTINFRSTRCTRTXID$4);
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
            get_store().remove_element(MKTINFRSTRCTRTXID$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCRTXID$6, 0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCRTXID$6, 0);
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
            return get_store().count_elements(PRCRTXID$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCRTXID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRCRTXID$6);
            }
            target.setStringValue(prcrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "PrcrTxId" element
     */
    public void xsetPrcrTxId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text prcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCRTXID$6, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(PRCRTXID$6);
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
            get_store().remove_element(PRCRTXID$6, 0);
        }
    }
    
    /**
     * Gets the "CmonId" element
     */
    public java.lang.String getCmonId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CMONID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CmonId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetCmonId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CMONID$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CmonId" element
     */
    public boolean isSetCmonId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CMONID$8) != 0;
        }
    }
    
    /**
     * Sets the "CmonId" element
     */
    public void setCmonId(java.lang.String cmonId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CMONID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CMONID$8);
            }
            target.setStringValue(cmonId);
        }
    }
    
    /**
     * Sets (as xml) the "CmonId" element
     */
    public void xsetCmonId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text cmonId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CMONID$8, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CMONID$8);
            }
            target.set(cmonId);
        }
    }
    
    /**
     * Unsets the "CmonId" element
     */
    public void unsetCmonId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CMONID$8, 0);
        }
    }
    
    /**
     * Gets the "NetgSvcPrvdrId" element
     */
    public java.lang.String getNetgSvcPrvdrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETGSVCPRVDRID$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NetgSvcPrvdrId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetNetgSvcPrvdrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(NETGSVCPRVDRID$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "NetgSvcPrvdrId" element
     */
    public boolean isSetNetgSvcPrvdrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NETGSVCPRVDRID$10) != 0;
        }
    }
    
    /**
     * Sets the "NetgSvcPrvdrId" element
     */
    public void setNetgSvcPrvdrId(java.lang.String netgSvcPrvdrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETGSVCPRVDRID$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NETGSVCPRVDRID$10);
            }
            target.setStringValue(netgSvcPrvdrId);
        }
    }
    
    /**
     * Sets (as xml) the "NetgSvcPrvdrId" element
     */
    public void xsetNetgSvcPrvdrId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text netgSvcPrvdrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(NETGSVCPRVDRID$10, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(NETGSVCPRVDRID$10);
            }
            target.set(netgSvcPrvdrId);
        }
    }
    
    /**
     * Unsets the "NetgSvcPrvdrId" element
     */
    public void unsetNetgSvcPrvdrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NETGSVCPRVDRID$10, 0);
        }
    }
}
