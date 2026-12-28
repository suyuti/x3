/*
 * An XML document type.
 * Localname: GeneralAssembly
 * Namespace: http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005
 * Java type: tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005;


/**
 * A document containing one GeneralAssembly(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005) element.
 *
 * This is a complex type.
 */
public interface GeneralAssemblyDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GeneralAssemblyDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("generalassembly4490doctype");
    
    /**
     * Gets the "GeneralAssembly" element
     */
    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly getGeneralAssembly();
    
    /**
     * Sets the "GeneralAssembly" element
     */
    void setGeneralAssembly(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly generalAssembly);
    
    /**
     * Appends and returns a new empty "GeneralAssembly" element
     */
    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly addNewGeneralAssembly();
    
    /**
     * An XML GeneralAssembly(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
     *
     * This is a complex type.
     */
    public interface GeneralAssembly extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GeneralAssembly.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("generalassemblye416elemtype");
        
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
         * Gets the "GeneralAssemblyBody" element
         */
        tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody getGeneralAssemblyBody();
        
        /**
         * Sets the "GeneralAssemblyBody" element
         */
        void setGeneralAssemblyBody(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody generalAssemblyBody);
        
        /**
         * Appends and returns a new empty "GeneralAssemblyBody" element
         */
        tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody addNewGeneralAssemblyBody();
        
        /**
         * An XML GeneralAssemblyBody(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
         *
         * This is a complex type.
         */
        public interface GeneralAssemblyBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GeneralAssemblyBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("generalassemblybody5d9aelemtype");
            
            /**
             * Gets the "NewDate" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate getNewDate();
            
            /**
             * True if has "NewDate" element
             */
            boolean isSetNewDate();
            
            /**
             * Sets the "NewDate" element
             */
            void setNewDate(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate newDate);
            
            /**
             * Appends and returns a new empty "NewDate" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate addNewNewDate();
            
            /**
             * Unsets the "NewDate" element
             */
            void unsetNewDate();
            
            /**
             * Gets array of all "CancelDate" elements
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate[] getCancelDateArray();
            
            /**
             * Gets ith "CancelDate" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate getCancelDateArray(int i);
            
            /**
             * Returns number of "CancelDate" element
             */
            int sizeOfCancelDateArray();
            
            /**
             * Sets array of all "CancelDate" element
             */
            void setCancelDateArray(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate[] cancelDateArray);
            
            /**
             * Sets ith "CancelDate" element
             */
            void setCancelDateArray(int i, tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate cancelDate);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "CancelDate" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate insertNewCancelDate(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "CancelDate" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate addNewCancelDate();
            
            /**
             * Removes the ith "CancelDate" element
             */
            void removeCancelDate(int i);
            
            /**
             * Gets the "PutOrCancelBlockage" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage getPutOrCancelBlockage();
            
            /**
             * True if has "PutOrCancelBlockage" element
             */
            boolean isSetPutOrCancelBlockage();
            
            /**
             * Sets the "PutOrCancelBlockage" element
             */
            void setPutOrCancelBlockage(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage putOrCancelBlockage);
            
            /**
             * Appends and returns a new empty "PutOrCancelBlockage" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage addNewPutOrCancelBlockage();
            
            /**
             * Unsets the "PutOrCancelBlockage" element
             */
            void unsetPutOrCancelBlockage();
            
            /**
             * Gets array of all "NewTransfer" elements
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer[] getNewTransferArray();
            
            /**
             * Gets ith "NewTransfer" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer getNewTransferArray(int i);
            
            /**
             * Returns number of "NewTransfer" element
             */
            int sizeOfNewTransferArray();
            
            /**
             * Sets array of all "NewTransfer" element
             */
            void setNewTransferArray(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer[] newTransferArray);
            
            /**
             * Sets ith "NewTransfer" element
             */
            void setNewTransferArray(int i, tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer newTransfer);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "NewTransfer" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer insertNewNewTransfer(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "NewTransfer" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer addNewNewTransfer();
            
            /**
             * Removes the ith "NewTransfer" element
             */
            void removeNewTransfer(int i);
            
            /**
             * Gets array of all "CancelTransfer" elements
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer[] getCancelTransferArray();
            
            /**
             * Gets ith "CancelTransfer" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer getCancelTransferArray(int i);
            
            /**
             * Returns number of "CancelTransfer" element
             */
            int sizeOfCancelTransferArray();
            
            /**
             * Sets array of all "CancelTransfer" element
             */
            void setCancelTransferArray(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer[] cancelTransferArray);
            
            /**
             * Sets ith "CancelTransfer" element
             */
            void setCancelTransferArray(int i, tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer cancelTransfer);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "CancelTransfer" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer insertNewCancelTransfer(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "CancelTransfer" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer addNewCancelTransfer();
            
            /**
             * Removes the ith "CancelTransfer" element
             */
            void removeCancelTransfer(int i);
            
            /**
             * Gets the "GetInfo" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo getGetInfo();
            
            /**
             * True if has "GetInfo" element
             */
            boolean isSetGetInfo();
            
            /**
             * Sets the "GetInfo" element
             */
            void setGetInfo(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo getInfo);
            
            /**
             * Appends and returns a new empty "GetInfo" element
             */
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo addNewGetInfo();
            
            /**
             * Unsets the "GetInfo" element
             */
            void unsetGetInfo();
            
            /**
             * An XML NewDate(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public interface NewDate extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewDate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newdate6ca0elemtype");
                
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
                 * Gets the "IssuerInstCode" element
                 */
                java.lang.String getIssuerInstCode();
                
                /**
                 * Gets (as xml) the "IssuerInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerInstCode();
                
                /**
                 * Sets the "IssuerInstCode" element
                 */
                void setIssuerInstCode(java.lang.String issuerInstCode);
                
                /**
                 * Sets (as xml) the "IssuerInstCode" element
                 */
                void xsetIssuerInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerInstCode);
                
                /**
                 * Gets the "Date" element
                 */
                java.lang.String getDate();
                
                /**
                 * Gets (as xml) the "Date" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetDate();
                
                /**
                 * Sets the "Date" element
                 */
                void setDate(java.lang.String date);
                
                /**
                 * Sets (as xml) the "Date" element
                 */
                void xsetDate(tr.com.mkk.ksp.common.message.v0005.DateType date);
                
                /**
                 * Gets the "Time" element
                 */
                java.lang.String getTime();
                
                /**
                 * Gets (as xml) the "Time" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetTime();
                
                /**
                 * Sets the "Time" element
                 */
                void setTime(java.lang.String time);
                
                /**
                 * Sets (as xml) the "Time" element
                 */
                void xsetTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType time);
                
                /**
                 * Gets the "EndDate" element
                 */
                java.lang.String getEndDate();
                
                /**
                 * Gets (as xml) the "EndDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetEndDate();
                
                /**
                 * Sets the "EndDate" element
                 */
                void setEndDate(java.lang.String endDate);
                
                /**
                 * Sets (as xml) the "EndDate" element
                 */
                void xsetEndDate(tr.com.mkk.ksp.common.message.v0005.DateType endDate);
                
                /**
                 * Gets the "MakeBlockageStartDate" element
                 */
                java.lang.String getMakeBlockageStartDate();
                
                /**
                 * Gets (as xml) the "MakeBlockageStartDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetMakeBlockageStartDate();
                
                /**
                 * Sets the "MakeBlockageStartDate" element
                 */
                void setMakeBlockageStartDate(java.lang.String makeBlockageStartDate);
                
                /**
                 * Sets (as xml) the "MakeBlockageStartDate" element
                 */
                void xsetMakeBlockageStartDate(tr.com.mkk.ksp.common.message.v0005.DateType makeBlockageStartDate);
                
                /**
                 * Gets the "MakeBlockageStartTime" element
                 */
                java.lang.String getMakeBlockageStartTime();
                
                /**
                 * Gets (as xml) the "MakeBlockageStartTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetMakeBlockageStartTime();
                
                /**
                 * Sets the "MakeBlockageStartTime" element
                 */
                void setMakeBlockageStartTime(java.lang.String makeBlockageStartTime);
                
                /**
                 * Sets (as xml) the "MakeBlockageStartTime" element
                 */
                void xsetMakeBlockageStartTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType makeBlockageStartTime);
                
                /**
                 * Gets the "MakeBlockageEndDate" element
                 */
                java.lang.String getMakeBlockageEndDate();
                
                /**
                 * Gets (as xml) the "MakeBlockageEndDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetMakeBlockageEndDate();
                
                /**
                 * Sets the "MakeBlockageEndDate" element
                 */
                void setMakeBlockageEndDate(java.lang.String makeBlockageEndDate);
                
                /**
                 * Sets (as xml) the "MakeBlockageEndDate" element
                 */
                void xsetMakeBlockageEndDate(tr.com.mkk.ksp.common.message.v0005.DateType makeBlockageEndDate);
                
                /**
                 * Gets the "MakeBlockageEndTime" element
                 */
                java.lang.String getMakeBlockageEndTime();
                
                /**
                 * Gets (as xml) the "MakeBlockageEndTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetMakeBlockageEndTime();
                
                /**
                 * Sets the "MakeBlockageEndTime" element
                 */
                void setMakeBlockageEndTime(java.lang.String makeBlockageEndTime);
                
                /**
                 * Sets (as xml) the "MakeBlockageEndTime" element
                 */
                void xsetMakeBlockageEndTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType makeBlockageEndTime);
                
                /**
                 * Gets the "LiftBlockageEndDate" element
                 */
                java.lang.String getLiftBlockageEndDate();
                
                /**
                 * Gets (as xml) the "LiftBlockageEndDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetLiftBlockageEndDate();
                
                /**
                 * Sets the "LiftBlockageEndDate" element
                 */
                void setLiftBlockageEndDate(java.lang.String liftBlockageEndDate);
                
                /**
                 * Sets (as xml) the "LiftBlockageEndDate" element
                 */
                void xsetLiftBlockageEndDate(tr.com.mkk.ksp.common.message.v0005.DateType liftBlockageEndDate);
                
                /**
                 * Gets the "LiftBlockageEndTime" element
                 */
                java.lang.String getLiftBlockageEndTime();
                
                /**
                 * Gets (as xml) the "LiftBlockageEndTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetLiftBlockageEndTime();
                
                /**
                 * Sets the "LiftBlockageEndTime" element
                 */
                void setLiftBlockageEndTime(java.lang.String liftBlockageEndTime);
                
                /**
                 * Sets (as xml) the "LiftBlockageEndTime" element
                 */
                void xsetLiftBlockageEndTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType liftBlockageEndTime);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate newInstance() {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CancelDate(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public interface CancelDate extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelDate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("canceldate4116elemtype");
                
                /**
                 * Gets the "RefNo" element
                 */
                java.lang.String getRefNo();
                
                /**
                 * Gets (as xml) the "RefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType xgetRefNo();
                
                /**
                 * Sets the "RefNo" element
                 */
                void setRefNo(java.lang.String refNo);
                
                /**
                 * Sets (as xml) the "RefNo" element
                 */
                void xsetRefNo(tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType refNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate newInstance() {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML PutOrCancelBlockage(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public interface PutOrCancelBlockage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PutOrCancelBlockage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("putorcancelblockage3830elemtype");
                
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
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage newInstance() {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML NewTransfer(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public interface NewTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newtransferbcc3elemtype");
                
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
                 * Gets the "RcvInvsName" element
                 */
                java.lang.String getRcvInvsName();
                
                /**
                 * Gets (as xml) the "RcvInvsName" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsName();
                
                /**
                 * True if has "RcvInvsName" element
                 */
                boolean isSetRcvInvsName();
                
                /**
                 * Sets the "RcvInvsName" element
                 */
                void setRcvInvsName(java.lang.String rcvInvsName);
                
                /**
                 * Sets (as xml) the "RcvInvsName" element
                 */
                void xsetRcvInvsName(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsName);
                
                /**
                 * Unsets the "RcvInvsName" element
                 */
                void unsetRcvInvsName();
                
                /**
                 * Gets the "RcvInvsSurname" element
                 */
                java.lang.String getRcvInvsSurname();
                
                /**
                 * Gets (as xml) the "RcvInvsSurname" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsSurname();
                
                /**
                 * True if has "RcvInvsSurname" element
                 */
                boolean isSetRcvInvsSurname();
                
                /**
                 * Sets the "RcvInvsSurname" element
                 */
                void setRcvInvsSurname(java.lang.String rcvInvsSurname);
                
                /**
                 * Sets (as xml) the "RcvInvsSurname" element
                 */
                void xsetRcvInvsSurname(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsSurname);
                
                /**
                 * Unsets the "RcvInvsSurname" element
                 */
                void unsetRcvInvsSurname();
                
                /**
                 * Gets the "RcvInvsTitle" element
                 */
                java.lang.String getRcvInvsTitle();
                
                /**
                 * Gets (as xml) the "RcvInvsTitle" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetRcvInvsTitle();
                
                /**
                 * True if has "RcvInvsTitle" element
                 */
                boolean isSetRcvInvsTitle();
                
                /**
                 * Sets the "RcvInvsTitle" element
                 */
                void setRcvInvsTitle(java.lang.String rcvInvsTitle);
                
                /**
                 * Sets (as xml) the "RcvInvsTitle" element
                 */
                void xsetRcvInvsTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle rcvInvsTitle);
                
                /**
                 * Unsets the "RcvInvsTitle" element
                 */
                void unsetRcvInvsTitle();
                
                /**
                 * Gets the "InvsSubAccNo" element
                 */
                java.lang.String getInvsSubAccNo();
                
                /**
                 * Gets (as xml) the "InvsSubAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetInvsSubAccNo();
                
                /**
                 * Sets the "InvsSubAccNo" element
                 */
                void setInvsSubAccNo(java.lang.String invsSubAccNo);
                
                /**
                 * Sets (as xml) the "InvsSubAccNo" element
                 */
                void xsetInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode invsSubAccNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer newInstance() {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CancelTransfer(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public interface CancelTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("canceltransfer6639elemtype");
                
                /**
                 * Gets the "RefNo" element
                 */
                java.lang.String getRefNo();
                
                /**
                 * Gets (as xml) the "RefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType xgetRefNo();
                
                /**
                 * Sets the "RefNo" element
                 */
                void setRefNo(java.lang.String refNo);
                
                /**
                 * Sets (as xml) the "RefNo" element
                 */
                void xsetRefNo(tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType refNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer newInstance() {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML GetInfo(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public interface GetInfo extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("getinfo6e2aelemtype");
                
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
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo newInstance() {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody newInstance() {
                  return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly newInstance() {
              return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument newInstance() {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
