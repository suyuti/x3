/*
 * XML Type:  CellTelephoneType
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.CellTelephoneType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML CellTelephoneType(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class CellTelephoneTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.CellTelephoneType
{
    private static final long serialVersionUID = 1L;
    
    public CellTelephoneTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CELLTELEPHONETYPE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "CellTelephoneType");
    private static final javax.xml.namespace.QName CONTACTCELLTELEPHONEORNOT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "ContactCellTelephoneOrNot");
    private static final javax.xml.namespace.QName CELLTELEPHONENUMBER$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "CellTelephoneNumber");
    
    
    /**
     * Gets the "CellTelephoneType" element
     */
    public java.lang.String getCellTelephoneType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CELLTELEPHONETYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CellTelephoneType" element
     */
    public tr.com.mkk.ksp.common.message.v0005.CellTelephoneType.CellTelephoneType2 xgetCellTelephoneType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CellTelephoneType.CellTelephoneType2 target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CellTelephoneType.CellTelephoneType2)get_store().find_element_user(CELLTELEPHONETYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CellTelephoneType" element
     */
    public void setCellTelephoneType(java.lang.String cellTelephoneType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CELLTELEPHONETYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CELLTELEPHONETYPE$0);
            }
            target.setStringValue(cellTelephoneType);
        }
    }
    
    /**
     * Sets (as xml) the "CellTelephoneType" element
     */
    public void xsetCellTelephoneType(tr.com.mkk.ksp.common.message.v0005.CellTelephoneType.CellTelephoneType2 cellTelephoneType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CellTelephoneType.CellTelephoneType2 target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CellTelephoneType.CellTelephoneType2)get_store().find_element_user(CELLTELEPHONETYPE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.CellTelephoneType.CellTelephoneType2)get_store().add_element_user(CELLTELEPHONETYPE$0);
            }
            target.set(cellTelephoneType);
        }
    }
    
    /**
     * Gets the "ContactCellTelephoneOrNot" element
     */
    public java.lang.String getContactCellTelephoneOrNot()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTCELLTELEPHONEORNOT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ContactCellTelephoneOrNot" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetContactCellTelephoneOrNot()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(CONTACTCELLTELEPHONEORNOT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ContactCellTelephoneOrNot" element
     */
    public void setContactCellTelephoneOrNot(java.lang.String contactCellTelephoneOrNot)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTCELLTELEPHONEORNOT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTACTCELLTELEPHONEORNOT$2);
            }
            target.setStringValue(contactCellTelephoneOrNot);
        }
    }
    
    /**
     * Sets (as xml) the "ContactCellTelephoneOrNot" element
     */
    public void xsetContactCellTelephoneOrNot(tr.com.mkk.ksp.common.message.v0005.YesNo contactCellTelephoneOrNot)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(CONTACTCELLTELEPHONEORNOT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(CONTACTCELLTELEPHONEORNOT$2);
            }
            target.set(contactCellTelephoneOrNot);
        }
    }
    
    /**
     * Gets the "CellTelephoneNumber" element
     */
    public java.lang.String getCellTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CELLTELEPHONENUMBER$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CellTelephoneNumber" element
     */
    public org.apache.xmlbeans.XmlString xgetCellTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CELLTELEPHONENUMBER$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CellTelephoneNumber" element
     */
    public void setCellTelephoneNumber(java.lang.String cellTelephoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CELLTELEPHONENUMBER$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CELLTELEPHONENUMBER$4);
            }
            target.setStringValue(cellTelephoneNumber);
        }
    }
    
    /**
     * Sets (as xml) the "CellTelephoneNumber" element
     */
    public void xsetCellTelephoneNumber(org.apache.xmlbeans.XmlString cellTelephoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CELLTELEPHONENUMBER$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CELLTELEPHONENUMBER$4);
            }
            target.set(cellTelephoneNumber);
        }
    }
    /**
     * An XML CellTelephoneType(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.CellTelephoneType$CellTelephoneType2.
     */
    public static class CellTelephoneTypeImpl2 extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.CellTelephoneType.CellTelephoneType2
    {
        private static final long serialVersionUID = 1L;
        
        public CellTelephoneTypeImpl2(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CellTelephoneTypeImpl2(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
