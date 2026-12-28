/*
 * XML Type:  GenericDocumentIdentification1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.GenericDocumentIdentification1
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML GenericDocumentIdentification1(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public class GenericDocumentIdentification1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x04.x001.x020.isoStdIso20022TechXsdSese.GenericDocumentIdentification1
{
    private static final long serialVersionUID = 1L;
    
    public GenericDocumentIdentification1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MSGNB$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "MsgNb");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "Id");
    
    
    /**
     * Gets the "MsgNb" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice getMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice)get_store().find_element_user(MSGNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgNb" element
     */
    public boolean isSetMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGNB$0) != 0;
        }
    }
    
    /**
     * Sets the "MsgNb" element
     */
    public void setMsgNb(x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice msgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice)get_store().find_element_user(MSGNB$0, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice)get_store().add_element_user(MSGNB$0);
            }
            target.set(msgNb);
        }
    }
    
    /**
     * Appends and returns a new empty "MsgNb" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice addNewMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.DocumentNumber1Choice)get_store().add_element_user(MSGNB$0);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgNb" element
     */
    public void unsetMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGNB$0, 0);
        }
    }
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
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
    public x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ID$2);
            }
            target.set(id);
        }
    }
}
