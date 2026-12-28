/*
 * An XML document type.
 * Localname: SecurityTransferMessage
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KT/v0_005
 * Java type: tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kt.v0005.impl;
/**
 * A document containing one SecurityTransferMessage(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005) element.
 *
 * This is a complex type.
 */
public class SecurityTransferMessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public SecurityTransferMessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SECURITYTRANSFERMESSAGE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SecurityTransferMessage");
    
    
    /**
     * Gets the "SecurityTransferMessage" element
     */
    public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage getSecurityTransferMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage target = null;
            target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage)get_store().find_element_user(SECURITYTRANSFERMESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SecurityTransferMessage" element
     */
    public void setSecurityTransferMessage(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage securityTransferMessage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage target = null;
            target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage)get_store().find_element_user(SECURITYTRANSFERMESSAGE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage)get_store().add_element_user(SECURITYTRANSFERMESSAGE$0);
            }
            target.set(securityTransferMessage);
        }
    }
    
    /**
     * Appends and returns a new empty "SecurityTransferMessage" element
     */
    public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage addNewSecurityTransferMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage target = null;
            target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage)get_store().add_element_user(SECURITYTRANSFERMESSAGE$0);
            return target;
        }
    }
    /**
     * An XML SecurityTransferMessage(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
     *
     * This is a complex type.
     */
    public static class SecurityTransferMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage
    {
        private static final long serialVersionUID = 1L;
        
        public SecurityTransferMessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName SECURITYTRANSFERBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SecurityTransferBody");
        
        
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
         * Gets the "SecurityTransferBody" element
         */
        public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody getSecurityTransferBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody target = null;
                target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody)get_store().find_element_user(SECURITYTRANSFERBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "SecurityTransferBody" element
         */
        public void setSecurityTransferBody(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody securityTransferBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody target = null;
                target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody)get_store().find_element_user(SECURITYTRANSFERBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody)get_store().add_element_user(SECURITYTRANSFERBODY$2);
                }
                target.set(securityTransferBody);
            }
        }
        
        /**
         * Appends and returns a new empty "SecurityTransferBody" element
         */
        public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody addNewSecurityTransferBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody target = null;
                target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody)get_store().add_element_user(SECURITYTRANSFERBODY$2);
                return target;
            }
        }
        /**
         * An XML SecurityTransferBody(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
         *
         * This is a complex type.
         */
        public static class SecurityTransferBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody
        {
            private static final long serialVersionUID = 1L;
            
            public SecurityTransferBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName SECURITYTRANSFER$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SecurityTransfer");
            private static final javax.xml.namespace.QName MBRSTRATEGY$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "MbrStrategy");
            private static final javax.xml.namespace.QName CSVCONTENT$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "CSVContent");
            
            
            /**
             * Gets the "SecurityTransfer" element
             */
            public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer getSecurityTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer target = null;
                    target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer)get_store().find_element_user(SECURITYTRANSFER$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "SecurityTransfer" element
             */
            public boolean isSetSecurityTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(SECURITYTRANSFER$0) != 0;
                }
            }
            
            /**
             * Sets the "SecurityTransfer" element
             */
            public void setSecurityTransfer(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer securityTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer target = null;
                    target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer)get_store().find_element_user(SECURITYTRANSFER$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer)get_store().add_element_user(SECURITYTRANSFER$0);
                    }
                    target.set(securityTransfer);
                }
            }
            
            /**
             * Appends and returns a new empty "SecurityTransfer" element
             */
            public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer addNewSecurityTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer target = null;
                    target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer)get_store().add_element_user(SECURITYTRANSFER$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "SecurityTransfer" element
             */
            public void unsetSecurityTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(SECURITYTRANSFER$0, 0);
                }
            }
            
            /**
             * Gets the "MbrStrategy" element
             */
            public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy getMbrStrategy()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy target = null;
                    target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy)get_store().find_element_user(MBRSTRATEGY$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "MbrStrategy" element
             */
            public boolean isSetMbrStrategy()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MBRSTRATEGY$2) != 0;
                }
            }
            
            /**
             * Sets the "MbrStrategy" element
             */
            public void setMbrStrategy(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy mbrStrategy)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy target = null;
                    target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy)get_store().find_element_user(MBRSTRATEGY$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy)get_store().add_element_user(MBRSTRATEGY$2);
                    }
                    target.set(mbrStrategy);
                }
            }
            
            /**
             * Appends and returns a new empty "MbrStrategy" element
             */
            public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy addNewMbrStrategy()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy target = null;
                    target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy)get_store().add_element_user(MBRSTRATEGY$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "MbrStrategy" element
             */
            public void unsetMbrStrategy()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MBRSTRATEGY$2, 0);
                }
            }
            
            /**
             * Gets the "CSVContent" element
             */
            public java.lang.String getCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVCONTENT$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "CSVContent" element
             */
            public org.apache.xmlbeans.XmlString xgetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVCONTENT$4, 0);
                    return target;
                }
            }
            
            /**
             * True if has "CSVContent" element
             */
            public boolean isSetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CSVCONTENT$4) != 0;
                }
            }
            
            /**
             * Sets the "CSVContent" element
             */
            public void setCSVContent(java.lang.String csvContent)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVCONTENT$4, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSVCONTENT$4);
                    }
                    target.setStringValue(csvContent);
                }
            }
            
            /**
             * Sets (as xml) the "CSVContent" element
             */
            public void xsetCSVContent(org.apache.xmlbeans.XmlString csvContent)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVCONTENT$4, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CSVCONTENT$4);
                    }
                    target.set(csvContent);
                }
            }
            
            /**
             * Unsets the "CSVContent" element
             */
            public void unsetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CSVCONTENT$4, 0);
                }
            }
            /**
             * An XML SecurityTransfer(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
             *
             * This is a complex type.
             */
            public static class SecurityTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public SecurityTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName TRANSFERENTRYCREDIT$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "TransferEntryCredit");
                private static final javax.xml.namespace.QName TRANSFERENTRY$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "TransferEntry");
                private static final javax.xml.namespace.QName PROCESSTRANSFER$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ProcessTransfer");
                private static final javax.xml.namespace.QName CANCELREQUESTORDER$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "CancelRequestOrder");
                private static final javax.xml.namespace.QName RECEIVEACCOUNT$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ReceiveAccount");
                
                
                /**
                 * Gets array of all "TransferEntryCredit" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit[] getTransferEntryCreditArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(TRANSFERENTRYCREDIT$0, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "TransferEntryCredit" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit getTransferEntryCreditArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit)get_store().find_element_user(TRANSFERENTRYCREDIT$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "TransferEntryCredit" element
                 */
                public int sizeOfTransferEntryCreditArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(TRANSFERENTRYCREDIT$0);
                    }
                }
                
                /**
                 * Sets array of all "TransferEntryCredit" element
                 */
                public void setTransferEntryCreditArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit[] transferEntryCreditArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(transferEntryCreditArray, TRANSFERENTRYCREDIT$0);
                    }
                }
                
                /**
                 * Sets ith "TransferEntryCredit" element
                 */
                public void setTransferEntryCreditArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit transferEntryCredit)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit)get_store().find_element_user(TRANSFERENTRYCREDIT$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(transferEntryCredit);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "TransferEntryCredit" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit insertNewTransferEntryCredit(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit)get_store().insert_element_user(TRANSFERENTRYCREDIT$0, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "TransferEntryCredit" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit addNewTransferEntryCredit()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit)get_store().add_element_user(TRANSFERENTRYCREDIT$0);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "TransferEntryCredit" element
                 */
                public void removeTransferEntryCredit(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(TRANSFERENTRYCREDIT$0, i);
                    }
                }
                
                /**
                 * Gets array of all "TransferEntry" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry[] getTransferEntryArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(TRANSFERENTRY$2, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "TransferEntry" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry getTransferEntryArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry)get_store().find_element_user(TRANSFERENTRY$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "TransferEntry" element
                 */
                public int sizeOfTransferEntryArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(TRANSFERENTRY$2);
                    }
                }
                
                /**
                 * Sets array of all "TransferEntry" element
                 */
                public void setTransferEntryArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry[] transferEntryArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(transferEntryArray, TRANSFERENTRY$2);
                    }
                }
                
                /**
                 * Sets ith "TransferEntry" element
                 */
                public void setTransferEntryArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry transferEntry)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry)get_store().find_element_user(TRANSFERENTRY$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(transferEntry);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "TransferEntry" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry insertNewTransferEntry(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry)get_store().insert_element_user(TRANSFERENTRY$2, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "TransferEntry" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry addNewTransferEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry)get_store().add_element_user(TRANSFERENTRY$2);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "TransferEntry" element
                 */
                public void removeTransferEntry(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(TRANSFERENTRY$2, i);
                    }
                }
                
                /**
                 * Gets array of all "ProcessTransfer" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer[] getProcessTransferArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(PROCESSTRANSFER$4, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "ProcessTransfer" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer getProcessTransferArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer)get_store().find_element_user(PROCESSTRANSFER$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "ProcessTransfer" element
                 */
                public int sizeOfProcessTransferArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(PROCESSTRANSFER$4);
                    }
                }
                
                /**
                 * Sets array of all "ProcessTransfer" element
                 */
                public void setProcessTransferArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer[] processTransferArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(processTransferArray, PROCESSTRANSFER$4);
                    }
                }
                
                /**
                 * Sets ith "ProcessTransfer" element
                 */
                public void setProcessTransferArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer processTransfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer)get_store().find_element_user(PROCESSTRANSFER$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(processTransfer);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ProcessTransfer" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer insertNewProcessTransfer(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer)get_store().insert_element_user(PROCESSTRANSFER$4, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ProcessTransfer" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer addNewProcessTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer)get_store().add_element_user(PROCESSTRANSFER$4);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "ProcessTransfer" element
                 */
                public void removeProcessTransfer(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(PROCESSTRANSFER$4, i);
                    }
                }
                
                /**
                 * Gets array of all "CancelRequestOrder" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder[] getCancelRequestOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(CANCELREQUESTORDER$6, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "CancelRequestOrder" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder getCancelRequestOrderArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder)get_store().find_element_user(CANCELREQUESTORDER$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "CancelRequestOrder" element
                 */
                public int sizeOfCancelRequestOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CANCELREQUESTORDER$6);
                    }
                }
                
                /**
                 * Sets array of all "CancelRequestOrder" element
                 */
                public void setCancelRequestOrderArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder[] cancelRequestOrderArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(cancelRequestOrderArray, CANCELREQUESTORDER$6);
                    }
                }
                
                /**
                 * Sets ith "CancelRequestOrder" element
                 */
                public void setCancelRequestOrderArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder cancelRequestOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder)get_store().find_element_user(CANCELREQUESTORDER$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(cancelRequestOrder);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "CancelRequestOrder" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder insertNewCancelRequestOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder)get_store().insert_element_user(CANCELREQUESTORDER$6, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "CancelRequestOrder" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder addNewCancelRequestOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder)get_store().add_element_user(CANCELREQUESTORDER$6);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "CancelRequestOrder" element
                 */
                public void removeCancelRequestOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CANCELREQUESTORDER$6, i);
                    }
                }
                
                /**
                 * Gets the "ReceiveAccount" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount getReceiveAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount)get_store().find_element_user(RECEIVEACCOUNT$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "ReceiveAccount" element
                 */
                public boolean isSetReceiveAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(RECEIVEACCOUNT$8) != 0;
                    }
                }
                
                /**
                 * Sets the "ReceiveAccount" element
                 */
                public void setReceiveAccount(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount receiveAccount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount)get_store().find_element_user(RECEIVEACCOUNT$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount)get_store().add_element_user(RECEIVEACCOUNT$8);
                      }
                      target.set(receiveAccount);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ReceiveAccount" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount addNewReceiveAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount)get_store().add_element_user(RECEIVEACCOUNT$8);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "ReceiveAccount" element
                 */
                public void unsetReceiveAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(RECEIVEACCOUNT$8, 0);
                    }
                }
                /**
                 * An XML TransferEntryCredit(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class TransferEntryCreditImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit
                {
                    private static final long serialVersionUID = 1L;
                    
                    public TransferEntryCreditImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName TRANSFERDATE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "TransferDate");
                    private static final javax.xml.namespace.QName SENDINSTCODE$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName SENDINVSACCNO$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInvsAccNo");
                    private static final javax.xml.namespace.QName SENDINVSSUBACCNO$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInvsSubAccNo");
                    private static final javax.xml.namespace.QName SENDINSTDESC$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInstDesc");
                    private static final javax.xml.namespace.QName RCVINSTCODE$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInstCode");
                    private static final javax.xml.namespace.QName RCVINVSACCNO$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsAccNo");
                    private static final javax.xml.namespace.QName RCVINVSSUBACCNO$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsSubAccNo");
                    private static final javax.xml.namespace.QName REASONCODE$18 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ReasonCode");
                    private static final javax.xml.namespace.QName MIC$20 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$22 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$24 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName AMOUNT$26 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Amount");
                    private static final javax.xml.namespace.QName SENDINVSTAXNO$28 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInvsTaxNo");
                    private static final javax.xml.namespace.QName PURCHASINGCOST$30 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "PurchasingCost");
                    private static final javax.xml.namespace.QName PURCHASINGDATE$32 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "PurchasingDate");
                    private static final javax.xml.namespace.QName TAXRATE$34 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "TaxRate");
                    
                    
                    /**
                     * Gets the "OrderSeqNo" element
                     */
                    public java.math.BigDecimal getOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "OrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "OrderSeqNo" element
                     */
                    public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.setBigDecimalValue(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "OrderSeqNo" element
                     */
                    public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.set(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Gets the "TransferDate" element
                     */
                    public java.lang.String getTransferDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERDATE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "TransferDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetTransferDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TRANSFERDATE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "TransferDate" element
                     */
                    public void setTransferDate(java.lang.String transferDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERDATE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERDATE$2);
                        }
                        target.setStringValue(transferDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "TransferDate" element
                     */
                    public void xsetTransferDate(tr.com.mkk.ksp.common.message.v0005.DateType transferDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TRANSFERDATE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TRANSFERDATE$2);
                        }
                        target.set(transferDate);
                      }
                    }
                    
                    /**
                     * Gets the "SendInstCode" element
                     */
                    public java.lang.String getSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInstCode" element
                     */
                    public void setSendInstCode(java.lang.String sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$4);
                        }
                        target.setStringValue(sendInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInstCode" element
                     */
                    public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$4);
                        }
                        target.set(sendInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "SendInvsAccNo" element
                     */
                    public java.lang.String getSendInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInvsAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetSendInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInvsAccNo" element
                     */
                    public void setSendInvsAccNo(java.lang.String sendInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSACCNO$6);
                        }
                        target.setStringValue(sendInvsAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInvsAccNo" element
                     */
                    public void xsetSendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber sendInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(SENDINVSACCNO$6);
                        }
                        target.set(sendInvsAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "SendInvsSubAccNo" element
                     */
                    public java.lang.String getSendInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInvsSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSendInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInvsSubAccNo" element
                     */
                    public void setSendInvsSubAccNo(java.lang.String sendInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSSUBACCNO$8);
                        }
                        target.setStringValue(sendInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInvsSubAccNo" element
                     */
                    public void xsetSendInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode sendInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SENDINVSSUBACCNO$8);
                        }
                        target.set(sendInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "SendInstDesc" element
                     */
                    public java.lang.String getSendInstDesc()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTDESC$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInstDesc" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSendInstDesc()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SENDINSTDESC$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInstDesc" element
                     */
                    public void setSendInstDesc(java.lang.String sendInstDesc)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTDESC$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTDESC$10);
                        }
                        target.setStringValue(sendInstDesc);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInstDesc" element
                     */
                    public void xsetSendInstDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType sendInstDesc)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SENDINSTDESC$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().add_element_user(SENDINSTDESC$10);
                        }
                        target.set(sendInstDesc);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInstCode" element
                     */
                    public java.lang.String getRcvInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$12, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetRcvInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$12, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInstCode" element
                     */
                    public void setRcvInstCode(java.lang.String rcvInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$12);
                        }
                        target.setStringValue(rcvInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInstCode" element
                     */
                    public void xsetRcvInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode rcvInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$12);
                        }
                        target.set(rcvInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInvsAccNo" element
                     */
                    public java.lang.String getRcvInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$14, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInvsAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetRcvInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$14, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInvsAccNo" element
                     */
                    public void setRcvInvsAccNo(java.lang.String rcvInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSACCNO$14);
                        }
                        target.setStringValue(rcvInvsAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInvsAccNo" element
                     */
                    public void xsetRcvInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber rcvInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(RCVINVSACCNO$14);
                        }
                        target.set(rcvInvsAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInvsSubAccNo" element
                     */
                    public java.lang.String getRcvInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$16, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInvsSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetRcvInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$16, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInvsSubAccNo" element
                     */
                    public void setRcvInvsSubAccNo(java.lang.String rcvInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$16, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSUBACCNO$16);
                        }
                        target.setStringValue(rcvInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInvsSubAccNo" element
                     */
                    public void xsetRcvInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode rcvInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$16, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(RCVINVSSUBACCNO$16);
                        }
                        target.set(rcvInvsSubAccNo);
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
                    public tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode xgetReasonCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode)get_store().find_element_user(REASONCODE$18, 0);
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
                    public void xsetReasonCode(tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode reasonCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode)get_store().find_element_user(REASONCODE$18, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode)get_store().add_element_user(REASONCODE$18);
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
                     * Gets the "MIC" element
                     */
                    public java.lang.String getMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$20, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "MIC" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$20, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "MIC" element
                     */
                    public void setMIC(java.lang.String mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$20, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$20);
                        }
                        target.setStringValue(mic);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "MIC" element
                     */
                    public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$20, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$20);
                        }
                        target.set(mic);
                      }
                    }
                    
                    /**
                     * Gets the "ISIN" element
                     */
                    public java.lang.String getISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$22, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ISIN" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$22, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ISIN" element
                     */
                    public void setISIN(java.lang.String isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$22, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$22);
                        }
                        target.setStringValue(isin);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ISIN" element
                     */
                    public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$22, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$22);
                        }
                        target.set(isin);
                      }
                    }
                    
                    /**
                     * Gets the "SecAddDef" element
                     */
                    public java.lang.String getSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$24, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SecAddDef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$24, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SecAddDef" element
                     */
                    public void setSecAddDef(java.lang.String secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$24, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$24);
                        }
                        target.setStringValue(secAddDef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SecAddDef" element
                     */
                    public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$24, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$24);
                        }
                        target.set(secAddDef);
                      }
                    }
                    
                    /**
                     * Gets the "Amount" element
                     */
                    public java.math.BigDecimal getAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$26, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$26, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Amount" element
                     */
                    public void setAmount(java.math.BigDecimal amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$26, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$26);
                        }
                        target.setBigDecimalValue(amount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$26, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$26);
                        }
                        target.set(amount);
                      }
                    }
                    
                    /**
                     * Gets the "SendInvsTaxNo" element
                     */
                    public java.lang.String getSendInvsTaxNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSTAXNO$28, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInvsTaxNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetSendInvsTaxNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TaxIdNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TaxIdNumber)get_store().find_element_user(SENDINVSTAXNO$28, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "SendInvsTaxNo" element
                     */
                    public boolean isSetSendInvsTaxNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(SENDINVSTAXNO$28) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "SendInvsTaxNo" element
                     */
                    public void setSendInvsTaxNo(java.lang.String sendInvsTaxNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSTAXNO$28, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSTAXNO$28);
                        }
                        target.setStringValue(sendInvsTaxNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInvsTaxNo" element
                     */
                    public void xsetSendInvsTaxNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber sendInvsTaxNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TaxIdNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TaxIdNumber)get_store().find_element_user(SENDINVSTAXNO$28, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TaxIdNumber)get_store().add_element_user(SENDINVSTAXNO$28);
                        }
                        target.set(sendInvsTaxNo);
                      }
                    }
                    
                    /**
                     * Unsets the "SendInvsTaxNo" element
                     */
                    public void unsetSendInvsTaxNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(SENDINVSTAXNO$28, 0);
                      }
                    }
                    
                    /**
                     * Gets the "PurchasingCost" element
                     */
                    public java.math.BigDecimal getPurchasingCost()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGCOST$30, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PurchasingCost" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetPurchasingCost()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(PURCHASINGCOST$30, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "PurchasingCost" element
                     */
                    public boolean isSetPurchasingCost()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PURCHASINGCOST$30) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "PurchasingCost" element
                     */
                    public void setPurchasingCost(java.math.BigDecimal purchasingCost)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGCOST$30, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURCHASINGCOST$30);
                        }
                        target.setBigDecimalValue(purchasingCost);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PurchasingCost" element
                     */
                    public void xsetPurchasingCost(tr.com.mkk.ksp.common.message.v0005.TLAmountType purchasingCost)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(PURCHASINGCOST$30, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().add_element_user(PURCHASINGCOST$30);
                        }
                        target.set(purchasingCost);
                      }
                    }
                    
                    /**
                     * Unsets the "PurchasingCost" element
                     */
                    public void unsetPurchasingCost()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PURCHASINGCOST$30, 0);
                      }
                    }
                    
                    /**
                     * Gets the "PurchasingDate" element
                     */
                    public java.lang.String getPurchasingDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGDATE$32, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PurchasingDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetPurchasingDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PURCHASINGDATE$32, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "PurchasingDate" element
                     */
                    public boolean isSetPurchasingDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PURCHASINGDATE$32) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "PurchasingDate" element
                     */
                    public void setPurchasingDate(java.lang.String purchasingDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGDATE$32, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURCHASINGDATE$32);
                        }
                        target.setStringValue(purchasingDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PurchasingDate" element
                     */
                    public void xsetPurchasingDate(tr.com.mkk.ksp.common.message.v0005.DateType purchasingDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PURCHASINGDATE$32, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(PURCHASINGDATE$32);
                        }
                        target.set(purchasingDate);
                      }
                    }
                    
                    /**
                     * Unsets the "PurchasingDate" element
                     */
                    public void unsetPurchasingDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PURCHASINGDATE$32, 0);
                      }
                    }
                    
                    /**
                     * Gets the "TaxRate" element
                     */
                    public java.math.BigDecimal getTaxRate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXRATE$34, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "TaxRate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.RatioType xgetTaxRate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.RatioType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.RatioType)get_store().find_element_user(TAXRATE$34, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "TaxRate" element
                     */
                    public boolean isSetTaxRate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(TAXRATE$34) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "TaxRate" element
                     */
                    public void setTaxRate(java.math.BigDecimal taxRate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXRATE$34, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXRATE$34);
                        }
                        target.setBigDecimalValue(taxRate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "TaxRate" element
                     */
                    public void xsetTaxRate(tr.com.mkk.ksp.common.message.v0005.RatioType taxRate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.RatioType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.RatioType)get_store().find_element_user(TAXRATE$34, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.RatioType)get_store().add_element_user(TAXRATE$34);
                        }
                        target.set(taxRate);
                      }
                    }
                    
                    /**
                     * Unsets the "TaxRate" element
                     */
                    public void unsetTaxRate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(TAXRATE$34, 0);
                      }
                    }
                }
                /**
                 * An XML TransferEntry(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class TransferEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry
                {
                    private static final long serialVersionUID = 1L;
                    
                    public TransferEntryImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName PROCESSTYPE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ProcessType");
                    private static final javax.xml.namespace.QName TRANSFERDATE$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "TransferDate");
                    private static final javax.xml.namespace.QName VALUEDATE$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName SENDINSTCODE$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName SENDINVSACCNO$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInvsAccNo");
                    private static final javax.xml.namespace.QName SENDINVSSUBACCNO$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInvsSubAccNo");
                    private static final javax.xml.namespace.QName SENDINVSREF$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInvsRef");
                    private static final javax.xml.namespace.QName SENDINVSREFKEY$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInvsRefKey");
                    private static final javax.xml.namespace.QName SENDINSTDESC$18 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInstDesc");
                    private static final javax.xml.namespace.QName SENDINVSDESC$20 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInvsDesc");
                    private static final javax.xml.namespace.QName RCVINSTCODE$22 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInstCode");
                    private static final javax.xml.namespace.QName RCVINSTREF$24 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInstRef");
                    private static final javax.xml.namespace.QName RCVINVSACCNO$26 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsAccNo");
                    private static final javax.xml.namespace.QName RCVINVSSUBACCNO$28 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsSubAccNo");
                    private static final javax.xml.namespace.QName RCVINVSNAME$30 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsName");
                    private static final javax.xml.namespace.QName RCVINVSSURNAME$32 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsSurname");
                    private static final javax.xml.namespace.QName RCVINVSTITLE$34 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsTitle");
                    private static final javax.xml.namespace.QName RCVINVSREGNO$36 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsRegNo");
                    private static final javax.xml.namespace.QName MIC$38 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$40 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$42 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName AMOUNT$44 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Amount");
                    private static final javax.xml.namespace.QName REASONCODE$46 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ReasonCode");
                    private static final javax.xml.namespace.QName BLOCKAGECODE$48 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "BlockageCode");
                    private static final javax.xml.namespace.QName ISPIECEBLOCKAGE$50 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsPieceBlockage");
                    private static final javax.xml.namespace.QName EARLIESTEXECUTIONTIME$52 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "EarliestExecutionTime");
                    private static final javax.xml.namespace.QName LASTEXECUTIONTIME$54 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "LastExecutionTime");
                    private static final javax.xml.namespace.QName EXPIRYDATE$56 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ExpiryDate");
                    private static final javax.xml.namespace.QName ISPIECETRANSFER$58 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsPieceTransfer");
                    private static final javax.xml.namespace.QName ISGUARANTEED$60 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsGuaranteed");
                    private static final javax.xml.namespace.QName ISIMMEDIATEORDER$62 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsImmediateOrder");
                    private static final javax.xml.namespace.QName PRIORITY$64 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Priority");
                    private static final javax.xml.namespace.QName RELATEDMSGID$66 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RelatedMsgId");
                    private static final javax.xml.namespace.QName RELATEDORDERSEQNO$68 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RelatedOrderSeqNo");
                    private static final javax.xml.namespace.QName SENDINVSTAXNO$70 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SendInvsTaxNo");
                    private static final javax.xml.namespace.QName PURCHASINGCOST$72 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "PurchasingCost");
                    private static final javax.xml.namespace.QName PURCHASINGDATE$74 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "PurchasingDate");
                    private static final javax.xml.namespace.QName TAXRATE$76 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "TaxRate");
                    
                    
                    /**
                     * Gets the "OrderSeqNo" element
                     */
                    public java.math.BigDecimal getOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "OrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "OrderSeqNo" element
                     */
                    public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.setBigDecimalValue(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "OrderSeqNo" element
                     */
                    public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.set(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Gets the "ProcessType" element
                     */
                    public java.lang.String getProcessType()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSTYPE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ProcessType" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType xgetProcessType()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType)get_store().find_element_user(PROCESSTYPE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ProcessType" element
                     */
                    public void setProcessType(java.lang.String processType)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSTYPE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSTYPE$2);
                        }
                        target.setStringValue(processType);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ProcessType" element
                     */
                    public void xsetProcessType(tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType processType)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType)get_store().find_element_user(PROCESSTYPE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType)get_store().add_element_user(PROCESSTYPE$2);
                        }
                        target.set(processType);
                      }
                    }
                    
                    /**
                     * Gets the "TransferDate" element
                     */
                    public java.lang.String getTransferDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERDATE$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "TransferDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetTransferDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TRANSFERDATE$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "TransferDate" element
                     */
                    public void setTransferDate(java.lang.String transferDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERDATE$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERDATE$4);
                        }
                        target.setStringValue(transferDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "TransferDate" element
                     */
                    public void xsetTransferDate(tr.com.mkk.ksp.common.message.v0005.DateType transferDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TRANSFERDATE$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TRANSFERDATE$4);
                        }
                        target.set(transferDate);
                      }
                    }
                    
                    /**
                     * Gets the "ValueDate" element
                     */
                    public java.lang.String getValueDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ValueDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ValueDate" element
                     */
                    public void setValueDate(java.lang.String valueDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$6);
                        }
                        target.setStringValue(valueDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ValueDate" element
                     */
                    public void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(VALUEDATE$6);
                        }
                        target.set(valueDate);
                      }
                    }
                    
                    /**
                     * Gets the "SendInstCode" element
                     */
                    public java.lang.String getSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInstCode" element
                     */
                    public void setSendInstCode(java.lang.String sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$8);
                        }
                        target.setStringValue(sendInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInstCode" element
                     */
                    public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$8);
                        }
                        target.set(sendInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "SendInvsAccNo" element
                     */
                    public java.lang.String getSendInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInvsAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetSendInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInvsAccNo" element
                     */
                    public void setSendInvsAccNo(java.lang.String sendInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSACCNO$10);
                        }
                        target.setStringValue(sendInvsAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInvsAccNo" element
                     */
                    public void xsetSendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber sendInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(SENDINVSACCNO$10);
                        }
                        target.set(sendInvsAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "SendInvsSubAccNo" element
                     */
                    public java.lang.String getSendInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$12, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInvsSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSendInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$12, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInvsSubAccNo" element
                     */
                    public void setSendInvsSubAccNo(java.lang.String sendInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSSUBACCNO$12);
                        }
                        target.setStringValue(sendInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInvsSubAccNo" element
                     */
                    public void xsetSendInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode sendInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SENDINVSSUBACCNO$12);
                        }
                        target.set(sendInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "SendInvsRef" element
                     */
                    public java.lang.String getSendInvsRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSREF$14, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInvsRef" element
                     */
                    public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef xgetSendInvsRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef)get_store().find_element_user(SENDINVSREF$14, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "SendInvsRef" element
                     */
                    public boolean isSetSendInvsRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(SENDINVSREF$14) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "SendInvsRef" element
                     */
                    public void setSendInvsRef(java.lang.String sendInvsRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSREF$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSREF$14);
                        }
                        target.setStringValue(sendInvsRef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInvsRef" element
                     */
                    public void xsetSendInvsRef(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef sendInvsRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef)get_store().find_element_user(SENDINVSREF$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef)get_store().add_element_user(SENDINVSREF$14);
                        }
                        target.set(sendInvsRef);
                      }
                    }
                    
                    /**
                     * Unsets the "SendInvsRef" element
                     */
                    public void unsetSendInvsRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(SENDINVSREF$14, 0);
                      }
                    }
                    
                    /**
                     * Gets the "SendInvsRefKey" element
                     */
                    public java.lang.String getSendInvsRefKey()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSREFKEY$16, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInvsRefKey" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.TransferInvestorReferenceKey xgetSendInvsRefKey()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TransferInvestorReferenceKey target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TransferInvestorReferenceKey)get_store().find_element_user(SENDINVSREFKEY$16, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "SendInvsRefKey" element
                     */
                    public boolean isSetSendInvsRefKey()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(SENDINVSREFKEY$16) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "SendInvsRefKey" element
                     */
                    public void setSendInvsRefKey(java.lang.String sendInvsRefKey)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSREFKEY$16, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSREFKEY$16);
                        }
                        target.setStringValue(sendInvsRefKey);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInvsRefKey" element
                     */
                    public void xsetSendInvsRefKey(tr.com.mkk.ksp.common.message.v0005.TransferInvestorReferenceKey sendInvsRefKey)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TransferInvestorReferenceKey target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TransferInvestorReferenceKey)get_store().find_element_user(SENDINVSREFKEY$16, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TransferInvestorReferenceKey)get_store().add_element_user(SENDINVSREFKEY$16);
                        }
                        target.set(sendInvsRefKey);
                      }
                    }
                    
                    /**
                     * Unsets the "SendInvsRefKey" element
                     */
                    public void unsetSendInvsRefKey()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(SENDINVSREFKEY$16, 0);
                      }
                    }
                    
                    /**
                     * Gets the "SendInstDesc" element
                     */
                    public java.lang.String getSendInstDesc()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTDESC$18, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInstDesc" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSendInstDesc()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SENDINSTDESC$18, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInstDesc" element
                     */
                    public void setSendInstDesc(java.lang.String sendInstDesc)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTDESC$18, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTDESC$18);
                        }
                        target.setStringValue(sendInstDesc);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInstDesc" element
                     */
                    public void xsetSendInstDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType sendInstDesc)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SENDINSTDESC$18, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().add_element_user(SENDINSTDESC$18);
                        }
                        target.set(sendInstDesc);
                      }
                    }
                    
                    /**
                     * Gets the "SendInvsDesc" element
                     */
                    public java.lang.String getSendInvsDesc()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSDESC$20, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInvsDesc" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSendInvsDesc()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SENDINVSDESC$20, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInvsDesc" element
                     */
                    public void setSendInvsDesc(java.lang.String sendInvsDesc)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSDESC$20, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSDESC$20);
                        }
                        target.setStringValue(sendInvsDesc);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInvsDesc" element
                     */
                    public void xsetSendInvsDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType sendInvsDesc)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SENDINVSDESC$20, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().add_element_user(SENDINVSDESC$20);
                        }
                        target.set(sendInvsDesc);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInstCode" element
                     */
                    public java.lang.String getRcvInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$22, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetRcvInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$22, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInstCode" element
                     */
                    public void setRcvInstCode(java.lang.String rcvInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$22, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$22);
                        }
                        target.setStringValue(rcvInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInstCode" element
                     */
                    public void xsetRcvInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode rcvInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$22, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$22);
                        }
                        target.set(rcvInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInstRef" element
                     */
                    public java.lang.String getRcvInstRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTREF$24, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInstRef" element
                     */
                    public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef xgetRcvInstRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef)get_store().find_element_user(RCVINSTREF$24, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RcvInstRef" element
                     */
                    public boolean isSetRcvInstRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RCVINSTREF$24) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInstRef" element
                     */
                    public void setRcvInstRef(java.lang.String rcvInstRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTREF$24, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTREF$24);
                        }
                        target.setStringValue(rcvInstRef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInstRef" element
                     */
                    public void xsetRcvInstRef(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef rcvInstRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef)get_store().find_element_user(RCVINSTREF$24, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef)get_store().add_element_user(RCVINSTREF$24);
                        }
                        target.set(rcvInstRef);
                      }
                    }
                    
                    /**
                     * Unsets the "RcvInstRef" element
                     */
                    public void unsetRcvInstRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RCVINSTREF$24, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInvsAccNo" element
                     */
                    public java.lang.String getRcvInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$26, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInvsAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetRcvInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$26, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RcvInvsAccNo" element
                     */
                    public boolean isSetRcvInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RCVINVSACCNO$26) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInvsAccNo" element
                     */
                    public void setRcvInvsAccNo(java.lang.String rcvInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$26, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSACCNO$26);
                        }
                        target.setStringValue(rcvInvsAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInvsAccNo" element
                     */
                    public void xsetRcvInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber rcvInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$26, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(RCVINVSACCNO$26);
                        }
                        target.set(rcvInvsAccNo);
                      }
                    }
                    
                    /**
                     * Unsets the "RcvInvsAccNo" element
                     */
                    public void unsetRcvInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RCVINVSACCNO$26, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInvsSubAccNo" element
                     */
                    public java.lang.String getRcvInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$28, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInvsSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetRcvInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$28, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RcvInvsSubAccNo" element
                     */
                    public boolean isSetRcvInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RCVINVSSUBACCNO$28) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInvsSubAccNo" element
                     */
                    public void setRcvInvsSubAccNo(java.lang.String rcvInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$28, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSUBACCNO$28);
                        }
                        target.setStringValue(rcvInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInvsSubAccNo" element
                     */
                    public void xsetRcvInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode rcvInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$28, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(RCVINVSSUBACCNO$28);
                        }
                        target.set(rcvInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Unsets the "RcvInvsSubAccNo" element
                     */
                    public void unsetRcvInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RCVINVSSUBACCNO$28, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInvsName" element
                     */
                    public java.lang.String getRcvInvsName()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSNAME$30, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInvsName" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsName()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(RCVINVSNAME$30, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RcvInvsName" element
                     */
                    public boolean isSetRcvInvsName()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RCVINVSNAME$30) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInvsName" element
                     */
                    public void setRcvInvsName(java.lang.String rcvInvsName)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSNAME$30, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSNAME$30);
                        }
                        target.setStringValue(rcvInvsName);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInvsName" element
                     */
                    public void xsetRcvInvsName(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsName)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(RCVINVSNAME$30, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().add_element_user(RCVINVSNAME$30);
                        }
                        target.set(rcvInvsName);
                      }
                    }
                    
                    /**
                     * Unsets the "RcvInvsName" element
                     */
                    public void unsetRcvInvsName()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RCVINVSNAME$30, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInvsSurname" element
                     */
                    public java.lang.String getRcvInvsSurname()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSURNAME$32, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInvsSurname" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsSurname()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(RCVINVSSURNAME$32, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RcvInvsSurname" element
                     */
                    public boolean isSetRcvInvsSurname()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RCVINVSSURNAME$32) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInvsSurname" element
                     */
                    public void setRcvInvsSurname(java.lang.String rcvInvsSurname)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSURNAME$32, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSURNAME$32);
                        }
                        target.setStringValue(rcvInvsSurname);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInvsSurname" element
                     */
                    public void xsetRcvInvsSurname(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsSurname)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(RCVINVSSURNAME$32, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().add_element_user(RCVINVSSURNAME$32);
                        }
                        target.set(rcvInvsSurname);
                      }
                    }
                    
                    /**
                     * Unsets the "RcvInvsSurname" element
                     */
                    public void unsetRcvInvsSurname()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RCVINVSSURNAME$32, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInvsTitle" element
                     */
                    public java.lang.String getRcvInvsTitle()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSTITLE$34, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInvsTitle" element
                     */
                    public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle xgetRcvInvsTitle()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle)get_store().find_element_user(RCVINVSTITLE$34, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RcvInvsTitle" element
                     */
                    public boolean isSetRcvInvsTitle()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RCVINVSTITLE$34) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInvsTitle" element
                     */
                    public void setRcvInvsTitle(java.lang.String rcvInvsTitle)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSTITLE$34, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSTITLE$34);
                        }
                        target.setStringValue(rcvInvsTitle);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInvsTitle" element
                     */
                    public void xsetRcvInvsTitle(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle rcvInvsTitle)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle)get_store().find_element_user(RCVINVSTITLE$34, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle)get_store().add_element_user(RCVINVSTITLE$34);
                        }
                        target.set(rcvInvsTitle);
                      }
                    }
                    
                    /**
                     * Unsets the "RcvInvsTitle" element
                     */
                    public void unsetRcvInvsTitle()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RCVINVSTITLE$34, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RcvInvsRegNo" element
                     */
                    public java.lang.String getRcvInvsRegNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSREGNO$36, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RcvInvsRegNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRcvInvsRegNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(RCVINVSREGNO$36, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RcvInvsRegNo" element
                     */
                    public boolean isSetRcvInvsRegNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RCVINVSREGNO$36) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "RcvInvsRegNo" element
                     */
                    public void setRcvInvsRegNo(java.lang.String rcvInvsRegNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSREGNO$36, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSREGNO$36);
                        }
                        target.setStringValue(rcvInvsRegNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RcvInvsRegNo" element
                     */
                    public void xsetRcvInvsRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber rcvInvsRegNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(RCVINVSREGNO$36, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(RCVINVSREGNO$36);
                        }
                        target.set(rcvInvsRegNo);
                      }
                    }
                    
                    /**
                     * Unsets the "RcvInvsRegNo" element
                     */
                    public void unsetRcvInvsRegNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RCVINVSREGNO$36, 0);
                      }
                    }
                    
                    /**
                     * Gets the "MIC" element
                     */
                    public java.lang.String getMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$38, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "MIC" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$38, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "MIC" element
                     */
                    public void setMIC(java.lang.String mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$38, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$38);
                        }
                        target.setStringValue(mic);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "MIC" element
                     */
                    public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$38, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$38);
                        }
                        target.set(mic);
                      }
                    }
                    
                    /**
                     * Gets the "ISIN" element
                     */
                    public java.lang.String getISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$40, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ISIN" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$40, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ISIN" element
                     */
                    public void setISIN(java.lang.String isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$40, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$40);
                        }
                        target.setStringValue(isin);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ISIN" element
                     */
                    public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$40, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$40);
                        }
                        target.set(isin);
                      }
                    }
                    
                    /**
                     * Gets the "SecAddDef" element
                     */
                    public java.lang.String getSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$42, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SecAddDef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$42, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SecAddDef" element
                     */
                    public void setSecAddDef(java.lang.String secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$42, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$42);
                        }
                        target.setStringValue(secAddDef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SecAddDef" element
                     */
                    public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$42, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$42);
                        }
                        target.set(secAddDef);
                      }
                    }
                    
                    /**
                     * Gets the "Amount" element
                     */
                    public java.math.BigDecimal getAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$44, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$44, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Amount" element
                     */
                    public void setAmount(java.math.BigDecimal amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$44, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$44);
                        }
                        target.setBigDecimalValue(amount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$44, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$44);
                        }
                        target.set(amount);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONCODE$46, 0);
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
                    public tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode xgetReasonCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode)get_store().find_element_user(REASONCODE$46, 0);
                        return target;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONCODE$46, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REASONCODE$46);
                        }
                        target.setStringValue(reasonCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ReasonCode" element
                     */
                    public void xsetReasonCode(tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode reasonCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode)get_store().find_element_user(REASONCODE$46, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode)get_store().add_element_user(REASONCODE$46);
                        }
                        target.set(reasonCode);
                      }
                    }
                    
                    /**
                     * Gets the "BlockageCode" element
                     */
                    public java.lang.String getBlockageCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGECODE$48, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "BlockageCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SecurityTransferBlockageCode xgetBlockageCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityTransferBlockageCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferBlockageCode)get_store().find_element_user(BLOCKAGECODE$48, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "BlockageCode" element
                     */
                    public void setBlockageCode(java.lang.String blockageCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGECODE$48, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLOCKAGECODE$48);
                        }
                        target.setStringValue(blockageCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "BlockageCode" element
                     */
                    public void xsetBlockageCode(tr.com.mkk.ksp.common.message.v0005.SecurityTransferBlockageCode blockageCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityTransferBlockageCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferBlockageCode)get_store().find_element_user(BLOCKAGECODE$48, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityTransferBlockageCode)get_store().add_element_user(BLOCKAGECODE$48);
                        }
                        target.set(blockageCode);
                      }
                    }
                    
                    /**
                     * Gets the "IsPieceBlockage" element
                     */
                    public java.lang.String getIsPieceBlockage()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPIECEBLOCKAGE$50, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsPieceBlockage" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPieceBlockage()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPIECEBLOCKAGE$50, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "IsPieceBlockage" element
                     */
                    public boolean isSetIsPieceBlockage()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(ISPIECEBLOCKAGE$50) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "IsPieceBlockage" element
                     */
                    public void setIsPieceBlockage(java.lang.String isPieceBlockage)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPIECEBLOCKAGE$50, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISPIECEBLOCKAGE$50);
                        }
                        target.setStringValue(isPieceBlockage);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsPieceBlockage" element
                     */
                    public void xsetIsPieceBlockage(tr.com.mkk.ksp.common.message.v0005.YesNo isPieceBlockage)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPIECEBLOCKAGE$50, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISPIECEBLOCKAGE$50);
                        }
                        target.set(isPieceBlockage);
                      }
                    }
                    
                    /**
                     * Unsets the "IsPieceBlockage" element
                     */
                    public void unsetIsPieceBlockage()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(ISPIECEBLOCKAGE$50, 0);
                      }
                    }
                    
                    /**
                     * Gets the "EarliestExecutionTime" element
                     */
                    public java.lang.String getEarliestExecutionTime()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EARLIESTEXECUTIONTIME$52, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "EarliestExecutionTime" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetEarliestExecutionTime()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(EARLIESTEXECUTIONTIME$52, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "EarliestExecutionTime" element
                     */
                    public void setEarliestExecutionTime(java.lang.String earliestExecutionTime)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EARLIESTEXECUTIONTIME$52, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EARLIESTEXECUTIONTIME$52);
                        }
                        target.setStringValue(earliestExecutionTime);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "EarliestExecutionTime" element
                     */
                    public void xsetEarliestExecutionTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType earliestExecutionTime)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(EARLIESTEXECUTIONTIME$52, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(EARLIESTEXECUTIONTIME$52);
                        }
                        target.set(earliestExecutionTime);
                      }
                    }
                    
                    /**
                     * Gets the "LastExecutionTime" element
                     */
                    public java.lang.String getLastExecutionTime()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTEXECUTIONTIME$54, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "LastExecutionTime" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetLastExecutionTime()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(LASTEXECUTIONTIME$54, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "LastExecutionTime" element
                     */
                    public void setLastExecutionTime(java.lang.String lastExecutionTime)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTEXECUTIONTIME$54, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTEXECUTIONTIME$54);
                        }
                        target.setStringValue(lastExecutionTime);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "LastExecutionTime" element
                     */
                    public void xsetLastExecutionTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType lastExecutionTime)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(LASTEXECUTIONTIME$54, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(LASTEXECUTIONTIME$54);
                        }
                        target.set(lastExecutionTime);
                      }
                    }
                    
                    /**
                     * Gets the "ExpiryDate" element
                     */
                    public java.lang.String getExpiryDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPIRYDATE$56, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ExpiryDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetExpiryDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(EXPIRYDATE$56, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ExpiryDate" element
                     */
                    public void setExpiryDate(java.lang.String expiryDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPIRYDATE$56, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPIRYDATE$56);
                        }
                        target.setStringValue(expiryDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ExpiryDate" element
                     */
                    public void xsetExpiryDate(tr.com.mkk.ksp.common.message.v0005.DateType expiryDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(EXPIRYDATE$56, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(EXPIRYDATE$56);
                        }
                        target.set(expiryDate);
                      }
                    }
                    
                    /**
                     * Gets the "IsPieceTransfer" element
                     */
                    public java.lang.String getIsPieceTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPIECETRANSFER$58, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsPieceTransfer" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPieceTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPIECETRANSFER$58, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "IsPieceTransfer" element
                     */
                    public boolean isSetIsPieceTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(ISPIECETRANSFER$58) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "IsPieceTransfer" element
                     */
                    public void setIsPieceTransfer(java.lang.String isPieceTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPIECETRANSFER$58, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISPIECETRANSFER$58);
                        }
                        target.setStringValue(isPieceTransfer);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsPieceTransfer" element
                     */
                    public void xsetIsPieceTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isPieceTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPIECETRANSFER$58, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISPIECETRANSFER$58);
                        }
                        target.set(isPieceTransfer);
                      }
                    }
                    
                    /**
                     * Unsets the "IsPieceTransfer" element
                     */
                    public void unsetIsPieceTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(ISPIECETRANSFER$58, 0);
                      }
                    }
                    
                    /**
                     * Gets the "IsGuaranteed" element
                     */
                    public java.lang.String getIsGuaranteed()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISGUARANTEED$60, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsGuaranteed" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsGuaranteed()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISGUARANTEED$60, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "IsGuaranteed" element
                     */
                    public boolean isSetIsGuaranteed()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(ISGUARANTEED$60) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "IsGuaranteed" element
                     */
                    public void setIsGuaranteed(java.lang.String isGuaranteed)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISGUARANTEED$60, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISGUARANTEED$60);
                        }
                        target.setStringValue(isGuaranteed);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsGuaranteed" element
                     */
                    public void xsetIsGuaranteed(tr.com.mkk.ksp.common.message.v0005.YesNo isGuaranteed)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISGUARANTEED$60, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISGUARANTEED$60);
                        }
                        target.set(isGuaranteed);
                      }
                    }
                    
                    /**
                     * Unsets the "IsGuaranteed" element
                     */
                    public void unsetIsGuaranteed()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(ISGUARANTEED$60, 0);
                      }
                    }
                    
                    /**
                     * Gets the "IsImmediateOrder" element
                     */
                    public java.lang.String getIsImmediateOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIMMEDIATEORDER$62, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsImmediateOrder" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsImmediateOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISIMMEDIATEORDER$62, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "IsImmediateOrder" element
                     */
                    public boolean isSetIsImmediateOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(ISIMMEDIATEORDER$62) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "IsImmediateOrder" element
                     */
                    public void setIsImmediateOrder(java.lang.String isImmediateOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIMMEDIATEORDER$62, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIMMEDIATEORDER$62);
                        }
                        target.setStringValue(isImmediateOrder);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsImmediateOrder" element
                     */
                    public void xsetIsImmediateOrder(tr.com.mkk.ksp.common.message.v0005.YesNo isImmediateOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISIMMEDIATEORDER$62, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISIMMEDIATEORDER$62);
                        }
                        target.set(isImmediateOrder);
                      }
                    }
                    
                    /**
                     * Unsets the "IsImmediateOrder" element
                     */
                    public void unsetIsImmediateOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(ISIMMEDIATEORDER$62, 0);
                      }
                    }
                    
                    /**
                     * Gets the "Priority" element
                     */
                    public int getPriority()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRIORITY$64, 0);
                        if (target == null)
                        {
                          return 0;
                        }
                        return target.getIntValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Priority" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberPriority xgetPriority()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberPriority target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberPriority)get_store().find_element_user(PRIORITY$64, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Priority" element
                     */
                    public void setPriority(int priority)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRIORITY$64, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRIORITY$64);
                        }
                        target.setIntValue(priority);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Priority" element
                     */
                    public void xsetPriority(tr.com.mkk.ksp.common.message.v0005.MemberPriority priority)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberPriority target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberPriority)get_store().find_element_user(PRIORITY$64, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberPriority)get_store().add_element_user(PRIORITY$64);
                        }
                        target.set(priority);
                      }
                    }
                    
                    /**
                     * Gets the "RelatedMsgId" element
                     */
                    public java.math.BigInteger getRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$66, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigIntegerValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedMsgId" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$66, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RelatedMsgId" element
                     */
                    public boolean isSetRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RELATEDMSGID$66) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedMsgId" element
                     */
                    public void setRelatedMsgId(java.math.BigInteger relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$66, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$66);
                        }
                        target.setBigIntegerValue(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedMsgId" element
                     */
                    public void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$66, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$66);
                        }
                        target.set(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Unsets the "RelatedMsgId" element
                     */
                    public void unsetRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RELATEDMSGID$66, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RelatedOrderSeqNo" element
                     */
                    public java.math.BigDecimal getRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$68, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$68, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RelatedOrderSeqNo" element
                     */
                    public boolean isSetRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RELATEDORDERSEQNO$68) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedOrderSeqNo" element
                     */
                    public void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$68, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDORDERSEQNO$68);
                        }
                        target.setBigDecimalValue(relatedOrderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$68, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RELATEDORDERSEQNO$68);
                        }
                        target.set(relatedOrderSeqNo);
                      }
                    }
                    
                    /**
                     * Unsets the "RelatedOrderSeqNo" element
                     */
                    public void unsetRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RELATEDORDERSEQNO$68, 0);
                      }
                    }
                    
                    /**
                     * Gets the "SendInvsTaxNo" element
                     */
                    public java.lang.String getSendInvsTaxNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSTAXNO$70, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInvsTaxNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetSendInvsTaxNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TaxIdNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TaxIdNumber)get_store().find_element_user(SENDINVSTAXNO$70, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "SendInvsTaxNo" element
                     */
                    public boolean isSetSendInvsTaxNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(SENDINVSTAXNO$70) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "SendInvsTaxNo" element
                     */
                    public void setSendInvsTaxNo(java.lang.String sendInvsTaxNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSTAXNO$70, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSTAXNO$70);
                        }
                        target.setStringValue(sendInvsTaxNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInvsTaxNo" element
                     */
                    public void xsetSendInvsTaxNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber sendInvsTaxNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TaxIdNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TaxIdNumber)get_store().find_element_user(SENDINVSTAXNO$70, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TaxIdNumber)get_store().add_element_user(SENDINVSTAXNO$70);
                        }
                        target.set(sendInvsTaxNo);
                      }
                    }
                    
                    /**
                     * Unsets the "SendInvsTaxNo" element
                     */
                    public void unsetSendInvsTaxNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(SENDINVSTAXNO$70, 0);
                      }
                    }
                    
                    /**
                     * Gets the "PurchasingCost" element
                     */
                    public java.math.BigDecimal getPurchasingCost()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGCOST$72, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PurchasingCost" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetPurchasingCost()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(PURCHASINGCOST$72, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "PurchasingCost" element
                     */
                    public boolean isSetPurchasingCost()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PURCHASINGCOST$72) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "PurchasingCost" element
                     */
                    public void setPurchasingCost(java.math.BigDecimal purchasingCost)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGCOST$72, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURCHASINGCOST$72);
                        }
                        target.setBigDecimalValue(purchasingCost);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PurchasingCost" element
                     */
                    public void xsetPurchasingCost(tr.com.mkk.ksp.common.message.v0005.TLAmountType purchasingCost)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(PURCHASINGCOST$72, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().add_element_user(PURCHASINGCOST$72);
                        }
                        target.set(purchasingCost);
                      }
                    }
                    
                    /**
                     * Unsets the "PurchasingCost" element
                     */
                    public void unsetPurchasingCost()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PURCHASINGCOST$72, 0);
                      }
                    }
                    
                    /**
                     * Gets the "PurchasingDate" element
                     */
                    public java.lang.String getPurchasingDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGDATE$74, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PurchasingDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetPurchasingDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PURCHASINGDATE$74, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "PurchasingDate" element
                     */
                    public boolean isSetPurchasingDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PURCHASINGDATE$74) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "PurchasingDate" element
                     */
                    public void setPurchasingDate(java.lang.String purchasingDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGDATE$74, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURCHASINGDATE$74);
                        }
                        target.setStringValue(purchasingDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PurchasingDate" element
                     */
                    public void xsetPurchasingDate(tr.com.mkk.ksp.common.message.v0005.DateType purchasingDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PURCHASINGDATE$74, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(PURCHASINGDATE$74);
                        }
                        target.set(purchasingDate);
                      }
                    }
                    
                    /**
                     * Unsets the "PurchasingDate" element
                     */
                    public void unsetPurchasingDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PURCHASINGDATE$74, 0);
                      }
                    }
                    
                    /**
                     * Gets the "TaxRate" element
                     */
                    public java.math.BigDecimal getTaxRate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXRATE$76, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "TaxRate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.RatioType xgetTaxRate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.RatioType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.RatioType)get_store().find_element_user(TAXRATE$76, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "TaxRate" element
                     */
                    public boolean isSetTaxRate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(TAXRATE$76) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "TaxRate" element
                     */
                    public void setTaxRate(java.math.BigDecimal taxRate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXRATE$76, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXRATE$76);
                        }
                        target.setBigDecimalValue(taxRate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "TaxRate" element
                     */
                    public void xsetTaxRate(tr.com.mkk.ksp.common.message.v0005.RatioType taxRate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.RatioType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.RatioType)get_store().find_element_user(TAXRATE$76, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.RatioType)get_store().add_element_user(TAXRATE$76);
                        }
                        target.set(taxRate);
                      }
                    }
                    
                    /**
                     * Unsets the "TaxRate" element
                     */
                    public void unsetTaxRate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(TAXRATE$76, 0);
                      }
                    }
                    /**
                     * An XML SendInvsRef(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument$SecurityTransferMessage$SecurityTransferBody$SecurityTransfer$TransferEntry$SendInvsRef.
                     */
                    public static class SendInvsRefImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public SendInvsRefImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, false);
                      }
                      
                      protected SendInvsRefImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                    }
                    /**
                     * An XML RcvInstRef(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument$SecurityTransferMessage$SecurityTransferBody$SecurityTransfer$TransferEntry$RcvInstRef.
                     */
                    public static class RcvInstRefImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public RcvInstRefImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, false);
                      }
                      
                      protected RcvInstRefImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                    }
                    /**
                     * An XML RcvInvsTitle(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument$SecurityTransferMessage$SecurityTransferBody$SecurityTransfer$TransferEntry$RcvInvsTitle.
                     */
                    public static class RcvInvsTitleImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public RcvInvsTitleImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, false);
                      }
                      
                      protected RcvInvsTitleImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                    }
                }
                /**
                 * An XML ProcessTransfer(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ProcessTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ProcessTransferImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName RELATEDMSGID$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RelatedMsgId");
                    private static final javax.xml.namespace.QName RELATEDORDERSEQNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RelatedOrderSeqNo");
                    private static final javax.xml.namespace.QName EXPLANATION$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Explanation");
                    
                    
                    /**
                     * Gets the "OrderSeqNo" element
                     */
                    public java.math.BigDecimal getOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "OrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "OrderSeqNo" element
                     */
                    public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.setBigDecimalValue(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "OrderSeqNo" element
                     */
                    public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.set(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Gets the "RelatedMsgId" element
                     */
                    public java.math.BigInteger getRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigIntegerValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedMsgId" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedMsgId" element
                     */
                    public void setRelatedMsgId(java.math.BigInteger relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$2);
                        }
                        target.setBigIntegerValue(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedMsgId" element
                     */
                    public void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$2);
                        }
                        target.set(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Gets the "RelatedOrderSeqNo" element
                     */
                    public java.math.BigDecimal getRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedOrderSeqNo" element
                     */
                    public void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDORDERSEQNO$4);
                        }
                        target.setBigDecimalValue(relatedOrderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RELATEDORDERSEQNO$4);
                        }
                        target.set(relatedOrderSeqNo);
                      }
                    }
                    
                    /**
                     * Gets the "Explanation" element
                     */
                    public java.lang.String getExplanation()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Explanation" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetExplanation()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().find_element_user(EXPLANATION$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "Explanation" element
                     */
                    public boolean isSetExplanation()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(EXPLANATION$6) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "Explanation" element
                     */
                    public void setExplanation(java.lang.String explanation)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPLANATION$6);
                        }
                        target.setStringValue(explanation);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Explanation" element
                     */
                    public void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.DescriptionType explanation)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().find_element_user(EXPLANATION$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().add_element_user(EXPLANATION$6);
                        }
                        target.set(explanation);
                      }
                    }
                    
                    /**
                     * Unsets the "Explanation" element
                     */
                    public void unsetExplanation()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(EXPLANATION$6, 0);
                      }
                    }
                }
                /**
                 * An XML CancelRequestOrder(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class CancelRequestOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public CancelRequestOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName RELATEDMSGID$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RelatedMsgId");
                    private static final javax.xml.namespace.QName RELATEDORDERSEQNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RelatedOrderSeqNo");
                    private static final javax.xml.namespace.QName ISCOMPLETEDPARTCANCEL$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsCompletedPartCancel");
                    private static final javax.xml.namespace.QName EXPLANATION$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Explanation");
                    
                    
                    /**
                     * Gets the "OrderSeqNo" element
                     */
                    public java.math.BigDecimal getOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "OrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "OrderSeqNo" element
                     */
                    public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.setBigDecimalValue(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "OrderSeqNo" element
                     */
                    public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.set(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Gets the "RelatedMsgId" element
                     */
                    public java.math.BigInteger getRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigIntegerValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedMsgId" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedMsgId" element
                     */
                    public void setRelatedMsgId(java.math.BigInteger relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$2);
                        }
                        target.setBigIntegerValue(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedMsgId" element
                     */
                    public void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$2);
                        }
                        target.set(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Gets the "RelatedOrderSeqNo" element
                     */
                    public java.math.BigDecimal getRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedOrderSeqNo" element
                     */
                    public void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDORDERSEQNO$4);
                        }
                        target.setBigDecimalValue(relatedOrderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RELATEDORDERSEQNO$4);
                        }
                        target.set(relatedOrderSeqNo);
                      }
                    }
                    
                    /**
                     * Gets the "IsCompletedPartCancel" element
                     */
                    public java.lang.String getIsCompletedPartCancel()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCOMPLETEDPARTCANCEL$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsCompletedPartCancel" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsCompletedPartCancel()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCOMPLETEDPARTCANCEL$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "IsCompletedPartCancel" element
                     */
                    public void setIsCompletedPartCancel(java.lang.String isCompletedPartCancel)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCOMPLETEDPARTCANCEL$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISCOMPLETEDPARTCANCEL$6);
                        }
                        target.setStringValue(isCompletedPartCancel);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsCompletedPartCancel" element
                     */
                    public void xsetIsCompletedPartCancel(tr.com.mkk.ksp.common.message.v0005.YesNo isCompletedPartCancel)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCOMPLETEDPARTCANCEL$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISCOMPLETEDPARTCANCEL$6);
                        }
                        target.set(isCompletedPartCancel);
                      }
                    }
                    
                    /**
                     * Gets the "Explanation" element
                     */
                    public java.lang.String getExplanation()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Explanation" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetExplanation()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().find_element_user(EXPLANATION$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "Explanation" element
                     */
                    public boolean isSetExplanation()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(EXPLANATION$8) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "Explanation" element
                     */
                    public void setExplanation(java.lang.String explanation)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPLANATION$8);
                        }
                        target.setStringValue(explanation);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Explanation" element
                     */
                    public void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.DescriptionType explanation)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().find_element_user(EXPLANATION$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().add_element_user(EXPLANATION$8);
                        }
                        target.set(explanation);
                      }
                    }
                    
                    /**
                     * Unsets the "Explanation" element
                     */
                    public void unsetExplanation()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(EXPLANATION$8, 0);
                      }
                    }
                }
                /**
                 * An XML ReceiveAccount(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ReceiveAccountImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ReceiveAccountImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName RELATEDMSGID$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RelatedMsgId");
                    private static final javax.xml.namespace.QName RELATEDORDERSEQNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RelatedOrderSeqNo");
                    private static final javax.xml.namespace.QName TOTALACCOUNTNUMBER$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "TotalAccountNumber");
                    private static final javax.xml.namespace.QName RCVACCOUNTORDER$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvAccountOrder");
                    
                    
                    /**
                     * Gets the "RelatedMsgId" element
                     */
                    public java.math.BigInteger getRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigIntegerValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedMsgId" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedMsgId" element
                     */
                    public void setRelatedMsgId(java.math.BigInteger relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$0);
                        }
                        target.setBigIntegerValue(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedMsgId" element
                     */
                    public void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$0);
                        }
                        target.set(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Gets the "RelatedOrderSeqNo" element
                     */
                    public java.math.BigDecimal getRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedOrderSeqNo" element
                     */
                    public void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDORDERSEQNO$2);
                        }
                        target.setBigDecimalValue(relatedOrderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RELATEDORDERSEQNO$2);
                        }
                        target.set(relatedOrderSeqNo);
                      }
                    }
                    
                    /**
                     * Gets the "TotalAccountNumber" element
                     */
                    public java.math.BigDecimal getTotalAccountNumber()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALACCOUNTNUMBER$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "TotalAccountNumber" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotalAccountNumber()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTALACCOUNTNUMBER$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "TotalAccountNumber" element
                     */
                    public void setTotalAccountNumber(java.math.BigDecimal totalAccountNumber)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALACCOUNTNUMBER$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALACCOUNTNUMBER$4);
                        }
                        target.setBigDecimalValue(totalAccountNumber);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "TotalAccountNumber" element
                     */
                    public void xsetTotalAccountNumber(tr.com.mkk.ksp.common.message.v0005.CRINumber totalAccountNumber)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTALACCOUNTNUMBER$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TOTALACCOUNTNUMBER$4);
                        }
                        target.set(totalAccountNumber);
                      }
                    }
                    
                    /**
                     * Gets array of all "RcvAccountOrder" elements
                     */
                    public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder[] getRcvAccountOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(RCVACCOUNTORDER$6, targetList);
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "RcvAccountOrder" element
                     */
                    public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder getRcvAccountOrderArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder)get_store().find_element_user(RCVACCOUNTORDER$6, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "RcvAccountOrder" element
                     */
                    public int sizeOfRcvAccountOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(RCVACCOUNTORDER$6);
                      }
                    }
                    
                    /**
                     * Sets array of all "RcvAccountOrder" element
                     */
                    public void setRcvAccountOrderArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder[] rcvAccountOrderArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(rcvAccountOrderArray, RCVACCOUNTORDER$6);
                      }
                    }
                    
                    /**
                     * Sets ith "RcvAccountOrder" element
                     */
                    public void setRcvAccountOrderArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder rcvAccountOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder)get_store().find_element_user(RCVACCOUNTORDER$6, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(rcvAccountOrder);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "RcvAccountOrder" element
                     */
                    public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder insertNewRcvAccountOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder)get_store().insert_element_user(RCVACCOUNTORDER$6, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "RcvAccountOrder" element
                     */
                    public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder addNewRcvAccountOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder target = null;
                        target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder)get_store().add_element_user(RCVACCOUNTORDER$6);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "RcvAccountOrder" element
                     */
                    public void removeRcvAccountOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(RCVACCOUNTORDER$6, i);
                      }
                    }
                    /**
                     * An XML RcvAccountOrder(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class RcvAccountOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public RcvAccountOrderImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "OrderSeqNo");
                      private static final javax.xml.namespace.QName RCVINVSACCNO$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsAccNo");
                      private static final javax.xml.namespace.QName RCVINVSSUBACCNO$4 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "RcvInvsSubAccNo");
                      private static final javax.xml.namespace.QName AMOUNT$6 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Amount");
                      
                      
                      /**
                       * Gets the "OrderSeqNo" element
                       */
                      public java.math.BigDecimal getOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "OrderSeqNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "OrderSeqNo" element
                       */
                      public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                          }
                          target.setBigDecimalValue(orderSeqNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "OrderSeqNo" element
                       */
                      public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                          }
                          target.set(orderSeqNo);
                        }
                      }
                      
                      /**
                       * Gets the "RcvInvsAccNo" element
                       */
                      public java.lang.String getRcvInvsAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "RcvInvsAccNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetRcvInvsAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "RcvInvsAccNo" element
                       */
                      public void setRcvInvsAccNo(java.lang.String rcvInvsAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSACCNO$2);
                          }
                          target.setStringValue(rcvInvsAccNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "RcvInvsAccNo" element
                       */
                      public void xsetRcvInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber rcvInvsAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(RCVINVSACCNO$2);
                          }
                          target.set(rcvInvsAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "RcvInvsSubAccNo" element
                       */
                      public java.lang.String getRcvInvsSubAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$4, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "RcvInvsSubAccNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetRcvInvsSubAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$4, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "RcvInvsSubAccNo" element
                       */
                      public void setRcvInvsSubAccNo(java.lang.String rcvInvsSubAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$4, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSUBACCNO$4);
                          }
                          target.setStringValue(rcvInvsSubAccNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "RcvInvsSubAccNo" element
                       */
                      public void xsetRcvInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode rcvInvsSubAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$4, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(RCVINVSSUBACCNO$4);
                          }
                          target.set(rcvInvsSubAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "Amount" element
                       */
                      public java.math.BigDecimal getAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "Amount" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "Amount" element
                       */
                      public void setAmount(java.math.BigDecimal amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$6);
                          }
                          target.setBigDecimalValue(amount);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Amount" element
                       */
                      public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$6);
                          }
                          target.set(amount);
                        }
                      }
                    }
                }
            }
            /**
             * An XML MbrStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
             *
             * This is a complex type.
             */
            public static class MbrStrategyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy
            {
                private static final long serialVersionUID = 1L;
                
                public MbrStrategyImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName USERSECURITYLIMITDETAILS$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "UserSecurityLimitDetails");
                private static final javax.xml.namespace.QName USERINSTRUCTIONSTRATEGY$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "UserInstructionStrategy");
                private static final javax.xml.namespace.QName INVESTORSTRATEGY$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "InvestorStrategy");
                private static final javax.xml.namespace.QName MEMBERSTRATEGY$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "MemberStrategy");
                private static final javax.xml.namespace.QName SECURITYLIMITDETAILS$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "SecurityLimitDetails");
                private static final javax.xml.namespace.QName AKSKOTOTRANSSTRATEGY$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "AkSkOtoTransStrategy");
                
                
                /**
                 * Gets array of all "UserSecurityLimitDetails" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails[] getUserSecurityLimitDetailsArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(USERSECURITYLIMITDETAILS$0, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "UserSecurityLimitDetails" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails getUserSecurityLimitDetailsArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails)get_store().find_element_user(USERSECURITYLIMITDETAILS$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "UserSecurityLimitDetails" element
                 */
                public int sizeOfUserSecurityLimitDetailsArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(USERSECURITYLIMITDETAILS$0);
                    }
                }
                
                /**
                 * Sets array of all "UserSecurityLimitDetails" element
                 */
                public void setUserSecurityLimitDetailsArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails[] userSecurityLimitDetailsArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(userSecurityLimitDetailsArray, USERSECURITYLIMITDETAILS$0);
                    }
                }
                
                /**
                 * Sets ith "UserSecurityLimitDetails" element
                 */
                public void setUserSecurityLimitDetailsArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails userSecurityLimitDetails)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails)get_store().find_element_user(USERSECURITYLIMITDETAILS$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(userSecurityLimitDetails);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "UserSecurityLimitDetails" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails insertNewUserSecurityLimitDetails(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails)get_store().insert_element_user(USERSECURITYLIMITDETAILS$0, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "UserSecurityLimitDetails" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails addNewUserSecurityLimitDetails()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails)get_store().add_element_user(USERSECURITYLIMITDETAILS$0);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "UserSecurityLimitDetails" element
                 */
                public void removeUserSecurityLimitDetails(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(USERSECURITYLIMITDETAILS$0, i);
                    }
                }
                
                /**
                 * Gets array of all "UserInstructionStrategy" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy[] getUserInstructionStrategyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(USERINSTRUCTIONSTRATEGY$2, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "UserInstructionStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy getUserInstructionStrategyArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy)get_store().find_element_user(USERINSTRUCTIONSTRATEGY$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "UserInstructionStrategy" element
                 */
                public int sizeOfUserInstructionStrategyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(USERINSTRUCTIONSTRATEGY$2);
                    }
                }
                
                /**
                 * Sets array of all "UserInstructionStrategy" element
                 */
                public void setUserInstructionStrategyArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy[] userInstructionStrategyArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(userInstructionStrategyArray, USERINSTRUCTIONSTRATEGY$2);
                    }
                }
                
                /**
                 * Sets ith "UserInstructionStrategy" element
                 */
                public void setUserInstructionStrategyArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy userInstructionStrategy)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy)get_store().find_element_user(USERINSTRUCTIONSTRATEGY$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(userInstructionStrategy);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "UserInstructionStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy insertNewUserInstructionStrategy(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy)get_store().insert_element_user(USERINSTRUCTIONSTRATEGY$2, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "UserInstructionStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy addNewUserInstructionStrategy()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy)get_store().add_element_user(USERINSTRUCTIONSTRATEGY$2);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "UserInstructionStrategy" element
                 */
                public void removeUserInstructionStrategy(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(USERINSTRUCTIONSTRATEGY$2, i);
                    }
                }
                
                /**
                 * Gets array of all "InvestorStrategy" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy[] getInvestorStrategyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(INVESTORSTRATEGY$4, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "InvestorStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy getInvestorStrategyArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy)get_store().find_element_user(INVESTORSTRATEGY$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "InvestorStrategy" element
                 */
                public int sizeOfInvestorStrategyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVESTORSTRATEGY$4);
                    }
                }
                
                /**
                 * Sets array of all "InvestorStrategy" element
                 */
                public void setInvestorStrategyArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy[] investorStrategyArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(investorStrategyArray, INVESTORSTRATEGY$4);
                    }
                }
                
                /**
                 * Sets ith "InvestorStrategy" element
                 */
                public void setInvestorStrategyArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy investorStrategy)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy)get_store().find_element_user(INVESTORSTRATEGY$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(investorStrategy);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InvestorStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy insertNewInvestorStrategy(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy)get_store().insert_element_user(INVESTORSTRATEGY$4, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InvestorStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy addNewInvestorStrategy()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy)get_store().add_element_user(INVESTORSTRATEGY$4);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "InvestorStrategy" element
                 */
                public void removeInvestorStrategy(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVESTORSTRATEGY$4, i);
                    }
                }
                
                /**
                 * Gets array of all "MemberStrategy" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy[] getMemberStrategyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(MEMBERSTRATEGY$6, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "MemberStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy getMemberStrategyArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy)get_store().find_element_user(MEMBERSTRATEGY$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "MemberStrategy" element
                 */
                public int sizeOfMemberStrategyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MEMBERSTRATEGY$6);
                    }
                }
                
                /**
                 * Sets array of all "MemberStrategy" element
                 */
                public void setMemberStrategyArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy[] memberStrategyArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(memberStrategyArray, MEMBERSTRATEGY$6);
                    }
                }
                
                /**
                 * Sets ith "MemberStrategy" element
                 */
                public void setMemberStrategyArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy memberStrategy)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy)get_store().find_element_user(MEMBERSTRATEGY$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(memberStrategy);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MemberStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy insertNewMemberStrategy(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy)get_store().insert_element_user(MEMBERSTRATEGY$6, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MemberStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy addNewMemberStrategy()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy)get_store().add_element_user(MEMBERSTRATEGY$6);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "MemberStrategy" element
                 */
                public void removeMemberStrategy(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MEMBERSTRATEGY$6, i);
                    }
                }
                
                /**
                 * Gets array of all "SecurityLimitDetails" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails[] getSecurityLimitDetailsArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(SECURITYLIMITDETAILS$8, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "SecurityLimitDetails" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails getSecurityLimitDetailsArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails)get_store().find_element_user(SECURITYLIMITDETAILS$8, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "SecurityLimitDetails" element
                 */
                public int sizeOfSecurityLimitDetailsArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SECURITYLIMITDETAILS$8);
                    }
                }
                
                /**
                 * Sets array of all "SecurityLimitDetails" element
                 */
                public void setSecurityLimitDetailsArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails[] securityLimitDetailsArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(securityLimitDetailsArray, SECURITYLIMITDETAILS$8);
                    }
                }
                
                /**
                 * Sets ith "SecurityLimitDetails" element
                 */
                public void setSecurityLimitDetailsArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails securityLimitDetails)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails)get_store().find_element_user(SECURITYLIMITDETAILS$8, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(securityLimitDetails);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "SecurityLimitDetails" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails insertNewSecurityLimitDetails(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails)get_store().insert_element_user(SECURITYLIMITDETAILS$8, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "SecurityLimitDetails" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails addNewSecurityLimitDetails()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails)get_store().add_element_user(SECURITYLIMITDETAILS$8);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "SecurityLimitDetails" element
                 */
                public void removeSecurityLimitDetails(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SECURITYLIMITDETAILS$8, i);
                    }
                }
                
                /**
                 * Gets array of all "AkSkOtoTransStrategy" elements
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy[] getAkSkOtoTransStrategyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(AKSKOTOTRANSSTRATEGY$10, targetList);
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy[] result = new tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "AkSkOtoTransStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy getAkSkOtoTransStrategyArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy)get_store().find_element_user(AKSKOTOTRANSSTRATEGY$10, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "AkSkOtoTransStrategy" element
                 */
                public int sizeOfAkSkOtoTransStrategyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(AKSKOTOTRANSSTRATEGY$10);
                    }
                }
                
                /**
                 * Sets array of all "AkSkOtoTransStrategy" element
                 */
                public void setAkSkOtoTransStrategyArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy[] akSkOtoTransStrategyArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(akSkOtoTransStrategyArray, AKSKOTOTRANSSTRATEGY$10);
                    }
                }
                
                /**
                 * Sets ith "AkSkOtoTransStrategy" element
                 */
                public void setAkSkOtoTransStrategyArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy akSkOtoTransStrategy)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy)get_store().find_element_user(AKSKOTOTRANSSTRATEGY$10, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(akSkOtoTransStrategy);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "AkSkOtoTransStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy insertNewAkSkOtoTransStrategy(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy)get_store().insert_element_user(AKSKOTOTRANSSTRATEGY$10, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "AkSkOtoTransStrategy" element
                 */
                public tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy addNewAkSkOtoTransStrategy()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy target = null;
                      target = (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy)get_store().add_element_user(AKSKOTOTRANSSTRATEGY$10);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "AkSkOtoTransStrategy" element
                 */
                public void removeAkSkOtoTransStrategy(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(AKSKOTOTRANSSTRATEGY$10, i);
                    }
                }
                /**
                 * An XML UserSecurityLimitDetails(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class UserSecurityLimitDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails
                {
                    private static final long serialVersionUID = 1L;
                    
                    public UserSecurityLimitDetailsImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MEMBER$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Member");
                    private static final javax.xml.namespace.QName USERCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "UserCode");
                    private static final javax.xml.namespace.QName CURRENCY$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Currency");
                    private static final javax.xml.namespace.QName AMOUNT$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Amount");
                    
                    
                    /**
                     * Gets the "Member" element
                     */
                    public java.lang.String getMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBER$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Member" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBER$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Member" element
                     */
                    public void setMember(java.lang.String member)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBER$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBER$0);
                        }
                        target.setStringValue(member);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Member" element
                     */
                    public void xsetMember(tr.com.mkk.ksp.common.message.v0005.MemberCode member)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBER$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBER$0);
                        }
                        target.set(member);
                      }
                    }
                    
                    /**
                     * Gets the "UserCode" element
                     */
                    public java.lang.String getUserCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USERCODE$2, 0);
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
                    public tr.com.mkk.ksp.common.message.v0005.UserType xgetUserCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.UserType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.UserType)get_store().find_element_user(USERCODE$2, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USERCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USERCODE$2);
                        }
                        target.setStringValue(userCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "UserCode" element
                     */
                    public void xsetUserCode(tr.com.mkk.ksp.common.message.v0005.UserType userCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.UserType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.UserType)get_store().find_element_user(USERCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.UserType)get_store().add_element_user(USERCODE$2);
                        }
                        target.set(userCode);
                      }
                    }
                    
                    /**
                     * Gets the "Currency" element
                     */
                    public java.lang.String getCurrency()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Currency" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Currency" element
                     */
                    public void setCurrency(java.lang.String currency)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCY$4);
                        }
                        target.setStringValue(currency);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Currency" element
                     */
                    public void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().add_element_user(CURRENCY$4);
                        }
                        target.set(currency);
                      }
                    }
                    
                    /**
                     * Gets the "Amount" element
                     */
                    public java.math.BigDecimal getAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Amount" element
                     */
                    public void setAmount(java.math.BigDecimal amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$6);
                        }
                        target.setBigDecimalValue(amount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$6);
                        }
                        target.set(amount);
                      }
                    }
                }
                /**
                 * An XML UserInstructionStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class UserInstructionStrategyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy
                {
                    private static final long serialVersionUID = 1L;
                    
                    public UserInstructionStrategyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MEMBER$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Member");
                    private static final javax.xml.namespace.QName TYPE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Type");
                    private static final javax.xml.namespace.QName FUNCTION$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Function");
                    private static final javax.xml.namespace.QName USERCODE$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "UserCode");
                    private static final javax.xml.namespace.QName FORMEMBER$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ForMember");
                    
                    
                    /**
                     * Gets the "Member" element
                     */
                    public java.lang.String getMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBER$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Member" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBER$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Member" element
                     */
                    public void setMember(java.lang.String member)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBER$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBER$0);
                        }
                        target.setStringValue(member);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Member" element
                     */
                    public void xsetMember(tr.com.mkk.ksp.common.message.v0005.MemberCode member)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBER$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBER$0);
                        }
                        target.set(member);
                      }
                    }
                    
                    /**
                     * Gets the "Type" element
                     */
                    public java.lang.String getType()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Type" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageTypeCode xgetType()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageTypeCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageTypeCode)get_store().find_element_user(TYPE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Type" element
                     */
                    public void setType(java.lang.String type)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TYPE$2);
                        }
                        target.setStringValue(type);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Type" element
                     */
                    public void xsetType(tr.com.mkk.ksp.common.message.v0005.MessageTypeCode type)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageTypeCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageTypeCode)get_store().find_element_user(TYPE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageTypeCode)get_store().add_element_user(TYPE$2);
                        }
                        target.set(type);
                      }
                    }
                    
                    /**
                     * Gets the "Function" element
                     */
                    public java.lang.String getFunction()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTION$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Function" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetFunction()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(FUNCTION$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Function" element
                     */
                    public void setFunction(java.lang.String function)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTION$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNCTION$4);
                        }
                        target.setStringValue(function);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Function" element
                     */
                    public void xsetFunction(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode function)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(FUNCTION$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().add_element_user(FUNCTION$4);
                        }
                        target.set(function);
                      }
                    }
                    
                    /**
                     * Gets the "UserCode" element
                     */
                    public java.lang.String getUserCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USERCODE$6, 0);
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
                    public tr.com.mkk.ksp.common.message.v0005.UserType xgetUserCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.UserType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.UserType)get_store().find_element_user(USERCODE$6, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USERCODE$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USERCODE$6);
                        }
                        target.setStringValue(userCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "UserCode" element
                     */
                    public void xsetUserCode(tr.com.mkk.ksp.common.message.v0005.UserType userCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.UserType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.UserType)get_store().find_element_user(USERCODE$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.UserType)get_store().add_element_user(USERCODE$6);
                        }
                        target.set(userCode);
                      }
                    }
                    
                    /**
                     * Gets array of all "ForMember" elements
                     */
                    public java.lang.String[] getForMemberArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(FORMEMBER$8, targetList);
                        java.lang.String[] result = new java.lang.String[targetList.size()];
                        for (int i = 0, len = targetList.size() ; i < len ; i++)
                            result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "ForMember" element
                     */
                    public java.lang.String getForMemberArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMEMBER$8, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) array of all "ForMember" elements
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode[] xgetForMemberArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(FORMEMBER$8, targetList);
                        tr.com.mkk.ksp.common.message.v0005.MemberCode[] result = new tr.com.mkk.ksp.common.message.v0005.MemberCode[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets (as xml) ith "ForMember" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMemberArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMEMBER$8, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return (tr.com.mkk.ksp.common.message.v0005.MemberCode)target;
                      }
                    }
                    
                    /**
                     * Returns number of "ForMember" element
                     */
                    public int sizeOfForMemberArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(FORMEMBER$8);
                      }
                    }
                    
                    /**
                     * Sets array of all "ForMember" element
                     */
                    public void setForMemberArray(java.lang.String[] forMemberArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(forMemberArray, FORMEMBER$8);
                      }
                    }
                    
                    /**
                     * Sets ith "ForMember" element
                     */
                    public void setForMemberArray(int i, java.lang.String forMember)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMEMBER$8, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.setStringValue(forMember);
                      }
                    }
                    
                    /**
                     * Sets (as xml) array of all "ForMember" element
                     */
                    public void xsetForMemberArray(tr.com.mkk.ksp.common.message.v0005.MemberCode[]forMemberArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(forMemberArray, FORMEMBER$8);
                      }
                    }
                    
                    /**
                     * Sets (as xml) ith "ForMember" element
                     */
                    public void xsetForMemberArray(int i, tr.com.mkk.ksp.common.message.v0005.MemberCode forMember)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMEMBER$8, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(forMember);
                      }
                    }
                    
                    /**
                     * Inserts the value as the ith "ForMember" element
                     */
                    public void insertForMember(int i, java.lang.String forMember)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = 
                          (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(FORMEMBER$8, i);
                        target.setStringValue(forMember);
                      }
                    }
                    
                    /**
                     * Appends the value as the last "ForMember" element
                     */
                    public void addForMember(java.lang.String forMember)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMEMBER$8);
                        target.setStringValue(forMember);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "ForMember" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode insertNewForMember(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().insert_element_user(FORMEMBER$8, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "ForMember" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode addNewForMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(FORMEMBER$8);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "ForMember" element
                     */
                    public void removeForMember(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(FORMEMBER$8, i);
                      }
                    }
                }
                /**
                 * An XML InvestorStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class InvestorStrategyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy
                {
                    private static final long serialVersionUID = 1L;
                    
                    public InvestorStrategyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MBRCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "MbrCode");
                    private static final javax.xml.namespace.QName FORMBRCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ForMbrCode");
                    private static final javax.xml.namespace.QName ACCNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "AccNo");
                    
                    
                    /**
                     * Gets the "MbrCode" element
                     */
                    public java.lang.String getMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MBRCODE$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MBRCODE$0);
                        }
                        target.set(mbrCode);
                      }
                    }
                    
                    /**
                     * Gets the "ForMbrCode" element
                     */
                    public java.lang.String getForMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMBRCODE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ForMbrCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMBRCODE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ForMbrCode" element
                     */
                    public void setForMbrCode(java.lang.String forMbrCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMBRCODE$2);
                        }
                        target.setStringValue(forMbrCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ForMbrCode" element
                     */
                    public void xsetForMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forMbrCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(FORMBRCODE$2);
                        }
                        target.set(forMbrCode);
                      }
                    }
                    
                    /**
                     * Gets the "AccNo" element
                     */
                    public java.lang.String getAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCNO$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "AccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCNO$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "AccNo" element
                     */
                    public void setAccNo(java.lang.String accNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCNO$4);
                        }
                        target.setStringValue(accNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "AccNo" element
                     */
                    public void xsetAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(ACCNO$4);
                        }
                        target.set(accNo);
                      }
                    }
                }
                /**
                 * An XML MemberStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class MemberStrategyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy
                {
                    private static final long serialVersionUID = 1L;
                    
                    public MemberStrategyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName FORINSTCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ForInstCode");
                    private static final javax.xml.namespace.QName ISDIRECTTRANSFER$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsDirectTransfer");
                    private static final javax.xml.namespace.QName DIRECTTRANSFERSTRATEGY$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "DirectTransferStrategy");
                    private static final javax.xml.namespace.QName ISCOUNTERAPPTRANSFER$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsCounterAppTransfer");
                    private static final javax.xml.namespace.QName COUNTERAPPTRANSFERSTRATEGY$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "CounterAppTransferStrategy");
                    private static final javax.xml.namespace.QName ISCOUNTERENTEREDTRANSFER$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsCounterEnteredTransfer");
                    private static final javax.xml.namespace.QName ISMIXEDTRANSFER$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsMixedTransfer");
                    private static final javax.xml.namespace.QName ISCUSTOMERINFODISPLAY$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "IsCustomerInfoDisplay");
                    private static final javax.xml.namespace.QName DAILYTRANSACTIONLIMIT$18 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "DailyTransactionLimit");
                    
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    public java.lang.String getInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "InstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "InstCode" element
                     */
                    public void setInstCode(java.lang.String instCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$0);
                        }
                        target.setStringValue(instCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "InstCode" element
                     */
                    public void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$0);
                        }
                        target.set(instCode);
                      }
                    }
                    
                    /**
                     * Gets the "ForInstCode" element
                     */
                    public java.lang.String getForInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORINSTCODE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ForInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORINSTCODE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ForInstCode" element
                     */
                    public void setForInstCode(java.lang.String forInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORINSTCODE$2);
                        }
                        target.setStringValue(forInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ForInstCode" element
                     */
                    public void xsetForInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(FORINSTCODE$2);
                        }
                        target.set(forInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "IsDirectTransfer" element
                     */
                    public java.lang.String getIsDirectTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISDIRECTTRANSFER$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsDirectTransfer" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsDirectTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISDIRECTTRANSFER$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "IsDirectTransfer" element
                     */
                    public void setIsDirectTransfer(java.lang.String isDirectTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISDIRECTTRANSFER$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISDIRECTTRANSFER$4);
                        }
                        target.setStringValue(isDirectTransfer);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsDirectTransfer" element
                     */
                    public void xsetIsDirectTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isDirectTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISDIRECTTRANSFER$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISDIRECTTRANSFER$4);
                        }
                        target.set(isDirectTransfer);
                      }
                    }
                    
                    /**
                     * Gets the "DirectTransferStrategy" element
                     */
                    public java.lang.String getDirectTransferStrategy()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTTRANSFERSTRATEGY$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "DirectTransferStrategy" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.TransferStrategyType xgetDirectTransferStrategy()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TransferStrategyType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TransferStrategyType)get_store().find_element_user(DIRECTTRANSFERSTRATEGY$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "DirectTransferStrategy" element
                     */
                    public void setDirectTransferStrategy(java.lang.String directTransferStrategy)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTTRANSFERSTRATEGY$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DIRECTTRANSFERSTRATEGY$6);
                        }
                        target.setStringValue(directTransferStrategy);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "DirectTransferStrategy" element
                     */
                    public void xsetDirectTransferStrategy(tr.com.mkk.ksp.common.message.v0005.TransferStrategyType directTransferStrategy)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TransferStrategyType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TransferStrategyType)get_store().find_element_user(DIRECTTRANSFERSTRATEGY$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TransferStrategyType)get_store().add_element_user(DIRECTTRANSFERSTRATEGY$6);
                        }
                        target.set(directTransferStrategy);
                      }
                    }
                    
                    /**
                     * Gets the "IsCounterAppTransfer" element
                     */
                    public java.lang.String getIsCounterAppTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCOUNTERAPPTRANSFER$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsCounterAppTransfer" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsCounterAppTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCOUNTERAPPTRANSFER$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "IsCounterAppTransfer" element
                     */
                    public void setIsCounterAppTransfer(java.lang.String isCounterAppTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCOUNTERAPPTRANSFER$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISCOUNTERAPPTRANSFER$8);
                        }
                        target.setStringValue(isCounterAppTransfer);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsCounterAppTransfer" element
                     */
                    public void xsetIsCounterAppTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isCounterAppTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCOUNTERAPPTRANSFER$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISCOUNTERAPPTRANSFER$8);
                        }
                        target.set(isCounterAppTransfer);
                      }
                    }
                    
                    /**
                     * Gets the "CounterAppTransferStrategy" element
                     */
                    public java.lang.String getCounterAppTransferStrategy()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTERAPPTRANSFERSTRATEGY$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CounterAppTransferStrategy" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.TransferStrategyType xgetCounterAppTransferStrategy()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TransferStrategyType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TransferStrategyType)get_store().find_element_user(COUNTERAPPTRANSFERSTRATEGY$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CounterAppTransferStrategy" element
                     */
                    public void setCounterAppTransferStrategy(java.lang.String counterAppTransferStrategy)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTERAPPTRANSFERSTRATEGY$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTERAPPTRANSFERSTRATEGY$10);
                        }
                        target.setStringValue(counterAppTransferStrategy);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CounterAppTransferStrategy" element
                     */
                    public void xsetCounterAppTransferStrategy(tr.com.mkk.ksp.common.message.v0005.TransferStrategyType counterAppTransferStrategy)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.TransferStrategyType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.TransferStrategyType)get_store().find_element_user(COUNTERAPPTRANSFERSTRATEGY$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TransferStrategyType)get_store().add_element_user(COUNTERAPPTRANSFERSTRATEGY$10);
                        }
                        target.set(counterAppTransferStrategy);
                      }
                    }
                    
                    /**
                     * Gets the "IsCounterEnteredTransfer" element
                     */
                    public java.lang.String getIsCounterEnteredTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCOUNTERENTEREDTRANSFER$12, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsCounterEnteredTransfer" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsCounterEnteredTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCOUNTERENTEREDTRANSFER$12, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "IsCounterEnteredTransfer" element
                     */
                    public void setIsCounterEnteredTransfer(java.lang.String isCounterEnteredTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCOUNTERENTEREDTRANSFER$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISCOUNTERENTEREDTRANSFER$12);
                        }
                        target.setStringValue(isCounterEnteredTransfer);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsCounterEnteredTransfer" element
                     */
                    public void xsetIsCounterEnteredTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isCounterEnteredTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCOUNTERENTEREDTRANSFER$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISCOUNTERENTEREDTRANSFER$12);
                        }
                        target.set(isCounterEnteredTransfer);
                      }
                    }
                    
                    /**
                     * Gets the "IsMixedTransfer" element
                     */
                    public java.lang.String getIsMixedTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISMIXEDTRANSFER$14, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsMixedTransfer" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsMixedTransfer()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISMIXEDTRANSFER$14, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "IsMixedTransfer" element
                     */
                    public void setIsMixedTransfer(java.lang.String isMixedTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISMIXEDTRANSFER$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISMIXEDTRANSFER$14);
                        }
                        target.setStringValue(isMixedTransfer);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsMixedTransfer" element
                     */
                    public void xsetIsMixedTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isMixedTransfer)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISMIXEDTRANSFER$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISMIXEDTRANSFER$14);
                        }
                        target.set(isMixedTransfer);
                      }
                    }
                    
                    /**
                     * Gets the "IsCustomerInfoDisplay" element
                     */
                    public java.lang.String getIsCustomerInfoDisplay()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCUSTOMERINFODISPLAY$16, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IsCustomerInfoDisplay" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsCustomerInfoDisplay()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCUSTOMERINFODISPLAY$16, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "IsCustomerInfoDisplay" element
                     */
                    public void setIsCustomerInfoDisplay(java.lang.String isCustomerInfoDisplay)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCUSTOMERINFODISPLAY$16, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISCUSTOMERINFODISPLAY$16);
                        }
                        target.setStringValue(isCustomerInfoDisplay);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IsCustomerInfoDisplay" element
                     */
                    public void xsetIsCustomerInfoDisplay(tr.com.mkk.ksp.common.message.v0005.YesNo isCustomerInfoDisplay)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCUSTOMERINFODISPLAY$16, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISCUSTOMERINFODISPLAY$16);
                        }
                        target.set(isCustomerInfoDisplay);
                      }
                    }
                    
                    /**
                     * Gets the "DailyTransactionLimit" element
                     */
                    public java.math.BigDecimal getDailyTransactionLimit()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAILYTRANSACTIONLIMIT$18, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "DailyTransactionLimit" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetDailyTransactionLimit()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(DAILYTRANSACTIONLIMIT$18, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "DailyTransactionLimit" element
                     */
                    public void setDailyTransactionLimit(java.math.BigDecimal dailyTransactionLimit)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAILYTRANSACTIONLIMIT$18, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAILYTRANSACTIONLIMIT$18);
                        }
                        target.setBigDecimalValue(dailyTransactionLimit);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "DailyTransactionLimit" element
                     */
                    public void xsetDailyTransactionLimit(tr.com.mkk.ksp.common.message.v0005.AmountType dailyTransactionLimit)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(DAILYTRANSACTIONLIMIT$18, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(DAILYTRANSACTIONLIMIT$18);
                        }
                        target.set(dailyTransactionLimit);
                      }
                    }
                }
                /**
                 * An XML SecurityLimitDetails(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class SecurityLimitDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails
                {
                    private static final long serialVersionUID = 1L;
                    
                    public SecurityLimitDetailsImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MEMBER$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Member");
                    private static final javax.xml.namespace.QName FORMEMBER$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ForMember");
                    private static final javax.xml.namespace.QName MIC$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName AMOUNT$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "Amount");
                    
                    
                    /**
                     * Gets the "Member" element
                     */
                    public java.lang.String getMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBER$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Member" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBER$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Member" element
                     */
                    public void setMember(java.lang.String member)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBER$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBER$0);
                        }
                        target.setStringValue(member);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Member" element
                     */
                    public void xsetMember(tr.com.mkk.ksp.common.message.v0005.MemberCode member)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBER$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBER$0);
                        }
                        target.set(member);
                      }
                    }
                    
                    /**
                     * Gets the "ForMember" element
                     */
                    public java.lang.String getForMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMEMBER$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ForMember" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMEMBER$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ForMember" element
                     */
                    public void setForMember(java.lang.String forMember)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMEMBER$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMEMBER$2);
                        }
                        target.setStringValue(forMember);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ForMember" element
                     */
                    public void xsetForMember(tr.com.mkk.ksp.common.message.v0005.MemberCode forMember)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMEMBER$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(FORMEMBER$2);
                        }
                        target.set(forMember);
                      }
                    }
                    
                    /**
                     * Gets the "MIC" element
                     */
                    public java.lang.String getMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "MIC" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "MIC" element
                     */
                    public void setMIC(java.lang.String mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$4);
                        }
                        target.setStringValue(mic);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "MIC" element
                     */
                    public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$4);
                        }
                        target.set(mic);
                      }
                    }
                    
                    /**
                     * Gets the "ISIN" element
                     */
                    public java.lang.String getISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ISIN" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ISIN" element
                     */
                    public void setISIN(java.lang.String isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$6);
                        }
                        target.setStringValue(isin);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ISIN" element
                     */
                    public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$6);
                        }
                        target.set(isin);
                      }
                    }
                    
                    /**
                     * Gets the "Amount" element
                     */
                    public java.math.BigDecimal getAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Amount" element
                     */
                    public void setAmount(java.math.BigDecimal amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$8);
                        }
                        target.setBigDecimalValue(amount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$8);
                        }
                        target.set(amount);
                      }
                    }
                }
                /**
                 * An XML AkSkOtoTransStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class AkSkOtoTransStrategyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy
                {
                    private static final long serialVersionUID = 1L;
                    
                    public AkSkOtoTransStrategyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MBRCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "MbrCode");
                    private static final javax.xml.namespace.QName FORMBRCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "ForMbrCode");
                    private static final javax.xml.namespace.QName ACCNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KT/v0_005", "AccNo");
                    
                    
                    /**
                     * Gets the "MbrCode" element
                     */
                    public java.lang.String getMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MBRCODE$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MBRCODE$0);
                        }
                        target.set(mbrCode);
                      }
                    }
                    
                    /**
                     * Gets the "ForMbrCode" element
                     */
                    public java.lang.String getForMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMBRCODE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ForMbrCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMBRCODE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ForMbrCode" element
                     */
                    public void setForMbrCode(java.lang.String forMbrCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMBRCODE$2);
                        }
                        target.setStringValue(forMbrCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ForMbrCode" element
                     */
                    public void xsetForMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forMbrCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(FORMBRCODE$2);
                        }
                        target.set(forMbrCode);
                      }
                    }
                    
                    /**
                     * Gets the "AccNo" element
                     */
                    public java.lang.String getAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCNO$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "AccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCNO$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "AccNo" element
                     */
                    public void setAccNo(java.lang.String accNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCNO$4);
                        }
                        target.setStringValue(accNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "AccNo" element
                     */
                    public void xsetAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(ACCNO$4);
                        }
                        target.set(accNo);
                      }
                    }
                }
            }
        }
    }
}
