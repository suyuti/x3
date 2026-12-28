/*
 * XML Type:  SettlementTypeAndIdentification3
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification3
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SettlementTypeAndIdentification3(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public class SettlementTypeAndIdentification3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x04.x001.x020.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification3
{
    private static final long serialVersionUID = 1L;
    
    public SettlementTypeAndIdentification3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TXID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "TxId");
    private static final javax.xml.namespace.QName SCTIESMVMNTTP$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "SctiesMvmntTp");
    private static final javax.xml.namespace.QName PMT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "Pmt");
    
    
    /**
     * Gets the "TxId" element
     */
    public java.lang.String getTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TxId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text xgetTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TXID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TxId" element
     */
    public void setTxId(java.lang.String txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TXID$0);
            }
            target.setStringValue(txId);
        }
    }
    
    /**
     * Sets (as xml) the "TxId" element
     */
    public void xsetTxId(x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(TXID$0);
            }
            target.set(txId);
        }
    }
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum getSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$2, 0);
            if (target == null)
            {
                return null;
            }
            return (x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code xgetSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    public void setSctiesMvmntTp(x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESMVMNTTP$2);
            }
            target.setEnumValue(sctiesMvmntTp);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    public void xsetSctiesMvmntTp(x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$2, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().add_element_user(SCTIESMVMNTTP$2);
            }
            target.set(sctiesMvmntTp);
        }
    }
    
    /**
     * Gets the "Pmt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum getPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return (x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code xgetPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().find_element_user(PMT$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Pmt" element
     */
    public void setPmt(x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMT$4);
            }
            target.setEnumValue(pmt);
        }
    }
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    public void xsetPmt(x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().find_element_user(PMT$4, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().add_element_user(PMT$4);
            }
            target.set(pmt);
        }
    }
}
