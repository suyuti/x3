/*
 * XML Type:  RejectionReason2
 * Namespace: urn:iso:std:iso:20022:tech:xsd:admi.002.001.01
 * Java type: x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x002.isoStdIso20022TechXsdAdmi.impl;
/**
 * An XML RejectionReason2(@urn:iso:std:iso:20022:tech:xsd:admi.002.001.01).
 *
 * This is a complex type.
 */
public class RejectionReason2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2
{
    private static final long serialVersionUID = 1L;
    
    public RejectionReason2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RJCTGPTYRSN$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "RjctgPtyRsn");
    private static final javax.xml.namespace.QName RJCTNDTTM$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "RjctnDtTm");
    private static final javax.xml.namespace.QName ERRLCTN$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "ErrLctn");
    private static final javax.xml.namespace.QName RSNDESC$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "RsnDesc");
    private static final javax.xml.namespace.QName ADDTLDATA$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "AddtlData");
    
    
    /**
     * Gets the "RjctgPtyRsn" element
     */
    public java.lang.String getRjctgPtyRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RJCTGPTYRSN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RjctgPtyRsn" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text xgetRjctgPtyRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text)get_store().find_element_user(RJCTGPTYRSN$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RjctgPtyRsn" element
     */
    public void setRjctgPtyRsn(java.lang.String rjctgPtyRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RJCTGPTYRSN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RJCTGPTYRSN$0);
            }
            target.setStringValue(rjctgPtyRsn);
        }
    }
    
    /**
     * Sets (as xml) the "RjctgPtyRsn" element
     */
    public void xsetRjctgPtyRsn(x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text rjctgPtyRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text)get_store().find_element_user(RJCTGPTYRSN$0, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text)get_store().add_element_user(RJCTGPTYRSN$0);
            }
            target.set(rjctgPtyRsn);
        }
    }
    
    /**
     * Gets the "RjctnDtTm" element
     */
    public java.util.Calendar getRjctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RJCTNDTTM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "RjctnDtTm" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.ISODateTime xgetRjctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.ISODateTime target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.ISODateTime)get_store().find_element_user(RJCTNDTTM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RjctnDtTm" element
     */
    public boolean isSetRjctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RJCTNDTTM$2) != 0;
        }
    }
    
    /**
     * Sets the "RjctnDtTm" element
     */
    public void setRjctnDtTm(java.util.Calendar rjctnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RJCTNDTTM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RJCTNDTTM$2);
            }
            target.setCalendarValue(rjctnDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "RjctnDtTm" element
     */
    public void xsetRjctnDtTm(x01.x001.x002.isoStdIso20022TechXsdAdmi.ISODateTime rjctnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.ISODateTime target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.ISODateTime)get_store().find_element_user(RJCTNDTTM$2, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.ISODateTime)get_store().add_element_user(RJCTNDTTM$2);
            }
            target.set(rjctnDtTm);
        }
    }
    
    /**
     * Unsets the "RjctnDtTm" element
     */
    public void unsetRjctnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RJCTNDTTM$2, 0);
        }
    }
    
    /**
     * Gets the "ErrLctn" element
     */
    public java.lang.String getErrLctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ERRLCTN$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ErrLctn" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text xgetErrLctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text)get_store().find_element_user(ERRLCTN$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ErrLctn" element
     */
    public boolean isSetErrLctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ERRLCTN$4) != 0;
        }
    }
    
    /**
     * Sets the "ErrLctn" element
     */
    public void setErrLctn(java.lang.String errLctn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ERRLCTN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ERRLCTN$4);
            }
            target.setStringValue(errLctn);
        }
    }
    
    /**
     * Sets (as xml) the "ErrLctn" element
     */
    public void xsetErrLctn(x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text errLctn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text)get_store().find_element_user(ERRLCTN$4, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text)get_store().add_element_user(ERRLCTN$4);
            }
            target.set(errLctn);
        }
    }
    
    /**
     * Unsets the "ErrLctn" element
     */
    public void unsetErrLctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ERRLCTN$4, 0);
        }
    }
    
    /**
     * Gets the "RsnDesc" element
     */
    public java.lang.String getRsnDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RSNDESC$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RsnDesc" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text xgetRsnDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text)get_store().find_element_user(RSNDESC$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "RsnDesc" element
     */
    public boolean isSetRsnDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RSNDESC$6) != 0;
        }
    }
    
    /**
     * Sets the "RsnDesc" element
     */
    public void setRsnDesc(java.lang.String rsnDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RSNDESC$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RSNDESC$6);
            }
            target.setStringValue(rsnDesc);
        }
    }
    
    /**
     * Sets (as xml) the "RsnDesc" element
     */
    public void xsetRsnDesc(x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text rsnDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text)get_store().find_element_user(RSNDESC$6, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text)get_store().add_element_user(RSNDESC$6);
            }
            target.set(rsnDesc);
        }
    }
    
    /**
     * Unsets the "RsnDesc" element
     */
    public void unsetRsnDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RSNDESC$6, 0);
        }
    }
    
    /**
     * Gets the "AddtlData" element
     */
    public java.lang.String getAddtlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLDATA$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddtlData" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Max20000Text xgetAddtlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max20000Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max20000Text)get_store().find_element_user(ADDTLDATA$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddtlData" element
     */
    public boolean isSetAddtlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLDATA$8) != 0;
        }
    }
    
    /**
     * Sets the "AddtlData" element
     */
    public void setAddtlData(java.lang.String addtlData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLDATA$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDTLDATA$8);
            }
            target.setStringValue(addtlData);
        }
    }
    
    /**
     * Sets (as xml) the "AddtlData" element
     */
    public void xsetAddtlData(x01.x001.x002.isoStdIso20022TechXsdAdmi.Max20000Text addtlData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max20000Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max20000Text)get_store().find_element_user(ADDTLDATA$8, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max20000Text)get_store().add_element_user(ADDTLDATA$8);
            }
            target.set(addtlData);
        }
    }
    
    /**
     * Unsets the "AddtlData" element
     */
    public void unsetAddtlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLDATA$8, 0);
        }
    }
}
