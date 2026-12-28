/*
 * XML Type:  AdditionalParameters13
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AdditionalParameters13
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML AdditionalParameters13(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class AdditionalParameters13Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AdditionalParameters13
{
    private static final long serialVersionUID = 1L;
    
    public AdditionalParameters13Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRECONF$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "PreConf");
    private static final javax.xml.namespace.QName PRTLSTTLM$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "PrtlSttlm");
    private static final javax.xml.namespace.QName PRVSPRTLCONFID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "PrvsPrtlConfId");
    private static final javax.xml.namespace.QName TRPTYAGTCOLLTXID$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "TrptyAgtCollTxId");
    private static final javax.xml.namespace.QName CLNTTRPTYCOLLTXID$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "ClntTrptyCollTxId");
    
    
    /**
     * Gets the "PreConf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code.Enum getPreConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRECONF$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PreConf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code xgetPreConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code)get_store().find_element_user(PRECONF$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PreConf" element
     */
    public boolean isSetPreConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRECONF$0) != 0;
        }
    }
    
    /**
     * Sets the "PreConf" element
     */
    public void setPreConf(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code.Enum preConf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRECONF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRECONF$0);
            }
            target.setEnumValue(preConf);
        }
    }
    
    /**
     * Sets (as xml) the "PreConf" element
     */
    public void xsetPreConf(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code preConf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code)get_store().find_element_user(PRECONF$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PreConfirmation1Code)get_store().add_element_user(PRECONF$0);
            }
            target.set(preConf);
        }
    }
    
    /**
     * Unsets the "PreConf" element
     */
    public void unsetPreConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRECONF$0, 0);
        }
    }
    
    /**
     * Gets the "PrtlSttlm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code.Enum getPrtlSttlm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLM$2, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrtlSttlm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code xgetPrtlSttlm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code)get_store().find_element_user(PRTLSTTLM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrtlSttlm" element
     */
    public boolean isSetPrtlSttlm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTLSTTLM$2) != 0;
        }
    }
    
    /**
     * Sets the "PrtlSttlm" element
     */
    public void setPrtlSttlm(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code.Enum prtlSttlm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRTLSTTLM$2);
            }
            target.setEnumValue(prtlSttlm);
        }
    }
    
    /**
     * Sets (as xml) the "PrtlSttlm" element
     */
    public void xsetPrtlSttlm(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code prtlSttlm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code)get_store().find_element_user(PRTLSTTLM$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartialSettlement2Code)get_store().add_element_user(PRTLSTTLM$2);
            }
            target.set(prtlSttlm);
        }
    }
    
    /**
     * Unsets the "PrtlSttlm" element
     */
    public void unsetPrtlSttlm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTLSTTLM$2, 0);
        }
    }
    
    /**
     * Gets the "PrvsPrtlConfId" element
     */
    public java.lang.String getPrvsPrtlConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVSPRTLCONFID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrvsPrtlConfId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetPrvsPrtlConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRVSPRTLCONFID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrvsPrtlConfId" element
     */
    public boolean isSetPrvsPrtlConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRVSPRTLCONFID$4) != 0;
        }
    }
    
    /**
     * Sets the "PrvsPrtlConfId" element
     */
    public void setPrvsPrtlConfId(java.lang.String prvsPrtlConfId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVSPRTLCONFID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRVSPRTLCONFID$4);
            }
            target.setStringValue(prvsPrtlConfId);
        }
    }
    
    /**
     * Sets (as xml) the "PrvsPrtlConfId" element
     */
    public void xsetPrvsPrtlConfId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text prvsPrtlConfId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRVSPRTLCONFID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(PRVSPRTLCONFID$4);
            }
            target.set(prvsPrtlConfId);
        }
    }
    
    /**
     * Unsets the "PrvsPrtlConfId" element
     */
    public void unsetPrvsPrtlConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRVSPRTLCONFID$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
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
            return get_store().count_elements(TRPTYAGTCOLLTXID$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRPTYAGTCOLLTXID$6);
            }
            target.setStringValue(trptyAgtCollTxId);
        }
    }
    
    /**
     * Sets (as xml) the "TrptyAgtCollTxId" element
     */
    public void xsetTrptyAgtCollTxId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text trptyAgtCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(TRPTYAGTCOLLTXID$6);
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
            get_store().remove_element(TRPTYAGTCOLLTXID$6, 0);
        }
    }
    
    /**
     * Gets the "ClntTrptyCollTxId" element
     */
    public java.lang.String getClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClntTrptyCollTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClntTrptyCollTxId" element
     */
    public boolean isSetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLNTTRPTYCOLLTXID$8) != 0;
        }
    }
    
    /**
     * Sets the "ClntTrptyCollTxId" element
     */
    public void setClntTrptyCollTxId(java.lang.String clntTrptyCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLNTTRPTYCOLLTXID$8);
            }
            target.setStringValue(clntTrptyCollTxId);
        }
    }
    
    /**
     * Sets (as xml) the "ClntTrptyCollTxId" element
     */
    public void xsetClntTrptyCollTxId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text clntTrptyCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(CLNTTRPTYCOLLTXID$8);
            }
            target.set(clntTrptyCollTxId);
        }
    }
    
    /**
     * Unsets the "ClntTrptyCollTxId" element
     */
    public void unsetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLNTTRPTYCOLLTXID$8, 0);
        }
    }
}
