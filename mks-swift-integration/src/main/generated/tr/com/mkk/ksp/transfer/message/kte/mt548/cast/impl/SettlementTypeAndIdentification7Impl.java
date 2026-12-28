/*
 * XML Type:  SettlementTypeAndIdentification7
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast.impl;
/**
 * An XML SettlementTypeAndIdentification7(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public class SettlementTypeAndIdentification7Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7
{
    private static final long serialVersionUID = 1L;
    
    public SettlementTypeAndIdentification7Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TXID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "TxId");
    private static final javax.xml.namespace.QName SCTIESMVMNTTP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "SctiesMvmntTp");
    private static final javax.xml.namespace.QName PMT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Pmt");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text xgetTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text)get_store().find_element_user(TXID$0, 0);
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
    public void xsetTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text)get_store().add_element_user(TXID$0);
            }
            target.set(txId);
        }
    }
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code.Enum getSctiesMvmntTp()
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
            return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code xgetSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    public void setSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code.Enum sctiesMvmntTp)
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
    public void xsetSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ReceiveDelivery1Code)get_store().add_element_user(SCTIESMVMNTTP$2);
            }
            target.set(sctiesMvmntTp);
        }
    }
    
    /**
     * Gets the "Pmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code.Enum getPmt()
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
            return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code xgetPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code)get_store().find_element_user(PMT$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Pmt" element
     */
    public void setPmt(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code.Enum pmt)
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
    public void xsetPmt(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code)get_store().find_element_user(PMT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeliveryReceiptType2Code)get_store().add_element_user(PMT$4);
            }
            target.set(pmt);
        }
    }
}
