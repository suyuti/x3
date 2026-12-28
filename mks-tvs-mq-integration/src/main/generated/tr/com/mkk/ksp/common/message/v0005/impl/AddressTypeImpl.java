/*
 * XML Type:  AddressType
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.AddressType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML AddressType(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class AddressTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.AddressType
{
    private static final long serialVersionUID = 1L;
    
    public AddressTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDRESTYPE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "AddresType");
    private static final javax.xml.namespace.QName TELEPHONENUMBER$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "TelephoneNumber");
    private static final javax.xml.namespace.QName CELLTELEPHONENUMBER$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "CellTelephoneNumber");
    private static final javax.xml.namespace.QName FAXNUMBER$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "FaxNumber");
    private static final javax.xml.namespace.QName EMAIL1$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Email1");
    private static final javax.xml.namespace.QName EMAIL2$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Email2");
    private static final javax.xml.namespace.QName EMAIL3$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Email3");
    private static final javax.xml.namespace.QName POSTALCODE$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PostalCode");
    private static final javax.xml.namespace.QName STATE$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "State");
    private static final javax.xml.namespace.QName DISTRICT$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "District");
    private static final javax.xml.namespace.QName WARD$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Ward");
    private static final javax.xml.namespace.QName TOWNSHIP$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Township");
    private static final javax.xml.namespace.QName ADDRESSPARTONE$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "AddressPartOne");
    private static final javax.xml.namespace.QName ADDRESSPARTSECOND$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "AddressPartSecond");
    private static final javax.xml.namespace.QName ADDRESSPARTTHIRD$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "AddressPartThird");
    private static final javax.xml.namespace.QName FOREIGNCITY$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "ForeignCity");
    private static final javax.xml.namespace.QName CITY$32 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "City");
    private static final javax.xml.namespace.QName COUNTRYCODE$34 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "CountryCode");
    
    
    /**
     * Gets the "AddresType" element
     */
    public java.lang.String getAddresType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddresType" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AddressType.AddresType xgetAddresType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.AddresType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.AddresType)get_store().find_element_user(ADDRESTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AddresType" element
     */
    public void setAddresType(java.lang.String addresType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESTYPE$0);
            }
            target.setStringValue(addresType);
        }
    }
    
    /**
     * Sets (as xml) the "AddresType" element
     */
    public void xsetAddresType(tr.com.mkk.ksp.common.message.v0005.AddressType.AddresType addresType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.AddresType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.AddresType)get_store().find_element_user(ADDRESTYPE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AddressType.AddresType)get_store().add_element_user(ADDRESTYPE$0);
            }
            target.set(addresType);
        }
    }
    
    /**
     * Gets the "TelephoneNumber" element
     */
    public java.lang.String getTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TELEPHONENUMBER$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TelephoneNumber" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AddressType.TelephoneNumber xgetTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.TelephoneNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.TelephoneNumber)get_store().find_element_user(TELEPHONENUMBER$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TelephoneNumber" element
     */
    public boolean isSetTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TELEPHONENUMBER$2) != 0;
        }
    }
    
    /**
     * Sets the "TelephoneNumber" element
     */
    public void setTelephoneNumber(java.lang.String telephoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TELEPHONENUMBER$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TELEPHONENUMBER$2);
            }
            target.setStringValue(telephoneNumber);
        }
    }
    
    /**
     * Sets (as xml) the "TelephoneNumber" element
     */
    public void xsetTelephoneNumber(tr.com.mkk.ksp.common.message.v0005.AddressType.TelephoneNumber telephoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.TelephoneNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.TelephoneNumber)get_store().find_element_user(TELEPHONENUMBER$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AddressType.TelephoneNumber)get_store().add_element_user(TELEPHONENUMBER$2);
            }
            target.set(telephoneNumber);
        }
    }
    
    /**
     * Unsets the "TelephoneNumber" element
     */
    public void unsetTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TELEPHONENUMBER$2, 0);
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
    public tr.com.mkk.ksp.common.message.v0005.AddressType.CellTelephoneNumber xgetCellTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.CellTelephoneNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.CellTelephoneNumber)get_store().find_element_user(CELLTELEPHONENUMBER$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CellTelephoneNumber" element
     */
    public boolean isSetCellTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CELLTELEPHONENUMBER$4) != 0;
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
    public void xsetCellTelephoneNumber(tr.com.mkk.ksp.common.message.v0005.AddressType.CellTelephoneNumber cellTelephoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.CellTelephoneNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.CellTelephoneNumber)get_store().find_element_user(CELLTELEPHONENUMBER$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AddressType.CellTelephoneNumber)get_store().add_element_user(CELLTELEPHONENUMBER$4);
            }
            target.set(cellTelephoneNumber);
        }
    }
    
    /**
     * Unsets the "CellTelephoneNumber" element
     */
    public void unsetCellTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CELLTELEPHONENUMBER$4, 0);
        }
    }
    
    /**
     * Gets the "FaxNumber" element
     */
    public java.lang.String getFaxNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAXNUMBER$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FaxNumber" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AddressType.FaxNumber xgetFaxNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.FaxNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.FaxNumber)get_store().find_element_user(FAXNUMBER$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "FaxNumber" element
     */
    public boolean isSetFaxNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FAXNUMBER$6) != 0;
        }
    }
    
    /**
     * Sets the "FaxNumber" element
     */
    public void setFaxNumber(java.lang.String faxNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAXNUMBER$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FAXNUMBER$6);
            }
            target.setStringValue(faxNumber);
        }
    }
    
    /**
     * Sets (as xml) the "FaxNumber" element
     */
    public void xsetFaxNumber(tr.com.mkk.ksp.common.message.v0005.AddressType.FaxNumber faxNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.FaxNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.FaxNumber)get_store().find_element_user(FAXNUMBER$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AddressType.FaxNumber)get_store().add_element_user(FAXNUMBER$6);
            }
            target.set(faxNumber);
        }
    }
    
    /**
     * Unsets the "FaxNumber" element
     */
    public void unsetFaxNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FAXNUMBER$6, 0);
        }
    }
    
    /**
     * Gets the "Email1" element
     */
    public java.lang.String getEmail1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL1$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Email1" element
     */
    public tr.com.mkk.ksp.common.message.v0005.EMailType xgetEmail1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.EMailType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().find_element_user(EMAIL1$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Email1" element
     */
    public boolean isSetEmail1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMAIL1$8) != 0;
        }
    }
    
    /**
     * Sets the "Email1" element
     */
    public void setEmail1(java.lang.String email1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL1$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAIL1$8);
            }
            target.setStringValue(email1);
        }
    }
    
    /**
     * Sets (as xml) the "Email1" element
     */
    public void xsetEmail1(tr.com.mkk.ksp.common.message.v0005.EMailType email1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.EMailType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().find_element_user(EMAIL1$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().add_element_user(EMAIL1$8);
            }
            target.set(email1);
        }
    }
    
    /**
     * Unsets the "Email1" element
     */
    public void unsetEmail1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMAIL1$8, 0);
        }
    }
    
    /**
     * Gets the "Email2" element
     */
    public java.lang.String getEmail2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL2$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Email2" element
     */
    public tr.com.mkk.ksp.common.message.v0005.EMailType xgetEmail2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.EMailType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().find_element_user(EMAIL2$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "Email2" element
     */
    public boolean isSetEmail2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMAIL2$10) != 0;
        }
    }
    
    /**
     * Sets the "Email2" element
     */
    public void setEmail2(java.lang.String email2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL2$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAIL2$10);
            }
            target.setStringValue(email2);
        }
    }
    
    /**
     * Sets (as xml) the "Email2" element
     */
    public void xsetEmail2(tr.com.mkk.ksp.common.message.v0005.EMailType email2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.EMailType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().find_element_user(EMAIL2$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().add_element_user(EMAIL2$10);
            }
            target.set(email2);
        }
    }
    
    /**
     * Unsets the "Email2" element
     */
    public void unsetEmail2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMAIL2$10, 0);
        }
    }
    
    /**
     * Gets the "Email3" element
     */
    public java.lang.String getEmail3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL3$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Email3" element
     */
    public tr.com.mkk.ksp.common.message.v0005.EMailType xgetEmail3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.EMailType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().find_element_user(EMAIL3$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Email3" element
     */
    public boolean isSetEmail3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMAIL3$12) != 0;
        }
    }
    
    /**
     * Sets the "Email3" element
     */
    public void setEmail3(java.lang.String email3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL3$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAIL3$12);
            }
            target.setStringValue(email3);
        }
    }
    
    /**
     * Sets (as xml) the "Email3" element
     */
    public void xsetEmail3(tr.com.mkk.ksp.common.message.v0005.EMailType email3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.EMailType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().find_element_user(EMAIL3$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().add_element_user(EMAIL3$12);
            }
            target.set(email3);
        }
    }
    
    /**
     * Unsets the "Email3" element
     */
    public void unsetEmail3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMAIL3$12, 0);
        }
    }
    
    /**
     * Gets the "PostalCode" element
     */
    public java.lang.String getPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostalCode" element
     */
    public tr.com.mkk.ksp.common.message.v0005.PostalCodeType xgetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.PostalCodeType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.PostalCodeType)get_store().find_element_user(POSTALCODE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostalCode" element
     */
    public boolean isSetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTALCODE$14) != 0;
        }
    }
    
    /**
     * Sets the "PostalCode" element
     */
    public void setPostalCode(java.lang.String postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTALCODE$14);
            }
            target.setStringValue(postalCode);
        }
    }
    
    /**
     * Sets (as xml) the "PostalCode" element
     */
    public void xsetPostalCode(tr.com.mkk.ksp.common.message.v0005.PostalCodeType postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.PostalCodeType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.PostalCodeType)get_store().find_element_user(POSTALCODE$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.PostalCodeType)get_store().add_element_user(POSTALCODE$14);
            }
            target.set(postalCode);
        }
    }
    
    /**
     * Unsets the "PostalCode" element
     */
    public void unsetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTALCODE$14, 0);
        }
    }
    
    /**
     * Gets the "State" element
     */
    public java.lang.String getState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "State" element
     */
    public tr.com.mkk.ksp.common.message.v0005.WardType xgetState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.WardType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.WardType)get_store().find_element_user(STATE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "State" element
     */
    public boolean isSetState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATE$16) != 0;
        }
    }
    
    /**
     * Sets the "State" element
     */
    public void setState(java.lang.String state)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATE$16);
            }
            target.setStringValue(state);
        }
    }
    
    /**
     * Sets (as xml) the "State" element
     */
    public void xsetState(tr.com.mkk.ksp.common.message.v0005.WardType state)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.WardType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.WardType)get_store().find_element_user(STATE$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.WardType)get_store().add_element_user(STATE$16);
            }
            target.set(state);
        }
    }
    
    /**
     * Unsets the "State" element
     */
    public void unsetState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATE$16, 0);
        }
    }
    
    /**
     * Gets the "District" element
     */
    public java.lang.String getDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "District" element
     */
    public tr.com.mkk.ksp.common.message.v0005.DistrictType xgetDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.DistrictType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.DistrictType)get_store().find_element_user(DISTRICT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "District" element
     */
    public boolean isSetDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DISTRICT$18) != 0;
        }
    }
    
    /**
     * Sets the "District" element
     */
    public void setDistrict(java.lang.String district)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DISTRICT$18);
            }
            target.setStringValue(district);
        }
    }
    
    /**
     * Sets (as xml) the "District" element
     */
    public void xsetDistrict(tr.com.mkk.ksp.common.message.v0005.DistrictType district)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.DistrictType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.DistrictType)get_store().find_element_user(DISTRICT$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.DistrictType)get_store().add_element_user(DISTRICT$18);
            }
            target.set(district);
        }
    }
    
    /**
     * Unsets the "District" element
     */
    public void unsetDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DISTRICT$18, 0);
        }
    }
    
    /**
     * Gets the "Ward" element
     */
    public java.lang.String getWard()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WARD$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ward" element
     */
    public tr.com.mkk.ksp.common.message.v0005.WardType xgetWard()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.WardType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.WardType)get_store().find_element_user(WARD$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "Ward" element
     */
    public boolean isSetWard()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WARD$20) != 0;
        }
    }
    
    /**
     * Sets the "Ward" element
     */
    public void setWard(java.lang.String ward)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WARD$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WARD$20);
            }
            target.setStringValue(ward);
        }
    }
    
    /**
     * Sets (as xml) the "Ward" element
     */
    public void xsetWard(tr.com.mkk.ksp.common.message.v0005.WardType ward)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.WardType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.WardType)get_store().find_element_user(WARD$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.WardType)get_store().add_element_user(WARD$20);
            }
            target.set(ward);
        }
    }
    
    /**
     * Unsets the "Ward" element
     */
    public void unsetWard()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WARD$20, 0);
        }
    }
    
    /**
     * Gets the "Township" element
     */
    public java.lang.String getTownship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOWNSHIP$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Township" element
     */
    public tr.com.mkk.ksp.common.message.v0005.TownshipType xgetTownship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.TownshipType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.TownshipType)get_store().find_element_user(TOWNSHIP$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "Township" element
     */
    public boolean isSetTownship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOWNSHIP$22) != 0;
        }
    }
    
    /**
     * Sets the "Township" element
     */
    public void setTownship(java.lang.String township)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOWNSHIP$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOWNSHIP$22);
            }
            target.setStringValue(township);
        }
    }
    
    /**
     * Sets (as xml) the "Township" element
     */
    public void xsetTownship(tr.com.mkk.ksp.common.message.v0005.TownshipType township)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.TownshipType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.TownshipType)get_store().find_element_user(TOWNSHIP$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.TownshipType)get_store().add_element_user(TOWNSHIP$22);
            }
            target.set(township);
        }
    }
    
    /**
     * Unsets the "Township" element
     */
    public void unsetTownship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOWNSHIP$22, 0);
        }
    }
    
    /**
     * Gets the "AddressPartOne" element
     */
    public java.lang.String getAddressPartOne()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSPARTONE$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddressPartOne" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType xgetAddressPartOne()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType)get_store().find_element_user(ADDRESSPARTONE$24, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AddressPartOne" element
     */
    public void setAddressPartOne(java.lang.String addressPartOne)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSPARTONE$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESSPARTONE$24);
            }
            target.setStringValue(addressPartOne);
        }
    }
    
    /**
     * Sets (as xml) the "AddressPartOne" element
     */
    public void xsetAddressPartOne(tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType addressPartOne)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType)get_store().find_element_user(ADDRESSPARTONE$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType)get_store().add_element_user(ADDRESSPARTONE$24);
            }
            target.set(addressPartOne);
        }
    }
    
    /**
     * Gets the "AddressPartSecond" element
     */
    public java.lang.String getAddressPartSecond()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSPARTSECOND$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddressPartSecond" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType xgetAddressPartSecond()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType)get_store().find_element_user(ADDRESSPARTSECOND$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddressPartSecond" element
     */
    public boolean isSetAddressPartSecond()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESSPARTSECOND$26) != 0;
        }
    }
    
    /**
     * Sets the "AddressPartSecond" element
     */
    public void setAddressPartSecond(java.lang.String addressPartSecond)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSPARTSECOND$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESSPARTSECOND$26);
            }
            target.setStringValue(addressPartSecond);
        }
    }
    
    /**
     * Sets (as xml) the "AddressPartSecond" element
     */
    public void xsetAddressPartSecond(tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType addressPartSecond)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType)get_store().find_element_user(ADDRESSPARTSECOND$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType)get_store().add_element_user(ADDRESSPARTSECOND$26);
            }
            target.set(addressPartSecond);
        }
    }
    
    /**
     * Unsets the "AddressPartSecond" element
     */
    public void unsetAddressPartSecond()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESSPARTSECOND$26, 0);
        }
    }
    
    /**
     * Gets the "AddressPartThird" element
     */
    public java.lang.String getAddressPartThird()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSPARTTHIRD$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddressPartThird" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType xgetAddressPartThird()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType)get_store().find_element_user(ADDRESSPARTTHIRD$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddressPartThird" element
     */
    public boolean isSetAddressPartThird()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESSPARTTHIRD$28) != 0;
        }
    }
    
    /**
     * Sets the "AddressPartThird" element
     */
    public void setAddressPartThird(java.lang.String addressPartThird)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSPARTTHIRD$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESSPARTTHIRD$28);
            }
            target.setStringValue(addressPartThird);
        }
    }
    
    /**
     * Sets (as xml) the "AddressPartThird" element
     */
    public void xsetAddressPartThird(tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType addressPartThird)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType)get_store().find_element_user(ADDRESSPARTTHIRD$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AddressDescriptionType)get_store().add_element_user(ADDRESSPARTTHIRD$28);
            }
            target.set(addressPartThird);
        }
    }
    
    /**
     * Unsets the "AddressPartThird" element
     */
    public void unsetAddressPartThird()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESSPARTTHIRD$28, 0);
        }
    }
    
    /**
     * Gets the "ForeignCity" element
     */
    public java.lang.String getForeignCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FOREIGNCITY$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ForeignCity" element
     */
    public tr.com.mkk.ksp.common.message.v0005.CityType xgetForeignCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CityType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CityType)get_store().find_element_user(FOREIGNCITY$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "ForeignCity" element
     */
    public boolean isSetForeignCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FOREIGNCITY$30) != 0;
        }
    }
    
    /**
     * Sets the "ForeignCity" element
     */
    public void setForeignCity(java.lang.String foreignCity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FOREIGNCITY$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FOREIGNCITY$30);
            }
            target.setStringValue(foreignCity);
        }
    }
    
    /**
     * Sets (as xml) the "ForeignCity" element
     */
    public void xsetForeignCity(tr.com.mkk.ksp.common.message.v0005.CityType foreignCity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CityType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CityType)get_store().find_element_user(FOREIGNCITY$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.CityType)get_store().add_element_user(FOREIGNCITY$30);
            }
            target.set(foreignCity);
        }
    }
    
    /**
     * Unsets the "ForeignCity" element
     */
    public void unsetForeignCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FOREIGNCITY$30, 0);
        }
    }
    
    /**
     * Gets the "City" element
     */
    public java.lang.String getCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "City" element
     */
    public tr.com.mkk.ksp.common.message.v0005.CityType xgetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CityType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CityType)get_store().find_element_user(CITY$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "City" element
     */
    public boolean isSetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CITY$32) != 0;
        }
    }
    
    /**
     * Sets the "City" element
     */
    public void setCity(java.lang.String city)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITY$32);
            }
            target.setStringValue(city);
        }
    }
    
    /**
     * Sets (as xml) the "City" element
     */
    public void xsetCity(tr.com.mkk.ksp.common.message.v0005.CityType city)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CityType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CityType)get_store().find_element_user(CITY$32, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.CityType)get_store().add_element_user(CITY$32);
            }
            target.set(city);
        }
    }
    
    /**
     * Unsets the "City" element
     */
    public void unsetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CITY$32, 0);
        }
    }
    
    /**
     * Gets the "CountryCode" element
     */
    public java.lang.String getCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CountryCode" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AddressType.CountryCode xgetCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.CountryCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.CountryCode)get_store().find_element_user(COUNTRYCODE$34, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CountryCode" element
     */
    public void setCountryCode(java.lang.String countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYCODE$34);
            }
            target.setStringValue(countryCode);
        }
    }
    
    /**
     * Sets (as xml) the "CountryCode" element
     */
    public void xsetCountryCode(tr.com.mkk.ksp.common.message.v0005.AddressType.CountryCode countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AddressType.CountryCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AddressType.CountryCode)get_store().find_element_user(COUNTRYCODE$34, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AddressType.CountryCode)get_store().add_element_user(COUNTRYCODE$34);
            }
            target.set(countryCode);
        }
    }
    /**
     * An XML AddresType(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.AddressType$AddresType.
     */
    public static class AddresTypeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.AddressType.AddresType
    {
        private static final long serialVersionUID = 1L;
        
        public AddresTypeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected AddresTypeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML TelephoneNumber(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.AddressType$TelephoneNumber.
     */
    public static class TelephoneNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.AddressType.TelephoneNumber
    {
        private static final long serialVersionUID = 1L;
        
        public TelephoneNumberImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected TelephoneNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML CellTelephoneNumber(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.AddressType$CellTelephoneNumber.
     */
    public static class CellTelephoneNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.AddressType.CellTelephoneNumber
    {
        private static final long serialVersionUID = 1L;
        
        public CellTelephoneNumberImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CellTelephoneNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML FaxNumber(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.AddressType$FaxNumber.
     */
    public static class FaxNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.AddressType.FaxNumber
    {
        private static final long serialVersionUID = 1L;
        
        public FaxNumberImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected FaxNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML CountryCode(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.AddressType$CountryCode.
     */
    public static class CountryCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.AddressType.CountryCode
    {
        private static final long serialVersionUID = 1L;
        
        public CountryCodeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CountryCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
