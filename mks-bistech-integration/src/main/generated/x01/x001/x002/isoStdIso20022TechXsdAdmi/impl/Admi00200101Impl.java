/*
 * XML Type:  admi.002.001.01
 * Namespace: urn:iso:std:iso:20022:tech:xsd:admi.002.001.01
 * Java type: x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x002.isoStdIso20022TechXsdAdmi.impl;
/**
 * An XML admi.002.001.01(@urn:iso:std:iso:20022:tech:xsd:admi.002.001.01).
 *
 * This is a complex type.
 */
public class Admi00200101Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101
{
    private static final long serialVersionUID = 1L;
    
    public Admi00200101Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RLTDREF$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "RltdRef");
    private static final javax.xml.namespace.QName RSN$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "Rsn");
    
    
    /**
     * Gets the "RltdRef" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference getRltdRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference)get_store().find_element_user(RLTDREF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RltdRef" element
     */
    public void setRltdRef(x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference rltdRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference)get_store().find_element_user(RLTDREF$0, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference)get_store().add_element_user(RLTDREF$0);
            }
            target.set(rltdRef);
        }
    }
    
    /**
     * Appends and returns a new empty "RltdRef" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference addNewRltdRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference)get_store().add_element_user(RLTDREF$0);
            return target;
        }
    }
    
    /**
     * Gets the "Rsn" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 getRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2)get_store().find_element_user(RSN$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Rsn" element
     */
    public void setRsn(x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 rsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2)get_store().find_element_user(RSN$2, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2)get_store().add_element_user(RSN$2);
            }
            target.set(rsn);
        }
    }
    
    /**
     * Appends and returns a new empty "Rsn" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 addNewRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2)get_store().add_element_user(RSN$2);
            return target;
        }
    }
}
