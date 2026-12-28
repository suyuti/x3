/*
 * XML Type:  SubBalanceInformation11
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk;


/**
 * An XML SubBalanceInformation11(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public interface SubBalanceInformation11 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SubBalanceInformation11.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("subbalanceinformation117689type");
    
    /**
     * Gets the "SubBalTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice getSubBalTp();
    
    /**
     * Sets the "SubBalTp" element
     */
    void setSubBalTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice subBalTp);
    
    /**
     * Appends and returns a new empty "SubBalTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceType5Choice addNewSubBalTp();
    
    /**
     * Gets the "Qty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice getQty();
    
    /**
     * Sets the "Qty" element
     */
    void setQty(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice qty);
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice addNewQty();
    
    /**
     * Gets the "SubBalAddtlDtls" element
     */
    java.lang.String getSubBalAddtlDtls();
    
    /**
     * Gets (as xml) the "SubBalAddtlDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text xgetSubBalAddtlDtls();
    
    /**
     * True if has "SubBalAddtlDtls" element
     */
    boolean isSetSubBalAddtlDtls();
    
    /**
     * Sets the "SubBalAddtlDtls" element
     */
    void setSubBalAddtlDtls(java.lang.String subBalAddtlDtls);
    
    /**
     * Sets (as xml) the "SubBalAddtlDtls" element
     */
    void xsetSubBalAddtlDtls(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text subBalAddtlDtls);
    
    /**
     * Unsets the "SubBalAddtlDtls" element
     */
    void unsetSubBalAddtlDtls();
    
    /**
     * Gets array of all "QtyBrkdwn" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[] getQtyBrkdwnArray();
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 getQtyBrkdwnArray(int i);
    
    /**
     * Returns number of "QtyBrkdwn" element
     */
    int sizeOfQtyBrkdwnArray();
    
    /**
     * Sets array of all "QtyBrkdwn" element
     */
    void setQtyBrkdwnArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23[] qtyBrkdwnArray);
    
    /**
     * Sets ith "QtyBrkdwn" element
     */
    void setQtyBrkdwnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 qtyBrkdwn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "QtyBrkdwn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 insertNewQtyBrkdwn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityBreakdown23 addNewQtyBrkdwn();
    
    /**
     * Removes the ith "QtyBrkdwn" element
     */
    void removeQtyBrkdwn(int i);
    
    /**
     * Gets array of all "AddtlBalBrkdwnDtls" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[] getAddtlBalBrkdwnDtlsArray();
    
    /**
     * Gets ith "AddtlBalBrkdwnDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 getAddtlBalBrkdwnDtlsArray(int i);
    
    /**
     * Returns number of "AddtlBalBrkdwnDtls" element
     */
    int sizeOfAddtlBalBrkdwnDtlsArray();
    
    /**
     * Sets array of all "AddtlBalBrkdwnDtls" element
     */
    void setAddtlBalBrkdwnDtlsArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11[] addtlBalBrkdwnDtlsArray);
    
    /**
     * Sets ith "AddtlBalBrkdwnDtls" element
     */
    void setAddtlBalBrkdwnDtlsArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 addtlBalBrkdwnDtls);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AddtlBalBrkdwnDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 insertNewAddtlBalBrkdwnDtls(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AddtlBalBrkdwnDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AdditionalBalanceInformation11 addNewAddtlBalBrkdwnDtls();
    
    /**
     * Removes the ith "AddtlBalBrkdwnDtls" element
     */
    void removeAddtlBalBrkdwnDtls(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceInformation11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
