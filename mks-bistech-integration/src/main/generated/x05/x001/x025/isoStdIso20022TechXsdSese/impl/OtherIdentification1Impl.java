/*
 * XML Type:  OtherIdentification1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML OtherIdentification1(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class OtherIdentification1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1
{
    private static final long serialVersionUID = 1L;
    
    public OtherIdentification1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Id");
    private static final javax.xml.namespace.QName SFX$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Sfx");
    private static final javax.xml.namespace.QName TP$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Tp");
    
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Id" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(java.lang.String id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Gets the "Sfx" element
     */
    public java.lang.String getSfx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFX$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Sfx" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max16Text xgetSfx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max16Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max16Text)get_store().find_element_user(SFX$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Sfx" element
     */
    public boolean isSetSfx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SFX$2) != 0;
        }
    }
    
    /**
     * Sets the "Sfx" element
     */
    public void setSfx(java.lang.String sfx)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFX$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SFX$2);
            }
            target.setStringValue(sfx);
        }
    }
    
    /**
     * Sets (as xml) the "Sfx" element
     */
    public void xsetSfx(x05.x001.x025.isoStdIso20022TechXsdSese.Max16Text sfx)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max16Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max16Text)get_store().find_element_user(SFX$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max16Text)get_store().add_element_user(SFX$2);
            }
            target.set(sfx);
        }
    }
    
    /**
     * Unsets the "Sfx" element
     */
    public void unsetSfx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SFX$2, 0);
        }
    }
    
    /**
     * Gets the "Tp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice)get_store().find_element_user(TP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Tp" element
     */
    public void setTp(x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice)get_store().find_element_user(TP$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice)get_store().add_element_user(TP$4);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice)get_store().add_element_user(TP$4);
            return target;
        }
    }
}
