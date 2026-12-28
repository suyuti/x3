/*
 * XML Type:  CorporateActionEventReference2Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionEventReference2Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionEventReference2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2Choice
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionEventReference2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LKDOFFCLCORPACTNEVTID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "LkdOffclCorpActnEvtId");
    private static final javax.xml.namespace.QName LKDCORPACTNID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "LkdCorpActnId");
    
    
    /**
     * Gets the "LkdOffclCorpActnEvtId" element
     */
    public java.lang.String getLkdOffclCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LKDOFFCLCORPACTNEVTID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LkdOffclCorpActnEvtId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetLkdOffclCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(LKDOFFCLCORPACTNEVTID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "LkdOffclCorpActnEvtId" element
     */
    public boolean isSetLkdOffclCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LKDOFFCLCORPACTNEVTID$0) != 0;
        }
    }
    
    /**
     * Sets the "LkdOffclCorpActnEvtId" element
     */
    public void setLkdOffclCorpActnEvtId(java.lang.String lkdOffclCorpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LKDOFFCLCORPACTNEVTID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LKDOFFCLCORPACTNEVTID$0);
            }
            target.setStringValue(lkdOffclCorpActnEvtId);
        }
    }
    
    /**
     * Sets (as xml) the "LkdOffclCorpActnEvtId" element
     */
    public void xsetLkdOffclCorpActnEvtId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text lkdOffclCorpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(LKDOFFCLCORPACTNEVTID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(LKDOFFCLCORPACTNEVTID$0);
            }
            target.set(lkdOffclCorpActnEvtId);
        }
    }
    
    /**
     * Unsets the "LkdOffclCorpActnEvtId" element
     */
    public void unsetLkdOffclCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LKDOFFCLCORPACTNEVTID$0, 0);
        }
    }
    
    /**
     * Gets the "LkdCorpActnId" element
     */
    public java.lang.String getLkdCorpActnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LKDCORPACTNID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LkdCorpActnId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetLkdCorpActnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(LKDCORPACTNID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "LkdCorpActnId" element
     */
    public boolean isSetLkdCorpActnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LKDCORPACTNID$2) != 0;
        }
    }
    
    /**
     * Sets the "LkdCorpActnId" element
     */
    public void setLkdCorpActnId(java.lang.String lkdCorpActnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LKDCORPACTNID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LKDCORPACTNID$2);
            }
            target.setStringValue(lkdCorpActnId);
        }
    }
    
    /**
     * Sets (as xml) the "LkdCorpActnId" element
     */
    public void xsetLkdCorpActnId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text lkdCorpActnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(LKDCORPACTNID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(LKDCORPACTNID$2);
            }
            target.set(lkdCorpActnId);
        }
    }
    
    /**
     * Unsets the "LkdCorpActnId" element
     */
    public void unsetLkdCorpActnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LKDCORPACTNID$2, 0);
        }
    }
}
