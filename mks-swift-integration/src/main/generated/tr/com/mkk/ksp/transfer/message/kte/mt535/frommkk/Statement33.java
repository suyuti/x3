/*
 * XML Type:  Statement33
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk;


/**
 * An XML Statement33(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public interface Statement33 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Statement33.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("statement338a0atype");
    
    /**
     * Gets the "RptNb" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice getRptNb();
    
    /**
     * True if has "RptNb" element
     */
    boolean isSetRptNb();
    
    /**
     * Sets the "RptNb" element
     */
    void setRptNb(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice rptNb);
    
    /**
     * Appends and returns a new empty "RptNb" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Number3Choice addNewRptNb();
    
    /**
     * Unsets the "RptNb" element
     */
    void unsetRptNb();
    
    /**
     * Gets the "QryRef" element
     */
    java.lang.String getQryRef();
    
    /**
     * Gets (as xml) the "QryRef" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text xgetQryRef();
    
    /**
     * True if has "QryRef" element
     */
    boolean isSetQryRef();
    
    /**
     * Sets the "QryRef" element
     */
    void setQryRef(java.lang.String qryRef);
    
    /**
     * Sets (as xml) the "QryRef" element
     */
    void xsetQryRef(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text qryRef);
    
    /**
     * Unsets the "QryRef" element
     */
    void unsetQryRef();
    
    /**
     * Gets the "StmtId" element
     */
    java.lang.String getStmtId();
    
    /**
     * Gets (as xml) the "StmtId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text xgetStmtId();
    
    /**
     * True if has "StmtId" element
     */
    boolean isSetStmtId();
    
    /**
     * Sets the "StmtId" element
     */
    void setStmtId(java.lang.String stmtId);
    
    /**
     * Sets (as xml) the "StmtId" element
     */
    void xsetStmtId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text stmtId);
    
    /**
     * Unsets the "StmtId" element
     */
    void unsetStmtId();
    
    /**
     * Gets the "StmtDtTm" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice getStmtDtTm();
    
    /**
     * Sets the "StmtDtTm" element
     */
    void setStmtDtTm(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice stmtDtTm);
    
    /**
     * Appends and returns a new empty "StmtDtTm" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DateAndDateTimeChoice addNewStmtDtTm();
    
    /**
     * Gets the "Frqcy" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice getFrqcy();
    
    /**
     * Sets the "Frqcy" element
     */
    void setFrqcy(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice frqcy);
    
    /**
     * Appends and returns a new empty "Frqcy" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Frequency9Choice addNewFrqcy();
    
    /**
     * Gets the "UpdTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice getUpdTp();
    
    /**
     * Sets the "UpdTp" element
     */
    void setUpdTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice updTp);
    
    /**
     * Appends and returns a new empty "UpdTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.UpdateType2Choice addNewUpdTp();
    
    /**
     * Gets the "StmtBsis" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice getStmtBsis();
    
    /**
     * Sets the "StmtBsis" element
     */
    void setStmtBsis(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice stmtBsis);
    
    /**
     * Appends and returns a new empty "StmtBsis" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.StatementBasis3Choice addNewStmtBsis();
    
    /**
     * Gets the "ActvtyInd" element
     */
    boolean getActvtyInd();
    
    /**
     * Gets (as xml) the "ActvtyInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator xgetActvtyInd();
    
    /**
     * Sets the "ActvtyInd" element
     */
    void setActvtyInd(boolean actvtyInd);
    
    /**
     * Sets (as xml) the "ActvtyInd" element
     */
    void xsetActvtyInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator actvtyInd);
    
    /**
     * Gets the "SubAcctInd" element
     */
    boolean getSubAcctInd();
    
    /**
     * Gets (as xml) the "SubAcctInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator xgetSubAcctInd();
    
    /**
     * Sets the "SubAcctInd" element
     */
    void setSubAcctInd(boolean subAcctInd);
    
    /**
     * Sets (as xml) the "SubAcctInd" element
     */
    void xsetSubAcctInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator subAcctInd);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
