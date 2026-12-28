/*
 * XML Type:  SecurityShareType
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.SecurityShareType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML SecurityShareType(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class SecurityShareTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.SecurityShareType
{
    private static final long serialVersionUID = 1L;
    
    public SecurityShareTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ISIN$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "ISIN");
    private static final javax.xml.namespace.QName SECADDDEFCODE$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "SecAddDefCode");
    private static final javax.xml.namespace.QName FIRSTSERIALNO$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "FirstSerialNo");
    private static final javax.xml.namespace.QName LASTSERIALNUMBER$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "LastSerialNumber");
    private static final javax.xml.namespace.QName FORMATION$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Formation");
    private static final javax.xml.namespace.QName FORMATIONGROUP$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "FormationGroup");
    private static final javax.xml.namespace.QName SHARE$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Share");
    private static final javax.xml.namespace.QName NOMINALUNIT$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "NominalUnit");
    private static final javax.xml.namespace.QName ISBEARER$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "IsBearer");
    private static final javax.xml.namespace.QName DIVIDENDCOUPONNUMBER$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "DividendCouponNumber");
    private static final javax.xml.namespace.QName PREFERENCECOUPONNUMBER$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PreferenceCouponNumber");
    private static final javax.xml.namespace.QName CIRCULATIONSTATUE$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "CirculationStatue");
    private static final javax.xml.namespace.QName DESTRUCTIONSTATUE$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "DestructionStatue");
    private static final javax.xml.namespace.QName REGISTRATIONSTATUE$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "RegistrationStatue");
    private static final javax.xml.namespace.QName RECORDTOSPKSTATUE$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "RecordToSpkStatue");
    private static final javax.xml.namespace.QName OPPOSESTATUE$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "OpposeStatue");
    
    
    /**
     * Gets the "ISIN" element
     */
    public java.lang.String getISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ISIN" element
     */
    public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ISIN" element
     */
    public void setISIN(java.lang.String isin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$0);
            }
            target.setStringValue(isin);
        }
    }
    
    /**
     * Sets (as xml) the "ISIN" element
     */
    public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$0);
            }
            target.set(isin);
        }
    }
    
    /**
     * Gets the "SecAddDefCode" element
     */
    public java.lang.String getSecAddDefCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEFCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SecAddDefCode" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDefCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEFCODE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SecAddDefCode" element
     */
    public void setSecAddDefCode(java.lang.String secAddDefCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEFCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEFCODE$2);
            }
            target.setStringValue(secAddDefCode);
        }
    }
    
    /**
     * Sets (as xml) the "SecAddDefCode" element
     */
    public void xsetSecAddDefCode(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDefCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEFCODE$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEFCODE$2);
            }
            target.set(secAddDefCode);
        }
    }
    
    /**
     * Gets the "FirstSerialNo" element
     */
    public java.math.BigDecimal getFirstSerialNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTSERIALNO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "FirstSerialNo" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo xgetFirstSerialNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo)get_store().find_element_user(FIRSTSERIALNO$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FirstSerialNo" element
     */
    public void setFirstSerialNo(java.math.BigDecimal firstSerialNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTSERIALNO$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIRSTSERIALNO$4);
            }
            target.setBigDecimalValue(firstSerialNo);
        }
    }
    
    /**
     * Sets (as xml) the "FirstSerialNo" element
     */
    public void xsetFirstSerialNo(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo firstSerialNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo)get_store().find_element_user(FIRSTSERIALNO$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo)get_store().add_element_user(FIRSTSERIALNO$4);
            }
            target.set(firstSerialNo);
        }
    }
    
    /**
     * Gets the "LastSerialNumber" element
     */
    public java.math.BigDecimal getLastSerialNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTSERIALNUMBER$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastSerialNumber" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber xgetLastSerialNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber)get_store().find_element_user(LASTSERIALNUMBER$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LastSerialNumber" element
     */
    public void setLastSerialNumber(java.math.BigDecimal lastSerialNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTSERIALNUMBER$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTSERIALNUMBER$6);
            }
            target.setBigDecimalValue(lastSerialNumber);
        }
    }
    
    /**
     * Sets (as xml) the "LastSerialNumber" element
     */
    public void xsetLastSerialNumber(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber lastSerialNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber)get_store().find_element_user(LASTSERIALNUMBER$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber)get_store().add_element_user(LASTSERIALNUMBER$6);
            }
            target.set(lastSerialNumber);
        }
    }
    
    /**
     * Gets the "Formation" element
     */
    public java.lang.String getFormation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMATION$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Formation" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation xgetFormation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation)get_store().find_element_user(FORMATION$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Formation" element
     */
    public void setFormation(java.lang.String formation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMATION$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMATION$8);
            }
            target.setStringValue(formation);
        }
    }
    
    /**
     * Sets (as xml) the "Formation" element
     */
    public void xsetFormation(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation formation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation)get_store().find_element_user(FORMATION$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation)get_store().add_element_user(FORMATION$8);
            }
            target.set(formation);
        }
    }
    
    /**
     * Gets the "FormationGroup" element
     */
    public java.lang.String getFormationGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMATIONGROUP$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FormationGroup" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup xgetFormationGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup)get_store().find_element_user(FORMATIONGROUP$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FormationGroup" element
     */
    public void setFormationGroup(java.lang.String formationGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMATIONGROUP$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMATIONGROUP$10);
            }
            target.setStringValue(formationGroup);
        }
    }
    
    /**
     * Sets (as xml) the "FormationGroup" element
     */
    public void xsetFormationGroup(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup formationGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup)get_store().find_element_user(FORMATIONGROUP$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup)get_store().add_element_user(FORMATIONGROUP$10);
            }
            target.set(formationGroup);
        }
    }
    
    /**
     * Gets the "Share" element
     */
    public java.lang.String getShare()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHARE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Share" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share xgetShare()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share)get_store().find_element_user(SHARE$12, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Share" element
     */
    public void setShare(java.lang.String share)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHARE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHARE$12);
            }
            target.setStringValue(share);
        }
    }
    
    /**
     * Sets (as xml) the "Share" element
     */
    public void xsetShare(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share share)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share)get_store().find_element_user(SHARE$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share)get_store().add_element_user(SHARE$12);
            }
            target.set(share);
        }
    }
    
    /**
     * Gets the "NominalUnit" element
     */
    public java.math.BigDecimal getNominalUnit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOMINALUNIT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "NominalUnit" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetNominalUnit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(NOMINALUNIT$14, 0);
            return target;
        }
    }
    
    /**
     * Sets the "NominalUnit" element
     */
    public void setNominalUnit(java.math.BigDecimal nominalUnit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOMINALUNIT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NOMINALUNIT$14);
            }
            target.setBigDecimalValue(nominalUnit);
        }
    }
    
    /**
     * Sets (as xml) the "NominalUnit" element
     */
    public void xsetNominalUnit(tr.com.mkk.ksp.common.message.v0005.AmountType nominalUnit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(NOMINALUNIT$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(NOMINALUNIT$14);
            }
            target.set(nominalUnit);
        }
    }
    
    /**
     * Gets the "IsBearer" element
     */
    public java.lang.String getIsBearer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISBEARER$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsBearer" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsBearer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISBEARER$16, 0);
            return target;
        }
    }
    
    /**
     * Sets the "IsBearer" element
     */
    public void setIsBearer(java.lang.String isBearer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISBEARER$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISBEARER$16);
            }
            target.setStringValue(isBearer);
        }
    }
    
    /**
     * Sets (as xml) the "IsBearer" element
     */
    public void xsetIsBearer(tr.com.mkk.ksp.common.message.v0005.YesNo isBearer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISBEARER$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISBEARER$16);
            }
            target.set(isBearer);
        }
    }
    
    /**
     * Gets the "DividendCouponNumber" element
     */
    public java.lang.String getDividendCouponNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIVIDENDCOUPONNUMBER$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DividendCouponNumber" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber xgetDividendCouponNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber)get_store().find_element_user(DIVIDENDCOUPONNUMBER$18, 0);
            return target;
        }
    }
    
    /**
     * Sets the "DividendCouponNumber" element
     */
    public void setDividendCouponNumber(java.lang.String dividendCouponNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIVIDENDCOUPONNUMBER$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DIVIDENDCOUPONNUMBER$18);
            }
            target.setStringValue(dividendCouponNumber);
        }
    }
    
    /**
     * Sets (as xml) the "DividendCouponNumber" element
     */
    public void xsetDividendCouponNumber(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber dividendCouponNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber)get_store().find_element_user(DIVIDENDCOUPONNUMBER$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber)get_store().add_element_user(DIVIDENDCOUPONNUMBER$18);
            }
            target.set(dividendCouponNumber);
        }
    }
    
    /**
     * Gets the "PreferenceCouponNumber" element
     */
    public java.lang.String getPreferenceCouponNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERENCECOUPONNUMBER$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PreferenceCouponNumber" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber xgetPreferenceCouponNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber)get_store().find_element_user(PREFERENCECOUPONNUMBER$20, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PreferenceCouponNumber" element
     */
    public void setPreferenceCouponNumber(java.lang.String preferenceCouponNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERENCECOUPONNUMBER$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PREFERENCECOUPONNUMBER$20);
            }
            target.setStringValue(preferenceCouponNumber);
        }
    }
    
    /**
     * Sets (as xml) the "PreferenceCouponNumber" element
     */
    public void xsetPreferenceCouponNumber(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber preferenceCouponNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber)get_store().find_element_user(PREFERENCECOUPONNUMBER$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber)get_store().add_element_user(PREFERENCECOUPONNUMBER$20);
            }
            target.set(preferenceCouponNumber);
        }
    }
    
    /**
     * Gets the "CirculationStatue" element
     */
    public java.lang.String getCirculationStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CIRCULATIONSTATUE$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CirculationStatue" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNoUnknown xgetCirculationStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNoUnknown target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().find_element_user(CIRCULATIONSTATUE$22, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CirculationStatue" element
     */
    public void setCirculationStatue(java.lang.String circulationStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CIRCULATIONSTATUE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CIRCULATIONSTATUE$22);
            }
            target.setStringValue(circulationStatue);
        }
    }
    
    /**
     * Sets (as xml) the "CirculationStatue" element
     */
    public void xsetCirculationStatue(tr.com.mkk.ksp.common.message.v0005.YesNoUnknown circulationStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNoUnknown target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().find_element_user(CIRCULATIONSTATUE$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().add_element_user(CIRCULATIONSTATUE$22);
            }
            target.set(circulationStatue);
        }
    }
    
    /**
     * Gets the "DestructionStatue" element
     */
    public java.lang.String getDestructionStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESTRUCTIONSTATUE$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DestructionStatue" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNoUnknown xgetDestructionStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNoUnknown target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().find_element_user(DESTRUCTIONSTATUE$24, 0);
            return target;
        }
    }
    
    /**
     * Sets the "DestructionStatue" element
     */
    public void setDestructionStatue(java.lang.String destructionStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESTRUCTIONSTATUE$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESTRUCTIONSTATUE$24);
            }
            target.setStringValue(destructionStatue);
        }
    }
    
    /**
     * Sets (as xml) the "DestructionStatue" element
     */
    public void xsetDestructionStatue(tr.com.mkk.ksp.common.message.v0005.YesNoUnknown destructionStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNoUnknown target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().find_element_user(DESTRUCTIONSTATUE$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().add_element_user(DESTRUCTIONSTATUE$24);
            }
            target.set(destructionStatue);
        }
    }
    
    /**
     * Gets the "RegistrationStatue" element
     */
    public java.lang.String getRegistrationStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRATIONSTATUE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RegistrationStatue" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNoUnknown xgetRegistrationStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNoUnknown target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().find_element_user(REGISTRATIONSTATUE$26, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RegistrationStatue" element
     */
    public void setRegistrationStatue(java.lang.String registrationStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRATIONSTATUE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRATIONSTATUE$26);
            }
            target.setStringValue(registrationStatue);
        }
    }
    
    /**
     * Sets (as xml) the "RegistrationStatue" element
     */
    public void xsetRegistrationStatue(tr.com.mkk.ksp.common.message.v0005.YesNoUnknown registrationStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNoUnknown target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().find_element_user(REGISTRATIONSTATUE$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().add_element_user(REGISTRATIONSTATUE$26);
            }
            target.set(registrationStatue);
        }
    }
    
    /**
     * Gets the "RecordToSpkStatue" element
     */
    public java.lang.String getRecordToSpkStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECORDTOSPKSTATUE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecordToSpkStatue" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNoUnknown xgetRecordToSpkStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNoUnknown target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().find_element_user(RECORDTOSPKSTATUE$28, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RecordToSpkStatue" element
     */
    public void setRecordToSpkStatue(java.lang.String recordToSpkStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECORDTOSPKSTATUE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECORDTOSPKSTATUE$28);
            }
            target.setStringValue(recordToSpkStatue);
        }
    }
    
    /**
     * Sets (as xml) the "RecordToSpkStatue" element
     */
    public void xsetRecordToSpkStatue(tr.com.mkk.ksp.common.message.v0005.YesNoUnknown recordToSpkStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNoUnknown target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().find_element_user(RECORDTOSPKSTATUE$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNoUnknown)get_store().add_element_user(RECORDTOSPKSTATUE$28);
            }
            target.set(recordToSpkStatue);
        }
    }
    
    /**
     * Gets the "OpposeStatue" element
     */
    public java.lang.String getOpposeStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPPOSESTATUE$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OpposeStatue" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SecurityOpposeStatue xgetOpposeStatue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityOpposeStatue target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityOpposeStatue)get_store().find_element_user(OPPOSESTATUE$30, 0);
            return target;
        }
    }
    
    /**
     * Sets the "OpposeStatue" element
     */
    public void setOpposeStatue(java.lang.String opposeStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPPOSESTATUE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPPOSESTATUE$30);
            }
            target.setStringValue(opposeStatue);
        }
    }
    
    /**
     * Sets (as xml) the "OpposeStatue" element
     */
    public void xsetOpposeStatue(tr.com.mkk.ksp.common.message.v0005.SecurityOpposeStatue opposeStatue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SecurityOpposeStatue target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SecurityOpposeStatue)get_store().find_element_user(OPPOSESTATUE$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SecurityOpposeStatue)get_store().add_element_user(OPPOSESTATUE$30);
            }
            target.set(opposeStatue);
        }
    }
    /**
     * An XML FirstSerialNo(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$FirstSerialNo.
     */
    public static class FirstSerialNoImpl extends org.apache.xmlbeans.impl.values.JavaDecimalHolderEx implements tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo
    {
        private static final long serialVersionUID = 1L;
        
        public FirstSerialNoImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected FirstSerialNoImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML LastSerialNumber(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$LastSerialNumber.
     */
    public static class LastSerialNumberImpl extends org.apache.xmlbeans.impl.values.JavaDecimalHolderEx implements tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber
    {
        private static final long serialVersionUID = 1L;
        
        public LastSerialNumberImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected LastSerialNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML Formation(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$Formation.
     */
    public static class FormationImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation
    {
        private static final long serialVersionUID = 1L;
        
        public FormationImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected FormationImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML FormationGroup(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$FormationGroup.
     */
    public static class FormationGroupImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup
    {
        private static final long serialVersionUID = 1L;
        
        public FormationGroupImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected FormationGroupImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML Share(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$Share.
     */
    public static class ShareImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share
    {
        private static final long serialVersionUID = 1L;
        
        public ShareImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected ShareImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML DividendCouponNumber(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$DividendCouponNumber.
     */
    public static class DividendCouponNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber
    {
        private static final long serialVersionUID = 1L;
        
        public DividendCouponNumberImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected DividendCouponNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML PreferenceCouponNumber(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$PreferenceCouponNumber.
     */
    public static class PreferenceCouponNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber
    {
        private static final long serialVersionUID = 1L;
        
        public PreferenceCouponNumberImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected PreferenceCouponNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
