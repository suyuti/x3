/*
 * XML Type:  StandingSettlementInstruction1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML StandingSettlementInstruction1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class StandingSettlementInstruction1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1
{
    private static final long serialVersionUID = 1L;
    
    public StandingSettlementInstruction1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STTLMSTGINSTRDB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SttlmStgInstrDB");
    private static final javax.xml.namespace.QName CTRPTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CtrPty");
    private static final javax.xml.namespace.QName VNDR$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Vndr");
    private static final javax.xml.namespace.QName OTHRDLVRGSTTLMPTIES$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OthrDlvrgSttlmPties");
    private static final javax.xml.namespace.QName OTHRRCVGSTTLMPTIES$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OthrRcvgSttlmPties");
    
    
    /**
     * Gets the "SttlmStgInstrDB" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice getSttlmStgInstrDB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice)get_store().find_element_user(STTLMSTGINSTRDB$0, 0);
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
    public void setSttlmStgInstrDB(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice sttlmStgInstrDB)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice)get_store().find_element_user(STTLMSTGINSTRDB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice)get_store().add_element_user(STTLMSTGINSTRDB$0);
            }
            target.set(sttlmStgInstrDB);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmStgInstrDB" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice addNewSttlmStgInstrDB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice)get_store().add_element_user(STTLMSTGINSTRDB$0);
            return target;
        }
    }
    
    /**
     * Gets the "CtrPty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice getCtrPty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice)get_store().find_element_user(CTRPTY$2, 0);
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
    public void setCtrPty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice ctrPty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice)get_store().find_element_user(CTRPTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice)get_store().add_element_user(CTRPTY$2);
            }
            target.set(ctrPty);
        }
    }
    
    /**
     * Appends and returns a new empty "CtrPty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice addNewCtrPty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice)get_store().add_element_user(CTRPTY$2);
            return target;
        }
    }
    
    /**
     * Gets the "Vndr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice getVndr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().find_element_user(VNDR$4, 0);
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
    public void setVndr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice vndr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().find_element_user(VNDR$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().add_element_user(VNDR$4);
            }
            target.set(vndr);
        }
    }
    
    /**
     * Appends and returns a new empty "Vndr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice addNewVndr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().add_element_user(VNDR$4);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 getOthrDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().find_element_user(OTHRDLVRGSTTLMPTIES$6, 0);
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
    public void setOthrDlvrgSttlmPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 othrDlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().find_element_user(OTHRDLVRGSTTLMPTIES$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().add_element_user(OTHRDLVRGSTTLMPTIES$6);
            }
            target.set(othrDlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrDlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 addNewOthrDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().add_element_user(OTHRDLVRGSTTLMPTIES$6);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 getOthrRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().find_element_user(OTHRRCVGSTTLMPTIES$8, 0);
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
    public void setOthrRcvgSttlmPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 othrRcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().find_element_user(OTHRRCVGSTTLMPTIES$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().add_element_user(OTHRRCVGSTTLMPTIES$8);
            }
            target.set(othrRcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrRcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 addNewOthrRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().add_element_user(OTHRRCVGSTTLMPTIES$8);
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
