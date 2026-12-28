/*
 * XML Type:  References30Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.References30Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast.impl;
/**
 * An XML References30Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public class References30ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.cast.References30Choice
{
    private static final long serialVersionUID = 1L;
    
    public References30ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OTHRTXID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "OthrTxId");
    private static final javax.xml.namespace.QName SCTIESFINCGTXID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "SctiesFincgTxId");
    private static final javax.xml.namespace.QName SCTIESSTTLMTXID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "SctiesSttlmTxId");
    private static final javax.xml.namespace.QName INTRAPOSMVMNTID$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "IntraPosMvmntId");
    
    
    /**
     * Gets the "OthrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2 getOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2)get_store().find_element_user(OTHRTXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OthrTxId" element
     */
    public boolean isSetOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRTXID$0) != 0;
        }
    }
    
    /**
     * Sets the "OthrTxId" element
     */
    public void setOthrTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2 othrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2)get_store().find_element_user(OTHRTXID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2)get_store().add_element_user(OTHRTXID$0);
            }
            target.set(othrTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2 addNewOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2)get_store().add_element_user(OTHRTXID$0);
            return target;
        }
    }
    
    /**
     * Unsets the "OthrTxId" element
     */
    public void unsetOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRTXID$0, 0);
        }
    }
    
    /**
     * Gets the "SctiesFincgTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 getSctiesFincgTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7)get_store().find_element_user(SCTIESFINCGTXID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesFincgTxId" element
     */
    public boolean isSetSctiesFincgTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESFINCGTXID$2) != 0;
        }
    }
    
    /**
     * Sets the "SctiesFincgTxId" element
     */
    public void setSctiesFincgTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 sctiesFincgTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7)get_store().find_element_user(SCTIESFINCGTXID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7)get_store().add_element_user(SCTIESFINCGTXID$2);
            }
            target.set(sctiesFincgTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesFincgTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 addNewSctiesFincgTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7)get_store().add_element_user(SCTIESFINCGTXID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesFincgTxId" element
     */
    public void unsetSctiesFincgTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESFINCGTXID$2, 0);
        }
    }
    
    /**
     * Gets the "SctiesSttlmTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 getSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7)get_store().find_element_user(SCTIESSTTLMTXID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesSttlmTxId" element
     */
    public boolean isSetSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESSTTLMTXID$4) != 0;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxId" element
     */
    public void setSctiesSttlmTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 sctiesSttlmTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7)get_store().find_element_user(SCTIESSTTLMTXID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7)get_store().add_element_user(SCTIESSTTLMTXID$4);
            }
            target.set(sctiesSttlmTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 addNewSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementTypeAndIdentification7)get_store().add_element_user(SCTIESSTTLMTXID$4);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesSttlmTxId" element
     */
    public void unsetSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESSTTLMTXID$4, 0);
        }
    }
    
    /**
     * Gets the "IntraPosMvmntId" element
     */
    public java.lang.String getIntraPosMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntraPosMvmntId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text xgetIntraPosMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text)get_store().find_element_user(INTRAPOSMVMNTID$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntraPosMvmntId" element
     */
    public boolean isSetIntraPosMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRAPOSMVMNTID$6) != 0;
        }
    }
    
    /**
     * Sets the "IntraPosMvmntId" element
     */
    public void setIntraPosMvmntId(java.lang.String intraPosMvmntId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRAPOSMVMNTID$6);
            }
            target.setStringValue(intraPosMvmntId);
        }
    }
    
    /**
     * Sets (as xml) the "IntraPosMvmntId" element
     */
    public void xsetIntraPosMvmntId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text intraPosMvmntId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text)get_store().find_element_user(INTRAPOSMVMNTID$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text)get_store().add_element_user(INTRAPOSMVMNTID$6);
            }
            target.set(intraPosMvmntId);
        }
    }
    
    /**
     * Unsets the "IntraPosMvmntId" element
     */
    public void unsetIntraPosMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRAPOSMVMNTID$6, 0);
        }
    }
}
