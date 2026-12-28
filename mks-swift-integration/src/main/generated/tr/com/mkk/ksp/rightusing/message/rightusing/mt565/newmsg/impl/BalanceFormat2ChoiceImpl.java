/*
 * XML Type:  BalanceFormat2Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML BalanceFormat2Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class BalanceFormat2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BalanceFormat2Choice
{
    private static final long serialVersionUID = 1L;
    
    public BalanceFormat2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BAL$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Bal");
    private static final javax.xml.namespace.QName ELGBLBAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ElgblBal");
    private static final javax.xml.namespace.QName NOTELGBLBAL$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "NotElgblBal");
    
    
    /**
     * Gets the "Bal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3 getBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3)get_store().find_element_user(BAL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Bal" element
     */
    public boolean isSetBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BAL$0) != 0;
        }
    }
    
    /**
     * Sets the "Bal" element
     */
    public void setBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3 bal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3)get_store().find_element_user(BAL$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3)get_store().add_element_user(BAL$0);
            }
            target.set(bal);
        }
    }
    
    /**
     * Appends and returns a new empty "Bal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3 addNewBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3)get_store().add_element_user(BAL$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Bal" element
     */
    public void unsetBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BAL$0, 0);
        }
    }
    
    /**
     * Gets the "ElgblBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 getElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().find_element_user(ELGBLBAL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ElgblBal" element
     */
    public boolean isSetElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ELGBLBAL$2) != 0;
        }
    }
    
    /**
     * Sets the "ElgblBal" element
     */
    public void setElgblBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 elgblBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().find_element_user(ELGBLBAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().add_element_user(ELGBLBAL$2);
            }
            target.set(elgblBal);
        }
    }
    
    /**
     * Appends and returns a new empty "ElgblBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 addNewElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().add_element_user(ELGBLBAL$2);
            return target;
        }
    }
    
    /**
     * Unsets the "ElgblBal" element
     */
    public void unsetElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ELGBLBAL$2, 0);
        }
    }
    
    /**
     * Gets the "NotElgblBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 getNotElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().find_element_user(NOTELGBLBAL$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NotElgblBal" element
     */
    public boolean isSetNotElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NOTELGBLBAL$4) != 0;
        }
    }
    
    /**
     * Sets the "NotElgblBal" element
     */
    public void setNotElgblBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 notElgblBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().find_element_user(NOTELGBLBAL$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().add_element_user(NOTELGBLBAL$4);
            }
            target.set(notElgblBal);
        }
    }
    
    /**
     * Appends and returns a new empty "NotElgblBal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 addNewNotElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat4)get_store().add_element_user(NOTELGBLBAL$4);
            return target;
        }
    }
    
    /**
     * Unsets the "NotElgblBal" element
     */
    public void unsetNotElgblBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NOTELGBLBAL$4, 0);
        }
    }
}
