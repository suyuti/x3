/*
 * XML Type:  RejectionOrRepairReason18
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML RejectionOrRepairReason18(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class RejectionOrRepairReason18Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18
{
    private static final long serialVersionUID = 1L;
    
    public RejectionOrRepairReason18Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CD$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Cd");
    private static final javax.xml.namespace.QName ADDTLRSNINF$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "AddtlRsnInf");
    
    
    /**
     * Gets the "Cd" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Cd" element
     */
    public void setCd(x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice)get_store().add_element_user(CD$0);
            }
            target.set(cd);
        }
    }
    
    /**
     * Appends and returns a new empty "Cd" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice addNewCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice)get_store().add_element_user(CD$0);
            return target;
        }
    }
    
    /**
     * Gets the "AddtlRsnInf" element
     */
    public java.lang.String getAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddtlRsnInf" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text xgetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(ADDTLRSNINF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddtlRsnInf" element
     */
    public boolean isSetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLRSNINF$2) != 0;
        }
    }
    
    /**
     * Sets the "AddtlRsnInf" element
     */
    public void setAddtlRsnInf(java.lang.String addtlRsnInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDTLRSNINF$2);
            }
            target.setStringValue(addtlRsnInf);
        }
    }
    
    /**
     * Sets (as xml) the "AddtlRsnInf" element
     */
    public void xsetAddtlRsnInf(x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text addtlRsnInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text)get_store().add_element_user(ADDTLRSNINF$2);
            }
            target.set(addtlRsnInf);
        }
    }
    
    /**
     * Unsets the "AddtlRsnInf" element
     */
    public void unsetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLRSNINF$2, 0);
        }
    }
}
