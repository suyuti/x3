/*
 * An XML document type.
 * Localname: Ususfruct
 * Namespace: http://ksp.mkk.com.tr/securities/message/usufruct/v0_005
 * Java type: tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.securities.message.usufruct.v0005;


/**
 * A document containing one Ususfruct(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005) element.
 *
 * This is a complex type.
 */
public interface UsusfructDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UsusfructDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("ususfruct5b89doctype");
    
    /**
     * Gets the "Ususfruct" element
     */
    tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct getUsusfruct();
    
    /**
     * Sets the "Ususfruct" element
     */
    void setUsusfruct(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct ususfruct);
    
    /**
     * Appends and returns a new empty "Ususfruct" element
     */
    tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct addNewUsusfruct();
    
    /**
     * An XML Ususfruct(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
     *
     * This is a complex type.
     */
    public interface Ususfruct extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Ususfruct.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("ususfruct005felemtype");
        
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
         * Gets the "UsusfructBody" element
         */
        tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody getUsusfructBody();
        
        /**
         * Sets the "UsusfructBody" element
         */
        void setUsusfructBody(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody ususfructBody);
        
        /**
         * Appends and returns a new empty "UsusfructBody" element
         */
        tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody addNewUsusfructBody();
        
        /**
         * An XML UsusfructBody(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
         *
         * This is a complex type.
         */
        public interface UsusfructBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UsusfructBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("ususfructbody35b3elemtype");
            
            /**
             * Gets the "CancelUsusfruct" element
             */
            tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct getCancelUsusfruct();
            
            /**
             * True if has "CancelUsusfruct" element
             */
            boolean isSetCancelUsusfruct();
            
            /**
             * Sets the "CancelUsusfruct" element
             */
            void setCancelUsusfruct(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct cancelUsusfruct);
            
            /**
             * Appends and returns a new empty "CancelUsusfruct" element
             */
            tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct addNewCancelUsusfruct();
            
            /**
             * Unsets the "CancelUsusfruct" element
             */
            void unsetCancelUsusfruct();
            
            /**
             * Gets the "NewUsusfruct" element
             */
            tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct getNewUsusfruct();
            
            /**
             * True if has "NewUsusfruct" element
             */
            boolean isSetNewUsusfruct();
            
            /**
             * Sets the "NewUsusfruct" element
             */
            void setNewUsusfruct(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct newUsusfruct);
            
            /**
             * Appends and returns a new empty "NewUsusfruct" element
             */
            tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct addNewNewUsusfruct();
            
            /**
             * Unsets the "NewUsusfruct" element
             */
            void unsetNewUsusfruct();
            
            /**
             * An XML CancelUsusfruct(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
             *
             * This is a complex type.
             */
            public interface CancelUsusfruct extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelUsusfruct.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cancelususfructf5a3elemtype");
                
                /**
                 * Gets the "InstCode" element
                 */
                java.lang.String getInstCode();
                
                /**
                 * Gets (as xml) the "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                
                /**
                 * Sets the "InstCode" element
                 */
                void setInstCode(java.lang.String instCode);
                
                /**
                 * Sets (as xml) the "InstCode" element
                 */
                void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                
                /**
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
                /**
                 * Gets the "InvsAccNo" element
                 */
                java.lang.String getInvsAccNo();
                
                /**
                 * Gets (as xml) the "InvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                
                /**
                 * Sets the "InvsAccNo" element
                 */
                void setInvsAccNo(java.lang.String invsAccNo);
                
                /**
                 * Sets (as xml) the "InvsAccNo" element
                 */
                void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                
                /**
                 * Gets the "Extent" element
                 */
                java.lang.String getExtent();
                
                /**
                 * Gets (as xml) the "Extent" element
                 */
                tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType xgetExtent();
                
                /**
                 * Sets the "Extent" element
                 */
                void setExtent(java.lang.String extent);
                
                /**
                 * Sets (as xml) the "Extent" element
                 */
                void xsetExtent(tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType extent);
                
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
                    public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct newInstance() {
                      return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML NewUsusfruct(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
             *
             * This is a complex type.
             */
            public interface NewUsusfruct extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewUsusfruct.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newususfructf2d9elemtype");
                
                /**
                 * Gets the "InstCode" element
                 */
                java.lang.String getInstCode();
                
                /**
                 * Gets (as xml) the "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                
                /**
                 * Sets the "InstCode" element
                 */
                void setInstCode(java.lang.String instCode);
                
                /**
                 * Sets (as xml) the "InstCode" element
                 */
                void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                
                /**
                 * Gets the "InvsAccNo" element
                 */
                java.lang.String getInvsAccNo();
                
                /**
                 * Gets (as xml) the "InvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                
                /**
                 * Sets the "InvsAccNo" element
                 */
                void setInvsAccNo(java.lang.String invsAccNo);
                
                /**
                 * Sets (as xml) the "InvsAccNo" element
                 */
                void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                
                /**
                 * Gets the "Extent" element
                 */
                java.lang.String getExtent();
                
                /**
                 * Gets (as xml) the "Extent" element
                 */
                tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType xgetExtent();
                
                /**
                 * Sets the "Extent" element
                 */
                void setExtent(java.lang.String extent);
                
                /**
                 * Sets (as xml) the "Extent" element
                 */
                void xsetExtent(tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType extent);
                
                /**
                 * Gets the "Maturity" element
                 */
                java.lang.String getMaturity();
                
                /**
                 * Gets (as xml) the "Maturity" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturity();
                
                /**
                 * True if has "Maturity" element
                 */
                boolean isSetMaturity();
                
                /**
                 * Sets the "Maturity" element
                 */
                void setMaturity(java.lang.String maturity);
                
                /**
                 * Sets (as xml) the "Maturity" element
                 */
                void xsetMaturity(tr.com.mkk.ksp.common.message.v0005.DateType maturity);
                
                /**
                 * Unsets the "Maturity" element
                 */
                void unsetMaturity();
                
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
                 * Gets the "UsusfructInstCode" element
                 */
                java.lang.String getUsusfructInstCode();
                
                /**
                 * Gets (as xml) the "UsusfructInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetUsusfructInstCode();
                
                /**
                 * Sets the "UsusfructInstCode" element
                 */
                void setUsusfructInstCode(java.lang.String ususfructInstCode);
                
                /**
                 * Sets (as xml) the "UsusfructInstCode" element
                 */
                void xsetUsusfructInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode ususfructInstCode);
                
                /**
                 * Gets the "UsusfructInvsAccNo" element
                 */
                java.lang.String getUsusfructInvsAccNo();
                
                /**
                 * Gets (as xml) the "UsusfructInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetUsusfructInvsAccNo();
                
                /**
                 * Sets the "UsusfructInvsAccNo" element
                 */
                void setUsusfructInvsAccNo(java.lang.String ususfructInvsAccNo);
                
                /**
                 * Sets (as xml) the "UsusfructInvsAccNo" element
                 */
                void xsetUsusfructInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber ususfructInvsAccNo);
                
                /**
                 * Gets array of all "Owner" elements
                 */
                tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner[] getOwnerArray();
                
                /**
                 * Gets ith "Owner" element
                 */
                tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner getOwnerArray(int i);
                
                /**
                 * Returns number of "Owner" element
                 */
                int sizeOfOwnerArray();
                
                /**
                 * Sets array of all "Owner" element
                 */
                void setOwnerArray(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner[] ownerArray);
                
                /**
                 * Sets ith "Owner" element
                 */
                void setOwnerArray(int i, tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner owner);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "Owner" element
                 */
                tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner insertNewOwner(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "Owner" element
                 */
                tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner addNewOwner();
                
                /**
                 * Removes the ith "Owner" element
                 */
                void removeOwner(int i);
                
                /**
                 * An XML Owner(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface Owner extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Owner.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("owner79d8elemtype");
                    
                    /**
                     * Gets the "InvsRegNo" element
                     */
                    java.lang.String getInvsRegNo();
                    
                    /**
                     * Gets (as xml) the "InvsRegNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetInvsRegNo();
                    
                    /**
                     * Sets the "InvsRegNo" element
                     */
                    void setInvsRegNo(java.lang.String invsRegNo);
                    
                    /**
                     * Sets (as xml) the "InvsRegNo" element
                     */
                    void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber invsRegNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner newInstance() {
                        return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct newInstance() {
                      return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody newInstance() {
                  return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct newInstance() {
              return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument newInstance() {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
