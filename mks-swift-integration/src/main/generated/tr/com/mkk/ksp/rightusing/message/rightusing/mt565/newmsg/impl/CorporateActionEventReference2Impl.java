/*
 * XML Type:  CorporateActionEventReference2
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionEventReference2(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionEventReference2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionEventReference2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EVTID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "EvtId");
    private static final javax.xml.namespace.QName LKGTP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "LkgTp");
    
    
    /**
     * Gets the "EvtId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice getEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice)get_store().find_element_user(EVTID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "EvtId" element
     */
    public void setEvtId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice evtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice)get_store().find_element_user(EVTID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice)get_store().add_element_user(EVTID$0);
            }
            target.set(evtId);
        }
    }
    
    /**
     * Appends and returns a new empty "EvtId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice addNewEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice)get_store().add_element_user(EVTID$0);
            return target;
        }
    }
    
    /**
     * Gets the "LkgTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice getLkgTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().find_element_user(LKGTP$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LkgTp" element
     */
    public boolean isSetLkgTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LKGTP$2) != 0;
        }
    }
    
    /**
     * Sets the "LkgTp" element
     */
    public void setLkgTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice lkgTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().find_element_user(LKGTP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().add_element_user(LKGTP$2);
            }
            target.set(lkgTp);
        }
    }
    
    /**
     * Appends and returns a new empty "LkgTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice addNewLkgTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().add_element_user(LKGTP$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LkgTp" element
     */
    public void unsetLkgTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LKGTP$2, 0);
        }
    }
}
