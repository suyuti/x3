/*
 * XML Type:  References1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML References1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class References1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.References1Choice
{
    private static final long serialVersionUID = 1L;
    
    public References1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SctiesSttlmTxId");
    private static final javax.xml.namespace.QName POOLID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PoolId");
    private static final javax.xml.namespace.QName INTRAPOSMVMNTID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "IntraPosMvmntId");
    private static final javax.xml.namespace.QName ACCTSVCRTXID$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AcctSvcrTxId");
    private static final javax.xml.namespace.QName OTHRTXID$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OthrTxId");
    
    
    /**
     * Gets the "SctiesSttlmTxId" element
     */
    public java.lang.String getSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESSTTLMTXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesSttlmTxId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(SCTIESSTTLMTXID$0, 0);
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
            return get_store().count_elements(SCTIESSTTLMTXID$0) != 0;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxId" element
     */
    public void setSctiesSttlmTxId(java.lang.String sctiesSttlmTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESSTTLMTXID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESSTTLMTXID$0);
            }
            target.setStringValue(sctiesSttlmTxId);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesSttlmTxId" element
     */
    public void xsetSctiesSttlmTxId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text sctiesSttlmTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(SCTIESSTTLMTXID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(SCTIESSTTLMTXID$0);
            }
            target.set(sctiesSttlmTxId);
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
            get_store().remove_element(SCTIESSTTLMTXID$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POOLID$2, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(POOLID$2, 0);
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
            return get_store().count_elements(POOLID$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POOLID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POOLID$2);
            }
            target.setStringValue(poolId);
        }
    }
    
    /**
     * Sets (as xml) the "PoolId" element
     */
    public void xsetPoolId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text poolId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(POOLID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(POOLID$2);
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
            get_store().remove_element(POOLID$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTID$4, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetIntraPosMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(INTRAPOSMVMNTID$4, 0);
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
            return get_store().count_elements(INTRAPOSMVMNTID$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRAPOSMVMNTID$4);
            }
            target.setStringValue(intraPosMvmntId);
        }
    }
    
    /**
     * Sets (as xml) the "IntraPosMvmntId" element
     */
    public void xsetIntraPosMvmntId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text intraPosMvmntId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(INTRAPOSMVMNTID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(INTRAPOSMVMNTID$4);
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
            get_store().remove_element(INTRAPOSMVMNTID$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$6, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(ACCTSVCRTXID$6, 0);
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
            return get_store().count_elements(ACCTSVCRTXID$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTSVCRTXID$6);
            }
            target.setStringValue(acctSvcrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "AcctSvcrTxId" element
     */
    public void xsetAcctSvcrTxId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(ACCTSVCRTXID$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(ACCTSVCRTXID$6);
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
            get_store().remove_element(ACCTSVCRTXID$6, 0);
        }
    }
    
    /**
     * Gets the "OthrTxId" element
     */
    public java.lang.String getOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHRTXID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OthrTxId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(OTHRTXID$8, 0);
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
            return get_store().count_elements(OTHRTXID$8) != 0;
        }
    }
    
    /**
     * Sets the "OthrTxId" element
     */
    public void setOthrTxId(java.lang.String othrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHRTXID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHRTXID$8);
            }
            target.setStringValue(othrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "OthrTxId" element
     */
    public void xsetOthrTxId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text othrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(OTHRTXID$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(OTHRTXID$8);
            }
            target.set(othrTxId);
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
            get_store().remove_element(OTHRTXID$8, 0);
        }
    }
}
