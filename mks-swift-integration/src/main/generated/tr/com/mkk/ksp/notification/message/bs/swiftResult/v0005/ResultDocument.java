/*
 * An XML document type.
 * Localname: Result
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * A document containing one Result(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005) element.
 *
 * This is a complex type.
 */
public interface ResultDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ResultDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("result4556doctype");
    
    /**
     * Gets the "Result" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result getResult();
    
    /**
     * Sets the "Result" element
     */
    void setResult(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result result);
    
    /**
     * Appends and returns a new empty "Result" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result addNewResult();
    
    /**
     * An XML Result(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
     *
     * This is a complex type.
     */
    public interface Result extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Result.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("resultecefelemtype");
        
        /**
         * Gets the "ResultCode" element
         */
        java.lang.String getResultCode();
        
        /**
         * Gets (as xml) the "ResultCode" element
         */
        tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode xgetResultCode();
        
        /**
         * Sets the "ResultCode" element
         */
        void setResultCode(java.lang.String resultCode);
        
        /**
         * Sets (as xml) the "ResultCode" element
         */
        void xsetResultCode(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode resultCode);
        
        /**
         * Gets the "SenderBicCode" element
         */
        java.lang.String getSenderBicCode();
        
        /**
         * Gets (as xml) the "SenderBicCode" element
         */
        tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode xgetSenderBicCode();
        
        /**
         * Sets the "SenderBicCode" element
         */
        void setSenderBicCode(java.lang.String senderBicCode);
        
        /**
         * Sets (as xml) the "SenderBicCode" element
         */
        void xsetSenderBicCode(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode senderBicCode);
        
        /**
         * Gets the "ReceiverBicCode" element
         */
        java.lang.String getReceiverBicCode();
        
        /**
         * Gets (as xml) the "ReceiverBicCode" element
         */
        tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode xgetReceiverBicCode();
        
        /**
         * Sets the "ReceiverBicCode" element
         */
        void setReceiverBicCode(java.lang.String receiverBicCode);
        
        /**
         * Sets (as xml) the "ReceiverBicCode" element
         */
        void xsetReceiverBicCode(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode receiverBicCode);
        
        /**
         * Gets the "MkktoTvsDateTime" element
         */
        java.util.Calendar getMkktoTvsDateTime();
        
        /**
         * Gets (as xml) the "MkktoTvsDateTime" element
         */
        org.apache.xmlbeans.XmlDateTime xgetMkktoTvsDateTime();
        
        /**
         * Sets the "MkktoTvsDateTime" element
         */
        void setMkktoTvsDateTime(java.util.Calendar mkktoTvsDateTime);
        
        /**
         * Sets (as xml) the "MkktoTvsDateTime" element
         */
        void xsetMkktoTvsDateTime(org.apache.xmlbeans.XmlDateTime mkktoTvsDateTime);
        
        /**
         * Gets the "TvstoSwiftDateTime" element
         */
        java.util.Calendar getTvstoSwiftDateTime();
        
        /**
         * Gets (as xml) the "TvstoSwiftDateTime" element
         */
        org.apache.xmlbeans.XmlDateTime xgetTvstoSwiftDateTime();
        
        /**
         * Sets the "TvstoSwiftDateTime" element
         */
        void setTvstoSwiftDateTime(java.util.Calendar tvstoSwiftDateTime);
        
        /**
         * Sets (as xml) the "TvstoSwiftDateTime" element
         */
        void xsetTvstoSwiftDateTime(org.apache.xmlbeans.XmlDateTime tvstoSwiftDateTime);
        
        /**
         * Gets the "AckNakDateTime" element
         */
        java.util.Calendar getAckNakDateTime();
        
        /**
         * Gets (as xml) the "AckNakDateTime" element
         */
        org.apache.xmlbeans.XmlDateTime xgetAckNakDateTime();
        
        /**
         * Sets the "AckNakDateTime" element
         */
        void setAckNakDateTime(java.util.Calendar ackNakDateTime);
        
        /**
         * Sets (as xml) the "AckNakDateTime" element
         */
        void xsetAckNakDateTime(org.apache.xmlbeans.XmlDateTime ackNakDateTime);
        
        /**
         * Gets the "SessionNumber" element
         */
        java.lang.String getSessionNumber();
        
        /**
         * Gets (as xml) the "SessionNumber" element
         */
        tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber xgetSessionNumber();
        
        /**
         * Sets the "SessionNumber" element
         */
        void setSessionNumber(java.lang.String sessionNumber);
        
        /**
         * Sets (as xml) the "SessionNumber" element
         */
        void xsetSessionNumber(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber sessionNumber);
        
        /**
         * Gets the "SequenceNumber" element
         */
        java.lang.String getSequenceNumber();
        
        /**
         * Gets (as xml) the "SequenceNumber" element
         */
        tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber xgetSequenceNumber();
        
        /**
         * Sets the "SequenceNumber" element
         */
        void setSequenceNumber(java.lang.String sequenceNumber);
        
        /**
         * Sets (as xml) the "SequenceNumber" element
         */
        void xsetSequenceNumber(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber sequenceNumber);
        
        /**
         * Gets the "MessageUserRef" element
         */
        java.lang.String getMessageUserRef();
        
        /**
         * Gets (as xml) the "MessageUserRef" element
         */
        tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef xgetMessageUserRef();
        
        /**
         * Sets the "MessageUserRef" element
         */
        void setMessageUserRef(java.lang.String messageUserRef);
        
        /**
         * Sets (as xml) the "MessageUserRef" element
         */
        void xsetMessageUserRef(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef messageUserRef);
        
        /**
         * Gets the "ReasonCode" element
         */
        java.lang.String getReasonCode();
        
        /**
         * Gets (as xml) the "ReasonCode" element
         */
        tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode xgetReasonCode();
        
        /**
         * True if has "ReasonCode" element
         */
        boolean isSetReasonCode();
        
        /**
         * Sets the "ReasonCode" element
         */
        void setReasonCode(java.lang.String reasonCode);
        
        /**
         * Sets (as xml) the "ReasonCode" element
         */
        void xsetReasonCode(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode reasonCode);
        
        /**
         * Unsets the "ReasonCode" element
         */
        void unsetReasonCode();
        
        /**
         * Gets the "ReasonDesc" element
         */
        java.lang.String getReasonDesc();
        
        /**
         * Gets (as xml) the "ReasonDesc" element
         */
        tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc xgetReasonDesc();
        
        /**
         * True if has "ReasonDesc" element
         */
        boolean isSetReasonDesc();
        
        /**
         * Sets the "ReasonDesc" element
         */
        void setReasonDesc(java.lang.String reasonDesc);
        
        /**
         * Sets (as xml) the "ReasonDesc" element
         */
        void xsetReasonDesc(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc reasonDesc);
        
        /**
         * Unsets the "ReasonDesc" element
         */
        void unsetReasonDesc();
        
        /**
         * An XML ResultCode(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$ResultCode.
         */
        public interface ResultCode extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ResultCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("resultcodeacc9elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML SenderBicCode(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$SenderBicCode.
         */
        public interface SenderBicCode extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SenderBicCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("senderbiccodec98felemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML ReceiverBicCode(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$ReceiverBicCode.
         */
        public interface ReceiverBicCode extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReceiverBicCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("receiverbiccodee6c9elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML SessionNumber(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$SessionNumber.
         */
        public interface SessionNumber extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SessionNumber.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("sessionnumber0344elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML SequenceNumber(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$SequenceNumber.
         */
        public interface SequenceNumber extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SequenceNumber.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("sequencenumber3a09elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML MessageUserRef(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$MessageUserRef.
         */
        public interface MessageUserRef extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MessageUserRef.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("messageuserrefe852elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML ReasonCode(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$ReasonCode.
         */
        public interface ReasonCode extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReasonCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("reasoncode1ec2elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML ReasonDesc(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$ReasonDesc.
         */
        public interface ReasonDesc extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReasonDesc.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("reasondesc439eelemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc newInstance() {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result newInstance() {
              return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
