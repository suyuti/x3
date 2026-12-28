/*
 * XML Type:  TransactionDetails47
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML TransactionDetails47(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class TransactionDetails47Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47
{
    private static final long serialVersionUID = 1L;
    
    public TransactionDetails47Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRADID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "TradId");
    private static final javax.xml.namespace.QName POOLID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "PoolId");
    private static final javax.xml.namespace.QName CORPACTNEVTID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "CorpActnEvtId");
    private static final javax.xml.namespace.QName TRPTYAGTCOLLTXID$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "TrptyAgtCollTxId");
    private static final javax.xml.namespace.QName CLNTTRPTYCOLLTXID$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "ClntTrptyCollTxId");
    private static final javax.xml.namespace.QName ACCTOWNR$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SfkpgAcct");
    private static final javax.xml.namespace.QName SFKPGPLC$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SfkpgPlc");
    private static final javax.xml.namespace.QName PLCOFTRAD$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "PlcOfTrad");
    private static final javax.xml.namespace.QName PLCOFCLR$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "PlcOfClr");
    private static final javax.xml.namespace.QName FININSTRMID$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "FinInstrmId");
    private static final javax.xml.namespace.QName STTLMQTY$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SttlmQty");
    private static final javax.xml.namespace.QName STTLMAMT$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SttlmAmt");
    private static final javax.xml.namespace.QName LATEDLVRYDT$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "LateDlvryDt");
    private static final javax.xml.namespace.QName XPCTDSTTLMDT$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "XpctdSttlmDt");
    private static final javax.xml.namespace.QName XPCTDVALDT$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "XpctdValDt");
    private static final javax.xml.namespace.QName STTLMDT$32 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SttlmDt");
    private static final javax.xml.namespace.QName TRADDT$34 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "TradDt");
    private static final javax.xml.namespace.QName SCTIESMVMNTTP$36 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SctiesMvmntTp");
    private static final javax.xml.namespace.QName PMT$38 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Pmt");
    private static final javax.xml.namespace.QName STTLMPARAMS$40 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SttlmParams");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$42 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$44 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName INVSTR$46 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Invstr");
    private static final javax.xml.namespace.QName QLFDFRGNINTRMY$48 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "QlfdFrgnIntrmy");
    private static final javax.xml.namespace.QName STTLMINSTRPRCGADDTLDTLS$50 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SttlmInstrPrcgAddtlDtls");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text[] xgetTradIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRADID$0, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text[] result = new tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "TradId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetTradIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(TRADID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)target;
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
    public void xsetTradIdArray(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text[]tradIdArray)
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
    public void xsetTradIdArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text tradId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(TRADID$0, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text insertNewTradId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().insert_element_user(TRADID$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text addNewTradId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().add_element_user(TRADID$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(POOLID$2, 0);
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
    public void xsetPoolId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text poolId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(POOLID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().add_element_user(POOLID$2);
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
     * Gets the "CorpActnEvtId" element
     */
    public java.lang.String getCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNEVTID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CorpActnEvtId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(CORPACTNEVTID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CorpActnEvtId" element
     */
    public boolean isSetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPACTNEVTID$4) != 0;
        }
    }
    
    /**
     * Sets the "CorpActnEvtId" element
     */
    public void setCorpActnEvtId(java.lang.String corpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNEVTID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORPACTNEVTID$4);
            }
            target.setStringValue(corpActnEvtId);
        }
    }
    
    /**
     * Sets (as xml) the "CorpActnEvtId" element
     */
    public void xsetCorpActnEvtId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text corpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(CORPACTNEVTID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().add_element_user(CORPACTNEVTID$4);
            }
            target.set(corpActnEvtId);
        }
    }
    
    /**
     * Unsets the "CorpActnEvtId" element
     */
    public void unsetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPACTNEVTID$4, 0);
        }
    }
    
    /**
     * Gets the "TrptyAgtCollTxId" element
     */
    public java.lang.String getTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrptyAgtCollTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrptyAgtCollTxId" element
     */
    public boolean isSetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRPTYAGTCOLLTXID$6) != 0;
        }
    }
    
    /**
     * Sets the "TrptyAgtCollTxId" element
     */
    public void setTrptyAgtCollTxId(java.lang.String trptyAgtCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRPTYAGTCOLLTXID$6);
            }
            target.setStringValue(trptyAgtCollTxId);
        }
    }
    
    /**
     * Sets (as xml) the "TrptyAgtCollTxId" element
     */
    public void xsetTrptyAgtCollTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text trptyAgtCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().add_element_user(TRPTYAGTCOLLTXID$6);
            }
            target.set(trptyAgtCollTxId);
        }
    }
    
    /**
     * Unsets the "TrptyAgtCollTxId" element
     */
    public void unsetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRPTYAGTCOLLTXID$6, 0);
        }
    }
    
    /**
     * Gets the "ClntTrptyCollTxId" element
     */
    public java.lang.String getClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClntTrptyCollTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClntTrptyCollTxId" element
     */
    public boolean isSetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLNTTRPTYCOLLTXID$8) != 0;
        }
    }
    
    /**
     * Sets the "ClntTrptyCollTxId" element
     */
    public void setClntTrptyCollTxId(java.lang.String clntTrptyCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLNTTRPTYCOLLTXID$8);
            }
            target.setStringValue(clntTrptyCollTxId);
        }
    }
    
    /**
     * Sets (as xml) the "ClntTrptyCollTxId" element
     */
    public void xsetClntTrptyCollTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text clntTrptyCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text)get_store().add_element_user(CLNTTRPTYCOLLTXID$8);
            }
            target.set(clntTrptyCollTxId);
        }
    }
    
    /**
     * Unsets the "ClntTrptyCollTxId" element
     */
    public void unsetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLNTTRPTYCOLLTXID$8, 0);
        }
    }
    
    /**
     * Gets the "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctOwnr" element
     */
    public boolean isSetAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTOWNR$10) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnr" element
     */
    public void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$10);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$10);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctOwnr" element
     */
    public void unsetAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTOWNR$10, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SfkpgAcct" element
     */
    public void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$12);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$12);
            return target;
        }
    }
    
    /**
     * Gets the "SfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice)get_store().find_element_user(SFKPGPLC$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SfkpgPlc" element
     */
    public boolean isSetSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SFKPGPLC$14) != 0;
        }
    }
    
    /**
     * Sets the "SfkpgPlc" element
     */
    public void setSfkpgPlc(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice sfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice)get_store().find_element_user(SFKPGPLC$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice)get_store().add_element_user(SFKPGPLC$14);
            }
            target.set(sfkpgPlc);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice addNewSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice)get_store().add_element_user(SFKPGPLC$14);
            return target;
        }
    }
    
    /**
     * Unsets the "SfkpgPlc" element
     */
    public void unsetSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SFKPGPLC$14, 0);
        }
    }
    
    /**
     * Gets the "PlcOfTrad" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8 getPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8)get_store().find_element_user(PLCOFTRAD$16, 0);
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
            return get_store().count_elements(PLCOFTRAD$16) != 0;
        }
    }
    
    /**
     * Sets the "PlcOfTrad" element
     */
    public void setPlcOfTrad(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8 plcOfTrad)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8)get_store().find_element_user(PLCOFTRAD$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8)get_store().add_element_user(PLCOFTRAD$16);
            }
            target.set(plcOfTrad);
        }
    }
    
    /**
     * Appends and returns a new empty "PlcOfTrad" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8 addNewPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8)get_store().add_element_user(PLCOFTRAD$16);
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
            get_store().remove_element(PLCOFTRAD$16, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCOFCLR$18, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AnyBICIdentifier xgetPlcOfClr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AnyBICIdentifier)get_store().find_element_user(PLCOFCLR$18, 0);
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
            return get_store().count_elements(PLCOFCLR$18) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCOFCLR$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCOFCLR$18);
            }
            target.setStringValue(plcOfClr);
        }
    }
    
    /**
     * Sets (as xml) the "PlcOfClr" element
     */
    public void xsetPlcOfClr(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AnyBICIdentifier plcOfClr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AnyBICIdentifier)get_store().find_element_user(PLCOFCLR$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AnyBICIdentifier)get_store().add_element_user(PLCOFCLR$18);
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
            get_store().remove_element(PLCOFCLR$18, 0);
        }
    }
    
    /**
     * Gets the "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15)get_store().find_element_user(FININSTRMID$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FinInstrmId" element
     */
    public void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15)get_store().find_element_user(FININSTRMID$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15)get_store().add_element_user(FININSTRMID$20);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15)get_store().add_element_user(FININSTRMID$20);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice getSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice)get_store().find_element_user(STTLMQTY$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SttlmQty" element
     */
    public void setSttlmQty(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice sttlmQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice)get_store().find_element_user(STTLMQTY$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice)get_store().add_element_user(STTLMQTY$22);
            }
            target.set(sttlmQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice addNewSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice)get_store().add_element_user(STTLMQTY$22);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12)get_store().find_element_user(STTLMAMT$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttlmAmt" element
     */
    public boolean isSetSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMAMT$24) != 0;
        }
    }
    
    /**
     * Sets the "SttlmAmt" element
     */
    public void setSttlmAmt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12)get_store().find_element_user(STTLMAMT$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12)get_store().add_element_user(STTLMAMT$24);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12)get_store().add_element_user(STTLMAMT$24);
            return target;
        }
    }
    
    /**
     * Unsets the "SttlmAmt" element
     */
    public void unsetSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMAMT$24, 0);
        }
    }
    
    /**
     * Gets the "LateDlvryDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice getLateDlvryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().find_element_user(LATEDLVRYDT$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LateDlvryDt" element
     */
    public boolean isSetLateDlvryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LATEDLVRYDT$26) != 0;
        }
    }
    
    /**
     * Sets the "LateDlvryDt" element
     */
    public void setLateDlvryDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice lateDlvryDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().find_element_user(LATEDLVRYDT$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().add_element_user(LATEDLVRYDT$26);
            }
            target.set(lateDlvryDt);
        }
    }
    
    /**
     * Appends and returns a new empty "LateDlvryDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice addNewLateDlvryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().add_element_user(LATEDLVRYDT$26);
            return target;
        }
    }
    
    /**
     * Unsets the "LateDlvryDt" element
     */
    public void unsetLateDlvryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LATEDLVRYDT$26, 0);
        }
    }
    
    /**
     * Gets the "XpctdSttlmDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice getXpctdSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().find_element_user(XPCTDSTTLMDT$28, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "XpctdSttlmDt" element
     */
    public boolean isSetXpctdSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(XPCTDSTTLMDT$28) != 0;
        }
    }
    
    /**
     * Sets the "XpctdSttlmDt" element
     */
    public void setXpctdSttlmDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice xpctdSttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().find_element_user(XPCTDSTTLMDT$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().add_element_user(XPCTDSTTLMDT$28);
            }
            target.set(xpctdSttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "XpctdSttlmDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice addNewXpctdSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().add_element_user(XPCTDSTTLMDT$28);
            return target;
        }
    }
    
    /**
     * Unsets the "XpctdSttlmDt" element
     */
    public void unsetXpctdSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(XPCTDSTTLMDT$28, 0);
        }
    }
    
    /**
     * Gets the "XpctdValDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice getXpctdValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().find_element_user(XPCTDVALDT$30, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "XpctdValDt" element
     */
    public boolean isSetXpctdValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(XPCTDVALDT$30) != 0;
        }
    }
    
    /**
     * Sets the "XpctdValDt" element
     */
    public void setXpctdValDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice xpctdValDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().find_element_user(XPCTDVALDT$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().add_element_user(XPCTDVALDT$30);
            }
            target.set(xpctdValDt);
        }
    }
    
    /**
     * Appends and returns a new empty "XpctdValDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice addNewXpctdValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice)get_store().add_element_user(XPCTDVALDT$30);
            return target;
        }
    }
    
    /**
     * Unsets the "XpctdValDt" element
     */
    public void unsetXpctdValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(XPCTDVALDT$30, 0);
        }
    }
    
    /**
     * Gets the "SttlmDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice getSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice)get_store().find_element_user(STTLMDT$32, 0);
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
    public void setSttlmDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice sttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice)get_store().find_element_user(STTLMDT$32, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice)get_store().add_element_user(STTLMDT$32);
            }
            target.set(sttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice addNewSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice)get_store().add_element_user(STTLMDT$32);
            return target;
        }
    }
    
    /**
     * Gets the "TradDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice getTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice)get_store().find_element_user(TRADDT$34, 0);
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
            return get_store().count_elements(TRADDT$34) != 0;
        }
    }
    
    /**
     * Sets the "TradDt" element
     */
    public void setTradDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice tradDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice)get_store().find_element_user(TRADDT$34, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice)get_store().add_element_user(TRADDT$34);
            }
            target.set(tradDt);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice addNewTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice)get_store().add_element_user(TRADDT$34);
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
            get_store().remove_element(TRADDT$34, 0);
        }
    }
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code.Enum getSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$36, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code xgetSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$36, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    public void setSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code.Enum sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESMVMNTTP$36);
            }
            target.setEnumValue(sctiesMvmntTp);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    public void xsetSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$36, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code)get_store().add_element_user(SCTIESMVMNTTP$36);
            }
            target.set(sctiesMvmntTp);
        }
    }
    
    /**
     * Gets the "Pmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code.Enum getPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$38, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code xgetPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code)get_store().find_element_user(PMT$38, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Pmt" element
     */
    public void setPmt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code.Enum pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMT$38);
            }
            target.setEnumValue(pmt);
        }
    }
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    public void xsetPmt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code)get_store().find_element_user(PMT$38, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code)get_store().add_element_user(PMT$38);
            }
            target.set(pmt);
        }
    }
    
    /**
     * Gets the "SttlmParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53 getSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53)get_store().find_element_user(STTLMPARAMS$40, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SttlmParams" element
     */
    public void setSttlmParams(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53 sttlmParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53)get_store().find_element_user(STTLMPARAMS$40, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53)get_store().add_element_user(STTLMPARAMS$40);
            }
            target.set(sttlmParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53 addNewSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53)get_store().add_element_user(STTLMPARAMS$40);
            return target;
        }
    }
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21)get_store().find_element_user(RCVGSTTLMPTIES$42, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    public boolean isSetRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RCVGSTTLMPTIES$42) != 0;
        }
    }
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    public void setRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21)get_store().find_element_user(RCVGSTTLMPTIES$42, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21)get_store().add_element_user(RCVGSTTLMPTIES$42);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21)get_store().add_element_user(RCVGSTTLMPTIES$42);
            return target;
        }
    }
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    public void unsetRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RCVGSTTLMPTIES$42, 0);
        }
    }
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21)get_store().find_element_user(DLVRGSTTLMPTIES$44, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    public boolean isSetDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DLVRGSTTLMPTIES$44) != 0;
        }
    }
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    public void setDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21)get_store().find_element_user(DLVRGSTTLMPTIES$44, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21)get_store().add_element_user(DLVRGSTTLMPTIES$44);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21)get_store().add_element_user(DLVRGSTTLMPTIES$44);
            return target;
        }
    }
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    public void unsetDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DLVRGSTTLMPTIES$44, 0);
        }
    }
    
    /**
     * Gets the "Invstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice getInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice)get_store().find_element_user(INVSTR$46, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Invstr" element
     */
    public boolean isSetInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INVSTR$46) != 0;
        }
    }
    
    /**
     * Sets the "Invstr" element
     */
    public void setInvstr(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice invstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice)get_store().find_element_user(INVSTR$46, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice)get_store().add_element_user(INVSTR$46);
            }
            target.set(invstr);
        }
    }
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice addNewInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice)get_store().add_element_user(INVSTR$46);
            return target;
        }
    }
    
    /**
     * Unsets the "Invstr" element
     */
    public void unsetInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INVSTR$46, 0);
        }
    }
    
    /**
     * Gets the "QlfdFrgnIntrmy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice getQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice)get_store().find_element_user(QLFDFRGNINTRMY$48, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "QlfdFrgnIntrmy" element
     */
    public boolean isSetQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QLFDFRGNINTRMY$48) != 0;
        }
    }
    
    /**
     * Sets the "QlfdFrgnIntrmy" element
     */
    public void setQlfdFrgnIntrmy(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice qlfdFrgnIntrmy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice)get_store().find_element_user(QLFDFRGNINTRMY$48, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice)get_store().add_element_user(QLFDFRGNINTRMY$48);
            }
            target.set(qlfdFrgnIntrmy);
        }
    }
    
    /**
     * Appends and returns a new empty "QlfdFrgnIntrmy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice addNewQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice)get_store().add_element_user(QLFDFRGNINTRMY$48);
            return target;
        }
    }
    
    /**
     * Unsets the "QlfdFrgnIntrmy" element
     */
    public void unsetQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QLFDFRGNINTRMY$48, 0);
        }
    }
    
    /**
     * Gets the "SttlmInstrPrcgAddtlDtls" element
     */
    public java.lang.String getSttlmInstrPrcgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$50, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SttlmInstrPrcgAddtlDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax350Text xgetSttlmInstrPrcgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax350Text)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "SttlmInstrPrcgAddtlDtls" element
     */
    public boolean isSetSttlmInstrPrcgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMINSTRPRCGADDTLDTLS$50) != 0;
        }
    }
    
    /**
     * Sets the "SttlmInstrPrcgAddtlDtls" element
     */
    public void setSttlmInstrPrcgAddtlDtls(java.lang.String sttlmInstrPrcgAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STTLMINSTRPRCGADDTLDTLS$50);
            }
            target.setStringValue(sttlmInstrPrcgAddtlDtls);
        }
    }
    
    /**
     * Sets (as xml) the "SttlmInstrPrcgAddtlDtls" element
     */
    public void xsetSttlmInstrPrcgAddtlDtls(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax350Text sttlmInstrPrcgAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax350Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax350Text)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$50, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax350Text)get_store().add_element_user(STTLMINSTRPRCGADDTLDTLS$50);
            }
            target.set(sttlmInstrPrcgAddtlDtls);
        }
    }
    
    /**
     * Unsets the "SttlmInstrPrcgAddtlDtls" element
     */
    public void unsetSttlmInstrPrcgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMINSTRPRCGADDTLDTLS$50, 0);
        }
    }
}
