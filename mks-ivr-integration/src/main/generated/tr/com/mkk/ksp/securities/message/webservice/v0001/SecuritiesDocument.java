/*
 * An XML document type.
 * Localname: Securities
 * Namespace: http://ksp.mkk.com.tr/securities/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.securities.message.webservice.v0001;


/**
 * A document containing one Securities(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public interface SecuritiesDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("securitiesfff5doctype");
    
    /**
     * Gets the "Securities" element
     */
    tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities getSecurities();
    
    /**
     * Sets the "Securities" element
     */
    void setSecurities(tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities securities);
    
    /**
     * Appends and returns a new empty "Securities" element
     */
    tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities addNewSecurities();
    
    /**
     * An XML Securities(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public interface Securities extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Securities.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("securities748felemtype");
        
        /**
         * Gets the "Operations" element
         */
        tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations getOperations();
        
        /**
         * Sets the "Operations" element
         */
        void setOperations(tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations operations);
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations addNewOperations();
        
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public interface Operations extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Operations.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("operations0ee7elemtype");
            
            /**
             * Gets the "GetInfo" element
             */
            tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo getGetInfo();
            
            /**
             * True if has "GetInfo" element
             */
            boolean isSetGetInfo();
            
            /**
             * Sets the "GetInfo" element
             */
            void setGetInfo(tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo getInfo);
            
            /**
             * Appends and returns a new empty "GetInfo" element
             */
            tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo addNewGetInfo();
            
            /**
             * Unsets the "GetInfo" element
             */
            void unsetGetInfo();
            
            /**
             * Gets the "GetAddress" element
             */
            tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress getGetAddress();
            
            /**
             * True if has "GetAddress" element
             */
            boolean isSetGetAddress();
            
            /**
             * Sets the "GetAddress" element
             */
            void setGetAddress(tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress getAddress);
            
            /**
             * Appends and returns a new empty "GetAddress" element
             */
            tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress addNewGetAddress();
            
            /**
             * Unsets the "GetAddress" element
             */
            void unsetGetAddress();
            
            /**
             * An XML GetInfo(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetInfo extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getinfo3457elemtype");
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo newInstance() {
                      return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML GetAddress(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetAddress extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetAddress.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getaddressfee1elemtype");
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress newInstance() {
                      return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations newInstance() {
                  return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities newInstance() {
              return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument newInstance() {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
