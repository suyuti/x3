/*
 * XML Type:  SettlementParties21
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML SettlementParties21(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class SettlementParties21Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementParties21
{
    private static final long serialVersionUID = 1L;
    
    public SettlementParties21Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DPSTRY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Dpstry");
    private static final javax.xml.namespace.QName PTY1$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Pty1");
    private static final javax.xml.namespace.QName PTY2$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Pty2");
    private static final javax.xml.namespace.QName PTY3$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Pty3");
    private static final javax.xml.namespace.QName PTY4$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Pty4");
    private static final javax.xml.namespace.QName PTY5$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Pty5");
    
    
    /**
     * Gets the "Dpstry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53 getDpstry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53)get_store().find_element_user(DPSTRY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Dpstry" element
     */
    public boolean isSetDpstry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DPSTRY$0) != 0;
        }
    }
    
    /**
     * Sets the "Dpstry" element
     */
    public void setDpstry(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53 dpstry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53)get_store().find_element_user(DPSTRY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53)get_store().add_element_user(DPSTRY$0);
            }
            target.set(dpstry);
        }
    }
    
    /**
     * Appends and returns a new empty "Dpstry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53 addNewDpstry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53)get_store().add_element_user(DPSTRY$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Dpstry" element
     */
    public void unsetDpstry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DPSTRY$0, 0);
        }
    }
    
    /**
     * Gets the "Pty1" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 getPty1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY1$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Pty1" element
     */
    public boolean isSetPty1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PTY1$2) != 0;
        }
    }
    
    /**
     * Sets the "Pty1" element
     */
    public void setPty1(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 pty1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY1$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY1$2);
            }
            target.set(pty1);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty1" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 addNewPty1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY1$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Pty1" element
     */
    public void unsetPty1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PTY1$2, 0);
        }
    }
    
    /**
     * Gets the "Pty2" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 getPty2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY2$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Pty2" element
     */
    public boolean isSetPty2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PTY2$4) != 0;
        }
    }
    
    /**
     * Sets the "Pty2" element
     */
    public void setPty2(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 pty2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY2$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY2$4);
            }
            target.set(pty2);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty2" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 addNewPty2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY2$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Pty2" element
     */
    public void unsetPty2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PTY2$4, 0);
        }
    }
    
    /**
     * Gets the "Pty3" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 getPty3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY3$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Pty3" element
     */
    public boolean isSetPty3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PTY3$6) != 0;
        }
    }
    
    /**
     * Sets the "Pty3" element
     */
    public void setPty3(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 pty3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY3$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY3$6);
            }
            target.set(pty3);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty3" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 addNewPty3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY3$6);
            return target;
        }
    }
    
    /**
     * Unsets the "Pty3" element
     */
    public void unsetPty3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PTY3$6, 0);
        }
    }
    
    /**
     * Gets the "Pty4" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 getPty4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY4$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Pty4" element
     */
    public boolean isSetPty4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PTY4$8) != 0;
        }
    }
    
    /**
     * Sets the "Pty4" element
     */
    public void setPty4(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 pty4)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY4$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY4$8);
            }
            target.set(pty4);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty4" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 addNewPty4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY4$8);
            return target;
        }
    }
    
    /**
     * Unsets the "Pty4" element
     */
    public void unsetPty4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PTY4$8, 0);
        }
    }
    
    /**
     * Gets the "Pty5" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 getPty5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY5$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Pty5" element
     */
    public boolean isSetPty5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PTY5$10) != 0;
        }
    }
    
    /**
     * Sets the "Pty5" element
     */
    public void setPty5(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 pty5)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().find_element_user(PTY5$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY5$10);
            }
            target.set(pty5);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty5" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 addNewPty5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentificationAndAccount75)get_store().add_element_user(PTY5$10);
            return target;
        }
    }
    
    /**
     * Unsets the "Pty5" element
     */
    public void unsetPty5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PTY5$10, 0);
        }
    }
}
