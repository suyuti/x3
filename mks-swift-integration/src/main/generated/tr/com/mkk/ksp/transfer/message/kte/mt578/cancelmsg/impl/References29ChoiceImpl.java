/*
 * XML Type:  References29Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.impl;
/**
 * An XML References29Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG).
 *
 * This is a complex type.
 */
public class References29ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice
{
    private static final long serialVersionUID = 1L;
    
    public References29ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXCONFID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesSttlmTxConfId");
    private static final javax.xml.namespace.QName INTRAPOSMVMNTCONFID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "IntraPosMvmntConfId");
    private static final javax.xml.namespace.QName SCTIESBALACCTGRPTID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesBalAcctgRptId");
    private static final javax.xml.namespace.QName SCTIESBALCTDYRPTID$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesBalCtdyRptId");
    private static final javax.xml.namespace.QName INTRAPOSMVMNTPSTNGRPTID$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "IntraPosMvmntPstngRptId");
    private static final javax.xml.namespace.QName SCTIESFINCGCONFID$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesFincgConfId");
    private static final javax.xml.namespace.QName SCTIESTXPDGRPTID$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesTxPdgRptId");
    private static final javax.xml.namespace.QName SCTIESTXPSTNGRPTID$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesTxPstngRptId");
    private static final javax.xml.namespace.QName SCTIESSTTLMTXALLGMTRPTID$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesSttlmTxAllgmtRptId");
    private static final javax.xml.namespace.QName SCTIESSTTLMTXALLGMTNTFCTNTXID$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesSttlmTxAllgmtNtfctnTxId");
    private static final javax.xml.namespace.QName PRTFLTRFNTFCTNID$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "PrtflTrfNtfctnId");
    private static final javax.xml.namespace.QName SCTIESSTTLMTXGNRTNNTFCTNID$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesSttlmTxGnrtnNtfctnId");
    private static final javax.xml.namespace.QName OTHRMSGID$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "OthrMsgId");
    
    
    /**
     * Gets the "SctiesSttlmTxConfId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 getSctiesSttlmTxConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().find_element_user(SCTIESSTTLMTXCONFID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesSttlmTxConfId" element
     */
    public boolean isSetSctiesSttlmTxConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESSTTLMTXCONFID$0) != 0;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxConfId" element
     */
    public void setSctiesSttlmTxConfId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 sctiesSttlmTxConfId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().find_element_user(SCTIESSTTLMTXCONFID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().add_element_user(SCTIESSTTLMTXCONFID$0);
            }
            target.set(sctiesSttlmTxConfId);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxConfId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 addNewSctiesSttlmTxConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().add_element_user(SCTIESSTTLMTXCONFID$0);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesSttlmTxConfId" element
     */
    public void unsetSctiesSttlmTxConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESSTTLMTXCONFID$0, 0);
        }
    }
    
    /**
     * Gets the "IntraPosMvmntConfId" element
     */
    public java.lang.String getIntraPosMvmntConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTCONFID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntraPosMvmntConfId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetIntraPosMvmntConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(INTRAPOSMVMNTCONFID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntraPosMvmntConfId" element
     */
    public boolean isSetIntraPosMvmntConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRAPOSMVMNTCONFID$2) != 0;
        }
    }
    
    /**
     * Sets the "IntraPosMvmntConfId" element
     */
    public void setIntraPosMvmntConfId(java.lang.String intraPosMvmntConfId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTCONFID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRAPOSMVMNTCONFID$2);
            }
            target.setStringValue(intraPosMvmntConfId);
        }
    }
    
    /**
     * Sets (as xml) the "IntraPosMvmntConfId" element
     */
    public void xsetIntraPosMvmntConfId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text intraPosMvmntConfId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(INTRAPOSMVMNTCONFID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(INTRAPOSMVMNTCONFID$2);
            }
            target.set(intraPosMvmntConfId);
        }
    }
    
    /**
     * Unsets the "IntraPosMvmntConfId" element
     */
    public void unsetIntraPosMvmntConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRAPOSMVMNTCONFID$2, 0);
        }
    }
    
    /**
     * Gets the "SctiesBalAcctgRptId" element
     */
    public java.lang.String getSctiesBalAcctgRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESBALACCTGRPTID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesBalAcctgRptId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetSctiesBalAcctgRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESBALACCTGRPTID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "SctiesBalAcctgRptId" element
     */
    public boolean isSetSctiesBalAcctgRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESBALACCTGRPTID$4) != 0;
        }
    }
    
    /**
     * Sets the "SctiesBalAcctgRptId" element
     */
    public void setSctiesBalAcctgRptId(java.lang.String sctiesBalAcctgRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESBALACCTGRPTID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESBALACCTGRPTID$4);
            }
            target.setStringValue(sctiesBalAcctgRptId);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesBalAcctgRptId" element
     */
    public void xsetSctiesBalAcctgRptId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text sctiesBalAcctgRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESBALACCTGRPTID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(SCTIESBALACCTGRPTID$4);
            }
            target.set(sctiesBalAcctgRptId);
        }
    }
    
    /**
     * Unsets the "SctiesBalAcctgRptId" element
     */
    public void unsetSctiesBalAcctgRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESBALACCTGRPTID$4, 0);
        }
    }
    
    /**
     * Gets the "SctiesBalCtdyRptId" element
     */
    public java.lang.String getSctiesBalCtdyRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESBALCTDYRPTID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesBalCtdyRptId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetSctiesBalCtdyRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESBALCTDYRPTID$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "SctiesBalCtdyRptId" element
     */
    public boolean isSetSctiesBalCtdyRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESBALCTDYRPTID$6) != 0;
        }
    }
    
    /**
     * Sets the "SctiesBalCtdyRptId" element
     */
    public void setSctiesBalCtdyRptId(java.lang.String sctiesBalCtdyRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESBALCTDYRPTID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESBALCTDYRPTID$6);
            }
            target.setStringValue(sctiesBalCtdyRptId);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesBalCtdyRptId" element
     */
    public void xsetSctiesBalCtdyRptId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text sctiesBalCtdyRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESBALCTDYRPTID$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(SCTIESBALCTDYRPTID$6);
            }
            target.set(sctiesBalCtdyRptId);
        }
    }
    
    /**
     * Unsets the "SctiesBalCtdyRptId" element
     */
    public void unsetSctiesBalCtdyRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESBALCTDYRPTID$6, 0);
        }
    }
    
    /**
     * Gets the "IntraPosMvmntPstngRptId" element
     */
    public java.lang.String getIntraPosMvmntPstngRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTPSTNGRPTID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntraPosMvmntPstngRptId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetIntraPosMvmntPstngRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(INTRAPOSMVMNTPSTNGRPTID$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntraPosMvmntPstngRptId" element
     */
    public boolean isSetIntraPosMvmntPstngRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRAPOSMVMNTPSTNGRPTID$8) != 0;
        }
    }
    
    /**
     * Sets the "IntraPosMvmntPstngRptId" element
     */
    public void setIntraPosMvmntPstngRptId(java.lang.String intraPosMvmntPstngRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTPSTNGRPTID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRAPOSMVMNTPSTNGRPTID$8);
            }
            target.setStringValue(intraPosMvmntPstngRptId);
        }
    }
    
    /**
     * Sets (as xml) the "IntraPosMvmntPstngRptId" element
     */
    public void xsetIntraPosMvmntPstngRptId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text intraPosMvmntPstngRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(INTRAPOSMVMNTPSTNGRPTID$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(INTRAPOSMVMNTPSTNGRPTID$8);
            }
            target.set(intraPosMvmntPstngRptId);
        }
    }
    
    /**
     * Unsets the "IntraPosMvmntPstngRptId" element
     */
    public void unsetIntraPosMvmntPstngRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRAPOSMVMNTPSTNGRPTID$8, 0);
        }
    }
    
    /**
     * Gets the "SctiesFincgConfId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 getSctiesFincgConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().find_element_user(SCTIESFINCGCONFID$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesFincgConfId" element
     */
    public boolean isSetSctiesFincgConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESFINCGCONFID$10) != 0;
        }
    }
    
    /**
     * Sets the "SctiesFincgConfId" element
     */
    public void setSctiesFincgConfId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 sctiesFincgConfId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().find_element_user(SCTIESFINCGCONFID$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().add_element_user(SCTIESFINCGCONFID$10);
            }
            target.set(sctiesFincgConfId);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesFincgConfId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 addNewSctiesFincgConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().add_element_user(SCTIESFINCGCONFID$10);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesFincgConfId" element
     */
    public void unsetSctiesFincgConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESFINCGCONFID$10, 0);
        }
    }
    
    /**
     * Gets the "SctiesTxPdgRptId" element
     */
    public java.lang.String getSctiesTxPdgRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESTXPDGRPTID$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesTxPdgRptId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetSctiesTxPdgRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESTXPDGRPTID$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "SctiesTxPdgRptId" element
     */
    public boolean isSetSctiesTxPdgRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESTXPDGRPTID$12) != 0;
        }
    }
    
    /**
     * Sets the "SctiesTxPdgRptId" element
     */
    public void setSctiesTxPdgRptId(java.lang.String sctiesTxPdgRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESTXPDGRPTID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESTXPDGRPTID$12);
            }
            target.setStringValue(sctiesTxPdgRptId);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesTxPdgRptId" element
     */
    public void xsetSctiesTxPdgRptId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text sctiesTxPdgRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESTXPDGRPTID$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(SCTIESTXPDGRPTID$12);
            }
            target.set(sctiesTxPdgRptId);
        }
    }
    
    /**
     * Unsets the "SctiesTxPdgRptId" element
     */
    public void unsetSctiesTxPdgRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESTXPDGRPTID$12, 0);
        }
    }
    
    /**
     * Gets the "SctiesTxPstngRptId" element
     */
    public java.lang.String getSctiesTxPstngRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESTXPSTNGRPTID$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesTxPstngRptId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetSctiesTxPstngRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESTXPSTNGRPTID$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "SctiesTxPstngRptId" element
     */
    public boolean isSetSctiesTxPstngRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESTXPSTNGRPTID$14) != 0;
        }
    }
    
    /**
     * Sets the "SctiesTxPstngRptId" element
     */
    public void setSctiesTxPstngRptId(java.lang.String sctiesTxPstngRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESTXPSTNGRPTID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESTXPSTNGRPTID$14);
            }
            target.setStringValue(sctiesTxPstngRptId);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesTxPstngRptId" element
     */
    public void xsetSctiesTxPstngRptId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text sctiesTxPstngRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESTXPSTNGRPTID$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(SCTIESTXPSTNGRPTID$14);
            }
            target.set(sctiesTxPstngRptId);
        }
    }
    
    /**
     * Unsets the "SctiesTxPstngRptId" element
     */
    public void unsetSctiesTxPstngRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESTXPSTNGRPTID$14, 0);
        }
    }
    
    /**
     * Gets the "SctiesSttlmTxAllgmtRptId" element
     */
    public java.lang.String getSctiesSttlmTxAllgmtRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESSTTLMTXALLGMTRPTID$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesSttlmTxAllgmtRptId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetSctiesSttlmTxAllgmtRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESSTTLMTXALLGMTRPTID$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "SctiesSttlmTxAllgmtRptId" element
     */
    public boolean isSetSctiesSttlmTxAllgmtRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESSTTLMTXALLGMTRPTID$16) != 0;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxAllgmtRptId" element
     */
    public void setSctiesSttlmTxAllgmtRptId(java.lang.String sctiesSttlmTxAllgmtRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESSTTLMTXALLGMTRPTID$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESSTTLMTXALLGMTRPTID$16);
            }
            target.setStringValue(sctiesSttlmTxAllgmtRptId);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesSttlmTxAllgmtRptId" element
     */
    public void xsetSctiesSttlmTxAllgmtRptId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text sctiesSttlmTxAllgmtRptId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(SCTIESSTTLMTXALLGMTRPTID$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(SCTIESSTTLMTXALLGMTRPTID$16);
            }
            target.set(sctiesSttlmTxAllgmtRptId);
        }
    }
    
    /**
     * Unsets the "SctiesSttlmTxAllgmtRptId" element
     */
    public void unsetSctiesSttlmTxAllgmtRptId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESSTTLMTXALLGMTRPTID$16, 0);
        }
    }
    
    /**
     * Gets the "SctiesSttlmTxAllgmtNtfctnTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 getSctiesSttlmTxAllgmtNtfctnTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().find_element_user(SCTIESSTTLMTXALLGMTNTFCTNTXID$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesSttlmTxAllgmtNtfctnTxId" element
     */
    public boolean isSetSctiesSttlmTxAllgmtNtfctnTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESSTTLMTXALLGMTNTFCTNTXID$18) != 0;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxAllgmtNtfctnTxId" element
     */
    public void setSctiesSttlmTxAllgmtNtfctnTxId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 sctiesSttlmTxAllgmtNtfctnTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().find_element_user(SCTIESSTTLMTXALLGMTNTFCTNTXID$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().add_element_user(SCTIESSTTLMTXALLGMTNTFCTNTXID$18);
            }
            target.set(sctiesSttlmTxAllgmtNtfctnTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxAllgmtNtfctnTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 addNewSctiesSttlmTxAllgmtNtfctnTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().add_element_user(SCTIESSTTLMTXALLGMTNTFCTNTXID$18);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesSttlmTxAllgmtNtfctnTxId" element
     */
    public void unsetSctiesSttlmTxAllgmtNtfctnTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESSTTLMTXALLGMTNTFCTNTXID$18, 0);
        }
    }
    
    /**
     * Gets the "PrtflTrfNtfctnId" element
     */
    public java.lang.String getPrtflTrfNtfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTFLTRFNTFCTNID$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrtflTrfNtfctnId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetPrtflTrfNtfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRTFLTRFNTFCTNID$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrtflTrfNtfctnId" element
     */
    public boolean isSetPrtflTrfNtfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTFLTRFNTFCTNID$20) != 0;
        }
    }
    
    /**
     * Sets the "PrtflTrfNtfctnId" element
     */
    public void setPrtflTrfNtfctnId(java.lang.String prtflTrfNtfctnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTFLTRFNTFCTNID$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRTFLTRFNTFCTNID$20);
            }
            target.setStringValue(prtflTrfNtfctnId);
        }
    }
    
    /**
     * Sets (as xml) the "PrtflTrfNtfctnId" element
     */
    public void xsetPrtflTrfNtfctnId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text prtflTrfNtfctnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRTFLTRFNTFCTNID$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(PRTFLTRFNTFCTNID$20);
            }
            target.set(prtflTrfNtfctnId);
        }
    }
    
    /**
     * Unsets the "PrtflTrfNtfctnId" element
     */
    public void unsetPrtflTrfNtfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTFLTRFNTFCTNID$20, 0);
        }
    }
    
    /**
     * Gets the "SctiesSttlmTxGnrtnNtfctnId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 getSctiesSttlmTxGnrtnNtfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().find_element_user(SCTIESSTTLMTXGNRTNNTFCTNID$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesSttlmTxGnrtnNtfctnId" element
     */
    public boolean isSetSctiesSttlmTxGnrtnNtfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESSTTLMTXGNRTNNTFCTNID$22) != 0;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxGnrtnNtfctnId" element
     */
    public void setSctiesSttlmTxGnrtnNtfctnId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 sctiesSttlmTxGnrtnNtfctnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().find_element_user(SCTIESSTTLMTXGNRTNNTFCTNID$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().add_element_user(SCTIESSTTLMTXGNRTNNTFCTNID$22);
            }
            target.set(sctiesSttlmTxGnrtnNtfctnId);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxGnrtnNtfctnId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 addNewSctiesSttlmTxGnrtnNtfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14)get_store().add_element_user(SCTIESSTTLMTXGNRTNNTFCTNID$22);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesSttlmTxGnrtnNtfctnId" element
     */
    public void unsetSctiesSttlmTxGnrtnNtfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESSTTLMTXGNRTNNTFCTNID$22, 0);
        }
    }
    
    /**
     * Gets the "OthrMsgId" element
     */
    public java.lang.String getOthrMsgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHRMSGID$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OthrMsgId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetOthrMsgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(OTHRMSGID$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "OthrMsgId" element
     */
    public boolean isSetOthrMsgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRMSGID$24) != 0;
        }
    }
    
    /**
     * Sets the "OthrMsgId" element
     */
    public void setOthrMsgId(java.lang.String othrMsgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHRMSGID$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHRMSGID$24);
            }
            target.setStringValue(othrMsgId);
        }
    }
    
    /**
     * Sets (as xml) the "OthrMsgId" element
     */
    public void xsetOthrMsgId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text othrMsgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(OTHRMSGID$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(OTHRMSGID$24);
            }
            target.set(othrMsgId);
        }
    }
    
    /**
     * Unsets the "OthrMsgId" element
     */
    public void unsetOthrMsgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRMSGID$24, 0);
        }
    }
}
