/*
 * An XML document type.
 * Localname: OSBAMessage
 * Namespace: http://ksp.mkk.com.tr/transfer/message/OI/v0_005
 * Java type: tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.oi.v0005.impl;
/**
 * A document containing one OSBAMessage(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005) element.
 *
 * This is a complex type.
 */
public class OSBAMessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public OSBAMessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OSBAMESSAGE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "OSBAMessage");
    
    
    /**
     * Gets the "OSBAMessage" element
     */
    public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage getOSBAMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage target = null;
            target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage)get_store().find_element_user(OSBAMESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "OSBAMessage" element
     */
    public void setOSBAMessage(tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage osbaMessage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage target = null;
            target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage)get_store().find_element_user(OSBAMESSAGE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage)get_store().add_element_user(OSBAMESSAGE$0);
            }
            target.set(osbaMessage);
        }
    }
    
    /**
     * Appends and returns a new empty "OSBAMessage" element
     */
    public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage addNewOSBAMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage target = null;
            target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage)get_store().add_element_user(OSBAMESSAGE$0);
            return target;
        }
    }
    /**
     * An XML OSBAMessage(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005).
     *
     * This is a complex type.
     */
    public static class OSBAMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage
    {
        private static final long serialVersionUID = 1L;
        
        public OSBAMessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName OSBABODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "OSBABody");
        
        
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
         * Gets the "OSBABody" element
         */
        public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody getOSBABody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody target = null;
                target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody)get_store().find_element_user(OSBABODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "OSBABody" element
         */
        public void setOSBABody(tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody osbaBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody target = null;
                target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody)get_store().find_element_user(OSBABODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody)get_store().add_element_user(OSBABODY$2);
                }
                target.set(osbaBody);
            }
        }
        
        /**
         * Appends and returns a new empty "OSBABody" element
         */
        public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody addNewOSBABody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody target = null;
                target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody)get_store().add_element_user(OSBABODY$2);
                return target;
            }
        }
        /**
         * An XML OSBABody(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005).
         *
         * This is a complex type.
         */
        public static class OSBABodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody
        {
            private static final long serialVersionUID = 1L;
            
            public OSBABodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName OSBAREFUND$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "OSBARefund");
            private static final javax.xml.namespace.QName REPONETCSV$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "RepoNetCSV");
            
            
            /**
             * Gets array of all "OSBARefund" elements
             */
            public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund[] getOSBARefundArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(OSBAREFUND$0, targetList);
                    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund[] result = new tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "OSBARefund" element
             */
            public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund getOSBARefundArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund target = null;
                    target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund)get_store().find_element_user(OSBAREFUND$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "OSBARefund" element
             */
            public int sizeOfOSBARefundArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(OSBAREFUND$0);
                }
            }
            
            /**
             * Sets array of all "OSBARefund" element
             */
            public void setOSBARefundArray(tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund[] osbaRefundArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(osbaRefundArray, OSBAREFUND$0);
                }
            }
            
            /**
             * Sets ith "OSBARefund" element
             */
            public void setOSBARefundArray(int i, tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund osbaRefund)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund target = null;
                    target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund)get_store().find_element_user(OSBAREFUND$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(osbaRefund);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "OSBARefund" element
             */
            public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund insertNewOSBARefund(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund target = null;
                    target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund)get_store().insert_element_user(OSBAREFUND$0, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "OSBARefund" element
             */
            public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund addNewOSBARefund()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund target = null;
                    target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund)get_store().add_element_user(OSBAREFUND$0);
                    return target;
                }
            }
            
            /**
             * Removes the ith "OSBARefund" element
             */
            public void removeOSBARefund(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(OSBAREFUND$0, i);
                }
            }
            
            /**
             * Gets the "RepoNetCSV" element
             */
            public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV getRepoNetCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV target = null;
                    target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV)get_store().find_element_user(REPONETCSV$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "RepoNetCSV" element
             */
            public boolean isSetRepoNetCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(REPONETCSV$2) != 0;
                }
            }
            
            /**
             * Sets the "RepoNetCSV" element
             */
            public void setRepoNetCSV(tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV repoNetCSV)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV target = null;
                    target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV)get_store().find_element_user(REPONETCSV$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV)get_store().add_element_user(REPONETCSV$2);
                    }
                    target.set(repoNetCSV);
                }
            }
            
            /**
             * Appends and returns a new empty "RepoNetCSV" element
             */
            public tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV addNewRepoNetCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV target = null;
                    target = (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV)get_store().add_element_user(REPONETCSV$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "RepoNetCSV" element
             */
            public void unsetRepoNetCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(REPONETCSV$2, 0);
                }
            }
            /**
             * An XML OSBARefund(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005).
             *
             * This is a complex type.
             */
            public static class OSBARefundImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund
            {
                private static final long serialVersionUID = 1L;
                
                public OSBARefundImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName TRANSFERDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "TransferDate");
                private static final javax.xml.namespace.QName OSBAOPTYPE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "OSBAOpType");
                private static final javax.xml.namespace.QName INVESTMENTFUNDCHMBRCODE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "InvestmentFundCHMbrCode");
                private static final javax.xml.namespace.QName SENDINSTCODE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "SendInstCode");
                private static final javax.xml.namespace.QName SENDINVSACCNO$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "SendInvsAccNo");
                private static final javax.xml.namespace.QName SENDINVSSUBACCNO$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "SendInvsSubAccNo");
                private static final javax.xml.namespace.QName RCVINSTCODE$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "RcvInstCode");
                private static final javax.xml.namespace.QName RCVINVSACCNO$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "RcvInvsAccNo");
                private static final javax.xml.namespace.QName RCVINVSSUBACCNO$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "RcvInvsSubAccNo");
                private static final javax.xml.namespace.QName ISIN$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$24 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "Amount");
                
                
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
                 * Gets the "OSBAOpType" element
                 */
                public java.lang.String getOSBAOpType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OSBAOPTYPE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "OSBAOpType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.OSBAOpType xgetOSBAOpType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.OSBAOpType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.OSBAOpType)get_store().find_element_user(OSBAOPTYPE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "OSBAOpType" element
                 */
                public void setOSBAOpType(java.lang.String osbaOpType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OSBAOPTYPE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OSBAOPTYPE$4);
                      }
                      target.setStringValue(osbaOpType);
                    }
                }
                
                /**
                 * Sets (as xml) the "OSBAOpType" element
                 */
                public void xsetOSBAOpType(tr.com.mkk.ksp.common.message.v0005.OSBAOpType osbaOpType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.OSBAOpType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.OSBAOpType)get_store().find_element_user(OSBAOPTYPE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.OSBAOpType)get_store().add_element_user(OSBAOPTYPE$4);
                      }
                      target.set(osbaOpType);
                    }
                }
                
                /**
                 * Gets the "InvestmentFundCHMbrCode" element
                 */
                public java.lang.String getInvestmentFundCHMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvestmentFundCHMbrCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CHMemberCode xgetInvestmentFundCHMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CHMemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "InvestmentFundCHMbrCode" element
                 */
                public boolean isSetInvestmentFundCHMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVESTMENTFUNDCHMBRCODE$6) != 0;
                    }
                }
                
                /**
                 * Sets the "InvestmentFundCHMbrCode" element
                 */
                public void setInvestmentFundCHMbrCode(java.lang.String investmentFundCHMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVESTMENTFUNDCHMBRCODE$6);
                      }
                      target.setStringValue(investmentFundCHMbrCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvestmentFundCHMbrCode" element
                 */
                public void xsetInvestmentFundCHMbrCode(tr.com.mkk.ksp.common.message.v0005.CHMemberCode investmentFundCHMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CHMemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().add_element_user(INVESTMENTFUNDCHMBRCODE$6);
                      }
                      target.set(investmentFundCHMbrCode);
                    }
                }
                
                /**
                 * Unsets the "InvestmentFundCHMbrCode" element
                 */
                public void unsetInvestmentFundCHMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVESTMENTFUNDCHMBRCODE$6, 0);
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
                 * Gets the "RcvInstCode" element
                 */
                public java.lang.String getRcvInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$14, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$14);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$16, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$16, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSACCNO$16);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(RCVINVSACCNO$16);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$18, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$18, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSUBACCNO$18);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(RCVINVSSUBACCNO$18);
                      }
                      target.set(rcvInvsSubAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$20, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$20, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$20);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$20, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$20);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$22, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$22, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$22, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$22);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$22, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$22);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$24, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$24, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$24, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$24);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$24, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$24);
                      }
                      target.set(amount);
                    }
                }
            }
            /**
             * An XML RepoNetCSV(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005).
             *
             * This is a complex type.
             */
            public static class RepoNetCSVImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV
            {
                private static final long serialVersionUID = 1L;
                
                public RepoNetCSVImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SETTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "SettDate");
                private static final javax.xml.namespace.QName MIC$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "MIC");
                private static final javax.xml.namespace.QName TRADECSVSECTION$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/OI/v0_005", "TradeCSVSection");
                
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$0);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$0);
                      }
                      target.set(settDate);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$2);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$2);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "TradeCSVSection" element
                 */
                public java.lang.String getTradeCSVSection()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADECSVSECTION$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TradeCSVSection" element
                 */
                public org.apache.xmlbeans.XmlString xgetTradeCSVSection()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRADECSVSECTION$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TradeCSVSection" element
                 */
                public void setTradeCSVSection(java.lang.String tradeCSVSection)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADECSVSECTION$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRADECSVSECTION$4);
                      }
                      target.setStringValue(tradeCSVSection);
                    }
                }
                
                /**
                 * Sets (as xml) the "TradeCSVSection" element
                 */
                public void xsetTradeCSVSection(org.apache.xmlbeans.XmlString tradeCSVSection)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRADECSVSECTION$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRADECSVSECTION$4);
                      }
                      target.set(tradeCSVSection);
                    }
                }
            }
        }
    }
}
