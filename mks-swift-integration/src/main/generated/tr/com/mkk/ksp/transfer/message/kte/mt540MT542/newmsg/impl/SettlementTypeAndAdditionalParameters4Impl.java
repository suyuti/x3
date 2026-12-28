/*
 * XML Type:  SettlementTypeAndAdditionalParameters4
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML SettlementTypeAndAdditionalParameters4(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class SettlementTypeAndAdditionalParameters4Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4
{
    private static final long serialVersionUID = 1L;
    
    public SettlementTypeAndAdditionalParameters4Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESMVMNTTP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SctiesMvmntTp");
    private static final javax.xml.namespace.QName PMT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Pmt");
    private static final javax.xml.namespace.QName CMONID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "CmonId");
    private static final javax.xml.namespace.QName CORPACTNEVTID$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "CorpActnEvtId");
    private static final javax.xml.namespace.QName RCNCLTNIND$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "RcncltnInd");
    
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code.Enum getSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code xgetSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    public void setSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code.Enum sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESMVMNTTP$0);
            }
            target.setEnumValue(sctiesMvmntTp);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    public void xsetSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ReceiveDelivery1Code)get_store().add_element_user(SCTIESMVMNTTP$0);
            }
            target.set(sctiesMvmntTp);
        }
    }
    
    /**
     * Gets the "Pmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code.Enum getPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code xgetPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code)get_store().find_element_user(PMT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Pmt" element
     */
    public void setPmt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code.Enum pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMT$2);
            }
            target.setEnumValue(pmt);
        }
    }
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    public void xsetPmt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code)get_store().find_element_user(PMT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReceiptType2Code)get_store().add_element_user(PMT$2);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CMONID$4, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text xgetCmonId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CMONID$4, 0);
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
            return get_store().count_elements(CMONID$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CMONID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CMONID$4);
            }
            target.setStringValue(cmonId);
        }
    }
    
    /**
     * Sets (as xml) the "CmonId" element
     */
    public void xsetCmonId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text cmonId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CMONID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(CMONID$4);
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
            get_store().remove_element(CMONID$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNEVTID$6, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text xgetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CORPACTNEVTID$6, 0);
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
            return get_store().count_elements(CORPACTNEVTID$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNEVTID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORPACTNEVTID$6);
            }
            target.setStringValue(corpActnEvtId);
        }
    }
    
    /**
     * Sets (as xml) the "CorpActnEvtId" element
     */
    public void xsetCorpActnEvtId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text corpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CORPACTNEVTID$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(CORPACTNEVTID$6);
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
            get_store().remove_element(CORPACTNEVTID$6, 0);
        }
    }
    
    /**
     * Gets the "RcncltnInd" element
     */
    public boolean getRcncltnInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCNCLTNIND$8, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "RcncltnInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator xgetRcncltnInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(RCNCLTNIND$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "RcncltnInd" element
     */
    public boolean isSetRcncltnInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RCNCLTNIND$8) != 0;
        }
    }
    
    /**
     * Sets the "RcncltnInd" element
     */
    public void setRcncltnInd(boolean rcncltnInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCNCLTNIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCNCLTNIND$8);
            }
            target.setBooleanValue(rcncltnInd);
        }
    }
    
    /**
     * Sets (as xml) the "RcncltnInd" element
     */
    public void xsetRcncltnInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator rcncltnInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(RCNCLTNIND$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().add_element_user(RCNCLTNIND$8);
            }
            target.set(rcncltnInd);
        }
    }
    
    /**
     * Unsets the "RcncltnInd" element
     */
    public void unsetRcncltnInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RCNCLTNIND$8, 0);
        }
    }
}
