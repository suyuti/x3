/*
 * XML Type:  TransactionAndDocumentIdentification1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML TransactionAndDocumentIdentification1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class TransactionAndDocumentIdentification1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1
{
    private static final long serialVersionUID = 1L;
    
    public TransactionAndDocumentIdentification1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TXID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TxId");
    private static final javax.xml.namespace.QName DOCID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DocId");
    private static final javax.xml.namespace.QName CREDTTM$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CreDtTm");
    private static final javax.xml.namespace.QName CPYDPLCT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CpyDplct");
    
    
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(TXID$0, 0);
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
    public void xsetTxId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(TXID$0);
            }
            target.set(txId);
        }
    }
    
    /**
     * Gets the "DocId" element
     */
    public java.lang.String getDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DocId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(DOCID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "DocId" element
     */
    public boolean isSetDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCID$2) != 0;
        }
    }
    
    /**
     * Sets the "DocId" element
     */
    public void setDocId(java.lang.String docId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOCID$2);
            }
            target.setStringValue(docId);
        }
    }
    
    /**
     * Sets (as xml) the "DocId" element
     */
    public void xsetDocId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text docId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(DOCID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(DOCID$2);
            }
            target.set(docId);
        }
    }
    
    /**
     * Unsets the "DocId" element
     */
    public void unsetDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCID$2, 0);
        }
    }
    
    /**
     * Gets the "CreDtTm" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice getCreDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(CREDTTM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreDtTm" element
     */
    public boolean isSetCreDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDTTM$4) != 0;
        }
    }
    
    /**
     * Sets the "CreDtTm" element
     */
    public void setCreDtTm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice creDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(CREDTTM$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(CREDTTM$4);
            }
            target.set(creDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "CreDtTm" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice addNewCreDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(CREDTTM$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CreDtTm" element
     */
    public void unsetCreDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDTTM$4, 0);
        }
    }
    
    /**
     * Gets the "CpyDplct" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code.Enum getCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CPYDPLCT$6, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CpyDplct" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code xgetCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code)get_store().find_element_user(CPYDPLCT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "CpyDplct" element
     */
    public boolean isSetCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CPYDPLCT$6) != 0;
        }
    }
    
    /**
     * Sets the "CpyDplct" element
     */
    public void setCpyDplct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code.Enum cpyDplct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CPYDPLCT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CPYDPLCT$6);
            }
            target.setEnumValue(cpyDplct);
        }
    }
    
    /**
     * Sets (as xml) the "CpyDplct" element
     */
    public void xsetCpyDplct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code cpyDplct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code)get_store().find_element_user(CPYDPLCT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code)get_store().add_element_user(CPYDPLCT$6);
            }
            target.set(cpyDplct);
        }
    }
    
    /**
     * Unsets the "CpyDplct" element
     */
    public void unsetCpyDplct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CPYDPLCT$6, 0);
        }
    }
}
