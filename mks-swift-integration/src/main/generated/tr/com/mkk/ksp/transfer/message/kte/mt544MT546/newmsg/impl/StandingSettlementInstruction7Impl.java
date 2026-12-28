/*
 * XML Type:  StandingSettlementInstruction7
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.StandingSettlementInstruction7
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML StandingSettlementInstruction7(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class StandingSettlementInstruction7Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.StandingSettlementInstruction7
{
    private static final long serialVersionUID = 1L;
    
    public StandingSettlementInstruction7Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STTLMSTGINSTRDB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "SttlmStgInstrDB");
    private static final javax.xml.namespace.QName CTRPTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "CtrPty");
    private static final javax.xml.namespace.QName VNDR$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "Vndr");
    private static final javax.xml.namespace.QName OTHRDLVRGSTTLMPTIES$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "OthrDlvrgSttlmPties");
    private static final javax.xml.namespace.QName OTHRRCVGSTTLMPTIES$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "OthrRcvgSttlmPties");
    
    
    /**
     * Gets the "SttlmStgInstrDB" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice getSttlmStgInstrDB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice)get_store().find_element_user(STTLMSTGINSTRDB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SttlmStgInstrDB" element
     */
    public void setSttlmStgInstrDB(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice sttlmStgInstrDB)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice)get_store().find_element_user(STTLMSTGINSTRDB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice)get_store().add_element_user(STTLMSTGINSTRDB$0);
            }
            target.set(sttlmStgInstrDB);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmStgInstrDB" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice addNewSttlmStgInstrDB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementStandingInstructionDatabase2Choice)get_store().add_element_user(STTLMSTGINSTRDB$0);
            return target;
        }
    }
    
    /**
     * Gets the "CtrPty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice getCtrPty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice)get_store().find_element_user(CTRPTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CtrPty" element
     */
    public void setCtrPty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice ctrPty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice)get_store().find_element_user(CTRPTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice)get_store().add_element_user(CTRPTY$2);
            }
            target.set(ctrPty);
        }
    }
    
    /**
     * Appends and returns a new empty "CtrPty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice addNewCtrPty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice)get_store().add_element_user(CTRPTY$2);
            return target;
        }
    }
    
    /**
     * Gets the "Vndr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice getVndr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice)get_store().find_element_user(VNDR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Vndr" element
     */
    public boolean isSetVndr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VNDR$4) != 0;
        }
    }
    
    /**
     * Sets the "Vndr" element
     */
    public void setVndr(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice vndr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice)get_store().find_element_user(VNDR$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice)get_store().add_element_user(VNDR$4);
            }
            target.set(vndr);
        }
    }
    
    /**
     * Appends and returns a new empty "Vndr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice addNewVndr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice)get_store().add_element_user(VNDR$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Vndr" element
     */
    public void unsetVndr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VNDR$4, 0);
        }
    }
    
    /**
     * Gets the "OthrDlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 getOthrDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18)get_store().find_element_user(OTHRDLVRGSTTLMPTIES$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OthrDlvrgSttlmPties" element
     */
    public boolean isSetOthrDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRDLVRGSTTLMPTIES$6) != 0;
        }
    }
    
    /**
     * Sets the "OthrDlvrgSttlmPties" element
     */
    public void setOthrDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 othrDlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18)get_store().find_element_user(OTHRDLVRGSTTLMPTIES$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18)get_store().add_element_user(OTHRDLVRGSTTLMPTIES$6);
            }
            target.set(othrDlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrDlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 addNewOthrDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18)get_store().add_element_user(OTHRDLVRGSTTLMPTIES$6);
            return target;
        }
    }
    
    /**
     * Unsets the "OthrDlvrgSttlmPties" element
     */
    public void unsetOthrDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRDLVRGSTTLMPTIES$6, 0);
        }
    }
    
    /**
     * Gets the "OthrRcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 getOthrRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18)get_store().find_element_user(OTHRRCVGSTTLMPTIES$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OthrRcvgSttlmPties" element
     */
    public boolean isSetOthrRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRRCVGSTTLMPTIES$8) != 0;
        }
    }
    
    /**
     * Sets the "OthrRcvgSttlmPties" element
     */
    public void setOthrRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 othrRcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18)get_store().find_element_user(OTHRRCVGSTTLMPTIES$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18)get_store().add_element_user(OTHRRCVGSTTLMPTIES$8);
            }
            target.set(othrRcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrRcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 addNewOthrRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18)get_store().add_element_user(OTHRRCVGSTTLMPTIES$8);
            return target;
        }
    }
    
    /**
     * Unsets the "OthrRcvgSttlmPties" element
     */
    public void unsetOthrRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRRCVGSTTLMPTIES$8, 0);
        }
    }
}
