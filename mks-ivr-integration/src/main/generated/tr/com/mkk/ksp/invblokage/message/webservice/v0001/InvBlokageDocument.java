/*
 * An XML document type.
 * Localname: InvBlokage
 * Namespace: http://ksp.mkk.com.tr/invblokage/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.invblokage.message.webservice.v0001;


/**
 * A document containing one InvBlokage(@http://ksp.mkk.com.tr/invblokage/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public interface InvBlokageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvBlokageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("invblokagee955doctype");
    
    /**
     * Gets the "InvBlokage" element
     */
    tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage getInvBlokage();
    
    /**
     * Sets the "InvBlokage" element
     */
    void setInvBlokage(tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage invBlokage);
    
    /**
     * Appends and returns a new empty "InvBlokage" element
     */
    tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage addNewInvBlokage();
    
    /**
     * An XML InvBlokage(@http://ksp.mkk.com.tr/invblokage/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public interface InvBlokage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvBlokage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("invblokage2a79elemtype");
        
        /**
         * Gets the "Operations" element
         */
        tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations getOperations();
        
        /**
         * Sets the "Operations" element
         */
        void setOperations(tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations operations);
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations addNewOperations();
        
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/invblokage/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public interface Operations extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Operations.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("operationsc4d1elemtype");
            
            /**
             * Gets the "PutOrCancelBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutOrCancelBlockage getPutOrCancelBlockage();
            
            /**
             * True if has "PutOrCancelBlockage" element
             */
            boolean isSetPutOrCancelBlockage();
            
            /**
             * Sets the "PutOrCancelBlockage" element
             */
            void setPutOrCancelBlockage(tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutOrCancelBlockage putOrCancelBlockage);
            
            /**
             * Appends and returns a new empty "PutOrCancelBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutOrCancelBlockage addNewPutOrCancelBlockage();
            
            /**
             * Unsets the "PutOrCancelBlockage" element
             */
            void unsetPutOrCancelBlockage();
            
            /**
             * Gets the "PutAutoBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutAutoBlockage getPutAutoBlockage();
            
            /**
             * True if has "PutAutoBlockage" element
             */
            boolean isSetPutAutoBlockage();
            
            /**
             * Sets the "PutAutoBlockage" element
             */
            void setPutAutoBlockage(tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutAutoBlockage putAutoBlockage);
            
            /**
             * Appends and returns a new empty "PutAutoBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutAutoBlockage addNewPutAutoBlockage();
            
            /**
             * Unsets the "PutAutoBlockage" element
             */
            void unsetPutAutoBlockage();
            
            /**
             * Gets the "CancelAutoBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.CancelAutoBlockage getCancelAutoBlockage();
            
            /**
             * True if has "CancelAutoBlockage" element
             */
            boolean isSetCancelAutoBlockage();
            
            /**
             * Sets the "CancelAutoBlockage" element
             */
            void setCancelAutoBlockage(tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.CancelAutoBlockage cancelAutoBlockage);
            
            /**
             * Appends and returns a new empty "CancelAutoBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.CancelAutoBlockage addNewCancelAutoBlockage();
            
            /**
             * Unsets the "CancelAutoBlockage" element
             */
            void unsetCancelAutoBlockage();
            
            /**
             * Gets the "ListAutoBlockageOrders" element
             */
            tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.ListAutoBlockageOrders getListAutoBlockageOrders();
            
            /**
             * True if has "ListAutoBlockageOrders" element
             */
            boolean isSetListAutoBlockageOrders();
            
            /**
             * Sets the "ListAutoBlockageOrders" element
             */
            void setListAutoBlockageOrders(tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.ListAutoBlockageOrders listAutoBlockageOrders);
            
            /**
             * Appends and returns a new empty "ListAutoBlockageOrders" element
             */
            tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.ListAutoBlockageOrders addNewListAutoBlockageOrders();
            
            /**
             * Unsets the "ListAutoBlockageOrders" element
             */
            void unsetListAutoBlockageOrders();
            
            /**
             * An XML PutOrCancelBlockage(@http://ksp.mkk.com.tr/invblokage/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface PutOrCancelBlockage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PutOrCancelBlockage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("putorcancelblockage027belemtype");
                
                /**
                 * Gets the "InvsRegNo" element
                 */
                java.lang.String getInvsRegNo();
                
                /**
                 * Gets (as xml) the "InvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetInvsRegNo();
                
                /**
                 * Sets the "InvsRegNo" element
                 */
                void setInvsRegNo(java.lang.String invsRegNo);
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber invsRegNo);
                
                /**
                 * Gets the "InvsAccNo" element
                 */
                java.lang.String getInvsAccNo();
                
                /**
                 * Gets (as xml) the "InvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                
                /**
                 * True if has "InvsAccNo" element
                 */
                boolean isSetInvsAccNo();
                
                /**
                 * Sets the "InvsAccNo" element
                 */
                void setInvsAccNo(java.lang.String invsAccNo);
                
                /**
                 * Sets (as xml) the "InvsAccNo" element
                 */
                void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                
                /**
                 * Unsets the "InvsAccNo" element
                 */
                void unsetInvsAccNo();
                
                /**
                 * Gets the "BlockageClass" element
                 */
                java.lang.String getBlockageClass();
                
                /**
                 * Gets (as xml) the "BlockageClass" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass xgetBlockageClass();
                
                /**
                 * Sets the "BlockageClass" element
                 */
                void setBlockageClass(java.lang.String blockageClass);
                
                /**
                 * Sets (as xml) the "BlockageClass" element
                 */
                void xsetBlockageClass(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass blockageClass);
                
                /**
                 * Gets the "BlockageType" element
                 */
                java.lang.String getBlockageType();
                
                /**
                 * Gets (as xml) the "BlockageType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType xgetBlockageType();
                
                /**
                 * Sets the "BlockageType" element
                 */
                void setBlockageType(java.lang.String blockageType);
                
                /**
                 * Sets (as xml) the "BlockageType" element
                 */
                void xsetBlockageType(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType blockageType);
                
                /**
                 * Gets the "InstCode" element
                 */
                java.lang.String getInstCode();
                
                /**
                 * Gets (as xml) the "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                
                /**
                 * True if has "InstCode" element
                 */
                boolean isSetInstCode();
                
                /**
                 * Sets the "InstCode" element
                 */
                void setInstCode(java.lang.String instCode);
                
                /**
                 * Sets (as xml) the "InstCode" element
                 */
                void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                
                /**
                 * Unsets the "InstCode" element
                 */
                void unsetInstCode();
                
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
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                
                /**
                 * True if has "Amount" element
                 */
                boolean isSetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                
                /**
                 * Unsets the "Amount" element
                 */
                void unsetAmount();
                
                /**
                 * Gets the "SecurityType" element
                 */
                java.lang.String getSecurityType();
                
                /**
                 * Gets (as xml) the "SecurityType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityType xgetSecurityType();
                
                /**
                 * True if has "SecurityType" element
                 */
                boolean isSetSecurityType();
                
                /**
                 * Sets the "SecurityType" element
                 */
                void setSecurityType(java.lang.String securityType);
                
                /**
                 * Sets (as xml) the "SecurityType" element
                 */
                void xsetSecurityType(tr.com.mkk.ksp.common.message.v0005.SecurityType securityType);
                
                /**
                 * Unsets the "SecurityType" element
                 */
                void unsetSecurityType();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutOrCancelBlockage newInstance() {
                      return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutOrCancelBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutOrCancelBlockage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutOrCancelBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML PutAutoBlockage(@http://ksp.mkk.com.tr/invblokage/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface PutAutoBlockage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PutAutoBlockage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("putautoblockage62edelemtype");
                
                /**
                 * Gets the "InvsRegNo" element
                 */
                java.lang.String getInvsRegNo();
                
                /**
                 * Gets (as xml) the "InvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetInvsRegNo();
                
                /**
                 * Sets the "InvsRegNo" element
                 */
                void setInvsRegNo(java.lang.String invsRegNo);
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber invsRegNo);
                
                /**
                 * Gets the "BlockageClass" element
                 */
                java.lang.String getBlockageClass();
                
                /**
                 * Gets (as xml) the "BlockageClass" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass xgetBlockageClass();
                
                /**
                 * Sets the "BlockageClass" element
                 */
                void setBlockageClass(java.lang.String blockageClass);
                
                /**
                 * Sets (as xml) the "BlockageClass" element
                 */
                void xsetBlockageClass(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass blockageClass);
                
                /**
                 * Gets the "BlockageType" element
                 */
                java.lang.String getBlockageType();
                
                /**
                 * Gets (as xml) the "BlockageType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType xgetBlockageType();
                
                /**
                 * Sets the "BlockageType" element
                 */
                void setBlockageType(java.lang.String blockageType);
                
                /**
                 * Sets (as xml) the "BlockageType" element
                 */
                void xsetBlockageType(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType blockageType);
                
                /**
                 * Gets the "InstCode" element
                 */
                java.lang.String getInstCode();
                
                /**
                 * Gets (as xml) the "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                
                /**
                 * True if has "InstCode" element
                 */
                boolean isSetInstCode();
                
                /**
                 * Sets the "InstCode" element
                 */
                void setInstCode(java.lang.String instCode);
                
                /**
                 * Sets (as xml) the "InstCode" element
                 */
                void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                
                /**
                 * Unsets the "InstCode" element
                 */
                void unsetInstCode();
                
                /**
                 * Gets the "InvsAccNo" element
                 */
                java.lang.String getInvsAccNo();
                
                /**
                 * Gets (as xml) the "InvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                
                /**
                 * True if has "InvsAccNo" element
                 */
                boolean isSetInvsAccNo();
                
                /**
                 * Sets the "InvsAccNo" element
                 */
                void setInvsAccNo(java.lang.String invsAccNo);
                
                /**
                 * Sets (as xml) the "InvsAccNo" element
                 */
                void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                
                /**
                 * Unsets the "InvsAccNo" element
                 */
                void unsetInvsAccNo();
                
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
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                
                /**
                 * True if has "Amount" element
                 */
                boolean isSetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                
                /**
                 * Unsets the "Amount" element
                 */
                void unsetAmount();
                
                /**
                 * Gets the "BlockageStartDate" element
                 */
                java.lang.String getBlockageStartDate();
                
                /**
                 * Gets (as xml) the "BlockageStartDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetBlockageStartDate();
                
                /**
                 * Sets the "BlockageStartDate" element
                 */
                void setBlockageStartDate(java.lang.String blockageStartDate);
                
                /**
                 * Sets (as xml) the "BlockageStartDate" element
                 */
                void xsetBlockageStartDate(tr.com.mkk.ksp.common.message.v0005.DateType blockageStartDate);
                
                /**
                 * Gets the "BlockageEndDate" element
                 */
                java.lang.String getBlockageEndDate();
                
                /**
                 * Gets (as xml) the "BlockageEndDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetBlockageEndDate();
                
                /**
                 * Sets the "BlockageEndDate" element
                 */
                void setBlockageEndDate(java.lang.String blockageEndDate);
                
                /**
                 * Sets (as xml) the "BlockageEndDate" element
                 */
                void xsetBlockageEndDate(tr.com.mkk.ksp.common.message.v0005.DateType blockageEndDate);
                
                /**
                 * Gets the "SecurityType" element
                 */
                java.lang.String getSecurityType();
                
                /**
                 * Gets (as xml) the "SecurityType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityType xgetSecurityType();
                
                /**
                 * True if has "SecurityType" element
                 */
                boolean isSetSecurityType();
                
                /**
                 * Sets the "SecurityType" element
                 */
                void setSecurityType(java.lang.String securityType);
                
                /**
                 * Sets (as xml) the "SecurityType" element
                 */
                void xsetSecurityType(tr.com.mkk.ksp.common.message.v0005.SecurityType securityType);
                
                /**
                 * Unsets the "SecurityType" element
                 */
                void unsetSecurityType();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutAutoBlockage newInstance() {
                      return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutAutoBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutAutoBlockage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutAutoBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CancelAutoBlockage(@http://ksp.mkk.com.tr/invblokage/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface CancelAutoBlockage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelAutoBlockage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("cancelautoblockage0988elemtype");
                
                /**
                 * Gets the "RelatedMsgId" element
                 */
                java.math.BigInteger getRelatedMsgId();
                
                /**
                 * Gets (as xml) the "RelatedMsgId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId();
                
                /**
                 * Sets the "RelatedMsgId" element
                 */
                void setRelatedMsgId(java.math.BigInteger relatedMsgId);
                
                /**
                 * Sets (as xml) the "RelatedMsgId" element
                 */
                void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.CancelAutoBlockage newInstance() {
                      return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.CancelAutoBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.CancelAutoBlockage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.CancelAutoBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ListAutoBlockageOrders(@http://ksp.mkk.com.tr/invblokage/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface ListAutoBlockageOrders extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ListAutoBlockageOrders.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("listautoblockageorders0331elemtype");
                
                /**
                 * Gets the "InvsRegNo" element
                 */
                java.lang.String getInvsRegNo();
                
                /**
                 * Gets (as xml) the "InvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetInvsRegNo();
                
                /**
                 * Sets the "InvsRegNo" element
                 */
                void setInvsRegNo(java.lang.String invsRegNo);
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber invsRegNo);
                
                /**
                 * Gets the "BlockageType" element
                 */
                java.lang.String getBlockageType();
                
                /**
                 * Gets (as xml) the "BlockageType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType xgetBlockageType();
                
                /**
                 * True if has "BlockageType" element
                 */
                boolean isSetBlockageType();
                
                /**
                 * Sets the "BlockageType" element
                 */
                void setBlockageType(java.lang.String blockageType);
                
                /**
                 * Sets (as xml) the "BlockageType" element
                 */
                void xsetBlockageType(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType blockageType);
                
                /**
                 * Unsets the "BlockageType" element
                 */
                void unsetBlockageType();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.ListAutoBlockageOrders newInstance() {
                      return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.ListAutoBlockageOrders) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.ListAutoBlockageOrders newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.ListAutoBlockageOrders) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations newInstance() {
                  return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage newInstance() {
              return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument newInstance() {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
