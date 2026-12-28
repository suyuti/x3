/*
 * An XML document type.
 * Localname: Header
 * Namespace: http://ksp.mkk.com.tr/common/message/HD/v0_005
 * Java type: tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.hd.v0005;


/**
 * A document containing one Header(@http://ksp.mkk.com.tr/common/message/HD/v0_005) element.
 *
 * This is a complex type.
 */
public interface HeaderDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(HeaderDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("header7e3cdoctype");
    
    /**
     * Gets the "Header" element
     */
    tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument.Header getHeader();
    
    /**
     * Sets the "Header" element
     */
    void setHeader(tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument.Header header);
    
    /**
     * Appends and returns a new empty "Header" element
     */
    tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument.Header addNewHeader();
    
    /**
     * An XML Header(@http://ksp.mkk.com.tr/common/message/HD/v0_005).
     *
     * This is a complex type.
     */
    public interface Header extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Header.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("header1485elemtype");
        
        /**
         * Gets the "Type" element
         */
        java.lang.String getType();
        
        /**
         * Gets (as xml) the "Type" element
         */
        tr.com.mkk.ksp.common.message.v0005.MessageTypeCode xgetType();
        
        /**
         * Sets the "Type" element
         */
        void setType(java.lang.String type);
        
        /**
         * Sets (as xml) the "Type" element
         */
        void xsetType(tr.com.mkk.ksp.common.message.v0005.MessageTypeCode type);
        
        /**
         * Gets the "Function" element
         */
        java.lang.String getFunction();
        
        /**
         * Gets (as xml) the "Function" element
         */
        tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetFunction();
        
        /**
         * Sets the "Function" element
         */
        void setFunction(java.lang.String function);
        
        /**
         * Sets (as xml) the "Function" element
         */
        void xsetFunction(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode function);
        
        /**
         * Gets the "Version" element
         */
        java.lang.String getVersion();
        
        /**
         * Gets (as xml) the "Version" element
         */
        tr.com.mkk.ksp.common.message.v0005.MessageVersionCode xgetVersion();
        
        /**
         * Sets the "Version" element
         */
        void setVersion(java.lang.String version);
        
        /**
         * Sets (as xml) the "Version" element
         */
        void xsetVersion(tr.com.mkk.ksp.common.message.v0005.MessageVersionCode version);
        
        /**
         * Gets the "PreperationDate" element
         */
        java.lang.String getPreperationDate();
        
        /**
         * Gets (as xml) the "PreperationDate" element
         */
        tr.com.mkk.ksp.common.message.v0005.DateType xgetPreperationDate();
        
        /**
         * Sets the "PreperationDate" element
         */
        void setPreperationDate(java.lang.String preperationDate);
        
        /**
         * Sets (as xml) the "PreperationDate" element
         */
        void xsetPreperationDate(tr.com.mkk.ksp.common.message.v0005.DateType preperationDate);
        
        /**
         * Gets the "Sender" element
         */
        java.lang.String getSender();
        
        /**
         * Gets (as xml) the "Sender" element
         */
        tr.com.mkk.ksp.common.message.v0005.UserType xgetSender();
        
        /**
         * Sets the "Sender" element
         */
        void setSender(java.lang.String sender);
        
        /**
         * Sets (as xml) the "Sender" element
         */
        void xsetSender(tr.com.mkk.ksp.common.message.v0005.UserType sender);
        
        /**
         * Gets the "SenderMember" element
         */
        java.lang.String getSenderMember();
        
        /**
         * Gets (as xml) the "SenderMember" element
         */
        tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSenderMember();
        
        /**
         * Sets the "SenderMember" element
         */
        void setSenderMember(java.lang.String senderMember);
        
        /**
         * Sets (as xml) the "SenderMember" element
         */
        void xsetSenderMember(tr.com.mkk.ksp.common.message.v0005.MemberCode senderMember);
        
        /**
         * Gets the "Receiver" element
         */
        java.lang.String getReceiver();
        
        /**
         * Gets (as xml) the "Receiver" element
         */
        tr.com.mkk.ksp.common.message.v0005.MemberCode xgetReceiver();
        
        /**
         * Sets the "Receiver" element
         */
        void setReceiver(java.lang.String receiver);
        
        /**
         * Sets (as xml) the "Receiver" element
         */
        void xsetReceiver(tr.com.mkk.ksp.common.message.v0005.MemberCode receiver);
        
        /**
         * Gets the "SenderReference" element
         */
        java.lang.String getSenderReference();
        
        /**
         * Gets (as xml) the "SenderReference" element
         */
        tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetSenderReference();
        
        /**
         * Sets the "SenderReference" element
         */
        void setSenderReference(java.lang.String senderReference);
        
        /**
         * Sets (as xml) the "SenderReference" element
         */
        void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType senderReference);
        
        /**
         * Gets the "Sign" element
         */
        java.lang.String getSign();
        
        /**
         * Gets (as xml) the "Sign" element
         */
        tr.com.mkk.ksp.common.message.v0005.MKKSignType xgetSign();
        
        /**
         * True if has "Sign" element
         */
        boolean isSetSign();
        
        /**
         * Sets the "Sign" element
         */
        void setSign(java.lang.String sign);
        
        /**
         * Sets (as xml) the "Sign" element
         */
        void xsetSign(tr.com.mkk.ksp.common.message.v0005.MKKSignType sign);
        
        /**
         * Unsets the "Sign" element
         */
        void unsetSign();
        
        /**
         * Gets the "Password" element
         */
        java.lang.String getPassword();
        
        /**
         * Gets (as xml) the "Password" element
         */
        tr.com.mkk.ksp.common.message.v0005.Password xgetPassword();
        
        /**
         * True if has "Password" element
         */
        boolean isSetPassword();
        
        /**
         * Sets the "Password" element
         */
        void setPassword(java.lang.String password);
        
        /**
         * Sets (as xml) the "Password" element
         */
        void xsetPassword(tr.com.mkk.ksp.common.message.v0005.Password password);
        
        /**
         * Unsets the "Password" element
         */
        void unsetPassword();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument.Header newInstance() {
              return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument.Header) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument.Header newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument.Header) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument newInstance() {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.hd.v0005.HeaderDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
