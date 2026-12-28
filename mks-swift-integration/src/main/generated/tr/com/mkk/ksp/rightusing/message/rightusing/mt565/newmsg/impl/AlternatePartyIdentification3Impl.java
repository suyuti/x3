/*
 * XML Type:  AlternatePartyIdentification3
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML AlternatePartyIdentification3(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class AlternatePartyIdentification3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3
{
    private static final long serialVersionUID = 1L;
    
    public AlternatePartyIdentification3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName IDTP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "IdTp");
    private static final javax.xml.namespace.QName CTRY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Ctry");
    private static final javax.xml.namespace.QName ALTRNID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AltrnId");
    
    
    /**
     * Gets the "IdTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice getIdTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice)get_store().find_element_user(IDTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "IdTp" element
     */
    public void setIdTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice idTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice)get_store().find_element_user(IDTP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice)get_store().add_element_user(IDTP$0);
            }
            target.set(idTp);
        }
    }
    
    /**
     * Appends and returns a new empty "IdTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice addNewIdTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IdentificationType5Choice)get_store().add_element_user(IDTP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Ctry" element
     */
    public java.lang.String getCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ctry" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().find_element_user(CTRY$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Ctry" element
     */
    public void setCtry(java.lang.String ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRY$2);
            }
            target.setStringValue(ctry);
        }
    }
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    public void xsetCtry(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().find_element_user(CTRY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode)get_store().add_element_user(CTRY$2);
            }
            target.set(ctry);
        }
    }
    
    /**
     * Gets the "AltrnId" element
     */
    public java.lang.String getAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ALTRNID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AltrnId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text xgetAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text)get_store().find_element_user(ALTRNID$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AltrnId" element
     */
    public void setAltrnId(java.lang.String altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ALTRNID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ALTRNID$4);
            }
            target.setStringValue(altrnId);
        }
    }
    
    /**
     * Sets (as xml) the "AltrnId" element
     */
    public void xsetAltrnId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text)get_store().find_element_user(ALTRNID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax30Text)get_store().add_element_user(ALTRNID$4);
            }
            target.set(altrnId);
        }
    }
}
