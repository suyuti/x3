/*
 * XML Type:  QuantityBreakdown23
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML QuantityBreakdown23(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class QuantityBreakdown23Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23
{
    private static final long serialVersionUID = 1L;
    
    public QuantityBreakdown23Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOTNB$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "LotNb");
    private static final javax.xml.namespace.QName LOTQTY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "LotQty");
    private static final javax.xml.namespace.QName LOTDTTM$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "LotDtTm");
    private static final javax.xml.namespace.QName LOTPRIC$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "LotPric");
    private static final javax.xml.namespace.QName TPOFPRIC$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "TpOfPric");
    
    
    /**
     * Gets the "LotNb" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37 getLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37)get_store().find_element_user(LOTNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LotNb" element
     */
    public boolean isSetLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOTNB$0) != 0;
        }
    }
    
    /**
     * Sets the "LotNb" element
     */
    public void setLotNb(x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37 lotNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37)get_store().find_element_user(LOTNB$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37)get_store().add_element_user(LOTNB$0);
            }
            target.set(lotNb);
        }
    }
    
    /**
     * Appends and returns a new empty "LotNb" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37 addNewLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification37)get_store().add_element_user(LOTNB$0);
            return target;
        }
    }
    
    /**
     * Unsets the "LotNb" element
     */
    public void unsetLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOTNB$0, 0);
        }
    }
    
    /**
     * Gets the "LotQty" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4 getLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4)get_store().find_element_user(LOTQTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LotQty" element
     */
    public boolean isSetLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOTQTY$2) != 0;
        }
    }
    
    /**
     * Sets the "LotQty" element
     */
    public void setLotQty(x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4 lotQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4)get_store().find_element_user(LOTQTY$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4)get_store().add_element_user(LOTQTY$2);
            }
            target.set(lotQty);
        }
    }
    
    /**
     * Appends and returns a new empty "LotQty" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4 addNewLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Balance4)get_store().add_element_user(LOTQTY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LotQty" element
     */
    public void unsetLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOTQTY$2, 0);
        }
    }
    
    /**
     * Gets the "LotDtTm" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice getLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LotDtTm" element
     */
    public boolean isSetLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOTDTTM$4) != 0;
        }
    }
    
    /**
     * Sets the "LotDtTm" element
     */
    public void setLotDtTm(x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice lotDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$4, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$4);
            }
            target.set(lotDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "LotDtTm" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice addNewLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$4);
            return target;
        }
    }
    
    /**
     * Unsets the "LotDtTm" element
     */
    public void unsetLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOTDTTM$4, 0);
        }
    }
    
    /**
     * Gets the "LotPric" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Price2 getLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Price2 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Price2)get_store().find_element_user(LOTPRIC$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LotPric" element
     */
    public boolean isSetLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOTPRIC$6) != 0;
        }
    }
    
    /**
     * Sets the "LotPric" element
     */
    public void setLotPric(x08.x001.x002.isoStdIso20022TechXsdSemt.Price2 lotPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Price2 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Price2)get_store().find_element_user(LOTPRIC$6, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Price2)get_store().add_element_user(LOTPRIC$6);
            }
            target.set(lotPric);
        }
    }
    
    /**
     * Appends and returns a new empty "LotPric" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Price2 addNewLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Price2 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Price2)get_store().add_element_user(LOTPRIC$6);
            return target;
        }
    }
    
    /**
     * Unsets the "LotPric" element
     */
    public void unsetLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOTPRIC$6, 0);
        }
    }
    
    /**
     * Gets the "TpOfPric" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice getTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TpOfPric" element
     */
    public boolean isSetTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TPOFPRIC$8) != 0;
        }
    }
    
    /**
     * Sets the "TpOfPric" element
     */
    public void setTpOfPric(x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice tpOfPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$8, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$8);
            }
            target.set(tpOfPric);
        }
    }
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice addNewTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$8);
            return target;
        }
    }
    
    /**
     * Unsets the "TpOfPric" element
     */
    public void unsetTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TPOFPRIC$8, 0);
        }
    }
}
