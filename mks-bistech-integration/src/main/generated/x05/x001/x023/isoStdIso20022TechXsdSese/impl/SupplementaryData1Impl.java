/*
 * XML Type:  SupplementaryData1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SupplementaryData1(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class SupplementaryData1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1
{
    private static final long serialVersionUID = 1L;
    
    public SupplementaryData1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PLCANDNM$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "PlcAndNm");
    private static final javax.xml.namespace.QName ENVLP$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Envlp");
    
    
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text xgetPlcAndNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text)get_store().find_element_user(PLCANDNM$0, 0);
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
    public void xsetPlcAndNm(x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text plcAndNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text)get_store().find_element_user(PLCANDNM$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max350Text)get_store().add_element_user(PLCANDNM$0);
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
     * Gets the "Envlp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1 getEnvlp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1)get_store().find_element_user(ENVLP$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Envlp" element
     */
    public void setEnvlp(x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1 envlp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1)get_store().find_element_user(ENVLP$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1)get_store().add_element_user(ENVLP$2);
            }
            target.set(envlp);
        }
    }
    
    /**
     * Appends and returns a new empty "Envlp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1 addNewEnvlp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryDataEnvelope1)get_store().add_element_user(ENVLP$2);
            return target;
        }
    }
}
