/*
 * XML Type:  PledgeeFormat1Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML PledgeeFormat1Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class PledgeeFormat1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeFormat1Choice
{
    private static final long serialVersionUID = 1L;
    
    public PledgeeFormat1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TPANDID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "TpAndId");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Id");
    private static final javax.xml.namespace.QName PRTRY$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Prtry");
    
    
    /**
     * Gets the "TpAndId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1 getTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1)get_store().find_element_user(TPANDID$0, 0);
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
    public void setTpAndId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1 tpAndId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1)get_store().find_element_user(TPANDID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1)get_store().add_element_user(TPANDID$0);
            }
            target.set(tpAndId);
        }
    }
    
    /**
     * Appends and returns a new empty "TpAndId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1 addNewTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1)get_store().add_element_user(TPANDID$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1 getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1)get_store().find_element_user(ID$2, 0);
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
    public void setId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1 id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1)get_store().add_element_user(ID$2);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1 addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndText1)get_store().add_element_user(ID$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58)get_store().find_element_user(PRTRY$4, 0);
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
    public void setPrtry(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58)get_store().find_element_user(PRTRY$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58)get_store().add_element_user(PRTRY$4);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification58)get_store().add_element_user(PRTRY$4);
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
