/*
 * XML Type:  SettlementParties18
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML SettlementParties18(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class SettlementParties18Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18
{
    private static final long serialVersionUID = 1L;
    
    public SettlementParties18Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DPSTRY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Dpstry");
    private static final javax.xml.namespace.QName PTY1$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Pty1");
    private static final javax.xml.namespace.QName PTY2$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Pty2");
    private static final javax.xml.namespace.QName PTY3$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Pty3");
    private static final javax.xml.namespace.QName PTY4$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Pty4");
    private static final javax.xml.namespace.QName PTY5$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Pty5");
    
    
    /**
     * Gets the "Dpstry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52 getDpstry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52)get_store().find_element_user(DPSTRY$0, 0);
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
    public void setDpstry(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52 dpstry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52)get_store().find_element_user(DPSTRY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52)get_store().add_element_user(DPSTRY$0);
            }
            target.set(dpstry);
        }
    }
    
    /**
     * Appends and returns a new empty "Dpstry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52 addNewDpstry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification52)get_store().add_element_user(DPSTRY$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 getPty1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY1$2, 0);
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
    public void setPty1(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 pty1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY1$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY1$2);
            }
            target.set(pty1);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty1" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 addNewPty1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY1$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 getPty2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY2$4, 0);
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
    public void setPty2(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 pty2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY2$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY2$4);
            }
            target.set(pty2);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty2" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 addNewPty2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY2$4);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 getPty3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY3$6, 0);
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
    public void setPty3(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 pty3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY3$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY3$6);
            }
            target.set(pty3);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty3" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 addNewPty3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY3$6);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 getPty4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY4$8, 0);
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
    public void setPty4(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 pty4)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY4$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY4$8);
            }
            target.set(pty4);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty4" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 addNewPty4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY4$8);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 getPty5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY5$10, 0);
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
    public void setPty5(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 pty5)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(PTY5$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY5$10);
            }
            target.set(pty5);
        }
    }
    
    /**
     * Appends and returns a new empty "Pty5" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 addNewPty5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(PTY5$10);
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
