/*
 * XML Type:  StandingSettlementInstruction4
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML StandingSettlementInstruction4(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class StandingSettlementInstruction4Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4
{
    private static final long serialVersionUID = 1L;
    
    public StandingSettlementInstruction4Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STTLMSTGINSTRDB$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SttlmStgInstrDB");
    private static final javax.xml.namespace.QName CTRPTY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CtrPty");
    private static final javax.xml.namespace.QName VNDR$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Vndr");
    private static final javax.xml.namespace.QName OTHRDLVRGSTTLMPTIES$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "OthrDlvrgSttlmPties");
    private static final javax.xml.namespace.QName OTHRRCVGSTTLMPTIES$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "OthrRcvgSttlmPties");
    
    
    /**
     * Gets the "SttlmStgInstrDB" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice getSttlmStgInstrDB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice)get_store().find_element_user(STTLMSTGINSTRDB$0, 0);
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
    public void setSttlmStgInstrDB(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice sttlmStgInstrDB)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice)get_store().find_element_user(STTLMSTGINSTRDB$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice)get_store().add_element_user(STTLMSTGINSTRDB$0);
            }
            target.set(sttlmStgInstrDB);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmStgInstrDB" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice addNewSttlmStgInstrDB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice)get_store().add_element_user(STTLMSTGINSTRDB$0);
            return target;
        }
    }
    
    /**
     * Gets the "CtrPty" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice getCtrPty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice)get_store().find_element_user(CTRPTY$2, 0);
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
    public void setCtrPty(x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice ctrPty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice)get_store().find_element_user(CTRPTY$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice)get_store().add_element_user(CTRPTY$2);
            }
            target.set(ctrPty);
        }
    }
    
    /**
     * Appends and returns a new empty "CtrPty" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice addNewCtrPty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice)get_store().add_element_user(CTRPTY$2);
            return target;
        }
    }
    
    /**
     * Gets the "Vndr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice getVndr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice)get_store().find_element_user(VNDR$4, 0);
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
    public void setVndr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice vndr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice)get_store().find_element_user(VNDR$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice)get_store().add_element_user(VNDR$4);
            }
            target.set(vndr);
        }
    }
    
    /**
     * Appends and returns a new empty "Vndr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice addNewVndr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice)get_store().add_element_user(VNDR$4);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 getOthrDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(OTHRDLVRGSTTLMPTIES$6, 0);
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
    public void setOthrDlvrgSttlmPties(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 othrDlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(OTHRDLVRGSTTLMPTIES$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(OTHRDLVRGSTTLMPTIES$6);
            }
            target.set(othrDlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrDlvrgSttlmPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 addNewOthrDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(OTHRDLVRGSTTLMPTIES$6);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 getOthrRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(OTHRRCVGSTTLMPTIES$8, 0);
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
    public void setOthrRcvgSttlmPties(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 othrRcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(OTHRRCVGSTTLMPTIES$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(OTHRRCVGSTTLMPTIES$8);
            }
            target.set(othrRcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrRcvgSttlmPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 addNewOthrRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(OTHRRCVGSTTLMPTIES$8);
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
