/*
 * XML Type:  QuantityBreakdown21
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg;


/**
 * An XML QuantityBreakdown21(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public interface QuantityBreakdown21 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(QuantityBreakdown21.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("quantitybreakdown21434etype");
    
    /**
     * Gets the "LotNb" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39 getLotNb();
    
    /**
     * True if has "LotNb" element
     */
    boolean isSetLotNb();
    
    /**
     * Sets the "LotNb" element
     */
    void setLotNb(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39 lotNb);
    
    /**
     * Appends and returns a new empty "LotNb" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification39 addNewLotNb();
    
    /**
     * Unsets the "LotNb" element
     */
    void unsetLotNb();
    
    /**
     * Gets the "LotQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice getLotQty();
    
    /**
     * True if has "LotQty" element
     */
    boolean isSetLotQty();
    
    /**
     * Sets the "LotQty" element
     */
    void setLotQty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice lotQty);
    
    /**
     * Appends and returns a new empty "LotQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice addNewLotQty();
    
    /**
     * Unsets the "LotQty" element
     */
    void unsetLotQty();
    
    /**
     * Gets the "SctiesSubBalTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 getSctiesSubBalTp();
    
    /**
     * True if has "SctiesSubBalTp" element
     */
    boolean isSetSctiesSubBalTp();
    
    /**
     * Sets the "SctiesSubBalTp" element
     */
    void setSctiesSubBalTp(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 sctiesSubBalTp);
    
    /**
     * Appends and returns a new empty "SctiesSubBalTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification25 addNewSctiesSubBalTp();
    
    /**
     * Unsets the "SctiesSubBalTp" element
     */
    void unsetSctiesSubBalTp();
    
    /**
     * Gets the "LotDtTm" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice getLotDtTm();
    
    /**
     * True if has "LotDtTm" element
     */
    boolean isSetLotDtTm();
    
    /**
     * Sets the "LotDtTm" element
     */
    void setLotDtTm(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice lotDtTm);
    
    /**
     * Appends and returns a new empty "LotDtTm" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice addNewLotDtTm();
    
    /**
     * Unsets the "LotDtTm" element
     */
    void unsetLotDtTm();
    
    /**
     * Gets the "LotPric" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3 getLotPric();
    
    /**
     * True if has "LotPric" element
     */
    boolean isSetLotPric();
    
    /**
     * Sets the "LotPric" element
     */
    void setLotPric(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3 lotPric);
    
    /**
     * Appends and returns a new empty "LotPric" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Price3 addNewLotPric();
    
    /**
     * Unsets the "LotPric" element
     */
    void unsetLotPric();
    
    /**
     * Gets the "TpOfPric" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice getTpOfPric();
    
    /**
     * True if has "TpOfPric" element
     */
    boolean isSetTpOfPric();
    
    /**
     * Sets the "TpOfPric" element
     */
    void setTpOfPric(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice tpOfPric);
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.TypeOfPrice5Choice addNewTpOfPric();
    
    /**
     * Unsets the "TpOfPric" element
     */
    void unsetTpOfPric();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
