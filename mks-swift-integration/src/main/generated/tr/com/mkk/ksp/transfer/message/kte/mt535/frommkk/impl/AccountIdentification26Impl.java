/*
 * XML Type:  AccountIdentification26
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML AccountIdentification26(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class AccountIdentification26Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26
{
    private static final long serialVersionUID = 1L;
    
    public AccountIdentification26Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRTRY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Prtry");
    
    
    /**
     * Gets the "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4)get_store().find_element_user(PRTRY$0, 0);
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
    public void setPrtry(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4)get_store().find_element_user(PRTRY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4)get_store().add_element_user(PRTRY$0);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SimpleIdentificationInformation4)get_store().add_element_user(PRTRY$0);
            return target;
        }
    }
}
