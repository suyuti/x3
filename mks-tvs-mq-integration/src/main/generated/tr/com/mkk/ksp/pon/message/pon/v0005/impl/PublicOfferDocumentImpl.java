/*
 * An XML document type.
 * Localname: PublicOffer
 * Namespace: http://ksp.mkk.com.tr/pon/message/pon/v0_005
 * Java type: tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.pon.message.pon.v0005.impl;
/**
 * A document containing one PublicOffer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005) element.
 *
 * This is a complex type.
 */
public class PublicOfferDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument
{
    private static final long serialVersionUID = 1L;
    
    public PublicOfferDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PUBLICOFFER$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "PublicOffer");
    
    
    /**
     * Gets the "PublicOffer" element
     */
    public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer getPublicOffer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer target = null;
            target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer)get_store().find_element_user(PUBLICOFFER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PublicOffer" element
     */
    public void setPublicOffer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer publicOffer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer target = null;
            target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer)get_store().find_element_user(PUBLICOFFER$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer)get_store().add_element_user(PUBLICOFFER$0);
            }
            target.set(publicOffer);
        }
    }
    
    /**
     * Appends and returns a new empty "PublicOffer" element
     */
    public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer addNewPublicOffer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer target = null;
            target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer)get_store().add_element_user(PUBLICOFFER$0);
            return target;
        }
    }
    /**
     * An XML PublicOffer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
     *
     * This is a complex type.
     */
    public static class PublicOfferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer
    {
        private static final long serialVersionUID = 1L;
        
        public PublicOfferImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName PUBLICOFFERBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "PublicOfferBody");
        
        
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
         * Gets the "PublicOfferBody" element
         */
        public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody getPublicOfferBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody target = null;
                target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody)get_store().find_element_user(PUBLICOFFERBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "PublicOfferBody" element
         */
        public void setPublicOfferBody(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody publicOfferBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody target = null;
                target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody)get_store().find_element_user(PUBLICOFFERBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody)get_store().add_element_user(PUBLICOFFERBODY$2);
                }
                target.set(publicOfferBody);
            }
        }
        
        /**
         * Appends and returns a new empty "PublicOfferBody" element
         */
        public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody addNewPublicOfferBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody target = null;
                target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody)get_store().add_element_user(PUBLICOFFERBODY$2);
                return target;
            }
        }
        /**
         * An XML PublicOfferBody(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
         *
         * This is a complex type.
         */
        public static class PublicOfferBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody
        {
            private static final long serialVersionUID = 1L;
            
            public PublicOfferBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName NEWNOTIFICATION$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "NewNotification");
            private static final javax.xml.namespace.QName PROCESSNOTIFICATION$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ProcessNotification");
            private static final javax.xml.namespace.QName NEWTRANSFER$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "NewTransfer");
            private static final javax.xml.namespace.QName PROCESSTRANSFER$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ProcessTransfer");
            private static final javax.xml.namespace.QName CANCELTRANSFER$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "CancelTransfer");
            private static final javax.xml.namespace.QName PROCESSCANCELTRANSFER$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ProcessCancelTransfer");
            private static final javax.xml.namespace.QName UNKNOWNACCTRANSFER$12 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "UnknownAccTransfer");
            private static final javax.xml.namespace.QName PROCESSUNKNOWNACCTRANSFER$14 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ProcessUnknownAccTransfer");
            
            
            /**
             * Gets the "NewNotification" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification getNewNotification()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification)get_store().find_element_user(NEWNOTIFICATION$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "NewNotification" element
             */
            public boolean isSetNewNotification()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NEWNOTIFICATION$0) != 0;
                }
            }
            
            /**
             * Sets the "NewNotification" element
             */
            public void setNewNotification(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification newNotification)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification)get_store().find_element_user(NEWNOTIFICATION$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification)get_store().add_element_user(NEWNOTIFICATION$0);
                    }
                    target.set(newNotification);
                }
            }
            
            /**
             * Appends and returns a new empty "NewNotification" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification addNewNewNotification()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification)get_store().add_element_user(NEWNOTIFICATION$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "NewNotification" element
             */
            public void unsetNewNotification()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NEWNOTIFICATION$0, 0);
                }
            }
            
            /**
             * Gets the "ProcessNotification" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification getProcessNotification()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification)get_store().find_element_user(PROCESSNOTIFICATION$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ProcessNotification" element
             */
            public boolean isSetProcessNotification()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PROCESSNOTIFICATION$2) != 0;
                }
            }
            
            /**
             * Sets the "ProcessNotification" element
             */
            public void setProcessNotification(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification processNotification)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification)get_store().find_element_user(PROCESSNOTIFICATION$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification)get_store().add_element_user(PROCESSNOTIFICATION$2);
                    }
                    target.set(processNotification);
                }
            }
            
            /**
             * Appends and returns a new empty "ProcessNotification" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification addNewProcessNotification()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification)get_store().add_element_user(PROCESSNOTIFICATION$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "ProcessNotification" element
             */
            public void unsetProcessNotification()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PROCESSNOTIFICATION$2, 0);
                }
            }
            
            /**
             * Gets the "NewTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer getNewTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer)get_store().find_element_user(NEWTRANSFER$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "NewTransfer" element
             */
            public boolean isSetNewTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NEWTRANSFER$4) != 0;
                }
            }
            
            /**
             * Sets the "NewTransfer" element
             */
            public void setNewTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer newTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer)get_store().find_element_user(NEWTRANSFER$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer)get_store().add_element_user(NEWTRANSFER$4);
                    }
                    target.set(newTransfer);
                }
            }
            
            /**
             * Appends and returns a new empty "NewTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer addNewNewTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer)get_store().add_element_user(NEWTRANSFER$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "NewTransfer" element
             */
            public void unsetNewTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NEWTRANSFER$4, 0);
                }
            }
            
            /**
             * Gets the "ProcessTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer getProcessTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer)get_store().find_element_user(PROCESSTRANSFER$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ProcessTransfer" element
             */
            public boolean isSetProcessTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PROCESSTRANSFER$6) != 0;
                }
            }
            
            /**
             * Sets the "ProcessTransfer" element
             */
            public void setProcessTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer processTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer)get_store().find_element_user(PROCESSTRANSFER$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer)get_store().add_element_user(PROCESSTRANSFER$6);
                    }
                    target.set(processTransfer);
                }
            }
            
            /**
             * Appends and returns a new empty "ProcessTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer addNewProcessTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer)get_store().add_element_user(PROCESSTRANSFER$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "ProcessTransfer" element
             */
            public void unsetProcessTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PROCESSTRANSFER$6, 0);
                }
            }
            
            /**
             * Gets the "CancelTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer getCancelTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer)get_store().find_element_user(CANCELTRANSFER$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CancelTransfer" element
             */
            public boolean isSetCancelTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CANCELTRANSFER$8) != 0;
                }
            }
            
            /**
             * Sets the "CancelTransfer" element
             */
            public void setCancelTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer cancelTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer)get_store().find_element_user(CANCELTRANSFER$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer)get_store().add_element_user(CANCELTRANSFER$8);
                    }
                    target.set(cancelTransfer);
                }
            }
            
            /**
             * Appends and returns a new empty "CancelTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer addNewCancelTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer)get_store().add_element_user(CANCELTRANSFER$8);
                    return target;
                }
            }
            
            /**
             * Unsets the "CancelTransfer" element
             */
            public void unsetCancelTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CANCELTRANSFER$8, 0);
                }
            }
            
            /**
             * Gets the "ProcessCancelTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer getProcessCancelTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer)get_store().find_element_user(PROCESSCANCELTRANSFER$10, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ProcessCancelTransfer" element
             */
            public boolean isSetProcessCancelTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PROCESSCANCELTRANSFER$10) != 0;
                }
            }
            
            /**
             * Sets the "ProcessCancelTransfer" element
             */
            public void setProcessCancelTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer processCancelTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer)get_store().find_element_user(PROCESSCANCELTRANSFER$10, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer)get_store().add_element_user(PROCESSCANCELTRANSFER$10);
                    }
                    target.set(processCancelTransfer);
                }
            }
            
            /**
             * Appends and returns a new empty "ProcessCancelTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer addNewProcessCancelTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer)get_store().add_element_user(PROCESSCANCELTRANSFER$10);
                    return target;
                }
            }
            
            /**
             * Unsets the "ProcessCancelTransfer" element
             */
            public void unsetProcessCancelTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PROCESSCANCELTRANSFER$10, 0);
                }
            }
            
            /**
             * Gets the "UnknownAccTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer getUnknownAccTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer)get_store().find_element_user(UNKNOWNACCTRANSFER$12, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "UnknownAccTransfer" element
             */
            public boolean isSetUnknownAccTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(UNKNOWNACCTRANSFER$12) != 0;
                }
            }
            
            /**
             * Sets the "UnknownAccTransfer" element
             */
            public void setUnknownAccTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer unknownAccTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer)get_store().find_element_user(UNKNOWNACCTRANSFER$12, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer)get_store().add_element_user(UNKNOWNACCTRANSFER$12);
                    }
                    target.set(unknownAccTransfer);
                }
            }
            
            /**
             * Appends and returns a new empty "UnknownAccTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer addNewUnknownAccTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer)get_store().add_element_user(UNKNOWNACCTRANSFER$12);
                    return target;
                }
            }
            
            /**
             * Unsets the "UnknownAccTransfer" element
             */
            public void unsetUnknownAccTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(UNKNOWNACCTRANSFER$12, 0);
                }
            }
            
            /**
             * Gets the "ProcessUnknownAccTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer getProcessUnknownAccTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer)get_store().find_element_user(PROCESSUNKNOWNACCTRANSFER$14, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ProcessUnknownAccTransfer" element
             */
            public boolean isSetProcessUnknownAccTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PROCESSUNKNOWNACCTRANSFER$14) != 0;
                }
            }
            
            /**
             * Sets the "ProcessUnknownAccTransfer" element
             */
            public void setProcessUnknownAccTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer processUnknownAccTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer)get_store().find_element_user(PROCESSUNKNOWNACCTRANSFER$14, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer)get_store().add_element_user(PROCESSUNKNOWNACCTRANSFER$14);
                    }
                    target.set(processUnknownAccTransfer);
                }
            }
            
            /**
             * Appends and returns a new empty "ProcessUnknownAccTransfer" element
             */
            public tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer addNewProcessUnknownAccTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer target = null;
                    target = (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer)get_store().add_element_user(PROCESSUNKNOWNACCTRANSFER$14);
                    return target;
                }
            }
            
            /**
             * Unsets the "ProcessUnknownAccTransfer" element
             */
            public void unsetProcessUnknownAccTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PROCESSUNKNOWNACCTRANSFER$14, 0);
                }
            }
            /**
             * An XML NewNotification(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public static class NewNotificationImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification
            {
                private static final long serialVersionUID = 1L;
                
                public NewNotificationImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ISSUERINSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "IssuerInstCode");
                private static final javax.xml.namespace.QName MIC$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "Amount");
                private static final javax.xml.namespace.QName PROCESSDATE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ProcessDate");
                
                
                /**
                 * Gets the "IssuerInstCode" element
                 */
                public java.lang.String getIssuerInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$0, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$0, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUERINSTCODE$0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(ISSUERINSTCODE$0);
                      }
                      target.set(issuerInstCode);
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
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$4);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$6);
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
                
                /**
                 * Gets the "ProcessDate" element
                 */
                public java.lang.String getProcessDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDATE$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ProcessDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetProcessDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PROCESSDATE$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ProcessDate" element
                 */
                public void setProcessDate(java.lang.String processDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDATE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSDATE$10);
                      }
                      target.setStringValue(processDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ProcessDate" element
                 */
                public void xsetProcessDate(tr.com.mkk.ksp.common.message.v0005.DateType processDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PROCESSDATE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(PROCESSDATE$10);
                      }
                      target.set(processDate);
                    }
                }
            }
            /**
             * An XML ProcessNotification(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public static class ProcessNotificationImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification
            {
                private static final long serialVersionUID = 1L;
                
                public ProcessNotificationImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName PUBLICOFFERREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "PublicOfferRefNo");
                
                
                /**
                 * Gets the "PublicOfferRefNo" element
                 */
                public java.lang.String getPublicOfferRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "PublicOfferRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType xgetPublicOfferRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "PublicOfferRefNo" element
                 */
                public void setPublicOfferRefNo(java.lang.String publicOfferRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PUBLICOFFERREFNO$0);
                      }
                      target.setStringValue(publicOfferRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "PublicOfferRefNo" element
                 */
                public void xsetPublicOfferRefNo(tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType publicOfferRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().add_element_user(PUBLICOFFERREFNO$0);
                      }
                      target.set(publicOfferRefNo);
                    }
                }
            }
            /**
             * An XML NewTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public static class NewTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public NewTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MEMBERCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "MemberCode");
                private static final javax.xml.namespace.QName INVSACCNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName FORMEMBERCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ForMemberCode");
                private static final javax.xml.namespace.QName FORINVSACCNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ForInvsAccNo");
                private static final javax.xml.namespace.QName MIC$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "Amount");
                
                
                /**
                 * Gets the "MemberCode" element
                 */
                public java.lang.String getMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MemberCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MemberCode" element
                 */
                public void setMemberCode(java.lang.String memberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERCODE$0);
                      }
                      target.setStringValue(memberCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "MemberCode" element
                 */
                public void xsetMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode memberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBERCODE$0);
                      }
                      target.set(memberCode);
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
                 * Gets the "ForMemberCode" element
                 */
                public java.lang.String getForMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMEMBERCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ForMemberCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMEMBERCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ForMemberCode" element
                 */
                public void setForMemberCode(java.lang.String forMemberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMEMBERCODE$4);
                      }
                      target.setStringValue(forMemberCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "ForMemberCode" element
                 */
                public void xsetForMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forMemberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(FORMEMBERCODE$4);
                      }
                      target.set(forMemberCode);
                    }
                }
                
                /**
                 * Gets the "ForInvsAccNo" element
                 */
                public java.lang.String getForInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORINVSACCNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ForInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetForInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(FORINVSACCNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ForInvsAccNo" element
                 */
                public void setForInvsAccNo(java.lang.String forInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORINVSACCNO$6);
                      }
                      target.setStringValue(forInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ForInvsAccNo" element
                 */
                public void xsetForInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber forInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(FORINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(FORINVSACCNO$6);
                      }
                      target.set(forInvsAccNo);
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
            }
            /**
             * An XML ProcessTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public static class ProcessTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public ProcessTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName PUBLICOFFERREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "PublicOfferRefNo");
                
                
                /**
                 * Gets the "PublicOfferRefNo" element
                 */
                public java.lang.String getPublicOfferRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "PublicOfferRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType xgetPublicOfferRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "PublicOfferRefNo" element
                 */
                public void setPublicOfferRefNo(java.lang.String publicOfferRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PUBLICOFFERREFNO$0);
                      }
                      target.setStringValue(publicOfferRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "PublicOfferRefNo" element
                 */
                public void xsetPublicOfferRefNo(tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType publicOfferRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().add_element_user(PUBLICOFFERREFNO$0);
                      }
                      target.set(publicOfferRefNo);
                    }
                }
            }
            /**
             * An XML CancelTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public static class CancelTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public CancelTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MEMBERCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "MemberCode");
                private static final javax.xml.namespace.QName INVSACCNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName FORMEMBERCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ForMemberCode");
                private static final javax.xml.namespace.QName FORINVSACCNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ForInvsAccNo");
                private static final javax.xml.namespace.QName MIC$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "Amount");
                
                
                /**
                 * Gets the "MemberCode" element
                 */
                public java.lang.String getMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MemberCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MemberCode" element
                 */
                public void setMemberCode(java.lang.String memberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERCODE$0);
                      }
                      target.setStringValue(memberCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "MemberCode" element
                 */
                public void xsetMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode memberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBERCODE$0);
                      }
                      target.set(memberCode);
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
                 * Gets the "ForMemberCode" element
                 */
                public java.lang.String getForMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMEMBERCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ForMemberCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMEMBERCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ForMemberCode" element
                 */
                public void setForMemberCode(java.lang.String forMemberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMEMBERCODE$4);
                      }
                      target.setStringValue(forMemberCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "ForMemberCode" element
                 */
                public void xsetForMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forMemberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(FORMEMBERCODE$4);
                      }
                      target.set(forMemberCode);
                    }
                }
                
                /**
                 * Gets the "ForInvsAccNo" element
                 */
                public java.lang.String getForInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORINVSACCNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ForInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetForInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(FORINVSACCNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ForInvsAccNo" element
                 */
                public void setForInvsAccNo(java.lang.String forInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORINVSACCNO$6);
                      }
                      target.setStringValue(forInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ForInvsAccNo" element
                 */
                public void xsetForInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber forInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(FORINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(FORINVSACCNO$6);
                      }
                      target.set(forInvsAccNo);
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
            }
            /**
             * An XML ProcessCancelTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public static class ProcessCancelTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public ProcessCancelTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName PUBLICOFFERREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "PublicOfferRefNo");
                
                
                /**
                 * Gets the "PublicOfferRefNo" element
                 */
                public java.lang.String getPublicOfferRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "PublicOfferRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType xgetPublicOfferRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "PublicOfferRefNo" element
                 */
                public void setPublicOfferRefNo(java.lang.String publicOfferRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PUBLICOFFERREFNO$0);
                      }
                      target.setStringValue(publicOfferRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "PublicOfferRefNo" element
                 */
                public void xsetPublicOfferRefNo(tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType publicOfferRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().add_element_user(PUBLICOFFERREFNO$0);
                      }
                      target.set(publicOfferRefNo);
                    }
                }
            }
            /**
             * An XML UnknownAccTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public static class UnknownAccTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public UnknownAccTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MIC$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "Amount");
                
                
                /**
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$0, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$0, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$2, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$2, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$2);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$2);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$4);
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
             * An XML ProcessUnknownAccTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public static class ProcessUnknownAccTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public ProcessUnknownAccTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName PUBLICOFFERREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/pon/message/pon/v0_005", "PublicOfferRefNo");
                
                
                /**
                 * Gets the "PublicOfferRefNo" element
                 */
                public java.lang.String getPublicOfferRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "PublicOfferRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType xgetPublicOfferRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "PublicOfferRefNo" element
                 */
                public void setPublicOfferRefNo(java.lang.String publicOfferRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PUBLICOFFERREFNO$0);
                      }
                      target.setStringValue(publicOfferRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "PublicOfferRefNo" element
                 */
                public void xsetPublicOfferRefNo(tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType publicOfferRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().find_element_user(PUBLICOFFERREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType)get_store().add_element_user(PUBLICOFFERREFNO$0);
                      }
                      target.set(publicOfferRefNo);
                    }
                }
            }
        }
    }
}
