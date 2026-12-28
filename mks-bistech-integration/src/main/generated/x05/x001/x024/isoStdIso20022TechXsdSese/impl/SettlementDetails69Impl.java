/*
 * XML Type:  SettlementDetails69
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SettlementDetails69(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class SettlementDetails69Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69
{
    private static final long serialVersionUID = 1L;
    
    public SettlementDetails69Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HLDIND$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "HldInd");
    private static final javax.xml.namespace.QName STTLMTXCOND$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SttlmTxCond");
    private static final javax.xml.namespace.QName SCTIESTXTP$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SctiesTxTp");
    private static final javax.xml.namespace.QName STTLGCPCTY$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SttlgCpcty");
    private static final javax.xml.namespace.QName STMPDTYTAXBSIS$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "StmpDtyTaxBsis");
    private static final javax.xml.namespace.QName SCTIESRTGS$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SctiesRTGS");
    private static final javax.xml.namespace.QName REGN$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Regn");
    private static final javax.xml.namespace.QName BNFCLOWNRSH$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "BnfclOwnrsh");
    private static final javax.xml.namespace.QName XPSRTP$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "XpsrTp");
    private static final javax.xml.namespace.QName CSHCLRSYS$18 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "CshClrSys");
    private static final javax.xml.namespace.QName TAXCPCTY$20 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "TaxCpcty");
    private static final javax.xml.namespace.QName RPTP$22 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "RpTp");
    private static final javax.xml.namespace.QName MKTCLNTSD$24 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "MktClntSd");
    private static final javax.xml.namespace.QName BLCKTRAD$26 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "BlckTrad");
    private static final javax.xml.namespace.QName LGLRSTRCTNS$28 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "LglRstrctns");
    private static final javax.xml.namespace.QName STTLMSYSMTD$30 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SttlmSysMtd");
    private static final javax.xml.namespace.QName NETGELGBLTY$32 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "NetgElgblty");
    private static final javax.xml.namespace.QName CCPELGBLTY$34 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "CCPElgblty");
    private static final javax.xml.namespace.QName LTTROFGRNT$36 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "LttrOfGrnt");
    private static final javax.xml.namespace.QName PRTLSTTLMIND$38 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "PrtlSttlmInd");
    private static final javax.xml.namespace.QName ELGBLFORCOLL$40 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "ElgblForColl");
    
    
    /**
     * Gets the "HldInd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4 getHldInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4)get_store().find_element_user(HLDIND$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "HldInd" element
     */
    public boolean isSetHldInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HLDIND$0) != 0;
        }
    }
    
    /**
     * Sets the "HldInd" element
     */
    public void setHldInd(x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4 hldInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4)get_store().find_element_user(HLDIND$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4)get_store().add_element_user(HLDIND$0);
            }
            target.set(hldInd);
        }
    }
    
    /**
     * Appends and returns a new empty "HldInd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4 addNewHldInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.HoldIndicator4)get_store().add_element_user(HLDIND$0);
            return target;
        }
    }
    
    /**
     * Unsets the "HldInd" element
     */
    public void unsetHldInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HLDIND$0, 0);
        }
    }
    
    /**
     * Gets array of all "SttlmTxCond" elements
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice[] getSttlmTxCondArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(STTLMTXCOND$2, targetList);
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice[] result = new x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SttlmTxCond" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice getSttlmTxCondArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice)get_store().find_element_user(STTLMTXCOND$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SttlmTxCond" element
     */
    public int sizeOfSttlmTxCondArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMTXCOND$2);
        }
    }
    
    /**
     * Sets array of all "SttlmTxCond" element
     */
    public void setSttlmTxCondArray(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice[] sttlmTxCondArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(sttlmTxCondArray, STTLMTXCOND$2);
        }
    }
    
    /**
     * Sets ith "SttlmTxCond" element
     */
    public void setSttlmTxCondArray(int i, x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice sttlmTxCond)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice)get_store().find_element_user(STTLMTXCOND$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(sttlmTxCond);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SttlmTxCond" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice insertNewSttlmTxCond(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice)get_store().insert_element_user(STTLMTXCOND$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SttlmTxCond" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice addNewSttlmTxCond()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice)get_store().add_element_user(STTLMTXCOND$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "SttlmTxCond" element
     */
    public void removeSttlmTxCond(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMTXCOND$2, i);
        }
    }
    
    /**
     * Gets the "SctiesTxTp" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice getSctiesTxTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice)get_store().find_element_user(SCTIESTXTP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesTxTp" element
     */
    public void setSctiesTxTp(x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice sctiesTxTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice)get_store().find_element_user(SCTIESTXTP$4, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice)get_store().add_element_user(SCTIESTXTP$4);
            }
            target.set(sctiesTxTp);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesTxTp" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice addNewSctiesTxTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice)get_store().add_element_user(SCTIESTXTP$4);
            return target;
        }
    }
    
    /**
     * Gets the "SttlgCpcty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice getSttlgCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice)get_store().find_element_user(STTLGCPCTY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttlgCpcty" element
     */
    public boolean isSetSttlgCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLGCPCTY$6) != 0;
        }
    }
    
    /**
     * Sets the "SttlgCpcty" element
     */
    public void setSttlgCpcty(x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice sttlgCpcty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice)get_store().find_element_user(STTLGCPCTY$6, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice)get_store().add_element_user(STTLGCPCTY$6);
            }
            target.set(sttlgCpcty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlgCpcty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice addNewSttlgCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlingCapacity4Choice)get_store().add_element_user(STTLGCPCTY$6);
            return target;
        }
    }
    
    /**
     * Unsets the "SttlgCpcty" element
     */
    public void unsetSttlgCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLGCPCTY$6, 0);
        }
    }
    
    /**
     * Gets the "StmpDtyTaxBsis" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20 getStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(STMPDTYTAXBSIS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StmpDtyTaxBsis" element
     */
    public boolean isSetStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STMPDTYTAXBSIS$8) != 0;
        }
    }
    
    /**
     * Sets the "StmpDtyTaxBsis" element
     */
    public void setStmpDtyTaxBsis(x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20 stmpDtyTaxBsis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(STMPDTYTAXBSIS$8, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(STMPDTYTAXBSIS$8);
            }
            target.set(stmpDtyTaxBsis);
        }
    }
    
    /**
     * Appends and returns a new empty "StmpDtyTaxBsis" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20 addNewStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(STMPDTYTAXBSIS$8);
            return target;
        }
    }
    
    /**
     * Unsets the "StmpDtyTaxBsis" element
     */
    public void unsetStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STMPDTYTAXBSIS$8, 0);
        }
    }
    
    /**
     * Gets the "SctiesRTGS" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice getSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice)get_store().find_element_user(SCTIESRTGS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesRTGS" element
     */
    public boolean isSetSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESRTGS$10) != 0;
        }
    }
    
    /**
     * Sets the "SctiesRTGS" element
     */
    public void setSctiesRTGS(x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice sctiesRTGS)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice)get_store().find_element_user(SCTIESRTGS$10, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice)get_store().add_element_user(SCTIESRTGS$10);
            }
            target.set(sctiesRTGS);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesRTGS" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice addNewSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice)get_store().add_element_user(SCTIESRTGS$10);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesRTGS" element
     */
    public void unsetSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESRTGS$10, 0);
        }
    }
    
    /**
     * Gets the "Regn" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice getRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice)get_store().find_element_user(REGN$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Regn" element
     */
    public boolean isSetRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGN$12) != 0;
        }
    }
    
    /**
     * Sets the "Regn" element
     */
    public void setRegn(x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice regn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice)get_store().find_element_user(REGN$12, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice)get_store().add_element_user(REGN$12);
            }
            target.set(regn);
        }
    }
    
    /**
     * Appends and returns a new empty "Regn" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice addNewRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Registration1Choice)get_store().add_element_user(REGN$12);
            return target;
        }
    }
    
    /**
     * Unsets the "Regn" element
     */
    public void unsetRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGN$12, 0);
        }
    }
    
    /**
     * Gets the "BnfclOwnrsh" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice getBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice)get_store().find_element_user(BNFCLOWNRSH$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BnfclOwnrsh" element
     */
    public boolean isSetBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BNFCLOWNRSH$14) != 0;
        }
    }
    
    /**
     * Sets the "BnfclOwnrsh" element
     */
    public void setBnfclOwnrsh(x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice bnfclOwnrsh)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice)get_store().find_element_user(BNFCLOWNRSH$14, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice)get_store().add_element_user(BNFCLOWNRSH$14);
            }
            target.set(bnfclOwnrsh);
        }
    }
    
    /**
     * Appends and returns a new empty "BnfclOwnrsh" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice addNewBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice)get_store().add_element_user(BNFCLOWNRSH$14);
            return target;
        }
    }
    
    /**
     * Unsets the "BnfclOwnrsh" element
     */
    public void unsetBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BNFCLOWNRSH$14, 0);
        }
    }
    
    /**
     * Gets the "XpsrTp" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice getXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice)get_store().find_element_user(XPSRTP$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "XpsrTp" element
     */
    public boolean isSetXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(XPSRTP$16) != 0;
        }
    }
    
    /**
     * Sets the "XpsrTp" element
     */
    public void setXpsrTp(x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice xpsrTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice)get_store().find_element_user(XPSRTP$16, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice)get_store().add_element_user(XPSRTP$16);
            }
            target.set(xpsrTp);
        }
    }
    
    /**
     * Appends and returns a new empty "XpsrTp" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice addNewXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ExposureType10Choice)get_store().add_element_user(XPSRTP$16);
            return target;
        }
    }
    
    /**
     * Unsets the "XpsrTp" element
     */
    public void unsetXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(XPSRTP$16, 0);
        }
    }
    
    /**
     * Gets the "CshClrSys" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice getCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice)get_store().find_element_user(CSHCLRSYS$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CshClrSys" element
     */
    public boolean isSetCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CSHCLRSYS$18) != 0;
        }
    }
    
    /**
     * Sets the "CshClrSys" element
     */
    public void setCshClrSys(x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice cshClrSys)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice)get_store().find_element_user(CSHCLRSYS$18, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice)get_store().add_element_user(CSHCLRSYS$18);
            }
            target.set(cshClrSys);
        }
    }
    
    /**
     * Appends and returns a new empty "CshClrSys" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice addNewCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice)get_store().add_element_user(CSHCLRSYS$18);
            return target;
        }
    }
    
    /**
     * Unsets the "CshClrSys" element
     */
    public void unsetCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CSHCLRSYS$18, 0);
        }
    }
    
    /**
     * Gets the "TaxCpcty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice getTaxCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice)get_store().find_element_user(TAXCPCTY$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TaxCpcty" element
     */
    public boolean isSetTaxCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXCPCTY$20) != 0;
        }
    }
    
    /**
     * Sets the "TaxCpcty" element
     */
    public void setTaxCpcty(x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice taxCpcty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice)get_store().find_element_user(TAXCPCTY$20, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice)get_store().add_element_user(TAXCPCTY$20);
            }
            target.set(taxCpcty);
        }
    }
    
    /**
     * Appends and returns a new empty "TaxCpcty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice addNewTaxCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice)get_store().add_element_user(TAXCPCTY$20);
            return target;
        }
    }
    
    /**
     * Unsets the "TaxCpcty" element
     */
    public void unsetTaxCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXCPCTY$20, 0);
        }
    }
    
    /**
     * Gets the "RpTp" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice getRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice)get_store().find_element_user(RPTP$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RpTp" element
     */
    public boolean isSetRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RPTP$22) != 0;
        }
    }
    
    /**
     * Sets the "RpTp" element
     */
    public void setRpTp(x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice rpTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice)get_store().find_element_user(RPTP$22, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice)get_store().add_element_user(RPTP$22);
            }
            target.set(rpTp);
        }
    }
    
    /**
     * Appends and returns a new empty "RpTp" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice addNewRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.RepurchaseType3Choice)get_store().add_element_user(RPTP$22);
            return target;
        }
    }
    
    /**
     * Unsets the "RpTp" element
     */
    public void unsetRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RPTP$22, 0);
        }
    }
    
    /**
     * Gets the "MktClntSd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice getMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice)get_store().find_element_user(MKTCLNTSD$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MktClntSd" element
     */
    public boolean isSetMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTCLNTSD$24) != 0;
        }
    }
    
    /**
     * Sets the "MktClntSd" element
     */
    public void setMktClntSd(x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice mktClntSd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice)get_store().find_element_user(MKTCLNTSD$24, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice)get_store().add_element_user(MKTCLNTSD$24);
            }
            target.set(mktClntSd);
        }
    }
    
    /**
     * Appends and returns a new empty "MktClntSd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice addNewMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MarketClientSide1Choice)get_store().add_element_user(MKTCLNTSD$24);
            return target;
        }
    }
    
    /**
     * Unsets the "MktClntSd" element
     */
    public void unsetMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTCLNTSD$24, 0);
        }
    }
    
    /**
     * Gets the "BlckTrad" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice getBlckTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice)get_store().find_element_user(BLCKTRAD$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BlckTrad" element
     */
    public boolean isSetBlckTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BLCKTRAD$26) != 0;
        }
    }
    
    /**
     * Sets the "BlckTrad" element
     */
    public void setBlckTrad(x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice blckTrad)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice)get_store().find_element_user(BLCKTRAD$26, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice)get_store().add_element_user(BLCKTRAD$26);
            }
            target.set(blckTrad);
        }
    }
    
    /**
     * Appends and returns a new empty "BlckTrad" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice addNewBlckTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.BlockTrade1Choice)get_store().add_element_user(BLCKTRAD$26);
            return target;
        }
    }
    
    /**
     * Unsets the "BlckTrad" element
     */
    public void unsetBlckTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BLCKTRAD$26, 0);
        }
    }
    
    /**
     * Gets the "LglRstrctns" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice getLglRstrctns()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice)get_store().find_element_user(LGLRSTRCTNS$28, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LglRstrctns" element
     */
    public boolean isSetLglRstrctns()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LGLRSTRCTNS$28) != 0;
        }
    }
    
    /**
     * Sets the "LglRstrctns" element
     */
    public void setLglRstrctns(x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice lglRstrctns)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice)get_store().find_element_user(LGLRSTRCTNS$28, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice)get_store().add_element_user(LGLRSTRCTNS$28);
            }
            target.set(lglRstrctns);
        }
    }
    
    /**
     * Appends and returns a new empty "LglRstrctns" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice addNewLglRstrctns()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Restriction1Choice)get_store().add_element_user(LGLRSTRCTNS$28);
            return target;
        }
    }
    
    /**
     * Unsets the "LglRstrctns" element
     */
    public void unsetLglRstrctns()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LGLRSTRCTNS$28, 0);
        }
    }
    
    /**
     * Gets the "SttlmSysMtd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice getSttlmSysMtd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice)get_store().find_element_user(STTLMSYSMTD$30, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttlmSysMtd" element
     */
    public boolean isSetSttlmSysMtd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMSYSMTD$30) != 0;
        }
    }
    
    /**
     * Sets the "SttlmSysMtd" element
     */
    public void setSttlmSysMtd(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice sttlmSysMtd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice)get_store().find_element_user(STTLMSYSMTD$30, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice)get_store().add_element_user(STTLMSYSMTD$30);
            }
            target.set(sttlmSysMtd);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmSysMtd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice addNewSttlmSysMtd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice)get_store().add_element_user(STTLMSYSMTD$30);
            return target;
        }
    }
    
    /**
     * Unsets the "SttlmSysMtd" element
     */
    public void unsetSttlmSysMtd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMSYSMTD$30, 0);
        }
    }
    
    /**
     * Gets the "NetgElgblty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice getNetgElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice)get_store().find_element_user(NETGELGBLTY$32, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NetgElgblty" element
     */
    public boolean isSetNetgElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NETGELGBLTY$32) != 0;
        }
    }
    
    /**
     * Sets the "NetgElgblty" element
     */
    public void setNetgElgblty(x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice netgElgblty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice)get_store().find_element_user(NETGELGBLTY$32, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice)get_store().add_element_user(NETGELGBLTY$32);
            }
            target.set(netgElgblty);
        }
    }
    
    /**
     * Appends and returns a new empty "NetgElgblty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice addNewNetgElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.NettingEligibility1Choice)get_store().add_element_user(NETGELGBLTY$32);
            return target;
        }
    }
    
    /**
     * Unsets the "NetgElgblty" element
     */
    public void unsetNetgElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NETGELGBLTY$32, 0);
        }
    }
    
    /**
     * Gets the "CCPElgblty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice getCCPElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice)get_store().find_element_user(CCPELGBLTY$34, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CCPElgblty" element
     */
    public boolean isSetCCPElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCPELGBLTY$34) != 0;
        }
    }
    
    /**
     * Sets the "CCPElgblty" element
     */
    public void setCCPElgblty(x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice ccpElgblty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice)get_store().find_element_user(CCPELGBLTY$34, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice)get_store().add_element_user(CCPELGBLTY$34);
            }
            target.set(ccpElgblty);
        }
    }
    
    /**
     * Appends and returns a new empty "CCPElgblty" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice addNewCCPElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice)get_store().add_element_user(CCPELGBLTY$34);
            return target;
        }
    }
    
    /**
     * Unsets the "CCPElgblty" element
     */
    public void unsetCCPElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCPELGBLTY$34, 0);
        }
    }
    
    /**
     * Gets the "LttrOfGrnt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice getLttrOfGrnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice)get_store().find_element_user(LTTROFGRNT$36, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LttrOfGrnt" element
     */
    public boolean isSetLttrOfGrnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LTTROFGRNT$36) != 0;
        }
    }
    
    /**
     * Sets the "LttrOfGrnt" element
     */
    public void setLttrOfGrnt(x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice lttrOfGrnt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice)get_store().find_element_user(LTTROFGRNT$36, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice)get_store().add_element_user(LTTROFGRNT$36);
            }
            target.set(lttrOfGrnt);
        }
    }
    
    /**
     * Appends and returns a new empty "LttrOfGrnt" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice addNewLttrOfGrnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice)get_store().add_element_user(LTTROFGRNT$36);
            return target;
        }
    }
    
    /**
     * Unsets the "LttrOfGrnt" element
     */
    public void unsetLttrOfGrnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LTTROFGRNT$36, 0);
        }
    }
    
    /**
     * Gets the "PrtlSttlmInd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code.Enum getPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLMIND$38, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrtlSttlmInd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code xgetPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code)get_store().find_element_user(PRTLSTTLMIND$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrtlSttlmInd" element
     */
    public boolean isSetPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTLSTTLMIND$38) != 0;
        }
    }
    
    /**
     * Sets the "PrtlSttlmInd" element
     */
    public void setPrtlSttlmInd(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code.Enum prtlSttlmInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLMIND$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRTLSTTLMIND$38);
            }
            target.setEnumValue(prtlSttlmInd);
        }
    }
    
    /**
     * Sets (as xml) the "PrtlSttlmInd" element
     */
    public void xsetPrtlSttlmInd(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code prtlSttlmInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code)get_store().find_element_user(PRTLSTTLMIND$38, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code)get_store().add_element_user(PRTLSTTLMIND$38);
            }
            target.set(prtlSttlmInd);
        }
    }
    
    /**
     * Unsets the "PrtlSttlmInd" element
     */
    public void unsetPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTLSTTLMIND$38, 0);
        }
    }
    
    /**
     * Gets the "ElgblForColl" element
     */
    public boolean getElgblForColl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ELGBLFORCOLL$40, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ElgblForColl" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.YesNoIndicator xgetElgblForColl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(ELGBLFORCOLL$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "ElgblForColl" element
     */
    public boolean isSetElgblForColl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ELGBLFORCOLL$40) != 0;
        }
    }
    
    /**
     * Sets the "ElgblForColl" element
     */
    public void setElgblForColl(boolean elgblForColl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ELGBLFORCOLL$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ELGBLFORCOLL$40);
            }
            target.setBooleanValue(elgblForColl);
        }
    }
    
    /**
     * Sets (as xml) the "ElgblForColl" element
     */
    public void xsetElgblForColl(x05.x001.x024.isoStdIso20022TechXsdSese.YesNoIndicator elgblForColl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(ELGBLFORCOLL$40, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().add_element_user(ELGBLFORCOLL$40);
            }
            target.set(elgblForColl);
        }
    }
    
    /**
     * Unsets the "ElgblForColl" element
     */
    public void unsetElgblForColl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ELGBLFORCOLL$40, 0);
        }
    }
}
