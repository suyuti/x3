/*
 * XML Type:  SubBalanceInformation11
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML SubBalanceInformation11(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class SubBalanceInformation11Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11
{
    private static final long serialVersionUID = 1L;
    
    public SubBalanceInformation11Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SUBBALTP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "SubBalTp");
    private static final javax.xml.namespace.QName QTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Qty");
    private static final javax.xml.namespace.QName SUBBALADDTLDTLS$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "SubBalAddtlDtls");
    private static final javax.xml.namespace.QName QTYBRKDWN$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "QtyBrkdwn");
    private static final javax.xml.namespace.QName ADDTLBALBRKDWNDTLS$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AddtlBalBrkdwnDtls");
    
    
    /**
     * Gets the "SubBalTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice getSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice)get_store().find_element_user(SUBBALTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SubBalTp" element
     */
    public void setSubBalTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice subBalTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice)get_store().find_element_user(SUBBALTP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice)get_store().add_element_user(SUBBALTP$0);
            }
            target.set(subBalTp);
        }
    }
    
    /**
     * Appends and returns a new empty "SubBalTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice addNewSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice)get_store().add_element_user(SUBBALTP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Qty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice)get_store().find_element_user(QTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Qty" element
     */
    public void setQty(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice)get_store().find_element_user(QTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice)get_store().add_element_user(QTY$2);
            }
            target.set(qty);
        }
    }
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice addNewQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice)get_store().add_element_user(QTY$2);
            return target;
        }
    }
    
    /**
     * Gets the "SubBalAddtlDtls" element
     */
    public java.lang.String getSubBalAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBBALADDTLDTLS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubBalAddtlDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text xgetSubBalAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text)get_store().find_element_user(SUBBALADDTLDTLS$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubBalAddtlDtls" element
     */
    public boolean isSetSubBalAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBBALADDTLDTLS$4) != 0;
        }
    }
    
    /**
     * Sets the "SubBalAddtlDtls" element
     */
    public void setSubBalAddtlDtls(java.lang.String subBalAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBBALADDTLDTLS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBBALADDTLDTLS$4);
            }
            target.setStringValue(subBalAddtlDtls);
        }
    }
    
    /**
     * Sets (as xml) the "SubBalAddtlDtls" element
     */
    public void xsetSubBalAddtlDtls(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text subBalAddtlDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text)get_store().find_element_user(SUBBALADDTLDTLS$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text)get_store().add_element_user(SUBBALADDTLDTLS$4);
            }
            target.set(subBalAddtlDtls);
        }
    }
    
    /**
     * Unsets the "SubBalAddtlDtls" element
     */
    public void unsetSubBalAddtlDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBBALADDTLDTLS$4, 0);
        }
    }
    
    /**
     * Gets array of all "QtyBrkdwn" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[] getQtyBrkdwnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(QTYBRKDWN$6, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 getQtyBrkdwnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().find_element_user(QTYBRKDWN$6, i);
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
            return get_store().count_elements(QTYBRKDWN$6);
        }
    }
    
    /**
     * Sets array of all "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[] qtyBrkdwnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(qtyBrkdwnArray, QTYBRKDWN$6);
        }
    }
    
    /**
     * Sets ith "QtyBrkdwn" element
     */
    public void setQtyBrkdwnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 qtyBrkdwn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().find_element_user(QTYBRKDWN$6, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 insertNewQtyBrkdwn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().insert_element_user(QTYBRKDWN$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 addNewQtyBrkdwn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23)get_store().add_element_user(QTYBRKDWN$6);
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
            get_store().remove_element(QTYBRKDWN$6, i);
        }
    }
    
    /**
     * Gets array of all "AddtlBalBrkdwnDtls" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[] getAddtlBalBrkdwnDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDTLBALBRKDWNDTLS$8, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AddtlBalBrkdwnDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 getAddtlBalBrkdwnDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().find_element_user(ADDTLBALBRKDWNDTLS$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AddtlBalBrkdwnDtls" element
     */
    public int sizeOfAddtlBalBrkdwnDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLBALBRKDWNDTLS$8);
        }
    }
    
    /**
     * Sets array of all "AddtlBalBrkdwnDtls" element
     */
    public void setAddtlBalBrkdwnDtlsArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[] addtlBalBrkdwnDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addtlBalBrkdwnDtlsArray, ADDTLBALBRKDWNDTLS$8);
        }
    }
    
    /**
     * Sets ith "AddtlBalBrkdwnDtls" element
     */
    public void setAddtlBalBrkdwnDtlsArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 addtlBalBrkdwnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().find_element_user(ADDTLBALBRKDWNDTLS$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(addtlBalBrkdwnDtls);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AddtlBalBrkdwnDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 insertNewAddtlBalBrkdwnDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().insert_element_user(ADDTLBALBRKDWNDTLS$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AddtlBalBrkdwnDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 addNewAddtlBalBrkdwnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11)get_store().add_element_user(ADDTLBALBRKDWNDTLS$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "AddtlBalBrkdwnDtls" element
     */
    public void removeAddtlBalBrkdwnDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLBALBRKDWNDTLS$8, i);
        }
    }
}
