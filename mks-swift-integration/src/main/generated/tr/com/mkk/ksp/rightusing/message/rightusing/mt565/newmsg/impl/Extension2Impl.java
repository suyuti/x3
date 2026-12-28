/*
 * XML Type:  Extension2
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML Extension2(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class Extension2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2
{
    private static final long serialVersionUID = 1L;
    
    public Extension2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PLCANDNM$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PlcAndNm");
    private static final javax.xml.namespace.QName XTNSNENVLP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "XtnsnEnvlp");
    
    
    /**
     * Gets the "PlcAndNm" element
     */
    public java.lang.String getPlcAndNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCANDNM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PlcAndNm" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max350Text xgetPlcAndNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max350Text)get_store().find_element_user(PLCANDNM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PlcAndNm" element
     */
    public boolean isSetPlcAndNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PLCANDNM$0) != 0;
        }
    }
    
    /**
     * Sets the "PlcAndNm" element
     */
    public void setPlcAndNm(java.lang.String plcAndNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCANDNM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCANDNM$0);
            }
            target.setStringValue(plcAndNm);
        }
    }
    
    /**
     * Sets (as xml) the "PlcAndNm" element
     */
    public void xsetPlcAndNm(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max350Text plcAndNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max350Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max350Text)get_store().find_element_user(PLCANDNM$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max350Text)get_store().add_element_user(PLCANDNM$0);
            }
            target.set(plcAndNm);
        }
    }
    
    /**
     * Unsets the "PlcAndNm" element
     */
    public void unsetPlcAndNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PLCANDNM$0, 0);
        }
    }
    
    /**
     * Gets the "XtnsnEnvlp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1 getXtnsnEnvlp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1)get_store().find_element_user(XTNSNENVLP$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "XtnsnEnvlp" element
     */
    public void setXtnsnEnvlp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1 xtnsnEnvlp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1)get_store().find_element_user(XTNSNENVLP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1)get_store().add_element_user(XTNSNENVLP$2);
            }
            target.set(xtnsnEnvlp);
        }
    }
    
    /**
     * Appends and returns a new empty "XtnsnEnvlp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1 addNewXtnsnEnvlp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ExtensionEnvelope1)get_store().add_element_user(XTNSNENVLP$2);
            return target;
        }
    }
}
