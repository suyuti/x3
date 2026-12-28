/*
 * An XML document type.
 * Localname: InvBlockageMessage
 * Namespace: http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005
 * Java type: tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.invblokage.message.invblokage.v0005.impl;
/**
 * A document containing one InvBlockageMessage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005) element.
 *
 * This is a complex type.
 */
public class InvBlockageMessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public InvBlockageMessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INVBLOCKAGEMESSAGE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "InvBlockageMessage");
    
    
    /**
     * Gets the "InvBlockageMessage" element
     */
    public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage getInvBlockageMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage target = null;
            target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage)get_store().find_element_user(INVBLOCKAGEMESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InvBlockageMessage" element
     */
    public void setInvBlockageMessage(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage invBlockageMessage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage target = null;
            target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage)get_store().find_element_user(INVBLOCKAGEMESSAGE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage)get_store().add_element_user(INVBLOCKAGEMESSAGE$0);
            }
            target.set(invBlockageMessage);
        }
    }
    
    /**
     * Appends and returns a new empty "InvBlockageMessage" element
     */
    public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage addNewInvBlockageMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage target = null;
            target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage)get_store().add_element_user(INVBLOCKAGEMESSAGE$0);
            return target;
        }
    }
    /**
     * An XML InvBlockageMessage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
     *
     * This is a complex type.
     */
    public static class InvBlockageMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage
    {
        private static final long serialVersionUID = 1L;
        
        public InvBlockageMessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName INVBLOCKAGEBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "InvBlockageBody");
        
        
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
         * Gets the "InvBlockageBody" element
         */
        public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody getInvBlockageBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody target = null;
                target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody)get_store().find_element_user(INVBLOCKAGEBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "InvBlockageBody" element
         */
        public void setInvBlockageBody(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody invBlockageBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody target = null;
                target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody)get_store().find_element_user(INVBLOCKAGEBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody)get_store().add_element_user(INVBLOCKAGEBODY$2);
                }
                target.set(invBlockageBody);
            }
        }
        
        /**
         * Appends and returns a new empty "InvBlockageBody" element
         */
        public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody addNewInvBlockageBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody target = null;
                target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody)get_store().add_element_user(INVBLOCKAGEBODY$2);
                return target;
            }
        }
        /**
         * An XML InvBlockageBody(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
         *
         * This is a complex type.
         */
        public static class InvBlockageBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody
        {
            private static final long serialVersionUID = 1L;
            
            public InvBlockageBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName PUTBLOCKAGE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "PutBlockage");
            private static final javax.xml.namespace.QName AUTOBLOCKAGE$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "AutoBlockage");
            private static final javax.xml.namespace.QName CANCELAUTOBLOCKAGE$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "CancelAutoBlockage");
            
            
            /**
             * Gets the "PutBlockage" element
             */
            public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage getPutBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage target = null;
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage)get_store().find_element_user(PUTBLOCKAGE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "PutBlockage" element
             */
            public boolean isSetPutBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PUTBLOCKAGE$0) != 0;
                }
            }
            
            /**
             * Sets the "PutBlockage" element
             */
            public void setPutBlockage(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage target = null;
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage)get_store().find_element_user(PUTBLOCKAGE$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage)get_store().add_element_user(PUTBLOCKAGE$0);
                    }
                    target.set(putBlockage);
                }
            }
            
            /**
             * Appends and returns a new empty "PutBlockage" element
             */
            public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage addNewPutBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage target = null;
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage)get_store().add_element_user(PUTBLOCKAGE$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "PutBlockage" element
             */
            public void unsetPutBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PUTBLOCKAGE$0, 0);
                }
            }
            
            /**
             * Gets the "AutoBlockage" element
             */
            public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage getAutoBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage target = null;
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage)get_store().find_element_user(AUTOBLOCKAGE$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "AutoBlockage" element
             */
            public boolean isSetAutoBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(AUTOBLOCKAGE$2) != 0;
                }
            }
            
            /**
             * Sets the "AutoBlockage" element
             */
            public void setAutoBlockage(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage target = null;
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage)get_store().find_element_user(AUTOBLOCKAGE$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage)get_store().add_element_user(AUTOBLOCKAGE$2);
                    }
                    target.set(autoBlockage);
                }
            }
            
            /**
             * Appends and returns a new empty "AutoBlockage" element
             */
            public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage addNewAutoBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage target = null;
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage)get_store().add_element_user(AUTOBLOCKAGE$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "AutoBlockage" element
             */
            public void unsetAutoBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(AUTOBLOCKAGE$2, 0);
                }
            }
            
            /**
             * Gets the "CancelAutoBlockage" element
             */
            public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage getCancelAutoBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage target = null;
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage)get_store().find_element_user(CANCELAUTOBLOCKAGE$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CancelAutoBlockage" element
             */
            public boolean isSetCancelAutoBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CANCELAUTOBLOCKAGE$4) != 0;
                }
            }
            
            /**
             * Sets the "CancelAutoBlockage" element
             */
            public void setCancelAutoBlockage(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage cancelAutoBlockage)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage target = null;
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage)get_store().find_element_user(CANCELAUTOBLOCKAGE$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage)get_store().add_element_user(CANCELAUTOBLOCKAGE$4);
                    }
                    target.set(cancelAutoBlockage);
                }
            }
            
            /**
             * Appends and returns a new empty "CancelAutoBlockage" element
             */
            public tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage addNewCancelAutoBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage target = null;
                    target = (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage)get_store().add_element_user(CANCELAUTOBLOCKAGE$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "CancelAutoBlockage" element
             */
            public void unsetCancelAutoBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CANCELAUTOBLOCKAGE$4, 0);
                }
            }
            /**
             * An XML PutBlockage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
             *
             * This is a complex type.
             */
            public static class PutBlockageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage
            {
                private static final long serialVersionUID = 1L;
                
                public PutBlockageImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INVSREGNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "InvsRegNo");
                private static final javax.xml.namespace.QName INVSACCNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName BLOCKAGECLASS$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "BlockageClass");
                private static final javax.xml.namespace.QName BLOCKAGETYPE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "BlockageType");
                private static final javax.xml.namespace.QName INSTCODE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "InstCode");
                private static final javax.xml.namespace.QName MIC$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "Amount");
                private static final javax.xml.namespace.QName SECURITYTYPE$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "SecurityType");
                
                
                /**
                 * Gets the "InvsRegNo" element
                 */
                public java.lang.String getInvsRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$0, 0);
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
                public tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetInvsRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().find_element_user(INVSREGNO$0, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSREGNO$0);
                      }
                      target.setStringValue(invsRegNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                public void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber invsRegNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().find_element_user(INVSREGNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().add_element_user(INVSREGNO$0);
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
                 * Gets the "BlockageClass" element
                 */
                public java.lang.String getBlockageClass()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGECLASS$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BlockageClass" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass xgetBlockageClass()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass)get_store().find_element_user(BLOCKAGECLASS$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BlockageClass" element
                 */
                public void setBlockageClass(java.lang.String blockageClass)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGECLASS$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLOCKAGECLASS$4);
                      }
                      target.setStringValue(blockageClass);
                    }
                }
                
                /**
                 * Sets (as xml) the "BlockageClass" element
                 */
                public void xsetBlockageClass(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass blockageClass)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass)get_store().find_element_user(BLOCKAGECLASS$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass)get_store().add_element_user(BLOCKAGECLASS$4);
                      }
                      target.set(blockageClass);
                    }
                }
                
                /**
                 * Gets the "BlockageType" element
                 */
                public java.lang.String getBlockageType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGETYPE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BlockageType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType xgetBlockageType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType)get_store().find_element_user(BLOCKAGETYPE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BlockageType" element
                 */
                public void setBlockageType(java.lang.String blockageType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGETYPE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLOCKAGETYPE$6);
                      }
                      target.setStringValue(blockageType);
                    }
                }
                
                /**
                 * Sets (as xml) the "BlockageType" element
                 */
                public void xsetBlockageType(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType blockageType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType)get_store().find_element_user(BLOCKAGETYPE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType)get_store().add_element_user(BLOCKAGETYPE$6);
                      }
                      target.set(blockageType);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "InstCode" element
                 */
                public boolean isSetInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INSTCODE$8) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$8);
                      }
                      target.set(instCode);
                    }
                }
                
                /**
                 * Unsets the "InstCode" element
                 */
                public void unsetInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INSTCODE$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$10, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MIC" element
                 */
                public boolean isSetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MIC$10) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$10);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Unsets the "MIC" element
                 */
                public void unsetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MIC$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$12, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$12, 0);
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
                      return get_store().count_elements(ISIN$12) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$12);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$12);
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
                      get_store().remove_element(ISIN$12, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$14, 0);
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
                      return get_store().count_elements(SECADDDEF$14) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$14);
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
                      get_store().remove_element(SECADDDEF$14, 0);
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
                 * True if has "Amount" element
                 */
                public boolean isSetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(AMOUNT$16) != 0;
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
                 * Unsets the "Amount" element
                 */
                public void unsetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(AMOUNT$16, 0);
                    }
                }
                
                /**
                 * Gets the "SecurityType" element
                 */
                public java.lang.String getSecurityType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecurityType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityType xgetSecurityType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$18, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "SecurityType" element
                 */
                public boolean isSetSecurityType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SECURITYTYPE$18) != 0;
                    }
                }
                
                /**
                 * Sets the "SecurityType" element
                 */
                public void setSecurityType(java.lang.String securityType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECURITYTYPE$18);
                      }
                      target.setStringValue(securityType);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecurityType" element
                 */
                public void xsetSecurityType(tr.com.mkk.ksp.common.message.v0005.SecurityType securityType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().add_element_user(SECURITYTYPE$18);
                      }
                      target.set(securityType);
                    }
                }
                
                /**
                 * Unsets the "SecurityType" element
                 */
                public void unsetSecurityType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SECURITYTYPE$18, 0);
                    }
                }
            }
            /**
             * An XML AutoBlockage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
             *
             * This is a complex type.
             */
            public static class AutoBlockageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage
            {
                private static final long serialVersionUID = 1L;
                
                public AutoBlockageImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INVSREGNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "InvsRegNo");
                private static final javax.xml.namespace.QName BLOCKAGECLASS$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "BlockageClass");
                private static final javax.xml.namespace.QName BLOCKAGETYPE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "BlockageType");
                private static final javax.xml.namespace.QName INSTCODE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "InstCode");
                private static final javax.xml.namespace.QName INVSACCNO$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName MIC$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "Amount");
                private static final javax.xml.namespace.QName BLOCKAGESTARTDATE$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "BlockageStartDate");
                private static final javax.xml.namespace.QName BLOCKAGEENDDATE$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "BlockageEndDate");
                private static final javax.xml.namespace.QName SECURITYTYPE$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "SecurityType");
                
                
                /**
                 * Gets the "InvsRegNo" element
                 */
                public java.lang.String getInvsRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$0, 0);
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
                public tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetInvsRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().find_element_user(INVSREGNO$0, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSREGNO$0);
                      }
                      target.setStringValue(invsRegNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                public void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber invsRegNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().find_element_user(INVSREGNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().add_element_user(INVSREGNO$0);
                      }
                      target.set(invsRegNo);
                    }
                }
                
                /**
                 * Gets the "BlockageClass" element
                 */
                public java.lang.String getBlockageClass()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGECLASS$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BlockageClass" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass xgetBlockageClass()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass)get_store().find_element_user(BLOCKAGECLASS$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BlockageClass" element
                 */
                public void setBlockageClass(java.lang.String blockageClass)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGECLASS$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLOCKAGECLASS$2);
                      }
                      target.setStringValue(blockageClass);
                    }
                }
                
                /**
                 * Sets (as xml) the "BlockageClass" element
                 */
                public void xsetBlockageClass(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass blockageClass)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass)get_store().find_element_user(BLOCKAGECLASS$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass)get_store().add_element_user(BLOCKAGECLASS$2);
                      }
                      target.set(blockageClass);
                    }
                }
                
                /**
                 * Gets the "BlockageType" element
                 */
                public java.lang.String getBlockageType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGETYPE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BlockageType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType xgetBlockageType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType)get_store().find_element_user(BLOCKAGETYPE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BlockageType" element
                 */
                public void setBlockageType(java.lang.String blockageType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGETYPE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLOCKAGETYPE$4);
                      }
                      target.setStringValue(blockageType);
                    }
                }
                
                /**
                 * Sets (as xml) the "BlockageType" element
                 */
                public void xsetBlockageType(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType blockageType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType)get_store().find_element_user(BLOCKAGETYPE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType)get_store().add_element_user(BLOCKAGETYPE$4);
                      }
                      target.set(blockageType);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "InstCode" element
                 */
                public boolean isSetInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INSTCODE$6) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$6);
                      }
                      target.set(instCode);
                    }
                }
                
                /**
                 * Unsets the "InstCode" element
                 */
                public void unsetInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INSTCODE$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$8, 0);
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
                      return get_store().count_elements(INVSACCNO$8) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$8);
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
                      get_store().remove_element(INVSACCNO$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$10, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MIC" element
                 */
                public boolean isSetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MIC$10) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$10);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Unsets the "MIC" element
                 */
                public void unsetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MIC$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$12, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$12, 0);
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
                      return get_store().count_elements(ISIN$12) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$12);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$12);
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
                      get_store().remove_element(ISIN$12, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$14, 0);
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
                      return get_store().count_elements(SECADDDEF$14) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$14);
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
                      get_store().remove_element(SECADDDEF$14, 0);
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
                 * True if has "Amount" element
                 */
                public boolean isSetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(AMOUNT$16) != 0;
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
                 * Unsets the "Amount" element
                 */
                public void unsetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(AMOUNT$16, 0);
                    }
                }
                
                /**
                 * Gets the "BlockageStartDate" element
                 */
                public java.lang.String getBlockageStartDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGESTARTDATE$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BlockageStartDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetBlockageStartDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BLOCKAGESTARTDATE$18, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BlockageStartDate" element
                 */
                public void setBlockageStartDate(java.lang.String blockageStartDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGESTARTDATE$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLOCKAGESTARTDATE$18);
                      }
                      target.setStringValue(blockageStartDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "BlockageStartDate" element
                 */
                public void xsetBlockageStartDate(tr.com.mkk.ksp.common.message.v0005.DateType blockageStartDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BLOCKAGESTARTDATE$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(BLOCKAGESTARTDATE$18);
                      }
                      target.set(blockageStartDate);
                    }
                }
                
                /**
                 * Gets the "BlockageEndDate" element
                 */
                public java.lang.String getBlockageEndDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGEENDDATE$20, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BlockageEndDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetBlockageEndDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BLOCKAGEENDDATE$20, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BlockageEndDate" element
                 */
                public void setBlockageEndDate(java.lang.String blockageEndDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAGEENDDATE$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLOCKAGEENDDATE$20);
                      }
                      target.setStringValue(blockageEndDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "BlockageEndDate" element
                 */
                public void xsetBlockageEndDate(tr.com.mkk.ksp.common.message.v0005.DateType blockageEndDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BLOCKAGEENDDATE$20, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(BLOCKAGEENDDATE$20);
                      }
                      target.set(blockageEndDate);
                    }
                }
                
                /**
                 * Gets the "SecurityType" element
                 */
                public java.lang.String getSecurityType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$22, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecurityType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityType xgetSecurityType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$22, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "SecurityType" element
                 */
                public boolean isSetSecurityType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SECURITYTYPE$22) != 0;
                    }
                }
                
                /**
                 * Sets the "SecurityType" element
                 */
                public void setSecurityType(java.lang.String securityType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$22, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECURITYTYPE$22);
                      }
                      target.setStringValue(securityType);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecurityType" element
                 */
                public void xsetSecurityType(tr.com.mkk.ksp.common.message.v0005.SecurityType securityType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$22, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().add_element_user(SECURITYTYPE$22);
                      }
                      target.set(securityType);
                    }
                }
                
                /**
                 * Unsets the "SecurityType" element
                 */
                public void unsetSecurityType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SECURITYTYPE$22, 0);
                    }
                }
            }
            /**
             * An XML CancelAutoBlockage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
             *
             * This is a complex type.
             */
            public static class CancelAutoBlockageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage
            {
                private static final long serialVersionUID = 1L;
                
                public CancelAutoBlockageImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName RELATEDMSGID$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005", "RelatedMsgId");
                
                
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
            }
        }
    }
}
