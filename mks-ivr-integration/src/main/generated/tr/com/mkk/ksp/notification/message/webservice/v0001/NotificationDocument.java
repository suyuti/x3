/*
 * An XML document type.
 * Localname: Notification
 * Namespace: http://ksp.mkk.com.tr/notification/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.webservice.v0001;


/**
 * A document containing one Notification(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public interface NotificationDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NotificationDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("notification3a15doctype");
    
    /**
     * Gets the "Notification" element
     */
    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification getNotification();
    
    /**
     * Sets the "Notification" element
     */
    void setNotification(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification notification);
    
    /**
     * Appends and returns a new empty "Notification" element
     */
    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification addNewNotification();
    
    /**
     * An XML Notification(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public interface Notification extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Notification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("notification013celemtype");
        
        /**
         * Gets the "Operations" element
         */
        tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations getOperations();
        
        /**
         * Sets the "Operations" element
         */
        void setOperations(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations operations);
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations addNewOperations();
        
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public interface Operations extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Operations.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("operations7994elemtype");
            
            /**
             * Gets the "GetProcessTypes" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes getGetProcessTypes();
            
            /**
             * True if has "GetProcessTypes" element
             */
            boolean isSetGetProcessTypes();
            
            /**
             * Sets the "GetProcessTypes" element
             */
            void setGetProcessTypes(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes getProcessTypes);
            
            /**
             * Appends and returns a new empty "GetProcessTypes" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes addNewGetProcessTypes();
            
            /**
             * Unsets the "GetProcessTypes" element
             */
            void unsetGetProcessTypes();
            
            /**
             * Gets the "GetProcessesOfProcessType" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType getGetProcessesOfProcessType();
            
            /**
             * True if has "GetProcessesOfProcessType" element
             */
            boolean isSetGetProcessesOfProcessType();
            
            /**
             * Sets the "GetProcessesOfProcessType" element
             */
            void setGetProcessesOfProcessType(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType getProcessesOfProcessType);
            
            /**
             * Appends and returns a new empty "GetProcessesOfProcessType" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType addNewGetProcessesOfProcessType();
            
            /**
             * Unsets the "GetProcessesOfProcessType" element
             */
            void unsetGetProcessesOfProcessType();
            
            /**
             * Gets array of all "CreateInvPreferences" elements
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences[] getCreateInvPreferencesArray();
            
            /**
             * Gets ith "CreateInvPreferences" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences getCreateInvPreferencesArray(int i);
            
            /**
             * Returns number of "CreateInvPreferences" element
             */
            int sizeOfCreateInvPreferencesArray();
            
            /**
             * Sets array of all "CreateInvPreferences" element
             */
            void setCreateInvPreferencesArray(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences[] createInvPreferencesArray);
            
            /**
             * Sets ith "CreateInvPreferences" element
             */
            void setCreateInvPreferencesArray(int i, tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences createInvPreferences);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "CreateInvPreferences" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences insertNewCreateInvPreferences(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "CreateInvPreferences" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences addNewCreateInvPreferences();
            
            /**
             * Removes the ith "CreateInvPreferences" element
             */
            void removeCreateInvPreferences(int i);
            
            /**
             * Gets the "ListInvPreferences" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences getListInvPreferences();
            
            /**
             * True if has "ListInvPreferences" element
             */
            boolean isSetListInvPreferences();
            
            /**
             * Sets the "ListInvPreferences" element
             */
            void setListInvPreferences(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences listInvPreferences);
            
            /**
             * Appends and returns a new empty "ListInvPreferences" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences addNewListInvPreferences();
            
            /**
             * Unsets the "ListInvPreferences" element
             */
            void unsetListInvPreferences();
            
            /**
             * Gets the "CancelInvPreference" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference getCancelInvPreference();
            
            /**
             * True if has "CancelInvPreference" element
             */
            boolean isSetCancelInvPreference();
            
            /**
             * Sets the "CancelInvPreference" element
             */
            void setCancelInvPreference(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference cancelInvPreference);
            
            /**
             * Appends and returns a new empty "CancelInvPreference" element
             */
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference addNewCancelInvPreference();
            
            /**
             * Unsets the "CancelInvPreference" element
             */
            void unsetCancelInvPreference();
            
            /**
             * An XML GetProcessTypes(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetProcessTypes extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetProcessTypes.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getprocesstypes13a0elemtype");
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes newInstance() {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML GetProcessesOfProcessType(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetProcessesOfProcessType extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetProcessesOfProcessType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getprocessesofprocesstype3b6belemtype");
                
                /**
                 * Gets the "ProcessTypeCode" element
                 */
                java.lang.String getProcessTypeCode();
                
                /**
                 * Gets (as xml) the "ProcessTypeCode" element
                 */
                org.apache.xmlbeans.XmlString xgetProcessTypeCode();
                
                /**
                 * Sets the "ProcessTypeCode" element
                 */
                void setProcessTypeCode(java.lang.String processTypeCode);
                
                /**
                 * Sets (as xml) the "ProcessTypeCode" element
                 */
                void xsetProcessTypeCode(org.apache.xmlbeans.XmlString processTypeCode);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType newInstance() {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CreateInvPreferences(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface CreateInvPreferences extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreateInvPreferences.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("createinvpreferences79b3elemtype");
                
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
                 * Gets the "LanguageCode" element
                 */
                java.lang.String getLanguageCode();
                
                /**
                 * Gets (as xml) the "LanguageCode" element
                 */
                org.apache.xmlbeans.XmlString xgetLanguageCode();
                
                /**
                 * Sets the "LanguageCode" element
                 */
                void setLanguageCode(java.lang.String languageCode);
                
                /**
                 * Sets (as xml) the "LanguageCode" element
                 */
                void xsetLanguageCode(org.apache.xmlbeans.XmlString languageCode);
                
                /**
                 * Gets the "Period" element
                 */
                java.lang.String getPeriod();
                
                /**
                 * Gets (as xml) the "Period" element
                 */
                org.apache.xmlbeans.XmlString xgetPeriod();
                
                /**
                 * Sets the "Period" element
                 */
                void setPeriod(java.lang.String period);
                
                /**
                 * Sets (as xml) the "Period" element
                 */
                void xsetPeriod(org.apache.xmlbeans.XmlString period);
                
                /**
                 * Gets the "TransferLimit" element
                 */
                java.math.BigDecimal getTransferLimit();
                
                /**
                 * Gets (as xml) the "TransferLimit" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetTransferLimit();
                
                /**
                 * True if has "TransferLimit" element
                 */
                boolean isSetTransferLimit();
                
                /**
                 * Sets the "TransferLimit" element
                 */
                void setTransferLimit(java.math.BigDecimal transferLimit);
                
                /**
                 * Sets (as xml) the "TransferLimit" element
                 */
                void xsetTransferLimit(tr.com.mkk.ksp.common.message.v0005.AmountType transferLimit);
                
                /**
                 * Unsets the "TransferLimit" element
                 */
                void unsetTransferLimit();
                
                /**
                 * Gets the "Channel" element
                 */
                java.lang.String getChannel();
                
                /**
                 * Gets (as xml) the "Channel" element
                 */
                org.apache.xmlbeans.XmlString xgetChannel();
                
                /**
                 * Sets the "Channel" element
                 */
                void setChannel(java.lang.String channel);
                
                /**
                 * Sets (as xml) the "Channel" element
                 */
                void xsetChannel(org.apache.xmlbeans.XmlString channel);
                
                /**
                 * Gets the "ChoiceType" element
                 */
                java.lang.String getChoiceType();
                
                /**
                 * Gets (as xml) the "ChoiceType" element
                 */
                org.apache.xmlbeans.XmlString xgetChoiceType();
                
                /**
                 * Sets the "ChoiceType" element
                 */
                void setChoiceType(java.lang.String choiceType);
                
                /**
                 * Sets (as xml) the "ChoiceType" element
                 */
                void xsetChoiceType(org.apache.xmlbeans.XmlString choiceType);
                
                /**
                 * Gets the "ChoiceCode" element
                 */
                java.lang.String getChoiceCode();
                
                /**
                 * Gets (as xml) the "ChoiceCode" element
                 */
                org.apache.xmlbeans.XmlString xgetChoiceCode();
                
                /**
                 * Sets the "ChoiceCode" element
                 */
                void setChoiceCode(java.lang.String choiceCode);
                
                /**
                 * Sets (as xml) the "ChoiceCode" element
                 */
                void xsetChoiceCode(org.apache.xmlbeans.XmlString choiceCode);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences newInstance() {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ListInvPreferences(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface ListInvPreferences extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ListInvPreferences.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("listinvpreferencesf9d5elemtype");
                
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
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences newInstance() {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CancelInvPreference(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface CancelInvPreference extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelInvPreference.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("cancelinvpreferenceab32elemtype");
                
                /**
                 * Gets the "PreferencesOid" element
                 */
                java.lang.String getPreferencesOid();
                
                /**
                 * Gets (as xml) the "PreferencesOid" element
                 */
                org.apache.xmlbeans.XmlString xgetPreferencesOid();
                
                /**
                 * Sets the "PreferencesOid" element
                 */
                void setPreferencesOid(java.lang.String preferencesOid);
                
                /**
                 * Sets (as xml) the "PreferencesOid" element
                 */
                void xsetPreferencesOid(org.apache.xmlbeans.XmlString preferencesOid);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference newInstance() {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations newInstance() {
                  return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification newInstance() {
              return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument newInstance() {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
