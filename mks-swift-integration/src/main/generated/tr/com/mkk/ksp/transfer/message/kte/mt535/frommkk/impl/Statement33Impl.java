/*
 * XML Type:  Statement33
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML Statement33(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class Statement33Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33
{
    private static final long serialVersionUID = 1L;
    
    public Statement33Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RPTNB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "RptNb");
    private static final javax.xml.namespace.QName QRYREF$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "QryRef");
    private static final javax.xml.namespace.QName STMTID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "StmtId");
    private static final javax.xml.namespace.QName STMTDTTM$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "StmtDtTm");
    private static final javax.xml.namespace.QName FRQCY$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Frqcy");
    private static final javax.xml.namespace.QName UPDTP$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "UpdTp");
    private static final javax.xml.namespace.QName STMTBSIS$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "StmtBsis");
    private static final javax.xml.namespace.QName ACTVTYIND$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "ActvtyInd");
    private static final javax.xml.namespace.QName SUBACCTIND$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "SubAcctInd");
    
    
    /**
     * Gets the "RptNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice getRptNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice)get_store().find_element_user(RPTNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RptNb" element
     */
    public boolean isSetRptNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RPTNB$0) != 0;
        }
    }
    
    /**
     * Sets the "RptNb" element
     */
    public void setRptNb(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice rptNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice)get_store().find_element_user(RPTNB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice)get_store().add_element_user(RPTNB$0);
            }
            target.set(rptNb);
        }
    }
    
    /**
     * Appends and returns a new empty "RptNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice addNewRptNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice)get_store().add_element_user(RPTNB$0);
            return target;
        }
    }
    
    /**
     * Unsets the "RptNb" element
     */
    public void unsetRptNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RPTNB$0, 0);
        }
    }
    
    /**
     * Gets the "QryRef" element
     */
    public java.lang.String getQryRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QRYREF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "QryRef" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text xgetQryRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(QRYREF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "QryRef" element
     */
    public boolean isSetQryRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QRYREF$2) != 0;
        }
    }
    
    /**
     * Sets the "QryRef" element
     */
    public void setQryRef(java.lang.String qryRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(QRYREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(QRYREF$2);
            }
            target.setStringValue(qryRef);
        }
    }
    
    /**
     * Sets (as xml) the "QryRef" element
     */
    public void xsetQryRef(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text qryRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(QRYREF$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().add_element_user(QRYREF$2);
            }
            target.set(qryRef);
        }
    }
    
    /**
     * Unsets the "QryRef" element
     */
    public void unsetQryRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QRYREF$2, 0);
        }
    }
    
    /**
     * Gets the "StmtId" element
     */
    public java.lang.String getStmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STMTID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StmtId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text xgetStmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(STMTID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "StmtId" element
     */
    public boolean isSetStmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STMTID$4) != 0;
        }
    }
    
    /**
     * Sets the "StmtId" element
     */
    public void setStmtId(java.lang.String stmtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STMTID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STMTID$4);
            }
            target.setStringValue(stmtId);
        }
    }
    
    /**
     * Sets (as xml) the "StmtId" element
     */
    public void xsetStmtId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text stmtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(STMTID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().add_element_user(STMTID$4);
            }
            target.set(stmtId);
        }
    }
    
    /**
     * Unsets the "StmtId" element
     */
    public void unsetStmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STMTID$4, 0);
        }
    }
    
    /**
     * Gets the "StmtDtTm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice getStmtDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().find_element_user(STMTDTTM$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "StmtDtTm" element
     */
    public void setStmtDtTm(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice stmtDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().find_element_user(STMTDTTM$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().add_element_user(STMTDTTM$6);
            }
            target.set(stmtDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "StmtDtTm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice addNewStmtDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice)get_store().add_element_user(STMTDTTM$6);
            return target;
        }
    }
    
    /**
     * Gets the "Frqcy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice getFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice)get_store().find_element_user(FRQCY$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Frqcy" element
     */
    public void setFrqcy(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice frqcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice)get_store().find_element_user(FRQCY$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice)get_store().add_element_user(FRQCY$8);
            }
            target.set(frqcy);
        }
    }
    
    /**
     * Appends and returns a new empty "Frqcy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice addNewFrqcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice)get_store().add_element_user(FRQCY$8);
            return target;
        }
    }
    
    /**
     * Gets the "UpdTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice getUpdTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice)get_store().find_element_user(UPDTP$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "UpdTp" element
     */
    public void setUpdTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice updTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice)get_store().find_element_user(UPDTP$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice)get_store().add_element_user(UPDTP$10);
            }
            target.set(updTp);
        }
    }
    
    /**
     * Appends and returns a new empty "UpdTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice addNewUpdTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice)get_store().add_element_user(UPDTP$10);
            return target;
        }
    }
    
    /**
     * Gets the "StmtBsis" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice getStmtBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice)get_store().find_element_user(STMTBSIS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "StmtBsis" element
     */
    public void setStmtBsis(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice stmtBsis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice)get_store().find_element_user(STMTBSIS$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice)get_store().add_element_user(STMTBSIS$12);
            }
            target.set(stmtBsis);
        }
    }
    
    /**
     * Appends and returns a new empty "StmtBsis" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice addNewStmtBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice)get_store().add_element_user(STMTBSIS$12);
            return target;
        }
    }
    
    /**
     * Gets the "ActvtyInd" element
     */
    public boolean getActvtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTVTYIND$14, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActvtyInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator xgetActvtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(ACTVTYIND$14, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ActvtyInd" element
     */
    public void setActvtyInd(boolean actvtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTVTYIND$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTVTYIND$14);
            }
            target.setBooleanValue(actvtyInd);
        }
    }
    
    /**
     * Sets (as xml) the "ActvtyInd" element
     */
    public void xsetActvtyInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator actvtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(ACTVTYIND$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().add_element_user(ACTVTYIND$14);
            }
            target.set(actvtyInd);
        }
    }
    
    /**
     * Gets the "SubAcctInd" element
     */
    public boolean getSubAcctInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCTIND$16, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubAcctInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator xgetSubAcctInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(SUBACCTIND$16, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SubAcctInd" element
     */
    public void setSubAcctInd(boolean subAcctInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCTIND$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACCTIND$16);
            }
            target.setBooleanValue(subAcctInd);
        }
    }
    
    /**
     * Sets (as xml) the "SubAcctInd" element
     */
    public void xsetSubAcctInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator subAcctInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(SUBACCTIND$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().add_element_user(SUBACCTIND$16);
            }
            target.set(subAcctInd);
        }
    }
}
