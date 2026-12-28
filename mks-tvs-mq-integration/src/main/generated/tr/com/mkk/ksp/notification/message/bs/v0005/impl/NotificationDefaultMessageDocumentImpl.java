/*
 * An XML document type.
 * Localname: NotificationDefaultMessage
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.v0005.impl;
/**
 * A document containing one NotificationDefaultMessage(@http://ksp.mkk.com.tr/notification/message/BS/v0_005) element.
 *
 * This is a complex type.
 */
public class NotificationDefaultMessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public NotificationDefaultMessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NOTIFICATIONDEFAULTMESSAGE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "NotificationDefaultMessage");
    
    
    /**
     * Gets the "NotificationDefaultMessage" element
     */
    public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage getNotificationDefaultMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage)get_store().find_element_user(NOTIFICATIONDEFAULTMESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "NotificationDefaultMessage" element
     */
    public void setNotificationDefaultMessage(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage notificationDefaultMessage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage)get_store().find_element_user(NOTIFICATIONDEFAULTMESSAGE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage)get_store().add_element_user(NOTIFICATIONDEFAULTMESSAGE$0);
            }
            target.set(notificationDefaultMessage);
        }
    }
    
    /**
     * Appends and returns a new empty "NotificationDefaultMessage" element
     */
    public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage addNewNotificationDefaultMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage)get_store().add_element_user(NOTIFICATIONDEFAULTMESSAGE$0);
            return target;
        }
    }
    /**
     * An XML NotificationDefaultMessage(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
     *
     * This is a complex type.
     */
    public static class NotificationDefaultMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage
    {
        private static final long serialVersionUID = 1L;
        
        public NotificationDefaultMessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName CONFIRMATIONBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "ConfirmationBody");
        private static final javax.xml.namespace.QName NOTIFICATIONDEFAULTBODY$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "NotificationDefaultBody");
        private static final javax.xml.namespace.QName MEMBERTESTMESSAGE$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "MemberTestMessage");
        
        
        /**
         * Gets the "RootMsg" element
         */
        public tr.com.mkk.ksp.common.message.v0005.AbstractMessageType getRootMsg()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.AbstractMessageType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().find_element_user(ROOTMSG$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "RootMsg" element
         */
        public void setRootMsg(tr.com.mkk.ksp.common.message.v0005.AbstractMessageType rootMsg)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.AbstractMessageType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().find_element_user(ROOTMSG$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().add_element_user(ROOTMSG$0);
                }
                target.set(rootMsg);
            }
        }
        
        /**
         * Appends and returns a new empty "RootMsg" element
         */
        public tr.com.mkk.ksp.common.message.v0005.AbstractMessageType addNewRootMsg()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.AbstractMessageType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().add_element_user(ROOTMSG$0);
                return target;
            }
        }
        
        /**
         * Gets the "ConfirmationBody" element
         */
        public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody getConfirmationBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody)get_store().find_element_user(CONFIRMATIONBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "ConfirmationBody" element
         */
        public boolean isSetConfirmationBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CONFIRMATIONBODY$2) != 0;
            }
        }
        
        /**
         * Sets the "ConfirmationBody" element
         */
        public void setConfirmationBody(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody confirmationBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody)get_store().find_element_user(CONFIRMATIONBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody)get_store().add_element_user(CONFIRMATIONBODY$2);
                }
                target.set(confirmationBody);
            }
        }
        
        /**
         * Appends and returns a new empty "ConfirmationBody" element
         */
        public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody addNewConfirmationBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody)get_store().add_element_user(CONFIRMATIONBODY$2);
                return target;
            }
        }
        
        /**
         * Unsets the "ConfirmationBody" element
         */
        public void unsetConfirmationBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CONFIRMATIONBODY$2, 0);
            }
        }
        
        /**
         * Gets the "NotificationDefaultBody" element
         */
        public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody getNotificationDefaultBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody)get_store().find_element_user(NOTIFICATIONDEFAULTBODY$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "NotificationDefaultBody" element
         */
        public boolean isSetNotificationDefaultBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(NOTIFICATIONDEFAULTBODY$4) != 0;
            }
        }
        
        /**
         * Sets the "NotificationDefaultBody" element
         */
        public void setNotificationDefaultBody(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody notificationDefaultBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody)get_store().find_element_user(NOTIFICATIONDEFAULTBODY$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody)get_store().add_element_user(NOTIFICATIONDEFAULTBODY$4);
                }
                target.set(notificationDefaultBody);
            }
        }
        
        /**
         * Appends and returns a new empty "NotificationDefaultBody" element
         */
        public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody addNewNotificationDefaultBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody)get_store().add_element_user(NOTIFICATIONDEFAULTBODY$4);
                return target;
            }
        }
        
        /**
         * Unsets the "NotificationDefaultBody" element
         */
        public void unsetNotificationDefaultBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(NOTIFICATIONDEFAULTBODY$4, 0);
            }
        }
        
        /**
         * Gets the "MemberTestMessage" element
         */
        public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage getMemberTestMessage()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage)get_store().find_element_user(MEMBERTESTMESSAGE$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "MemberTestMessage" element
         */
        public boolean isSetMemberTestMessage()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(MEMBERTESTMESSAGE$6) != 0;
            }
        }
        
        /**
         * Sets the "MemberTestMessage" element
         */
        public void setMemberTestMessage(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage memberTestMessage)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage)get_store().find_element_user(MEMBERTESTMESSAGE$6, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage)get_store().add_element_user(MEMBERTESTMESSAGE$6);
                }
                target.set(memberTestMessage);
            }
        }
        
        /**
         * Appends and returns a new empty "MemberTestMessage" element
         */
        public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage addNewMemberTestMessage()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage target = null;
                target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage)get_store().add_element_user(MEMBERTESTMESSAGE$6);
                return target;
            }
        }
        
        /**
         * Unsets the "MemberTestMessage" element
         */
        public void unsetMemberTestMessage()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(MEMBERTESTMESSAGE$6, 0);
            }
        }
        /**
         * An XML ConfirmationBody(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
         *
         * This is a complex type.
         */
        public static class ConfirmationBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody
        {
            private static final long serialVersionUID = 1L;
            
            public ConfirmationBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName CONFIRMATIONDETAILS$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "ConfirmationDetails");
            
            
            /**
             * Gets array of all "ConfirmationDetails" elements
             */
            public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails[] getConfirmationDetailsArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(CONFIRMATIONDETAILS$0, targetList);
                    tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails[] result = new tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "ConfirmationDetails" element
             */
            public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails getConfirmationDetailsArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails target = null;
                    target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails)get_store().find_element_user(CONFIRMATIONDETAILS$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "ConfirmationDetails" element
             */
            public int sizeOfConfirmationDetailsArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONFIRMATIONDETAILS$0);
                }
            }
            
            /**
             * Sets array of all "ConfirmationDetails" element
             */
            public void setConfirmationDetailsArray(tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails[] confirmationDetailsArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(confirmationDetailsArray, CONFIRMATIONDETAILS$0);
                }
            }
            
            /**
             * Sets ith "ConfirmationDetails" element
             */
            public void setConfirmationDetailsArray(int i, tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails confirmationDetails)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails target = null;
                    target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails)get_store().find_element_user(CONFIRMATIONDETAILS$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(confirmationDetails);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ConfirmationDetails" element
             */
            public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails insertNewConfirmationDetails(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails target = null;
                    target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails)get_store().insert_element_user(CONFIRMATIONDETAILS$0, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ConfirmationDetails" element
             */
            public tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails addNewConfirmationDetails()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails target = null;
                    target = (tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails)get_store().add_element_user(CONFIRMATIONDETAILS$0);
                    return target;
                }
            }
            
            /**
             * Removes the ith "ConfirmationDetails" element
             */
            public void removeConfirmationDetails(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONFIRMATIONDETAILS$0, i);
                }
            }
            /**
             * An XML ConfirmationDetails(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
             *
             * This is a complex type.
             */
            public static class ConfirmationDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.ConfirmationBody.ConfirmationDetails
            {
                private static final long serialVersionUID = 1L;
                
                public ConfirmationDetailsImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MKKSENDERREFERENCE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "MKKSenderReference");
                private static final javax.xml.namespace.QName ERRORCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "ErrorCode");
                
                
                /**
                 * Gets the "MKKSenderReference" element
                 */
                public java.lang.String getMKKSenderReference()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKSENDERREFERENCE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MKKSenderReference" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetMKKSenderReference()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType)get_store().find_element_user(MKKSENDERREFERENCE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MKKSenderReference" element
                 */
                public void setMKKSenderReference(java.lang.String mkkSenderReference)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKSENDERREFERENCE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKSENDERREFERENCE$0);
                      }
                      target.setStringValue(mkkSenderReference);
                    }
                }
                
                /**
                 * Sets (as xml) the "MKKSenderReference" element
                 */
                public void xsetMKKSenderReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType mkkSenderReference)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType)get_store().find_element_user(MKKSENDERREFERENCE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType)get_store().add_element_user(MKKSENDERREFERENCE$0);
                      }
                      target.set(mkkSenderReference);
                    }
                }
                
                /**
                 * Gets the "ErrorCode" element
                 */
                public java.lang.String getErrorCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ERRORCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ErrorCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetErrorCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(ERRORCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ErrorCode" element
                 */
                public void setErrorCode(java.lang.String errorCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ERRORCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ERRORCODE$2);
                      }
                      target.setStringValue(errorCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "ErrorCode" element
                 */
                public void xsetErrorCode(tr.com.mkk.ksp.common.message.v0005.ErrorCode errorCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(ERRORCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().add_element_user(ERRORCODE$2);
                      }
                      target.set(errorCode);
                    }
                }
            }
        }
        /**
         * An XML NotificationDefaultBody(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
         *
         * This is a complex type.
         */
        public static class NotificationDefaultBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.NotificationDefaultBody
        {
            private static final long serialVersionUID = 1L;
            
            public NotificationDefaultBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName USERCODE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "UserCode");
            private static final javax.xml.namespace.QName MBRCODE$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "MbrCode");
            private static final javax.xml.namespace.QName SENDERREFERENCE$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "SenderReference");
            private static final javax.xml.namespace.QName MESSAGETYPE$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "MessageType");
            private static final javax.xml.namespace.QName MESSAGEFUNCTION$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "MessageFunction");
            private static final javax.xml.namespace.QName NOTIFREFERENCENUMBER$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "NotifReferenceNumber");
            private static final javax.xml.namespace.QName NOTIFSTATUS$12 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "NotifStatus");
            private static final javax.xml.namespace.QName STARTDATE$14 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "StartDate");
            private static final javax.xml.namespace.QName STARTTIME$16 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "StartTime");
            private static final javax.xml.namespace.QName ENDDATE$18 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "EndDate");
            private static final javax.xml.namespace.QName ENDTIME$20 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "EndTime");
            
            
            /**
             * Gets the "UserCode" element
             */
            public java.lang.String getUserCode()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USERCODE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "UserCode" element
             */
            public org.apache.xmlbeans.XmlString xgetUserCode()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(USERCODE$0, 0);
                    return target;
                }
            }
            
            /**
             * Sets the "UserCode" element
             */
            public void setUserCode(java.lang.String userCode)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USERCODE$0, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USERCODE$0);
                    }
                    target.setStringValue(userCode);
                }
            }
            
            /**
             * Sets (as xml) the "UserCode" element
             */
            public void xsetUserCode(org.apache.xmlbeans.XmlString userCode)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(USERCODE$0, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(USERCODE$0);
                    }
                    target.set(userCode);
                }
            }
            
            /**
             * Gets the "MbrCode" element
             */
            public java.lang.String getMbrCode()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "MbrCode" element
             */
            public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMbrCode()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$2, 0);
                    return target;
                }
            }
            
            /**
             * Sets the "MbrCode" element
             */
            public void setMbrCode(java.lang.String mbrCode)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$2, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MBRCODE$2);
                    }
                    target.setStringValue(mbrCode);
                }
            }
            
            /**
             * Sets (as xml) the "MbrCode" element
             */
            public void xsetMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode mbrCode)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MBRCODE$2);
                    }
                    target.set(mbrCode);
                }
            }
            
            /**
             * Gets the "SenderReference" element
             */
            public java.lang.String getSenderReference()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERREFERENCE$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "SenderReference" element
             */
            public tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetSenderReference()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType)get_store().find_element_user(SENDERREFERENCE$4, 0);
                    return target;
                }
            }
            
            /**
             * True if has "SenderReference" element
             */
            public boolean isSetSenderReference()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(SENDERREFERENCE$4) != 0;
                }
            }
            
            /**
             * Sets the "SenderReference" element
             */
            public void setSenderReference(java.lang.String senderReference)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERREFERENCE$4, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDERREFERENCE$4);
                    }
                    target.setStringValue(senderReference);
                }
            }
            
            /**
             * Sets (as xml) the "SenderReference" element
             */
            public void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType senderReference)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType)get_store().find_element_user(SENDERREFERENCE$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType)get_store().add_element_user(SENDERREFERENCE$4);
                    }
                    target.set(senderReference);
                }
            }
            
            /**
             * Unsets the "SenderReference" element
             */
            public void unsetSenderReference()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(SENDERREFERENCE$4, 0);
                }
            }
            
            /**
             * Gets the "MessageType" element
             */
            public java.lang.String getMessageType()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGETYPE$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "MessageType" element
             */
            public tr.com.mkk.ksp.common.message.v0005.MessageTypeCode xgetMessageType()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.MessageTypeCode target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.MessageTypeCode)get_store().find_element_user(MESSAGETYPE$6, 0);
                    return target;
                }
            }
            
            /**
             * True if has "MessageType" element
             */
            public boolean isSetMessageType()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MESSAGETYPE$6) != 0;
                }
            }
            
            /**
             * Sets the "MessageType" element
             */
            public void setMessageType(java.lang.String messageType)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGETYPE$6, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MESSAGETYPE$6);
                    }
                    target.setStringValue(messageType);
                }
            }
            
            /**
             * Sets (as xml) the "MessageType" element
             */
            public void xsetMessageType(tr.com.mkk.ksp.common.message.v0005.MessageTypeCode messageType)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.MessageTypeCode target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.MessageTypeCode)get_store().find_element_user(MESSAGETYPE$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageTypeCode)get_store().add_element_user(MESSAGETYPE$6);
                    }
                    target.set(messageType);
                }
            }
            
            /**
             * Unsets the "MessageType" element
             */
            public void unsetMessageType()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MESSAGETYPE$6, 0);
                }
            }
            
            /**
             * Gets the "MessageFunction" element
             */
            public java.lang.String getMessageFunction()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEFUNCTION$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "MessageFunction" element
             */
            public tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetMessageFunction()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(MESSAGEFUNCTION$8, 0);
                    return target;
                }
            }
            
            /**
             * True if has "MessageFunction" element
             */
            public boolean isSetMessageFunction()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MESSAGEFUNCTION$8) != 0;
                }
            }
            
            /**
             * Sets the "MessageFunction" element
             */
            public void setMessageFunction(java.lang.String messageFunction)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEFUNCTION$8, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MESSAGEFUNCTION$8);
                    }
                    target.setStringValue(messageFunction);
                }
            }
            
            /**
             * Sets (as xml) the "MessageFunction" element
             */
            public void xsetMessageFunction(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode messageFunction)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(MESSAGEFUNCTION$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().add_element_user(MESSAGEFUNCTION$8);
                    }
                    target.set(messageFunction);
                }
            }
            
            /**
             * Unsets the "MessageFunction" element
             */
            public void unsetMessageFunction()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MESSAGEFUNCTION$8, 0);
                }
            }
            
            /**
             * Gets the "NotifReferenceNumber" element
             */
            public java.lang.String getNotifReferenceNumber()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTIFREFERENCENUMBER$10, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "NotifReferenceNumber" element
             */
            public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetNotifReferenceNumber()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(NOTIFREFERENCENUMBER$10, 0);
                    return target;
                }
            }
            
            /**
             * True if has "NotifReferenceNumber" element
             */
            public boolean isSetNotifReferenceNumber()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NOTIFREFERENCENUMBER$10) != 0;
                }
            }
            
            /**
             * Sets the "NotifReferenceNumber" element
             */
            public void setNotifReferenceNumber(java.lang.String notifReferenceNumber)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTIFREFERENCENUMBER$10, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NOTIFREFERENCENUMBER$10);
                    }
                    target.setStringValue(notifReferenceNumber);
                }
            }
            
            /**
             * Sets (as xml) the "NotifReferenceNumber" element
             */
            public void xsetNotifReferenceNumber(tr.com.mkk.ksp.common.message.v0005.MessageReference notifReferenceNumber)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(NOTIFREFERENCENUMBER$10, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(NOTIFREFERENCENUMBER$10);
                    }
                    target.set(notifReferenceNumber);
                }
            }
            
            /**
             * Unsets the "NotifReferenceNumber" element
             */
            public void unsetNotifReferenceNumber()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NOTIFREFERENCENUMBER$10, 0);
                }
            }
            
            /**
             * Gets the "NotifStatus" element
             */
            public java.lang.String getNotifStatus()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTIFSTATUS$12, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "NotifStatus" element
             */
            public tr.com.mkk.ksp.common.message.v0005.NotifStatusType xgetNotifStatus()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.NotifStatusType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.NotifStatusType)get_store().find_element_user(NOTIFSTATUS$12, 0);
                    return target;
                }
            }
            
            /**
             * Sets the "NotifStatus" element
             */
            public void setNotifStatus(java.lang.String notifStatus)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTIFSTATUS$12, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NOTIFSTATUS$12);
                    }
                    target.setStringValue(notifStatus);
                }
            }
            
            /**
             * Sets (as xml) the "NotifStatus" element
             */
            public void xsetNotifStatus(tr.com.mkk.ksp.common.message.v0005.NotifStatusType notifStatus)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.NotifStatusType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.NotifStatusType)get_store().find_element_user(NOTIFSTATUS$12, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.NotifStatusType)get_store().add_element_user(NOTIFSTATUS$12);
                    }
                    target.set(notifStatus);
                }
            }
            
            /**
             * Gets the "StartDate" element
             */
            public java.lang.String getStartDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDATE$14, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "StartDate" element
             */
            public tr.com.mkk.ksp.common.message.v0005.DateType xgetStartDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(STARTDATE$14, 0);
                    return target;
                }
            }
            
            /**
             * True if has "StartDate" element
             */
            public boolean isSetStartDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(STARTDATE$14) != 0;
                }
            }
            
            /**
             * Sets the "StartDate" element
             */
            public void setStartDate(java.lang.String startDate)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDATE$14, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STARTDATE$14);
                    }
                    target.setStringValue(startDate);
                }
            }
            
            /**
             * Sets (as xml) the "StartDate" element
             */
            public void xsetStartDate(tr.com.mkk.ksp.common.message.v0005.DateType startDate)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(STARTDATE$14, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(STARTDATE$14);
                    }
                    target.set(startDate);
                }
            }
            
            /**
             * Unsets the "StartDate" element
             */
            public void unsetStartDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(STARTDATE$14, 0);
                }
            }
            
            /**
             * Gets the "StartTime" element
             */
            public java.lang.String getStartTime()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTTIME$16, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "StartTime" element
             */
            public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetStartTime()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(STARTTIME$16, 0);
                    return target;
                }
            }
            
            /**
             * True if has "StartTime" element
             */
            public boolean isSetStartTime()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(STARTTIME$16) != 0;
                }
            }
            
            /**
             * Sets the "StartTime" element
             */
            public void setStartTime(java.lang.String startTime)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTTIME$16, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STARTTIME$16);
                    }
                    target.setStringValue(startTime);
                }
            }
            
            /**
             * Sets (as xml) the "StartTime" element
             */
            public void xsetStartTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType startTime)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(STARTTIME$16, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(STARTTIME$16);
                    }
                    target.set(startTime);
                }
            }
            
            /**
             * Unsets the "StartTime" element
             */
            public void unsetStartTime()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(STARTTIME$16, 0);
                }
            }
            
            /**
             * Gets the "EndDate" element
             */
            public java.lang.String getEndDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDATE$18, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "EndDate" element
             */
            public tr.com.mkk.ksp.common.message.v0005.DateType xgetEndDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(ENDDATE$18, 0);
                    return target;
                }
            }
            
            /**
             * True if has "EndDate" element
             */
            public boolean isSetEndDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(ENDDATE$18) != 0;
                }
            }
            
            /**
             * Sets the "EndDate" element
             */
            public void setEndDate(java.lang.String endDate)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDATE$18, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENDDATE$18);
                    }
                    target.setStringValue(endDate);
                }
            }
            
            /**
             * Sets (as xml) the "EndDate" element
             */
            public void xsetEndDate(tr.com.mkk.ksp.common.message.v0005.DateType endDate)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(ENDDATE$18, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(ENDDATE$18);
                    }
                    target.set(endDate);
                }
            }
            
            /**
             * Unsets the "EndDate" element
             */
            public void unsetEndDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(ENDDATE$18, 0);
                }
            }
            
            /**
             * Gets the "EndTime" element
             */
            public java.lang.String getEndTime()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDTIME$20, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "EndTime" element
             */
            public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetEndTime()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(ENDTIME$20, 0);
                    return target;
                }
            }
            
            /**
             * True if has "EndTime" element
             */
            public boolean isSetEndTime()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(ENDTIME$20) != 0;
                }
            }
            
            /**
             * Sets the "EndTime" element
             */
            public void setEndTime(java.lang.String endTime)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDTIME$20, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENDTIME$20);
                    }
                    target.setStringValue(endTime);
                }
            }
            
            /**
             * Sets (as xml) the "EndTime" element
             */
            public void xsetEndTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType endTime)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(ENDTIME$20, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(ENDTIME$20);
                    }
                    target.set(endTime);
                }
            }
            
            /**
             * Unsets the "EndTime" element
             */
            public void unsetEndTime()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(ENDTIME$20, 0);
                }
            }
        }
        /**
         * An XML MemberTestMessage(@http://ksp.mkk.com.tr/notification/message/BS/v0_005).
         *
         * This is a complex type.
         */
        public static class MemberTestMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage
        {
            private static final long serialVersionUID = 1L;
            
            public MemberTestMessageImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName MESSAGE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/v0_005", "Message");
            
            
            /**
             * Gets the "Message" element
             */
            public java.lang.String getMessage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "Message" element
             */
            public org.apache.xmlbeans.XmlString xgetMessage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGE$0, 0);
                    return target;
                }
            }
            
            /**
             * Sets the "Message" element
             */
            public void setMessage(java.lang.String message)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGE$0, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MESSAGE$0);
                    }
                    target.setStringValue(message);
                }
            }
            
            /**
             * Sets (as xml) the "Message" element
             */
            public void xsetMessage(org.apache.xmlbeans.XmlString message)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGE$0, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MESSAGE$0);
                    }
                    target.set(message);
                }
            }
        }
    }
}
