/*
 * XML Type:  SettlementTypeAndIdentification15
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML SettlementTypeAndIdentification15(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface SettlementTypeAndIdentification15 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SettlementTypeAndIdentification15.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("settlementtypeandidentification15eac7type");
    
    /**
     * Gets the "AcctOwnrTxId" element
     */
    java.lang.String getAcctOwnrTxId();
    
    /**
     * Gets (as xml) the "AcctOwnrTxId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetAcctOwnrTxId();
    
    /**
     * Sets the "AcctOwnrTxId" element
     */
    void setAcctOwnrTxId(java.lang.String acctOwnrTxId);
    
    /**
     * Sets (as xml) the "AcctOwnrTxId" element
     */
    void xsetAcctOwnrTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text acctOwnrTxId);
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    java.lang.String getAcctSvcrTxId();
    
    /**
     * Gets (as xml) the "AcctSvcrTxId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetAcctSvcrTxId();
    
    /**
     * True if has "AcctSvcrTxId" element
     */
    boolean isSetAcctSvcrTxId();
    
    /**
     * Sets the "AcctSvcrTxId" element
     */
    void setAcctSvcrTxId(java.lang.String acctSvcrTxId);
    
    /**
     * Sets (as xml) the "AcctSvcrTxId" element
     */
    void xsetAcctSvcrTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text acctSvcrTxId);
    
    /**
     * Unsets the "AcctSvcrTxId" element
     */
    void unsetAcctSvcrTxId();
    
    /**
     * Gets the "MktInfrstrctrTxId" element
     */
    java.lang.String getMktInfrstrctrTxId();
    
    /**
     * Gets (as xml) the "MktInfrstrctrTxId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetMktInfrstrctrTxId();
    
    /**
     * True if has "MktInfrstrctrTxId" element
     */
    boolean isSetMktInfrstrctrTxId();
    
    /**
     * Sets the "MktInfrstrctrTxId" element
     */
    void setMktInfrstrctrTxId(java.lang.String mktInfrstrctrTxId);
    
    /**
     * Sets (as xml) the "MktInfrstrctrTxId" element
     */
    void xsetMktInfrstrctrTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text mktInfrstrctrTxId);
    
    /**
     * Unsets the "MktInfrstrctrTxId" element
     */
    void unsetMktInfrstrctrTxId();
    
    /**
     * Gets the "PrcrTxId" element
     */
    java.lang.String getPrcrTxId();
    
    /**
     * Gets (as xml) the "PrcrTxId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetPrcrTxId();
    
    /**
     * True if has "PrcrTxId" element
     */
    boolean isSetPrcrTxId();
    
    /**
     * Sets the "PrcrTxId" element
     */
    void setPrcrTxId(java.lang.String prcrTxId);
    
    /**
     * Sets (as xml) the "PrcrTxId" element
     */
    void xsetPrcrTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text prcrTxId);
    
    /**
     * Unsets the "PrcrTxId" element
     */
    void unsetPrcrTxId();
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum getSctiesMvmntTp();
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code xgetSctiesMvmntTp();
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    void setSctiesMvmntTp(x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum sctiesMvmntTp);
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    void xsetSctiesMvmntTp(x05.x001.x025.isoStdIso20022TechXsdSese.ReceiveDelivery1Code sctiesMvmntTp);
    
    /**
     * Gets the "Pmt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum getPmt();
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code xgetPmt();
    
    /**
     * Sets the "Pmt" element
     */
    void setPmt(x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum pmt);
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    void xsetPmt(x05.x001.x025.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code pmt);
    
    /**
     * Gets the "CmonId" element
     */
    java.lang.String getCmonId();
    
    /**
     * Gets (as xml) the "CmonId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetCmonId();
    
    /**
     * True if has "CmonId" element
     */
    boolean isSetCmonId();
    
    /**
     * Sets the "CmonId" element
     */
    void setCmonId(java.lang.String cmonId);
    
    /**
     * Sets (as xml) the "CmonId" element
     */
    void xsetCmonId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text cmonId);
    
    /**
     * Unsets the "CmonId" element
     */
    void unsetCmonId();
    
    /**
     * Gets the "PoolId" element
     */
    java.lang.String getPoolId();
    
    /**
     * Gets (as xml) the "PoolId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetPoolId();
    
    /**
     * True if has "PoolId" element
     */
    boolean isSetPoolId();
    
    /**
     * Sets the "PoolId" element
     */
    void setPoolId(java.lang.String poolId);
    
    /**
     * Sets (as xml) the "PoolId" element
     */
    void xsetPoolId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text poolId);
    
    /**
     * Unsets the "PoolId" element
     */
    void unsetPoolId();
    
    /**
     * Gets the "CorpActnEvtId" element
     */
    java.lang.String getCorpActnEvtId();
    
    /**
     * Gets (as xml) the "CorpActnEvtId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetCorpActnEvtId();
    
    /**
     * True if has "CorpActnEvtId" element
     */
    boolean isSetCorpActnEvtId();
    
    /**
     * Sets the "CorpActnEvtId" element
     */
    void setCorpActnEvtId(java.lang.String corpActnEvtId);
    
    /**
     * Sets (as xml) the "CorpActnEvtId" element
     */
    void xsetCorpActnEvtId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text corpActnEvtId);
    
    /**
     * Unsets the "CorpActnEvtId" element
     */
    void unsetCorpActnEvtId();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
