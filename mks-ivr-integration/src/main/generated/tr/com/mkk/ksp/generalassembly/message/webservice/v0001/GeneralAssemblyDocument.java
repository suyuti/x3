/*
 * An XML document type.
 * Localname: GeneralAssembly
 * Namespace: http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.generalassembly.message.webservice.v0001;


/**
 * A document containing one GeneralAssembly(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public interface GeneralAssemblyDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GeneralAssemblyDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("generalassemblya13bdoctype");
    
    /**
     * Gets the "GeneralAssembly" element
     */
    tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly getGeneralAssembly();
    
    /**
     * Sets the "GeneralAssembly" element
     */
    void setGeneralAssembly(tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly generalAssembly);
    
    /**
     * Appends and returns a new empty "GeneralAssembly" element
     */
    tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly addNewGeneralAssembly();
    
    /**
     * An XML GeneralAssembly(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public interface GeneralAssembly extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GeneralAssembly.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("generalassemblye5f5elemtype");
        
        /**
         * Gets the "Operations" element
         */
        tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations getOperations();
        
        /**
         * Sets the "Operations" element
         */
        void setOperations(tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations operations);
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations addNewOperations();
        
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public interface Operations extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Operations.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("operations509delemtype");
            
            /**
             * Gets the "PutOrCancelBlockage" element
             */
            tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage getPutOrCancelBlockage();
            
            /**
             * True if has "PutOrCancelBlockage" element
             */
            boolean isSetPutOrCancelBlockage();
            
            /**
             * Sets the "PutOrCancelBlockage" element
             */
            void setPutOrCancelBlockage(tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage putOrCancelBlockage);
            
            /**
             * Appends and returns a new empty "PutOrCancelBlockage" element
             */
            tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage addNewPutOrCancelBlockage();
            
            /**
             * Unsets the "PutOrCancelBlockage" element
             */
            void unsetPutOrCancelBlockage();
            
            /**
             * Gets the "GetInfo" element
             */
            tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo getGetInfo();
            
            /**
             * True if has "GetInfo" element
             */
            boolean isSetGetInfo();
            
            /**
             * Sets the "GetInfo" element
             */
            void setGetInfo(tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo getInfo);
            
            /**
             * Appends and returns a new empty "GetInfo" element
             */
            tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo addNewGetInfo();
            
            /**
             * Unsets the "GetInfo" element
             */
            void unsetGetInfo();
            
            /**
             * An XML PutOrCancelBlockage(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface PutOrCancelBlockage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PutOrCancelBlockage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("putorcancelblockagec9b3elemtype");
                
                /**
                 * Gets the "RegistryNo" element
                 */
                java.lang.String getRegistryNo();
                
                /**
                 * Gets (as xml) the "RegistryNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo();
                
                /**
                 * Sets the "RegistryNo" element
                 */
                void setRegistryNo(java.lang.String registryNo);
                
                /**
                 * Sets (as xml) the "RegistryNo" element
                 */
                void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo);
                
                /**
                 * Gets the "ProcessType" element
                 */
                java.lang.String getProcessType();
                
                /**
                 * Gets (as xml) the "ProcessType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetProcessType();
                
                /**
                 * Sets the "ProcessType" element
                 */
                void setProcessType(java.lang.String processType);
                
                /**
                 * Sets (as xml) the "ProcessType" element
                 */
                void xsetProcessType(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode processType);
                
                /**
                 * Gets the "MemberCode" element
                 */
                java.lang.String getMemberCode();
                
                /**
                 * Gets (as xml) the "MemberCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMemberCode();
                
                /**
                 * Sets the "MemberCode" element
                 */
                void setMemberCode(java.lang.String memberCode);
                
                /**
                 * Sets (as xml) the "MemberCode" element
                 */
                void xsetMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode memberCode);
                
                /**
                 * Gets the "MemberAccountNo" element
                 */
                java.lang.String getMemberAccountNo();
                
                /**
                 * Gets (as xml) the "MemberAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo();
                
                /**
                 * Sets the "MemberAccountNo" element
                 */
                void setMemberAccountNo(java.lang.String memberAccountNo);
                
                /**
                 * Sets (as xml) the "MemberAccountNo" element
                 */
                void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo);
                
                /**
                 * Gets the "SubAccountCode" element
                 */
                java.lang.String getSubAccountCode();
                
                /**
                 * Gets (as xml) the "SubAccountCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccountCode();
                
                /**
                 * Sets the "SubAccountCode" element
                 */
                void setSubAccountCode(java.lang.String subAccountCode);
                
                /**
                 * Sets (as xml) the "SubAccountCode" element
                 */
                void xsetSubAccountCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccountCode);
                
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
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage newInstance() {
                      return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML GetInfo(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetInfo extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getinfo9d2delemtype");
                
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
                    public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo newInstance() {
                      return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations newInstance() {
                  return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly newInstance() {
              return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument newInstance() {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
