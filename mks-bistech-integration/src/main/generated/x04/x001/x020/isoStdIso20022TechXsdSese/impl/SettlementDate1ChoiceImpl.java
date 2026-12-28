/*
 * XML Type:  SettlementDate1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SettlementDate1Choice(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public class SettlementDate1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice
{
    private static final long serialVersionUID = 1L;
    
    public SettlementDate1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "Dt");
    private static final javax.xml.namespace.QName DTCD$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "DtCd");
    
    
    /**
     * Gets the "Dt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Dt" element
     */
    public boolean isSetDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DT$0) != 0;
        }
    }
    
    /**
     * Sets the "Dt" element
     */
    public void setDt(x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice dt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
            }
            target.set(dt);
        }
    }
    
    /**
     * Appends and returns a new empty "Dt" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Dt" element
     */
    public void unsetDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DT$0, 0);
        }
    }
    
    /**
     * Gets the "DtCd" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice getDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice)get_store().find_element_user(DTCD$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DtCd" element
     */
    public boolean isSetDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTCD$2) != 0;
        }
    }
    
    /**
     * Sets the "DtCd" element
     */
    public void setDtCd(x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice dtCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice)get_store().find_element_user(DTCD$2, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice)get_store().add_element_user(DTCD$2);
            }
            target.set(dtCd);
        }
    }
    
    /**
     * Appends and returns a new empty "DtCd" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice addNewDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDateCode1Choice)get_store().add_element_user(DTCD$2);
            return target;
        }
    }
    
    /**
     * Unsets the "DtCd" element
     */
    public void unsetDtCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTCD$2, 0);
        }
    }
}
