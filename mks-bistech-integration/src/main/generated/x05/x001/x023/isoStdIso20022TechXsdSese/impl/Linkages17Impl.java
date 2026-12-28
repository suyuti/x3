/*
 * XML Type:  Linkages17
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML Linkages17(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class Linkages17Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17
{
    private static final long serialVersionUID = 1L;
    
    public Linkages17Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRCGPOS$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "PrcgPos");
    private static final javax.xml.namespace.QName MSGNB$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "MsgNb");
    private static final javax.xml.namespace.QName REF$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Ref");
    private static final javax.xml.namespace.QName LKDQTY$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "LkdQty");
    private static final javax.xml.namespace.QName REFOWNR$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "RefOwnr");
    
    
    /**
     * Gets the "PrcgPos" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice getPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice)get_store().find_element_user(PRCGPOS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrcgPos" element
     */
    public boolean isSetPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCGPOS$0) != 0;
        }
    }
    
    /**
     * Sets the "PrcgPos" element
     */
    public void setPrcgPos(x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice prcgPos)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice)get_store().find_element_user(PRCGPOS$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice)get_store().add_element_user(PRCGPOS$0);
            }
            target.set(prcgPos);
        }
    }
    
    /**
     * Appends and returns a new empty "PrcgPos" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice addNewPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice)get_store().add_element_user(PRCGPOS$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PrcgPos" element
     */
    public void unsetPrcgPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCGPOS$0, 0);
        }
    }
    
    /**
     * Gets the "MsgNb" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice getMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice)get_store().find_element_user(MSGNB$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgNb" element
     */
    public boolean isSetMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGNB$2) != 0;
        }
    }
    
    /**
     * Sets the "MsgNb" element
     */
    public void setMsgNb(x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice msgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice)get_store().find_element_user(MSGNB$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice)get_store().add_element_user(MSGNB$2);
            }
            target.set(msgNb);
        }
    }
    
    /**
     * Appends and returns a new empty "MsgNb" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice addNewMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice)get_store().add_element_user(MSGNB$2);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgNb" element
     */
    public void unsetMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGNB$2, 0);
        }
    }
    
    /**
     * Gets the "Ref" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice getRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice)get_store().find_element_user(REF$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Ref" element
     */
    public void setRef(x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice ref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice)get_store().find_element_user(REF$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice)get_store().add_element_user(REF$4);
            }
            target.set(ref);
        }
    }
    
    /**
     * Appends and returns a new empty "Ref" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice addNewRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice)get_store().add_element_user(REF$4);
            return target;
        }
    }
    
    /**
     * Gets the "LkdQty" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice getLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice)get_store().find_element_user(LKDQTY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LkdQty" element
     */
    public boolean isSetLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LKDQTY$6) != 0;
        }
    }
    
    /**
     * Sets the "LkdQty" element
     */
    public void setLkdQty(x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice lkdQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice)get_store().find_element_user(LKDQTY$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice)get_store().add_element_user(LKDQTY$6);
            }
            target.set(lkdQty);
        }
    }
    
    /**
     * Appends and returns a new empty "LkdQty" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice addNewLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice)get_store().add_element_user(LKDQTY$6);
            return target;
        }
    }
    
    /**
     * Unsets the "LkdQty" element
     */
    public void unsetLkdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LKDQTY$6, 0);
        }
    }
    
    /**
     * Gets the "RefOwnr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice getRefOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(REFOWNR$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RefOwnr" element
     */
    public boolean isSetRefOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFOWNR$8) != 0;
        }
    }
    
    /**
     * Sets the "RefOwnr" element
     */
    public void setRefOwnr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice refOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().find_element_user(REFOWNR$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(REFOWNR$8);
            }
            target.set(refOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "RefOwnr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewRefOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice)get_store().add_element_user(REFOWNR$8);
            return target;
        }
    }
    
    /**
     * Unsets the "RefOwnr" element
     */
    public void unsetRefOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFOWNR$8, 0);
        }
    }
}
