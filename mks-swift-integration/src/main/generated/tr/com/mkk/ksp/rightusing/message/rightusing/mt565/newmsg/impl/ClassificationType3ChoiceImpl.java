/*
 * XML Type:  ClassificationType3Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML ClassificationType3Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class ClassificationType3ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice
{
    private static final long serialVersionUID = 1L;
    
    public ClassificationType3ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CLSSFCTNFININSTRM$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ClssfctnFinInstrm");
    private static final javax.xml.namespace.QName ALTRNCLSSFCTN$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AltrnClssfctn");
    
    
    /**
     * Gets the "ClssfctnFinInstrm" element
     */
    public java.lang.String getClssfctnFinInstrm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLSSFCTNFININSTRM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClssfctnFinInstrm" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CFIIdentifier xgetClssfctnFinInstrm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CFIIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CFIIdentifier)get_store().find_element_user(CLSSFCTNFININSTRM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClssfctnFinInstrm" element
     */
    public boolean isSetClssfctnFinInstrm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLSSFCTNFININSTRM$0) != 0;
        }
    }
    
    /**
     * Sets the "ClssfctnFinInstrm" element
     */
    public void setClssfctnFinInstrm(java.lang.String clssfctnFinInstrm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLSSFCTNFININSTRM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLSSFCTNFININSTRM$0);
            }
            target.setStringValue(clssfctnFinInstrm);
        }
    }
    
    /**
     * Sets (as xml) the "ClssfctnFinInstrm" element
     */
    public void xsetClssfctnFinInstrm(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CFIIdentifier clssfctnFinInstrm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CFIIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CFIIdentifier)get_store().find_element_user(CLSSFCTNFININSTRM$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CFIIdentifier)get_store().add_element_user(CLSSFCTNFININSTRM$0);
            }
            target.set(clssfctnFinInstrm);
        }
    }
    
    /**
     * Unsets the "ClssfctnFinInstrm" element
     */
    public void unsetClssfctnFinInstrm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLSSFCTNFININSTRM$0, 0);
        }
    }
    
    /**
     * Gets the "AltrnClssfctn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 getAltrnClssfctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23)get_store().find_element_user(ALTRNCLSSFCTN$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AltrnClssfctn" element
     */
    public boolean isSetAltrnClssfctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ALTRNCLSSFCTN$2) != 0;
        }
    }
    
    /**
     * Sets the "AltrnClssfctn" element
     */
    public void setAltrnClssfctn(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 altrnClssfctn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23)get_store().find_element_user(ALTRNCLSSFCTN$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23)get_store().add_element_user(ALTRNCLSSFCTN$2);
            }
            target.set(altrnClssfctn);
        }
    }
    
    /**
     * Appends and returns a new empty "AltrnClssfctn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 addNewAltrnClssfctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification23)get_store().add_element_user(ALTRNCLSSFCTN$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AltrnClssfctn" element
     */
    public void unsetAltrnClssfctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ALTRNCLSSFCTN$2, 0);
        }
    }
}
