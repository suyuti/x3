/*
 * XML Type:  QuantityBreakdown16
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML QuantityBreakdown16(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class QuantityBreakdown16Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16
{
    private static final long serialVersionUID = 1L;
    
    public QuantityBreakdown16Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOTNB$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "LotNb");
    private static final javax.xml.namespace.QName LOTQTY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "LotQty");
    private static final javax.xml.namespace.QName SCTIESSUBBALTP$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SctiesSubBalTp");
    private static final javax.xml.namespace.QName LOTDTTM$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "LotDtTm");
    private static final javax.xml.namespace.QName LOTPRIC$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "LotPric");
    private static final javax.xml.namespace.QName TPOFPRIC$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "TpOfPric");
    
    
    /**
     * Gets the "LotNb" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37 getLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37)get_store().find_element_user(LOTNB$0, 0);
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
    public void setLotNb(x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37 lotNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37)get_store().find_element_user(LOTNB$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37)get_store().add_element_user(LOTNB$0);
            }
            target.set(lotNb);
        }
    }
    
    /**
     * Appends and returns a new empty "LotNb" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37 addNewLotNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37)get_store().add_element_user(LOTNB$0);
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
    public x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(LOTQTY$2, 0);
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
    public void setLotQty(x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice lotQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(LOTQTY$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(LOTQTY$2);
            }
            target.set(lotQty);
        }
    }
    
    /**
     * Appends and returns a new empty "LotQty" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewLotQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(LOTQTY$2);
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
     * Gets the "SctiesSubBalTp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 getSctiesSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(SCTIESSUBBALTP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesSubBalTp" element
     */
    public boolean isSetSctiesSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESSUBBALTP$4) != 0;
        }
    }
    
    /**
     * Sets the "SctiesSubBalTp" element
     */
    public void setSctiesSubBalTp(x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 sctiesSubBalTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(SCTIESSUBBALTP$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(SCTIESSUBBALTP$4);
            }
            target.set(sctiesSubBalTp);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSubBalTp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 addNewSctiesSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(SCTIESSUBBALTP$4);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesSubBalTp" element
     */
    public void unsetSctiesSubBalTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESSUBBALTP$4, 0);
        }
    }
    
    /**
     * Gets the "LotDtTm" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$6, 0);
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
            return get_store().count_elements(LOTDTTM$6) != 0;
        }
    }
    
    /**
     * Sets the "LotDtTm" element
     */
    public void setLotDtTm(x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice lotDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(LOTDTTM$6, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$6);
            }
            target.set(lotDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "LotDtTm" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewLotDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(LOTDTTM$6);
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
            get_store().remove_element(LOTDTTM$6, 0);
        }
    }
    
    /**
     * Gets the "LotPric" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Price2 getLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Price2 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Price2)get_store().find_element_user(LOTPRIC$8, 0);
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
            return get_store().count_elements(LOTPRIC$8) != 0;
        }
    }
    
    /**
     * Sets the "LotPric" element
     */
    public void setLotPric(x05.x001.x025.isoStdIso20022TechXsdSese.Price2 lotPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Price2 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Price2)get_store().find_element_user(LOTPRIC$8, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Price2)get_store().add_element_user(LOTPRIC$8);
            }
            target.set(lotPric);
        }
    }
    
    /**
     * Appends and returns a new empty "LotPric" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Price2 addNewLotPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Price2 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Price2)get_store().add_element_user(LOTPRIC$8);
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
            get_store().remove_element(LOTPRIC$8, 0);
        }
    }
    
    /**
     * Gets the "TpOfPric" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice getTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$10, 0);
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
            return get_store().count_elements(TPOFPRIC$10) != 0;
        }
    }
    
    /**
     * Sets the "TpOfPric" element
     */
    public void setTpOfPric(x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice tpOfPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice)get_store().find_element_user(TPOFPRIC$10, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$10);
            }
            target.set(tpOfPric);
        }
    }
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice addNewTpOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice)get_store().add_element_user(TPOFPRIC$10);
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
            get_store().remove_element(TPOFPRIC$10, 0);
        }
    }
}
