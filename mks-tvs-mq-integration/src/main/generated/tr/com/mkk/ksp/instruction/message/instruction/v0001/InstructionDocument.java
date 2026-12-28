/*
 * An XML document type.
 * Localname: Instruction
 * Namespace: http://ksp.mkk.com.tr/instruction/message/instruction/v0_001
 * Java type: tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.instruction.message.instruction.v0001;


/**
 * A document containing one Instruction(@http://ksp.mkk.com.tr/instruction/message/instruction/v0_001) element.
 *
 * This is a complex type.
 */
public interface InstructionDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InstructionDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("instruction9a6cdoctype");
    
    /**
     * Gets the "Instruction" element
     */
    tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction getInstruction();
    
    /**
     * Sets the "Instruction" element
     */
    void setInstruction(tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction instruction);
    
    /**
     * Appends and returns a new empty "Instruction" element
     */
    tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction addNewInstruction();
    
    /**
     * An XML Instruction(@http://ksp.mkk.com.tr/instruction/message/instruction/v0_001).
     *
     * This is a complex type.
     */
    public interface Instruction extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Instruction.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("instruction0152elemtype");
        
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
         * Gets the "InstructionBody" element
         */
        tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody getInstructionBody();
        
        /**
         * Sets the "InstructionBody" element
         */
        void setInstructionBody(tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody instructionBody);
        
        /**
         * Appends and returns a new empty "InstructionBody" element
         */
        tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody addNewInstructionBody();
        
        /**
         * An XML InstructionBody(@http://ksp.mkk.com.tr/instruction/message/instruction/v0_001).
         *
         * This is a complex type.
         */
        public interface InstructionBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InstructionBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("instructionbody5936elemtype");
            
            /**
             * Gets the "BalanceRequest" element
             */
            tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest getBalanceRequest();
            
            /**
             * Sets the "BalanceRequest" element
             */
            void setBalanceRequest(tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest balanceRequest);
            
            /**
             * Appends and returns a new empty "BalanceRequest" element
             */
            tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest addNewBalanceRequest();
            
            /**
             * An XML BalanceRequest(@http://ksp.mkk.com.tr/instruction/message/instruction/v0_001).
             *
             * This is a complex type.
             */
            public interface BalanceRequest extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BalanceRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("balancerequestef07elemtype");
                
                /**
                 * Gets the "BalanceDate" element
                 */
                java.lang.String getBalanceDate();
                
                /**
                 * Gets (as xml) the "BalanceDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetBalanceDate();
                
                /**
                 * Sets the "BalanceDate" element
                 */
                void setBalanceDate(java.lang.String balanceDate);
                
                /**
                 * Sets (as xml) the "BalanceDate" element
                 */
                void xsetBalanceDate(tr.com.mkk.ksp.common.message.v0005.DateType balanceDate);
                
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
                 * Gets the "InvestorAccountNo" element
                 */
                java.lang.String getInvestorAccountNo();
                
                /**
                 * Gets (as xml) the "InvestorAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvestorAccountNo();
                
                /**
                 * Sets the "InvestorAccountNo" element
                 */
                void setInvestorAccountNo(java.lang.String investorAccountNo);
                
                /**
                 * Sets (as xml) the "InvestorAccountNo" element
                 */
                void xsetInvestorAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber investorAccountNo);
                
                /**
                 * Gets the "SubAccount" element
                 */
                java.lang.String getSubAccount();
                
                /**
                 * Gets (as xml) the "SubAccount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccount();
                
                /**
                 * True if has "SubAccount" element
                 */
                boolean isSetSubAccount();
                
                /**
                 * Sets the "SubAccount" element
                 */
                void setSubAccount(java.lang.String subAccount);
                
                /**
                 * Sets (as xml) the "SubAccount" element
                 */
                void xsetSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccount);
                
                /**
                 * Unsets the "SubAccount" element
                 */
                void unsetSubAccount();
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * True if has "MIC" element
                 */
                boolean isSetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Unsets the "MIC" element
                 */
                void unsetMIC();
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * True if has "ISIN" element
                 */
                boolean isSetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Unsets the "ISIN" element
                 */
                void unsetISIN();
                
                /**
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * True if has "SecAddDef" element
                 */
                boolean isSetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Unsets the "SecAddDef" element
                 */
                void unsetSecAddDef();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest newInstance() {
                      return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody newInstance() {
                  return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction newInstance() {
              return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument newInstance() {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
