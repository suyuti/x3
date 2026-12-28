/*
 * An XML document type.
 * Localname: RequestPayload
 * Namespace: SWIFTNetBusinessEnvelope
 * Java type: swiftNetBusinessEnvelope.RequestPayloadDocument
 *
 * Automatically generated - do not modify.
 */
package swiftNetBusinessEnvelope;


/**
 * A document containing one RequestPayload(@SWIFTNetBusinessEnvelope) element.
 *
 * This is a complex type.
 */
public interface RequestPayloadDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RequestPayloadDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("requestpayloade4e2doctype");
    
    /**
     * Gets the "RequestPayload" element
     */
    swiftNetBusinessEnvelope.RequestPayloadType getRequestPayload();
    
    /**
     * Sets the "RequestPayload" element
     */
    void setRequestPayload(swiftNetBusinessEnvelope.RequestPayloadType requestPayload);
    
    /**
     * Appends and returns a new empty "RequestPayload" element
     */
    swiftNetBusinessEnvelope.RequestPayloadType addNewRequestPayload();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static swiftNetBusinessEnvelope.RequestPayloadDocument newInstance() {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static swiftNetBusinessEnvelope.RequestPayloadDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (swiftNetBusinessEnvelope.RequestPayloadDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
