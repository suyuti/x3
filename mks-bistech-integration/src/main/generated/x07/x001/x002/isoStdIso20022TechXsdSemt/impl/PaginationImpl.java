/*
 * XML Type:  Pagination
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.Pagination
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML Pagination(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class PaginationImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.Pagination
{
    private static final long serialVersionUID = 1L;
    
    public PaginationImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PGNB$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "PgNb");
    private static final javax.xml.namespace.QName LASTPGIND$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "LastPgInd");
    
    
    /**
     * Gets the "PgNb" element
     */
    public java.lang.String getPgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PGNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PgNb" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Max5NumericText xgetPgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Max5NumericText target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max5NumericText)get_store().find_element_user(PGNB$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PgNb" element
     */
    public void setPgNb(java.lang.String pgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PGNB$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PGNB$0);
            }
            target.setStringValue(pgNb);
        }
    }
    
    /**
     * Sets (as xml) the "PgNb" element
     */
    public void xsetPgNb(x07.x001.x002.isoStdIso20022TechXsdSemt.Max5NumericText pgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Max5NumericText target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max5NumericText)get_store().find_element_user(PGNB$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max5NumericText)get_store().add_element_user(PGNB$0);
            }
            target.set(pgNb);
        }
    }
    
    /**
     * Gets the "LastPgInd" element
     */
    public boolean getLastPgInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTPGIND$2, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastPgInd" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator xgetLastPgInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().find_element_user(LASTPGIND$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LastPgInd" element
     */
    public void setLastPgInd(boolean lastPgInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTPGIND$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTPGIND$2);
            }
            target.setBooleanValue(lastPgInd);
        }
    }
    
    /**
     * Sets (as xml) the "LastPgInd" element
     */
    public void xsetLastPgInd(x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator lastPgInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().find_element_user(LASTPGIND$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().add_element_user(LASTPGIND$2);
            }
            target.set(lastPgInd);
        }
    }
}
