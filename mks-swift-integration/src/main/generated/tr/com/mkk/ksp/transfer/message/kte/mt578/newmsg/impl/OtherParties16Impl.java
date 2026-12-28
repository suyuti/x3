/*
 * XML Type:  OtherParties16
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML OtherParties16(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class OtherParties16Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16
{
    private static final long serialVersionUID = 1L;
    
    public OtherParties16Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INVSTR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "Invstr");
    private static final javax.xml.namespace.QName QLFDFRGNINTRMY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "QlfdFrgnIntrmy");
    private static final javax.xml.namespace.QName STOCKXCHG$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "StockXchg");
    private static final javax.xml.namespace.QName TRADRGLTR$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TradRgltr");
    private static final javax.xml.namespace.QName TRPTYAGT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TrptyAgt");
    
    
    /**
     * Gets the "Invstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice getInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice)get_store().find_element_user(INVSTR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Invstr" element
     */
    public boolean isSetInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INVSTR$0) != 0;
        }
    }
    
    /**
     * Sets the "Invstr" element
     */
    public void setInvstr(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice invstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice)get_store().find_element_user(INVSTR$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice)get_store().add_element_user(INVSTR$0);
            }
            target.set(invstr);
        }
    }
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice addNewInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification60Choice)get_store().add_element_user(INVSTR$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Invstr" element
     */
    public void unsetInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INVSTR$0, 0);
        }
    }
    
    /**
     * Gets the "QlfdFrgnIntrmy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice getQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().find_element_user(QLFDFRGNINTRMY$2, 0);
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
    public void setQlfdFrgnIntrmy(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice qlfdFrgnIntrmy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().find_element_user(QLFDFRGNINTRMY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().add_element_user(QLFDFRGNINTRMY$2);
            }
            target.set(qlfdFrgnIntrmy);
        }
    }
    
    /**
     * Appends and returns a new empty "QlfdFrgnIntrmy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice addNewQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().add_element_user(QLFDFRGNINTRMY$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice getStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().find_element_user(STOCKXCHG$4, 0);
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
    public void setStockXchg(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice stockXchg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().find_element_user(STOCKXCHG$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().add_element_user(STOCKXCHG$4);
            }
            target.set(stockXchg);
        }
    }
    
    /**
     * Appends and returns a new empty "StockXchg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice addNewStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().add_element_user(STOCKXCHG$4);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice getTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().find_element_user(TRADRGLTR$6, 0);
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
    public void setTradRgltr(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice tradRgltr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().find_element_user(TRADRGLTR$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().add_element_user(TRADRGLTR$6);
            }
            target.set(tradRgltr);
        }
    }
    
    /**
     * Appends and returns a new empty "TradRgltr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice addNewTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().add_element_user(TRADRGLTR$6);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice getTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().find_element_user(TRPTYAGT$8, 0);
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
    public void setTrptyAgt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice trptyAgt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().find_element_user(TRPTYAGT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().add_element_user(TRPTYAGT$8);
            }
            target.set(trptyAgt);
        }
    }
    
    /**
     * Appends and returns a new empty "TrptyAgt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice addNewTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PartyIdentification62Choice)get_store().add_element_user(TRPTYAGT$8);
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
}
