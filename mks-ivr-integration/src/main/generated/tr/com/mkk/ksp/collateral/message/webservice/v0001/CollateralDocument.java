/*
 * An XML document type.
 * Localname: Collateral
 * Namespace: http://ksp.mkk.com.tr/collateral/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.collateral.message.webservice.v0001;


/**
 * A document containing one Collateral(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public interface CollateralDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CollateralDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("collateralc715doctype");
    
    /**
     * Gets the "Collateral" element
     */
    tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral getCollateral();
    
    /**
     * Sets the "Collateral" element
     */
    void setCollateral(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral collateral);
    
    /**
     * Appends and returns a new empty "Collateral" element
     */
    tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral addNewCollateral();
    
    /**
     * An XML Collateral(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public interface Collateral extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Collateral.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("collateral3d08elemtype");
        
        /**
         * Gets the "Operations" element
         */
        tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations getOperations();
        
        /**
         * Sets the "Operations" element
         */
        void setOperations(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations operations);
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations addNewOperations();
        
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public interface Operations extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Operations.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("operationsd760elemtype");
            
            /**
             * Gets the "GetPledgeeLienorInfo" element
             */
            tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo getGetPledgeeLienorInfo();
            
            /**
             * Sets the "GetPledgeeLienorInfo" element
             */
            void setGetPledgeeLienorInfo(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo getPledgeeLienorInfo);
            
            /**
             * Appends and returns a new empty "GetPledgeeLienorInfo" element
             */
            tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo addNewGetPledgeeLienorInfo();
            
            /**
             * An XML GetPledgeeLienorInfo(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetPledgeeLienorInfo extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetPledgeeLienorInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getpledgeelienorinfo03a9elemtype");
                
                /**
                 * Gets the "Key" element
                 */
                tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key getKey();
                
                /**
                 * Sets the "Key" element
                 */
                void setKey(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key key);
                
                /**
                 * Appends and returns a new empty "Key" element
                 */
                tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key addNewKey();
                
                /**
                 * Gets the "TransactionType" element
                 */
                java.lang.String getTransactionType();
                
                /**
                 * Gets (as xml) the "TransactionType" element
                 */
                tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType xgetTransactionType();
                
                /**
                 * Sets the "TransactionType" element
                 */
                void setTransactionType(java.lang.String transactionType);
                
                /**
                 * Sets (as xml) the "TransactionType" element
                 */
                void xsetTransactionType(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType transactionType);
                
                /**
                 * An XML Key(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface Key extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Key.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("keyd75eelemtype");
                    
                    /**
                     * Gets the "ByAccountNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo getByAccountNo();
                    
                    /**
                     * True if has "ByAccountNo" element
                     */
                    boolean isSetByAccountNo();
                    
                    /**
                     * Sets the "ByAccountNo" element
                     */
                    void setByAccountNo(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo byAccountNo);
                    
                    /**
                     * Appends and returns a new empty "ByAccountNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo addNewByAccountNo();
                    
                    /**
                     * Unsets the "ByAccountNo" element
                     */
                    void unsetByAccountNo();
                    
                    /**
                     * Gets the "ByRegistryNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo getByRegistryNo();
                    
                    /**
                     * True if has "ByRegistryNo" element
                     */
                    boolean isSetByRegistryNo();
                    
                    /**
                     * Sets the "ByRegistryNo" element
                     */
                    void setByRegistryNo(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo byRegistryNo);
                    
                    /**
                     * Appends and returns a new empty "ByRegistryNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo addNewByRegistryNo();
                    
                    /**
                     * Unsets the "ByRegistryNo" element
                     */
                    void unsetByRegistryNo();
                    
                    /**
                     * An XML ByAccountNo(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
                     *
                     * This is a complex type.
                     */
                    public interface ByAccountNo extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ByAccountNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("byaccountno987belemtype");
                      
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
                       * Gets the "AccountNo" element
                       */
                      java.lang.String getAccountNo();
                      
                      /**
                       * Gets (as xml) the "AccountNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccountNo();
                      
                      /**
                       * Sets the "AccountNo" element
                       */
                      void setAccountNo(java.lang.String accountNo);
                      
                      /**
                       * Sets (as xml) the "AccountNo" element
                       */
                      void xsetAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accountNo);
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo newInstance() {
                          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML ByRegistryNo(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
                     *
                     * This is a complex type.
                     */
                    public interface ByRegistryNo extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ByRegistryNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("byregistryno39edelemtype");
                      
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
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo newInstance() {
                          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key newInstance() {
                        return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML TransactionType(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument$Collateral$Operations$GetPledgeeLienorInfo$TransactionType.
                 */
                public interface TransactionType extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("transactiontypecca5elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType newInstance() {
                        return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo newInstance() {
                      return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations newInstance() {
                  return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral newInstance() {
              return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument newInstance() {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
