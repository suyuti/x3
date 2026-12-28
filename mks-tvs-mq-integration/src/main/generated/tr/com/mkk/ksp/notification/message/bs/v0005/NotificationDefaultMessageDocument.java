/*
 * An XML document type.
 * Localname: NotificationDefaultMessage
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.v0005;


/**
 * A document containing one NotificationDefaultMessage(@http://ksp.mkk.com.tr/notification/message/BS/v0_005) element.
 *
 * This is a complex type.
 */
public interface NotificationDefaultMessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NotificationDefaultMessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("notificationdefaultmessage53c3doctype");
    
    /**
     * Gets the "NotificationDefaultMessage" element
     */
    tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage getNotificationDefaultMessage();
    
    /**
     * Sets the "NotificationDefaultMessage" element
     */
    void setNotificationDefaultMessage(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage notificationDefaultMessage);
    
    /**
     * Appends and returns a new empty "NotificationDefaultMessage" element
     */
    tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage addNewNotificationDefaultMessage();
    
    /**
     * An XML NotificationDefaultMessage(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
     *
     * This is a complex type.
     */
    public interface NotificationDefaultMessage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NotificationDefaultMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("notificationdefaultmessage7d90elemtype");
        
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
         * Gets the "ConfirmationBody" element
         */
        tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody getConfirmationBody();
        
        /**
         * True if has "ConfirmationBody" element
         */
        boolean isSetConfirmationBody();
        
        /**
         * Sets the "ConfirmationBody" element
         */
        void setConfirmationBody(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody confirmationBody);
        
        /**
         * Appends and returns a new empty "ConfirmationBody" element
         */
        tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody addNewConfirmationBody();
        
        /**
         * Unsets the "ConfirmationBody" element
         */
        void unsetConfirmationBody();
        
        /**
         * Gets the "NotificationDefaultBody" element
         */
        tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody getNotificationDefaultBody();
        
        /**
         * True if has "NotificationDefaultBody" element
         */
        boolean isSetNotificationDefaultBody();
        
        /**
         * Sets the "NotificationDefaultBody" element
         */
        void setNotificationDefaultBody(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody notificationDefaultBody);
        
        /**
         * Appends and returns a new empty "NotificationDefaultBody" element
         */
        tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody addNewNotificationDefaultBody();
        
        /**
         * Unsets the "NotificationDefaultBody" element
         */
        void unsetNotificationDefaultBody();
        
        /**
         * Gets the "MemberTestMessage" element
         */
        tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage getMemberTestMessage();
        
        /**
         * True if has "MemberTestMessage" element
         */
        boolean isSetMemberTestMessage();
        
        /**
         * Sets the "MemberTestMessage" element
         */
        void setMemberTestMessage(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage memberTestMessage);
        
        /**
         * Appends and returns a new empty "MemberTestMessage" element
         */
        tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage addNewMemberTestMessage();
        
        /**
         * Unsets the "MemberTestMessage" element
         */
        void unsetMemberTestMessage();
        
        /**
         * An XML ConfirmationBody(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
         *
         * This is a complex type.
         */
        public interface ConfirmationBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmationBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("confirmationbody20fdelemtype");
            
            /**
             * Gets array of all "ConfirmationDetails" elements
             */
            tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails[] getConfirmationDetailsArray();
            
            /**
             * Gets ith "ConfirmationDetails" element
             */
            tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails getConfirmationDetailsArray(int i);
            
            /**
             * Returns number of "ConfirmationDetails" element
             */
            int sizeOfConfirmationDetailsArray();
            
            /**
             * Sets array of all "ConfirmationDetails" element
             */
            void setConfirmationDetailsArray(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails[] confirmationDetailsArray);
            
            /**
             * Sets ith "ConfirmationDetails" element
             */
            void setConfirmationDetailsArray(int i, tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails confirmationDetails);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ConfirmationDetails" element
             */
            tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails insertNewConfirmationDetails(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ConfirmationDetails" element
             */
            tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails addNewConfirmationDetails();
            
            /**
             * Removes the ith "ConfirmationDetails" element
             */
            void removeConfirmationDetails(int i);
            
            /**
             * An XML ConfirmationDetails(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
             *
             * This is a complex type.
             */
            public interface ConfirmationDetails extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmationDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("confirmationdetails9f56elemtype");
                
                /**
                 * Gets the "MKKSenderReference" element
                 */
                java.lang.String getMKKSenderReference();
                
                /**
                 * Gets (as xml) the "MKKSenderReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetMKKSenderReference();
                
                /**
                 * Sets the "MKKSenderReference" element
                 */
                void setMKKSenderReference(java.lang.String mkkSenderReference);
                
                /**
                 * Sets (as xml) the "MKKSenderReference" element
                 */
                void xsetMKKSenderReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType mkkSenderReference);
                
                /**
                 * Gets the "ErrorCode" element
                 */
                java.lang.String getErrorCode();
                
                /**
                 * Gets (as xml) the "ErrorCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetErrorCode();
                
                /**
                 * Sets the "ErrorCode" element
                 */
                void setErrorCode(java.lang.String errorCode);
                
                /**
                 * Sets (as xml) the "ErrorCode" element
                 */
                void xsetErrorCode(tr.com.mkk.ksp.common.message.v0005.ErrorCode errorCode);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails newInstance() {
                      return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML NotificationDefaultBody(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
         *
         * This is a complex type.
         */
        public interface NotificationDefaultBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NotificationDefaultBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("notificationdefaultbody1b2celemtype");
            
            /**
             * Gets the "UserCode" element
             */
            java.lang.String getUserCode();
            
            /**
             * Gets (as xml) the "UserCode" element
             */
            org.apache.xmlbeans.XmlString xgetUserCode();
            
            /**
             * Sets the "UserCode" element
             */
            void setUserCode(java.lang.String userCode);
            
            /**
             * Sets (as xml) the "UserCode" element
             */
            void xsetUserCode(org.apache.xmlbeans.XmlString userCode);
            
            /**
             * Gets the "MbrCode" element
             */
            java.lang.String getMbrCode();
            
            /**
             * Gets (as xml) the "MbrCode" element
             */
            tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMbrCode();
            
            /**
             * Sets the "MbrCode" element
             */
            void setMbrCode(java.lang.String mbrCode);
            
            /**
             * Sets (as xml) the "MbrCode" element
             */
            void xsetMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode mbrCode);
            
            /**
             * Gets the "SenderReference" element
             */
            java.lang.String getSenderReference();
            
            /**
             * Gets (as xml) the "SenderReference" element
             */
            tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetSenderReference();
            
            /**
             * True if has "SenderReference" element
             */
            boolean isSetSenderReference();
            
            /**
             * Sets the "SenderReference" element
             */
            void setSenderReference(java.lang.String senderReference);
            
            /**
             * Sets (as xml) the "SenderReference" element
             */
            void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType senderReference);
            
            /**
             * Unsets the "SenderReference" element
             */
            void unsetSenderReference();
            
            /**
             * Gets the "MessageType" element
             */
            java.lang.String getMessageType();
            
            /**
             * Gets (as xml) the "MessageType" element
             */
            tr.com.mkk.ksp.common.message.v0005.MessageTypeCode xgetMessageType();
            
            /**
             * True if has "MessageType" element
             */
            boolean isSetMessageType();
            
            /**
             * Sets the "MessageType" element
             */
            void setMessageType(java.lang.String messageType);
            
            /**
             * Sets (as xml) the "MessageType" element
             */
            void xsetMessageType(tr.com.mkk.ksp.common.message.v0005.MessageTypeCode messageType);
            
            /**
             * Unsets the "MessageType" element
             */
            void unsetMessageType();
            
            /**
             * Gets the "MessageFunction" element
             */
            java.lang.String getMessageFunction();
            
            /**
             * Gets (as xml) the "MessageFunction" element
             */
            tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetMessageFunction();
            
            /**
             * True if has "MessageFunction" element
             */
            boolean isSetMessageFunction();
            
            /**
             * Sets the "MessageFunction" element
             */
            void setMessageFunction(java.lang.String messageFunction);
            
            /**
             * Sets (as xml) the "MessageFunction" element
             */
            void xsetMessageFunction(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode messageFunction);
            
            /**
             * Unsets the "MessageFunction" element
             */
            void unsetMessageFunction();
            
            /**
             * Gets the "NotifReferenceNumber" element
             */
            java.lang.String getNotifReferenceNumber();
            
            /**
             * Gets (as xml) the "NotifReferenceNumber" element
             */
            tr.com.mkk.ksp.common.message.v0005.MessageReference xgetNotifReferenceNumber();
            
            /**
             * True if has "NotifReferenceNumber" element
             */
            boolean isSetNotifReferenceNumber();
            
            /**
             * Sets the "NotifReferenceNumber" element
             */
            void setNotifReferenceNumber(java.lang.String notifReferenceNumber);
            
            /**
             * Sets (as xml) the "NotifReferenceNumber" element
             */
            void xsetNotifReferenceNumber(tr.com.mkk.ksp.common.message.v0005.MessageReference notifReferenceNumber);
            
            /**
             * Unsets the "NotifReferenceNumber" element
             */
            void unsetNotifReferenceNumber();
            
            /**
             * Gets the "NotifStatus" element
             */
            java.lang.String getNotifStatus();
            
            /**
             * Gets (as xml) the "NotifStatus" element
             */
            tr.com.mkk.ksp.common.message.v0005.NotifStatusType xgetNotifStatus();
            
            /**
             * Sets the "NotifStatus" element
             */
            void setNotifStatus(java.lang.String notifStatus);
            
            /**
             * Sets (as xml) the "NotifStatus" element
             */
            void xsetNotifStatus(tr.com.mkk.ksp.common.message.v0005.NotifStatusType notifStatus);
            
            /**
             * Gets the "StartDate" element
             */
            java.lang.String getStartDate();
            
            /**
             * Gets (as xml) the "StartDate" element
             */
            tr.com.mkk.ksp.common.message.v0005.DateType xgetStartDate();
            
            /**
             * True if has "StartDate" element
             */
            boolean isSetStartDate();
            
            /**
             * Sets the "StartDate" element
             */
            void setStartDate(java.lang.String startDate);
            
            /**
             * Sets (as xml) the "StartDate" element
             */
            void xsetStartDate(tr.com.mkk.ksp.common.message.v0005.DateType startDate);
            
            /**
             * Unsets the "StartDate" element
             */
            void unsetStartDate();
            
            /**
             * Gets the "StartTime" element
             */
            java.lang.String getStartTime();
            
            /**
             * Gets (as xml) the "StartTime" element
             */
            tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetStartTime();
            
            /**
             * True if has "StartTime" element
             */
            boolean isSetStartTime();
            
            /**
             * Sets the "StartTime" element
             */
            void setStartTime(java.lang.String startTime);
            
            /**
             * Sets (as xml) the "StartTime" element
             */
            void xsetStartTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType startTime);
            
            /**
             * Unsets the "StartTime" element
             */
            void unsetStartTime();
            
            /**
             * Gets the "EndDate" element
             */
            java.lang.String getEndDate();
            
            /**
             * Gets (as xml) the "EndDate" element
             */
            tr.com.mkk.ksp.common.message.v0005.DateType xgetEndDate();
            
            /**
             * True if has "EndDate" element
             */
            boolean isSetEndDate();
            
            /**
             * Sets the "EndDate" element
             */
            void setEndDate(java.lang.String endDate);
            
            /**
             * Sets (as xml) the "EndDate" element
             */
            void xsetEndDate(tr.com.mkk.ksp.common.message.v0005.DateType endDate);
            
            /**
             * Unsets the "EndDate" element
             */
            void unsetEndDate();
            
            /**
             * Gets the "EndTime" element
             */
            java.lang.String getEndTime();
            
            /**
             * Gets (as xml) the "EndTime" element
             */
            tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetEndTime();
            
            /**
             * True if has "EndTime" element
             */
            boolean isSetEndTime();
            
            /**
             * Sets the "EndTime" element
             */
            void setEndTime(java.lang.String endTime);
            
            /**
             * Sets (as xml) the "EndTime" element
             */
            void xsetEndTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType endTime);
            
            /**
             * Unsets the "EndTime" element
             */
            void unsetEndTime();
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML MemberTestMessage(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
         *
         * This is a complex type.
         */
        public interface MemberTestMessage extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MemberTestMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("membertestmessage5849elemtype");
            
            /**
             * Gets the "Message" element
             */
            java.lang.String getMessage();
            
            /**
             * Gets (as xml) the "Message" element
             */
            org.apache.xmlbeans.XmlString xgetMessage();
            
            /**
             * Sets the "Message" element
             */
            void setMessage(java.lang.String message);
            
            /**
             * Sets (as xml) the "Message" element
             */
            void xsetMessage(org.apache.xmlbeans.XmlString message);
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage newInstance() {
              return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
