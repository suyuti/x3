/*
 * An XML document type.
 * Localname: RightIssue
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.v0005.impl;
/**
 * A document containing one RightIssue(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005) element.
 *
 * This is a complex type.
 */
public class RightIssueDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument
{
    private static final long serialVersionUID = 1L;
    
    public RightIssueDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RIGHTISSUE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "RightIssue");
    
    
    /**
     * Gets the "RightIssue" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue getRightIssue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue)get_store().find_element_user(RIGHTISSUE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RightIssue" element
     */
    public void setRightIssue(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue rightIssue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue)get_store().find_element_user(RIGHTISSUE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue)get_store().add_element_user(RIGHTISSUE$0);
            }
            target.set(rightIssue);
        }
    }
    
    /**
     * Appends and returns a new empty "RightIssue" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue addNewRightIssue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue)get_store().add_element_user(RIGHTISSUE$0);
            return target;
        }
    }
    /**
     * An XML RightIssue(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
     *
     * This is a complex type.
     */
    public static class RightIssueImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue
    {
        private static final long serialVersionUID = 1L;
        
        public RightIssueImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName RIGHTISSUEBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "RightIssueBody");
        
        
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
         * Gets the "RightIssueBody" element
         */
        public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody getRightIssueBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody target = null;
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody)get_store().find_element_user(RIGHTISSUEBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "RightIssueBody" element
         */
        public void setRightIssueBody(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody rightIssueBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody target = null;
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody)get_store().find_element_user(RIGHTISSUEBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody)get_store().add_element_user(RIGHTISSUEBODY$2);
                }
                target.set(rightIssueBody);
            }
        }
        
        /**
         * Appends and returns a new empty "RightIssueBody" element
         */
        public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody addNewRightIssueBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody target = null;
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody)get_store().add_element_user(RIGHTISSUEBODY$2);
                return target;
            }
        }
        /**
         * An XML RightIssueBody(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
         *
         * This is a complex type.
         */
        public static class RightIssueBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody
        {
            private static final long serialVersionUID = 1L;
            
            public RightIssueBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName GETRIGHTISSUE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "GetRightIssue");
            private static final javax.xml.namespace.QName PROCESSGETRIGHTISSUE$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "ProcessGetRightIssue");
            private static final javax.xml.namespace.QName PASSDEDUCTIONCANCEL$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "PassDeductionCancel");
            private static final javax.xml.namespace.QName PASSDEDUCTION$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "PassDeduction");
            private static final javax.xml.namespace.QName EARLYDIVIDENDREQUEST$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "EarlyDividendRequest");
            
            
            /**
             * Gets the "GetRightIssue" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue getGetRightIssue()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue)get_store().find_element_user(GETRIGHTISSUE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetRightIssue" element
             */
            public boolean isSetGetRightIssue()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETRIGHTISSUE$0) != 0;
                }
            }
            
            /**
             * Sets the "GetRightIssue" element
             */
            public void setGetRightIssue(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue getRightIssue)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue)get_store().find_element_user(GETRIGHTISSUE$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue)get_store().add_element_user(GETRIGHTISSUE$0);
                    }
                    target.set(getRightIssue);
                }
            }
            
            /**
             * Appends and returns a new empty "GetRightIssue" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue addNewGetRightIssue()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue)get_store().add_element_user(GETRIGHTISSUE$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetRightIssue" element
             */
            public void unsetGetRightIssue()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETRIGHTISSUE$0, 0);
                }
            }
            
            /**
             * Gets the "ProcessGetRightIssue" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue getProcessGetRightIssue()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue)get_store().find_element_user(PROCESSGETRIGHTISSUE$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ProcessGetRightIssue" element
             */
            public boolean isSetProcessGetRightIssue()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PROCESSGETRIGHTISSUE$2) != 0;
                }
            }
            
            /**
             * Sets the "ProcessGetRightIssue" element
             */
            public void setProcessGetRightIssue(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue processGetRightIssue)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue)get_store().find_element_user(PROCESSGETRIGHTISSUE$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue)get_store().add_element_user(PROCESSGETRIGHTISSUE$2);
                    }
                    target.set(processGetRightIssue);
                }
            }
            
            /**
             * Appends and returns a new empty "ProcessGetRightIssue" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue addNewProcessGetRightIssue()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue)get_store().add_element_user(PROCESSGETRIGHTISSUE$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "ProcessGetRightIssue" element
             */
            public void unsetProcessGetRightIssue()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PROCESSGETRIGHTISSUE$2, 0);
                }
            }
            
            /**
             * Gets the "PassDeductionCancel" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel getPassDeductionCancel()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel)get_store().find_element_user(PASSDEDUCTIONCANCEL$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "PassDeductionCancel" element
             */
            public boolean isSetPassDeductionCancel()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PASSDEDUCTIONCANCEL$4) != 0;
                }
            }
            
            /**
             * Sets the "PassDeductionCancel" element
             */
            public void setPassDeductionCancel(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel passDeductionCancel)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel)get_store().find_element_user(PASSDEDUCTIONCANCEL$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel)get_store().add_element_user(PASSDEDUCTIONCANCEL$4);
                    }
                    target.set(passDeductionCancel);
                }
            }
            
            /**
             * Appends and returns a new empty "PassDeductionCancel" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel addNewPassDeductionCancel()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel)get_store().add_element_user(PASSDEDUCTIONCANCEL$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "PassDeductionCancel" element
             */
            public void unsetPassDeductionCancel()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PASSDEDUCTIONCANCEL$4, 0);
                }
            }
            
            /**
             * Gets the "PassDeduction" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction getPassDeduction()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction)get_store().find_element_user(PASSDEDUCTION$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "PassDeduction" element
             */
            public boolean isSetPassDeduction()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PASSDEDUCTION$6) != 0;
                }
            }
            
            /**
             * Sets the "PassDeduction" element
             */
            public void setPassDeduction(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction passDeduction)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction)get_store().find_element_user(PASSDEDUCTION$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction)get_store().add_element_user(PASSDEDUCTION$6);
                    }
                    target.set(passDeduction);
                }
            }
            
            /**
             * Appends and returns a new empty "PassDeduction" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction addNewPassDeduction()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction)get_store().add_element_user(PASSDEDUCTION$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "PassDeduction" element
             */
            public void unsetPassDeduction()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PASSDEDUCTION$6, 0);
                }
            }
            
            /**
             * Gets the "EarlyDividendRequest" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest getEarlyDividendRequest()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest)get_store().find_element_user(EARLYDIVIDENDREQUEST$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "EarlyDividendRequest" element
             */
            public boolean isSetEarlyDividendRequest()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(EARLYDIVIDENDREQUEST$8) != 0;
                }
            }
            
            /**
             * Sets the "EarlyDividendRequest" element
             */
            public void setEarlyDividendRequest(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest earlyDividendRequest)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest)get_store().find_element_user(EARLYDIVIDENDREQUEST$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest)get_store().add_element_user(EARLYDIVIDENDREQUEST$8);
                    }
                    target.set(earlyDividendRequest);
                }
            }
            
            /**
             * Appends and returns a new empty "EarlyDividendRequest" element
             */
            public tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest addNewEarlyDividendRequest()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest)get_store().add_element_user(EARLYDIVIDENDREQUEST$8);
                    return target;
                }
            }
            
            /**
             * Unsets the "EarlyDividendRequest" element
             */
            public void unsetEarlyDividendRequest()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(EARLYDIVIDENDREQUEST$8, 0);
                }
            }
            /**
             * An XML GetRightIssue(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public static class GetRightIssueImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue
            {
                private static final long serialVersionUID = 1L;
                
                public GetRightIssueImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName GETRIGHTISSUEREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "GetRightIssueRefNo");
                private static final javax.xml.namespace.QName MBRCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "MbrCode");
                private static final javax.xml.namespace.QName INVSACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName INVSSUBACCNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "InvsSubAccNo");
                private static final javax.xml.namespace.QName MIC$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "Amount");
                private static final javax.xml.namespace.QName EXPLANATION$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "Explanation");
                private static final javax.xml.namespace.QName SENDINSTCODE$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "SendInstCode");
                private static final javax.xml.namespace.QName PLACCNO$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "PLAccNo");
                private static final javax.xml.namespace.QName PLREASON$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "PLReason");
                private static final javax.xml.namespace.QName PLREF$24 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "PLRef");
                private static final javax.xml.namespace.QName PLRECEIVERACCNO$26 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "PLReceiverAccNo");
                
                
                /**
                 * Gets the "GetRightIssueRefNo" element
                 */
                public java.lang.String getGetRightIssueRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GETRIGHTISSUEREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "GetRightIssueRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType xgetGetRightIssueRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType)get_store().find_element_user(GETRIGHTISSUEREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "GetRightIssueRefNo" element
                 */
                public boolean isSetGetRightIssueRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(GETRIGHTISSUEREFNO$0) != 0;
                    }
                }
                
                /**
                 * Sets the "GetRightIssueRefNo" element
                 */
                public void setGetRightIssueRefNo(java.lang.String getRightIssueRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GETRIGHTISSUEREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GETRIGHTISSUEREFNO$0);
                      }
                      target.setStringValue(getRightIssueRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "GetRightIssueRefNo" element
                 */
                public void xsetGetRightIssueRefNo(tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType getRightIssueRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType)get_store().find_element_user(GETRIGHTISSUEREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType)get_store().add_element_user(GETRIGHTISSUEREFNO$0);
                      }
                      target.set(getRightIssueRefNo);
                    }
                }
                
                /**
                 * Unsets the "GetRightIssueRefNo" element
                 */
                public void unsetGetRightIssueRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(GETRIGHTISSUEREFNO$0, 0);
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
                 * Gets the "InvsAccNo" element
                 */
                public java.lang.String getInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InvsAccNo" element
                 */
                public void setInvsAccNo(java.lang.String invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$4);
                      }
                      target.setStringValue(invsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsAccNo" element
                 */
                public void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$4);
                      }
                      target.set(invsAccNo);
                    }
                }
                
                /**
                 * Gets the "InvsSubAccNo" element
                 */
                public java.lang.String getInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsSubAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InvsSubAccNo" element
                 */
                public void setInvsSubAccNo(java.lang.String invsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSSUBACCNO$6);
                      }
                      target.setStringValue(invsSubAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsSubAccNo" element
                 */
                public void xsetInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode invsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(INVSSUBACCNO$6);
                      }
                      target.set(invsSubAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$8);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$10);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$12, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$12, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$12);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$12);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$14);
                      }
                      target.set(amount);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$16, 0);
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
                public tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(EXPLANATION$16, 0);
                      return target;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPLANATION$16);
                      }
                      target.setStringValue(explanation);
                    }
                }
                
                /**
                 * Sets (as xml) the "Explanation" element
                 */
                public void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType explanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(EXPLANATION$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().add_element_user(EXPLANATION$16);
                      }
                      target.set(explanation);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$18, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$18, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "SendInstCode" element
                 */
                public boolean isSetSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SENDINSTCODE$18) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$18);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$18);
                      }
                      target.set(sendInstCode);
                    }
                }
                
                /**
                 * Unsets the "SendInstCode" element
                 */
                public void unsetSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SENDINSTCODE$18, 0);
                    }
                }
                
                /**
                 * Gets the "PLAccNo" element
                 */
                public java.lang.String getPLAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLACCNO$20, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "PLAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLACCNO$20, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "PLAccNo" element
                 */
                public boolean isSetPLAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(PLACCNO$20) != 0;
                    }
                }
                
                /**
                 * Sets the "PLAccNo" element
                 */
                public void setPLAccNo(java.lang.String plAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLACCNO$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLACCNO$20);
                      }
                      target.setStringValue(plAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "PLAccNo" element
                 */
                public void xsetPLAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLACCNO$20, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLACCNO$20);
                      }
                      target.set(plAccNo);
                    }
                }
                
                /**
                 * Unsets the "PLAccNo" element
                 */
                public void unsetPLAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(PLACCNO$20, 0);
                    }
                }
                
                /**
                 * Gets the "PLReason" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$22, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "PLReason" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$22, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "PLReason" element
                 */
                public boolean isSetPLReason()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(PLREASON$22) != 0;
                    }
                }
                
                /**
                 * Sets the "PLReason" element
                 */
                public void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$22, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREASON$22);
                      }
                      target.setEnumValue(plReason);
                    }
                }
                
                /**
                 * Sets (as xml) the "PLReason" element
                 */
                public void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$22, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(PLREASON$22);
                      }
                      target.set(plReason);
                    }
                }
                
                /**
                 * Unsets the "PLReason" element
                 */
                public void unsetPLReason()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(PLREASON$22, 0);
                    }
                }
                
                /**
                 * Gets the "PLRef" element
                 */
                public java.lang.String getPLRef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$24, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "PLRef" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLRef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$24, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "PLRef" element
                 */
                public boolean isSetPLRef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(PLREF$24) != 0;
                    }
                }
                
                /**
                 * Sets the "PLRef" element
                 */
                public void setPLRef(java.lang.String plRef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$24, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREF$24);
                      }
                      target.setStringValue(plRef);
                    }
                }
                
                /**
                 * Sets (as xml) the "PLRef" element
                 */
                public void xsetPLRef(tr.com.mkk.ksp.common.message.v0005.MessageReference plRef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$24, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(PLREF$24);
                      }
                      target.set(plRef);
                    }
                }
                
                /**
                 * Unsets the "PLRef" element
                 */
                public void unsetPLRef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(PLREF$24, 0);
                    }
                }
                
                /**
                 * Gets the "PLReceiverAccNo" element
                 */
                public java.lang.String getPLReceiverAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLRECEIVERACCNO$26, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "PLReceiverAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLReceiverAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLRECEIVERACCNO$26, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "PLReceiverAccNo" element
                 */
                public boolean isSetPLReceiverAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(PLRECEIVERACCNO$26) != 0;
                    }
                }
                
                /**
                 * Sets the "PLReceiverAccNo" element
                 */
                public void setPLReceiverAccNo(java.lang.String plReceiverAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLRECEIVERACCNO$26, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLRECEIVERACCNO$26);
                      }
                      target.setStringValue(plReceiverAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "PLReceiverAccNo" element
                 */
                public void xsetPLReceiverAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plReceiverAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLRECEIVERACCNO$26, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLRECEIVERACCNO$26);
                      }
                      target.set(plReceiverAccNo);
                    }
                }
                
                /**
                 * Unsets the "PLReceiverAccNo" element
                 */
                public void unsetPLReceiverAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(PLRECEIVERACCNO$26, 0);
                    }
                }
            }
            /**
             * An XML ProcessGetRightIssue(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public static class ProcessGetRightIssueImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue
            {
                private static final long serialVersionUID = 1L;
                
                public ProcessGetRightIssueImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName GETRIGHTISSUEREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "GetRightIssueRefNo");
                
                
                /**
                 * Gets the "GetRightIssueRefNo" element
                 */
                public java.lang.String getGetRightIssueRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GETRIGHTISSUEREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "GetRightIssueRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType xgetGetRightIssueRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType)get_store().find_element_user(GETRIGHTISSUEREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "GetRightIssueRefNo" element
                 */
                public void setGetRightIssueRefNo(java.lang.String getRightIssueRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GETRIGHTISSUEREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GETRIGHTISSUEREFNO$0);
                      }
                      target.setStringValue(getRightIssueRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "GetRightIssueRefNo" element
                 */
                public void xsetGetRightIssueRefNo(tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType getRightIssueRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType)get_store().find_element_user(GETRIGHTISSUEREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType)get_store().add_element_user(GETRIGHTISSUEREFNO$0);
                      }
                      target.set(getRightIssueRefNo);
                    }
                }
            }
            /**
             * An XML PassDeductionCancel(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public static class PassDeductionCancelImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel
            {
                private static final long serialVersionUID = 1L;
                
                public PassDeductionCancelImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "RefNo");
                
                
                /**
                 * Gets the "RefNo" element
                 */
                public java.lang.String getRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType xgetRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType)get_store().find_element_user(REFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RefNo" element
                 */
                public void setRefNo(java.lang.String refNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFNO$0);
                      }
                      target.setStringValue(refNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RefNo" element
                 */
                public void xsetRefNo(tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType refNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType)get_store().find_element_user(REFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType)get_store().add_element_user(REFNO$0);
                      }
                      target.set(refNo);
                    }
                }
            }
            /**
             * An XML PassDeduction(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public static class PassDeductionImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction
            {
                private static final long serialVersionUID = 1L;
                
                public PassDeductionImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MBRCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "MbrCode");
                private static final javax.xml.namespace.QName INVSACCNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName MIC$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "SecAddDef");
                
                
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
                 * Gets the "InvsAccNo" element
                 */
                public java.lang.String getInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "InvsAccNo" element
                 */
                public boolean isSetInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVSACCNO$2) != 0;
                    }
                }
                
                /**
                 * Sets the "InvsAccNo" element
                 */
                public void setInvsAccNo(java.lang.String invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$2);
                      }
                      target.setStringValue(invsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsAccNo" element
                 */
                public void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$2);
                      }
                      target.set(invsAccNo);
                    }
                }
                
                /**
                 * Unsets the "InvsAccNo" element
                 */
                public void unsetInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVSACCNO$2, 0);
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
                 * True if has "ISIN" element
                 */
                public boolean isSetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(ISIN$6) != 0;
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
                 * Unsets the "ISIN" element
                 */
                public void unsetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(ISIN$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "SecAddDef" element
                 */
                public boolean isSetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SECADDDEF$8) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$8);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Unsets the "SecAddDef" element
                 */
                public void unsetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SECADDDEF$8, 0);
                    }
                }
            }
            /**
             * An XML EarlyDividendRequest(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public static class EarlyDividendRequestImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest
            {
                private static final long serialVersionUID = 1L;
                
                public EarlyDividendRequestImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MBRCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "MbrCode");
                private static final javax.xml.namespace.QName INVSACCNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName INVSSUBACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "InvsSubAccNo");
                private static final javax.xml.namespace.QName MIC$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName OPTYPE$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "OpType");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005", "Amount");
                
                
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
                 * Gets the "InvsAccNo" element
                 */
                public java.lang.String getInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InvsAccNo" element
                 */
                public void setInvsAccNo(java.lang.String invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$2);
                      }
                      target.setStringValue(invsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsAccNo" element
                 */
                public void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$2);
                      }
                      target.set(invsAccNo);
                    }
                }
                
                /**
                 * Gets the "InvsSubAccNo" element
                 */
                public java.lang.String getInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsSubAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InvsSubAccNo" element
                 */
                public void setInvsSubAccNo(java.lang.String invsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSSUBACCNO$4);
                      }
                      target.setStringValue(invsSubAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsSubAccNo" element
                 */
                public void xsetInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode invsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(INVSSUBACCNO$4);
                      }
                      target.set(invsSubAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$6);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$8);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$10);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "OpType" element
                 */
                public java.lang.String getOpType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPTYPE$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "OpType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.OperationType xgetOpType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.OperationType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.OperationType)get_store().find_element_user(OPTYPE$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "OpType" element
                 */
                public void setOpType(java.lang.String opType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPTYPE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPTYPE$12);
                      }
                      target.setStringValue(opType);
                    }
                }
                
                /**
                 * Sets (as xml) the "OpType" element
                 */
                public void xsetOpType(tr.com.mkk.ksp.common.message.v0005.OperationType opType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.OperationType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.OperationType)get_store().find_element_user(OPTYPE$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.OperationType)get_store().add_element_user(OPTYPE$12);
                      }
                      target.set(opType);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$14);
                      }
                      target.set(amount);
                    }
                }
            }
        }
    }
}
