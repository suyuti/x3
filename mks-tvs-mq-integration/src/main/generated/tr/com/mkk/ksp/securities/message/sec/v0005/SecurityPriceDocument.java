/*
 * An XML document type.
 * Localname: SecurityPrice
 * Namespace: http://ksp.mkk.com.tr/securities/message/SEC/v0_005
 * Java type: tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.securities.message.sec.v0005;


/**
 * A document containing one SecurityPrice(@http://ksp.mkk.com.tr/securities/message/SEC/v0_005) element.
 *
 * This is a complex type.
 */
public interface SecurityPriceDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityPriceDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitypriced50cdoctype");
    
    /**
     * Gets the "SecurityPrice" element
     */
    tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice getSecurityPrice();
    
    /**
     * Sets the "SecurityPrice" element
     */
    void setSecurityPrice(tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice securityPrice);
    
    /**
     * Appends and returns a new empty "SecurityPrice" element
     */
    tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice addNewSecurityPrice();
    
    /**
     * An XML SecurityPrice(@http://ksp.mkk.com.tr/securities/message/SEC/v0_005).
     *
     * This is a complex type.
     */
    public interface SecurityPrice extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityPrice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securityprice3ac1elemtype");
        
        /**
         * Gets the "RootMsg" element
         */
        tr.com.mkk.ksp.common.message.v0005.AbstractMessageType getRootMsg();
        
        /**
         * Sets the "RootMsg" element
         */
        void setRootMsg(tr.com.mkk.ksp.common.message.v0005.AbstractMessageType rootMsg);
        
        /**
         * Appends and returns a new empty "RootMsg" element
         */
        tr.com.mkk.ksp.common.message.v0005.AbstractMessageType addNewRootMsg();
        
        /**
         * Gets the "SecurityPriceBody" element
         */
        tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody getSecurityPriceBody();
        
        /**
         * Sets the "SecurityPriceBody" element
         */
        void setSecurityPriceBody(tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody securityPriceBody);
        
        /**
         * Appends and returns a new empty "SecurityPriceBody" element
         */
        tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody addNewSecurityPriceBody();
        
        /**
         * An XML SecurityPriceBody(@http://ksp.mkk.com.tr/securities/message/SEC/v0_005).
         *
         * This is a complex type.
         */
        public interface SecurityPriceBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityPriceBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitypricebody7eb8elemtype");
            
            /**
             * Gets the "StockPriceDate" element
             */
            java.lang.String getStockPriceDate();
            
            /**
             * Gets (as xml) the "StockPriceDate" element
             */
            tr.com.mkk.ksp.common.message.v0005.DateType xgetStockPriceDate();
            
            /**
             * Sets the "StockPriceDate" element
             */
            void setStockPriceDate(java.lang.String stockPriceDate);
            
            /**
             * Sets (as xml) the "StockPriceDate" element
             */
            void xsetStockPriceDate(tr.com.mkk.ksp.common.message.v0005.DateType stockPriceDate);
            
            /**
             * Gets array of all "SecurityPriceOrder" elements
             */
            tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder[] getSecurityPriceOrderArray();
            
            /**
             * Gets ith "SecurityPriceOrder" element
             */
            tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder getSecurityPriceOrderArray(int i);
            
            /**
             * Returns number of "SecurityPriceOrder" element
             */
            int sizeOfSecurityPriceOrderArray();
            
            /**
             * Sets array of all "SecurityPriceOrder" element
             */
            void setSecurityPriceOrderArray(tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder[] securityPriceOrderArray);
            
            /**
             * Sets ith "SecurityPriceOrder" element
             */
            void setSecurityPriceOrderArray(int i, tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder securityPriceOrder);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "SecurityPriceOrder" element
             */
            tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder insertNewSecurityPriceOrder(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "SecurityPriceOrder" element
             */
            tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder addNewSecurityPriceOrder();
            
            /**
             * Removes the ith "SecurityPriceOrder" element
             */
            void removeSecurityPriceOrder(int i);
            
            /**
             * An XML SecurityPriceOrder(@http://ksp.mkk.com.tr/securities/message/SEC/v0_005).
             *
             * This is a complex type.
             */
            public interface SecurityPriceOrder extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityPriceOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitypriceorder5f59elemtype");
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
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
                 * Gets the "CurrencyCode" element
                 */
                java.lang.String getCurrencyCode();
                
                /**
                 * Gets (as xml) the "CurrencyCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrencyCode();
                
                /**
                 * Sets the "CurrencyCode" element
                 */
                void setCurrencyCode(java.lang.String currencyCode);
                
                /**
                 * Sets (as xml) the "CurrencyCode" element
                 */
                void xsetCurrencyCode(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currencyCode);
                
                /**
                 * Gets the "FirstSessionPrice" element
                 */
                java.math.BigDecimal getFirstSessionPrice();
                
                /**
                 * Gets (as xml) the "FirstSessionPrice" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetFirstSessionPrice();
                
                /**
                 * True if has "FirstSessionPrice" element
                 */
                boolean isSetFirstSessionPrice();
                
                /**
                 * Sets the "FirstSessionPrice" element
                 */
                void setFirstSessionPrice(java.math.BigDecimal firstSessionPrice);
                
                /**
                 * Sets (as xml) the "FirstSessionPrice" element
                 */
                void xsetFirstSessionPrice(tr.com.mkk.ksp.common.message.v0005.AmountType firstSessionPrice);
                
                /**
                 * Unsets the "FirstSessionPrice" element
                 */
                void unsetFirstSessionPrice();
                
                /**
                 * Gets the "SecondSessionPrice" element
                 */
                java.math.BigDecimal getSecondSessionPrice();
                
                /**
                 * Gets (as xml) the "SecondSessionPrice" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetSecondSessionPrice();
                
                /**
                 * Sets the "SecondSessionPrice" element
                 */
                void setSecondSessionPrice(java.math.BigDecimal secondSessionPrice);
                
                /**
                 * Sets (as xml) the "SecondSessionPrice" element
                 */
                void xsetSecondSessionPrice(tr.com.mkk.ksp.common.message.v0005.AmountType secondSessionPrice);
                
                /**
                 * Gets the "WeightedPrice" element
                 */
                java.math.BigDecimal getWeightedPrice();
                
                /**
                 * Gets (as xml) the "WeightedPrice" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetWeightedPrice();
                
                /**
                 * True if has "WeightedPrice" element
                 */
                boolean isSetWeightedPrice();
                
                /**
                 * Sets the "WeightedPrice" element
                 */
                void setWeightedPrice(java.math.BigDecimal weightedPrice);
                
                /**
                 * Sets (as xml) the "WeightedPrice" element
                 */
                void xsetWeightedPrice(tr.com.mkk.ksp.common.message.v0005.AmountType weightedPrice);
                
                /**
                 * Unsets the "WeightedPrice" element
                 */
                void unsetWeightedPrice();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder newInstance() {
                      return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody newInstance() {
                  return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice newInstance() {
              return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument newInstance() {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
