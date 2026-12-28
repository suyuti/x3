/*
 * XML Type:  QuantityAndAccount34
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML QuantityAndAccount34(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class QuantityAndAccount34Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34
{
    private static final long serialVersionUID = 1L;
    
    public QuantityAndAccount34Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STTLMQTY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SttlmQty");
    private static final javax.xml.namespace.QName DNMTNCHC$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "DnmtnChc");
    private static final javax.xml.namespace.QName ACCTOWNR$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SfkpgAcct");
    private static final javax.xml.namespace.QName CSHACCT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "CshAcct");
    private static final javax.xml.namespace.QName SFKPGPLC$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SfkpgPlc");
    private static final javax.xml.namespace.QName QTYBRKDWN$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "QtyBrkdwn");
    
    
    /**
     * Gets the "SttlmQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice getSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice)get_store().find_element_user(STTLMQTY$0, 0);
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
    public void setSttlmQty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice sttlmQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice)get_store().find_element_user(STTLMQTY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice)get_store().add_element_user(STTLMQTY$0);
            }
            target.set(sttlmQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice addNewSttlmQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Quantity10Choice)get_store().add_element_user(STTLMQTY$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text xgetDnmtnChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text)get_store().find_element_user(DNMTNCHC$2, 0);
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
    public void xsetDnmtnChc(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text dnmtnChc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text)get_store().find_element_user(DNMTNCHC$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text)get_store().add_element_user(DNMTNCHC$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$4, 0);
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
    public void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$4);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$4);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$6, 0);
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
    public void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$6);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$6);
            return target;
        }
    }
    
    /**
     * Gets the "CshAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice getCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(CSHACCT$8, 0);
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
    public void setCshAcct(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice cshAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(CSHACCT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(CSHACCT$8);
            }
            target.set(cshAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice addNewCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(CSHACCT$8);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice)get_store().find_element_user(SFKPGPLC$10, 0);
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
    public void setSfkpgPlc(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice sfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice)get_store().find_element_user(SFKPGPLC$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice)get_store().add_element_user(SFKPGPLC$10);
            }
            target.set(sfkpgPlc);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice addNewSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SafekeepingPlaceFormat4Choice)get_store().add_element_user(SFKPGPLC$10);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18[] getQtyBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(QTYBRKDWN$12, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18[] result = new tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18 getQtyBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18)get_store().find_element_user(QTYBRKDWN$12, i);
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
    public void setQtyBrkdwnArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18[] qtyBrkdwnArray)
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
    public void setQtyBrkdwnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18 qtyBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18)get_store().find_element_user(QTYBRKDWN$12, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18 insertNewQtyBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18)get_store().insert_element_user(QTYBRKDWN$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18 addNewQtyBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityBreakdown18)get_store().add_element_user(QTYBRKDWN$12);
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
