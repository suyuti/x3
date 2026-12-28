/*
 * XML Type:  CashParties17
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML CashParties17(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class CashParties17Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17
{
    private static final long serialVersionUID = 1L;
    
    public CashParties17Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DBTR$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Dbtr");
    private static final javax.xml.namespace.QName DBTRAGT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "DbtrAgt");
    private static final javax.xml.namespace.QName CDTR$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Cdtr");
    private static final javax.xml.namespace.QName CDTRAGT$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CdtrAgt");
    private static final javax.xml.namespace.QName INTRMY$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Intrmy");
    
    
    /**
     * Gets the "Dbtr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 getDbtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39)get_store().find_element_user(DBTR$0, 0);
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
    public void setDbtr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 dbtr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39)get_store().find_element_user(DBTR$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39)get_store().add_element_user(DBTR$0);
            }
            target.set(dbtr);
        }
    }
    
    /**
     * Appends and returns a new empty "Dbtr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 addNewDbtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39)get_store().add_element_user(DBTR$0);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 getDbtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().find_element_user(DBTRAGT$2, 0);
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
    public void setDbtrAgt(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 dbtrAgt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().find_element_user(DBTRAGT$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().add_element_user(DBTRAGT$2);
            }
            target.set(dbtrAgt);
        }
    }
    
    /**
     * Appends and returns a new empty "DbtrAgt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 addNewDbtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().add_element_user(DBTRAGT$2);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 getCdtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39)get_store().find_element_user(CDTR$4, 0);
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
    public void setCdtr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 cdtr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39)get_store().find_element_user(CDTR$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39)get_store().add_element_user(CDTR$4);
            }
            target.set(cdtr);
        }
    }
    
    /**
     * Appends and returns a new empty "Cdtr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 addNewCdtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39)get_store().add_element_user(CDTR$4);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 getCdtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().find_element_user(CDTRAGT$6, 0);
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
    public void setCdtrAgt(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 cdtrAgt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().find_element_user(CDTRAGT$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().add_element_user(CDTRAGT$6);
            }
            target.set(cdtrAgt);
        }
    }
    
    /**
     * Appends and returns a new empty "CdtrAgt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 addNewCdtrAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().add_element_user(CDTRAGT$6);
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
    
    /**
     * Gets the "Intrmy" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 getIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().find_element_user(INTRMY$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Intrmy" element
     */
    public boolean isSetIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRMY$8) != 0;
        }
    }
    
    /**
     * Sets the "Intrmy" element
     */
    public void setIntrmy(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 intrmy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().find_element_user(INTRMY$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().add_element_user(INTRMY$8);
            }
            target.set(intrmy);
        }
    }
    
    /**
     * Appends and returns a new empty "Intrmy" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 addNewIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50)get_store().add_element_user(INTRMY$8);
            return target;
        }
    }
    
    /**
     * Unsets the "Intrmy" element
     */
    public void unsetIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRMY$8, 0);
        }
    }
}
