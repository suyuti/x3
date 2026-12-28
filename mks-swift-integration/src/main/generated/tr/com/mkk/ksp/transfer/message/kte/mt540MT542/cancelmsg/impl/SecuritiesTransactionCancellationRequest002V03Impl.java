/*
 * XML Type:  SecuritiesTransactionCancellationRequest002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML SecuritiesTransactionCancellationRequest002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class SecuritiesTransactionCancellationRequest002V03Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesTransactionCancellationRequest002V03Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTOWNRTXID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "AcctOwnrTxId");
    private static final javax.xml.namespace.QName ACCTSVCRTXID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "AcctSvcrTxId");
    private static final javax.xml.namespace.QName MKTINFRSTRCTRTXID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "MktInfrstrctrTxId");
    private static final javax.xml.namespace.QName PRCRTXID$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "PrcrTxId");
    private static final javax.xml.namespace.QName ACCTOWNR$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SfkpgAcct");
    private static final javax.xml.namespace.QName TXDTLS$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "TxDtls");
    private static final javax.xml.namespace.QName FXCXL$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "FxCxl");
    private static final javax.xml.namespace.QName SPLMTRYDATA$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SplmtryData");
    
    
    /**
     * Gets the "AcctOwnrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice getAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice)get_store().find_element_user(ACCTOWNRTXID$0, 0);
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
    public void setAcctOwnrTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice acctOwnrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice)get_store().find_element_user(ACCTOWNRTXID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice)get_store().add_element_user(ACCTOWNRTXID$0);
            }
            target.set(acctOwnrTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice addNewAcctOwnrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice)get_store().add_element_user(ACCTOWNRTXID$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text xgetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(ACCTSVCRTXID$2, 0);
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
    public void xsetAcctSvcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(ACCTSVCRTXID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(ACCTSVCRTXID$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text xgetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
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
    public void xsetMktInfrstrctrTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(MKTINFRSTRCTRTXID$4);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text xgetPrcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRCRTXID$6, 0);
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
    public void xsetPrcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text prcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRCRTXID$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(PRCRTXID$6);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$8, 0);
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
    public void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$8);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$8);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$10, 0);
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
    public void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$10);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$10);
            return target;
        }
    }
    
    /**
     * Gets the "TxDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44 getTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44)get_store().find_element_user(TXDTLS$12, 0);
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
    public void setTxDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44 txDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44)get_store().find_element_user(TXDTLS$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44)get_store().add_element_user(TXDTLS$12);
            }
            target.set(txDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44 addNewTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44)get_store().add_element_user(TXDTLS$12);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice getFxCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice)get_store().find_element_user(FXCXL$14, 0);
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
    public void setFxCxl(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice fxCxl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice)get_store().find_element_user(FXCXL$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice)get_store().add_element_user(FXCXL$14);
            }
            target.set(fxCxl);
        }
    }
    
    /**
     * Appends and returns a new empty "FxCxl" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice addNewFxCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice)get_store().add_element_user(FXCXL$14);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$16, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1[] result = new tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$16, i);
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
    public void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1[] splmtryDataArray)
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
    public void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$16, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$16);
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
