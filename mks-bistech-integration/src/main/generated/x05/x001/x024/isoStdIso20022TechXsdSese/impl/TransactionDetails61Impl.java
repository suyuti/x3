/*
 * XML Type:  TransactionDetails61
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML TransactionDetails61(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class TransactionDetails61Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61
{
    private static final long serialVersionUID = 1L;
    
    public TransactionDetails61Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRADID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "TradId");
    private static final javax.xml.namespace.QName POOLID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "PoolId");
    private static final javax.xml.namespace.QName CORPACTNEVTID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "CorpActnEvtId");
    private static final javax.xml.namespace.QName TRPTYAGTCOLLTXID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "TrptyAgtCollTxId");
    private static final javax.xml.namespace.QName CLNTTRPTYCOLLTXID$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "ClntTrptyCollTxId");
    private static final javax.xml.namespace.QName CLNTCOLLINSTRID$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "ClntCollInstrId");
    private static final javax.xml.namespace.QName TRPTYCOLLINSTRID$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "TrptyCollInstrId");
    private static final javax.xml.namespace.QName ACCTOWNR$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SfkpgAcct");
    private static final javax.xml.namespace.QName SFKPGPLC$18 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SfkpgPlc");
    private static final javax.xml.namespace.QName PLCOFTRAD$20 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "PlcOfTrad");
    private static final javax.xml.namespace.QName PLCOFCLR$22 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "PlcOfClr");
    private static final javax.xml.namespace.QName FININSTRMID$24 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "FinInstrmId");
    private static final javax.xml.namespace.QName STTLMQTY$26 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SttlmQty");
    private static final javax.xml.namespace.QName STTLMAMT$28 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SttlmAmt");
    private static final javax.xml.namespace.QName LATEDLVRYDT$30 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "LateDlvryDt");
    private static final javax.xml.namespace.QName XPCTDSTTLMDT$32 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "XpctdSttlmDt");
    private static final javax.xml.namespace.QName XPCTDVALDT$34 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "XpctdValDt");
    private static final javax.xml.namespace.QName STTLMDT$36 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SttlmDt");
    private static final javax.xml.namespace.QName TRADDT$38 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "TradDt");
    private static final javax.xml.namespace.QName SCTIESMVMNTTP$40 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SctiesMvmntTp");
    private static final javax.xml.namespace.QName PMT$42 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Pmt");
    private static final javax.xml.namespace.QName STTLMPARAMS$44 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SttlmParams");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$46 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$48 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName INVSTR$50 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Invstr");
    private static final javax.xml.namespace.QName QLFDFRGNINTRMY$52 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "QlfdFrgnIntrmy");
    private static final javax.xml.namespace.QName STTLMINSTRPRCGADDTLDTLS$54 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SttlmInstrPrcgAddtlDtls");
    
    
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text[] xgetTradIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRADID$0, targetList);
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text[] result = new x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "TradId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetTradIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRADID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)target;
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
    public void xsetTradIdArray(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text[]tradIdArray)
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
    public void xsetTradIdArray(int i, x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text tradId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRADID$0, i);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text insertNewTradId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().insert_element_user(TRADID$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text addNewTradId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(TRADID$0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(POOLID$2, 0);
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
    public void xsetPoolId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text poolId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(POOLID$2, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(POOLID$2);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CORPACTNEVTID$4, 0);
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
    public void xsetCorpActnEvtId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text corpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CORPACTNEVTID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CORPACTNEVTID$4);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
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
    public void xsetTrptyAgtCollTxId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text trptyAgtCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(TRPTYAGTCOLLTXID$6);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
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
    public void xsetClntTrptyCollTxId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text clntTrptyCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CLNTTRPTYCOLLTXID$8);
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
     * Gets the "ClntCollInstrId" element
     */
    public java.lang.String getClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClntCollInstrId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClntCollInstrId" element
     */
    public boolean isSetClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLNTCOLLINSTRID$10) != 0;
        }
    }
    
    /**
     * Sets the "ClntCollInstrId" element
     */
    public void setClntCollInstrId(java.lang.String clntCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLNTCOLLINSTRID$10);
            }
            target.setStringValue(clntCollInstrId);
        }
    }
    
    /**
     * Sets (as xml) the "ClntCollInstrId" element
     */
    public void xsetClntCollInstrId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text clntCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CLNTCOLLINSTRID$10);
            }
            target.set(clntCollInstrId);
        }
    }
    
    /**
     * Unsets the "ClntCollInstrId" element
     */
    public void unsetClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLNTCOLLINSTRID$10, 0);
        }
    }
    
    /**
     * Gets the "TrptyCollInstrId" element
     */
    public java.lang.String getTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYCOLLINSTRID$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrptyCollInstrId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYCOLLINSTRID$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrptyCollInstrId" element
     */
    public boolean isSetTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRPTYCOLLINSTRID$12) != 0;
        }
    }
    
    /**
     * Sets the "TrptyCollInstrId" element
     */
    public void setTrptyCollInstrId(java.lang.String trptyCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYCOLLINSTRID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRPTYCOLLINSTRID$12);
            }
            target.setStringValue(trptyCollInstrId);
        }
    }
    
    /**
     * Sets (as xml) the "TrptyCollInstrId" element
     */
    public void xsetTrptyCollInstrId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text trptyCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYCOLLINSTRID$12, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(TRPTYCOLLINSTRID$12);
            }
            target.set(trptyCollInstrId);
        }
    }
    
    /**
     * Unsets the "TrptyCollInstrId" element
     */
    public void unsetTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRPTYCOLLINSTRID$12, 0);
        }
    }
    
    /**
     * Gets the "AcctOwnr" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$14, 0);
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
            return get_store().count_elements(ACCTOWNR$14) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnr" element
     */
    public void setAcctOwnr(x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$14, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$14);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$14);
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
            get_store().remove_element(ACCTOWNR$14, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$16, 0);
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
    public void setSfkpgAcct(x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$16, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$16);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$16);
            return target;
        }
    }
    
    /**
     * Gets the "SfkpgPlc" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$18, 0);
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
            return get_store().count_elements(SFKPGPLC$18) != 0;
        }
    }
    
    /**
     * Sets the "SfkpgPlc" element
     */
    public void setSfkpgPlc(x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice sfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$18, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$18);
            }
            target.set(sfkpgPlc);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice addNewSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$18);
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
            get_store().remove_element(SFKPGPLC$18, 0);
        }
    }
    
    /**
     * Gets the "PlcOfTrad" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78 getPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78)get_store().find_element_user(PLCOFTRAD$20, 0);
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
            return get_store().count_elements(PLCOFTRAD$20) != 0;
        }
    }
    
    /**
     * Sets the "PlcOfTrad" element
     */
    public void setPlcOfTrad(x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78 plcOfTrad)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78)get_store().find_element_user(PLCOFTRAD$20, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78)get_store().add_element_user(PLCOFTRAD$20);
            }
            target.set(plcOfTrad);
        }
    }
    
    /**
     * Appends and returns a new empty "PlcOfTrad" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78 addNewPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78)get_store().add_element_user(PLCOFTRAD$20);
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
            get_store().remove_element(PLCOFTRAD$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCOFCLR$22, 0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.AnyBICIdentifier xgetPlcOfClr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.AnyBICIdentifier target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.AnyBICIdentifier)get_store().find_element_user(PLCOFCLR$22, 0);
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
            return get_store().count_elements(PLCOFCLR$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCOFCLR$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCOFCLR$22);
            }
            target.setStringValue(plcOfClr);
        }
    }
    
    /**
     * Sets (as xml) the "PlcOfClr" element
     */
    public void xsetPlcOfClr(x05.x001.x024.isoStdIso20022TechXsdSese.AnyBICIdentifier plcOfClr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.AnyBICIdentifier target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.AnyBICIdentifier)get_store().find_element_user(PLCOFCLR$22, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.AnyBICIdentifier)get_store().add_element_user(PLCOFCLR$22);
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
            get_store().remove_element(PLCOFCLR$22, 0);
        }
    }
    
    /**
     * Gets the "FinInstrmId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$24, 0);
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
    public void setFinInstrmId(x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$24, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$24);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$24);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmQty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice getSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLMQTY$26, 0);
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
    public void setSttlmQty(x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice sttlmQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLMQTY$26, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLMQTY$26);
            }
            target.set(sttlmQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice addNewSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLMQTY$26);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmAmt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().find_element_user(STTLMAMT$28, 0);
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
            return get_store().count_elements(STTLMAMT$28) != 0;
        }
    }
    
    /**
     * Sets the "SttlmAmt" element
     */
    public void setSttlmAmt(x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().find_element_user(STTLMAMT$28, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().add_element_user(STTLMAMT$28);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8)get_store().add_element_user(STTLMAMT$28);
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
            get_store().remove_element(STTLMAMT$28, 0);
        }
    }
    
    /**
     * Gets the "LateDlvryDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getLateDlvryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(LATEDLVRYDT$30, 0);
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
            return get_store().count_elements(LATEDLVRYDT$30) != 0;
        }
    }
    
    /**
     * Sets the "LateDlvryDt" element
     */
    public void setLateDlvryDt(x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice lateDlvryDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(LATEDLVRYDT$30, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(LATEDLVRYDT$30);
            }
            target.set(lateDlvryDt);
        }
    }
    
    /**
     * Appends and returns a new empty "LateDlvryDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewLateDlvryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(LATEDLVRYDT$30);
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
            get_store().remove_element(LATEDLVRYDT$30, 0);
        }
    }
    
    /**
     * Gets the "XpctdSttlmDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getXpctdSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(XPCTDSTTLMDT$32, 0);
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
            return get_store().count_elements(XPCTDSTTLMDT$32) != 0;
        }
    }
    
    /**
     * Sets the "XpctdSttlmDt" element
     */
    public void setXpctdSttlmDt(x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice xpctdSttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(XPCTDSTTLMDT$32, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(XPCTDSTTLMDT$32);
            }
            target.set(xpctdSttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "XpctdSttlmDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewXpctdSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(XPCTDSTTLMDT$32);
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
            get_store().remove_element(XPCTDSTTLMDT$32, 0);
        }
    }
    
    /**
     * Gets the "XpctdValDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getXpctdValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(XPCTDVALDT$34, 0);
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
            return get_store().count_elements(XPCTDVALDT$34) != 0;
        }
    }
    
    /**
     * Sets the "XpctdValDt" element
     */
    public void setXpctdValDt(x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice xpctdValDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(XPCTDVALDT$34, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(XPCTDVALDT$34);
            }
            target.set(xpctdValDt);
        }
    }
    
    /**
     * Appends and returns a new empty "XpctdValDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewXpctdValDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(XPCTDVALDT$34);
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
            get_store().remove_element(XPCTDVALDT$34, 0);
        }
    }
    
    /**
     * Gets the "SttlmDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice getSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice)get_store().find_element_user(STTLMDT$36, 0);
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
    public void setSttlmDt(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice sttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice)get_store().find_element_user(STTLMDT$36, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice)get_store().add_element_user(STTLMDT$36);
            }
            target.set(sttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice addNewSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice)get_store().add_element_user(STTLMDT$36);
            return target;
        }
    }
    
    /**
     * Gets the "TradDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice getTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().find_element_user(TRADDT$38, 0);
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
            return get_store().count_elements(TRADDT$38) != 0;
        }
    }
    
    /**
     * Sets the "TradDt" element
     */
    public void setTradDt(x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice tradDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().find_element_user(TRADDT$38, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().add_element_user(TRADDT$38);
            }
            target.set(tradDt);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice addNewTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice)get_store().add_element_user(TRADDT$38);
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
            get_store().remove_element(TRADDT$38, 0);
        }
    }
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum getSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$40, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code xgetSctiesMvmntTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$40, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    public void setSctiesMvmntTp(x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESMVMNTTP$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESMVMNTTP$40);
            }
            target.setEnumValue(sctiesMvmntTp);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    public void xsetSctiesMvmntTp(x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code sctiesMvmntTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().find_element_user(SCTIESMVMNTTP$40, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code)get_store().add_element_user(SCTIESMVMNTTP$40);
            }
            target.set(sctiesMvmntTp);
        }
    }
    
    /**
     * Gets the "Pmt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum getPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$42, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code xgetPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().find_element_user(PMT$42, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Pmt" element
     */
    public void setPmt(x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMT$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMT$42);
            }
            target.setEnumValue(pmt);
        }
    }
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    public void xsetPmt(x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().find_element_user(PMT$42, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code)get_store().add_element_user(PMT$42);
            }
            target.set(pmt);
        }
    }
    
    /**
     * Gets the "SttlmParams" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69 getSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69)get_store().find_element_user(STTLMPARAMS$44, 0);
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
    public void setSttlmParams(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69 sttlmParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69)get_store().find_element_user(STTLMPARAMS$44, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69)get_store().add_element_user(STTLMPARAMS$44);
            }
            target.set(sttlmParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69 addNewSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69)get_store().add_element_user(STTLMPARAMS$44);
            return target;
        }
    }
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13)get_store().find_element_user(RCVGSTTLMPTIES$46, 0);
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
            return get_store().count_elements(RCVGSTTLMPTIES$46) != 0;
        }
    }
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    public void setRcvgSttlmPties(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13)get_store().find_element_user(RCVGSTTLMPTIES$46, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13)get_store().add_element_user(RCVGSTTLMPTIES$46);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13)get_store().add_element_user(RCVGSTTLMPTIES$46);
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
            get_store().remove_element(RCVGSTTLMPTIES$46, 0);
        }
    }
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13)get_store().find_element_user(DLVRGSTTLMPTIES$48, 0);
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
            return get_store().count_elements(DLVRGSTTLMPTIES$48) != 0;
        }
    }
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    public void setDlvrgSttlmPties(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13)get_store().find_element_user(DLVRGSTTLMPTIES$48, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13)get_store().add_element_user(DLVRGSTTLMPTIES$48);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13)get_store().add_element_user(DLVRGSTTLMPTIES$48);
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
            get_store().remove_element(DLVRGSTTLMPTIES$48, 0);
        }
    }
    
    /**
     * Gets the "Invstr" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice getInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().find_element_user(INVSTR$50, 0);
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
            return get_store().count_elements(INVSTR$50) != 0;
        }
    }
    
    /**
     * Sets the "Invstr" element
     */
    public void setInvstr(x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice invstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().find_element_user(INVSTR$50, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().add_element_user(INVSTR$50);
            }
            target.set(invstr);
        }
    }
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice addNewInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice)get_store().add_element_user(INVSTR$50);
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
            get_store().remove_element(INVSTR$50, 0);
        }
    }
    
    /**
     * Gets the "QlfdFrgnIntrmy" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice getQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice)get_store().find_element_user(QLFDFRGNINTRMY$52, 0);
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
            return get_store().count_elements(QLFDFRGNINTRMY$52) != 0;
        }
    }
    
    /**
     * Sets the "QlfdFrgnIntrmy" element
     */
    public void setQlfdFrgnIntrmy(x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice qlfdFrgnIntrmy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice)get_store().find_element_user(QLFDFRGNINTRMY$52, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice)get_store().add_element_user(QLFDFRGNINTRMY$52);
            }
            target.set(qlfdFrgnIntrmy);
        }
    }
    
    /**
     * Appends and returns a new empty "QlfdFrgnIntrmy" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice addNewQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice)get_store().add_element_user(QLFDFRGNINTRMY$52);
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
            get_store().remove_element(QLFDFRGNINTRMY$52, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$54, 0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max350Text xgetSttlmInstrPrcgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max350Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max350Text)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$54, 0);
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
            return get_store().count_elements(STTLMINSTRPRCGADDTLDTLS$54) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$54, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STTLMINSTRPRCGADDTLDTLS$54);
            }
            target.setStringValue(sttlmInstrPrcgAddtlDtls);
        }
    }
    
    /**
     * Sets (as xml) the "SttlmInstrPrcgAddtlDtls" element
     */
    public void xsetSttlmInstrPrcgAddtlDtls(x05.x001.x024.isoStdIso20022TechXsdSese.Max350Text sttlmInstrPrcgAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max350Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max350Text)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$54, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max350Text)get_store().add_element_user(STTLMINSTRPRCGADDTLDTLS$54);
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
            get_store().remove_element(STTLMINSTRPRCGADDTLDTLS$54, 0);
        }
    }
}
