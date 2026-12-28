/*
 * XML Type:  CorporateActionNarrative12
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionNarrative12(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionNarrative12Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionNarrative12Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDTLTXT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AddtlTxt");
    private static final javax.xml.namespace.QName NRRTVVRSN$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "NrrtvVrsn");
    private static final javax.xml.namespace.QName REGNDTLS$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "RegnDtls");
    private static final javax.xml.namespace.QName PTYCTCTNRRTV$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PtyCtctNrrtv");
    private static final javax.xml.namespace.QName DSCLMR$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Dsclmr");
    private static final javax.xml.namespace.QName BSKTORINDXINF$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "BsktOrIndxInf");
    
    
    /**
     * Gets array of all "AddtlTxt" elements
     */
    public java.lang.String[] getAddtlTxtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDTLTXT$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "AddtlTxt" element
     */
    public java.lang.String getAddtlTxtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLTXT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "AddtlTxt" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetAddtlTxtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDTLTXT$0, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AddtlTxt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetAddtlTxtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(ADDTLTXT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "AddtlTxt" element
     */
    public int sizeOfAddtlTxtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLTXT$0);
        }
    }
    
    /**
     * Sets array of all "AddtlTxt" element
     */
    public void setAddtlTxtArray(java.lang.String[] addtlTxtArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addtlTxtArray, ADDTLTXT$0);
        }
    }
    
    /**
     * Sets ith "AddtlTxt" element
     */
    public void setAddtlTxtArray(int i, java.lang.String addtlTxt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLTXT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(addtlTxt);
        }
    }
    
    /**
     * Sets (as xml) array of all "AddtlTxt" element
     */
    public void xsetAddtlTxtArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]addtlTxtArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addtlTxtArray, ADDTLTXT$0);
        }
    }
    
    /**
     * Sets (as xml) ith "AddtlTxt" element
     */
    public void xsetAddtlTxtArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addtlTxt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(ADDTLTXT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(addtlTxt);
        }
    }
    
    /**
     * Inserts the value as the ith "AddtlTxt" element
     */
    public void insertAddtlTxt(int i, java.lang.String addtlTxt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ADDTLTXT$0, i);
            target.setStringValue(addtlTxt);
        }
    }
    
    /**
     * Appends the value as the last "AddtlTxt" element
     */
    public void addAddtlTxt(java.lang.String addtlTxt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDTLTXT$0);
            target.setStringValue(addtlTxt);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AddtlTxt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewAddtlTxt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(ADDTLTXT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AddtlTxt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewAddtlTxt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(ADDTLTXT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "AddtlTxt" element
     */
    public void removeAddtlTxt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLTXT$0, i);
        }
    }
    
    /**
     * Gets array of all "NrrtvVrsn" elements
     */
    public java.lang.String[] getNrrtvVrsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NRRTVVRSN$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "NrrtvVrsn" element
     */
    public java.lang.String getNrrtvVrsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NRRTVVRSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "NrrtvVrsn" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetNrrtvVrsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NRRTVVRSN$2, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "NrrtvVrsn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetNrrtvVrsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(NRRTVVRSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "NrrtvVrsn" element
     */
    public int sizeOfNrrtvVrsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NRRTVVRSN$2);
        }
    }
    
    /**
     * Sets array of all "NrrtvVrsn" element
     */
    public void setNrrtvVrsnArray(java.lang.String[] nrrtvVrsnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(nrrtvVrsnArray, NRRTVVRSN$2);
        }
    }
    
    /**
     * Sets ith "NrrtvVrsn" element
     */
    public void setNrrtvVrsnArray(int i, java.lang.String nrrtvVrsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NRRTVVRSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(nrrtvVrsn);
        }
    }
    
    /**
     * Sets (as xml) array of all "NrrtvVrsn" element
     */
    public void xsetNrrtvVrsnArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]nrrtvVrsnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(nrrtvVrsnArray, NRRTVVRSN$2);
        }
    }
    
    /**
     * Sets (as xml) ith "NrrtvVrsn" element
     */
    public void xsetNrrtvVrsnArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text nrrtvVrsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(NRRTVVRSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(nrrtvVrsn);
        }
    }
    
    /**
     * Inserts the value as the ith "NrrtvVrsn" element
     */
    public void insertNrrtvVrsn(int i, java.lang.String nrrtvVrsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(NRRTVVRSN$2, i);
            target.setStringValue(nrrtvVrsn);
        }
    }
    
    /**
     * Appends the value as the last "NrrtvVrsn" element
     */
    public void addNrrtvVrsn(java.lang.String nrrtvVrsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NRRTVVRSN$2);
            target.setStringValue(nrrtvVrsn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "NrrtvVrsn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewNrrtvVrsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(NRRTVVRSN$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "NrrtvVrsn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewNrrtvVrsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(NRRTVVRSN$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "NrrtvVrsn" element
     */
    public void removeNrrtvVrsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NRRTVVRSN$2, i);
        }
    }
    
    /**
     * Gets array of all "RegnDtls" elements
     */
    public java.lang.String[] getRegnDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REGNDTLS$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "RegnDtls" element
     */
    public java.lang.String getRegnDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGNDTLS$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "RegnDtls" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetRegnDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REGNDTLS$4, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "RegnDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetRegnDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(REGNDTLS$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "RegnDtls" element
     */
    public int sizeOfRegnDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGNDTLS$4);
        }
    }
    
    /**
     * Sets array of all "RegnDtls" element
     */
    public void setRegnDtlsArray(java.lang.String[] regnDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(regnDtlsArray, REGNDTLS$4);
        }
    }
    
    /**
     * Sets ith "RegnDtls" element
     */
    public void setRegnDtlsArray(int i, java.lang.String regnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGNDTLS$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(regnDtls);
        }
    }
    
    /**
     * Sets (as xml) array of all "RegnDtls" element
     */
    public void xsetRegnDtlsArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]regnDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(regnDtlsArray, REGNDTLS$4);
        }
    }
    
    /**
     * Sets (as xml) ith "RegnDtls" element
     */
    public void xsetRegnDtlsArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text regnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(REGNDTLS$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(regnDtls);
        }
    }
    
    /**
     * Inserts the value as the ith "RegnDtls" element
     */
    public void insertRegnDtls(int i, java.lang.String regnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(REGNDTLS$4, i);
            target.setStringValue(regnDtls);
        }
    }
    
    /**
     * Appends the value as the last "RegnDtls" element
     */
    public void addRegnDtls(java.lang.String regnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGNDTLS$4);
            target.setStringValue(regnDtls);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RegnDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewRegnDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(REGNDTLS$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RegnDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(REGNDTLS$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "RegnDtls" element
     */
    public void removeRegnDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGNDTLS$4, i);
        }
    }
    
    /**
     * Gets array of all "PtyCtctNrrtv" elements
     */
    public java.lang.String[] getPtyCtctNrrtvArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PTYCTCTNRRTV$6, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PtyCtctNrrtv" element
     */
    public java.lang.String getPtyCtctNrrtvArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PTYCTCTNRRTV$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PtyCtctNrrtv" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetPtyCtctNrrtvArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PTYCTCTNRRTV$6, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PtyCtctNrrtv" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetPtyCtctNrrtvArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(PTYCTCTNRRTV$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "PtyCtctNrrtv" element
     */
    public int sizeOfPtyCtctNrrtvArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PTYCTCTNRRTV$6);
        }
    }
    
    /**
     * Sets array of all "PtyCtctNrrtv" element
     */
    public void setPtyCtctNrrtvArray(java.lang.String[] ptyCtctNrrtvArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(ptyCtctNrrtvArray, PTYCTCTNRRTV$6);
        }
    }
    
    /**
     * Sets ith "PtyCtctNrrtv" element
     */
    public void setPtyCtctNrrtvArray(int i, java.lang.String ptyCtctNrrtv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PTYCTCTNRRTV$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(ptyCtctNrrtv);
        }
    }
    
    /**
     * Sets (as xml) array of all "PtyCtctNrrtv" element
     */
    public void xsetPtyCtctNrrtvArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]ptyCtctNrrtvArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(ptyCtctNrrtvArray, PTYCTCTNRRTV$6);
        }
    }
    
    /**
     * Sets (as xml) ith "PtyCtctNrrtv" element
     */
    public void xsetPtyCtctNrrtvArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text ptyCtctNrrtv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(PTYCTCTNRRTV$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(ptyCtctNrrtv);
        }
    }
    
    /**
     * Inserts the value as the ith "PtyCtctNrrtv" element
     */
    public void insertPtyCtctNrrtv(int i, java.lang.String ptyCtctNrrtv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PTYCTCTNRRTV$6, i);
            target.setStringValue(ptyCtctNrrtv);
        }
    }
    
    /**
     * Appends the value as the last "PtyCtctNrrtv" element
     */
    public void addPtyCtctNrrtv(java.lang.String ptyCtctNrrtv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PTYCTCTNRRTV$6);
            target.setStringValue(ptyCtctNrrtv);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PtyCtctNrrtv" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewPtyCtctNrrtv(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(PTYCTCTNRRTV$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PtyCtctNrrtv" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewPtyCtctNrrtv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(PTYCTCTNRRTV$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "PtyCtctNrrtv" element
     */
    public void removePtyCtctNrrtv(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PTYCTCTNRRTV$6, i);
        }
    }
    
    /**
     * Gets array of all "Dsclmr" elements
     */
    public java.lang.String[] getDsclmrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(DSCLMR$8, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Dsclmr" element
     */
    public java.lang.String getDsclmrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DSCLMR$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Dsclmr" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetDsclmrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(DSCLMR$8, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Dsclmr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetDsclmrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(DSCLMR$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "Dsclmr" element
     */
    public int sizeOfDsclmrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DSCLMR$8);
        }
    }
    
    /**
     * Sets array of all "Dsclmr" element
     */
    public void setDsclmrArray(java.lang.String[] dsclmrArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(dsclmrArray, DSCLMR$8);
        }
    }
    
    /**
     * Sets ith "Dsclmr" element
     */
    public void setDsclmrArray(int i, java.lang.String dsclmr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DSCLMR$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(dsclmr);
        }
    }
    
    /**
     * Sets (as xml) array of all "Dsclmr" element
     */
    public void xsetDsclmrArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]dsclmrArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(dsclmrArray, DSCLMR$8);
        }
    }
    
    /**
     * Sets (as xml) ith "Dsclmr" element
     */
    public void xsetDsclmrArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text dsclmr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(DSCLMR$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(dsclmr);
        }
    }
    
    /**
     * Inserts the value as the ith "Dsclmr" element
     */
    public void insertDsclmr(int i, java.lang.String dsclmr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(DSCLMR$8, i);
            target.setStringValue(dsclmr);
        }
    }
    
    /**
     * Appends the value as the last "Dsclmr" element
     */
    public void addDsclmr(java.lang.String dsclmr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DSCLMR$8);
            target.setStringValue(dsclmr);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Dsclmr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewDsclmr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(DSCLMR$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Dsclmr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewDsclmr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(DSCLMR$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "Dsclmr" element
     */
    public void removeDsclmr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DSCLMR$8, i);
        }
    }
    
    /**
     * Gets array of all "BsktOrIndxInf" elements
     */
    public java.lang.String[] getBsktOrIndxInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BSKTORINDXINF$10, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "BsktOrIndxInf" element
     */
    public java.lang.String getBsktOrIndxInfArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BSKTORINDXINF$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "BsktOrIndxInf" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetBsktOrIndxInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BSKTORINDXINF$10, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "BsktOrIndxInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetBsktOrIndxInfArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(BSKTORINDXINF$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "BsktOrIndxInf" element
     */
    public int sizeOfBsktOrIndxInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BSKTORINDXINF$10);
        }
    }
    
    /**
     * Sets array of all "BsktOrIndxInf" element
     */
    public void setBsktOrIndxInfArray(java.lang.String[] bsktOrIndxInfArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(bsktOrIndxInfArray, BSKTORINDXINF$10);
        }
    }
    
    /**
     * Sets ith "BsktOrIndxInf" element
     */
    public void setBsktOrIndxInfArray(int i, java.lang.String bsktOrIndxInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BSKTORINDXINF$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(bsktOrIndxInf);
        }
    }
    
    /**
     * Sets (as xml) array of all "BsktOrIndxInf" element
     */
    public void xsetBsktOrIndxInfArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]bsktOrIndxInfArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(bsktOrIndxInfArray, BSKTORINDXINF$10);
        }
    }
    
    /**
     * Sets (as xml) ith "BsktOrIndxInf" element
     */
    public void xsetBsktOrIndxInfArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text bsktOrIndxInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(BSKTORINDXINF$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(bsktOrIndxInf);
        }
    }
    
    /**
     * Inserts the value as the ith "BsktOrIndxInf" element
     */
    public void insertBsktOrIndxInf(int i, java.lang.String bsktOrIndxInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(BSKTORINDXINF$10, i);
            target.setStringValue(bsktOrIndxInf);
        }
    }
    
    /**
     * Appends the value as the last "BsktOrIndxInf" element
     */
    public void addBsktOrIndxInf(java.lang.String bsktOrIndxInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BSKTORINDXINF$10);
            target.setStringValue(bsktOrIndxInf);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BsktOrIndxInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewBsktOrIndxInf(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(BSKTORINDXINF$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BsktOrIndxInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewBsktOrIndxInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(BSKTORINDXINF$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "BsktOrIndxInf" element
     */
    public void removeBsktOrIndxInf(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BSKTORINDXINF$10, i);
        }
    }
}
