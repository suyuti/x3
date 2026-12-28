/*
 * XML Type:  OtherAmounts11
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML OtherAmounts11(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class OtherAmounts11Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11
{
    private static final long serialVersionUID = 1L;
    
    public OtherAmounts11Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACRDINTRSTAMT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "AcrdIntrstAmt");
    private static final javax.xml.namespace.QName CHRGSFEES$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "ChrgsFees");
    private static final javax.xml.namespace.QName TRADAMT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TradAmt");
    private static final javax.xml.namespace.QName EXCTGBRKRAMT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "ExctgBrkrAmt");
    private static final javax.xml.namespace.QName LCLTAX$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "LclTax");
    private static final javax.xml.namespace.QName LCLBRKRCOMSSN$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "LclBrkrComssn");
    private static final javax.xml.namespace.QName OTHR$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "Othr");
    private static final javax.xml.namespace.QName STMPDTY$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "StmpDty");
    private static final javax.xml.namespace.QName TXTAX$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TxTax");
    private static final javax.xml.namespace.QName WHLDGTAX$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "WhldgTax");
    private static final javax.xml.namespace.QName CSMPTNTAX$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "CsmptnTax");
    
    
    /**
     * Gets the "AcrdIntrstAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(ACRDINTRSTAMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcrdIntrstAmt" element
     */
    public boolean isSetAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACRDINTRSTAMT$0) != 0;
        }
    }
    
    /**
     * Sets the "AcrdIntrstAmt" element
     */
    public void setAcrdIntrstAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 acrdIntrstAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(ACRDINTRSTAMT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(ACRDINTRSTAMT$0);
            }
            target.set(acrdIntrstAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "AcrdIntrstAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(ACRDINTRSTAMT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "AcrdIntrstAmt" element
     */
    public void unsetAcrdIntrstAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACRDINTRSTAMT$0, 0);
        }
    }
    
    /**
     * Gets the "ChrgsFees" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getChrgsFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(CHRGSFEES$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChrgsFees" element
     */
    public boolean isSetChrgsFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHRGSFEES$2) != 0;
        }
    }
    
    /**
     * Sets the "ChrgsFees" element
     */
    public void setChrgsFees(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 chrgsFees)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(CHRGSFEES$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(CHRGSFEES$2);
            }
            target.set(chrgsFees);
        }
    }
    
    /**
     * Appends and returns a new empty "ChrgsFees" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewChrgsFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(CHRGSFEES$2);
            return target;
        }
    }
    
    /**
     * Unsets the "ChrgsFees" element
     */
    public void unsetChrgsFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHRGSFEES$2, 0);
        }
    }
    
    /**
     * Gets the "TradAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getTradAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(TRADAMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TradAmt" element
     */
    public boolean isSetTradAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRADAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "TradAmt" element
     */
    public void setTradAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 tradAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(TRADAMT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(TRADAMT$4);
            }
            target.set(tradAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "TradAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewTradAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(TRADAMT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "TradAmt" element
     */
    public void unsetTradAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRADAMT$4, 0);
        }
    }
    
    /**
     * Gets the "ExctgBrkrAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getExctgBrkrAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(EXCTGBRKRAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ExctgBrkrAmt" element
     */
    public boolean isSetExctgBrkrAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXCTGBRKRAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "ExctgBrkrAmt" element
     */
    public void setExctgBrkrAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 exctgBrkrAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(EXCTGBRKRAMT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(EXCTGBRKRAMT$6);
            }
            target.set(exctgBrkrAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "ExctgBrkrAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewExctgBrkrAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(EXCTGBRKRAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ExctgBrkrAmt" element
     */
    public void unsetExctgBrkrAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXCTGBRKRAMT$6, 0);
        }
    }
    
    /**
     * Gets the "LclTax" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getLclTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(LCLTAX$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LclTax" element
     */
    public boolean isSetLclTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LCLTAX$8) != 0;
        }
    }
    
    /**
     * Sets the "LclTax" element
     */
    public void setLclTax(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 lclTax)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(LCLTAX$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(LCLTAX$8);
            }
            target.set(lclTax);
        }
    }
    
    /**
     * Appends and returns a new empty "LclTax" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewLclTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(LCLTAX$8);
            return target;
        }
    }
    
    /**
     * Unsets the "LclTax" element
     */
    public void unsetLclTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LCLTAX$8, 0);
        }
    }
    
    /**
     * Gets the "LclBrkrComssn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getLclBrkrComssn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(LCLBRKRCOMSSN$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LclBrkrComssn" element
     */
    public boolean isSetLclBrkrComssn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LCLBRKRCOMSSN$10) != 0;
        }
    }
    
    /**
     * Sets the "LclBrkrComssn" element
     */
    public void setLclBrkrComssn(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 lclBrkrComssn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(LCLBRKRCOMSSN$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(LCLBRKRCOMSSN$10);
            }
            target.set(lclBrkrComssn);
        }
    }
    
    /**
     * Appends and returns a new empty "LclBrkrComssn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewLclBrkrComssn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(LCLBRKRCOMSSN$10);
            return target;
        }
    }
    
    /**
     * Unsets the "LclBrkrComssn" element
     */
    public void unsetLclBrkrComssn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LCLBRKRCOMSSN$10, 0);
        }
    }
    
    /**
     * Gets the "Othr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(OTHR$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Othr" element
     */
    public boolean isSetOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHR$12) != 0;
        }
    }
    
    /**
     * Sets the "Othr" element
     */
    public void setOthr(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 othr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(OTHR$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(OTHR$12);
            }
            target.set(othr);
        }
    }
    
    /**
     * Appends and returns a new empty "Othr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(OTHR$12);
            return target;
        }
    }
    
    /**
     * Unsets the "Othr" element
     */
    public void unsetOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHR$12, 0);
        }
    }
    
    /**
     * Gets the "StmpDty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getStmpDty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(STMPDTY$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StmpDty" element
     */
    public boolean isSetStmpDty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STMPDTY$14) != 0;
        }
    }
    
    /**
     * Sets the "StmpDty" element
     */
    public void setStmpDty(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 stmpDty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(STMPDTY$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(STMPDTY$14);
            }
            target.set(stmpDty);
        }
    }
    
    /**
     * Appends and returns a new empty "StmpDty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewStmpDty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(STMPDTY$14);
            return target;
        }
    }
    
    /**
     * Unsets the "StmpDty" element
     */
    public void unsetStmpDty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STMPDTY$14, 0);
        }
    }
    
    /**
     * Gets the "TxTax" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getTxTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(TXTAX$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TxTax" element
     */
    public boolean isSetTxTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TXTAX$16) != 0;
        }
    }
    
    /**
     * Sets the "TxTax" element
     */
    public void setTxTax(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 txTax)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(TXTAX$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(TXTAX$16);
            }
            target.set(txTax);
        }
    }
    
    /**
     * Appends and returns a new empty "TxTax" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewTxTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(TXTAX$16);
            return target;
        }
    }
    
    /**
     * Unsets the "TxTax" element
     */
    public void unsetTxTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TXTAX$16, 0);
        }
    }
    
    /**
     * Gets the "WhldgTax" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getWhldgTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(WHLDGTAX$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "WhldgTax" element
     */
    public boolean isSetWhldgTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WHLDGTAX$18) != 0;
        }
    }
    
    /**
     * Sets the "WhldgTax" element
     */
    public void setWhldgTax(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 whldgTax)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(WHLDGTAX$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(WHLDGTAX$18);
            }
            target.set(whldgTax);
        }
    }
    
    /**
     * Appends and returns a new empty "WhldgTax" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewWhldgTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(WHLDGTAX$18);
            return target;
        }
    }
    
    /**
     * Unsets the "WhldgTax" element
     */
    public void unsetWhldgTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WHLDGTAX$18, 0);
        }
    }
    
    /**
     * Gets the "CsmptnTax" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 getCsmptnTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(CSMPTNTAX$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CsmptnTax" element
     */
    public boolean isSetCsmptnTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CSMPTNTAX$20) != 0;
        }
    }
    
    /**
     * Sets the "CsmptnTax" element
     */
    public void setCsmptnTax(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 csmptnTax)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().find_element_user(CSMPTNTAX$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(CSMPTNTAX$20);
            }
            target.set(csmptnTax);
        }
    }
    
    /**
     * Appends and returns a new empty "CsmptnTax" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 addNewCsmptnTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26)get_store().add_element_user(CSMPTNTAX$20);
            return target;
        }
    }
    
    /**
     * Unsets the "CsmptnTax" element
     */
    public void unsetCsmptnTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CSMPTNTAX$20, 0);
        }
    }
}
