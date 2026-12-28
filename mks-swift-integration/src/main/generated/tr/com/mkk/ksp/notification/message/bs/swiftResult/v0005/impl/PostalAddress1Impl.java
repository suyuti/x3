/*
 * XML Type:  PostalAddress1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML PostalAddress1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class PostalAddress1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1
{
    private static final long serialVersionUID = 1L;
    
    public PostalAddress1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADRTP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AdrTp");
    private static final javax.xml.namespace.QName ADRLINE$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AdrLine");
    private static final javax.xml.namespace.QName STRTNM$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "StrtNm");
    private static final javax.xml.namespace.QName BLDGNB$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "BldgNb");
    private static final javax.xml.namespace.QName PSTCD$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PstCd");
    private static final javax.xml.namespace.QName TWNNM$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TwnNm");
    private static final javax.xml.namespace.QName CTRYSUBDVSN$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CtrySubDvsn");
    private static final javax.xml.namespace.QName CTRY$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Ctry");
    
    
    /**
     * Gets the "AdrTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code.Enum getAdrTp()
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
            return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AdrTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code xgetAdrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code)get_store().find_element_user(ADRTP$0, 0);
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
    public void setAdrTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code.Enum adrTp)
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
    public void xsetAdrTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code adrTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code)get_store().find_element_user(ADRTP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code)get_store().add_element_user(ADRTP$0);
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
     * Gets array of all "AdrLine" elements
     */
    public java.lang.String[] getAdrLineArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADRLINE$2, targetList);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADRLINE$2, i);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text[] xgetAdrLineArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADRLINE$2, targetList);
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text[] result = new tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AdrLine" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text xgetAdrLineArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text)get_store().find_element_user(ADRLINE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text)target;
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
            return get_store().count_elements(ADRLINE$2);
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
            arraySetterHelper(adrLineArray, ADRLINE$2);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADRLINE$2, i);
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
    public void xsetAdrLineArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text[]adrLineArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(adrLineArray, ADRLINE$2);
        }
    }
    
    /**
     * Sets (as xml) ith "AdrLine" element
     */
    public void xsetAdrLineArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text adrLine)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text)get_store().find_element_user(ADRLINE$2, i);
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
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ADRLINE$2, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADRLINE$2);
            target.setStringValue(adrLine);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AdrLine" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text insertNewAdrLine(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text)get_store().insert_element_user(ADRLINE$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AdrLine" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text addNewAdrLine()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text)get_store().add_element_user(ADRLINE$2);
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
            get_store().remove_element(ADRLINE$2, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STRTNM$4, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text xgetStrtNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text)get_store().find_element_user(STRTNM$4, 0);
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
            return get_store().count_elements(STRTNM$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STRTNM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STRTNM$4);
            }
            target.setStringValue(strtNm);
        }
    }
    
    /**
     * Sets (as xml) the "StrtNm" element
     */
    public void xsetStrtNm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text strtNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text)get_store().find_element_user(STRTNM$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text)get_store().add_element_user(STRTNM$4);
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
            get_store().remove_element(STRTNM$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLDGNB$6, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text xgetBldgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text)get_store().find_element_user(BLDGNB$6, 0);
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
            return get_store().count_elements(BLDGNB$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLDGNB$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLDGNB$6);
            }
            target.setStringValue(bldgNb);
        }
    }
    
    /**
     * Sets (as xml) the "BldgNb" element
     */
    public void xsetBldgNb(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text bldgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text)get_store().find_element_user(BLDGNB$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text)get_store().add_element_user(BLDGNB$6);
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
            get_store().remove_element(BLDGNB$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PSTCD$8, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text xgetPstCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text)get_store().find_element_user(PSTCD$8, 0);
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
            return get_store().count_elements(PSTCD$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PSTCD$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PSTCD$8);
            }
            target.setStringValue(pstCd);
        }
    }
    
    /**
     * Sets (as xml) the "PstCd" element
     */
    public void xsetPstCd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text pstCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text)get_store().find_element_user(PSTCD$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text)get_store().add_element_user(PSTCD$8);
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
            get_store().remove_element(PSTCD$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TWNNM$10, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetTwnNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(TWNNM$10, 0);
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
            return get_store().count_elements(TWNNM$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TWNNM$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TWNNM$10);
            }
            target.setStringValue(twnNm);
        }
    }
    
    /**
     * Sets (as xml) the "TwnNm" element
     */
    public void xsetTwnNm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text twnNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(TWNNM$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(TWNNM$10);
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
            get_store().remove_element(TWNNM$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYSUBDVSN$12, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetCtrySubDvsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(CTRYSUBDVSN$12, 0);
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
            return get_store().count_elements(CTRYSUBDVSN$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYSUBDVSN$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRYSUBDVSN$12);
            }
            target.setStringValue(ctrySubDvsn);
        }
    }
    
    /**
     * Sets (as xml) the "CtrySubDvsn" element
     */
    public void xsetCtrySubDvsn(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text ctrySubDvsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(CTRYSUBDVSN$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(CTRYSUBDVSN$12);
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
            get_store().remove_element(CTRYSUBDVSN$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$14, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode)get_store().find_element_user(CTRY$14, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRY$14);
            }
            target.setStringValue(ctry);
        }
    }
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    public void xsetCtry(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode)get_store().find_element_user(CTRY$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode)get_store().add_element_user(CTRY$14);
            }
            target.set(ctry);
        }
    }
}
