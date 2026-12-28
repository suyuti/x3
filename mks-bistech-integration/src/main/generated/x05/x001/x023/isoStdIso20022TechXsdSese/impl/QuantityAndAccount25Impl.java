/*
 * XML Type:  QuantityAndAccount25
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML QuantityAndAccount25(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class QuantityAndAccount25Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25
{
    private static final long serialVersionUID = 1L;
    
    public QuantityAndAccount25Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STTLMQTY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SttlmQty");
    private static final javax.xml.namespace.QName DNMTNCHC$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "DnmtnChc");
    private static final javax.xml.namespace.QName ACCTOWNR$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SfkpgAcct");
    private static final javax.xml.namespace.QName CSHACCT$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CshAcct");
    private static final javax.xml.namespace.QName SFKPGPLC$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SfkpgPlc");
    private static final javax.xml.namespace.QName QTYBRKDWN$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "QtyBrkdwn");
    
    
    /**
     * Gets the "SttlmQty" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice getSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLMQTY$0, 0);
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
    public void setSttlmQty(x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice sttlmQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().find_element_user(STTLMQTY$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLMQTY$0);
            }
            target.set(sttlmQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice addNewSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Quantity6Choice)get_store().add_element_user(STTLMQTY$0);
            return target;
        }
    }
    
    /**
     * Gets the "DnmtnChc" element
     */
    public java.lang.String getDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCHC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DnmtnChc" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text xgetDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(DNMTNCHC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "DnmtnChc" element
     */
    public boolean isSetDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DNMTNCHC$2) != 0;
        }
    }
    
    /**
     * Sets the "DnmtnChc" element
     */
    public void setDnmtnChc(java.lang.String dnmtnChc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCHC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DNMTNCHC$2);
            }
            target.setStringValue(dnmtnChc);
        }
    }
    
    /**
     * Sets (as xml) the "DnmtnChc" element
     */
    public void xsetDnmtnChc(x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text dnmtnChc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(DNMTNCHC$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text)get_store().add_element_user(DNMTNCHC$2);
            }
            target.set(dnmtnChc);
        }
    }
    
    /**
     * Unsets the "DnmtnChc" element
     */
    public void unsetDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DNMTNCHC$2, 0);
        }
    }
    
    /**
     * Gets the "AcctOwnr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$4, 0);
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
    public void setAcctOwnr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(ACCTOWNR$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$4);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(ACCTOWNR$4);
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
     * Gets the "SfkpgAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$6, 0);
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
    public void setSfkpgAcct(x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$6);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$6);
            return target;
        }
    }
    
    /**
     * Gets the "CshAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice getCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(CSHACCT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CshAcct" element
     */
    public boolean isSetCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CSHACCT$8) != 0;
        }
    }
    
    /**
     * Sets the "CshAcct" element
     */
    public void setCshAcct(x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice cshAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(CSHACCT$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(CSHACCT$8);
            }
            target.set(cshAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice addNewCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(CSHACCT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "CshAcct" element
     */
    public void unsetCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CSHACCT$8, 0);
        }
    }
    
    /**
     * Gets the "SfkpgPlc" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$10, 0);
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
            return get_store().count_elements(SFKPGPLC$10) != 0;
        }
    }
    
    /**
     * Sets the "SfkpgPlc" element
     */
    public void setSfkpgPlc(x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice sfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().find_element_user(SFKPGPLC$10, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$10);
            }
            target.set(sfkpgPlc);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice addNewSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice)get_store().add_element_user(SFKPGPLC$10);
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
            get_store().remove_element(SFKPGPLC$10, 0);
        }
    }
    
    /**
     * Gets array of all "QtyBrkdwn" elements
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13[] getQtyBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(QTYBRKDWN$12, targetList);
            x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13[] result = new x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13 getQtyBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13)get_store().find_element_user(QTYBRKDWN$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "QtyBrkdwn" element
     */
    public int sizeOfQtyBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTYBRKDWN$12);
        }
    }
    
    /**
     * Sets array of all "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13[] qtyBrkdwnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(qtyBrkdwnArray, QTYBRKDWN$12);
        }
    }
    
    /**
     * Sets ith "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(int i, x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13 qtyBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13)get_store().find_element_user(QTYBRKDWN$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(qtyBrkdwn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "QtyBrkdwn" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13 insertNewQtyBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13)get_store().insert_element_user(QTYBRKDWN$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13 addNewQtyBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.QuantityBreakdown13)get_store().add_element_user(QTYBRKDWN$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "QtyBrkdwn" element
     */
    public void removeQtyBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTYBRKDWN$12, i);
        }
    }
}
