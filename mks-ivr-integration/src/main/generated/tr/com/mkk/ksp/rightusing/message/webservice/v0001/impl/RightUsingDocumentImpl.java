/*
 * An XML document type.
 * Localname: RightUsing
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.webservice.v0001.impl;
/**
 * A document containing one RightUsing(@http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public class RightUsingDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument
{
    private static final long serialVersionUID = 1L;
    
    public RightUsingDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RIGHTUSING$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001", "RightUsing");
    
    
    /**
     * Gets the "RightUsing" element
     */
    public tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing getRightUsing()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing target = null;
            target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing)get_store().find_element_user(RIGHTUSING$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RightUsing" element
     */
    public void setRightUsing(tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing rightUsing)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing target = null;
            target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing)get_store().find_element_user(RIGHTUSING$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing)get_store().add_element_user(RIGHTUSING$0);
            }
            target.set(rightUsing);
        }
    }
    
    /**
     * Appends and returns a new empty "RightUsing" element
     */
    public tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing addNewRightUsing()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing target = null;
            target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing)get_store().add_element_user(RIGHTUSING$0);
            return target;
        }
    }
    /**
     * An XML RightUsing(@http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public static class RightUsingImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing
    {
        private static final long serialVersionUID = 1L;
        
        public RightUsingImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OPERATIONS$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001", "Operations");
        
        
        /**
         * Gets the "Operations" element
         */
        public tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations getOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations target = null;
                target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations)get_store().find_element_user(OPERATIONS$0, 0);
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
        public void setOperations(tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations operations)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations target = null;
                target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations)get_store().add_element_user(OPERATIONS$0);
                }
                target.set(operations);
            }
        }
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        public tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations addNewOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations target = null;
                target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations)get_store().add_element_user(OPERATIONS$0);
                return target;
            }
        }
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public static class OperationsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations
        {
            private static final long serialVersionUID = 1L;
            
            public OperationsImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName GETRIGHTUSINGINFO$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001", "GetRightUsingInfo");
            
            
            /**
             * Gets the "GetRightUsingInfo" element
             */
            public tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo getGetRightUsingInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo)get_store().find_element_user(GETRIGHTUSINGINFO$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * Sets the "GetRightUsingInfo" element
             */
            public void setGetRightUsingInfo(tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo getRightUsingInfo)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo)get_store().find_element_user(GETRIGHTUSINGINFO$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo)get_store().add_element_user(GETRIGHTUSINGINFO$0);
                    }
                    target.set(getRightUsingInfo);
                }
            }
            
            /**
             * Appends and returns a new empty "GetRightUsingInfo" element
             */
            public tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo addNewGetRightUsingInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo target = null;
                    target = (tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo)get_store().add_element_user(GETRIGHTUSINGINFO$0);
                    return target;
                }
            }
            /**
             * An XML GetRightUsingInfo(@http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetRightUsingInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo
            {
                private static final long serialVersionUID = 1L;
                
                public GetRightUsingInfoImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ISIN$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/webservice/v0_001", "ISIN");
                
                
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
