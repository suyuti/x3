/*
 * XML Type:  PostalAddress6
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML PostalAddress6(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class PostalAddress6Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6
{
    private static final long serialVersionUID = 1L;
    
    public PostalAddress6Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADRTP$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "AdrTp");
    private static final javax.xml.namespace.QName DEPT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Dept");
    private static final javax.xml.namespace.QName SUBDEPT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "SubDept");
    private static final javax.xml.namespace.QName STRTNM$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "StrtNm");
    private static final javax.xml.namespace.QName BLDGNB$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "BldgNb");
    private static final javax.xml.namespace.QName PSTCD$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "PstCd");
    private static final javax.xml.namespace.QName TWNNM$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "TwnNm");
    private static final javax.xml.namespace.QName CTRYSUBDVSN$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "CtrySubDvsn");
    private static final javax.xml.namespace.QName CTRY$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Ctry");
    private static final javax.xml.namespace.QName ADRLINE$18 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "AdrLine");
    
    
    /**
     * Gets the "AdrTp" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code.Enum getAdrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADRTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return (x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AdrTp" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code xgetAdrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code)get_store().find_element_user(ADRTP$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AdrTp" element
     */
    public boolean isSetAdrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADRTP$0) != 0;
        }
    }
    
    /**
     * Sets the "AdrTp" element
     */
    public void setAdrTp(x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code.Enum adrTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADRTP$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADRTP$0);
            }
            target.setEnumValue(adrTp);
        }
    }
    
    /**
     * Sets (as xml) the "AdrTp" element
     */
    public void xsetAdrTp(x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code adrTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code)get_store().find_element_user(ADRTP$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.AddressType2Code)get_store().add_element_user(ADRTP$0);
            }
            target.set(adrTp);
        }
    }
    
    /**
     * Unsets the "AdrTp" element
     */
    public void unsetAdrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADRTP$0, 0);
        }
    }
    
    /**
     * Gets the "Dept" element
     */
    public java.lang.String getDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEPT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Dept" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text xgetDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().find_element_user(DEPT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Dept" element
     */
    public boolean isSetDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEPT$2) != 0;
        }
    }
    
    /**
     * Sets the "Dept" element
     */
    public void setDept(java.lang.String dept)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEPT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEPT$2);
            }
            target.setStringValue(dept);
        }
    }
    
    /**
     * Sets (as xml) the "Dept" element
     */
    public void xsetDept(x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text dept)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().find_element_user(DEPT$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().add_element_user(DEPT$2);
            }
            target.set(dept);
        }
    }
    
    /**
     * Unsets the "Dept" element
     */
    public void unsetDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEPT$2, 0);
        }
    }
    
    /**
     * Gets the "SubDept" element
     */
    public java.lang.String getSubDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBDEPT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubDept" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text xgetSubDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().find_element_user(SUBDEPT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubDept" element
     */
    public boolean isSetSubDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBDEPT$4) != 0;
        }
    }
    
    /**
     * Sets the "SubDept" element
     */
    public void setSubDept(java.lang.String subDept)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBDEPT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBDEPT$4);
            }
            target.setStringValue(subDept);
        }
    }
    
    /**
     * Sets (as xml) the "SubDept" element
     */
    public void xsetSubDept(x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text subDept)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().find_element_user(SUBDEPT$4, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().add_element_user(SUBDEPT$4);
            }
            target.set(subDept);
        }
    }
    
    /**
     * Unsets the "SubDept" element
     */
    public void unsetSubDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBDEPT$4, 0);
        }
    }
    
    /**
     * Gets the "StrtNm" element
     */
    public java.lang.String getStrtNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STRTNM$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StrtNm" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text xgetStrtNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().find_element_user(STRTNM$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "StrtNm" element
     */
    public boolean isSetStrtNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STRTNM$6) != 0;
        }
    }
    
    /**
     * Sets the "StrtNm" element
     */
    public void setStrtNm(java.lang.String strtNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STRTNM$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STRTNM$6);
            }
            target.setStringValue(strtNm);
        }
    }
    
    /**
     * Sets (as xml) the "StrtNm" element
     */
    public void xsetStrtNm(x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text strtNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().find_element_user(STRTNM$6, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().add_element_user(STRTNM$6);
            }
            target.set(strtNm);
        }
    }
    
    /**
     * Unsets the "StrtNm" element
     */
    public void unsetStrtNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STRTNM$6, 0);
        }
    }
    
    /**
     * Gets the "BldgNb" element
     */
    public java.lang.String getBldgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLDGNB$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BldgNb" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text xgetBldgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text)get_store().find_element_user(BLDGNB$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "BldgNb" element
     */
    public boolean isSetBldgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BLDGNB$8) != 0;
        }
    }
    
    /**
     * Sets the "BldgNb" element
     */
    public void setBldgNb(java.lang.String bldgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLDGNB$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLDGNB$8);
            }
            target.setStringValue(bldgNb);
        }
    }
    
    /**
     * Sets (as xml) the "BldgNb" element
     */
    public void xsetBldgNb(x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text bldgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text)get_store().find_element_user(BLDGNB$8, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text)get_store().add_element_user(BLDGNB$8);
            }
            target.set(bldgNb);
        }
    }
    
    /**
     * Unsets the "BldgNb" element
     */
    public void unsetBldgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BLDGNB$8, 0);
        }
    }
    
    /**
     * Gets the "PstCd" element
     */
    public java.lang.String getPstCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PSTCD$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PstCd" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text xgetPstCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text)get_store().find_element_user(PSTCD$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "PstCd" element
     */
    public boolean isSetPstCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PSTCD$10) != 0;
        }
    }
    
    /**
     * Sets the "PstCd" element
     */
    public void setPstCd(java.lang.String pstCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PSTCD$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PSTCD$10);
            }
            target.setStringValue(pstCd);
        }
    }
    
    /**
     * Sets (as xml) the "PstCd" element
     */
    public void xsetPstCd(x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text pstCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text)get_store().find_element_user(PSTCD$10, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max16Text)get_store().add_element_user(PSTCD$10);
            }
            target.set(pstCd);
        }
    }
    
    /**
     * Unsets the "PstCd" element
     */
    public void unsetPstCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PSTCD$10, 0);
        }
    }
    
    /**
     * Gets the "TwnNm" element
     */
    public java.lang.String getTwnNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TWNNM$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TwnNm" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetTwnNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(TWNNM$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "TwnNm" element
     */
    public boolean isSetTwnNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TWNNM$12) != 0;
        }
    }
    
    /**
     * Sets the "TwnNm" element
     */
    public void setTwnNm(java.lang.String twnNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TWNNM$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TWNNM$12);
            }
            target.setStringValue(twnNm);
        }
    }
    
    /**
     * Sets (as xml) the "TwnNm" element
     */
    public void xsetTwnNm(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text twnNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(TWNNM$12, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(TWNNM$12);
            }
            target.set(twnNm);
        }
    }
    
    /**
     * Unsets the "TwnNm" element
     */
    public void unsetTwnNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TWNNM$12, 0);
        }
    }
    
    /**
     * Gets the "CtrySubDvsn" element
     */
    public java.lang.String getCtrySubDvsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYSUBDVSN$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CtrySubDvsn" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetCtrySubDvsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(CTRYSUBDVSN$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CtrySubDvsn" element
     */
    public boolean isSetCtrySubDvsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CTRYSUBDVSN$14) != 0;
        }
    }
    
    /**
     * Sets the "CtrySubDvsn" element
     */
    public void setCtrySubDvsn(java.lang.String ctrySubDvsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYSUBDVSN$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRYSUBDVSN$14);
            }
            target.setStringValue(ctrySubDvsn);
        }
    }
    
    /**
     * Sets (as xml) the "CtrySubDvsn" element
     */
    public void xsetCtrySubDvsn(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text ctrySubDvsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().find_element_user(CTRYSUBDVSN$14, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text)get_store().add_element_user(CTRYSUBDVSN$14);
            }
            target.set(ctrySubDvsn);
        }
    }
    
    /**
     * Unsets the "CtrySubDvsn" element
     */
    public void unsetCtrySubDvsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CTRYSUBDVSN$14, 0);
        }
    }
    
    /**
     * Gets the "Ctry" element
     */
    public java.lang.String getCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ctry" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode)get_store().find_element_user(CTRY$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "Ctry" element
     */
    public boolean isSetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CTRY$16) != 0;
        }
    }
    
    /**
     * Sets the "Ctry" element
     */
    public void setCtry(java.lang.String ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRY$16);
            }
            target.setStringValue(ctry);
        }
    }
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    public void xsetCtry(x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode)get_store().find_element_user(CTRY$16, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode)get_store().add_element_user(CTRY$16);
            }
            target.set(ctry);
        }
    }
    
    /**
     * Unsets the "Ctry" element
     */
    public void unsetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CTRY$16, 0);
        }
    }
    
    /**
     * Gets array of all "AdrLine" elements
     */
    public java.lang.String[] getAdrLineArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADRLINE$18, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "AdrLine" element
     */
    public java.lang.String getAdrLineArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADRLINE$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "AdrLine" elements
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text[] xgetAdrLineArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADRLINE$18, targetList);
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text[] result = new x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AdrLine" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text xgetAdrLineArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().find_element_user(ADRLINE$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)target;
        }
    }
    
    /**
     * Returns number of "AdrLine" element
     */
    public int sizeOfAdrLineArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADRLINE$18);
        }
    }
    
    /**
     * Sets array of all "AdrLine" element
     */
    public void setAdrLineArray(java.lang.String[] adrLineArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(adrLineArray, ADRLINE$18);
        }
    }
    
    /**
     * Sets ith "AdrLine" element
     */
    public void setAdrLineArray(int i, java.lang.String adrLine)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADRLINE$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(adrLine);
        }
    }
    
    /**
     * Sets (as xml) array of all "AdrLine" element
     */
    public void xsetAdrLineArray(x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text[]adrLineArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(adrLineArray, ADRLINE$18);
        }
    }
    
    /**
     * Sets (as xml) ith "AdrLine" element
     */
    public void xsetAdrLineArray(int i, x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text adrLine)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().find_element_user(ADRLINE$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(adrLine);
        }
    }
    
    /**
     * Inserts the value as the ith "AdrLine" element
     */
    public void insertAdrLine(int i, java.lang.String adrLine)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ADRLINE$18, i);
            target.setStringValue(adrLine);
        }
    }
    
    /**
     * Appends the value as the last "AdrLine" element
     */
    public void addAdrLine(java.lang.String adrLine)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADRLINE$18);
            target.setStringValue(adrLine);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AdrLine" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text insertNewAdrLine(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().insert_element_user(ADRLINE$18, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AdrLine" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text addNewAdrLine()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.Max70Text)get_store().add_element_user(ADRLINE$18);
            return target;
        }
    }
    
    /**
     * Removes the ith "AdrLine" element
     */
    public void removeAdrLine(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADRLINE$18, i);
        }
    }
}
