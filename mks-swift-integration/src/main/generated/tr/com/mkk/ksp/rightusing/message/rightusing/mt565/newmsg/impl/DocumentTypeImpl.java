/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CORPACTNINSTR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CorpActnInstr");
    
    
    /**
     * Gets the "CorpActnInstr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01 getCorpActnInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01)get_store().find_element_user(CORPACTNINSTR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CorpActnInstr" element
     */
    public void setCorpActnInstr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01 corpActnInstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01)get_store().find_element_user(CORPACTNINSTR$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01)get_store().add_element_user(CORPACTNINSTR$0);
            }
            target.set(corpActnInstr);
        }
    }
    
    /**
     * Appends and returns a new empty "CorpActnInstr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01 addNewCorpActnInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01)get_store().add_element_user(CORPACTNINSTR$0);
            return target;
        }
    }
}
