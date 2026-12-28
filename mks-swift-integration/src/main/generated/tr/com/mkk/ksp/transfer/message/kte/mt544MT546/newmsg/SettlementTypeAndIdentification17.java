/*
 * XML Type:  SettlementTypeAndIdentification17
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg;


/**
 * An XML SettlementTypeAndIdentification17(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public interface SettlementTypeAndIdentification17 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SettlementTypeAndIdentification17.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("settlementtypeandidentification174afbtype");
    
    /**
     * Gets the "AcctOwnrTxId" element
     */
    java.lang.String getAcctOwnrTxId();
    
    /**
     * Gets (as xml) the "AcctOwnrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetAcctOwnrTxId();
    
    /**
     * Sets the "AcctOwnrTxId" element
     */
    void setAcctOwnrTxId(java.lang.String acctOwnrTxId);
    
    /**
     * Sets (as xml) the "AcctOwnrTxId" element
     */
    void xsetAcctOwnrTxId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text acctOwnrTxId);
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    java.lang.String getAcctSvcrTxId();
    
    /**
     * Gets (as xml) the "AcctSvcrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetAcctSvcrTxId();
    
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
    void xsetAcctSvcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text acctSvcrTxId);
    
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
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetMktInfrstrctrTxId();
    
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
    void xsetMktInfrstrctrTxId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text mktInfrstrctrTxId);
    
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
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetPrcrTxId();
    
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
    void xsetPrcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text prcrTxId);
    
    /**
     * Unsets the "PrcrTxId" element
     */
    void unsetPrcrTxId();
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ReceiveDelivery1Code.Enum getSctiesMvmntTp();
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ReceiveDelivery1Code xgetSctiesMvmntTp();
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    void setSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ReceiveDelivery1Code.Enum sctiesMvmntTp);
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    void xsetSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ReceiveDelivery1Code sctiesMvmntTp);
    
    /**
     * Gets the "Pmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DeliveryReceiptType2Code.Enum getPmt();
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DeliveryReceiptType2Code xgetPmt();
    
    /**
     * Sets the "Pmt" element
     */
    void setPmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DeliveryReceiptType2Code.Enum pmt);
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    void xsetPmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DeliveryReceiptType2Code pmt);
    
    /**
     * Gets the "CmonId" element
     */
    java.lang.String getCmonId();
    
    /**
     * Gets (as xml) the "CmonId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetCmonId();
    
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
    void xsetCmonId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text cmonId);
    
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
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetPoolId();
    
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
    void xsetPoolId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text poolId);
    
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
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetCorpActnEvtId();
    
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
    void xsetCorpActnEvtId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text corpActnEvtId);
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
