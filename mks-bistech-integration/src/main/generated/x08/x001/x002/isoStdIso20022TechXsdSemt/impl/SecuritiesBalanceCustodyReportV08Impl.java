/*
 * XML Type:  SecuritiesBalanceCustodyReportV08
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML SecuritiesBalanceCustodyReportV08(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class SecuritiesBalanceCustodyReportV08Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesBalanceCustodyReportV08Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PGNTN$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Pgntn");
    private static final javax.xml.namespace.QName STMTGNLDTLS$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "StmtGnlDtls");
    private static final javax.xml.namespace.QName ACCTOWNR$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "AcctOwnr");
    private static final javax.xml.namespace.QName ACCTSVCR$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "AcctSvcr");
    private static final javax.xml.namespace.QName SFKPGACCT$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "SfkpgAcct");
    private static final javax.xml.namespace.QName INTRMYINF$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "IntrmyInf");
    private static final javax.xml.namespace.QName BALFORACCT$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "BalForAcct");
    private static final javax.xml.namespace.QName SUBACCTDTLS$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "SubAcctDtls");
    private static final javax.xml.namespace.QName ACCTBASECCYTTLAMTS$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "AcctBaseCcyTtlAmts");
    
    
    /**
     * Gets the "Pgntn" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination getPgntn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination)get_store().find_element_user(PGNTN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Pgntn" element
     */
    public void setPgntn(x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination pgntn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination)get_store().find_element_user(PGNTN$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination)get_store().add_element_user(PGNTN$0);
            }
            target.set(pgntn);
        }
    }
    
    /**
     * Appends and returns a new empty "Pgntn" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination addNewPgntn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Pagination)get_store().add_element_user(PGNTN$0);
            return target;
        }
    }
    
    /**
     * Gets the "StmtGnlDtls" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33 getStmtGnlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33)get_store().find_element_user(STMTGNLDTLS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "StmtGnlDtls" element
     */
    public void setStmtGnlDtls(x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33 stmtGnlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33)get_store().find_element_user(STMTGNLDTLS$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33)get_store().add_element_user(STMTGNLDTLS$2);
            }
            target.set(stmtGnlDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "StmtGnlDtls" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33 addNewStmtGnlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Statement33)get_store().add_element_user(STMTGNLDTLS$2);
            return target;
        }
    }
    
    /**
     * Gets the "AcctOwnr" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$4, 0);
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
            return get_store().count_elements(ACCTOWNR$4) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnr" element
     */
    public void setAcctOwnr(x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$4, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$4);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$4);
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
            get_store().remove_element(ACCTOWNR$4, 0);
        }
    }
    
    /**
     * Gets the "AcctSvcr" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice getAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().find_element_user(ACCTSVCR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctSvcr" element
     */
    public boolean isSetAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSVCR$6) != 0;
        }
    }
    
    /**
     * Sets the "AcctSvcr" element
     */
    public void setAcctSvcr(x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice acctSvcr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().find_element_user(ACCTSVCR$6, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().add_element_user(ACCTSVCR$6);
            }
            target.set(acctSvcr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctSvcr" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice addNewAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().add_element_user(ACCTSVCR$6);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctSvcr" element
     */
    public void unsetAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSVCR$6, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11)get_store().find_element_user(SFKPGACCT$8, 0);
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
    public void setSfkpgAcct(x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11)get_store().find_element_user(SFKPGACCT$8, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11)get_store().add_element_user(SFKPGACCT$8);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11)get_store().add_element_user(SFKPGACCT$8);
            return target;
        }
    }
    
    /**
     * Gets array of all "IntrmyInf" elements
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23[] getIntrmyInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTRMYINF$10, targetList);
            x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23[] result = new x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "IntrmyInf" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 getIntrmyInfArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23)get_store().find_element_user(INTRMYINF$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "IntrmyInf" element
     */
    public int sizeOfIntrmyInfArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRMYINF$10);
        }
    }
    
    /**
     * Sets array of all "IntrmyInf" element
     */
    public void setIntrmyInfArray(x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23[] intrmyInfArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(intrmyInfArray, INTRMYINF$10);
        }
    }
    
    /**
     * Sets ith "IntrmyInf" element
     */
    public void setIntrmyInfArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 intrmyInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23)get_store().find_element_user(INTRMYINF$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(intrmyInf);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntrmyInf" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 insertNewIntrmyInf(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23)get_store().insert_element_user(INTRMYINF$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntrmyInf" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 addNewIntrmyInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23)get_store().add_element_user(INTRMYINF$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "IntrmyInf" element
     */
    public void removeIntrmyInf(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRMYINF$10, i);
        }
    }
    
    /**
     * Gets array of all "BalForAcct" elements
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25[] getBalForAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BALFORACCT$12, targetList);
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25[] result = new x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "BalForAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 getBalForAcctArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25)get_store().find_element_user(BALFORACCT$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "BalForAcct" element
     */
    public int sizeOfBalForAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALFORACCT$12);
        }
    }
    
    /**
     * Sets array of all "BalForAcct" element
     */
    public void setBalForAcctArray(x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25[] balForAcctArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(balForAcctArray, BALFORACCT$12);
        }
    }
    
    /**
     * Sets ith "BalForAcct" element
     */
    public void setBalForAcctArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 balForAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25)get_store().find_element_user(BALFORACCT$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(balForAcct);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalForAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 insertNewBalForAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25)get_store().insert_element_user(BALFORACCT$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalForAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 addNewBalForAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25)get_store().add_element_user(BALFORACCT$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "BalForAcct" element
     */
    public void removeBalForAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALFORACCT$12, i);
        }
    }
    
    /**
     * Gets array of all "SubAcctDtls" elements
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37[] getSubAcctDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SUBACCTDTLS$14, targetList);
            x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37[] result = new x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SubAcctDtls" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37 getSubAcctDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37)get_store().find_element_user(SUBACCTDTLS$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SubAcctDtls" element
     */
    public int sizeOfSubAcctDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBACCTDTLS$14);
        }
    }
    
    /**
     * Sets array of all "SubAcctDtls" element
     */
    public void setSubAcctDtlsArray(x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37[] subAcctDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(subAcctDtlsArray, SUBACCTDTLS$14);
        }
    }
    
    /**
     * Sets ith "SubAcctDtls" element
     */
    public void setSubAcctDtlsArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37 subAcctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37)get_store().find_element_user(SUBACCTDTLS$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(subAcctDtls);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SubAcctDtls" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37 insertNewSubAcctDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37)get_store().insert_element_user(SUBACCTDTLS$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SubAcctDtls" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37 addNewSubAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37)get_store().add_element_user(SUBACCTDTLS$14);
            return target;
        }
    }
    
    /**
     * Removes the ith "SubAcctDtls" element
     */
    public void removeSubAcctDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBACCTDTLS$14, i);
        }
    }
    
    /**
     * Gets the "AcctBaseCcyTtlAmts" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 getAcctBaseCcyTtlAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1)get_store().find_element_user(ACCTBASECCYTTLAMTS$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctBaseCcyTtlAmts" element
     */
    public boolean isSetAcctBaseCcyTtlAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTBASECCYTTLAMTS$16) != 0;
        }
    }
    
    /**
     * Sets the "AcctBaseCcyTtlAmts" element
     */
    public void setAcctBaseCcyTtlAmts(x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 acctBaseCcyTtlAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1)get_store().find_element_user(ACCTBASECCYTTLAMTS$16, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1)get_store().add_element_user(ACCTBASECCYTTLAMTS$16);
            }
            target.set(acctBaseCcyTtlAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctBaseCcyTtlAmts" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 addNewAcctBaseCcyTtlAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1)get_store().add_element_user(ACCTBASECCYTTLAMTS$16);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctBaseCcyTtlAmts" element
     */
    public void unsetAcctBaseCcyTtlAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTBASECCYTTLAMTS$16, 0);
        }
    }
}
