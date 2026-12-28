/*
 * XML Type:  SecuritiesFinancingTransactionDetails9
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg;


/**
 * An XML SecuritiesFinancingTransactionDetails9(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public interface SecuritiesFinancingTransactionDetails9 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesFinancingTransactionDetails9.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiesfinancingtransactiondetails9bf9atype");
    
    /**
     * Gets the "SctiesFincgTradId" element
     */
    java.lang.String getSctiesFincgTradId();
    
    /**
     * Gets (as xml) the "SctiesFincgTradId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text xgetSctiesFincgTradId();
    
    /**
     * True if has "SctiesFincgTradId" element
     */
    boolean isSetSctiesFincgTradId();
    
    /**
     * Sets the "SctiesFincgTradId" element
     */
    void setSctiesFincgTradId(java.lang.String sctiesFincgTradId);
    
    /**
     * Sets (as xml) the "SctiesFincgTradId" element
     */
    void xsetSctiesFincgTradId(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text sctiesFincgTradId);
    
    /**
     * Unsets the "SctiesFincgTradId" element
     */
    void unsetSctiesFincgTradId();
    
    /**
     * Gets the "ClsgLegId" element
     */
    java.lang.String getClsgLegId();
    
    /**
     * Gets (as xml) the "ClsgLegId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text xgetClsgLegId();
    
    /**
     * True if has "ClsgLegId" element
     */
    boolean isSetClsgLegId();
    
    /**
     * Sets the "ClsgLegId" element
     */
    void setClsgLegId(java.lang.String clsgLegId);
    
    /**
     * Sets (as xml) the "ClsgLegId" element
     */
    void xsetClsgLegId(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text clsgLegId);
    
    /**
     * Unsets the "ClsgLegId" element
     */
    void unsetClsgLegId();
    
    /**
     * Gets the "TermntnDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice getTermntnDt();
    
    /**
     * True if has "TermntnDt" element
     */
    boolean isSetTermntnDt();
    
    /**
     * Sets the "TermntnDt" element
     */
    void setTermntnDt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice termntnDt);
    
    /**
     * Appends and returns a new empty "TermntnDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice addNewTermntnDt();
    
    /**
     * Unsets the "TermntnDt" element
     */
    void unsetTermntnDt();
    
    /**
     * Gets the "RateTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice getRateTp();
    
    /**
     * True if has "RateTp" element
     */
    boolean isSetRateTp();
    
    /**
     * Sets the "RateTp" element
     */
    void setRateTp(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice rateTp);
    
    /**
     * Appends and returns a new empty "RateTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateType8Choice addNewRateTp();
    
    /**
     * Unsets the "RateTp" element
     */
    void unsetRateTp();
    
    /**
     * Gets the "LglFrmwk" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice getLglFrmwk();
    
    /**
     * True if has "LglFrmwk" element
     */
    boolean isSetLglFrmwk();
    
    /**
     * Sets the "LglFrmwk" element
     */
    void setLglFrmwk(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice lglFrmwk);
    
    /**
     * Appends and returns a new empty "LglFrmwk" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.LegalFramework2Choice addNewLglFrmwk();
    
    /**
     * Unsets the "LglFrmwk" element
     */
    void unsetLglFrmwk();
    
    /**
     * Gets the "MtrtyDtMod" element
     */
    boolean getMtrtyDtMod();
    
    /**
     * Gets (as xml) the "MtrtyDtMod" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator xgetMtrtyDtMod();
    
    /**
     * True if has "MtrtyDtMod" element
     */
    boolean isSetMtrtyDtMod();
    
    /**
     * Sets the "MtrtyDtMod" element
     */
    void setMtrtyDtMod(boolean mtrtyDtMod);
    
    /**
     * Sets (as xml) the "MtrtyDtMod" element
     */
    void xsetMtrtyDtMod(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator mtrtyDtMod);
    
    /**
     * Unsets the "MtrtyDtMod" element
     */
    void unsetMtrtyDtMod();
    
    /**
     * Gets the "IntrstPmt" element
     */
    boolean getIntrstPmt();
    
    /**
     * Gets (as xml) the "IntrstPmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator xgetIntrstPmt();
    
    /**
     * True if has "IntrstPmt" element
     */
    boolean isSetIntrstPmt();
    
    /**
     * Sets the "IntrstPmt" element
     */
    void setIntrstPmt(boolean intrstPmt);
    
    /**
     * Sets (as xml) the "IntrstPmt" element
     */
    void xsetIntrstPmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator intrstPmt);
    
    /**
     * Unsets the "IntrstPmt" element
     */
    void unsetIntrstPmt();
    
    /**
     * Gets the "VarblRateSpprt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2 getVarblRateSpprt();
    
    /**
     * True if has "VarblRateSpprt" element
     */
    boolean isSetVarblRateSpprt();
    
    /**
     * Sets the "VarblRateSpprt" element
     */
    void setVarblRateSpprt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2 varblRateSpprt);
    
    /**
     * Appends and returns a new empty "VarblRateSpprt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RateName2 addNewVarblRateSpprt();
    
    /**
     * Unsets the "VarblRateSpprt" element
     */
    void unsetVarblRateSpprt();
    
    /**
     * Gets the "RpRate" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2 getRpRate();
    
    /**
     * True if has "RpRate" element
     */
    boolean isSetRpRate();
    
    /**
     * Sets the "RpRate" element
     */
    void setRpRate(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2 rpRate);
    
    /**
     * Appends and returns a new empty "RpRate" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2 addNewRpRate();
    
    /**
     * Unsets the "RpRate" element
     */
    void unsetRpRate();
    
    /**
     * Gets the "TxCallDely" element
     */
    java.lang.String getTxCallDely();
    
    /**
     * Gets (as xml) the "TxCallDely" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Exact3NumericText xgetTxCallDely();
    
    /**
     * True if has "TxCallDely" element
     */
    boolean isSetTxCallDely();
    
    /**
     * Sets the "TxCallDely" element
     */
    void setTxCallDely(java.lang.String txCallDely);
    
    /**
     * Sets (as xml) the "TxCallDely" element
     */
    void xsetTxCallDely(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Exact3NumericText txCallDely);
    
    /**
     * Unsets the "TxCallDely" element
     */
    void unsetTxCallDely();
    
    /**
     * Gets the "AcrdIntrstAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 getAcrdIntrstAmt();
    
    /**
     * True if has "AcrdIntrstAmt" element
     */
    boolean isSetAcrdIntrstAmt();
    
    /**
     * Sets the "AcrdIntrstAmt" element
     */
    void setAcrdIntrstAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 acrdIntrstAmt);
    
    /**
     * Appends and returns a new empty "AcrdIntrstAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 addNewAcrdIntrstAmt();
    
    /**
     * Unsets the "AcrdIntrstAmt" element
     */
    void unsetAcrdIntrstAmt();
    
    /**
     * Gets the "TermntnTxAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 getTermntnTxAmt();
    
    /**
     * True if has "TermntnTxAmt" element
     */
    boolean isSetTermntnTxAmt();
    
    /**
     * Sets the "TermntnTxAmt" element
     */
    void setTermntnTxAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 termntnTxAmt);
    
    /**
     * Appends and returns a new empty "TermntnTxAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection13 addNewTermntnTxAmt();
    
    /**
     * Unsets the "TermntnTxAmt" element
     */
    void unsetTermntnTxAmt();
    
    /**
     * Gets the "ScndLegNrrtv" element
     */
    java.lang.String getScndLegNrrtv();
    
    /**
     * Gets (as xml) the "ScndLegNrrtv" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax140Text xgetScndLegNrrtv();
    
    /**
     * True if has "ScndLegNrrtv" element
     */
    boolean isSetScndLegNrrtv();
    
    /**
     * Sets the "ScndLegNrrtv" element
     */
    void setScndLegNrrtv(java.lang.String scndLegNrrtv);
    
    /**
     * Sets (as xml) the "ScndLegNrrtv" element
     */
    void xsetScndLegNrrtv(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax140Text scndLegNrrtv);
    
    /**
     * Unsets the "ScndLegNrrtv" element
     */
    void unsetScndLegNrrtv();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
