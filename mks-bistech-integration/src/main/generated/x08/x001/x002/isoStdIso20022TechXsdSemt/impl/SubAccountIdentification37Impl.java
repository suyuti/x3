/*
 * XML Type:  SubAccountIdentification37
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML SubAccountIdentification37(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class SubAccountIdentification37Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification37
{
    private static final long serialVersionUID = 1L;
    
    public SubAccountIdentification37Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTOWNR$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "SfkpgAcct");
    private static final javax.xml.namespace.QName ACTVTYIND$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "ActvtyInd");
    private static final javax.xml.namespace.QName BALFORSUBACCT$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "BalForSubAcct");
    
    
    /**
     * Gets the "AcctOwnr" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$0, 0);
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
            return get_store().count_elements(ACCTOWNR$0) != 0;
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
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$0);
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
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$0);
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
            get_store().remove_element(ACCTOWNR$0, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14)get_store().find_element_user(SFKPGACCT$2, 0);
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
    public void setSfkpgAcct(x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14)get_store().find_element_user(SFKPGACCT$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14)get_store().add_element_user(SFKPGACCT$2);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14)get_store().add_element_user(SFKPGACCT$2);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTVTYIND$4, 0);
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
    public x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator xgetActvtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().find_element_user(ACTVTYIND$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTVTYIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTVTYIND$4);
            }
            target.setBooleanValue(actvtyInd);
        }
    }
    
    /**
     * Sets (as xml) the "ActvtyInd" element
     */
    public void xsetActvtyInd(x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator actvtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().find_element_user(ACTVTYIND$4, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().add_element_user(ACTVTYIND$4);
            }
            target.set(actvtyInd);
        }
    }
    
    /**
     * Gets array of all "BalForSubAcct" elements
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25[] getBalForSubAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BALFORSUBACCT$6, targetList);
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25[] result = new x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "BalForSubAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 getBalForSubAcctArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25)get_store().find_element_user(BALFORSUBACCT$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "BalForSubAcct" element
     */
    public int sizeOfBalForSubAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALFORSUBACCT$6);
        }
    }
    
    /**
     * Sets array of all "BalForSubAcct" element
     */
    public void setBalForSubAcctArray(x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25[] balForSubAcctArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(balForSubAcctArray, BALFORSUBACCT$6);
        }
    }
    
    /**
     * Sets ith "BalForSubAcct" element
     */
    public void setBalForSubAcctArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 balForSubAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25)get_store().find_element_user(BALFORSUBACCT$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(balForSubAcct);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalForSubAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 insertNewBalForSubAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25)get_store().insert_element_user(BALFORSUBACCT$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalForSubAcct" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 addNewBalForSubAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25)get_store().add_element_user(BALFORSUBACCT$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "BalForSubAcct" element
     */
    public void removeBalForSubAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALFORSUBACCT$6, i);
        }
    }
}
