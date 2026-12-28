/*
 * An XML document type.
 * Localname: RightUsing
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.webservice.v0001;


/**
 * A document containing one RightUsing(@http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public interface RightUsingDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightUsingDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("rightusing9d55doctype");
    
    /**
     * Gets the "RightUsing" element
     */
    tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing getRightUsing();
    
    /**
     * Sets the "RightUsing" element
     */
    void setRightUsing(tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing rightUsing);
    
    /**
     * Appends and returns a new empty "RightUsing" element
     */
    tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing addNewRightUsing();
    
    /**
     * An XML RightUsing(@http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public interface RightUsing extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightUsing.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("rightusing9bd9elemtype");
        
        /**
         * Gets the "Operations" element
         */
        tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations getOperations();
        
        /**
         * Sets the "Operations" element
         */
        void setOperations(tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations operations);
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations addNewOperations();
        
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public interface Operations extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Operations.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("operations3631elemtype");
            
            /**
             * Gets the "GetRightUsingInfo" element
             */
            tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo getGetRightUsingInfo();
            
            /**
             * Sets the "GetRightUsingInfo" element
             */
            void setGetRightUsingInfo(tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo getRightUsingInfo);
            
            /**
             * Appends and returns a new empty "GetRightUsingInfo" element
             */
            tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo addNewGetRightUsingInfo();
            
            /**
             * An XML GetRightUsingInfo(@http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetRightUsingInfo extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetRightUsingInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getrightusinginfo5809elemtype");
                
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
                    public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo newInstance() {
                      return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations newInstance() {
                  return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing newInstance() {
              return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
