/*
 * XML Type:  SecurityShareType
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.SecurityShareType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005;


/**
 * An XML SecurityShareType(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public interface SecurityShareType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityShareType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitysharetype4441type");
    
    /**
     * Gets the "ISIN" element
     */
    java.lang.String getISIN();
    
    /**
     * Gets (as xml) the "ISIN" element
     */
    tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
    
    /**
     * Sets the "ISIN" element
     */
    void setISIN(java.lang.String isin);
    
    /**
     * Sets (as xml) the "ISIN" element
     */
    void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
    
    /**
     * Gets the "SecAddDefCode" element
     */
    java.lang.String getSecAddDefCode();
    
    /**
     * Gets (as xml) the "SecAddDefCode" element
     */
    tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDefCode();
    
    /**
     * Sets the "SecAddDefCode" element
     */
    void setSecAddDefCode(java.lang.String secAddDefCode);
    
    /**
     * Sets (as xml) the "SecAddDefCode" element
     */
    void xsetSecAddDefCode(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDefCode);
    
    /**
     * Gets the "FirstSerialNo" element
     */
    java.math.BigDecimal getFirstSerialNo();
    
    /**
     * Gets (as xml) the "FirstSerialNo" element
     */
    tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo xgetFirstSerialNo();
    
    /**
     * Sets the "FirstSerialNo" element
     */
    void setFirstSerialNo(java.math.BigDecimal firstSerialNo);
    
    /**
     * Sets (as xml) the "FirstSerialNo" element
     */
    void xsetFirstSerialNo(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo firstSerialNo);
    
    /**
     * Gets the "LastSerialNumber" element
     */
    java.math.BigDecimal getLastSerialNumber();
    
    /**
     * Gets (as xml) the "LastSerialNumber" element
     */
    tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber xgetLastSerialNumber();
    
    /**
     * Sets the "LastSerialNumber" element
     */
    void setLastSerialNumber(java.math.BigDecimal lastSerialNumber);
    
    /**
     * Sets (as xml) the "LastSerialNumber" element
     */
    void xsetLastSerialNumber(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber lastSerialNumber);
    
    /**
     * Gets the "Formation" element
     */
    java.lang.String getFormation();
    
    /**
     * Gets (as xml) the "Formation" element
     */
    tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation xgetFormation();
    
    /**
     * Sets the "Formation" element
     */
    void setFormation(java.lang.String formation);
    
    /**
     * Sets (as xml) the "Formation" element
     */
    void xsetFormation(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation formation);
    
    /**
     * Gets the "FormationGroup" element
     */
    java.lang.String getFormationGroup();
    
    /**
     * Gets (as xml) the "FormationGroup" element
     */
    tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup xgetFormationGroup();
    
    /**
     * Sets the "FormationGroup" element
     */
    void setFormationGroup(java.lang.String formationGroup);
    
    /**
     * Sets (as xml) the "FormationGroup" element
     */
    void xsetFormationGroup(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup formationGroup);
    
    /**
     * Gets the "Share" element
     */
    java.lang.String getShare();
    
    /**
     * Gets (as xml) the "Share" element
     */
    tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share xgetShare();
    
    /**
     * Sets the "Share" element
     */
    void setShare(java.lang.String share);
    
    /**
     * Sets (as xml) the "Share" element
     */
    void xsetShare(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share share);
    
    /**
     * Gets the "NominalUnit" element
     */
    java.math.BigDecimal getNominalUnit();
    
    /**
     * Gets (as xml) the "NominalUnit" element
     */
    tr.com.mkk.ksp.common.message.v0005.AmountType xgetNominalUnit();
    
    /**
     * Sets the "NominalUnit" element
     */
    void setNominalUnit(java.math.BigDecimal nominalUnit);
    
    /**
     * Sets (as xml) the "NominalUnit" element
     */
    void xsetNominalUnit(tr.com.mkk.ksp.common.message.v0005.AmountType nominalUnit);
    
    /**
     * Gets the "IsBearer" element
     */
    java.lang.String getIsBearer();
    
    /**
     * Gets (as xml) the "IsBearer" element
     */
    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsBearer();
    
    /**
     * Sets the "IsBearer" element
     */
    void setIsBearer(java.lang.String isBearer);
    
    /**
     * Sets (as xml) the "IsBearer" element
     */
    void xsetIsBearer(tr.com.mkk.ksp.common.message.v0005.YesNo isBearer);
    
    /**
     * Gets the "DividendCouponNumber" element
     */
    java.lang.String getDividendCouponNumber();
    
    /**
     * Gets (as xml) the "DividendCouponNumber" element
     */
    tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber xgetDividendCouponNumber();
    
    /**
     * Sets the "DividendCouponNumber" element
     */
    void setDividendCouponNumber(java.lang.String dividendCouponNumber);
    
    /**
     * Sets (as xml) the "DividendCouponNumber" element
     */
    void xsetDividendCouponNumber(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber dividendCouponNumber);
    
    /**
     * Gets the "PreferenceCouponNumber" element
     */
    java.lang.String getPreferenceCouponNumber();
    
    /**
     * Gets (as xml) the "PreferenceCouponNumber" element
     */
    tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber xgetPreferenceCouponNumber();
    
    /**
     * Sets the "PreferenceCouponNumber" element
     */
    void setPreferenceCouponNumber(java.lang.String preferenceCouponNumber);
    
    /**
     * Sets (as xml) the "PreferenceCouponNumber" element
     */
    void xsetPreferenceCouponNumber(tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber preferenceCouponNumber);
    
    /**
     * Gets the "CirculationStatue" element
     */
    java.lang.String getCirculationStatue();
    
    /**
     * Gets (as xml) the "CirculationStatue" element
     */
    tr.com.mkk.ksp.common.message.v0005.YesNoUnknown xgetCirculationStatue();
    
    /**
     * Sets the "CirculationStatue" element
     */
    void setCirculationStatue(java.lang.String circulationStatue);
    
    /**
     * Sets (as xml) the "CirculationStatue" element
     */
    void xsetCirculationStatue(tr.com.mkk.ksp.common.message.v0005.YesNoUnknown circulationStatue);
    
    /**
     * Gets the "DestructionStatue" element
     */
    java.lang.String getDestructionStatue();
    
    /**
     * Gets (as xml) the "DestructionStatue" element
     */
    tr.com.mkk.ksp.common.message.v0005.YesNoUnknown xgetDestructionStatue();
    
    /**
     * Sets the "DestructionStatue" element
     */
    void setDestructionStatue(java.lang.String destructionStatue);
    
    /**
     * Sets (as xml) the "DestructionStatue" element
     */
    void xsetDestructionStatue(tr.com.mkk.ksp.common.message.v0005.YesNoUnknown destructionStatue);
    
    /**
     * Gets the "RegistrationStatue" element
     */
    java.lang.String getRegistrationStatue();
    
    /**
     * Gets (as xml) the "RegistrationStatue" element
     */
    tr.com.mkk.ksp.common.message.v0005.YesNoUnknown xgetRegistrationStatue();
    
    /**
     * Sets the "RegistrationStatue" element
     */
    void setRegistrationStatue(java.lang.String registrationStatue);
    
    /**
     * Sets (as xml) the "RegistrationStatue" element
     */
    void xsetRegistrationStatue(tr.com.mkk.ksp.common.message.v0005.YesNoUnknown registrationStatue);
    
    /**
     * Gets the "RecordToSpkStatue" element
     */
    java.lang.String getRecordToSpkStatue();
    
    /**
     * Gets (as xml) the "RecordToSpkStatue" element
     */
    tr.com.mkk.ksp.common.message.v0005.YesNoUnknown xgetRecordToSpkStatue();
    
    /**
     * Sets the "RecordToSpkStatue" element
     */
    void setRecordToSpkStatue(java.lang.String recordToSpkStatue);
    
    /**
     * Sets (as xml) the "RecordToSpkStatue" element
     */
    void xsetRecordToSpkStatue(tr.com.mkk.ksp.common.message.v0005.YesNoUnknown recordToSpkStatue);
    
    /**
     * Gets the "OpposeStatue" element
     */
    java.lang.String getOpposeStatue();
    
    /**
     * Gets (as xml) the "OpposeStatue" element
     */
    tr.com.mkk.ksp.common.message.v0005.SecurityOpposeStatue xgetOpposeStatue();
    
    /**
     * Sets the "OpposeStatue" element
     */
    void setOpposeStatue(java.lang.String opposeStatue);
    
    /**
     * Sets (as xml) the "OpposeStatue" element
     */
    void xsetOpposeStatue(tr.com.mkk.ksp.common.message.v0005.SecurityOpposeStatue opposeStatue);
    
    /**
     * An XML FirstSerialNo(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$FirstSerialNo.
     */
    public interface FirstSerialNo extends org.apache.xmlbeans.XmlDecimal
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FirstSerialNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("firstserialnofc32elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo newValue(java.lang.Object obj) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo) type.newValue( obj ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo newInstance() {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FirstSerialNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML LastSerialNumber(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$LastSerialNumber.
     */
    public interface LastSerialNumber extends org.apache.xmlbeans.XmlDecimal
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LastSerialNumber.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("lastserialnumber9d10elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber newValue(java.lang.Object obj) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber) type.newValue( obj ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber newInstance() {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.LastSerialNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML Formation(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$Formation.
     */
    public interface Formation extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Formation.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("formationa73eelemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation newValue(java.lang.Object obj) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation) type.newValue( obj ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation newInstance() {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Formation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML FormationGroup(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$FormationGroup.
     */
    public interface FormationGroup extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FormationGroup.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("formationgroup234belemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup newValue(java.lang.Object obj) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup) type.newValue( obj ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup newInstance() {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.FormationGroup) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML Share(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$Share.
     */
    public interface Share extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Share.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("share626celemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share newValue(java.lang.Object obj) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share) type.newValue( obj ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share newInstance() {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.Share) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML DividendCouponNumber(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$DividendCouponNumber.
     */
    public interface DividendCouponNumber extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DividendCouponNumber.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dividendcouponnumber159belemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber newValue(java.lang.Object obj) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber) type.newValue( obj ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber newInstance() {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.DividendCouponNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML PreferenceCouponNumber(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecurityShareType$PreferenceCouponNumber.
     */
    public interface PreferenceCouponNumber extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PreferenceCouponNumber.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("preferencecouponnumberd287elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber newValue(java.lang.Object obj) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber) type.newValue( obj ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber newInstance() {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType.PreferenceCouponNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType newInstance() {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.SecurityShareType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.SecurityShareType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
