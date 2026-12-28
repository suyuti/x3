/*
 * XML Type:  DocumentIdentification2Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML DocumentIdentification2Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class DocumentIdentification2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice
{
    private static final long serialVersionUID = 1L;
    
    public DocumentIdentification2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTSVCRDOCID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AcctSvcrDocId");
    private static final javax.xml.namespace.QName ACCTOWNRDOCID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AcctOwnrDocId");
    
    
    /**
     * Gets the "AcctSvcrDocId" element
     */
    public java.lang.String getAcctSvcrDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRDOCID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctSvcrDocId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetAcctSvcrDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ACCTSVCRDOCID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctSvcrDocId" element
     */
    public boolean isSetAcctSvcrDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSVCRDOCID$0) != 0;
        }
    }
    
    /**
     * Sets the "AcctSvcrDocId" element
     */
    public void setAcctSvcrDocId(java.lang.String acctSvcrDocId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRDOCID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTSVCRDOCID$0);
            }
            target.setStringValue(acctSvcrDocId);
        }
    }
    
    /**
     * Sets (as xml) the "AcctSvcrDocId" element
     */
    public void xsetAcctSvcrDocId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text acctSvcrDocId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ACCTSVCRDOCID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(ACCTSVCRDOCID$0);
            }
            target.set(acctSvcrDocId);
        }
    }
    
    /**
     * Unsets the "AcctSvcrDocId" element
     */
    public void unsetAcctSvcrDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSVCRDOCID$0, 0);
        }
    }
    
    /**
     * Gets the "AcctOwnrDocId" element
     */
    public java.lang.String getAcctOwnrDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTOWNRDOCID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctOwnrDocId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetAcctOwnrDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ACCTOWNRDOCID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctOwnrDocId" element
     */
    public boolean isSetAcctOwnrDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTOWNRDOCID$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnrDocId" element
     */
    public void setAcctOwnrDocId(java.lang.String acctOwnrDocId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTOWNRDOCID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTOWNRDOCID$2);
            }
            target.setStringValue(acctOwnrDocId);
        }
    }
    
    /**
     * Sets (as xml) the "AcctOwnrDocId" element
     */
    public void xsetAcctOwnrDocId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text acctOwnrDocId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ACCTOWNRDOCID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(ACCTOWNRDOCID$2);
            }
            target.set(acctOwnrDocId);
        }
    }
    
    /**
     * Unsets the "AcctOwnrDocId" element
     */
    public void unsetAcctOwnrDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTOWNRDOCID$2, 0);
        }
    }
}
