/*
 * XML Type:  SecuritiesTradeDetails21
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML SecuritiesTradeDetails21(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class SecuritiesTradeDetails21Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesTradeDetails21Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRADID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TradId");
    private static final javax.xml.namespace.QName COLLTXID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "CollTxId");
    private static final javax.xml.namespace.QName ACCTOWNRTXID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "AcctOwnrTxId");
    private static final javax.xml.namespace.QName PRCRTXID$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "PrcrTxId");
    private static final javax.xml.namespace.QName PLCOFTRAD$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "PlcOfTrad");
    private static final javax.xml.namespace.QName PLCOFCLR$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "PlcOfClr");
    private static final javax.xml.namespace.QName TRADDT$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TradDt");
    private static final javax.xml.namespace.QName STTLMDT$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SttlmDt");
    private static final javax.xml.namespace.QName DEALPRIC$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "DealPric");
    private static final javax.xml.namespace.QName NBOFDAYSACRD$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "NbOfDaysAcrd");
    private static final javax.xml.namespace.QName TRADTXCOND$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TradTxCond");
    private static final javax.xml.namespace.QName TPOFPRIC$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TpOfPric");
    
    
    /**
     * Gets array of all "TradId" elements
     */
    public java.lang.String[] getTradIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRADID$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "TradId" element
     */
    public java.lang.String getTradIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "TradId" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[] xgetTradIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRADID$0, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[] result = new tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "TradId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text xgetTradIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(TRADID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)target;
        }
    }
    
    /**
     * Returns number of "TradId" element
     */
    public int sizeOfTradIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRADID$0);
        }
    }
    
    /**
     * Sets array of all "TradId" element
     */
    public void setTradIdArray(java.lang.String[] tradIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(tradIdArray, TRADID$0);
        }
    }
    
    /**
     * Sets ith "TradId" element
     */
    public void setTradIdArray(int i, java.lang.String tradId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(tradId);
        }
    }
    
    /**
     * Sets (as xml) array of all "TradId" element
     */
    public void xsetTradIdArray(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[]tradIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(tradIdArray, TRADID$0);
        }
    }
    
    /**
     * Sets (as xml) ith "TradId" element
     */
    public void xsetTradIdArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text tradId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(TRADID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(tradId);
        }
    }
    
    /**
     * Inserts the value as the ith "TradId" element
     */
    public void insertTradId(int i, java.lang.String tradId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(TRADID$0, i);
            target.setStringValue(tradId);
        }
    }
    
    /**
     * Appends the value as the last "TradId" element
     */
    public void addTradId(java.lang.String tradId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRADID$0);
            target.setStringValue(tradId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TradId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text insertNewTradId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().insert_element_user(TRADID$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text addNewTradId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(TRADID$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "TradId" element
     */
    public void removeTradId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRADID$0, i);
        }
    }
    
    /**
     * Gets array of all "CollTxId" elements
     */
    public java.lang.String[] getCollTxIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COLLTXID$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CollTxId" element
     */
    public java.lang.String getCollTxIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLTXID$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CollTxId" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[] xgetCollTxIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COLLTXID$2, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[] result = new tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CollTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text xgetCollTxIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(COLLTXID$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)target;
        }
    }
    
    /**
     * Returns number of "CollTxId" element
     */
    public int sizeOfCollTxIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLTXID$2);
        }
    }
    
    /**
     * Sets array of all "CollTxId" element
     */
    public void setCollTxIdArray(java.lang.String[] collTxIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(collTxIdArray, COLLTXID$2);
        }
    }
    
    /**
     * Sets ith "CollTxId" element
     */
    public void setCollTxIdArray(int i, java.lang.String collTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLTXID$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(collTxId);
        }
    }
    
    /**
     * Sets (as xml) array of all "CollTxId" element
     */
    public void xsetCollTxIdArray(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[]collTxIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(collTxIdArray, COLLTXID$2);
        }
    }
    
    /**
     * Sets (as xml) ith "CollTxId" element
     */
    public void xsetCollTxIdArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text collTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(COLLTXID$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(collTxId);
        }
    }
    
    /**
     * Inserts the value as the ith "CollTxId" element
     */
    public void insertCollTxId(int i, java.lang.String collTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(COLLTXID$2, i);
            target.setStringValue(collTxId);
        }
    }
    
    /**
     * Appends the value as the last "CollTxId" element
     */
    public void addCollTxId(java.lang.String collTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COLLTXID$2);
            target.setStringValue(collTxId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CollTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text insertNewCollTxId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().insert_element_user(COLLTXID$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CollTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text addNewCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(COLLTXID$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "CollTxId" element
     */
    public void removeCollTxId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLTXID$2, i);
        }
    }
    
    /**
     * Gets array of all "AcctOwnrTxId" elements
     */
    public java.lang.String[] getAcctOwnrTxIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTOWNRTXID$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "AcctOwnrTxId" element
     */
    public java.lang.String getAcctOwnrTxIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTOWNRTXID$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "AcctOwnrTxId" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[] xgetAcctOwnrTxIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTOWNRTXID$4, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[] result = new tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AcctOwnrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text xgetAcctOwnrTxIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ACCTOWNRTXID$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)target;
        }
    }
    
    /**
     * Returns number of "AcctOwnrTxId" element
     */
    public int sizeOfAcctOwnrTxIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTOWNRTXID$4);
        }
    }
    
    /**
     * Sets array of all "AcctOwnrTxId" element
     */
    public void setAcctOwnrTxIdArray(java.lang.String[] acctOwnrTxIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(acctOwnrTxIdArray, ACCTOWNRTXID$4);
        }
    }
    
    /**
     * Sets ith "AcctOwnrTxId" element
     */
    public void setAcctOwnrTxIdArray(int i, java.lang.String acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTOWNRTXID$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(acctOwnrTxId);
        }
    }
    
    /**
     * Sets (as xml) array of all "AcctOwnrTxId" element
     */
    public void xsetAcctOwnrTxIdArray(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text[]acctOwnrTxIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(acctOwnrTxIdArray, ACCTOWNRTXID$4);
        }
    }
    
    /**
     * Sets (as xml) ith "AcctOwnrTxId" element
     */
    public void xsetAcctOwnrTxIdArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ACCTOWNRTXID$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(acctOwnrTxId);
        }
    }
    
    /**
     * Inserts the value as the ith "AcctOwnrTxId" element
     */
    public void insertAcctOwnrTxId(int i, java.lang.String acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ACCTOWNRTXID$4, i);
            target.setStringValue(acctOwnrTxId);
        }
    }
    
    /**
     * Appends the value as the last "AcctOwnrTxId" element
     */
    public void addAcctOwnrTxId(java.lang.String acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTOWNRTXID$4);
            target.setStringValue(acctOwnrTxId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctOwnrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text insertNewAcctOwnrTxId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().insert_element_user(ACCTOWNRTXID$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctOwnrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text addNewAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(ACCTOWNRTXID$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctOwnrTxId" element
     */
    public void removeAcctOwnrTxId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTOWNRTXID$4, i);
        }
    }
    
    /**
     * Gets the "PrcrTxId" element
     */
    public java.lang.String getPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCRTXID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrcrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text xgetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRCRTXID$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrcrTxId" element
     */
    public boolean isSetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCRTXID$6) != 0;
        }
    }
    
    /**
     * Sets the "PrcrTxId" element
     */
    public void setPrcrTxId(java.lang.String prcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCRTXID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRCRTXID$6);
            }
            target.setStringValue(prcrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "PrcrTxId" element
     */
    public void xsetPrcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text prcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRCRTXID$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(PRCRTXID$6);
            }
            target.set(prcrTxId);
        }
    }
    
    /**
     * Unsets the "PrcrTxId" element
     */
    public void unsetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCRTXID$6, 0);
        }
    }
    
    /**
     * Gets the "PlcOfTrad" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8 getPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8)get_store().find_element_user(PLCOFTRAD$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PlcOfTrad" element
     */
    public boolean isSetPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PLCOFTRAD$8) != 0;
        }
    }
    
    /**
     * Sets the "PlcOfTrad" element
     */
    public void setPlcOfTrad(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8 plcOfTrad)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8)get_store().find_element_user(PLCOFTRAD$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8)get_store().add_element_user(PLCOFTRAD$8);
            }
            target.set(plcOfTrad);
        }
    }
    
    /**
     * Appends and returns a new empty "PlcOfTrad" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8 addNewPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketIdentification8)get_store().add_element_user(PLCOFTRAD$8);
            return target;
        }
    }
    
    /**
     * Unsets the "PlcOfTrad" element
     */
    public void unsetPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PLCOFTRAD$8, 0);
        }
    }
    
    /**
     * Gets the "PlcOfClr" element
     */
    public java.lang.String getPlcOfClr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCOFCLR$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PlcOfClr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AnyBICIdentifier xgetPlcOfClr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AnyBICIdentifier)get_store().find_element_user(PLCOFCLR$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "PlcOfClr" element
     */
    public boolean isSetPlcOfClr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PLCOFCLR$10) != 0;
        }
    }
    
    /**
     * Sets the "PlcOfClr" element
     */
    public void setPlcOfClr(java.lang.String plcOfClr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCOFCLR$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCOFCLR$10);
            }
            target.setStringValue(plcOfClr);
        }
    }
    
    /**
     * Sets (as xml) the "PlcOfClr" element
     */
    public void xsetPlcOfClr(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AnyBICIdentifier plcOfClr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AnyBICIdentifier)get_store().find_element_user(PLCOFCLR$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AnyBICIdentifier)get_store().add_element_user(PLCOFCLR$10);
            }
            target.set(plcOfClr);
        }
    }
    
    /**
     * Unsets the "PlcOfClr" element
     */
    public void unsetPlcOfClr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PLCOFCLR$10, 0);
        }
    }
    
    /**
     * Gets the "TradDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice getTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice)get_store().find_element_user(TRADDT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TradDt" element
     */
    public boolean isSetTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRADDT$12) != 0;
        }
    }
    
    /**
     * Sets the "TradDt" element
     */
    public void setTradDt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice tradDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice)get_store().find_element_user(TRADDT$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice)get_store().add_element_user(TRADDT$12);
            }
            target.set(tradDt);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice addNewTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeDate2Choice)get_store().add_element_user(TRADDT$12);
            return target;
        }
    }
    
    /**
     * Unsets the "TradDt" element
     */
    public void unsetTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRADDT$12, 0);
        }
    }
    
    /**
     * Gets the "SttlmDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice getSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice)get_store().find_element_user(STTLMDT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SttlmDt" element
     */
    public void setSttlmDt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice sttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice)get_store().find_element_user(STTLMDT$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice)get_store().add_element_user(STTLMDT$14);
            }
            target.set(sttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice addNewSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDate4Choice)get_store().add_element_user(STTLMDT$14);
            return target;
        }
    }
    
    /**
     * Gets the "DealPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3 getDealPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3)get_store().find_element_user(DEALPRIC$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DealPric" element
     */
    public boolean isSetDealPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEALPRIC$16) != 0;
        }
    }
    
    /**
     * Sets the "DealPric" element
     */
    public void setDealPric(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3 dealPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3)get_store().find_element_user(DEALPRIC$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3)get_store().add_element_user(DEALPRIC$16);
            }
            target.set(dealPric);
        }
    }
    
    /**
     * Appends and returns a new empty "DealPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3 addNewDealPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Price3)get_store().add_element_user(DEALPRIC$16);
            return target;
        }
    }
    
    /**
     * Unsets the "DealPric" element
     */
    public void unsetDealPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEALPRIC$16, 0);
        }
    }
    
    /**
     * Gets the "NbOfDaysAcrd" element
     */
    public int getNbOfDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NBOFDAYSACRD$18, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "NbOfDaysAcrd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Max3Number xgetNbOfDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Max3Number target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Max3Number)get_store().find_element_user(NBOFDAYSACRD$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "NbOfDaysAcrd" element
     */
    public boolean isSetNbOfDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NBOFDAYSACRD$18) != 0;
        }
    }
    
    /**
     * Sets the "NbOfDaysAcrd" element
     */
    public void setNbOfDaysAcrd(int nbOfDaysAcrd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NBOFDAYSACRD$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NBOFDAYSACRD$18);
            }
            target.setIntValue(nbOfDaysAcrd);
        }
    }
    
    /**
     * Sets (as xml) the "NbOfDaysAcrd" element
     */
    public void xsetNbOfDaysAcrd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Max3Number nbOfDaysAcrd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Max3Number target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Max3Number)get_store().find_element_user(NBOFDAYSACRD$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Max3Number)get_store().add_element_user(NBOFDAYSACRD$18);
            }
            target.set(nbOfDaysAcrd);
        }
    }
    
    /**
     * Unsets the "NbOfDaysAcrd" element
     */
    public void unsetNbOfDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NBOFDAYSACRD$18, 0);
        }
    }
    
    /**
     * Gets array of all "TradTxCond" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice[] getTradTxCondArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRADTXCOND$20, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice[] result = new tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "TradTxCond" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice getTradTxCondArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice)get_store().find_element_user(TRADTXCOND$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "TradTxCond" element
     */
    public int sizeOfTradTxCondArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRADTXCOND$20);
        }
    }
    
    /**
     * Sets array of all "TradTxCond" element
     */
    public void setTradTxCondArray(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice[] tradTxCondArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(tradTxCondArray, TRADTXCOND$20);
        }
    }
    
    /**
     * Sets ith "TradTxCond" element
     */
    public void setTradTxCondArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice tradTxCond)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice)get_store().find_element_user(TRADTXCOND$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(tradTxCond);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TradTxCond" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice insertNewTradTxCond(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice)get_store().insert_element_user(TRADTXCOND$20, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradTxCond" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice addNewTradTxCond()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TradeTransactionCondition2Choice)get_store().add_element_user(TRADTXCOND$20);
            return target;
        }
    }
    
    /**
     * Removes the ith "TradTxCond" element
     */
    public void removeTradTxCond(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRADTXCOND$20, i);
        }
    }
    
    /**
     * Gets the "TpOfPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice getTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice)get_store().find_element_user(TPOFPRIC$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TpOfPric" element
     */
    public boolean isSetTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TPOFPRIC$22) != 0;
        }
    }
    
    /**
     * Sets the "TpOfPric" element
     */
    public void setTpOfPric(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice tpOfPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice)get_store().find_element_user(TPOFPRIC$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice)get_store().add_element_user(TPOFPRIC$22);
            }
            target.set(tpOfPric);
        }
    }
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice addNewTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TypeOfPrice5Choice)get_store().add_element_user(TPOFPRIC$22);
            return target;
        }
    }
    
    /**
     * Unsets the "TpOfPric" element
     */
    public void unsetTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TPOFPRIC$22, 0);
        }
    }
}
