/*
 * XML Type:  RegistrationParameters1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML RegistrationParameters1(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class RegistrationParameters1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1
{
    private static final long serialVersionUID = 1L;
    
    public RegistrationParameters1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CERTFCTNID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "CertfctnId");
    private static final javax.xml.namespace.QName CERTFCTNDTTM$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "CertfctnDtTm");
    private static final javax.xml.namespace.QName REGARACCT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "RegarAcct");
    private static final javax.xml.namespace.QName CERTNB$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "CertNb");
    
    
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetCertfctnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CERTFCTNID$0, 0);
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
    public void xsetCertfctnId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text certfctnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CERTFCTNID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CERTFCTNID$0);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getCertfctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(CERTFCTNDTTM$2, 0);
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
    public void setCertfctnDtTm(x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice certfctnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(CERTFCTNDTTM$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(CERTFCTNDTTM$2);
            }
            target.set(certfctnDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "CertfctnDtTm" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewCertfctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(CERTFCTNDTTM$2);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetRegarAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(REGARACCT$4, 0);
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
    public void xsetRegarAcct(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text regarAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(REGARACCT$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(REGARACCT$4);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1[] getCertNbArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CERTNB$6, targetList);
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1[] result = new x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CertNb" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 getCertNbArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1)get_store().find_element_user(CERTNB$6, i);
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
    public void setCertNbArray(x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1[] certNbArray)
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
    public void setCertNbArray(int i, x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 certNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1)get_store().find_element_user(CERTNB$6, i);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 insertNewCertNb(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1)get_store().insert_element_user(CERTNB$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CertNb" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 addNewCertNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1)get_store().add_element_user(CERTNB$6);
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
