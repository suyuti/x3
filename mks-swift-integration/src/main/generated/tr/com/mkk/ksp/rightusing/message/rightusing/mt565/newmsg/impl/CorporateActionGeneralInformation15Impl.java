/*
 * XML Type:  CorporateActionGeneralInformation15
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionGeneralInformation15(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionGeneralInformation15Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionGeneralInformation15Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CORPACTNEVTID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CorpActnEvtId");
    private static final javax.xml.namespace.QName OFFCLCORPACTNEVTID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OffclCorpActnEvtId");
    private static final javax.xml.namespace.QName EVTTP$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "EvtTp");
    private static final javax.xml.namespace.QName UNDRLYGSCTY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "UndrlygScty");
    
    
    /**
     * Gets the "CorpActnEvtId" element
     */
    public java.lang.String getCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNEVTID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CorpActnEvtId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CORPACTNEVTID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CorpActnEvtId" element
     */
    public void setCorpActnEvtId(java.lang.String corpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPACTNEVTID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORPACTNEVTID$0);
            }
            target.setStringValue(corpActnEvtId);
        }
    }
    
    /**
     * Sets (as xml) the "CorpActnEvtId" element
     */
    public void xsetCorpActnEvtId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text corpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(CORPACTNEVTID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(CORPACTNEVTID$0);
            }
            target.set(corpActnEvtId);
        }
    }
    
    /**
     * Gets the "OffclCorpActnEvtId" element
     */
    public java.lang.String getOffclCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OFFCLCORPACTNEVTID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OffclCorpActnEvtId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetOffclCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(OFFCLCORPACTNEVTID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "OffclCorpActnEvtId" element
     */
    public boolean isSetOffclCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OFFCLCORPACTNEVTID$2) != 0;
        }
    }
    
    /**
     * Sets the "OffclCorpActnEvtId" element
     */
    public void setOffclCorpActnEvtId(java.lang.String offclCorpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OFFCLCORPACTNEVTID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OFFCLCORPACTNEVTID$2);
            }
            target.setStringValue(offclCorpActnEvtId);
        }
    }
    
    /**
     * Sets (as xml) the "OffclCorpActnEvtId" element
     */
    public void xsetOffclCorpActnEvtId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text offclCorpActnEvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(OFFCLCORPACTNEVTID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(OFFCLCORPACTNEVTID$2);
            }
            target.set(offclCorpActnEvtId);
        }
    }
    
    /**
     * Unsets the "OffclCorpActnEvtId" element
     */
    public void unsetOffclCorpActnEvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OFFCLCORPACTNEVTID$2, 0);
        }
    }
    
    /**
     * Gets the "EvtTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice getEvtTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice)get_store().find_element_user(EVTTP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "EvtTp" element
     */
    public void setEvtTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice evtTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice)get_store().find_element_user(EVTTP$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice)get_store().add_element_user(EVTTP$4);
            }
            target.set(evtTp);
        }
    }
    
    /**
     * Appends and returns a new empty "EvtTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice addNewEvtTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice)get_store().add_element_user(EVTTP$4);
            return target;
        }
    }
    
    /**
     * Gets the "UndrlygScty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 getUndrlygScty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9)get_store().find_element_user(UNDRLYGSCTY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "UndrlygScty" element
     */
    public boolean isSetUndrlygScty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UNDRLYGSCTY$6) != 0;
        }
    }
    
    /**
     * Sets the "UndrlygScty" element
     */
    public void setUndrlygScty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 undrlygScty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9)get_store().find_element_user(UNDRLYGSCTY$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9)get_store().add_element_user(UNDRLYGSCTY$6);
            }
            target.set(undrlygScty);
        }
    }
    
    /**
     * Appends and returns a new empty "UndrlygScty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 addNewUndrlygScty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9)get_store().add_element_user(UNDRLYGSCTY$6);
            return target;
        }
    }
    
    /**
     * Unsets the "UndrlygScty" element
     */
    public void unsetUndrlygScty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UNDRLYGSCTY$6, 0);
        }
    }
}
