/*
 * XML Type:  CorporateActionBalanceDetails5
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionBalanceDetails5(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionBalanceDetails5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionBalanceDetails5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TTLELGBLBAL$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "TtlElgblBal");
    private static final javax.xml.namespace.QName BLCKDBAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "BlckdBal");
    private static final javax.xml.namespace.QName BRRWDBAL$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "BrrwdBal");
    private static final javax.xml.namespace.QName COLLINBAL$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CollInBal");
    private static final javax.xml.namespace.QName COLLOUTBAL$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CollOutBal");
    private static final javax.xml.namespace.QName ONLNBAL$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OnLnBal");
    private static final javax.xml.namespace.QName PDGDLVRYBAL$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PdgDlvryBal");
    private static final javax.xml.namespace.QName PDGRCTBAL$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PdgRctBal");
    private static final javax.xml.namespace.QName OUTFORREGNBAL$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OutForRegnBal");
    private static final javax.xml.namespace.QName STTLMPOSBAL$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "SttlmPosBal");
    private static final javax.xml.namespace.QName STRTPOSBAL$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "StrtPosBal");
    private static final javax.xml.namespace.QName TRADDTPOSBAL$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "TradDtPosBal");
    private static final javax.xml.namespace.QName INTRNSSHIPMNTBAL$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "InTrnsShipmntBal");
    private static final javax.xml.namespace.QName REGDBAL$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "RegdBal");
    
    
    /**
     * Gets the "TtlElgblBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice getTtlElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice)get_store().find_element_user(TTLELGBLBAL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TtlElgblBal" element
     */
    public boolean isSetTtlElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TTLELGBLBAL$0) != 0;
        }
    }
    
    /**
     * Sets the "TtlElgblBal" element
     */
    public void setTtlElgblBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice ttlElgblBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice)get_store().find_element_user(TTLELGBLBAL$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice)get_store().add_element_user(TTLELGBLBAL$0);
            }
            target.set(ttlElgblBal);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlElgblBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice addNewTtlElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice)get_store().add_element_user(TTLELGBLBAL$0);
            return target;
        }
    }
    
    /**
     * Unsets the "TtlElgblBal" element
     */
    public void unsetTtlElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TTLELGBLBAL$0, 0);
        }
    }
    
    /**
     * Gets the "BlckdBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getBlckdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(BLCKDBAL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BlckdBal" element
     */
    public boolean isSetBlckdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BLCKDBAL$2) != 0;
        }
    }
    
    /**
     * Sets the "BlckdBal" element
     */
    public void setBlckdBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice blckdBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(BLCKDBAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(BLCKDBAL$2);
            }
            target.set(blckdBal);
        }
    }
    
    /**
     * Appends and returns a new empty "BlckdBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewBlckdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(BLCKDBAL$2);
            return target;
        }
    }
    
    /**
     * Unsets the "BlckdBal" element
     */
    public void unsetBlckdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BLCKDBAL$2, 0);
        }
    }
    
    /**
     * Gets the "BrrwdBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getBrrwdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(BRRWDBAL$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BrrwdBal" element
     */
    public boolean isSetBrrwdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRRWDBAL$4) != 0;
        }
    }
    
    /**
     * Sets the "BrrwdBal" element
     */
    public void setBrrwdBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice brrwdBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(BRRWDBAL$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(BRRWDBAL$4);
            }
            target.set(brrwdBal);
        }
    }
    
    /**
     * Appends and returns a new empty "BrrwdBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewBrrwdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(BRRWDBAL$4);
            return target;
        }
    }
    
    /**
     * Unsets the "BrrwdBal" element
     */
    public void unsetBrrwdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRRWDBAL$4, 0);
        }
    }
    
    /**
     * Gets the "CollInBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getCollInBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(COLLINBAL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CollInBal" element
     */
    public boolean isSetCollInBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLINBAL$6) != 0;
        }
    }
    
    /**
     * Sets the "CollInBal" element
     */
    public void setCollInBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice collInBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(COLLINBAL$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(COLLINBAL$6);
            }
            target.set(collInBal);
        }
    }
    
    /**
     * Appends and returns a new empty "CollInBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewCollInBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(COLLINBAL$6);
            return target;
        }
    }
    
    /**
     * Unsets the "CollInBal" element
     */
    public void unsetCollInBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLINBAL$6, 0);
        }
    }
    
    /**
     * Gets the "CollOutBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getCollOutBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(COLLOUTBAL$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CollOutBal" element
     */
    public boolean isSetCollOutBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLOUTBAL$8) != 0;
        }
    }
    
    /**
     * Sets the "CollOutBal" element
     */
    public void setCollOutBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice collOutBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(COLLOUTBAL$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(COLLOUTBAL$8);
            }
            target.set(collOutBal);
        }
    }
    
    /**
     * Appends and returns a new empty "CollOutBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewCollOutBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(COLLOUTBAL$8);
            return target;
        }
    }
    
    /**
     * Unsets the "CollOutBal" element
     */
    public void unsetCollOutBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLOUTBAL$8, 0);
        }
    }
    
    /**
     * Gets the "OnLnBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getOnLnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(ONLNBAL$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OnLnBal" element
     */
    public boolean isSetOnLnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ONLNBAL$10) != 0;
        }
    }
    
    /**
     * Sets the "OnLnBal" element
     */
    public void setOnLnBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice onLnBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(ONLNBAL$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(ONLNBAL$10);
            }
            target.set(onLnBal);
        }
    }
    
    /**
     * Appends and returns a new empty "OnLnBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewOnLnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(ONLNBAL$10);
            return target;
        }
    }
    
    /**
     * Unsets the "OnLnBal" element
     */
    public void unsetOnLnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ONLNBAL$10, 0);
        }
    }
    
    /**
     * Gets array of all "PdgDlvryBal" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice[] getPdgDlvryBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PDGDLVRYBAL$12, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PdgDlvryBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getPdgDlvryBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(PDGDLVRYBAL$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PdgDlvryBal" element
     */
    public int sizeOfPdgDlvryBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PDGDLVRYBAL$12);
        }
    }
    
    /**
     * Sets array of all "PdgDlvryBal" element
     */
    public void setPdgDlvryBalArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice[] pdgDlvryBalArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(pdgDlvryBalArray, PDGDLVRYBAL$12);
        }
    }
    
    /**
     * Sets ith "PdgDlvryBal" element
     */
    public void setPdgDlvryBalArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice pdgDlvryBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(PDGDLVRYBAL$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(pdgDlvryBal);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PdgDlvryBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice insertNewPdgDlvryBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().insert_element_user(PDGDLVRYBAL$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PdgDlvryBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewPdgDlvryBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(PDGDLVRYBAL$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "PdgDlvryBal" element
     */
    public void removePdgDlvryBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PDGDLVRYBAL$12, i);
        }
    }
    
    /**
     * Gets array of all "PdgRctBal" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice[] getPdgRctBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PDGRCTBAL$14, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PdgRctBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getPdgRctBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(PDGRCTBAL$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PdgRctBal" element
     */
    public int sizeOfPdgRctBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PDGRCTBAL$14);
        }
    }
    
    /**
     * Sets array of all "PdgRctBal" element
     */
    public void setPdgRctBalArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice[] pdgRctBalArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(pdgRctBalArray, PDGRCTBAL$14);
        }
    }
    
    /**
     * Sets ith "PdgRctBal" element
     */
    public void setPdgRctBalArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice pdgRctBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(PDGRCTBAL$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(pdgRctBal);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PdgRctBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice insertNewPdgRctBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().insert_element_user(PDGRCTBAL$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PdgRctBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewPdgRctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(PDGRCTBAL$14);
            return target;
        }
    }
    
    /**
     * Removes the ith "PdgRctBal" element
     */
    public void removePdgRctBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PDGRCTBAL$14, i);
        }
    }
    
    /**
     * Gets the "OutForRegnBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getOutForRegnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(OUTFORREGNBAL$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OutForRegnBal" element
     */
    public boolean isSetOutForRegnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OUTFORREGNBAL$16) != 0;
        }
    }
    
    /**
     * Sets the "OutForRegnBal" element
     */
    public void setOutForRegnBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice outForRegnBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(OUTFORREGNBAL$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(OUTFORREGNBAL$16);
            }
            target.set(outForRegnBal);
        }
    }
    
    /**
     * Appends and returns a new empty "OutForRegnBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewOutForRegnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(OUTFORREGNBAL$16);
            return target;
        }
    }
    
    /**
     * Unsets the "OutForRegnBal" element
     */
    public void unsetOutForRegnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OUTFORREGNBAL$16, 0);
        }
    }
    
    /**
     * Gets the "SttlmPosBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getSttlmPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(STTLMPOSBAL$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttlmPosBal" element
     */
    public boolean isSetSttlmPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMPOSBAL$18) != 0;
        }
    }
    
    /**
     * Sets the "SttlmPosBal" element
     */
    public void setSttlmPosBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice sttlmPosBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(STTLMPOSBAL$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(STTLMPOSBAL$18);
            }
            target.set(sttlmPosBal);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmPosBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewSttlmPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(STTLMPOSBAL$18);
            return target;
        }
    }
    
    /**
     * Unsets the "SttlmPosBal" element
     */
    public void unsetSttlmPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMPOSBAL$18, 0);
        }
    }
    
    /**
     * Gets the "StrtPosBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getStrtPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(STRTPOSBAL$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StrtPosBal" element
     */
    public boolean isSetStrtPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STRTPOSBAL$20) != 0;
        }
    }
    
    /**
     * Sets the "StrtPosBal" element
     */
    public void setStrtPosBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice strtPosBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(STRTPOSBAL$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(STRTPOSBAL$20);
            }
            target.set(strtPosBal);
        }
    }
    
    /**
     * Appends and returns a new empty "StrtPosBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewStrtPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(STRTPOSBAL$20);
            return target;
        }
    }
    
    /**
     * Unsets the "StrtPosBal" element
     */
    public void unsetStrtPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STRTPOSBAL$20, 0);
        }
    }
    
    /**
     * Gets the "TradDtPosBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getTradDtPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(TRADDTPOSBAL$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TradDtPosBal" element
     */
    public boolean isSetTradDtPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRADDTPOSBAL$22) != 0;
        }
    }
    
    /**
     * Sets the "TradDtPosBal" element
     */
    public void setTradDtPosBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice tradDtPosBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(TRADDTPOSBAL$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(TRADDTPOSBAL$22);
            }
            target.set(tradDtPosBal);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDtPosBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewTradDtPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(TRADDTPOSBAL$22);
            return target;
        }
    }
    
    /**
     * Unsets the "TradDtPosBal" element
     */
    public void unsetTradDtPosBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRADDTPOSBAL$22, 0);
        }
    }
    
    /**
     * Gets the "InTrnsShipmntBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getInTrnsShipmntBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(INTRNSSHIPMNTBAL$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InTrnsShipmntBal" element
     */
    public boolean isSetInTrnsShipmntBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRNSSHIPMNTBAL$24) != 0;
        }
    }
    
    /**
     * Sets the "InTrnsShipmntBal" element
     */
    public void setInTrnsShipmntBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice inTrnsShipmntBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(INTRNSSHIPMNTBAL$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(INTRNSSHIPMNTBAL$24);
            }
            target.set(inTrnsShipmntBal);
        }
    }
    
    /**
     * Appends and returns a new empty "InTrnsShipmntBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewInTrnsShipmntBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(INTRNSSHIPMNTBAL$24);
            return target;
        }
    }
    
    /**
     * Unsets the "InTrnsShipmntBal" element
     */
    public void unsetInTrnsShipmntBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRNSSHIPMNTBAL$24, 0);
        }
    }
    
    /**
     * Gets the "RegdBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice getRegdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(REGDBAL$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RegdBal" element
     */
    public boolean isSetRegdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGDBAL$26) != 0;
        }
    }
    
    /**
     * Sets the "RegdBal" element
     */
    public void setRegdBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice regdBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().find_element_user(REGDBAL$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(REGDBAL$26);
            }
            target.set(regdBal);
        }
    }
    
    /**
     * Appends and returns a new empty "RegdBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice addNewRegdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice)get_store().add_element_user(REGDBAL$26);
            return target;
        }
    }
    
    /**
     * Unsets the "RegdBal" element
     */
    public void unsetRegdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGDBAL$26, 0);
        }
    }
}
