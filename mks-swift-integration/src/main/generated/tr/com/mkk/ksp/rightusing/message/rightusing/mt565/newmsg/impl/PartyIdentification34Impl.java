/*
 * XML Type:  PartyIdentification34
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML PartyIdentification34(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class PartyIdentification34Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification34Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OWNRID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OwnrId");
    private static final javax.xml.namespace.QName ALTRNID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AltrnId");
    private static final javax.xml.namespace.QName DMCLCTRY$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "DmclCtry");
    private static final javax.xml.namespace.QName NONDMCLCTRY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "NonDmclCtry");
    private static final javax.xml.namespace.QName OWNDSCTIESQTY$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OwndSctiesQty");
    private static final javax.xml.namespace.QName CERTFCTNTP$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CertfctnTp");
    private static final javax.xml.namespace.QName DCLRTNDTLS$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "DclrtnDtls");
    
    
    /**
     * Gets the "OwnrId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice getOwnrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().find_element_user(OWNRID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "OwnrId" element
     */
    public void setOwnrId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice ownrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().find_element_user(OWNRID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().add_element_user(OWNRID$0);
            }
            target.set(ownrId);
        }
    }
    
    /**
     * Appends and returns a new empty "OwnrId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice addNewOwnrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().add_element_user(OWNRID$0);
            return target;
        }
    }
    
    /**
     * Gets array of all "AltrnId" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3[] getAltrnIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ALTRNID$2, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AltrnId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 getAltrnIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3)get_store().find_element_user(ALTRNID$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AltrnId" element
     */
    public int sizeOfAltrnIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ALTRNID$2);
        }
    }
    
    /**
     * Sets array of all "AltrnId" element
     */
    public void setAltrnIdArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3[] altrnIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(altrnIdArray, ALTRNID$2);
        }
    }
    
    /**
     * Sets ith "AltrnId" element
     */
    public void setAltrnIdArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3)get_store().find_element_user(ALTRNID$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(altrnId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AltrnId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 insertNewAltrnId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3)get_store().insert_element_user(ALTRNID$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AltrnId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 addNewAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3)get_store().add_element_user(ALTRNID$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "AltrnId" element
     */
    public void removeAltrnId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ALTRNID$2, i);
        }
    }
    
    /**
     * Gets the "DmclCtry" element
     */
    public java.lang.String getDmclCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DMCLCTRY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DmclCtry" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode xgetDmclCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().find_element_user(DMCLCTRY$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "DmclCtry" element
     */
    public boolean isSetDmclCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DMCLCTRY$4) != 0;
        }
    }
    
    /**
     * Sets the "DmclCtry" element
     */
    public void setDmclCtry(java.lang.String dmclCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DMCLCTRY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DMCLCTRY$4);
            }
            target.setStringValue(dmclCtry);
        }
    }
    
    /**
     * Sets (as xml) the "DmclCtry" element
     */
    public void xsetDmclCtry(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode dmclCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().find_element_user(DMCLCTRY$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().add_element_user(DMCLCTRY$4);
            }
            target.set(dmclCtry);
        }
    }
    
    /**
     * Unsets the "DmclCtry" element
     */
    public void unsetDmclCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DMCLCTRY$4, 0);
        }
    }
    
    /**
     * Gets array of all "NonDmclCtry" elements
     */
    public java.lang.String[] getNonDmclCtryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NONDMCLCTRY$6, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "NonDmclCtry" element
     */
    public java.lang.String getNonDmclCtryArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONDMCLCTRY$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "NonDmclCtry" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode[] xgetNonDmclCtryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NONDMCLCTRY$6, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "NonDmclCtry" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode xgetNonDmclCtryArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().find_element_user(NONDMCLCTRY$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)target;
        }
    }
    
    /**
     * Returns number of "NonDmclCtry" element
     */
    public int sizeOfNonDmclCtryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NONDMCLCTRY$6);
        }
    }
    
    /**
     * Sets array of all "NonDmclCtry" element
     */
    public void setNonDmclCtryArray(java.lang.String[] nonDmclCtryArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(nonDmclCtryArray, NONDMCLCTRY$6);
        }
    }
    
    /**
     * Sets ith "NonDmclCtry" element
     */
    public void setNonDmclCtryArray(int i, java.lang.String nonDmclCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONDMCLCTRY$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(nonDmclCtry);
        }
    }
    
    /**
     * Sets (as xml) array of all "NonDmclCtry" element
     */
    public void xsetNonDmclCtryArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode[]nonDmclCtryArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(nonDmclCtryArray, NONDMCLCTRY$6);
        }
    }
    
    /**
     * Sets (as xml) ith "NonDmclCtry" element
     */
    public void xsetNonDmclCtryArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode nonDmclCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().find_element_user(NONDMCLCTRY$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(nonDmclCtry);
        }
    }
    
    /**
     * Inserts the value as the ith "NonDmclCtry" element
     */
    public void insertNonDmclCtry(int i, java.lang.String nonDmclCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(NONDMCLCTRY$6, i);
            target.setStringValue(nonDmclCtry);
        }
    }
    
    /**
     * Appends the value as the last "NonDmclCtry" element
     */
    public void addNonDmclCtry(java.lang.String nonDmclCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NONDMCLCTRY$6);
            target.setStringValue(nonDmclCtry);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "NonDmclCtry" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode insertNewNonDmclCtry(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().insert_element_user(NONDMCLCTRY$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "NonDmclCtry" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode addNewNonDmclCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().add_element_user(NONDMCLCTRY$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "NonDmclCtry" element
     */
    public void removeNonDmclCtry(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NONDMCLCTRY$6, i);
        }
    }
    
    /**
     * Gets the "OwndSctiesQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getOwndSctiesQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(OWNDSCTIESQTY$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "OwndSctiesQty" element
     */
    public void setOwndSctiesQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice owndSctiesQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(OWNDSCTIESQTY$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(OWNDSCTIESQTY$8);
            }
            target.set(owndSctiesQty);
        }
    }
    
    /**
     * Appends and returns a new empty "OwndSctiesQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewOwndSctiesQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(OWNDSCTIESQTY$8);
            return target;
        }
    }
    
    /**
     * Gets array of all "CertfctnTp" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice[] getCertfctnTpArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CERTFCTNTP$10, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CertfctnTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice getCertfctnTpArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice)get_store().find_element_user(CERTFCTNTP$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CertfctnTp" element
     */
    public int sizeOfCertfctnTpArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CERTFCTNTP$10);
        }
    }
    
    /**
     * Sets array of all "CertfctnTp" element
     */
    public void setCertfctnTpArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice[] certfctnTpArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(certfctnTpArray, CERTFCTNTP$10);
        }
    }
    
    /**
     * Sets ith "CertfctnTp" element
     */
    public void setCertfctnTpArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice certfctnTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice)get_store().find_element_user(CERTFCTNTP$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(certfctnTp);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CertfctnTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice insertNewCertfctnTp(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice)get_store().insert_element_user(CERTFCTNTP$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CertfctnTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice addNewCertfctnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice)get_store().add_element_user(CERTFCTNTP$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "CertfctnTp" element
     */
    public void removeCertfctnTp(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CERTFCTNTP$10, i);
        }
    }
    
    /**
     * Gets the "DclrtnDtls" element
     */
    public java.lang.String getDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DCLRTNDTLS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DclrtnDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(DCLRTNDTLS$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "DclrtnDtls" element
     */
    public boolean isSetDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DCLRTNDTLS$12) != 0;
        }
    }
    
    /**
     * Sets the "DclrtnDtls" element
     */
    public void setDclrtnDtls(java.lang.String dclrtnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DCLRTNDTLS$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DCLRTNDTLS$12);
            }
            target.setStringValue(dclrtnDtls);
        }
    }
    
    /**
     * Sets (as xml) the "DclrtnDtls" element
     */
    public void xsetDclrtnDtls(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text dclrtnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(DCLRTNDTLS$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(DCLRTNDTLS$12);
            }
            target.set(dclrtnDtls);
        }
    }
    
    /**
     * Unsets the "DclrtnDtls" element
     */
    public void unsetDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DCLRTNDTLS$12, 0);
        }
    }
}
