/*
 * An XML document type.
 * Localname: Securities
 * Namespace: http://ksp.mkk.com.tr/securities/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.securities.message.webservice.v0001.impl;
/**
 * A document containing one Securities(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public class SecuritiesDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SECURITIES$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/webservice/v0_001", "Securities");
    
    
    /**
     * Gets the "Securities" element
     */
    public tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities getSecurities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities target = null;
            target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities)get_store().find_element_user(SECURITIES$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Securities" element
     */
    public void setSecurities(tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities securities)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities target = null;
            target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities)get_store().find_element_user(SECURITIES$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities)get_store().add_element_user(SECURITIES$0);
            }
            target.set(securities);
        }
    }
    
    /**
     * Appends and returns a new empty "Securities" element
     */
    public tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities addNewSecurities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities target = null;
            target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities)get_store().add_element_user(SECURITIES$0);
            return target;
        }
    }
    /**
     * An XML Securities(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public static class SecuritiesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities
    {
        private static final long serialVersionUID = 1L;
        
        public SecuritiesImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OPERATIONS$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/webservice/v0_001", "Operations");
        
        
        /**
         * Gets the "Operations" element
         */
        public tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations getOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations target = null;
                target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "Operations" element
         */
        public void setOperations(tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations operations)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations target = null;
                target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations)get_store().add_element_user(OPERATIONS$0);
                }
                target.set(operations);
            }
        }
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        public tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations addNewOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations target = null;
                target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations)get_store().add_element_user(OPERATIONS$0);
                return target;
            }
        }
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public static class OperationsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations
        {
            private static final long serialVersionUID = 1L;
            
            public OperationsImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName GETINFO$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/webservice/v0_001", "GetInfo");
            private static final javax.xml.namespace.QName GETADDRESS$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/webservice/v0_001", "GetAddress");
            
            
            /**
             * Gets the "GetInfo" element
             */
            public tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo getGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo target = null;
                    target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo)get_store().find_element_user(GETINFO$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetInfo" element
             */
            public boolean isSetGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETINFO$0) != 0;
                }
            }
            
            /**
             * Sets the "GetInfo" element
             */
            public void setGetInfo(tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo getInfo)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo target = null;
                    target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo)get_store().find_element_user(GETINFO$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo)get_store().add_element_user(GETINFO$0);
                    }
                    target.set(getInfo);
                }
            }
            
            /**
             * Appends and returns a new empty "GetInfo" element
             */
            public tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo addNewGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo target = null;
                    target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo)get_store().add_element_user(GETINFO$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetInfo" element
             */
            public void unsetGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETINFO$0, 0);
                }
            }
            
            /**
             * Gets the "GetAddress" element
             */
            public tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress getGetAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress target = null;
                    target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress)get_store().find_element_user(GETADDRESS$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetAddress" element
             */
            public boolean isSetGetAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETADDRESS$2) != 0;
                }
            }
            
            /**
             * Sets the "GetAddress" element
             */
            public void setGetAddress(tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress getAddress)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress target = null;
                    target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress)get_store().find_element_user(GETADDRESS$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress)get_store().add_element_user(GETADDRESS$2);
                    }
                    target.set(getAddress);
                }
            }
            
            /**
             * Appends and returns a new empty "GetAddress" element
             */
            public tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress addNewGetAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress target = null;
                    target = (tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress)get_store().add_element_user(GETADDRESS$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetAddress" element
             */
            public void unsetGetAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETADDRESS$2, 0);
                }
            }
            /**
             * An XML GetInfo(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo
            {
                private static final long serialVersionUID = 1L;
                
                public GetInfoImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ISIN$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/webservice/v0_001", "ISIN");
                
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$0, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$0);
                      }
                      target.set(isin);
                    }
                }
            }
            /**
             * An XML GetAddress(@http://ksp.mkk.com.tr/securities/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetAddressImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetAddress
            {
                private static final long serialVersionUID = 1L;
                
                public GetAddressImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ISIN$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/webservice/v0_001", "ISIN");
                
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$0, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$0);
                      }
                      target.set(isin);
                    }
                }
            }
        }
    }
}
