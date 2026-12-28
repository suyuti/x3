/*
 * XML Type:  HeaderType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML HeaderType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class HeaderTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType
{
    private static final long serialVersionUID = 1L;
    
    public HeaderTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BASICHEADERBLOCK$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "BasicHeaderBlock");
    private static final javax.xml.namespace.QName APPLICATIONHEADERBLOCK$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "ApplicationHeaderBlock");
    private static final javax.xml.namespace.QName USERHEADERBLOCK$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "UserHeaderBlock");
    
    
    /**
     * Gets the "BasicHeaderBlock" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock getBasicHeaderBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock)get_store().find_element_user(BASICHEADERBLOCK$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "BasicHeaderBlock" element
     */
    public void setBasicHeaderBlock(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock basicHeaderBlock)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock)get_store().find_element_user(BASICHEADERBLOCK$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock)get_store().add_element_user(BASICHEADERBLOCK$0);
            }
            target.set(basicHeaderBlock);
        }
    }
    
    /**
     * Appends and returns a new empty "BasicHeaderBlock" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock addNewBasicHeaderBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock)get_store().add_element_user(BASICHEADERBLOCK$0);
            return target;
        }
    }
    
    /**
     * Gets the "ApplicationHeaderBlock" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock getApplicationHeaderBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock)get_store().find_element_user(APPLICATIONHEADERBLOCK$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ApplicationHeaderBlock" element
     */
    public void setApplicationHeaderBlock(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock applicationHeaderBlock)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock)get_store().find_element_user(APPLICATIONHEADERBLOCK$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock)get_store().add_element_user(APPLICATIONHEADERBLOCK$2);
            }
            target.set(applicationHeaderBlock);
        }
    }
    
    /**
     * Appends and returns a new empty "ApplicationHeaderBlock" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock addNewApplicationHeaderBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock)get_store().add_element_user(APPLICATIONHEADERBLOCK$2);
            return target;
        }
    }
    
    /**
     * Gets the "UserHeaderBlock" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock getUserHeaderBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock)get_store().find_element_user(USERHEADERBLOCK$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "UserHeaderBlock" element
     */
    public void setUserHeaderBlock(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock userHeaderBlock)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock)get_store().find_element_user(USERHEADERBLOCK$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock)get_store().add_element_user(USERHEADERBLOCK$4);
            }
            target.set(userHeaderBlock);
        }
    }
    
    /**
     * Appends and returns a new empty "UserHeaderBlock" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock addNewUserHeaderBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock)get_store().add_element_user(USERHEADERBLOCK$4);
            return target;
        }
    }
    /**
     * An XML BasicHeaderBlock(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
     *
     * This is a complex type.
     */
    public static class BasicHeaderBlockImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock
    {
        private static final long serialVersionUID = 1L;
        
        public BasicHeaderBlockImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName APPLICATIONIDENTIFIER$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "ApplicationIdentifier");
        private static final javax.xml.namespace.QName SERVICEIDENTIFIER$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "ServiceIdentifier");
        private static final javax.xml.namespace.QName SENDERBICCODE$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SenderBicCode");
        private static final javax.xml.namespace.QName SESSIONNUMBER$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SessionNumber");
        private static final javax.xml.namespace.QName SERIALNUMBER$8 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SerialNumber");
        
        
        /**
         * Gets the "ApplicationIdentifier" element
         */
        public java.lang.String getApplicationIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONIDENTIFIER$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ApplicationIdentifier" element
         */
        public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier xgetApplicationIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier)get_store().find_element_user(APPLICATIONIDENTIFIER$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "ApplicationIdentifier" element
         */
        public boolean isSetApplicationIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(APPLICATIONIDENTIFIER$0) != 0;
            }
        }
        
        /**
         * Sets the "ApplicationIdentifier" element
         */
        public void setApplicationIdentifier(java.lang.String applicationIdentifier)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONIDENTIFIER$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONIDENTIFIER$0);
                }
                target.setStringValue(applicationIdentifier);
            }
        }
        
        /**
         * Sets (as xml) the "ApplicationIdentifier" element
         */
        public void xsetApplicationIdentifier(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier applicationIdentifier)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier)get_store().find_element_user(APPLICATIONIDENTIFIER$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier)get_store().add_element_user(APPLICATIONIDENTIFIER$0);
                }
                target.set(applicationIdentifier);
            }
        }
        
        /**
         * Unsets the "ApplicationIdentifier" element
         */
        public void unsetApplicationIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(APPLICATIONIDENTIFIER$0, 0);
            }
        }
        
        /**
         * Gets the "ServiceIdentifier" element
         */
        public java.lang.String getServiceIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERVICEIDENTIFIER$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ServiceIdentifier" element
         */
        public org.apache.xmlbeans.XmlString xgetServiceIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SERVICEIDENTIFIER$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "ServiceIdentifier" element
         */
        public boolean isSetServiceIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SERVICEIDENTIFIER$2) != 0;
            }
        }
        
        /**
         * Sets the "ServiceIdentifier" element
         */
        public void setServiceIdentifier(java.lang.String serviceIdentifier)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERVICEIDENTIFIER$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SERVICEIDENTIFIER$2);
                }
                target.setStringValue(serviceIdentifier);
            }
        }
        
        /**
         * Sets (as xml) the "ServiceIdentifier" element
         */
        public void xsetServiceIdentifier(org.apache.xmlbeans.XmlString serviceIdentifier)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SERVICEIDENTIFIER$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SERVICEIDENTIFIER$2);
                }
                target.set(serviceIdentifier);
            }
        }
        
        /**
         * Unsets the "ServiceIdentifier" element
         */
        public void unsetServiceIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SERVICEIDENTIFIER$2, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERBICCODE$4, 0);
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
        public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode xgetSenderBicCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode)get_store().find_element_user(SENDERBICCODE$4, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERBICCODE$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDERBICCODE$4);
                }
                target.setStringValue(senderBicCode);
            }
        }
        
        /**
         * Sets (as xml) the "SenderBicCode" element
         */
        public void xsetSenderBicCode(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode senderBicCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode)get_store().find_element_user(SENDERBICCODE$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode)get_store().add_element_user(SENDERBICCODE$4);
                }
                target.set(senderBicCode);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SESSIONNUMBER$6, 0);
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
        public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber xgetSessionNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber)get_store().find_element_user(SESSIONNUMBER$6, 0);
                return target;
            }
        }
        
        /**
         * True if has "SessionNumber" element
         */
        public boolean isSetSessionNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SESSIONNUMBER$6) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SESSIONNUMBER$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SESSIONNUMBER$6);
                }
                target.setStringValue(sessionNumber);
            }
        }
        
        /**
         * Sets (as xml) the "SessionNumber" element
         */
        public void xsetSessionNumber(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber sessionNumber)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber)get_store().find_element_user(SESSIONNUMBER$6, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber)get_store().add_element_user(SESSIONNUMBER$6);
                }
                target.set(sessionNumber);
            }
        }
        
        /**
         * Unsets the "SessionNumber" element
         */
        public void unsetSessionNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SESSIONNUMBER$6, 0);
            }
        }
        
        /**
         * Gets the "SerialNumber" element
         */
        public java.lang.String getSerialNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERIALNUMBER$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SerialNumber" element
         */
        public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber xgetSerialNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber)get_store().find_element_user(SERIALNUMBER$8, 0);
                return target;
            }
        }
        
        /**
         * True if has "SerialNumber" element
         */
        public boolean isSetSerialNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SERIALNUMBER$8) != 0;
            }
        }
        
        /**
         * Sets the "SerialNumber" element
         */
        public void setSerialNumber(java.lang.String serialNumber)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERIALNUMBER$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SERIALNUMBER$8);
                }
                target.setStringValue(serialNumber);
            }
        }
        
        /**
         * Sets (as xml) the "SerialNumber" element
         */
        public void xsetSerialNumber(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber serialNumber)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber)get_store().find_element_user(SERIALNUMBER$8, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber)get_store().add_element_user(SERIALNUMBER$8);
                }
                target.set(serialNumber);
            }
        }
        
        /**
         * Unsets the "SerialNumber" element
         */
        public void unsetSerialNumber()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SERIALNUMBER$8, 0);
            }
        }
        /**
         * An XML ApplicationIdentifier(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$BasicHeaderBlock$ApplicationIdentifier.
         */
        public static class ApplicationIdentifierImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.ApplicationIdentifier
        {
            private static final long serialVersionUID = 1L;
            
            public ApplicationIdentifierImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected ApplicationIdentifierImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
        /**
         * An XML SenderBicCode(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$BasicHeaderBlock$SenderBicCode.
         */
        public static class SenderBicCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SenderBicCode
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
         * An XML SessionNumber(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$BasicHeaderBlock$SessionNumber.
         */
        public static class SessionNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SessionNumber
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
         * An XML SerialNumber(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$BasicHeaderBlock$SerialNumber.
         */
        public static class SerialNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.BasicHeaderBlock.SerialNumber
        {
            private static final long serialVersionUID = 1L;
            
            public SerialNumberImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected SerialNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
    }
    /**
     * An XML ApplicationHeaderBlock(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
     *
     * This is a complex type.
     */
    public static class ApplicationHeaderBlockImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock
    {
        private static final long serialVersionUID = 1L;
        
        public ApplicationHeaderBlockImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName INPUTOUTPUTIDENTIFIER$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "InputOutputIdentifier");
        private static final javax.xml.namespace.QName MESSAGETYPE$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "MessageType");
        private static final javax.xml.namespace.QName RECEIVERBICCODE$4 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "ReceiverBicCode");
        private static final javax.xml.namespace.QName SWIFTINPUTTIME$6 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SwiftInputTime");
        private static final javax.xml.namespace.QName MESSAGEINPUTREFERENCE$8 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "MessageInputReference");
        private static final javax.xml.namespace.QName MESSAGEPRIORITY$10 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "MessagePriority");
        private static final javax.xml.namespace.QName SWIFTOUTPUTDATE$12 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SwiftOutputDate");
        private static final javax.xml.namespace.QName SWIFTOUTPUTTIME$14 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SwiftOutputTime");
        
        
        /**
         * Gets the "InputOutputIdentifier" element
         */
        public java.lang.String getInputOutputIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTOUTPUTIDENTIFIER$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "InputOutputIdentifier" element
         */
        public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier xgetInputOutputIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier)get_store().find_element_user(INPUTOUTPUTIDENTIFIER$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "InputOutputIdentifier" element
         */
        public void setInputOutputIdentifier(java.lang.String inputOutputIdentifier)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTOUTPUTIDENTIFIER$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INPUTOUTPUTIDENTIFIER$0);
                }
                target.setStringValue(inputOutputIdentifier);
            }
        }
        
        /**
         * Sets (as xml) the "InputOutputIdentifier" element
         */
        public void xsetInputOutputIdentifier(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier inputOutputIdentifier)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier)get_store().find_element_user(INPUTOUTPUTIDENTIFIER$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier)get_store().add_element_user(INPUTOUTPUTIDENTIFIER$0);
                }
                target.set(inputOutputIdentifier);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGETYPE$2, 0);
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
        public org.apache.xmlbeans.XmlString xgetMessageType()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGETYPE$2, 0);
                return target;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGETYPE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MESSAGETYPE$2);
                }
                target.setStringValue(messageType);
            }
        }
        
        /**
         * Sets (as xml) the "MessageType" element
         */
        public void xsetMessageType(org.apache.xmlbeans.XmlString messageType)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGETYPE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MESSAGETYPE$2);
                }
                target.set(messageType);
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
        public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode xgetReceiverBicCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode)get_store().find_element_user(RECEIVERBICCODE$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "ReceiverBicCode" element
         */
        public boolean isSetReceiverBicCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(RECEIVERBICCODE$4) != 0;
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
        public void xsetReceiverBicCode(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode receiverBicCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode)get_store().find_element_user(RECEIVERBICCODE$4, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode)get_store().add_element_user(RECEIVERBICCODE$4);
                }
                target.set(receiverBicCode);
            }
        }
        
        /**
         * Unsets the "ReceiverBicCode" element
         */
        public void unsetReceiverBicCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(RECEIVERBICCODE$4, 0);
            }
        }
        
        /**
         * Gets the "SwiftInputTime" element
         */
        public java.util.Calendar getSwiftInputTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTINPUTTIME$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "SwiftInputTime" element
         */
        public org.apache.xmlbeans.XmlTime xgetSwiftInputTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlTime target = null;
                target = (org.apache.xmlbeans.XmlTime)get_store().find_element_user(SWIFTINPUTTIME$6, 0);
                return target;
            }
        }
        
        /**
         * True if has "SwiftInputTime" element
         */
        public boolean isSetSwiftInputTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SWIFTINPUTTIME$6) != 0;
            }
        }
        
        /**
         * Sets the "SwiftInputTime" element
         */
        public void setSwiftInputTime(java.util.Calendar swiftInputTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTINPUTTIME$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SWIFTINPUTTIME$6);
                }
                target.setCalendarValue(swiftInputTime);
            }
        }
        
        /**
         * Sets (as xml) the "SwiftInputTime" element
         */
        public void xsetSwiftInputTime(org.apache.xmlbeans.XmlTime swiftInputTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlTime target = null;
                target = (org.apache.xmlbeans.XmlTime)get_store().find_element_user(SWIFTINPUTTIME$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlTime)get_store().add_element_user(SWIFTINPUTTIME$6);
                }
                target.set(swiftInputTime);
            }
        }
        
        /**
         * Unsets the "SwiftInputTime" element
         */
        public void unsetSwiftInputTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SWIFTINPUTTIME$6, 0);
            }
        }
        
        /**
         * Gets the "MessageInputReference" element
         */
        public java.lang.String getMessageInputReference()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEINPUTREFERENCE$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "MessageInputReference" element
         */
        public org.apache.xmlbeans.XmlString xgetMessageInputReference()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGEINPUTREFERENCE$8, 0);
                return target;
            }
        }
        
        /**
         * True if has "MessageInputReference" element
         */
        public boolean isSetMessageInputReference()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(MESSAGEINPUTREFERENCE$8) != 0;
            }
        }
        
        /**
         * Sets the "MessageInputReference" element
         */
        public void setMessageInputReference(java.lang.String messageInputReference)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEINPUTREFERENCE$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MESSAGEINPUTREFERENCE$8);
                }
                target.setStringValue(messageInputReference);
            }
        }
        
        /**
         * Sets (as xml) the "MessageInputReference" element
         */
        public void xsetMessageInputReference(org.apache.xmlbeans.XmlString messageInputReference)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGEINPUTREFERENCE$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MESSAGEINPUTREFERENCE$8);
                }
                target.set(messageInputReference);
            }
        }
        
        /**
         * Unsets the "MessageInputReference" element
         */
        public void unsetMessageInputReference()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(MESSAGEINPUTREFERENCE$8, 0);
            }
        }
        
        /**
         * Gets the "MessagePriority" element
         */
        public java.lang.String getMessagePriority()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEPRIORITY$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "MessagePriority" element
         */
        public org.apache.xmlbeans.XmlString xgetMessagePriority()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGEPRIORITY$10, 0);
                return target;
            }
        }
        
        /**
         * True if has "MessagePriority" element
         */
        public boolean isSetMessagePriority()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(MESSAGEPRIORITY$10) != 0;
            }
        }
        
        /**
         * Sets the "MessagePriority" element
         */
        public void setMessagePriority(java.lang.String messagePriority)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEPRIORITY$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MESSAGEPRIORITY$10);
                }
                target.setStringValue(messagePriority);
            }
        }
        
        /**
         * Sets (as xml) the "MessagePriority" element
         */
        public void xsetMessagePriority(org.apache.xmlbeans.XmlString messagePriority)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGEPRIORITY$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MESSAGEPRIORITY$10);
                }
                target.set(messagePriority);
            }
        }
        
        /**
         * Unsets the "MessagePriority" element
         */
        public void unsetMessagePriority()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(MESSAGEPRIORITY$10, 0);
            }
        }
        
        /**
         * Gets the "SwiftOutputDate" element
         */
        public java.util.Calendar getSwiftOutputDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTOUTPUTDATE$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "SwiftOutputDate" element
         */
        public org.apache.xmlbeans.XmlDate xgetSwiftOutputDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(SWIFTOUTPUTDATE$12, 0);
                return target;
            }
        }
        
        /**
         * True if has "SwiftOutputDate" element
         */
        public boolean isSetSwiftOutputDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SWIFTOUTPUTDATE$12) != 0;
            }
        }
        
        /**
         * Sets the "SwiftOutputDate" element
         */
        public void setSwiftOutputDate(java.util.Calendar swiftOutputDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTOUTPUTDATE$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SWIFTOUTPUTDATE$12);
                }
                target.setCalendarValue(swiftOutputDate);
            }
        }
        
        /**
         * Sets (as xml) the "SwiftOutputDate" element
         */
        public void xsetSwiftOutputDate(org.apache.xmlbeans.XmlDate swiftOutputDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(SWIFTOUTPUTDATE$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(SWIFTOUTPUTDATE$12);
                }
                target.set(swiftOutputDate);
            }
        }
        
        /**
         * Unsets the "SwiftOutputDate" element
         */
        public void unsetSwiftOutputDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SWIFTOUTPUTDATE$12, 0);
            }
        }
        
        /**
         * Gets the "SwiftOutputTime" element
         */
        public java.util.Calendar getSwiftOutputTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTOUTPUTTIME$14, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "SwiftOutputTime" element
         */
        public org.apache.xmlbeans.XmlTime xgetSwiftOutputTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlTime target = null;
                target = (org.apache.xmlbeans.XmlTime)get_store().find_element_user(SWIFTOUTPUTTIME$14, 0);
                return target;
            }
        }
        
        /**
         * True if has "SwiftOutputTime" element
         */
        public boolean isSetSwiftOutputTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SWIFTOUTPUTTIME$14) != 0;
            }
        }
        
        /**
         * Sets the "SwiftOutputTime" element
         */
        public void setSwiftOutputTime(java.util.Calendar swiftOutputTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTOUTPUTTIME$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SWIFTOUTPUTTIME$14);
                }
                target.setCalendarValue(swiftOutputTime);
            }
        }
        
        /**
         * Sets (as xml) the "SwiftOutputTime" element
         */
        public void xsetSwiftOutputTime(org.apache.xmlbeans.XmlTime swiftOutputTime)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlTime target = null;
                target = (org.apache.xmlbeans.XmlTime)get_store().find_element_user(SWIFTOUTPUTTIME$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlTime)get_store().add_element_user(SWIFTOUTPUTTIME$14);
                }
                target.set(swiftOutputTime);
            }
        }
        
        /**
         * Unsets the "SwiftOutputTime" element
         */
        public void unsetSwiftOutputTime()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SWIFTOUTPUTTIME$14, 0);
            }
        }
        /**
         * An XML InputOutputIdentifier(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$ApplicationHeaderBlock$InputOutputIdentifier.
         */
        public static class InputOutputIdentifierImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.InputOutputIdentifier
        {
            private static final long serialVersionUID = 1L;
            
            public InputOutputIdentifierImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType, false);
            }
            
            protected InputOutputIdentifierImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
            {
                super(sType, b);
            }
        }
        /**
         * An XML ReceiverBicCode(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$ApplicationHeaderBlock$ReceiverBicCode.
         */
        public static class ReceiverBicCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.ApplicationHeaderBlock.ReceiverBicCode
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
    }
    /**
     * An XML UserHeaderBlock(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
     *
     * This is a complex type.
     */
    public static class UserHeaderBlockImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock
    {
        private static final long serialVersionUID = 1L;
        
        public UserHeaderBlockImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName MESSAGEUSERREF$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "MessageUserRef");
        
        
        /**
         * Gets the "MessageUserRef" element
         */
        public java.lang.String getMessageUserRef()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEUSERREF$0, 0);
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
        public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef xgetMessageUserRef()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef)get_store().find_element_user(MESSAGEUSERREF$0, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEUSERREF$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MESSAGEUSERREF$0);
                }
                target.setStringValue(messageUserRef);
            }
        }
        
        /**
         * Sets (as xml) the "MessageUserRef" element
         */
        public void xsetMessageUserRef(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef messageUserRef)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef target = null;
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef)get_store().find_element_user(MESSAGEUSERREF$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef)get_store().add_element_user(MESSAGEUSERREF$0);
                }
                target.set(messageUserRef);
            }
        }
        /**
         * An XML MessageUserRef(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
         *
         * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType$UserHeaderBlock$MessageUserRef.
         */
        public static class MessageUserRefImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.HeaderType.UserHeaderBlock.MessageUserRef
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
    }
}
