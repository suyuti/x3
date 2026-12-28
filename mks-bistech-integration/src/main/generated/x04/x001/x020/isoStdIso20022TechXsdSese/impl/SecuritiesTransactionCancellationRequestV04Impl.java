/*
 * XML Type:  SecuritiesTransactionCancellationRequestV04
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SecuritiesTransactionCancellationRequestV04(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public class SecuritiesTransactionCancellationRequestV04Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesTransactionCancellationRequestV04Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTOWNRTXID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "AcctOwnrTxId");
    private static final javax.xml.namespace.QName ACCTSVCRTXID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "AcctSvcrTxId");
    private static final javax.xml.namespace.QName MKTINFRSTRCTRTXID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "MktInfrstrctrTxId");
    private static final javax.xml.namespace.QName PRCRTXID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "PrcrTxId");
    private static final javax.xml.namespace.QName ACCTOWNR$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "SfkpgAcct");
    private static final javax.xml.namespace.QName TXDTLS$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "TxDtls");
    private static final javax.xml.namespace.QName FXCXL$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "FxCxl");
    private static final javax.xml.namespace.QName SPLMTRYDATA$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "SplmtryData");
    
    
    /**
     * Gets the "AcctOwnrTxId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice getAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice)get_store().find_element_user(ACCTOWNRTXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AcctOwnrTxId" element
     */
    public void setAcctOwnrTxId(x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice)get_store().find_element_user(ACCTOWNRTXID$0, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice)get_store().add_element_user(ACCTOWNRTXID$0);
            }
            target.set(acctOwnrTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnrTxId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice addNewAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice)get_store().add_element_user(ACCTOWNRTXID$0);
            return target;
        }
    }
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    public java.lang.String getAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctSvcrTxId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text xgetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctSvcrTxId" element
     */
    public boolean isSetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSVCRTXID$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctSvcrTxId" element
     */
    public void setAcctSvcrTxId(java.lang.String acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTSVCRTXID$2);
            }
            target.setStringValue(acctSvcrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "AcctSvcrTxId" element
     */
    public void xsetAcctSvcrTxId(x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$2, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ACCTSVCRTXID$2);
            }
            target.set(acctSvcrTxId);
        }
    }
    
    /**
     * Unsets the "AcctSvcrTxId" element
     */
    public void unsetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSVCRTXID$2, 0);
        }
    }
    
    /**
     * Gets the "MktInfrstrctrTxId" element
     */
    public java.lang.String getMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MktInfrstrctrTxId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text xgetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "MktInfrstrctrTxId" element
     */
    public boolean isSetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTINFRSTRCTRTXID$4) != 0;
        }
    }
    
    /**
     * Sets the "MktInfrstrctrTxId" element
     */
    public void setMktInfrstrctrTxId(java.lang.String mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKTINFRSTRCTRTXID$4);
            }
            target.setStringValue(mktInfrstrctrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "MktInfrstrctrTxId" element
     */
    public void xsetMktInfrstrctrTxId(x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(MKTINFRSTRCTRTXID$4);
            }
            target.set(mktInfrstrctrTxId);
        }
    }
    
    /**
     * Unsets the "MktInfrstrctrTxId" element
     */
    public void unsetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTINFRSTRCTRTXID$4, 0);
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
    public x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text xgetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCRTXID$6, 0);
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
    public void xsetPrcrTxId(x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text prcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCRTXID$6, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(PRCRTXID$6);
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
     * Gets the "AcctOwnr" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$8, 0);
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
            return get_store().count_elements(ACCTOWNR$8) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnr" element
     */
    public void setAcctOwnr(x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$8, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$8);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$8);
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
            get_store().remove_element(ACCTOWNR$8, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$10, 0);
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
    public void setSfkpgAcct(x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$10, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$10);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$10);
            return target;
        }
    }
    
    /**
     * Gets the "TxDtls" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 getTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28)get_store().find_element_user(TXDTLS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TxDtls" element
     */
    public boolean isSetTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TXDTLS$12) != 0;
        }
    }
    
    /**
     * Sets the "TxDtls" element
     */
    public void setTxDtls(x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 txDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28)get_store().find_element_user(TXDTLS$12, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28)get_store().add_element_user(TXDTLS$12);
            }
            target.set(txDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 addNewTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28)get_store().add_element_user(TXDTLS$12);
            return target;
        }
    }
    
    /**
     * Unsets the "TxDtls" element
     */
    public void unsetTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TXDTLS$12, 0);
        }
    }
    
    /**
     * Gets the "FxCxl" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice getFxCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice)get_store().find_element_user(FXCXL$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FxCxl" element
     */
    public boolean isSetFxCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FXCXL$14) != 0;
        }
    }
    
    /**
     * Sets the "FxCxl" element
     */
    public void setFxCxl(x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice fxCxl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice)get_store().find_element_user(FXCXL$14, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice)get_store().add_element_user(FXCXL$14);
            }
            target.set(fxCxl);
        }
    }
    
    /**
     * Appends and returns a new empty "FxCxl" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice addNewFxCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice)get_store().add_element_user(FXCXL$14);
            return target;
        }
    }
    
    /**
     * Unsets the "FxCxl" element
     */
    public void unsetFxCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FXCXL$14, 0);
        }
    }
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$16, targetList);
            x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1[] result = new x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SplmtryData" element
     */
    public int sizeOfSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPLMTRYDATA$16);
        }
    }
    
    /**
     * Sets array of all "SplmtryData" element
     */
    public void setSplmtryDataArray(x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1[] splmtryDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(splmtryDataArray, SPLMTRYDATA$16);
        }
    }
    
    /**
     * Sets ith "SplmtryData" element
     */
    public void setSplmtryDataArray(int i, x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(splmtryData);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$16);
            return target;
        }
    }
    
    /**
     * Removes the ith "SplmtryData" element
     */
    public void removeSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPLMTRYDATA$16, i);
        }
    }
}
