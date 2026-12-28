/*
 * An XML document type.
 * Localname: UnknownShare
 * Namespace: http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005
 * Java type: tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.impl;
/**
 * A document containing one UnknownShare(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005) element.
 *
 * This is a complex type.
 */
public class UnknownShareDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument
{
    private static final long serialVersionUID = 1L;
    
    public UnknownShareDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UNKNOWNSHARE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "UnknownShare");
    
    
    /**
     * Gets the "UnknownShare" element
     */
    public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare getUnknownShare()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare target = null;
            target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare)get_store().find_element_user(UNKNOWNSHARE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "UnknownShare" element
     */
    public void setUnknownShare(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare unknownShare)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare target = null;
            target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare)get_store().find_element_user(UNKNOWNSHARE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare)get_store().add_element_user(UNKNOWNSHARE$0);
            }
            target.set(unknownShare);
        }
    }
    
    /**
     * Appends and returns a new empty "UnknownShare" element
     */
    public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare addNewUnknownShare()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare target = null;
            target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare)get_store().add_element_user(UNKNOWNSHARE$0);
            return target;
        }
    }
    /**
     * An XML UnknownShare(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
     *
     * This is a complex type.
     */
    public static class UnknownShareImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare
    {
        private static final long serialVersionUID = 1L;
        
        public UnknownShareImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName UNKNOWNSHAREBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "UnknownShareBody");
        
        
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
         * Gets the "UnknownShareBody" element
         */
        public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody getUnknownShareBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody target = null;
                target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody)get_store().find_element_user(UNKNOWNSHAREBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "UnknownShareBody" element
         */
        public void setUnknownShareBody(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody unknownShareBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody target = null;
                target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody)get_store().find_element_user(UNKNOWNSHAREBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody)get_store().add_element_user(UNKNOWNSHAREBODY$2);
                }
                target.set(unknownShareBody);
            }
        }
        
        /**
         * Appends and returns a new empty "UnknownShareBody" element
         */
        public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody addNewUnknownShareBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody target = null;
                target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody)get_store().add_element_user(UNKNOWNSHAREBODY$2);
                return target;
            }
        }
        /**
         * An XML UnknownShareBody(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
         *
         * This is a complex type.
         */
        public static class UnknownShareBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody
        {
            private static final long serialVersionUID = 1L;
            
            public UnknownShareBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName NEWTRANSFORM$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "NewTransform");
            private static final javax.xml.namespace.QName APPROVETRANSFORM$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "ApproveTransform");
            private static final javax.xml.namespace.QName CANCELTRANSFORM$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "CancelTransform");
            private static final javax.xml.namespace.QName PROCESSREGISTRATION$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "ProcessRegistration");
            
            
            /**
             * Gets the "NewTransform" element
             */
            public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform getNewTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform)get_store().find_element_user(NEWTRANSFORM$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "NewTransform" element
             */
            public boolean isSetNewTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NEWTRANSFORM$0) != 0;
                }
            }
            
            /**
             * Sets the "NewTransform" element
             */
            public void setNewTransform(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform newTransform)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform)get_store().find_element_user(NEWTRANSFORM$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform)get_store().add_element_user(NEWTRANSFORM$0);
                    }
                    target.set(newTransform);
                }
            }
            
            /**
             * Appends and returns a new empty "NewTransform" element
             */
            public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform addNewNewTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform)get_store().add_element_user(NEWTRANSFORM$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "NewTransform" element
             */
            public void unsetNewTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NEWTRANSFORM$0, 0);
                }
            }
            
            /**
             * Gets the "ApproveTransform" element
             */
            public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform getApproveTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform)get_store().find_element_user(APPROVETRANSFORM$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ApproveTransform" element
             */
            public boolean isSetApproveTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(APPROVETRANSFORM$2) != 0;
                }
            }
            
            /**
             * Sets the "ApproveTransform" element
             */
            public void setApproveTransform(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform approveTransform)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform)get_store().find_element_user(APPROVETRANSFORM$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform)get_store().add_element_user(APPROVETRANSFORM$2);
                    }
                    target.set(approveTransform);
                }
            }
            
            /**
             * Appends and returns a new empty "ApproveTransform" element
             */
            public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform addNewApproveTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform)get_store().add_element_user(APPROVETRANSFORM$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "ApproveTransform" element
             */
            public void unsetApproveTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(APPROVETRANSFORM$2, 0);
                }
            }
            
            /**
             * Gets the "CancelTransform" element
             */
            public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform getCancelTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform)get_store().find_element_user(CANCELTRANSFORM$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CancelTransform" element
             */
            public boolean isSetCancelTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CANCELTRANSFORM$4) != 0;
                }
            }
            
            /**
             * Sets the "CancelTransform" element
             */
            public void setCancelTransform(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform cancelTransform)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform)get_store().find_element_user(CANCELTRANSFORM$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform)get_store().add_element_user(CANCELTRANSFORM$4);
                    }
                    target.set(cancelTransform);
                }
            }
            
            /**
             * Appends and returns a new empty "CancelTransform" element
             */
            public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform addNewCancelTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform)get_store().add_element_user(CANCELTRANSFORM$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "CancelTransform" element
             */
            public void unsetCancelTransform()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CANCELTRANSFORM$4, 0);
                }
            }
            
            /**
             * Gets the "ProcessRegistration" element
             */
            public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration getProcessRegistration()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration)get_store().find_element_user(PROCESSREGISTRATION$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ProcessRegistration" element
             */
            public boolean isSetProcessRegistration()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PROCESSREGISTRATION$6) != 0;
                }
            }
            
            /**
             * Sets the "ProcessRegistration" element
             */
            public void setProcessRegistration(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration processRegistration)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration)get_store().find_element_user(PROCESSREGISTRATION$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration)get_store().add_element_user(PROCESSREGISTRATION$6);
                    }
                    target.set(processRegistration);
                }
            }
            
            /**
             * Appends and returns a new empty "ProcessRegistration" element
             */
            public tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration addNewProcessRegistration()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration target = null;
                    target = (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration)get_store().add_element_user(PROCESSREGISTRATION$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "ProcessRegistration" element
             */
            public void unsetProcessRegistration()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PROCESSREGISTRATION$6, 0);
                }
            }
            /**
             * An XML NewTransform(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
             *
             * This is a complex type.
             */
            public static class NewTransformImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform
            {
                private static final long serialVersionUID = 1L;
                
                public NewTransformImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName ISSUERINSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "IssuerInstCode");
                private static final javax.xml.namespace.QName RCVINSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "RcvInstCode");
                private static final javax.xml.namespace.QName MIC$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName INVSREGNO$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "InvsRegNo");
                private static final javax.xml.namespace.QName INVSACCNO$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName AMOUNT$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "Amount");
                private static final javax.xml.namespace.QName INVSTAXNO$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "InvsTaxNo");
                private static final javax.xml.namespace.QName PURCHASINGCOST$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "PurchasingCost");
                private static final javax.xml.namespace.QName PURCHASINGDATE$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "PurchasingDate");
                private static final javax.xml.namespace.QName TAXRATE$24 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "TaxRate");
                
                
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
                 * Gets the "IssuerInstCode" element
                 */
                public java.lang.String getIssuerInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IssuerInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IssuerInstCode" element
                 */
                public void setIssuerInstCode(java.lang.String issuerInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUERINSTCODE$2);
                      }
                      target.setStringValue(issuerInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IssuerInstCode" element
                 */
                public void xsetIssuerInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(ISSUERINSTCODE$2);
                      }
                      target.set(issuerInstCode);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$4);
                      }
                      target.set(rcvInstCode);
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
                 * Gets the "InvsRegNo" element
                 */
                public java.lang.String getInvsRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsRegNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetInvsRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVSREGNO$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InvsRegNo" element
                 */
                public void setInvsRegNo(java.lang.String invsRegNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSREGNO$12);
                      }
                      target.setStringValue(invsRegNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                public void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber invsRegNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVSREGNO$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(INVSREGNO$12);
                      }
                      target.set(invsRegNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$14, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$14);
                      }
                      target.set(invsAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$16, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$16, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$16);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$16);
                      }
                      target.set(amount);
                    }
                }
                
                /**
                 * Gets the "InvsTaxNo" element
                 */
                public java.lang.String getInvsTaxNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSTAXNO$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsTaxNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetInvsTaxNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TaxIdNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TaxIdNumber)get_store().find_element_user(INVSTAXNO$18, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "InvsTaxNo" element
                 */
                public boolean isSetInvsTaxNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVSTAXNO$18) != 0;
                    }
                }
                
                /**
                 * Sets the "InvsTaxNo" element
                 */
                public void setInvsTaxNo(java.lang.String invsTaxNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSTAXNO$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSTAXNO$18);
                      }
                      target.setStringValue(invsTaxNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsTaxNo" element
                 */
                public void xsetInvsTaxNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber invsTaxNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TaxIdNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TaxIdNumber)get_store().find_element_user(INVSTAXNO$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TaxIdNumber)get_store().add_element_user(INVSTAXNO$18);
                      }
                      target.set(invsTaxNo);
                    }
                }
                
                /**
                 * Unsets the "InvsTaxNo" element
                 */
                public void unsetInvsTaxNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVSTAXNO$18, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGCOST$20, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(PURCHASINGCOST$20, 0);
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
                      return get_store().count_elements(PURCHASINGCOST$20) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGCOST$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURCHASINGCOST$20);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(PURCHASINGCOST$20, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().add_element_user(PURCHASINGCOST$20);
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
                      get_store().remove_element(PURCHASINGCOST$20, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGDATE$22, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PURCHASINGDATE$22, 0);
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
                      return get_store().count_elements(PURCHASINGDATE$22) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURCHASINGDATE$22, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURCHASINGDATE$22);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PURCHASINGDATE$22, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(PURCHASINGDATE$22);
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
                      get_store().remove_element(PURCHASINGDATE$22, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXRATE$24, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.RatioType)get_store().find_element_user(TAXRATE$24, 0);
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
                      return get_store().count_elements(TAXRATE$24) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXRATE$24, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXRATE$24);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.RatioType)get_store().find_element_user(TAXRATE$24, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RatioType)get_store().add_element_user(TAXRATE$24);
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
                      get_store().remove_element(TAXRATE$24, 0);
                    }
                }
            }
            /**
             * An XML ApproveTransform(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
             *
             * This is a complex type.
             */
            public static class ApproveTransformImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform
            {
                private static final long serialVersionUID = 1L;
                
                public ApproveTransformImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName ISSUERINSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "IssuerInstCode");
                private static final javax.xml.namespace.QName UNKNOWNSHAREREFNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "UnknownShareRefNo");
                
                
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
                 * Gets the "IssuerInstCode" element
                 */
                public java.lang.String getIssuerInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IssuerInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IssuerInstCode" element
                 */
                public void setIssuerInstCode(java.lang.String issuerInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUERINSTCODE$2);
                      }
                      target.setStringValue(issuerInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IssuerInstCode" element
                 */
                public void xsetIssuerInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(ISSUERINSTCODE$2);
                      }
                      target.set(issuerInstCode);
                    }
                }
                
                /**
                 * Gets the "UnknownShareRefNo" element
                 */
                public java.lang.String getUnknownShareRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNKNOWNSHAREREFNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "UnknownShareRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType xgetUnknownShareRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType)get_store().find_element_user(UNKNOWNSHAREREFNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "UnknownShareRefNo" element
                 */
                public void setUnknownShareRefNo(java.lang.String unknownShareRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNKNOWNSHAREREFNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UNKNOWNSHAREREFNO$4);
                      }
                      target.setStringValue(unknownShareRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "UnknownShareRefNo" element
                 */
                public void xsetUnknownShareRefNo(tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType unknownShareRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType)get_store().find_element_user(UNKNOWNSHAREREFNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType)get_store().add_element_user(UNKNOWNSHAREREFNO$4);
                      }
                      target.set(unknownShareRefNo);
                    }
                }
            }
            /**
             * An XML CancelTransform(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
             *
             * This is a complex type.
             */
            public static class CancelTransformImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform
            {
                private static final long serialVersionUID = 1L;
                
                public CancelTransformImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName ISSUERINSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "IssuerInstCode");
                private static final javax.xml.namespace.QName INSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "InstCode");
                private static final javax.xml.namespace.QName UNKNOWNSHAREREFNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "UnknownShareRefNo");
                
                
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
                 * Gets the "IssuerInstCode" element
                 */
                public java.lang.String getIssuerInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IssuerInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IssuerInstCode" element
                 */
                public void setIssuerInstCode(java.lang.String issuerInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUERINSTCODE$2);
                      }
                      target.setStringValue(issuerInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IssuerInstCode" element
                 */
                public void xsetIssuerInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(ISSUERINSTCODE$2);
                      }
                      target.set(issuerInstCode);
                    }
                }
                
                /**
                 * Gets the "InstCode" element
                 */
                public java.lang.String getInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$4);
                      }
                      target.set(instCode);
                    }
                }
                
                /**
                 * Gets the "UnknownShareRefNo" element
                 */
                public java.lang.String getUnknownShareRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNKNOWNSHAREREFNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "UnknownShareRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType xgetUnknownShareRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType)get_store().find_element_user(UNKNOWNSHAREREFNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "UnknownShareRefNo" element
                 */
                public void setUnknownShareRefNo(java.lang.String unknownShareRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNKNOWNSHAREREFNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UNKNOWNSHAREREFNO$6);
                      }
                      target.setStringValue(unknownShareRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "UnknownShareRefNo" element
                 */
                public void xsetUnknownShareRefNo(tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType unknownShareRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType)get_store().find_element_user(UNKNOWNSHAREREFNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType)get_store().add_element_user(UNKNOWNSHAREREFNO$6);
                      }
                      target.set(unknownShareRefNo);
                    }
                }
            }
            /**
             * An XML ProcessRegistration(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
             *
             * This is a complex type.
             */
            public static class ProcessRegistrationImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration
            {
                private static final long serialVersionUID = 1L;
                
                public ProcessRegistrationImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName UNKNOWNSHAREREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005", "UnknownShareRefNo");
                
                
                /**
                 * Gets the "UnknownShareRefNo" element
                 */
                public java.lang.String getUnknownShareRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNKNOWNSHAREREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "UnknownShareRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType xgetUnknownShareRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType)get_store().find_element_user(UNKNOWNSHAREREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "UnknownShareRefNo" element
                 */
                public void setUnknownShareRefNo(java.lang.String unknownShareRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNKNOWNSHAREREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UNKNOWNSHAREREFNO$0);
                      }
                      target.setStringValue(unknownShareRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "UnknownShareRefNo" element
                 */
                public void xsetUnknownShareRefNo(tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType unknownShareRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType)get_store().find_element_user(UNKNOWNSHAREREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType)get_store().add_element_user(UNKNOWNSHAREREFNO$0);
                      }
                      target.set(unknownShareRefNo);
                    }
                }
            }
        }
    }
}
