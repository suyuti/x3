/*
 * An XML document type.
 * Localname: Result
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * A document containing one Result(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005) element.
 *
 * This is a complex type.
 */
public class ResultDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument
{
    private static final long serialVersionUID = 1L;
    
    public ResultDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RESULT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Result");
    
    
    /**
     * Gets the "Result" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result getResult()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result)get_store().find_element_user(RESULT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Result" element
     */
    public void setResult(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result result)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result)get_store().find_element_user(RESULT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result)get_store().add_element_user(RESULT$0);
            }
            target.set(result);
        }
    }
    
    /**
     * Appends and returns a new empty "Result" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result addNewResult()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result)get_store().add_element_user(RESULT$0);
            return target;
        }
    }
    /**
     * An XML Result(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
     *
     * This is a complex type.
     */
    public static class ResultImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result
    {
        private static final long serialVersionUID = 1L;
        
        public ResultImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName RESULTCODE$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ResultCode");
        private static final javax.xml.namespace.QName SENDERBICCODE$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SenderBicCode");
        private static final javax.xml.namespace.QName RECEIVERBICCODE$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ReceiverBicCode");
        private static final javax.xml.namespace.QName MKKTOTVSDATETIME$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MkktoTvsDateTime");
        private static final javax.xml.namespace.QName TVSTOSWIFTDATETIME$8 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TvstoSwiftDateTime");
        private static final javax.xml.namespace.QName ACKNAKDATETIME$10 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AckNakDateTime");
        private static final javax.xml.namespace.QName SESSIONNUMBER$12 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SessionNumber");
        private static final javax.xml.namespace.QName SEQUENCENUMBER$14 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SequenceNumber");
        private static final javax.xml.namespace.QName MESSAGEUSERREF$16 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MessageUserRef");
        private static final javax.xml.namespace.QName REASONCODE$18 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ReasonCode");
        private static final javax.xml.namespace.QName REASONDESC$20 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ReasonDesc");
        
        
        /**
         * Gets the "ResultCode" element
         */
        public java.lang.String getResultCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESULTCODE$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ResultCode" element
         */
        public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode xgetResultCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode)get_store().find_element_user(RESULTCODE$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "ResultCode" element
         */
        public void setResultCode(java.lang.String resultCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESULTCODE$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESULTCODE$0);
                }
                target.setStringValue(resultCode);
            }
        }
        
        /**
         * Sets (as xml) the "ResultCode" element
         */
        public void xsetResultCode(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode resultCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode)get_store().find_element_user(RESULTCODE$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode)get_store().add_element_user(RESULTCODE$0);
                }
                target.set(resultCode);
            }
        }
        
        /**
         * Gets the "SenderBicCode" element
         */
        public java.lang.String getSenderBicCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERBICCODE$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SenderBicCode" element
         */
        public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode xgetSenderBicCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode)get_store().find_element_user(SENDERBICCODE$2, 0);
                return target;
            }
        }
        
        /**
         * Sets the "SenderBicCode" element
         */
        public void setSenderBicCode(java.lang.String senderBicCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERBICCODE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDERBICCODE$2);
                }
                target.setStringValue(senderBicCode);
            }
        }
        
        /**
         * Sets (as xml) the "SenderBicCode" element
         */
        public void xsetSenderBicCode(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode senderBicCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode)get_store().find_element_user(SENDERBICCODE$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode)get_store().add_element_user(SENDERBICCODE$2);
                }
                target.set(senderBicCode);
            }
        }
        
        /**
         * Gets the "ReceiverBicCode" element
         */
        public java.lang.String getReceiverBicCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECEIVERBICCODE$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ReceiverBicCode" element
         */
        public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode xgetReceiverBicCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode)get_store().find_element_user(RECEIVERBICCODE$4, 0);
                return target;
            }
        }
        
        /**
         * Sets the "ReceiverBicCode" element
         */
        public void setReceiverBicCode(java.lang.String receiverBicCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECEIVERBICCODE$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECEIVERBICCODE$4);
                }
                target.setStringValue(receiverBicCode);
            }
        }
        
        /**
         * Sets (as xml) the "ReceiverBicCode" element
         */
        public void xsetReceiverBicCode(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode receiverBicCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode)get_store().find_element_user(RECEIVERBICCODE$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode)get_store().add_element_user(RECEIVERBICCODE$4);
                }
                target.set(receiverBicCode);
            }
        }
        
        /**
         * Gets the "MkktoTvsDateTime" element
         */
        public java.util.Calendar getMkktoTvsDateTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKTOTVSDATETIME$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "MkktoTvsDateTime" element
         */
        public org.apache.xmlbeans.XmlDateTime xgetMkktoTvsDateTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDateTime target = null;
                target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(MKKTOTVSDATETIME$6, 0);
                return target;
            }
        }
        
        /**
         * Sets the "MkktoTvsDateTime" element
         */
        public void setMkktoTvsDateTime(java.util.Calendar mkktoTvsDateTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKTOTVSDATETIME$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKTOTVSDATETIME$6);
                }
                target.setCalendarValue(mkktoTvsDateTime);
            }
        }
        
        /**
         * Sets (as xml) the "MkktoTvsDateTime" element
         */
        public void xsetMkktoTvsDateTime(org.apache.xmlbeans.XmlDateTime mkktoTvsDateTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDateTime target = null;
                target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(MKKTOTVSDATETIME$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDateTime)get_store().add_element_user(MKKTOTVSDATETIME$6);
                }
                target.set(mkktoTvsDateTime);
            }
        }
        
        /**
         * Gets the "TvstoSwiftDateTime" element
         */
        public java.util.Calendar getTvstoSwiftDateTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TVSTOSWIFTDATETIME$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "TvstoSwiftDateTime" element
         */
        public org.apache.xmlbeans.XmlDateTime xgetTvstoSwiftDateTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDateTime target = null;
                target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(TVSTOSWIFTDATETIME$8, 0);
                return target;
            }
        }
        
        /**
         * Sets the "TvstoSwiftDateTime" element
         */
        public void setTvstoSwiftDateTime(java.util.Calendar tvstoSwiftDateTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TVSTOSWIFTDATETIME$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TVSTOSWIFTDATETIME$8);
                }
                target.setCalendarValue(tvstoSwiftDateTime);
            }
        }
        
        /**
         * Sets (as xml) the "TvstoSwiftDateTime" element
         */
        public void xsetTvstoSwiftDateTime(org.apache.xmlbeans.XmlDateTime tvstoSwiftDateTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDateTime target = null;
                target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(TVSTOSWIFTDATETIME$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDateTime)get_store().add_element_user(TVSTOSWIFTDATETIME$8);
                }
                target.set(tvstoSwiftDateTime);
            }
        }
        
        /**
         * Gets the "AckNakDateTime" element
         */
        public java.util.Calendar getAckNakDateTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACKNAKDATETIME$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "AckNakDateTime" element
         */
        public org.apache.xmlbeans.XmlDateTime xgetAckNakDateTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDateTime target = null;
                target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(ACKNAKDATETIME$10, 0);
                return target;
            }
        }
        
        /**
         * Sets the "AckNakDateTime" element
         */
        public void setAckNakDateTime(java.util.Calendar ackNakDateTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACKNAKDATETIME$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACKNAKDATETIME$10);
                }
                target.setCalendarValue(ackNakDateTime);
            }
        }
        
        /**
         * Sets (as xml) the "AckNakDateTime" element
         */
        public void xsetAckNakDateTime(org.apache.xmlbeans.XmlDateTime ackNakDateTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDateTime target = null;
                target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(ACKNAKDATETIME$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDateTime)get_store().add_element_user(ACKNAKDATETIME$10);
                }
                target.set(ackNakDateTime);
            }
        }
        
        /**
         * Gets the "SessionNumber" element
         */
        public java.lang.String getSessionNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SESSIONNUMBER$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SessionNumber" element
         */
        public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber xgetSessionNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber)get_store().find_element_user(SESSIONNUMBER$12, 0);
                return target;
            }
        }
        
        /**
         * Sets the "SessionNumber" element
         */
        public void setSessionNumber(java.lang.String sessionNumber)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SESSIONNUMBER$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SESSIONNUMBER$12);
                }
                target.setStringValue(sessionNumber);
            }
        }
        
        /**
         * Sets (as xml) the "SessionNumber" element
         */
        public void xsetSessionNumber(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber sessionNumber)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber)get_store().find_element_user(SESSIONNUMBER$12, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber)get_store().add_element_user(SESSIONNUMBER$12);
                }
                target.set(sessionNumber);
            }
        }
        
        /**
         * Gets the "SequenceNumber" element
         */
        public java.lang.String getSequenceNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEQUENCENUMBER$14, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SequenceNumber" element
         */
        public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber xgetSequenceNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber)get_store().find_element_user(SEQUENCENUMBER$14, 0);
                return target;
            }
        }
        
        /**
         * Sets the "SequenceNumber" element
         */
        public void setSequenceNumber(java.lang.String sequenceNumber)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEQUENCENUMBER$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SEQUENCENUMBER$14);
                }
                target.setStringValue(sequenceNumber);
            }
        }
        
        /**
         * Sets (as xml) the "SequenceNumber" element
         */
        public void xsetSequenceNumber(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber sequenceNumber)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber)get_store().find_element_user(SEQUENCENUMBER$14, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber)get_store().add_element_user(SEQUENCENUMBER$14);
                }
                target.set(sequenceNumber);
            }
        }
        
        /**
         * Gets the "MessageUserRef" element
         */
        public java.lang.String getMessageUserRef()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEUSERREF$16, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "MessageUserRef" element
         */
        public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef xgetMessageUserRef()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef)get_store().find_element_user(MESSAGEUSERREF$16, 0);
                return target;
            }
        }
        
        /**
         * Sets the "MessageUserRef" element
         */
        public void setMessageUserRef(java.lang.String messageUserRef)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEUSERREF$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MESSAGEUSERREF$16);
                }
                target.setStringValue(messageUserRef);
            }
        }
        
        /**
         * Sets (as xml) the "MessageUserRef" element
         */
        public void xsetMessageUserRef(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef messageUserRef)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef)get_store().find_element_user(MESSAGEUSERREF$16, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef)get_store().add_element_user(MESSAGEUSERREF$16);
                }
                target.set(messageUserRef);
            }
        }
        
        /**
         * Gets the "ReasonCode" element
         */
        public java.lang.String getReasonCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONCODE$18, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ReasonCode" element
         */
        public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode xgetReasonCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode)get_store().find_element_user(REASONCODE$18, 0);
                return target;
            }
        }
        
        /**
         * True if has "ReasonCode" element
         */
        public boolean isSetReasonCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(REASONCODE$18) != 0;
            }
        }
        
        /**
         * Sets the "ReasonCode" element
         */
        public void setReasonCode(java.lang.String reasonCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONCODE$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REASONCODE$18);
                }
                target.setStringValue(reasonCode);
            }
        }
        
        /**
         * Sets (as xml) the "ReasonCode" element
         */
        public void xsetReasonCode(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode reasonCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode)get_store().find_element_user(REASONCODE$18, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode)get_store().add_element_user(REASONCODE$18);
                }
                target.set(reasonCode);
            }
        }
        
        /**
         * Unsets the "ReasonCode" element
         */
        public void unsetReasonCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(REASONCODE$18, 0);
            }
        }
        
        /**
         * Gets the "ReasonDesc" element
         */
        public java.lang.String getReasonDesc()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONDESC$20, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ReasonDesc" element
         */
        public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc xgetReasonDesc()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc)get_store().find_element_user(REASONDESC$20, 0);
                return target;
            }
        }
        
        /**
         * True if has "ReasonDesc" element
         */
        public boolean isSetReasonDesc()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(REASONDESC$20) != 0;
            }
        }
        
        /**
         * Sets the "ReasonDesc" element
         */
        public void setReasonDesc(java.lang.String reasonDesc)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONDESC$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REASONDESC$20);
                }
                target.setStringValue(reasonDesc);
            }
        }
        
        /**
         * Sets (as xml) the "ReasonDesc" element
         */
        public void xsetReasonDesc(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc reasonDesc)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc)get_store().find_element_user(REASONDESC$20, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc)get_store().add_element_user(REASONDESC$20);
                }
                target.set(reasonDesc);
            }
        }
        
        /**
         * Unsets the "ReasonDesc" element
         */
        public void unsetReasonDesc()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(REASONDESC$20, 0);
            }
        }
        /**
         * An XML ResultCode(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$ResultCode.
         */
        public static class ResultCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ResultCode
        {
            private static final long serialVersionUID = 1L;
            
            public ResultCodeImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected ResultCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
        /**
         * An XML SenderBicCode(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$SenderBicCode.
         */
        public static class SenderBicCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SenderBicCode
        {
            private static final long serialVersionUID = 1L;
            
            public SenderBicCodeImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected SenderBicCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
        /**
         * An XML ReceiverBicCode(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$ReceiverBicCode.
         */
        public static class ReceiverBicCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReceiverBicCode
        {
            private static final long serialVersionUID = 1L;
            
            public ReceiverBicCodeImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected ReceiverBicCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
        /**
         * An XML SessionNumber(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$SessionNumber.
         */
        public static class SessionNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SessionNumber
        {
            private static final long serialVersionUID = 1L;
            
            public SessionNumberImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected SessionNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
        /**
         * An XML SequenceNumber(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$SequenceNumber.
         */
        public static class SequenceNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.SequenceNumber
        {
            private static final long serialVersionUID = 1L;
            
            public SequenceNumberImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected SequenceNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
        /**
         * An XML MessageUserRef(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$MessageUserRef.
         */
        public static class MessageUserRefImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.MessageUserRef
        {
            private static final long serialVersionUID = 1L;
            
            public MessageUserRefImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected MessageUserRefImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
        /**
         * An XML ReasonCode(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$ReasonCode.
         */
        public static class ReasonCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonCode
        {
            private static final long serialVersionUID = 1L;
            
            public ReasonCodeImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected ReasonCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
        /**
         * An XML ReasonDesc(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument$Result$ReasonDesc.
         */
        public static class ReasonDescImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ResultDocument.Result.ReasonDesc
        {
            private static final long serialVersionUID = 1L;
            
            public ReasonDescImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected ReasonDescImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
    }
}
