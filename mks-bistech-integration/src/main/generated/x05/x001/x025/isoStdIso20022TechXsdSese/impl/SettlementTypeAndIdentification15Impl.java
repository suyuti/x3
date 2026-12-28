/*
 * XML Type:  SettlementTypeAndIdentification15
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SettlementTypeAndIdentification15(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class SettlementTypeAndIdentification15Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15
{
    private static final long serialVersionUID = 1L;
    
    public SettlementTypeAndIdentification15Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTOWNRTXID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "AcctOwnrTxId");
    private static final javax.xml.namespace.QName ACCTSVCRTXID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "AcctSvcrTxId");
    private static final javax.xml.namespace.QName MKTINFRSTRCTRTXID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "MktInfrstrctrTxId");
    private static final javax.xml.namespace.QName PRCRTXID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PrcrTxId");
    private static final javax.xml.namespace.QName SCTIESMVMNTTP$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SctiesMvmntTp");
    private static final javax.xml.namespace.QName PMT$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Pmt");
    private static final javax.xml.namespace.QName CMONID$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "CmonId");
    private static final javax.xml.namespace.QName POOLID$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PoolId");
    private static final javax.xml.namespace.QName CORPACTNEVTID$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "CorpActnEvtId");
    
    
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTOWNRTXID$0, 0);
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
    public void xsetAcctOwnrTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTOWNRTXID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ACCTOWNRTXID$0);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$2, 0);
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
    public void xsetAcctSvcrTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ACCTSVCRTXID$2);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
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
    public void xsetMktInfrstrctrTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(MKTINFRSTRCTRTXID$4);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCRTXID$6, 0);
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
    public void xsetPrcrTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text prcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCRTXID$6, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(PRCRTXID$6);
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
     * Gets the "SctiesMvmntTp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum getSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$8, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code xgetSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    public void setSctiesMvmntTp(x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESMVMNTTP$8);
            }
            target.setEnumValue(sctiesMvmntTp);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    public void xsetSctiesMvmntTp(x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$8, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().add_element_user(SCTIESMVMNTTP$8);
            }
            target.set(sctiesMvmntTp);
        }
    }
    
    /**
     * Gets the "Pmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum getPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$10, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code xgetPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().find_element_user(PMT$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Pmt" element
     */
    public void setPmt(x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMT$10);
            }
            target.setEnumValue(pmt);
        }
    }
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    public void xsetPmt(x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().find_element_user(PMT$10, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().add_element_user(PMT$10);
            }
            target.set(pmt);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CMONID$12, 0);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetCmonId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CMONID$12, 0);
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
            return get_store().count_elements(CMONID$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CMONID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CMONID$12);
            }
            target.setStringValue(cmonId);
        }
    }
    
    /**
     * Sets (as xml) the "CmonId" element
     */
    public void xsetCmonId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text cmonId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CMONID$12, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CMONID$12);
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
            get_store().remove_element(CMONID$12, 0);
        }
    }
    
    /**
     * Gets the "PoolId" element
     */
    public java.lang.String getPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POOLID$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PoolId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(POOLID$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "PoolId" element
     */
    public boolean isSetPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POOLID$14) != 0;
        }
    }
    
    /**
     * Sets the "PoolId" element
     */
    public void setPoolId(java.lang.String poolId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POOLID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POOLID$14);
            }
            target.setStringValue(poolId);
        }
    }
    
    /**
     * Sets (as xml) the "PoolId" element
     */
    public void xsetPoolId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text poolId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(POOLID$14, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(POOLID$14);
            }
            target.set(poolId);
        }
    }
    
    /**
     * Unsets the "PoolId" element
     */
    public void unsetPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POOLID$14, 0);
        }
    }
    
    /**
     * Gets the "CorpActnEvtId" element
     */
    public java.lang.String getCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNEVTID$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CorpActnEvtId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CORPACTNEVTID$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "CorpActnEvtId" element
     */
    public boolean isSetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPACTNEVTID$16) != 0;
        }
    }
    
    /**
     * Sets the "CorpActnEvtId" element
     */
    public void setCorpActnEvtId(java.lang.String corpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNEVTID$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORPACTNEVTID$16);
            }
            target.setStringValue(corpActnEvtId);
        }
    }
    
    /**
     * Sets (as xml) the "CorpActnEvtId" element
     */
    public void xsetCorpActnEvtId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text corpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CORPACTNEVTID$16, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CORPACTNEVTID$16);
            }
            target.set(corpActnEvtId);
        }
    }
    
    /**
     * Unsets the "CorpActnEvtId" element
     */
    public void unsetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPACTNEVTID$16, 0);
        }
    }
}
