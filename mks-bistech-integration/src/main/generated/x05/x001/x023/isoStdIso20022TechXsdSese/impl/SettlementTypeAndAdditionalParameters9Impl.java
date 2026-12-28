/*
 * XML Type:  SettlementTypeAndAdditionalParameters9
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SettlementTypeAndAdditionalParameters9(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class SettlementTypeAndAdditionalParameters9Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9
{
    private static final long serialVersionUID = 1L;
    
    public SettlementTypeAndAdditionalParameters9Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESMVMNTTP$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SctiesMvmntTp");
    private static final javax.xml.namespace.QName PMT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Pmt");
    private static final javax.xml.namespace.QName CMONID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CmonId");
    private static final javax.xml.namespace.QName CORPACTNEVTID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CorpActnEvtId");
    private static final javax.xml.namespace.QName RCNCLTNIND$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "RcncltnInd");
    private static final javax.xml.namespace.QName CLNTCOLLINSTRID$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "ClntCollInstrId");
    private static final javax.xml.namespace.QName CLNTCOLLTXID$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "ClntCollTxId");
    private static final javax.xml.namespace.QName TRPTYAGTCOLLTXID$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TrptyAgtCollTxId");
    private static final javax.xml.namespace.QName TRPTYCOLLINSTRID$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TrptyCollInstrId");
    
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum getSctiesMvmntTp()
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
            return (x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code xgetSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    public void setSctiesMvmntTp(x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum sctiesMvmntTp)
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
    public void xsetSctiesMvmntTp(x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().add_element_user(SCTIESMVMNTTP$0);
            }
            target.set(sctiesMvmntTp);
        }
    }
    
    /**
     * Gets the "Pmt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum getPmt()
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
            return (x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code xgetPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().find_element_user(PMT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Pmt" element
     */
    public void setPmt(x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum pmt)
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
    public void xsetPmt(x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().find_element_user(PMT$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().add_element_user(PMT$2);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetCmonId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CMONID$4, 0);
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
    public void xsetCmonId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text cmonId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CMONID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CMONID$4);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CORPACTNEVTID$6, 0);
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
    public void xsetCorpActnEvtId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text corpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CORPACTNEVTID$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CORPACTNEVTID$6);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetRcncltnInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(RCNCLTNIND$8, 0);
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
    public void xsetRcncltnInd(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator rcncltnInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(RCNCLTNIND$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().add_element_user(RCNCLTNIND$8);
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
    
    /**
     * Gets the "ClntCollInstrId" element
     */
    public java.lang.String getClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClntCollInstrId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClntCollInstrId" element
     */
    public boolean isSetClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLNTCOLLINSTRID$10) != 0;
        }
    }
    
    /**
     * Sets the "ClntCollInstrId" element
     */
    public void setClntCollInstrId(java.lang.String clntCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLNTCOLLINSTRID$10);
            }
            target.setStringValue(clntCollInstrId);
        }
    }
    
    /**
     * Sets (as xml) the "ClntCollInstrId" element
     */
    public void xsetClntCollInstrId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text clntCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CLNTCOLLINSTRID$10);
            }
            target.set(clntCollInstrId);
        }
    }
    
    /**
     * Unsets the "ClntCollInstrId" element
     */
    public void unsetClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLNTCOLLINSTRID$10, 0);
        }
    }
    
    /**
     * Gets the "ClntCollTxId" element
     */
    public java.lang.String getClntCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTCOLLTXID$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClntCollTxId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetClntCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTCOLLTXID$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClntCollTxId" element
     */
    public boolean isSetClntCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLNTCOLLTXID$12) != 0;
        }
    }
    
    /**
     * Sets the "ClntCollTxId" element
     */
    public void setClntCollTxId(java.lang.String clntCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTCOLLTXID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLNTCOLLTXID$12);
            }
            target.setStringValue(clntCollTxId);
        }
    }
    
    /**
     * Sets (as xml) the "ClntCollTxId" element
     */
    public void xsetClntCollTxId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text clntCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTCOLLTXID$12, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CLNTCOLLTXID$12);
            }
            target.set(clntCollTxId);
        }
    }
    
    /**
     * Unsets the "ClntCollTxId" element
     */
    public void unsetClntCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLNTCOLLTXID$12, 0);
        }
    }
    
    /**
     * Gets the "TrptyAgtCollTxId" element
     */
    public java.lang.String getTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYAGTCOLLTXID$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrptyAgtCollTxId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYAGTCOLLTXID$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrptyAgtCollTxId" element
     */
    public boolean isSetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRPTYAGTCOLLTXID$14) != 0;
        }
    }
    
    /**
     * Sets the "TrptyAgtCollTxId" element
     */
    public void setTrptyAgtCollTxId(java.lang.String trptyAgtCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYAGTCOLLTXID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRPTYAGTCOLLTXID$14);
            }
            target.setStringValue(trptyAgtCollTxId);
        }
    }
    
    /**
     * Sets (as xml) the "TrptyAgtCollTxId" element
     */
    public void xsetTrptyAgtCollTxId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text trptyAgtCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYAGTCOLLTXID$14, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(TRPTYAGTCOLLTXID$14);
            }
            target.set(trptyAgtCollTxId);
        }
    }
    
    /**
     * Unsets the "TrptyAgtCollTxId" element
     */
    public void unsetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRPTYAGTCOLLTXID$14, 0);
        }
    }
    
    /**
     * Gets the "TrptyCollInstrId" element
     */
    public java.lang.String getTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYCOLLINSTRID$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrptyCollInstrId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYCOLLINSTRID$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrptyCollInstrId" element
     */
    public boolean isSetTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRPTYCOLLINSTRID$16) != 0;
        }
    }
    
    /**
     * Sets the "TrptyCollInstrId" element
     */
    public void setTrptyCollInstrId(java.lang.String trptyCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYCOLLINSTRID$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRPTYCOLLINSTRID$16);
            }
            target.setStringValue(trptyCollInstrId);
        }
    }
    
    /**
     * Sets (as xml) the "TrptyCollInstrId" element
     */
    public void xsetTrptyCollInstrId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text trptyCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYCOLLINSTRID$16, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(TRPTYCOLLINSTRID$16);
            }
            target.set(trptyCollInstrId);
        }
    }
    
    /**
     * Unsets the "TrptyCollInstrId" element
     */
    public void unsetTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRPTYCOLLINSTRID$16, 0);
        }
    }
}
