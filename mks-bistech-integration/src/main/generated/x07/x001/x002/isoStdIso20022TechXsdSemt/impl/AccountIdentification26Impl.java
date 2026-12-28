/*
 * XML Type:  AccountIdentification26
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML AccountIdentification26(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class AccountIdentification26Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26
{
    private static final long serialVersionUID = 1L;
    
    public AccountIdentification26Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRTRY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Prtry");
    
    
    /**
     * Gets the "Prtry" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4)get_store().find_element_user(PRTRY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4)get_store().find_element_user(PRTRY$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4)get_store().add_element_user(PRTRY$0);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.SimpleIdentificationInformation4)get_store().add_element_user(PRTRY$0);
            return target;
        }
    }
}
