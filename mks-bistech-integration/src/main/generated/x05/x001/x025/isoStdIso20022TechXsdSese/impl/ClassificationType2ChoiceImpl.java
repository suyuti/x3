/*
 * XML Type:  ClassificationType2Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.ClassificationType2Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML ClassificationType2Choice(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class ClassificationType2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.ClassificationType2Choice
{
    private static final long serialVersionUID = 1L;
    
    public ClassificationType2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CLSSFCTNFININSTRM$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "ClssfctnFinInstrm");
    private static final javax.xml.namespace.QName ALTRNCLSSFCTN$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "AltrnClssfctn");
    
    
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.CFIIdentifier xgetClssfctnFinInstrm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CFIIdentifier target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CFIIdentifier)get_store().find_element_user(CLSSFCTNFININSTRM$0, 0);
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
    public void xsetClssfctnFinInstrm(x05.x001.x025.isoStdIso20022TechXsdSese.CFIIdentifier clssfctnFinInstrm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CFIIdentifier target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CFIIdentifier)get_store().find_element_user(CLSSFCTNFININSTRM$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.CFIIdentifier)get_store().add_element_user(CLSSFCTNFININSTRM$0);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 getAltrnClssfctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().find_element_user(ALTRNCLSSFCTN$2, 0);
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
    public void setAltrnClssfctn(x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 altrnClssfctn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().find_element_user(ALTRNCLSSFCTN$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().add_element_user(ALTRNCLSSFCTN$2);
            }
            target.set(altrnClssfctn);
        }
    }
    
    /**
     * Appends and returns a new empty "AltrnClssfctn" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 addNewAltrnClssfctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().add_element_user(ALTRNCLSSFCTN$2);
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
