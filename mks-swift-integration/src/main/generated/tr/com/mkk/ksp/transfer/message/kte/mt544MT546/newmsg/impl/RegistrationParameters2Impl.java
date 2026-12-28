/*
 * XML Type:  RegistrationParameters2
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RegistrationParameters2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML RegistrationParameters2(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class RegistrationParameters2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RegistrationParameters2
{
    private static final long serialVersionUID = 1L;
    
    public RegistrationParameters2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CERTFCTNID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "CertfctnId");
    private static final javax.xml.namespace.QName CERTFCTNDTTM$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "CertfctnDtTm");
    private static final javax.xml.namespace.QName REGARACCT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "RegarAcct");
    private static final javax.xml.namespace.QName CERTNB$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "CertNb");
    
    
    /**
     * Gets the "CertfctnId" element
     */
    public java.lang.String getCertfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CERTFCTNID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CertfctnId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetCertfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CERTFCTNID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CertfctnId" element
     */
    public boolean isSetCertfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CERTFCTNID$0) != 0;
        }
    }
    
    /**
     * Sets the "CertfctnId" element
     */
    public void setCertfctnId(java.lang.String certfctnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CERTFCTNID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CERTFCTNID$0);
            }
            target.setStringValue(certfctnId);
        }
    }
    
    /**
     * Sets (as xml) the "CertfctnId" element
     */
    public void xsetCertfctnId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text certfctnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CERTFCTNID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(CERTFCTNID$0);
            }
            target.set(certfctnId);
        }
    }
    
    /**
     * Unsets the "CertfctnId" element
     */
    public void unsetCertfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CERTFCTNID$0, 0);
        }
    }
    
    /**
     * Gets the "CertfctnDtTm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice getCertfctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().find_element_user(CERTFCTNDTTM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CertfctnDtTm" element
     */
    public boolean isSetCertfctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CERTFCTNDTTM$2) != 0;
        }
    }
    
    /**
     * Sets the "CertfctnDtTm" element
     */
    public void setCertfctnDtTm(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice certfctnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().find_element_user(CERTFCTNDTTM$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().add_element_user(CERTFCTNDTTM$2);
            }
            target.set(certfctnDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "CertfctnDtTm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice addNewCertfctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice)get_store().add_element_user(CERTFCTNDTTM$2);
            return target;
        }
    }
    
    /**
     * Unsets the "CertfctnDtTm" element
     */
    public void unsetCertfctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CERTFCTNDTTM$2, 0);
        }
    }
    
    /**
     * Gets the "RegarAcct" element
     */
    public java.lang.String getRegarAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGARACCT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RegarAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text xgetRegarAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text)get_store().find_element_user(REGARACCT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RegarAcct" element
     */
    public boolean isSetRegarAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGARACCT$4) != 0;
        }
    }
    
    /**
     * Sets the "RegarAcct" element
     */
    public void setRegarAcct(java.lang.String regarAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGARACCT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGARACCT$4);
            }
            target.setStringValue(regarAcct);
        }
    }
    
    /**
     * Sets (as xml) the "RegarAcct" element
     */
    public void xsetRegarAcct(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text regarAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text)get_store().find_element_user(REGARACCT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text)get_store().add_element_user(REGARACCT$4);
            }
            target.set(regarAcct);
        }
    }
    
    /**
     * Unsets the "RegarAcct" element
     */
    public void unsetRegarAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGARACCT$4, 0);
        }
    }
    
    /**
     * Gets array of all "CertNb" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2[] getCertNbArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CERTNB$6, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2[] result = new tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CertNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2 getCertNbArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2)get_store().find_element_user(CERTNB$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CertNb" element
     */
    public int sizeOfCertNbArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CERTNB$6);
        }
    }
    
    /**
     * Sets array of all "CertNb" element
     */
    public void setCertNbArray(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2[] certNbArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(certNbArray, CERTNB$6);
        }
    }
    
    /**
     * Sets ith "CertNb" element
     */
    public void setCertNbArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2 certNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2)get_store().find_element_user(CERTNB$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(certNb);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CertNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2 insertNewCertNb(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2)get_store().insert_element_user(CERTNB$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CertNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2 addNewCertNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesCertificate2)get_store().add_element_user(CERTNB$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "CertNb" element
     */
    public void removeCertNb(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CERTNB$6, i);
        }
    }
}
