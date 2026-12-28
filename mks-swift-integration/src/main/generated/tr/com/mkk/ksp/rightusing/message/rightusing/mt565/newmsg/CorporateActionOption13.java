/*
 * XML Type:  CorporateActionOption13
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML CorporateActionOption13(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public interface CorporateActionOption13 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CorporateActionOption13.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("corporateactionoption1398ddtype");
    
    /**
     * Gets the "OptnNb" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice getOptnNb();
    
    /**
     * Sets the "OptnNb" element
     */
    void setOptnNb(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice optnNb);
    
    /**
     * Appends and returns a new empty "OptnNb" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice addNewOptnNb();
    
    /**
     * Gets the "OptnTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice getOptnTp();
    
    /**
     * Sets the "OptnTp" element
     */
    void setOptnTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice optnTp);
    
    /**
     * Appends and returns a new empty "OptnTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice addNewOptnTp();
    
    /**
     * Gets the "FrctnDspstn" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice getFrctnDspstn();
    
    /**
     * True if has "FrctnDspstn" element
     */
    boolean isSetFrctnDspstn();
    
    /**
     * Sets the "FrctnDspstn" element
     */
    void setFrctnDspstn(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice frctnDspstn);
    
    /**
     * Appends and returns a new empty "FrctnDspstn" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice addNewFrctnDspstn();
    
    /**
     * Unsets the "FrctnDspstn" element
     */
    void unsetFrctnDspstn();
    
    /**
     * Gets array of all "ChngTp" elements
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice[] getChngTpArray();
    
    /**
     * Gets ith "ChngTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice getChngTpArray(int i);
    
    /**
     * Returns number of "ChngTp" element
     */
    int sizeOfChngTpArray();
    
    /**
     * Sets array of all "ChngTp" element
     */
    void setChngTpArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice[] chngTpArray);
    
    /**
     * Sets ith "ChngTp" element
     */
    void setChngTpArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice chngTp);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChngTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice insertNewChngTp(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChngTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice addNewChngTp();
    
    /**
     * Removes the ith "ChngTp" element
     */
    void removeChngTp(int i);
    
    /**
     * Gets the "ElgblForCollInd" element
     */
    boolean getElgblForCollInd();
    
    /**
     * Gets (as xml) the "ElgblForCollInd" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator xgetElgblForCollInd();
    
    /**
     * True if has "ElgblForCollInd" element
     */
    boolean isSetElgblForCollInd();
    
    /**
     * Sets the "ElgblForCollInd" element
     */
    void setElgblForCollInd(boolean elgblForCollInd);
    
    /**
     * Sets (as xml) the "ElgblForCollInd" element
     */
    void xsetElgblForCollInd(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator elgblForCollInd);
    
    /**
     * Unsets the "ElgblForCollInd" element
     */
    void unsetElgblForCollInd();
    
    /**
     * Gets the "CcyToBuy" element
     */
    java.lang.String getCcyToBuy();
    
    /**
     * Gets (as xml) the "CcyToBuy" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode xgetCcyToBuy();
    
    /**
     * True if has "CcyToBuy" element
     */
    boolean isSetCcyToBuy();
    
    /**
     * Sets the "CcyToBuy" element
     */
    void setCcyToBuy(java.lang.String ccyToBuy);
    
    /**
     * Sets (as xml) the "CcyToBuy" element
     */
    void xsetCcyToBuy(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode ccyToBuy);
    
    /**
     * Unsets the "CcyToBuy" element
     */
    void unsetCcyToBuy();
    
    /**
     * Gets the "CcyToSell" element
     */
    java.lang.String getCcyToSell();
    
    /**
     * Gets (as xml) the "CcyToSell" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode xgetCcyToSell();
    
    /**
     * True if has "CcyToSell" element
     */
    boolean isSetCcyToSell();
    
    /**
     * Sets the "CcyToSell" element
     */
    void setCcyToSell(java.lang.String ccyToSell);
    
    /**
     * Sets (as xml) the "CcyToSell" element
     */
    void xsetCcyToSell(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode ccyToSell);
    
    /**
     * Unsets the "CcyToSell" element
     */
    void unsetCcyToSell();
    
    /**
     * Gets the "CcyOptn" element
     */
    java.lang.String getCcyOptn();
    
    /**
     * Gets (as xml) the "CcyOptn" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode xgetCcyOptn();
    
    /**
     * True if has "CcyOptn" element
     */
    boolean isSetCcyOptn();
    
    /**
     * Sets the "CcyOptn" element
     */
    void setCcyOptn(java.lang.String ccyOptn);
    
    /**
     * Sets (as xml) the "CcyOptn" element
     */
    void xsetCcyOptn(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode ccyOptn);
    
    /**
     * Unsets the "CcyOptn" element
     */
    void unsetCcyOptn();
    
    /**
     * Gets the "SctyId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 getSctyId();
    
    /**
     * True if has "SctyId" element
     */
    boolean isSetSctyId();
    
    /**
     * Sets the "SctyId" element
     */
    void setSctyId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 sctyId);
    
    /**
     * Appends and returns a new empty "SctyId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 addNewSctyId();
    
    /**
     * Unsets the "SctyId" element
     */
    void unsetSctyId();
    
    /**
     * Gets the "SctiesQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7 getSctiesQty();
    
    /**
     * Sets the "SctiesQty" element
     */
    void setSctiesQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7 sctiesQty);
    
    /**
     * Appends and returns a new empty "SctiesQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7 addNewSctiesQty();
    
    /**
     * Gets the "ExctnReqdDtTm" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice getExctnReqdDtTm();
    
    /**
     * True if has "ExctnReqdDtTm" element
     */
    boolean isSetExctnReqdDtTm();
    
    /**
     * Sets the "ExctnReqdDtTm" element
     */
    void setExctnReqdDtTm(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice exctnReqdDtTm);
    
    /**
     * Appends and returns a new empty "ExctnReqdDtTm" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice addNewExctnReqdDtTm();
    
    /**
     * Unsets the "ExctnReqdDtTm" element
     */
    void unsetExctnReqdDtTm();
    
    /**
     * Gets the "RateAndAmtDtls" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 getRateAndAmtDtls();
    
    /**
     * True if has "RateAndAmtDtls" element
     */
    boolean isSetRateAndAmtDtls();
    
    /**
     * Sets the "RateAndAmtDtls" element
     */
    void setRateAndAmtDtls(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 rateAndAmtDtls);
    
    /**
     * Appends and returns a new empty "RateAndAmtDtls" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 addNewRateAndAmtDtls();
    
    /**
     * Unsets the "RateAndAmtDtls" element
     */
    void unsetRateAndAmtDtls();
    
    /**
     * Gets the "PricDtls" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 getPricDtls();
    
    /**
     * True if has "PricDtls" element
     */
    boolean isSetPricDtls();
    
    /**
     * Sets the "PricDtls" element
     */
    void setPricDtls(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 pricDtls);
    
    /**
     * Appends and returns a new empty "PricDtls" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 addNewPricDtls();
    
    /**
     * Unsets the "PricDtls" element
     */
    void unsetPricDtls();
    
    /**
     * Gets the "AddtlInf" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13 getAddtlInf();
    
    /**
     * True if has "AddtlInf" element
     */
    boolean isSetAddtlInf();
    
    /**
     * Sets the "AddtlInf" element
     */
    void setAddtlInf(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13 addtlInf);
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13 addNewAddtlInf();
    
    /**
     * Unsets the "AddtlInf" element
     */
    void unsetAddtlInf();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
