/*
 * XML Type:  PledgeeTypeAndAnyBICIdentifier1
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML PledgeeTypeAndAnyBICIdentifier1(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class PledgeeTypeAndAnyBICIdentifier1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeTypeAndAnyBICIdentifier1
{
    private static final long serialVersionUID = 1L;
    
    public PledgeeTypeAndAnyBICIdentifier1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Id");
    private static final javax.xml.namespace.QName PLDGEETP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "PldgeeTp");
    
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AnyBICIdentifier xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AnyBICIdentifier)get_store().find_element_user(ID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(java.lang.String id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AnyBICIdentifier id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AnyBICIdentifier)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AnyBICIdentifier)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Gets the "PldgeeTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code.Enum getPldgeeTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLDGEETP$2, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PldgeeTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code xgetPldgeeTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code)get_store().find_element_user(PLDGEETP$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PldgeeTp" element
     */
    public void setPldgeeTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code.Enum pldgeeTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLDGEETP$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLDGEETP$2);
            }
            target.setEnumValue(pldgeeTp);
        }
    }
    
    /**
     * Sets (as xml) the "PldgeeTp" element
     */
    public void xsetPldgeeTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code pldgeeTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code)get_store().find_element_user(PLDGEETP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PledgeeType1Code)get_store().add_element_user(PLDGEETP$2);
            }
            target.set(pldgeeTp);
        }
    }
}
