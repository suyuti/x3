/*
 * XML Type:  OtherParties24
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML OtherParties24(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class OtherParties24Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24
{
    private static final long serialVersionUID = 1L;
    
    public OtherParties24Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INVSTR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Invstr");
    private static final javax.xml.namespace.QName QLFDFRGNINTRMY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "QlfdFrgnIntrmy");
    private static final javax.xml.namespace.QName STOCKXCHG$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "StockXchg");
    private static final javax.xml.namespace.QName TRADRGLTR$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "TradRgltr");
    private static final javax.xml.namespace.QName TRPTYAGT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "TrptyAgt");
    private static final javax.xml.namespace.QName BRKR$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Brkr");
    
    
    /**
     * Gets array of all "Invstr" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88[] getInvstrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INVSTR$0, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88[] result = new tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Invstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88 getInvstrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88)get_store().find_element_user(INVSTR$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Invstr" element
     */
    public int sizeOfInvstrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INVSTR$0);
        }
    }
    
    /**
     * Sets array of all "Invstr" element
     */
    public void setInvstrArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88[] invstrArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(invstrArray, INVSTR$0);
        }
    }
    
    /**
     * Sets ith "Invstr" element
     */
    public void setInvstrArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88 invstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88)get_store().find_element_user(INVSTR$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(invstr);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Invstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88 insertNewInvstr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88)get_store().insert_element_user(INVSTR$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Invstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88 addNewInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount88)get_store().add_element_user(INVSTR$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Invstr" element
     */
    public void removeInvstr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INVSTR$0, i);
        }
    }
    
    /**
     * Gets the "QlfdFrgnIntrmy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 getQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().find_element_user(QLFDFRGNINTRMY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "QlfdFrgnIntrmy" element
     */
    public boolean isSetQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QLFDFRGNINTRMY$2) != 0;
        }
    }
    
    /**
     * Sets the "QlfdFrgnIntrmy" element
     */
    public void setQlfdFrgnIntrmy(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 qlfdFrgnIntrmy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().find_element_user(QLFDFRGNINTRMY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().add_element_user(QLFDFRGNINTRMY$2);
            }
            target.set(qlfdFrgnIntrmy);
        }
    }
    
    /**
     * Appends and returns a new empty "QlfdFrgnIntrmy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 addNewQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().add_element_user(QLFDFRGNINTRMY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "QlfdFrgnIntrmy" element
     */
    public void unsetQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QLFDFRGNINTRMY$2, 0);
        }
    }
    
    /**
     * Gets the "StockXchg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 getStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92)get_store().find_element_user(STOCKXCHG$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StockXchg" element
     */
    public boolean isSetStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOCKXCHG$4) != 0;
        }
    }
    
    /**
     * Sets the "StockXchg" element
     */
    public void setStockXchg(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 stockXchg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92)get_store().find_element_user(STOCKXCHG$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92)get_store().add_element_user(STOCKXCHG$4);
            }
            target.set(stockXchg);
        }
    }
    
    /**
     * Appends and returns a new empty "StockXchg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 addNewStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92)get_store().add_element_user(STOCKXCHG$4);
            return target;
        }
    }
    
    /**
     * Unsets the "StockXchg" element
     */
    public void unsetStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOCKXCHG$4, 0);
        }
    }
    
    /**
     * Gets the "TradRgltr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 getTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92)get_store().find_element_user(TRADRGLTR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TradRgltr" element
     */
    public boolean isSetTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRADRGLTR$6) != 0;
        }
    }
    
    /**
     * Sets the "TradRgltr" element
     */
    public void setTradRgltr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 tradRgltr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92)get_store().find_element_user(TRADRGLTR$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92)get_store().add_element_user(TRADRGLTR$6);
            }
            target.set(tradRgltr);
        }
    }
    
    /**
     * Appends and returns a new empty "TradRgltr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 addNewTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount92)get_store().add_element_user(TRADRGLTR$6);
            return target;
        }
    }
    
    /**
     * Unsets the "TradRgltr" element
     */
    public void unsetTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRADRGLTR$6, 0);
        }
    }
    
    /**
     * Gets the "TrptyAgt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 getTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().find_element_user(TRPTYAGT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TrptyAgt" element
     */
    public boolean isSetTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRPTYAGT$8) != 0;
        }
    }
    
    /**
     * Sets the "TrptyAgt" element
     */
    public void setTrptyAgt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 trptyAgt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().find_element_user(TRPTYAGT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().add_element_user(TRPTYAGT$8);
            }
            target.set(trptyAgt);
        }
    }
    
    /**
     * Appends and returns a new empty "TrptyAgt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 addNewTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().add_element_user(TRPTYAGT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "TrptyAgt" element
     */
    public void unsetTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRPTYAGT$8, 0);
        }
    }
    
    /**
     * Gets the "Brkr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 getBrkr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().find_element_user(BRKR$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Brkr" element
     */
    public boolean isSetBrkr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRKR$10) != 0;
        }
    }
    
    /**
     * Sets the "Brkr" element
     */
    public void setBrkr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 brkr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().find_element_user(BRKR$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().add_element_user(BRKR$10);
            }
            target.set(brkr);
        }
    }
    
    /**
     * Appends and returns a new empty "Brkr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 addNewBrkr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount66)get_store().add_element_user(BRKR$10);
            return target;
        }
    }
    
    /**
     * Unsets the "Brkr" element
     */
    public void unsetBrkr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRKR$10, 0);
        }
    }
}
