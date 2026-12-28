/*
 * XML Type:  ParticipantIdentity
 * Namespace: http://ksp.mkk.com.tr/account/message/account/v0_005
 * Java type: tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.account.message.account.v0005.impl;
/**
 * An XML ParticipantIdentity(@http://ksp.mkk.com.tr/account/message/account/v0_005).
 *
 * This is a complex type.
 */
public class ParticipantIdentityImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity
{
    private static final long serialVersionUID = 1L;
    
    public ParticipantIdentityImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DOMESTICREAL$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DomesticReal");
    private static final javax.xml.namespace.QName DOMESTICLEGAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DomesticLegal");
    private static final javax.xml.namespace.QName TRUST$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "Trust");
    private static final javax.xml.namespace.QName FOREIGNLEGAL$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "ForeignLegal");
    private static final javax.xml.namespace.QName FOREIGNREAL$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "ForeignReal");
    private static final javax.xml.namespace.QName DOMESTICFUND$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DomesticFund");
    private static final javax.xml.namespace.QName FOREIGNFUND$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "ForeignFund");
    private static final javax.xml.namespace.QName OTHER$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "Other");
    
    
    /**
     * Gets the "DomesticReal" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal getDomesticReal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal)get_store().find_element_user(DOMESTICREAL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DomesticReal" element
     */
    public boolean isSetDomesticReal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOMESTICREAL$0) != 0;
        }
    }
    
    /**
     * Sets the "DomesticReal" element
     */
    public void setDomesticReal(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal domesticReal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal)get_store().find_element_user(DOMESTICREAL$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal)get_store().add_element_user(DOMESTICREAL$0);
            }
            target.set(domesticReal);
        }
    }
    
    /**
     * Appends and returns a new empty "DomesticReal" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal addNewDomesticReal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal)get_store().add_element_user(DOMESTICREAL$0);
            return target;
        }
    }
    
    /**
     * Unsets the "DomesticReal" element
     */
    public void unsetDomesticReal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOMESTICREAL$0, 0);
        }
    }
    
    /**
     * Gets the "DomesticLegal" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal getDomesticLegal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal)get_store().find_element_user(DOMESTICLEGAL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DomesticLegal" element
     */
    public boolean isSetDomesticLegal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOMESTICLEGAL$2) != 0;
        }
    }
    
    /**
     * Sets the "DomesticLegal" element
     */
    public void setDomesticLegal(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal domesticLegal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal)get_store().find_element_user(DOMESTICLEGAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal)get_store().add_element_user(DOMESTICLEGAL$2);
            }
            target.set(domesticLegal);
        }
    }
    
    /**
     * Appends and returns a new empty "DomesticLegal" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal addNewDomesticLegal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal)get_store().add_element_user(DOMESTICLEGAL$2);
            return target;
        }
    }
    
    /**
     * Unsets the "DomesticLegal" element
     */
    public void unsetDomesticLegal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOMESTICLEGAL$2, 0);
        }
    }
    
    /**
     * Gets the "Trust" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust getTrust()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust)get_store().find_element_user(TRUST$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Trust" element
     */
    public boolean isSetTrust()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRUST$4) != 0;
        }
    }
    
    /**
     * Sets the "Trust" element
     */
    public void setTrust(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust trust)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust)get_store().find_element_user(TRUST$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust)get_store().add_element_user(TRUST$4);
            }
            target.set(trust);
        }
    }
    
    /**
     * Appends and returns a new empty "Trust" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust addNewTrust()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust)get_store().add_element_user(TRUST$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Trust" element
     */
    public void unsetTrust()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRUST$4, 0);
        }
    }
    
    /**
     * Gets the "ForeignLegal" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal getForeignLegal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal)get_store().find_element_user(FOREIGNLEGAL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ForeignLegal" element
     */
    public boolean isSetForeignLegal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FOREIGNLEGAL$6) != 0;
        }
    }
    
    /**
     * Sets the "ForeignLegal" element
     */
    public void setForeignLegal(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal foreignLegal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal)get_store().find_element_user(FOREIGNLEGAL$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal)get_store().add_element_user(FOREIGNLEGAL$6);
            }
            target.set(foreignLegal);
        }
    }
    
    /**
     * Appends and returns a new empty "ForeignLegal" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal addNewForeignLegal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal)get_store().add_element_user(FOREIGNLEGAL$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ForeignLegal" element
     */
    public void unsetForeignLegal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FOREIGNLEGAL$6, 0);
        }
    }
    
    /**
     * Gets the "ForeignReal" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal getForeignReal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal)get_store().find_element_user(FOREIGNREAL$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ForeignReal" element
     */
    public boolean isSetForeignReal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FOREIGNREAL$8) != 0;
        }
    }
    
    /**
     * Sets the "ForeignReal" element
     */
    public void setForeignReal(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal foreignReal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal)get_store().find_element_user(FOREIGNREAL$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal)get_store().add_element_user(FOREIGNREAL$8);
            }
            target.set(foreignReal);
        }
    }
    
    /**
     * Appends and returns a new empty "ForeignReal" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal addNewForeignReal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal)get_store().add_element_user(FOREIGNREAL$8);
            return target;
        }
    }
    
    /**
     * Unsets the "ForeignReal" element
     */
    public void unsetForeignReal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FOREIGNREAL$8, 0);
        }
    }
    
    /**
     * Gets the "DomesticFund" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund getDomesticFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund)get_store().find_element_user(DOMESTICFUND$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DomesticFund" element
     */
    public boolean isSetDomesticFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOMESTICFUND$10) != 0;
        }
    }
    
    /**
     * Sets the "DomesticFund" element
     */
    public void setDomesticFund(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund domesticFund)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund)get_store().find_element_user(DOMESTICFUND$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund)get_store().add_element_user(DOMESTICFUND$10);
            }
            target.set(domesticFund);
        }
    }
    
    /**
     * Appends and returns a new empty "DomesticFund" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund addNewDomesticFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund)get_store().add_element_user(DOMESTICFUND$10);
            return target;
        }
    }
    
    /**
     * Unsets the "DomesticFund" element
     */
    public void unsetDomesticFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOMESTICFUND$10, 0);
        }
    }
    
    /**
     * Gets the "ForeignFund" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund getForeignFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund)get_store().find_element_user(FOREIGNFUND$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ForeignFund" element
     */
    public boolean isSetForeignFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FOREIGNFUND$12) != 0;
        }
    }
    
    /**
     * Sets the "ForeignFund" element
     */
    public void setForeignFund(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund foreignFund)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund)get_store().find_element_user(FOREIGNFUND$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund)get_store().add_element_user(FOREIGNFUND$12);
            }
            target.set(foreignFund);
        }
    }
    
    /**
     * Appends and returns a new empty "ForeignFund" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund addNewForeignFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund)get_store().add_element_user(FOREIGNFUND$12);
            return target;
        }
    }
    
    /**
     * Unsets the "ForeignFund" element
     */
    public void unsetForeignFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FOREIGNFUND$12, 0);
        }
    }
    
    /**
     * Gets the "Other" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other getOther()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other)get_store().find_element_user(OTHER$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Other" element
     */
    public boolean isSetOther()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHER$14) != 0;
        }
    }
    
    /**
     * Sets the "Other" element
     */
    public void setOther(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other other)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other)get_store().find_element_user(OTHER$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other)get_store().add_element_user(OTHER$14);
            }
            target.set(other);
        }
    }
    
    /**
     * Appends and returns a new empty "Other" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other addNewOther()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other)get_store().add_element_user(OTHER$14);
            return target;
        }
    }
    
    /**
     * Unsets the "Other" element
     */
    public void unsetOther()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHER$14, 0);
        }
    }
    /**
     * An XML DomesticReal(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public static class DomesticRealImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticReal
    {
        private static final long serialVersionUID = 1L;
        
        public DomesticRealImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName DRNAME$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DRName");
        private static final javax.xml.namespace.QName DRSURNAME$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DRSurname");
        private static final javax.xml.namespace.QName DRIDENTITYNO$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DRIdentityNo");
        private static final javax.xml.namespace.QName DRBIRTHDATE$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DRBirthDate");
        private static final javax.xml.namespace.QName DRTAXIDENTITYNO$8 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DRTaxIdentityNo");
        
        
        /**
         * Gets the "DRName" element
         */
        public java.lang.String getDRName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRNAME$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DRName" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorName xgetDRName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(DRNAME$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DRName" element
         */
        public void setDRName(java.lang.String drName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRNAME$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRNAME$0);
                }
                target.setStringValue(drName);
            }
        }
        
        /**
         * Sets (as xml) the "DRName" element
         */
        public void xsetDRName(tr.com.mkk.ksp.common.message.v0005.InvestorName drName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(DRNAME$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().add_element_user(DRNAME$0);
                }
                target.set(drName);
            }
        }
        
        /**
         * Gets the "DRSurname" element
         */
        public java.lang.String getDRSurname()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRSURNAME$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DRSurname" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorSurName xgetDRSurname()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorSurName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorSurName)get_store().find_element_user(DRSURNAME$2, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DRSurname" element
         */
        public void setDRSurname(java.lang.String drSurname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRSURNAME$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRSURNAME$2);
                }
                target.setStringValue(drSurname);
            }
        }
        
        /**
         * Sets (as xml) the "DRSurname" element
         */
        public void xsetDRSurname(tr.com.mkk.ksp.common.message.v0005.InvestorSurName drSurname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorSurName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorSurName)get_store().find_element_user(DRSURNAME$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorSurName)get_store().add_element_user(DRSURNAME$2);
                }
                target.set(drSurname);
            }
        }
        
        /**
         * Gets the "DRIdentityNo" element
         */
        public java.lang.String getDRIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRIDENTITYNO$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DRIdentityNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetDRIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(DRIDENTITYNO$4, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DRIdentityNo" element
         */
        public void setDRIdentityNo(java.lang.String drIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRIDENTITYNO$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRIDENTITYNO$4);
                }
                target.setStringValue(drIdentityNo);
            }
        }
        
        /**
         * Sets (as xml) the "DRIdentityNo" element
         */
        public void xsetDRIdentityNo(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber drIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(DRIDENTITYNO$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().add_element_user(DRIDENTITYNO$4);
                }
                target.set(drIdentityNo);
            }
        }
        
        /**
         * Gets the "DRBirthDate" element
         */
        public java.lang.String getDRBirthDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRBIRTHDATE$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DRBirthDate" element
         */
        public tr.com.mkk.ksp.common.message.v0005.DateType xgetDRBirthDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DRBIRTHDATE$6, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DRBirthDate" element
         */
        public void setDRBirthDate(java.lang.String drBirthDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRBIRTHDATE$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRBIRTHDATE$6);
                }
                target.setStringValue(drBirthDate);
            }
        }
        
        /**
         * Sets (as xml) the "DRBirthDate" element
         */
        public void xsetDRBirthDate(tr.com.mkk.ksp.common.message.v0005.DateType drBirthDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DRBIRTHDATE$6, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(DRBIRTHDATE$6);
                }
                target.set(drBirthDate);
            }
        }
        
        /**
         * Gets the "DRTaxIdentityNo" element
         */
        public java.lang.String getDRTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRTAXIDENTITYNO$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DRTaxIdentityNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber xgetDRTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(DRTAXIDENTITYNO$8, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DRTaxIdentityNo" element
         */
        public void setDRTaxIdentityNo(java.lang.String drTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRTAXIDENTITYNO$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRTAXIDENTITYNO$8);
                }
                target.setStringValue(drTaxIdentityNo);
            }
        }
        
        /**
         * Sets (as xml) the "DRTaxIdentityNo" element
         */
        public void xsetDRTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber drTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(DRTAXIDENTITYNO$8, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().add_element_user(DRTAXIDENTITYNO$8);
                }
                target.set(drTaxIdentityNo);
            }
        }
    }
    /**
     * An XML DomesticLegal(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public static class DomesticLegalImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticLegal
    {
        private static final long serialVersionUID = 1L;
        
        public DomesticLegalImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName DLTITLE$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DLTitle");
        private static final javax.xml.namespace.QName DLTRADEREGDEPT$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DLTradeRegDept");
        private static final javax.xml.namespace.QName DLTRADEREGDATE$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DLTradeRegDate");
        private static final javax.xml.namespace.QName DLTRADEREGNO$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DLTradeRegNo");
        private static final javax.xml.namespace.QName DLSECTORCODE$8 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DLSectorCode");
        private static final javax.xml.namespace.QName DLSUBSECTORCODE$10 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DLSubSectorCode");
        private static final javax.xml.namespace.QName DLTAXIDENTITYNO$12 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DLTaxIdentityNo");
        
        
        /**
         * Gets the "DLTitle" element
         */
        public java.lang.String getDLTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTITLE$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DLTitle" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetDLTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(DLTITLE$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DLTitle" element
         */
        public void setDLTitle(java.lang.String dlTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTITLE$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DLTITLE$0);
                }
                target.setStringValue(dlTitle);
            }
        }
        
        /**
         * Sets (as xml) the "DLTitle" element
         */
        public void xsetDLTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle dlTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(DLTITLE$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().add_element_user(DLTITLE$0);
                }
                target.set(dlTitle);
            }
        }
        
        /**
         * Gets the "DLTradeRegDept" element
         */
        public java.lang.String getDLTradeRegDept()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTRADEREGDEPT$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DLTradeRegDept" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment xgetDLTradeRegDept()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment)get_store().find_element_user(DLTRADEREGDEPT$2, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DLTradeRegDept" element
         */
        public void setDLTradeRegDept(java.lang.String dlTradeRegDept)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTRADEREGDEPT$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DLTRADEREGDEPT$2);
                }
                target.setStringValue(dlTradeRegDept);
            }
        }
        
        /**
         * Sets (as xml) the "DLTradeRegDept" element
         */
        public void xsetDLTradeRegDept(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment dlTradeRegDept)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment)get_store().find_element_user(DLTRADEREGDEPT$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment)get_store().add_element_user(DLTRADEREGDEPT$2);
                }
                target.set(dlTradeRegDept);
            }
        }
        
        /**
         * Gets the "DLTradeRegDate" element
         */
        public java.lang.String getDLTradeRegDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTRADEREGDATE$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DLTradeRegDate" element
         */
        public tr.com.mkk.ksp.common.message.v0005.DateType xgetDLTradeRegDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DLTRADEREGDATE$4, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DLTradeRegDate" element
         */
        public void setDLTradeRegDate(java.lang.String dlTradeRegDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTRADEREGDATE$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DLTRADEREGDATE$4);
                }
                target.setStringValue(dlTradeRegDate);
            }
        }
        
        /**
         * Sets (as xml) the "DLTradeRegDate" element
         */
        public void xsetDLTradeRegDate(tr.com.mkk.ksp.common.message.v0005.DateType dlTradeRegDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DLTRADEREGDATE$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(DLTRADEREGDATE$4);
                }
                target.set(dlTradeRegDate);
            }
        }
        
        /**
         * Gets the "DLTradeRegNo" element
         */
        public java.lang.String getDLTradeRegNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTRADEREGNO$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DLTradeRegNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber xgetDLTradeRegNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber)get_store().find_element_user(DLTRADEREGNO$6, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DLTradeRegNo" element
         */
        public void setDLTradeRegNo(java.lang.String dlTradeRegNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTRADEREGNO$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DLTRADEREGNO$6);
                }
                target.setStringValue(dlTradeRegNo);
            }
        }
        
        /**
         * Sets (as xml) the "DLTradeRegNo" element
         */
        public void xsetDLTradeRegNo(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber dlTradeRegNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber)get_store().find_element_user(DLTRADEREGNO$6, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber)get_store().add_element_user(DLTRADEREGNO$6);
                }
                target.set(dlTradeRegNo);
            }
        }
        
        /**
         * Gets the "DLSectorCode" element
         */
        public java.lang.String getDLSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLSECTORCODE$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DLSectorCode" element
         */
        public tr.com.mkk.ksp.common.message.v0005.SectorCode xgetDLSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorCode)get_store().find_element_user(DLSECTORCODE$8, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DLSectorCode" element
         */
        public void setDLSectorCode(java.lang.String dlSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLSECTORCODE$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DLSECTORCODE$8);
                }
                target.setStringValue(dlSectorCode);
            }
        }
        
        /**
         * Sets (as xml) the "DLSectorCode" element
         */
        public void xsetDLSectorCode(tr.com.mkk.ksp.common.message.v0005.SectorCode dlSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorCode)get_store().find_element_user(DLSECTORCODE$8, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.SectorCode)get_store().add_element_user(DLSECTORCODE$8);
                }
                target.set(dlSectorCode);
            }
        }
        
        /**
         * Gets the "DLSubSectorCode" element
         */
        public java.lang.String getDLSubSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLSUBSECTORCODE$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DLSubSectorCode" element
         */
        public tr.com.mkk.ksp.common.message.v0005.SectorSubCode xgetDLSubSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorSubCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorSubCode)get_store().find_element_user(DLSUBSECTORCODE$10, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DLSubSectorCode" element
         */
        public void setDLSubSectorCode(java.lang.String dlSubSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLSUBSECTORCODE$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DLSUBSECTORCODE$10);
                }
                target.setStringValue(dlSubSectorCode);
            }
        }
        
        /**
         * Sets (as xml) the "DLSubSectorCode" element
         */
        public void xsetDLSubSectorCode(tr.com.mkk.ksp.common.message.v0005.SectorSubCode dlSubSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorSubCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorSubCode)get_store().find_element_user(DLSUBSECTORCODE$10, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.SectorSubCode)get_store().add_element_user(DLSUBSECTORCODE$10);
                }
                target.set(dlSubSectorCode);
            }
        }
        
        /**
         * Gets the "DLTaxIdentityNo" element
         */
        public java.lang.String getDLTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTAXIDENTITYNO$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DLTaxIdentityNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber xgetDLTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(DLTAXIDENTITYNO$12, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DLTaxIdentityNo" element
         */
        public void setDLTaxIdentityNo(java.lang.String dlTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DLTAXIDENTITYNO$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DLTAXIDENTITYNO$12);
                }
                target.setStringValue(dlTaxIdentityNo);
            }
        }
        
        /**
         * Sets (as xml) the "DLTaxIdentityNo" element
         */
        public void xsetDLTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber dlTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(DLTAXIDENTITYNO$12, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().add_element_user(DLTAXIDENTITYNO$12);
                }
                target.set(dlTaxIdentityNo);
            }
        }
    }
    /**
     * An XML Trust(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public static class TrustImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Trust
    {
        private static final long serialVersionUID = 1L;
        
        public TrustImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName TTITLE$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TTitle");
        private static final javax.xml.namespace.QName TTRADEREGDEPT$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TTradeRegDept");
        private static final javax.xml.namespace.QName TTRADEREGDATE$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TTradeRegDate");
        private static final javax.xml.namespace.QName TTRADEREGNO$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TTradeRegNo");
        private static final javax.xml.namespace.QName TSECTORCODE$8 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TSectorCode");
        private static final javax.xml.namespace.QName TSUBSECTORCODE$10 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TSubSectorCode");
        private static final javax.xml.namespace.QName TTAXIDENTITYNO$12 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TTaxIdentityNo");
        private static final javax.xml.namespace.QName TSWIFTBIC$14 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TSwiftBIC");
        
        
        /**
         * Gets the "TTitle" element
         */
        public java.lang.String getTTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTITLE$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TTitle" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetTTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(TTITLE$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "TTitle" element
         */
        public void setTTitle(java.lang.String tTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTITLE$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TTITLE$0);
                }
                target.setStringValue(tTitle);
            }
        }
        
        /**
         * Sets (as xml) the "TTitle" element
         */
        public void xsetTTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle tTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(TTITLE$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().add_element_user(TTITLE$0);
                }
                target.set(tTitle);
            }
        }
        
        /**
         * Gets the "TTradeRegDept" element
         */
        public java.lang.String getTTradeRegDept()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTRADEREGDEPT$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TTradeRegDept" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment xgetTTradeRegDept()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment)get_store().find_element_user(TTRADEREGDEPT$2, 0);
                return target;
            }
        }
        
        /**
         * Sets the "TTradeRegDept" element
         */
        public void setTTradeRegDept(java.lang.String tTradeRegDept)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTRADEREGDEPT$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TTRADEREGDEPT$2);
                }
                target.setStringValue(tTradeRegDept);
            }
        }
        
        /**
         * Sets (as xml) the "TTradeRegDept" element
         */
        public void xsetTTradeRegDept(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment tTradeRegDept)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment)get_store().find_element_user(TTRADEREGDEPT$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment)get_store().add_element_user(TTRADEREGDEPT$2);
                }
                target.set(tTradeRegDept);
            }
        }
        
        /**
         * Gets the "TTradeRegDate" element
         */
        public java.lang.String getTTradeRegDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTRADEREGDATE$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TTradeRegDate" element
         */
        public tr.com.mkk.ksp.common.message.v0005.DateType xgetTTradeRegDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TTRADEREGDATE$4, 0);
                return target;
            }
        }
        
        /**
         * Sets the "TTradeRegDate" element
         */
        public void setTTradeRegDate(java.lang.String tTradeRegDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTRADEREGDATE$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TTRADEREGDATE$4);
                }
                target.setStringValue(tTradeRegDate);
            }
        }
        
        /**
         * Sets (as xml) the "TTradeRegDate" element
         */
        public void xsetTTradeRegDate(tr.com.mkk.ksp.common.message.v0005.DateType tTradeRegDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TTRADEREGDATE$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TTRADEREGDATE$4);
                }
                target.set(tTradeRegDate);
            }
        }
        
        /**
         * Gets the "TTradeRegNo" element
         */
        public java.lang.String getTTradeRegNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTRADEREGNO$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TTradeRegNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber xgetTTradeRegNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber)get_store().find_element_user(TTRADEREGNO$6, 0);
                return target;
            }
        }
        
        /**
         * Sets the "TTradeRegNo" element
         */
        public void setTTradeRegNo(java.lang.String tTradeRegNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTRADEREGNO$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TTRADEREGNO$6);
                }
                target.setStringValue(tTradeRegNo);
            }
        }
        
        /**
         * Sets (as xml) the "TTradeRegNo" element
         */
        public void xsetTTradeRegNo(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber tTradeRegNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber)get_store().find_element_user(TTRADEREGNO$6, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber)get_store().add_element_user(TTRADEREGNO$6);
                }
                target.set(tTradeRegNo);
            }
        }
        
        /**
         * Gets the "TSectorCode" element
         */
        public java.lang.String getTSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TSECTORCODE$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TSectorCode" element
         */
        public tr.com.mkk.ksp.common.message.v0005.SectorCode xgetTSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorCode)get_store().find_element_user(TSECTORCODE$8, 0);
                return target;
            }
        }
        
        /**
         * Sets the "TSectorCode" element
         */
        public void setTSectorCode(java.lang.String tSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TSECTORCODE$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TSECTORCODE$8);
                }
                target.setStringValue(tSectorCode);
            }
        }
        
        /**
         * Sets (as xml) the "TSectorCode" element
         */
        public void xsetTSectorCode(tr.com.mkk.ksp.common.message.v0005.SectorCode tSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorCode)get_store().find_element_user(TSECTORCODE$8, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.SectorCode)get_store().add_element_user(TSECTORCODE$8);
                }
                target.set(tSectorCode);
            }
        }
        
        /**
         * Gets the "TSubSectorCode" element
         */
        public java.lang.String getTSubSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TSUBSECTORCODE$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TSubSectorCode" element
         */
        public tr.com.mkk.ksp.common.message.v0005.SectorSubCode xgetTSubSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorSubCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorSubCode)get_store().find_element_user(TSUBSECTORCODE$10, 0);
                return target;
            }
        }
        
        /**
         * Sets the "TSubSectorCode" element
         */
        public void setTSubSectorCode(java.lang.String tSubSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TSUBSECTORCODE$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TSUBSECTORCODE$10);
                }
                target.setStringValue(tSubSectorCode);
            }
        }
        
        /**
         * Sets (as xml) the "TSubSectorCode" element
         */
        public void xsetTSubSectorCode(tr.com.mkk.ksp.common.message.v0005.SectorSubCode tSubSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorSubCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorSubCode)get_store().find_element_user(TSUBSECTORCODE$10, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.SectorSubCode)get_store().add_element_user(TSUBSECTORCODE$10);
                }
                target.set(tSubSectorCode);
            }
        }
        
        /**
         * Gets the "TTaxIdentityNo" element
         */
        public java.lang.String getTTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTAXIDENTITYNO$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TTaxIdentityNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber xgetTTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(TTAXIDENTITYNO$12, 0);
                return target;
            }
        }
        
        /**
         * Sets the "TTaxIdentityNo" element
         */
        public void setTTaxIdentityNo(java.lang.String tTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTAXIDENTITYNO$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TTAXIDENTITYNO$12);
                }
                target.setStringValue(tTaxIdentityNo);
            }
        }
        
        /**
         * Sets (as xml) the "TTaxIdentityNo" element
         */
        public void xsetTTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber tTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(TTAXIDENTITYNO$12, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().add_element_user(TTAXIDENTITYNO$12);
                }
                target.set(tTaxIdentityNo);
            }
        }
        
        /**
         * Gets the "TSwiftBIC" element
         */
        public java.lang.String getTSwiftBIC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TSWIFTBIC$14, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TSwiftBIC" element
         */
        public tr.com.mkk.ksp.common.message.v0005.BicCode xgetTSwiftBIC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(TSWIFTBIC$14, 0);
                return target;
            }
        }
        
        /**
         * Sets the "TSwiftBIC" element
         */
        public void setTSwiftBIC(java.lang.String tSwiftBIC)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TSWIFTBIC$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TSWIFTBIC$14);
                }
                target.setStringValue(tSwiftBIC);
            }
        }
        
        /**
         * Sets (as xml) the "TSwiftBIC" element
         */
        public void xsetTSwiftBIC(tr.com.mkk.ksp.common.message.v0005.BicCode tSwiftBIC)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(TSWIFTBIC$14, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().add_element_user(TSWIFTBIC$14);
                }
                target.set(tSwiftBIC);
            }
        }
    }
    /**
     * An XML ForeignLegal(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public static class ForeignLegalImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignLegal
    {
        private static final long serialVersionUID = 1L;
        
        public ForeignLegalImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName FLTITLE$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FLTitle");
        private static final javax.xml.namespace.QName FLSECTORCODE$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FLSectorCode");
        private static final javax.xml.namespace.QName FLSUBSECTORCODE$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FLSubSectorCode");
        private static final javax.xml.namespace.QName FLTAXIDENTITYNO$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FLTaxIdentityNo");
        private static final javax.xml.namespace.QName FLTAXIDENTITYTITLE$8 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FLTaxIdentityTitle");
        private static final javax.xml.namespace.QName FLSWIFTBIC$10 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FLSwiftBIC");
        private static final javax.xml.namespace.QName ISPERMANENTREPR$12 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "IsPermanentRepr");
        
        
        /**
         * Gets the "FLTitle" element
         */
        public java.lang.String getFLTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTITLE$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FLTitle" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetFLTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(FLTITLE$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FLTitle" element
         */
        public void setFLTitle(java.lang.String flTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTITLE$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLTITLE$0);
                }
                target.setStringValue(flTitle);
            }
        }
        
        /**
         * Sets (as xml) the "FLTitle" element
         */
        public void xsetFLTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle flTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(FLTITLE$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().add_element_user(FLTITLE$0);
                }
                target.set(flTitle);
            }
        }
        
        /**
         * Gets the "FLSectorCode" element
         */
        public java.lang.String getFLSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLSECTORCODE$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FLSectorCode" element
         */
        public tr.com.mkk.ksp.common.message.v0005.SectorCode xgetFLSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorCode)get_store().find_element_user(FLSECTORCODE$2, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FLSectorCode" element
         */
        public void setFLSectorCode(java.lang.String flSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLSECTORCODE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLSECTORCODE$2);
                }
                target.setStringValue(flSectorCode);
            }
        }
        
        /**
         * Sets (as xml) the "FLSectorCode" element
         */
        public void xsetFLSectorCode(tr.com.mkk.ksp.common.message.v0005.SectorCode flSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorCode)get_store().find_element_user(FLSECTORCODE$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.SectorCode)get_store().add_element_user(FLSECTORCODE$2);
                }
                target.set(flSectorCode);
            }
        }
        
        /**
         * Gets the "FLSubSectorCode" element
         */
        public java.lang.String getFLSubSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLSUBSECTORCODE$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FLSubSectorCode" element
         */
        public tr.com.mkk.ksp.common.message.v0005.SectorSubCode xgetFLSubSectorCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorSubCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorSubCode)get_store().find_element_user(FLSUBSECTORCODE$4, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FLSubSectorCode" element
         */
        public void setFLSubSectorCode(java.lang.String flSubSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLSUBSECTORCODE$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLSUBSECTORCODE$4);
                }
                target.setStringValue(flSubSectorCode);
            }
        }
        
        /**
         * Sets (as xml) the "FLSubSectorCode" element
         */
        public void xsetFLSubSectorCode(tr.com.mkk.ksp.common.message.v0005.SectorSubCode flSubSectorCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.SectorSubCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.SectorSubCode)get_store().find_element_user(FLSUBSECTORCODE$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.SectorSubCode)get_store().add_element_user(FLSUBSECTORCODE$4);
                }
                target.set(flSubSectorCode);
            }
        }
        
        /**
         * Gets the "FLTaxIdentityNo" element
         */
        public java.lang.String getFLTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTAXIDENTITYNO$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FLTaxIdentityNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber xgetFLTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(FLTAXIDENTITYNO$6, 0);
                return target;
            }
        }
        
        /**
         * True if has "FLTaxIdentityNo" element
         */
        public boolean isSetFLTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FLTAXIDENTITYNO$6) != 0;
            }
        }
        
        /**
         * Sets the "FLTaxIdentityNo" element
         */
        public void setFLTaxIdentityNo(java.lang.String flTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTAXIDENTITYNO$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLTAXIDENTITYNO$6);
                }
                target.setStringValue(flTaxIdentityNo);
            }
        }
        
        /**
         * Sets (as xml) the "FLTaxIdentityNo" element
         */
        public void xsetFLTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber flTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(FLTAXIDENTITYNO$6, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().add_element_user(FLTAXIDENTITYNO$6);
                }
                target.set(flTaxIdentityNo);
            }
        }
        
        /**
         * Unsets the "FLTaxIdentityNo" element
         */
        public void unsetFLTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FLTAXIDENTITYNO$6, 0);
            }
        }
        
        /**
         * Gets the "FLTaxIdentityTitle" element
         */
        public java.lang.String getFLTaxIdentityTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTAXIDENTITYTITLE$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FLTaxIdentityTitle" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetFLTaxIdentityTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(FLTAXIDENTITYTITLE$8, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FLTaxIdentityTitle" element
         */
        public void setFLTaxIdentityTitle(java.lang.String flTaxIdentityTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLTAXIDENTITYTITLE$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLTAXIDENTITYTITLE$8);
                }
                target.setStringValue(flTaxIdentityTitle);
            }
        }
        
        /**
         * Sets (as xml) the "FLTaxIdentityTitle" element
         */
        public void xsetFLTaxIdentityTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle flTaxIdentityTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(FLTAXIDENTITYTITLE$8, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().add_element_user(FLTAXIDENTITYTITLE$8);
                }
                target.set(flTaxIdentityTitle);
            }
        }
        
        /**
         * Gets the "FLSwiftBIC" element
         */
        public java.lang.String getFLSwiftBIC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLSWIFTBIC$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FLSwiftBIC" element
         */
        public tr.com.mkk.ksp.common.message.v0005.BicCode xgetFLSwiftBIC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(FLSWIFTBIC$10, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FLSwiftBIC" element
         */
        public void setFLSwiftBIC(java.lang.String flSwiftBIC)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLSWIFTBIC$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLSWIFTBIC$10);
                }
                target.setStringValue(flSwiftBIC);
            }
        }
        
        /**
         * Sets (as xml) the "FLSwiftBIC" element
         */
        public void xsetFLSwiftBIC(tr.com.mkk.ksp.common.message.v0005.BicCode flSwiftBIC)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(FLSWIFTBIC$10, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().add_element_user(FLSWIFTBIC$10);
                }
                target.set(flSwiftBIC);
            }
        }
        
        /**
         * Gets the "IsPermanentRepr" element
         */
        public java.lang.String getIsPermanentRepr()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPERMANENTREPR$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "IsPermanentRepr" element
         */
        public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPermanentRepr()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPERMANENTREPR$12, 0);
                return target;
            }
        }
        
        /**
         * Sets the "IsPermanentRepr" element
         */
        public void setIsPermanentRepr(java.lang.String isPermanentRepr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPERMANENTREPR$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISPERMANENTREPR$12);
                }
                target.setStringValue(isPermanentRepr);
            }
        }
        
        /**
         * Sets (as xml) the "IsPermanentRepr" element
         */
        public void xsetIsPermanentRepr(tr.com.mkk.ksp.common.message.v0005.YesNo isPermanentRepr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPERMANENTREPR$12, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISPERMANENTREPR$12);
                }
                target.set(isPermanentRepr);
            }
        }
    }
    /**
     * An XML ForeignReal(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public static class ForeignRealImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignReal
    {
        private static final long serialVersionUID = 1L;
        
        public ForeignRealImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName FRNAME$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRName");
        private static final javax.xml.namespace.QName FRSURNAME$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRSurname");
        private static final javax.xml.namespace.QName FRIDENTITYNO$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRIdentityNo");
        private static final javax.xml.namespace.QName FRFATHERNAME$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRFatherName");
        private static final javax.xml.namespace.QName FRMOTHERNAME$8 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRMotherName");
        private static final javax.xml.namespace.QName FRCOUNTRYCODE$10 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRCountryCode");
        private static final javax.xml.namespace.QName FRBIRTHPLACE$12 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRBirthPlace");
        private static final javax.xml.namespace.QName FRBIRTHDATE$14 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRBirthDate");
        private static final javax.xml.namespace.QName FRGENDER$16 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRGender");
        private static final javax.xml.namespace.QName FRTAXIDENTITYNO$18 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FRTaxIdentityNo");
        
        
        /**
         * Gets the "FRName" element
         */
        public java.lang.String getFRName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRNAME$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRName" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorName xgetFRName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(FRNAME$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FRName" element
         */
        public void setFRName(java.lang.String frName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRNAME$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRNAME$0);
                }
                target.setStringValue(frName);
            }
        }
        
        /**
         * Sets (as xml) the "FRName" element
         */
        public void xsetFRName(tr.com.mkk.ksp.common.message.v0005.InvestorName frName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(FRNAME$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().add_element_user(FRNAME$0);
                }
                target.set(frName);
            }
        }
        
        /**
         * Gets the "FRSurname" element
         */
        public java.lang.String getFRSurname()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRSURNAME$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRSurname" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorSurName xgetFRSurname()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorSurName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorSurName)get_store().find_element_user(FRSURNAME$2, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FRSurname" element
         */
        public void setFRSurname(java.lang.String frSurname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRSURNAME$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRSURNAME$2);
                }
                target.setStringValue(frSurname);
            }
        }
        
        /**
         * Sets (as xml) the "FRSurname" element
         */
        public void xsetFRSurname(tr.com.mkk.ksp.common.message.v0005.InvestorSurName frSurname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorSurName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorSurName)get_store().find_element_user(FRSURNAME$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorSurName)get_store().add_element_user(FRSURNAME$2);
                }
                target.set(frSurname);
            }
        }
        
        /**
         * Gets the "FRIdentityNo" element
         */
        public java.lang.String getFRIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRIDENTITYNO$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRIdentityNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorIdentityCertificateNumber xgetFRIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorIdentityCertificateNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityCertificateNumber)get_store().find_element_user(FRIDENTITYNO$4, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FRIdentityNo" element
         */
        public void setFRIdentityNo(java.lang.String frIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRIDENTITYNO$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRIDENTITYNO$4);
                }
                target.setStringValue(frIdentityNo);
            }
        }
        
        /**
         * Sets (as xml) the "FRIdentityNo" element
         */
        public void xsetFRIdentityNo(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityCertificateNumber frIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorIdentityCertificateNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityCertificateNumber)get_store().find_element_user(FRIDENTITYNO$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityCertificateNumber)get_store().add_element_user(FRIDENTITYNO$4);
                }
                target.set(frIdentityNo);
            }
        }
        
        /**
         * Gets the "FRFatherName" element
         */
        public java.lang.String getFRFatherName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRFATHERNAME$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRFatherName" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorName xgetFRFatherName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(FRFATHERNAME$6, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FRFatherName" element
         */
        public void setFRFatherName(java.lang.String frFatherName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRFATHERNAME$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRFATHERNAME$6);
                }
                target.setStringValue(frFatherName);
            }
        }
        
        /**
         * Sets (as xml) the "FRFatherName" element
         */
        public void xsetFRFatherName(tr.com.mkk.ksp.common.message.v0005.InvestorName frFatherName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(FRFATHERNAME$6, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().add_element_user(FRFATHERNAME$6);
                }
                target.set(frFatherName);
            }
        }
        
        /**
         * Gets the "FRMotherName" element
         */
        public java.lang.String getFRMotherName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRMOTHERNAME$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRMotherName" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorName xgetFRMotherName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(FRMOTHERNAME$8, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FRMotherName" element
         */
        public void setFRMotherName(java.lang.String frMotherName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRMOTHERNAME$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRMOTHERNAME$8);
                }
                target.setStringValue(frMotherName);
            }
        }
        
        /**
         * Sets (as xml) the "FRMotherName" element
         */
        public void xsetFRMotherName(tr.com.mkk.ksp.common.message.v0005.InvestorName frMotherName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(FRMOTHERNAME$8, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().add_element_user(FRMOTHERNAME$8);
                }
                target.set(frMotherName);
            }
        }
        
        /**
         * Gets the "FRCountryCode" element
         */
        public java.lang.String getFRCountryCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRCOUNTRYCODE$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRCountryCode" element
         */
        public tr.com.mkk.ksp.common.message.v0005.CountryCode xgetFRCountryCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.CountryCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.CountryCode)get_store().find_element_user(FRCOUNTRYCODE$10, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FRCountryCode" element
         */
        public void setFRCountryCode(java.lang.String frCountryCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRCOUNTRYCODE$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRCOUNTRYCODE$10);
                }
                target.setStringValue(frCountryCode);
            }
        }
        
        /**
         * Sets (as xml) the "FRCountryCode" element
         */
        public void xsetFRCountryCode(tr.com.mkk.ksp.common.message.v0005.CountryCode frCountryCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.CountryCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.CountryCode)get_store().find_element_user(FRCOUNTRYCODE$10, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.CountryCode)get_store().add_element_user(FRCOUNTRYCODE$10);
                }
                target.set(frCountryCode);
            }
        }
        
        /**
         * Gets the "FRBirthPlace" element
         */
        public java.lang.String getFRBirthPlace()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRBIRTHPLACE$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRBirthPlace" element
         */
        public tr.com.mkk.ksp.common.message.v0005.BirthPlace xgetFRBirthPlace()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BirthPlace target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BirthPlace)get_store().find_element_user(FRBIRTHPLACE$12, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FRBirthPlace" element
         */
        public void setFRBirthPlace(java.lang.String frBirthPlace)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRBIRTHPLACE$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRBIRTHPLACE$12);
                }
                target.setStringValue(frBirthPlace);
            }
        }
        
        /**
         * Sets (as xml) the "FRBirthPlace" element
         */
        public void xsetFRBirthPlace(tr.com.mkk.ksp.common.message.v0005.BirthPlace frBirthPlace)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BirthPlace target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BirthPlace)get_store().find_element_user(FRBIRTHPLACE$12, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.BirthPlace)get_store().add_element_user(FRBIRTHPLACE$12);
                }
                target.set(frBirthPlace);
            }
        }
        
        /**
         * Gets the "FRBirthDate" element
         */
        public java.lang.String getFRBirthDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRBIRTHDATE$14, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRBirthDate" element
         */
        public tr.com.mkk.ksp.common.message.v0005.DateType xgetFRBirthDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(FRBIRTHDATE$14, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FRBirthDate" element
         */
        public void setFRBirthDate(java.lang.String frBirthDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRBIRTHDATE$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRBIRTHDATE$14);
                }
                target.setStringValue(frBirthDate);
            }
        }
        
        /**
         * Sets (as xml) the "FRBirthDate" element
         */
        public void xsetFRBirthDate(tr.com.mkk.ksp.common.message.v0005.DateType frBirthDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(FRBIRTHDATE$14, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(FRBIRTHDATE$14);
                }
                target.set(frBirthDate);
            }
        }
        
        /**
         * Gets the "FRGender" element
         */
        public java.lang.String getFRGender()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRGENDER$16, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRGender" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorGender xgetFRGender()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorGender target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorGender)get_store().find_element_user(FRGENDER$16, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FRGender" element
         */
        public void setFRGender(java.lang.String frGender)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRGENDER$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRGENDER$16);
                }
                target.setStringValue(frGender);
            }
        }
        
        /**
         * Sets (as xml) the "FRGender" element
         */
        public void xsetFRGender(tr.com.mkk.ksp.common.message.v0005.InvestorGender frGender)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorGender target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorGender)get_store().find_element_user(FRGENDER$16, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorGender)get_store().add_element_user(FRGENDER$16);
                }
                target.set(frGender);
            }
        }
        
        /**
         * Gets the "FRTaxIdentityNo" element
         */
        public java.lang.String getFRTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRTAXIDENTITYNO$18, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FRTaxIdentityNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber xgetFRTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(FRTAXIDENTITYNO$18, 0);
                return target;
            }
        }
        
        /**
         * True if has "FRTaxIdentityNo" element
         */
        public boolean isSetFRTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FRTAXIDENTITYNO$18) != 0;
            }
        }
        
        /**
         * Sets the "FRTaxIdentityNo" element
         */
        public void setFRTaxIdentityNo(java.lang.String frTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FRTAXIDENTITYNO$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FRTAXIDENTITYNO$18);
                }
                target.setStringValue(frTaxIdentityNo);
            }
        }
        
        /**
         * Sets (as xml) the "FRTaxIdentityNo" element
         */
        public void xsetFRTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber frTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(FRTAXIDENTITYNO$18, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().add_element_user(FRTAXIDENTITYNO$18);
                }
                target.set(frTaxIdentityNo);
            }
        }
        
        /**
         * Unsets the "FRTaxIdentityNo" element
         */
        public void unsetFRTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FRTAXIDENTITYNO$18, 0);
            }
        }
    }
    /**
     * An XML DomesticFund(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public static class DomesticFundImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.DomesticFund
    {
        private static final long serialVersionUID = 1L;
        
        public DomesticFundImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName DFTITLE$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DFTitle");
        private static final javax.xml.namespace.QName DFSWIFTBIC$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DFSwiftBIC");
        private static final javax.xml.namespace.QName DFTAXIDENTITYNO$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DFTaxIdentityNo");
        
        
        /**
         * Gets the "DFTitle" element
         */
        public java.lang.String getDFTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DFTITLE$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DFTitle" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetDFTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(DFTITLE$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DFTitle" element
         */
        public void setDFTitle(java.lang.String dfTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DFTITLE$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DFTITLE$0);
                }
                target.setStringValue(dfTitle);
            }
        }
        
        /**
         * Sets (as xml) the "DFTitle" element
         */
        public void xsetDFTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle dfTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(DFTITLE$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().add_element_user(DFTITLE$0);
                }
                target.set(dfTitle);
            }
        }
        
        /**
         * Gets the "DFSwiftBIC" element
         */
        public java.lang.String getDFSwiftBIC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DFSWIFTBIC$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DFSwiftBIC" element
         */
        public tr.com.mkk.ksp.common.message.v0005.BicCode xgetDFSwiftBIC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(DFSWIFTBIC$2, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DFSwiftBIC" element
         */
        public void setDFSwiftBIC(java.lang.String dfSwiftBIC)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DFSWIFTBIC$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DFSWIFTBIC$2);
                }
                target.setStringValue(dfSwiftBIC);
            }
        }
        
        /**
         * Sets (as xml) the "DFSwiftBIC" element
         */
        public void xsetDFSwiftBIC(tr.com.mkk.ksp.common.message.v0005.BicCode dfSwiftBIC)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(DFSWIFTBIC$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().add_element_user(DFSWIFTBIC$2);
                }
                target.set(dfSwiftBIC);
            }
        }
        
        /**
         * Gets the "DFTaxIdentityNo" element
         */
        public java.lang.String getDFTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DFTAXIDENTITYNO$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DFTaxIdentityNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber xgetDFTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(DFTAXIDENTITYNO$4, 0);
                return target;
            }
        }
        
        /**
         * Sets the "DFTaxIdentityNo" element
         */
        public void setDFTaxIdentityNo(java.lang.String dfTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DFTAXIDENTITYNO$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DFTAXIDENTITYNO$4);
                }
                target.setStringValue(dfTaxIdentityNo);
            }
        }
        
        /**
         * Sets (as xml) the "DFTaxIdentityNo" element
         */
        public void xsetDFTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber dfTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(DFTAXIDENTITYNO$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().add_element_user(DFTAXIDENTITYNO$4);
                }
                target.set(dfTaxIdentityNo);
            }
        }
    }
    /**
     * An XML ForeignFund(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public static class ForeignFundImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.ForeignFund
    {
        private static final long serialVersionUID = 1L;
        
        public ForeignFundImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName FFTITLE$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FFTitle");
        private static final javax.xml.namespace.QName FFSWIFTBIC$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FFSwiftBIC");
        private static final javax.xml.namespace.QName FFTAXIDENTITYNO$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FFTaxIdentityNo");
        private static final javax.xml.namespace.QName FFTAXTITLE$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "FFTaxTitle");
        
        
        /**
         * Gets the "FFTitle" element
         */
        public java.lang.String getFFTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FFTITLE$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FFTitle" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetFFTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(FFTITLE$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FFTitle" element
         */
        public void setFFTitle(java.lang.String ffTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FFTITLE$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FFTITLE$0);
                }
                target.setStringValue(ffTitle);
            }
        }
        
        /**
         * Sets (as xml) the "FFTitle" element
         */
        public void xsetFFTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle ffTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(FFTITLE$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().add_element_user(FFTITLE$0);
                }
                target.set(ffTitle);
            }
        }
        
        /**
         * Gets the "FFSwiftBIC" element
         */
        public java.lang.String getFFSwiftBIC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FFSWIFTBIC$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FFSwiftBIC" element
         */
        public tr.com.mkk.ksp.common.message.v0005.BicCode xgetFFSwiftBIC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(FFSWIFTBIC$2, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FFSwiftBIC" element
         */
        public void setFFSwiftBIC(java.lang.String ffSwiftBIC)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FFSWIFTBIC$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FFSWIFTBIC$2);
                }
                target.setStringValue(ffSwiftBIC);
            }
        }
        
        /**
         * Sets (as xml) the "FFSwiftBIC" element
         */
        public void xsetFFSwiftBIC(tr.com.mkk.ksp.common.message.v0005.BicCode ffSwiftBIC)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(FFSWIFTBIC$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().add_element_user(FFSWIFTBIC$2);
                }
                target.set(ffSwiftBIC);
            }
        }
        
        /**
         * Gets the "FFTaxIdentityNo" element
         */
        public java.lang.String getFFTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FFTAXIDENTITYNO$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FFTaxIdentityNo" element
         */
        public tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber xgetFFTaxIdentityNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(FFTAXIDENTITYNO$4, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FFTaxIdentityNo" element
         */
        public void setFFTaxIdentityNo(java.lang.String ffTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FFTAXIDENTITYNO$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FFTAXIDENTITYNO$4);
                }
                target.setStringValue(ffTaxIdentityNo);
            }
        }
        
        /**
         * Sets (as xml) the "FFTaxIdentityNo" element
         */
        public void xsetFFTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber ffTaxIdentityNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().find_element_user(FFTAXIDENTITYNO$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.TaxIdentityNumber)get_store().add_element_user(FFTAXIDENTITYNO$4);
                }
                target.set(ffTaxIdentityNo);
            }
        }
        
        /**
         * Gets the "FFTaxTitle" element
         */
        public java.lang.String getFFTaxTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FFTAXTITLE$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FFTaxTitle" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetFFTaxTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(FFTAXTITLE$6, 0);
                return target;
            }
        }
        
        /**
         * Sets the "FFTaxTitle" element
         */
        public void setFFTaxTitle(java.lang.String ffTaxTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FFTAXTITLE$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FFTAXTITLE$6);
                }
                target.setStringValue(ffTaxTitle);
            }
        }
        
        /**
         * Sets (as xml) the "FFTaxTitle" element
         */
        public void xsetFFTaxTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle ffTaxTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(FFTAXTITLE$6, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().add_element_user(FFTAXTITLE$6);
                }
                target.set(ffTaxTitle);
            }
        }
    }
    /**
     * An XML Other(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public static class OtherImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity.Other
    {
        private static final long serialVersionUID = 1L;
        
        public OtherImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OTHERTITLE$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "OtherTitle");
        private static final javax.xml.namespace.QName OTHERTRADEREGDEPT$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "OtherTradeRegDept");
        
        
        /**
         * Gets the "OtherTitle" element
         */
        public java.lang.String getOtherTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERTITLE$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "OtherTitle" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetOtherTitle()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(OTHERTITLE$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "OtherTitle" element
         */
        public void setOtherTitle(java.lang.String otherTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERTITLE$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHERTITLE$0);
                }
                target.setStringValue(otherTitle);
            }
        }
        
        /**
         * Sets (as xml) the "OtherTitle" element
         */
        public void xsetOtherTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle otherTitle)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(OTHERTITLE$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().add_element_user(OTHERTITLE$0);
                }
                target.set(otherTitle);
            }
        }
        
        /**
         * Gets the "OtherTradeRegDept" element
         */
        public java.lang.String getOtherTradeRegDept()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERTRADEREGDEPT$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "OtherTradeRegDept" element
         */
        public tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment xgetOtherTradeRegDept()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment)get_store().find_element_user(OTHERTRADEREGDEPT$2, 0);
                return target;
            }
        }
        
        /**
         * Sets the "OtherTradeRegDept" element
         */
        public void setOtherTradeRegDept(java.lang.String otherTradeRegDept)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERTRADEREGDEPT$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHERTRADEREGDEPT$2);
                }
                target.setStringValue(otherTradeRegDept);
            }
        }
        
        /**
         * Sets (as xml) the "OtherTradeRegDept" element
         */
        public void xsetOtherTradeRegDept(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment otherTradeRegDept)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment)get_store().find_element_user(OTHERTRADEREGDEPT$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment)get_store().add_element_user(OTHERTRADEREGDEPT$2);
                }
                target.set(otherTradeRegDept);
            }
        }
    }
}
