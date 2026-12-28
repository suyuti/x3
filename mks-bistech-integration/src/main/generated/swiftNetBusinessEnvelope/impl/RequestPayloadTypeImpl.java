/*
 * XML Type:  RequestPayloadType
 * Namespace: SWIFTNetBusinessEnvelope
 * Java type: swiftNetBusinessEnvelope.RequestPayloadType
 *
 * Automatically generated - do not modify.
 */
package swiftNetBusinessEnvelope.impl;
/**
 * An XML RequestPayloadType(@SWIFTNetBusinessEnvelope).
 *
 * This is a complex type.
 */
public class RequestPayloadTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements swiftNetBusinessEnvelope.RequestPayloadType
{
    private static final long serialVersionUID = 1L;
    
    public RequestPayloadTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName APPHDR$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "AppHdr");
    private static final javax.xml.namespace.QName DOCUMENT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Document");
    private static final javax.xml.namespace.QName DOCUMENT2$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Document");
    private static final javax.xml.namespace.QName DOCUMENT3$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "Document");
    private static final javax.xml.namespace.QName DOCUMENT4$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Document");
    private static final javax.xml.namespace.QName DOCUMENT5$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Document");
    private static final javax.xml.namespace.QName DOCUMENT6$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "Document");
    private static final javax.xml.namespace.QName DOCUMENT7$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Document");
    private static final javax.xml.namespace.QName DOCUMENT8$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Document");
    
    
    /**
     * Gets the "AppHdr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 getAppHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01)get_store().find_element_user(APPHDR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AppHdr" element
     */
    public void setAppHdr(x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 appHdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01)get_store().find_element_user(APPHDR$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01)get_store().add_element_user(APPHDR$0);
            }
            target.set(appHdr);
        }
    }
    
    /**
     * Appends and returns a new empty "AppHdr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 addNewAppHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01)get_store().add_element_user(APPHDR$0);
            return target;
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Document getDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Document" element
     */
    public boolean isSetDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENT$2) != 0;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument(x05.x001.x023.isoStdIso20022TechXsdSese.Document document)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT$2);
            }
            target.set(document);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Document addNewDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Document" element
     */
    public void unsetDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENT$2, 0);
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Document getDocument2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Document target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().find_element_user(DOCUMENT2$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Document" element
     */
    public boolean isSetDocument2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENT2$4) != 0;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument2(x07.x001.x002.isoStdIso20022TechXsdSemt.Document document2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Document target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().find_element_user(DOCUMENT2$4, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().add_element_user(DOCUMENT2$4);
            }
            target.set(document2);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Document addNewDocument2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Document target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().add_element_user(DOCUMENT2$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Document" element
     */
    public void unsetDocument2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENT2$4, 0);
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.Document getDocument3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Document target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT3$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Document" element
     */
    public boolean isSetDocument3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENT3$6) != 0;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument3(x04.x001.x020.isoStdIso20022TechXsdSese.Document document3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Document target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT3$6, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT3$6);
            }
            target.set(document3);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.Document addNewDocument3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Document target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT3$6);
            return target;
        }
    }
    
    /**
     * Unsets the "Document" element
     */
    public void unsetDocument3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENT3$6, 0);
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Document getDocument4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT4$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Document" element
     */
    public boolean isSetDocument4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENT4$8) != 0;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument4(x05.x001.x025.isoStdIso20022TechXsdSese.Document document4)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT4$8, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT4$8);
            }
            target.set(document4);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Document addNewDocument4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT4$8);
            return target;
        }
    }
    
    /**
     * Unsets the "Document" element
     */
    public void unsetDocument4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENT4$8, 0);
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Document getDocument5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Document target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT5$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Document" element
     */
    public boolean isSetDocument5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENT5$10) != 0;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument5(x03.x001.x027.isoStdIso20022TechXsdSese.Document document5)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Document target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT5$10, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT5$10);
            }
            target.set(document5);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Document addNewDocument5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Document target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT5$10);
            return target;
        }
    }
    
    /**
     * Unsets the "Document" element
     */
    public void unsetDocument5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENT5$10, 0);
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Document getDocument6()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Document target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Document)get_store().find_element_user(DOCUMENT6$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Document" element
     */
    public boolean isSetDocument6()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENT6$12) != 0;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument6(x01.x001.x002.isoStdIso20022TechXsdAdmi.Document document6)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Document target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Document)get_store().find_element_user(DOCUMENT6$12, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Document)get_store().add_element_user(DOCUMENT6$12);
            }
            target.set(document6);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Document addNewDocument6()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Document target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Document)get_store().add_element_user(DOCUMENT6$12);
            return target;
        }
    }
    
    /**
     * Unsets the "Document" element
     */
    public void unsetDocument6()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENT6$12, 0);
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Document getDocument7()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Document target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().find_element_user(DOCUMENT7$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Document" element
     */
    public boolean isSetDocument7()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENT7$14) != 0;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument7(x08.x001.x002.isoStdIso20022TechXsdSemt.Document document7)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Document target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().find_element_user(DOCUMENT7$14, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().add_element_user(DOCUMENT7$14);
            }
            target.set(document7);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Document addNewDocument7()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Document target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().add_element_user(DOCUMENT7$14);
            return target;
        }
    }
    
    /**
     * Unsets the "Document" element
     */
    public void unsetDocument7()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENT7$14, 0);
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Document getDocument8()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT8$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Document" element
     */
    public boolean isSetDocument8()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENT8$16) != 0;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument8(x05.x001.x024.isoStdIso20022TechXsdSese.Document document8)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT8$16, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT8$16);
            }
            target.set(document8);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Document addNewDocument8()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT8$16);
            return target;
        }
    }
    
    /**
     * Unsets the "Document" element
     */
    public void unsetDocument8()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENT8$16, 0);
        }
    }
}
