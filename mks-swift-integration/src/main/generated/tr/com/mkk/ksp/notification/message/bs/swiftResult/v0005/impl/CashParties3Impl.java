/*
 * XML Type:  CashParties3
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML CashParties3(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class CashParties3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3
{
    private static final long serialVersionUID = 1L;
    
    public CashParties3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DBTR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Dbtr");
    private static final javax.xml.namespace.QName DBTRAGT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DbtrAgt");
    private static final javax.xml.namespace.QName CDTR$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Cdtr");
    private static final javax.xml.namespace.QName CDTRAGT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CdtrAgt");
    
    
    /**
     * Gets the "Dbtr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 getDbtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20)get_store().find_element_user(DBTR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Dbtr" element
     */
    public boolean isSetDbtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DBTR$0) != 0;
        }
    }
    
    /**
     * Sets the "Dbtr" element
     */
    public void setDbtr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 dbtr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20)get_store().find_element_user(DBTR$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20)get_store().add_element_user(DBTR$0);
            }
            target.set(dbtr);
        }
    }
    
    /**
     * Appends and returns a new empty "Dbtr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 addNewDbtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20)get_store().add_element_user(DBTR$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Dbtr" element
     */
    public void unsetDbtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DBTR$0, 0);
        }
    }
    
    /**
     * Gets the "DbtrAgt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 getDbtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15)get_store().find_element_user(DBTRAGT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DbtrAgt" element
     */
    public boolean isSetDbtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DBTRAGT$2) != 0;
        }
    }
    
    /**
     * Sets the "DbtrAgt" element
     */
    public void setDbtrAgt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 dbtrAgt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15)get_store().find_element_user(DBTRAGT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15)get_store().add_element_user(DBTRAGT$2);
            }
            target.set(dbtrAgt);
        }
    }
    
    /**
     * Appends and returns a new empty "DbtrAgt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 addNewDbtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15)get_store().add_element_user(DBTRAGT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "DbtrAgt" element
     */
    public void unsetDbtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DBTRAGT$2, 0);
        }
    }
    
    /**
     * Gets the "Cdtr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 getCdtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20)get_store().find_element_user(CDTR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Cdtr" element
     */
    public boolean isSetCdtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CDTR$4) != 0;
        }
    }
    
    /**
     * Sets the "Cdtr" element
     */
    public void setCdtr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 cdtr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20)get_store().find_element_user(CDTR$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20)get_store().add_element_user(CDTR$4);
            }
            target.set(cdtr);
        }
    }
    
    /**
     * Appends and returns a new empty "Cdtr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 addNewCdtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20)get_store().add_element_user(CDTR$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Cdtr" element
     */
    public void unsetCdtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CDTR$4, 0);
        }
    }
    
    /**
     * Gets the "CdtrAgt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 getCdtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15)get_store().find_element_user(CDTRAGT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CdtrAgt" element
     */
    public boolean isSetCdtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CDTRAGT$6) != 0;
        }
    }
    
    /**
     * Sets the "CdtrAgt" element
     */
    public void setCdtrAgt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 cdtrAgt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15)get_store().find_element_user(CDTRAGT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15)get_store().add_element_user(CDTRAGT$6);
            }
            target.set(cdtrAgt);
        }
    }
    
    /**
     * Appends and returns a new empty "CdtrAgt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 addNewCdtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15)get_store().add_element_user(CDTRAGT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "CdtrAgt" element
     */
    public void unsetCdtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CDTRAGT$6, 0);
        }
    }
}
