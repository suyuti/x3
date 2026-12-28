/*
 * XML Type:  CorporateActionNarrative13
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionNarrative13(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionNarrative13Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionNarrative13Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INFTOCMPLYWTH$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "InfToCmplyWth");
    private static final javax.xml.namespace.QName DLVRYDTLS$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "DlvryDtls");
    private static final javax.xml.namespace.QName FXINSTRSADDTLINF$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "FXInstrsAddtlInf");
    private static final javax.xml.namespace.QName DSCLMR$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Dsclmr");
    private static final javax.xml.namespace.QName INSTRADDTLINF$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "InstrAddtlInf");
    
    
    /**
     * Gets array of all "InfToCmplyWth" elements
     */
    public java.lang.String[] getInfToCmplyWthArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INFTOCMPLYWTH$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "InfToCmplyWth" element
     */
    public java.lang.String getInfToCmplyWthArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INFTOCMPLYWTH$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "InfToCmplyWth" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetInfToCmplyWthArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INFTOCMPLYWTH$0, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "InfToCmplyWth" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetInfToCmplyWthArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(INFTOCMPLYWTH$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "InfToCmplyWth" element
     */
    public int sizeOfInfToCmplyWthArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INFTOCMPLYWTH$0);
        }
    }
    
    /**
     * Sets array of all "InfToCmplyWth" element
     */
    public void setInfToCmplyWthArray(java.lang.String[] infToCmplyWthArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(infToCmplyWthArray, INFTOCMPLYWTH$0);
        }
    }
    
    /**
     * Sets ith "InfToCmplyWth" element
     */
    public void setInfToCmplyWthArray(int i, java.lang.String infToCmplyWth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INFTOCMPLYWTH$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(infToCmplyWth);
        }
    }
    
    /**
     * Sets (as xml) array of all "InfToCmplyWth" element
     */
    public void xsetInfToCmplyWthArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]infToCmplyWthArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(infToCmplyWthArray, INFTOCMPLYWTH$0);
        }
    }
    
    /**
     * Sets (as xml) ith "InfToCmplyWth" element
     */
    public void xsetInfToCmplyWthArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text infToCmplyWth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(INFTOCMPLYWTH$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(infToCmplyWth);
        }
    }
    
    /**
     * Inserts the value as the ith "InfToCmplyWth" element
     */
    public void insertInfToCmplyWth(int i, java.lang.String infToCmplyWth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INFTOCMPLYWTH$0, i);
            target.setStringValue(infToCmplyWth);
        }
    }
    
    /**
     * Appends the value as the last "InfToCmplyWth" element
     */
    public void addInfToCmplyWth(java.lang.String infToCmplyWth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INFTOCMPLYWTH$0);
            target.setStringValue(infToCmplyWth);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "InfToCmplyWth" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewInfToCmplyWth(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(INFTOCMPLYWTH$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "InfToCmplyWth" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewInfToCmplyWth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(INFTOCMPLYWTH$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "InfToCmplyWth" element
     */
    public void removeInfToCmplyWth(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INFTOCMPLYWTH$0, i);
        }
    }
    
    /**
     * Gets array of all "DlvryDtls" elements
     */
    public java.lang.String[] getDlvryDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(DLVRYDTLS$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "DlvryDtls" element
     */
    public java.lang.String getDlvryDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLVRYDTLS$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "DlvryDtls" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetDlvryDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(DLVRYDTLS$2, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "DlvryDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetDlvryDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(DLVRYDTLS$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "DlvryDtls" element
     */
    public int sizeOfDlvryDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DLVRYDTLS$2);
        }
    }
    
    /**
     * Sets array of all "DlvryDtls" element
     */
    public void setDlvryDtlsArray(java.lang.String[] dlvryDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(dlvryDtlsArray, DLVRYDTLS$2);
        }
    }
    
    /**
     * Sets ith "DlvryDtls" element
     */
    public void setDlvryDtlsArray(int i, java.lang.String dlvryDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLVRYDTLS$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(dlvryDtls);
        }
    }
    
    /**
     * Sets (as xml) array of all "DlvryDtls" element
     */
    public void xsetDlvryDtlsArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]dlvryDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(dlvryDtlsArray, DLVRYDTLS$2);
        }
    }
    
    /**
     * Sets (as xml) ith "DlvryDtls" element
     */
    public void xsetDlvryDtlsArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text dlvryDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(DLVRYDTLS$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(dlvryDtls);
        }
    }
    
    /**
     * Inserts the value as the ith "DlvryDtls" element
     */
    public void insertDlvryDtls(int i, java.lang.String dlvryDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(DLVRYDTLS$2, i);
            target.setStringValue(dlvryDtls);
        }
    }
    
    /**
     * Appends the value as the last "DlvryDtls" element
     */
    public void addDlvryDtls(java.lang.String dlvryDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DLVRYDTLS$2);
            target.setStringValue(dlvryDtls);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "DlvryDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewDlvryDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(DLVRYDTLS$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "DlvryDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewDlvryDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(DLVRYDTLS$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "DlvryDtls" element
     */
    public void removeDlvryDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DLVRYDTLS$2, i);
        }
    }
    
    /**
     * Gets array of all "FXInstrsAddtlInf" elements
     */
    public java.lang.String[] getFXInstrsAddtlInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FXINSTRSADDTLINF$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "FXInstrsAddtlInf" element
     */
    public java.lang.String getFXInstrsAddtlInfArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FXINSTRSADDTLINF$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "FXInstrsAddtlInf" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetFXInstrsAddtlInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FXINSTRSADDTLINF$4, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "FXInstrsAddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetFXInstrsAddtlInfArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(FXINSTRSADDTLINF$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "FXInstrsAddtlInf" element
     */
    public int sizeOfFXInstrsAddtlInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FXINSTRSADDTLINF$4);
        }
    }
    
    /**
     * Sets array of all "FXInstrsAddtlInf" element
     */
    public void setFXInstrsAddtlInfArray(java.lang.String[] fxInstrsAddtlInfArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fxInstrsAddtlInfArray, FXINSTRSADDTLINF$4);
        }
    }
    
    /**
     * Sets ith "FXInstrsAddtlInf" element
     */
    public void setFXInstrsAddtlInfArray(int i, java.lang.String fxInstrsAddtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FXINSTRSADDTLINF$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fxInstrsAddtlInf);
        }
    }
    
    /**
     * Sets (as xml) array of all "FXInstrsAddtlInf" element
     */
    public void xsetFXInstrsAddtlInfArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]fxInstrsAddtlInfArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fxInstrsAddtlInfArray, FXINSTRSADDTLINF$4);
        }
    }
    
    /**
     * Sets (as xml) ith "FXInstrsAddtlInf" element
     */
    public void xsetFXInstrsAddtlInfArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text fxInstrsAddtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(FXINSTRSADDTLINF$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(fxInstrsAddtlInf);
        }
    }
    
    /**
     * Inserts the value as the ith "FXInstrsAddtlInf" element
     */
    public void insertFXInstrsAddtlInf(int i, java.lang.String fxInstrsAddtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(FXINSTRSADDTLINF$4, i);
            target.setStringValue(fxInstrsAddtlInf);
        }
    }
    
    /**
     * Appends the value as the last "FXInstrsAddtlInf" element
     */
    public void addFXInstrsAddtlInf(java.lang.String fxInstrsAddtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FXINSTRSADDTLINF$4);
            target.setStringValue(fxInstrsAddtlInf);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FXInstrsAddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewFXInstrsAddtlInf(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(FXINSTRSADDTLINF$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FXInstrsAddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewFXInstrsAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(FXINSTRSADDTLINF$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "FXInstrsAddtlInf" element
     */
    public void removeFXInstrsAddtlInf(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FXINSTRSADDTLINF$4, i);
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
            get_store().find_all_element_users(DSCLMR$6, targetList);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DSCLMR$6, i);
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
            get_store().find_all_element_users(DSCLMR$6, targetList);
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
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(DSCLMR$6, i);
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
            return get_store().count_elements(DSCLMR$6);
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
            arraySetterHelper(dsclmrArray, DSCLMR$6);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DSCLMR$6, i);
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
            arraySetterHelper(dsclmrArray, DSCLMR$6);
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
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(DSCLMR$6, i);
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
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(DSCLMR$6, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DSCLMR$6);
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
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(DSCLMR$6, i);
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
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(DSCLMR$6);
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
            get_store().remove_element(DSCLMR$6, i);
        }
    }
    
    /**
     * Gets array of all "InstrAddtlInf" elements
     */
    public java.lang.String[] getInstrAddtlInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INSTRADDTLINF$8, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "InstrAddtlInf" element
     */
    public java.lang.String getInstrAddtlInfArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRADDTLINF$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "InstrAddtlInf" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] xgetInstrAddtlInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INSTRADDTLINF$8, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "InstrAddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetInstrAddtlInfArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(INSTRADDTLINF$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)target;
        }
    }
    
    /**
     * Returns number of "InstrAddtlInf" element
     */
    public int sizeOfInstrAddtlInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTRADDTLINF$8);
        }
    }
    
    /**
     * Sets array of all "InstrAddtlInf" element
     */
    public void setInstrAddtlInfArray(java.lang.String[] instrAddtlInfArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(instrAddtlInfArray, INSTRADDTLINF$8);
        }
    }
    
    /**
     * Sets ith "InstrAddtlInf" element
     */
    public void setInstrAddtlInfArray(int i, java.lang.String instrAddtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRADDTLINF$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(instrAddtlInf);
        }
    }
    
    /**
     * Sets (as xml) array of all "InstrAddtlInf" element
     */
    public void xsetInstrAddtlInfArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text[]instrAddtlInfArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(instrAddtlInfArray, INSTRADDTLINF$8);
        }
    }
    
    /**
     * Sets (as xml) ith "InstrAddtlInf" element
     */
    public void xsetInstrAddtlInfArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text instrAddtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().find_element_user(INSTRADDTLINF$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(instrAddtlInf);
        }
    }
    
    /**
     * Inserts the value as the ith "InstrAddtlInf" element
     */
    public void insertInstrAddtlInf(int i, java.lang.String instrAddtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INSTRADDTLINF$8, i);
            target.setStringValue(instrAddtlInf);
        }
    }
    
    /**
     * Appends the value as the last "InstrAddtlInf" element
     */
    public void addInstrAddtlInf(java.lang.String instrAddtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTRADDTLINF$8);
            target.setStringValue(instrAddtlInf);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "InstrAddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text insertNewInstrAddtlInf(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().insert_element_user(INSTRADDTLINF$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "InstrAddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text addNewInstrAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text)get_store().add_element_user(INSTRADDTLINF$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "InstrAddtlInf" element
     */
    public void removeInstrAddtlInf(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTRADDTLINF$8, i);
        }
    }
}
