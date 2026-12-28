/*
 * XML Type:  SecuritiesTradeDetails1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML SecuritiesTradeDetails1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class SecuritiesTradeDetails1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesTradeDetails1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRADID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TradId");
    private static final javax.xml.namespace.QName COLLTXID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CollTxId");
    private static final javax.xml.namespace.QName PLCOFTRAD$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PlcOfTrad");
    private static final javax.xml.namespace.QName PLCOFCLR$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PlcOfClr");
    private static final javax.xml.namespace.QName TRADDT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TradDt");
    private static final javax.xml.namespace.QName STTLMDT$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SttlmDt");
    private static final javax.xml.namespace.QName LATEDLVRYDT$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "LateDlvryDt");
    private static final javax.xml.namespace.QName DEALPRIC$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DealPric");
    private static final javax.xml.namespace.QName NBOFDAYSACRD$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "NbOfDaysAcrd");
    private static final javax.xml.namespace.QName OPNGCLSG$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OpngClsg");
    private static final javax.xml.namespace.QName RPTG$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Rptg");
    private static final javax.xml.namespace.QName TRADTXCOND$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TradTxCond");
    private static final javax.xml.namespace.QName INVSTRCPCTY$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "InvstrCpcty");
    private static final javax.xml.namespace.QName TRADORGTRROLE$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TradOrgtrRole");
    private static final javax.xml.namespace.QName TPOFPRIC$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TpOfPric");
    private static final javax.xml.namespace.QName CCYTOBUYORSELL$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CcyToBuyOrSell");
    private static final javax.xml.namespace.QName MTCHGSTS$32 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MtchgSts");
    private static final javax.xml.namespace.QName AFFIRMSTS$34 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AffirmSts");
    private static final javax.xml.namespace.QName FXADDTLDTLS$36 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FxAddtlDtls");
    private static final javax.xml.namespace.QName STTLMINSTRPRCGADDTLDTLS$38 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SttlmInstrPrcgAddtlDtls");
    
    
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[] xgetTradIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRADID$0, targetList);
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[] result = new tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "TradId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetTradIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(TRADID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)target;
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
    public void xsetTradIdArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[]tradIdArray)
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
    public void xsetTradIdArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text tradId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(TRADID$0, i);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text insertNewTradId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().insert_element_user(TRADID$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text addNewTradId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(TRADID$0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[] xgetCollTxIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COLLTXID$2, targetList);
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[] result = new tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CollTxId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetCollTxIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(COLLTXID$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)target;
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
    public void xsetCollTxIdArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[]collTxIdArray)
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
    public void xsetCollTxIdArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text collTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(COLLTXID$2, i);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text insertNewCollTxId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().insert_element_user(COLLTXID$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CollTxId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text addNewCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(COLLTXID$2);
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
     * Gets the "PlcOfTrad" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4 getPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4)get_store().find_element_user(PLCOFTRAD$4, 0);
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
            return get_store().count_elements(PLCOFTRAD$4) != 0;
        }
    }
    
    /**
     * Sets the "PlcOfTrad" element
     */
    public void setPlcOfTrad(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4 plcOfTrad)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4)get_store().find_element_user(PLCOFTRAD$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4)get_store().add_element_user(PLCOFTRAD$4);
            }
            target.set(plcOfTrad);
        }
    }
    
    /**
     * Appends and returns a new empty "PlcOfTrad" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4 addNewPlcOfTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4)get_store().add_element_user(PLCOFTRAD$4);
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
            get_store().remove_element(PLCOFTRAD$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCOFCLR$6, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AnyBICIdentifier xgetPlcOfClr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AnyBICIdentifier)get_store().find_element_user(PLCOFCLR$6, 0);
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
            return get_store().count_elements(PLCOFCLR$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCOFCLR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCOFCLR$6);
            }
            target.setStringValue(plcOfClr);
        }
    }
    
    /**
     * Sets (as xml) the "PlcOfClr" element
     */
    public void xsetPlcOfClr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AnyBICIdentifier plcOfClr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AnyBICIdentifier)get_store().find_element_user(PLCOFCLR$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AnyBICIdentifier)get_store().add_element_user(PLCOFCLR$6);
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
            get_store().remove_element(PLCOFCLR$6, 0);
        }
    }
    
    /**
     * Gets the "TradDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice getTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice)get_store().find_element_user(TRADDT$8, 0);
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
            return get_store().count_elements(TRADDT$8) != 0;
        }
    }
    
    /**
     * Sets the "TradDt" element
     */
    public void setTradDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice tradDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice)get_store().find_element_user(TRADDT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice)get_store().add_element_user(TRADDT$8);
            }
            target.set(tradDt);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice addNewTradDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice)get_store().add_element_user(TRADDT$8);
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
            get_store().remove_element(TRADDT$8, 0);
        }
    }
    
    /**
     * Gets the "SttlmDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice getSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice)get_store().find_element_user(STTLMDT$10, 0);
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
    public void setSttlmDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice sttlmDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice)get_store().find_element_user(STTLMDT$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice)get_store().add_element_user(STTLMDT$10);
            }
            target.set(sttlmDt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice addNewSttlmDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice)get_store().add_element_user(STTLMDT$10);
            return target;
        }
    }
    
    /**
     * Gets the "LateDlvryDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice getLateDlvryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(LATEDLVRYDT$12, 0);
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
            return get_store().count_elements(LATEDLVRYDT$12) != 0;
        }
    }
    
    /**
     * Sets the "LateDlvryDt" element
     */
    public void setLateDlvryDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice lateDlvryDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(LATEDLVRYDT$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(LATEDLVRYDT$12);
            }
            target.set(lateDlvryDt);
        }
    }
    
    /**
     * Appends and returns a new empty "LateDlvryDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice addNewLateDlvryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(LATEDLVRYDT$12);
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
            get_store().remove_element(LATEDLVRYDT$12, 0);
        }
    }
    
    /**
     * Gets the "DealPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 getDealPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(DEALPRIC$14, 0);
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
            return get_store().count_elements(DEALPRIC$14) != 0;
        }
    }
    
    /**
     * Sets the "DealPric" element
     */
    public void setDealPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 dealPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(DEALPRIC$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(DEALPRIC$14);
            }
            target.set(dealPric);
        }
    }
    
    /**
     * Appends and returns a new empty "DealPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 addNewDealPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(DEALPRIC$14);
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
            get_store().remove_element(DEALPRIC$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NBOFDAYSACRD$16, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max3Number xgetNbOfDaysAcrd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max3Number target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max3Number)get_store().find_element_user(NBOFDAYSACRD$16, 0);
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
            return get_store().count_elements(NBOFDAYSACRD$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NBOFDAYSACRD$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NBOFDAYSACRD$16);
            }
            target.setIntValue(nbOfDaysAcrd);
        }
    }
    
    /**
     * Sets (as xml) the "NbOfDaysAcrd" element
     */
    public void xsetNbOfDaysAcrd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max3Number nbOfDaysAcrd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max3Number target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max3Number)get_store().find_element_user(NBOFDAYSACRD$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max3Number)get_store().add_element_user(NBOFDAYSACRD$16);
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
            get_store().remove_element(NBOFDAYSACRD$16, 0);
        }
    }
    
    /**
     * Gets the "OpngClsg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice getOpngClsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice)get_store().find_element_user(OPNGCLSG$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OpngClsg" element
     */
    public boolean isSetOpngClsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OPNGCLSG$18) != 0;
        }
    }
    
    /**
     * Sets the "OpngClsg" element
     */
    public void setOpngClsg(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice opngClsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice)get_store().find_element_user(OPNGCLSG$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice)get_store().add_element_user(OPNGCLSG$18);
            }
            target.set(opngClsg);
        }
    }
    
    /**
     * Appends and returns a new empty "OpngClsg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice addNewOpngClsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice)get_store().add_element_user(OPNGCLSG$18);
            return target;
        }
    }
    
    /**
     * Unsets the "OpngClsg" element
     */
    public void unsetOpngClsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OPNGCLSG$18, 0);
        }
    }
    
    /**
     * Gets array of all "Rptg" elements
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice[] getRptgArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RPTG$20, targetList);
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice[] result = new tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Rptg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice getRptgArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice)get_store().find_element_user(RPTG$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Rptg" element
     */
    public int sizeOfRptgArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RPTG$20);
        }
    }
    
    /**
     * Sets array of all "Rptg" element
     */
    public void setRptgArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice[] rptgArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(rptgArray, RPTG$20);
        }
    }
    
    /**
     * Sets ith "Rptg" element
     */
    public void setRptgArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice rptg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice)get_store().find_element_user(RPTG$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(rptg);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Rptg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice insertNewRptg(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice)get_store().insert_element_user(RPTG$20, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Rptg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice addNewRptg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice)get_store().add_element_user(RPTG$20);
            return target;
        }
    }
    
    /**
     * Removes the ith "Rptg" element
     */
    public void removeRptg(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RPTG$20, i);
        }
    }
    
    /**
     * Gets array of all "TradTxCond" elements
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice[] getTradTxCondArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRADTXCOND$22, targetList);
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice[] result = new tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "TradTxCond" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice getTradTxCondArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice)get_store().find_element_user(TRADTXCOND$22, i);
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
            return get_store().count_elements(TRADTXCOND$22);
        }
    }
    
    /**
     * Sets array of all "TradTxCond" element
     */
    public void setTradTxCondArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice[] tradTxCondArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(tradTxCondArray, TRADTXCOND$22);
        }
    }
    
    /**
     * Sets ith "TradTxCond" element
     */
    public void setTradTxCondArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice tradTxCond)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice)get_store().find_element_user(TRADTXCOND$22, i);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice insertNewTradTxCond(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice)get_store().insert_element_user(TRADTXCOND$22, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradTxCond" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice addNewTradTxCond()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice)get_store().add_element_user(TRADTXCOND$22);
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
            get_store().remove_element(TRADTXCOND$22, i);
        }
    }
    
    /**
     * Gets the "InvstrCpcty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice getInvstrCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice)get_store().find_element_user(INVSTRCPCTY$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InvstrCpcty" element
     */
    public boolean isSetInvstrCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INVSTRCPCTY$24) != 0;
        }
    }
    
    /**
     * Sets the "InvstrCpcty" element
     */
    public void setInvstrCpcty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice invstrCpcty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice)get_store().find_element_user(INVSTRCPCTY$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice)get_store().add_element_user(INVSTRCPCTY$24);
            }
            target.set(invstrCpcty);
        }
    }
    
    /**
     * Appends and returns a new empty "InvstrCpcty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice addNewInvstrCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice)get_store().add_element_user(INVSTRCPCTY$24);
            return target;
        }
    }
    
    /**
     * Unsets the "InvstrCpcty" element
     */
    public void unsetInvstrCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INVSTRCPCTY$24, 0);
        }
    }
    
    /**
     * Gets the "TradOrgtrRole" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice getTradOrgtrRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice)get_store().find_element_user(TRADORGTRROLE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TradOrgtrRole" element
     */
    public boolean isSetTradOrgtrRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRADORGTRROLE$26) != 0;
        }
    }
    
    /**
     * Sets the "TradOrgtrRole" element
     */
    public void setTradOrgtrRole(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice tradOrgtrRole)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice)get_store().find_element_user(TRADORGTRROLE$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice)get_store().add_element_user(TRADORGTRROLE$26);
            }
            target.set(tradOrgtrRole);
        }
    }
    
    /**
     * Appends and returns a new empty "TradOrgtrRole" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice addNewTradOrgtrRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice)get_store().add_element_user(TRADORGTRROLE$26);
            return target;
        }
    }
    
    /**
     * Unsets the "TradOrgtrRole" element
     */
    public void unsetTradOrgtrRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRADORGTRROLE$26, 0);
        }
    }
    
    /**
     * Gets the "TpOfPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice getTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$28, 0);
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
            return get_store().count_elements(TPOFPRIC$28) != 0;
        }
    }
    
    /**
     * Sets the "TpOfPric" element
     */
    public void setTpOfPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice tpOfPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$28);
            }
            target.set(tpOfPric);
        }
    }
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice addNewTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$28);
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
            get_store().remove_element(TPOFPRIC$28, 0);
        }
    }
    
    /**
     * Gets the "CcyToBuyOrSell" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice getCcyToBuyOrSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice)get_store().find_element_user(CCYTOBUYORSELL$30, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CcyToBuyOrSell" element
     */
    public boolean isSetCcyToBuyOrSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCYTOBUYORSELL$30) != 0;
        }
    }
    
    /**
     * Sets the "CcyToBuyOrSell" element
     */
    public void setCcyToBuyOrSell(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice ccyToBuyOrSell)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice)get_store().find_element_user(CCYTOBUYORSELL$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice)get_store().add_element_user(CCYTOBUYORSELL$30);
            }
            target.set(ccyToBuyOrSell);
        }
    }
    
    /**
     * Appends and returns a new empty "CcyToBuyOrSell" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice addNewCcyToBuyOrSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice)get_store().add_element_user(CCYTOBUYORSELL$30);
            return target;
        }
    }
    
    /**
     * Unsets the "CcyToBuyOrSell" element
     */
    public void unsetCcyToBuyOrSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCYTOBUYORSELL$30, 0);
        }
    }
    
    /**
     * Gets the "MtchgSts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice getMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice)get_store().find_element_user(MTCHGSTS$32, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MtchgSts" element
     */
    public boolean isSetMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MTCHGSTS$32) != 0;
        }
    }
    
    /**
     * Sets the "MtchgSts" element
     */
    public void setMtchgSts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice mtchgSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice)get_store().find_element_user(MTCHGSTS$32, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice)get_store().add_element_user(MTCHGSTS$32);
            }
            target.set(mtchgSts);
        }
    }
    
    /**
     * Appends and returns a new empty "MtchgSts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice addNewMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice)get_store().add_element_user(MTCHGSTS$32);
            return target;
        }
    }
    
    /**
     * Unsets the "MtchgSts" element
     */
    public void unsetMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MTCHGSTS$32, 0);
        }
    }
    
    /**
     * Gets the "AffirmSts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice getAffirmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice)get_store().find_element_user(AFFIRMSTS$34, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AffirmSts" element
     */
    public boolean isSetAffirmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AFFIRMSTS$34) != 0;
        }
    }
    
    /**
     * Sets the "AffirmSts" element
     */
    public void setAffirmSts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice affirmSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice)get_store().find_element_user(AFFIRMSTS$34, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice)get_store().add_element_user(AFFIRMSTS$34);
            }
            target.set(affirmSts);
        }
    }
    
    /**
     * Appends and returns a new empty "AffirmSts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice addNewAffirmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice)get_store().add_element_user(AFFIRMSTS$34);
            return target;
        }
    }
    
    /**
     * Unsets the "AffirmSts" element
     */
    public void unsetAffirmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AFFIRMSTS$34, 0);
        }
    }
    
    /**
     * Gets the "FxAddtlDtls" element
     */
    public java.lang.String getFxAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FXADDTLDTLS$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FxAddtlDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text xgetFxAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(FXADDTLDTLS$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "FxAddtlDtls" element
     */
    public boolean isSetFxAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FXADDTLDTLS$36) != 0;
        }
    }
    
    /**
     * Sets the "FxAddtlDtls" element
     */
    public void setFxAddtlDtls(java.lang.String fxAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FXADDTLDTLS$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FXADDTLDTLS$36);
            }
            target.setStringValue(fxAddtlDtls);
        }
    }
    
    /**
     * Sets (as xml) the "FxAddtlDtls" element
     */
    public void xsetFxAddtlDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text fxAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(FXADDTLDTLS$36, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().add_element_user(FXADDTLDTLS$36);
            }
            target.set(fxAddtlDtls);
        }
    }
    
    /**
     * Unsets the "FxAddtlDtls" element
     */
    public void unsetFxAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FXADDTLDTLS$36, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$38, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text xgetSttlmInstrPrcgAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$38, 0);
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
            return get_store().count_elements(STTLMINSTRPRCGADDTLDTLS$38) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STTLMINSTRPRCGADDTLDTLS$38);
            }
            target.setStringValue(sttlmInstrPrcgAddtlDtls);
        }
    }
    
    /**
     * Sets (as xml) the "SttlmInstrPrcgAddtlDtls" element
     */
    public void xsetSttlmInstrPrcgAddtlDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text sttlmInstrPrcgAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(STTLMINSTRPRCGADDTLDTLS$38, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().add_element_user(STTLMINSTRPRCGADDTLDTLS$38);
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
            get_store().remove_element(STTLMINSTRPRCGADDTLDTLS$38, 0);
        }
    }
}
