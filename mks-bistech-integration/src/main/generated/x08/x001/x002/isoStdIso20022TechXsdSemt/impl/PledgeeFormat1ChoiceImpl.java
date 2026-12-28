/*
 * XML Type:  PledgeeFormat1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeFormat1Choice
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML PledgeeFormat1Choice(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class PledgeeFormat1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeFormat1Choice
{
    private static final long serialVersionUID = 1L;
    
    public PledgeeFormat1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TPANDID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "TpAndId");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Id");
    private static final javax.xml.namespace.QName PRTRY$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Prtry");
    
    
    /**
     * Gets the "TpAndId" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1 getTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1)get_store().find_element_user(TPANDID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TpAndId" element
     */
    public boolean isSetTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TPANDID$0) != 0;
        }
    }
    
    /**
     * Sets the "TpAndId" element
     */
    public void setTpAndId(x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1 tpAndId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1)get_store().find_element_user(TPANDID$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1)get_store().add_element_user(TPANDID$0);
            }
            target.set(tpAndId);
        }
    }
    
    /**
     * Appends and returns a new empty "TpAndId" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1 addNewTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1)get_store().add_element_user(TPANDID$0);
            return target;
        }
    }
    
    /**
     * Unsets the "TpAndId" element
     */
    public void unsetTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TPANDID$0, 0);
        }
    }
    
    /**
     * Gets the "Id" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1 getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Id" element
     */
    public boolean isSetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ID$2) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1 id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1)get_store().add_element_user(ID$2);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1 addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndText1)get_store().add_element_user(ID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Id" element
     */
    public void unsetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ID$2, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58)get_store().find_element_user(PRTRY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Prtry" element
     */
    public boolean isSetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRY$4) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58)get_store().find_element_user(PRTRY$4, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58)get_store().add_element_user(PRTRY$4);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification58)get_store().add_element_user(PRTRY$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Prtry" element
     */
    public void unsetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRY$4, 0);
        }
    }
}
