/*
 * XML Type:  HeaderType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg;


/**
 * An XML HeaderType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public interface HeaderType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(HeaderType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("headertypec0detype");
    
    /**
     * Gets the "BasicHeaderBlock" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock getBasicHeaderBlock();
    
    /**
     * Sets the "BasicHeaderBlock" element
     */
    void setBasicHeaderBlock(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock basicHeaderBlock);
    
    /**
     * Appends and returns a new empty "BasicHeaderBlock" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock addNewBasicHeaderBlock();
    
    /**
     * Gets the "ApplicationHeaderBlock" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock getApplicationHeaderBlock();
    
    /**
     * Sets the "ApplicationHeaderBlock" element
     */
    void setApplicationHeaderBlock(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock applicationHeaderBlock);
    
    /**
     * Appends and returns a new empty "ApplicationHeaderBlock" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock addNewApplicationHeaderBlock();
    
    /**
     * Gets the "UserHeaderBlock" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock getUserHeaderBlock();
    
    /**
     * Sets the "UserHeaderBlock" element
     */
    void setUserHeaderBlock(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock userHeaderBlock);
    
    /**
     * Appends and returns a new empty "UserHeaderBlock" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock addNewUserHeaderBlock();
    
    /**
     * An XML BasicHeaderBlock(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
     *
     * This is a complex type.
     */
    public interface BasicHeaderBlock extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BasicHeaderBlock.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("basicheaderblock31f0elemtype");
        
        /**
         * Gets the "ApplicationIdentifier" element
         */
        java.lang.String getApplicationIdentifier();
        
        /**
         * Gets (as xml) the "ApplicationIdentifier" element
         */
        tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier xgetApplicationIdentifier();
        
        /**
         * True if has "ApplicationIdentifier" element
         */
        boolean isSetApplicationIdentifier();
        
        /**
         * Sets the "ApplicationIdentifier" element
         */
        void setApplicationIdentifier(java.lang.String applicationIdentifier);
        
        /**
         * Sets (as xml) the "ApplicationIdentifier" element
         */
        void xsetApplicationIdentifier(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier applicationIdentifier);
        
        /**
         * Unsets the "ApplicationIdentifier" element
         */
        void unsetApplicationIdentifier();
        
        /**
         * Gets the "ServiceIdentifier" element
         */
        java.lang.String getServiceIdentifier();
        
        /**
         * Gets (as xml) the "ServiceIdentifier" element
         */
        org.apache.xmlbeans.XmlString xgetServiceIdentifier();
        
        /**
         * True if has "ServiceIdentifier" element
         */
        boolean isSetServiceIdentifier();
        
        /**
         * Sets the "ServiceIdentifier" element
         */
        void setServiceIdentifier(java.lang.String serviceIdentifier);
        
        /**
         * Sets (as xml) the "ServiceIdentifier" element
         */
        void xsetServiceIdentifier(org.apache.xmlbeans.XmlString serviceIdentifier);
        
        /**
         * Unsets the "ServiceIdentifier" element
         */
        void unsetServiceIdentifier();
        
        /**
         * Gets the "SenderBicCode" element
         */
        java.lang.String getSenderBicCode();
        
        /**
         * Gets (as xml) the "SenderBicCode" element
         */
        tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode xgetSenderBicCode();
        
        /**
         * Sets the "SenderBicCode" element
         */
        void setSenderBicCode(java.lang.String senderBicCode);
        
        /**
         * Sets (as xml) the "SenderBicCode" element
         */
        void xsetSenderBicCode(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode senderBicCode);
        
        /**
         * Gets the "SessionNumber" element
         */
        java.lang.String getSessionNumber();
        
        /**
         * Gets (as xml) the "SessionNumber" element
         */
        tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber xgetSessionNumber();
        
        /**
         * True if has "SessionNumber" element
         */
        boolean isSetSessionNumber();
        
        /**
         * Sets the "SessionNumber" element
         */
        void setSessionNumber(java.lang.String sessionNumber);
        
        /**
         * Sets (as xml) the "SessionNumber" element
         */
        void xsetSessionNumber(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber sessionNumber);
        
        /**
         * Unsets the "SessionNumber" element
         */
        void unsetSessionNumber();
        
        /**
         * Gets the "SerialNumber" element
         */
        java.lang.String getSerialNumber();
        
        /**
         * Gets (as xml) the "SerialNumber" element
         */
        tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber xgetSerialNumber();
        
        /**
         * True if has "SerialNumber" element
         */
        boolean isSetSerialNumber();
        
        /**
         * Sets the "SerialNumber" element
         */
        void setSerialNumber(java.lang.String serialNumber);
        
        /**
         * Sets (as xml) the "SerialNumber" element
         */
        void xsetSerialNumber(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber serialNumber);
        
        /**
         * Unsets the "SerialNumber" element
         */
        void unsetSerialNumber();
        
        /**
         * An XML ApplicationIdentifier(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$BasicHeaderBlock$ApplicationIdentifier.
         */
        public interface ApplicationIdentifier extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ApplicationIdentifier.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("applicationidentifierf655elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier newInstance() {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML SenderBicCode(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$BasicHeaderBlock$SenderBicCode.
         */
        public interface SenderBicCode extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SenderBicCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("senderbiccoded950elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode newInstance() {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML SessionNumber(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$BasicHeaderBlock$SessionNumber.
         */
        public interface SessionNumber extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SessionNumber.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("sessionnumbercdbbelemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber newInstance() {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML SerialNumber(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$BasicHeaderBlock$SerialNumber.
         */
        public interface SerialNumber extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SerialNumber.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("serialnumberfd09elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber newInstance() {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock newInstance() {
              return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML ApplicationHeaderBlock(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
     *
     * This is a complex type.
     */
    public interface ApplicationHeaderBlock extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ApplicationHeaderBlock.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("applicationheaderblockb712elemtype");
        
        /**
         * Gets the "InputOutputIdentifier" element
         */
        java.lang.String getInputOutputIdentifier();
        
        /**
         * Gets (as xml) the "InputOutputIdentifier" element
         */
        tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier xgetInputOutputIdentifier();
        
        /**
         * Sets the "InputOutputIdentifier" element
         */
        void setInputOutputIdentifier(java.lang.String inputOutputIdentifier);
        
        /**
         * Sets (as xml) the "InputOutputIdentifier" element
         */
        void xsetInputOutputIdentifier(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier inputOutputIdentifier);
        
        /**
         * Gets the "MessageType" element
         */
        java.lang.String getMessageType();
        
        /**
         * Gets (as xml) the "MessageType" element
         */
        org.apache.xmlbeans.XmlString xgetMessageType();
        
        /**
         * Sets the "MessageType" element
         */
        void setMessageType(java.lang.String messageType);
        
        /**
         * Sets (as xml) the "MessageType" element
         */
        void xsetMessageType(org.apache.xmlbeans.XmlString messageType);
        
        /**
         * Gets the "ReceiverBicCode" element
         */
        java.lang.String getReceiverBicCode();
        
        /**
         * Gets (as xml) the "ReceiverBicCode" element
         */
        tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode xgetReceiverBicCode();
        
        /**
         * True if has "ReceiverBicCode" element
         */
        boolean isSetReceiverBicCode();
        
        /**
         * Sets the "ReceiverBicCode" element
         */
        void setReceiverBicCode(java.lang.String receiverBicCode);
        
        /**
         * Sets (as xml) the "ReceiverBicCode" element
         */
        void xsetReceiverBicCode(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode receiverBicCode);
        
        /**
         * Unsets the "ReceiverBicCode" element
         */
        void unsetReceiverBicCode();
        
        /**
         * Gets the "SwiftInputTime" element
         */
        java.util.Calendar getSwiftInputTime();
        
        /**
         * Gets (as xml) the "SwiftInputTime" element
         */
        org.apache.xmlbeans.XmlTime xgetSwiftInputTime();
        
        /**
         * True if has "SwiftInputTime" element
         */
        boolean isSetSwiftInputTime();
        
        /**
         * Sets the "SwiftInputTime" element
         */
        void setSwiftInputTime(java.util.Calendar swiftInputTime);
        
        /**
         * Sets (as xml) the "SwiftInputTime" element
         */
        void xsetSwiftInputTime(org.apache.xmlbeans.XmlTime swiftInputTime);
        
        /**
         * Unsets the "SwiftInputTime" element
         */
        void unsetSwiftInputTime();
        
        /**
         * Gets the "MessageInputReference" element
         */
        java.lang.String getMessageInputReference();
        
        /**
         * Gets (as xml) the "MessageInputReference" element
         */
        org.apache.xmlbeans.XmlString xgetMessageInputReference();
        
        /**
         * True if has "MessageInputReference" element
         */
        boolean isSetMessageInputReference();
        
        /**
         * Sets the "MessageInputReference" element
         */
        void setMessageInputReference(java.lang.String messageInputReference);
        
        /**
         * Sets (as xml) the "MessageInputReference" element
         */
        void xsetMessageInputReference(org.apache.xmlbeans.XmlString messageInputReference);
        
        /**
         * Unsets the "MessageInputReference" element
         */
        void unsetMessageInputReference();
        
        /**
         * Gets the "MessagePriority" element
         */
        java.lang.String getMessagePriority();
        
        /**
         * Gets (as xml) the "MessagePriority" element
         */
        org.apache.xmlbeans.XmlString xgetMessagePriority();
        
        /**
         * True if has "MessagePriority" element
         */
        boolean isSetMessagePriority();
        
        /**
         * Sets the "MessagePriority" element
         */
        void setMessagePriority(java.lang.String messagePriority);
        
        /**
         * Sets (as xml) the "MessagePriority" element
         */
        void xsetMessagePriority(org.apache.xmlbeans.XmlString messagePriority);
        
        /**
         * Unsets the "MessagePriority" element
         */
        void unsetMessagePriority();
        
        /**
         * Gets the "SwiftOutputDate" element
         */
        java.util.Calendar getSwiftOutputDate();
        
        /**
         * Gets (as xml) the "SwiftOutputDate" element
         */
        org.apache.xmlbeans.XmlDate xgetSwiftOutputDate();
        
        /**
         * True if has "SwiftOutputDate" element
         */
        boolean isSetSwiftOutputDate();
        
        /**
         * Sets the "SwiftOutputDate" element
         */
        void setSwiftOutputDate(java.util.Calendar swiftOutputDate);
        
        /**
         * Sets (as xml) the "SwiftOutputDate" element
         */
        void xsetSwiftOutputDate(org.apache.xmlbeans.XmlDate swiftOutputDate);
        
        /**
         * Unsets the "SwiftOutputDate" element
         */
        void unsetSwiftOutputDate();
        
        /**
         * Gets the "SwiftOutputTime" element
         */
        java.util.Calendar getSwiftOutputTime();
        
        /**
         * Gets (as xml) the "SwiftOutputTime" element
         */
        org.apache.xmlbeans.XmlTime xgetSwiftOutputTime();
        
        /**
         * True if has "SwiftOutputTime" element
         */
        boolean isSetSwiftOutputTime();
        
        /**
         * Sets the "SwiftOutputTime" element
         */
        void setSwiftOutputTime(java.util.Calendar swiftOutputTime);
        
        /**
         * Sets (as xml) the "SwiftOutputTime" element
         */
        void xsetSwiftOutputTime(org.apache.xmlbeans.XmlTime swiftOutputTime);
        
        /**
         * Unsets the "SwiftOutputTime" element
         */
        void unsetSwiftOutputTime();
        
        /**
         * An XML InputOutputIdentifier(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$ApplicationHeaderBlock$InputOutputIdentifier.
         */
        public interface InputOutputIdentifier extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InputOutputIdentifier.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("inputoutputidentifier99d2elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier newInstance() {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * An XML ReceiverBicCode(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$ApplicationHeaderBlock$ReceiverBicCode.
         */
        public interface ReceiverBicCode extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReceiverBicCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("receiverbiccodeaaf8elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode newInstance() {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock newInstance() {
              return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML UserHeaderBlock(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
     *
     * This is a complex type.
     */
    public interface UserHeaderBlock extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UserHeaderBlock.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("userheaderblock14fdelemtype");
        
        /**
         * Gets the "MessageUserRef" element
         */
        java.lang.String getMessageUserRef();
        
        /**
         * Gets (as xml) the "MessageUserRef" element
         */
        tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef xgetMessageUserRef();
        
        /**
         * Sets the "MessageUserRef" element
         */
        void setMessageUserRef(java.lang.String messageUserRef);
        
        /**
         * Sets (as xml) the "MessageUserRef" element
         */
        void xsetMessageUserRef(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef messageUserRef);
        
        /**
         * An XML MessageUserRef(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$UserHeaderBlock$MessageUserRef.
         */
        public interface MessageUserRef extends org.apache.xmlbeans.XmlString
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MessageUserRef.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("messageuserref13e0elemtype");
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef newValue(java.lang.Object obj) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef) type.newValue( obj ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef newInstance() {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock newInstance() {
              return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
