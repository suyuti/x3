/*
 * An XML document type.
 * Localname: Collateral
 * Namespace: http://ksp.mkk.com.tr/collateral/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.collateral.message.webservice.v0001.impl;
/**
 * A document containing one Collateral(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public class CollateralDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument
{
    private static final long serialVersionUID = 1L;
    
    public CollateralDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COLLATERAL$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "Collateral");
    
    
    /**
     * Gets the "Collateral" element
     */
    public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral getCollateral()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral target = null;
            target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral)get_store().find_element_user(COLLATERAL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Collateral" element
     */
    public void setCollateral(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral collateral)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral target = null;
            target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral)get_store().find_element_user(COLLATERAL$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral)get_store().add_element_user(COLLATERAL$0);
            }
            target.set(collateral);
        }
    }
    
    /**
     * Appends and returns a new empty "Collateral" element
     */
    public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral addNewCollateral()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral target = null;
            target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral)get_store().add_element_user(COLLATERAL$0);
            return target;
        }
    }
    /**
     * An XML Collateral(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public static class CollateralImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral
    {
        private static final long serialVersionUID = 1L;
        
        public CollateralImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OPERATIONS$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "Operations");
        
        
        /**
         * Gets the "Operations" element
         */
        public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations getOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations target = null;
                target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations)get_store().find_element_user(OPERATIONS$0, 0);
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
        public void setOperations(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations operations)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations target = null;
                target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations)get_store().add_element_user(OPERATIONS$0);
                }
                target.set(operations);
            }
        }
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations addNewOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations target = null;
                target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations)get_store().add_element_user(OPERATIONS$0);
                return target;
            }
        }
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public static class OperationsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations
        {
            private static final long serialVersionUID = 1L;
            
            public OperationsImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName GETPLEDGEELIENORINFO$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "GetPledgeeLienorInfo");
            
            
            /**
             * Gets the "GetPledgeeLienorInfo" element
             */
            public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo getGetPledgeeLienorInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo target = null;
                    target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo)get_store().find_element_user(GETPLEDGEELIENORINFO$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * Sets the "GetPledgeeLienorInfo" element
             */
            public void setGetPledgeeLienorInfo(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo getPledgeeLienorInfo)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo target = null;
                    target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo)get_store().find_element_user(GETPLEDGEELIENORINFO$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo)get_store().add_element_user(GETPLEDGEELIENORINFO$0);
                    }
                    target.set(getPledgeeLienorInfo);
                }
            }
            
            /**
             * Appends and returns a new empty "GetPledgeeLienorInfo" element
             */
            public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo addNewGetPledgeeLienorInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo target = null;
                    target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo)get_store().add_element_user(GETPLEDGEELIENORINFO$0);
                    return target;
                }
            }
            /**
             * An XML GetPledgeeLienorInfo(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetPledgeeLienorInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo
            {
                private static final long serialVersionUID = 1L;
                
                public GetPledgeeLienorInfoImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName KEY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "Key");
                private static final javax.xml.namespace.QName TRANSACTIONTYPE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "TransactionType");
                
                
                /**
                 * Gets the "Key" element
                 */
                public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key getKey()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key target = null;
                      target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key)get_store().find_element_user(KEY$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "Key" element
                 */
                public void setKey(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key key)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key target = null;
                      target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key)get_store().find_element_user(KEY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key)get_store().add_element_user(KEY$0);
                      }
                      target.set(key);
                    }
                }
                
                /**
                 * Appends and returns a new empty "Key" element
                 */
                public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key addNewKey()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key target = null;
                      target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key)get_store().add_element_user(KEY$0);
                      return target;
                    }
                }
                
                /**
                 * Gets the "TransactionType" element
                 */
                public java.lang.String getTransactionType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONTYPE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TransactionType" element
                 */
                public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType xgetTransactionType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType target = null;
                      target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType)get_store().find_element_user(TRANSACTIONTYPE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TransactionType" element
                 */
                public void setTransactionType(java.lang.String transactionType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONTYPE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSACTIONTYPE$2);
                      }
                      target.setStringValue(transactionType);
                    }
                }
                
                /**
                 * Sets (as xml) the "TransactionType" element
                 */
                public void xsetTransactionType(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType transactionType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType target = null;
                      target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType)get_store().find_element_user(TRANSACTIONTYPE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType)get_store().add_element_user(TRANSACTIONTYPE$2);
                      }
                      target.set(transactionType);
                    }
                }
                /**
                 * An XML Key(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class KeyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key
                {
                    private static final long serialVersionUID = 1L;
                    
                    public KeyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName BYACCOUNTNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "ByAccountNo");
                    private static final javax.xml.namespace.QName BYREGISTRYNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "ByRegistryNo");
                    
                    
                    /**
                     * Gets the "ByAccountNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo getByAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo)get_store().find_element_user(BYACCOUNTNO$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "ByAccountNo" element
                     */
                    public boolean isSetByAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(BYACCOUNTNO$0) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "ByAccountNo" element
                     */
                    public void setByAccountNo(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo byAccountNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo)get_store().find_element_user(BYACCOUNTNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo)get_store().add_element_user(BYACCOUNTNO$0);
                        }
                        target.set(byAccountNo);
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty "ByAccountNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo addNewByAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo)get_store().add_element_user(BYACCOUNTNO$0);
                        return target;
                      }
                    }
                    
                    /**
                     * Unsets the "ByAccountNo" element
                     */
                    public void unsetByAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(BYACCOUNTNO$0, 0);
                      }
                    }
                    
                    /**
                     * Gets the "ByRegistryNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo getByRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo)get_store().find_element_user(BYREGISTRYNO$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "ByRegistryNo" element
                     */
                    public boolean isSetByRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(BYREGISTRYNO$2) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "ByRegistryNo" element
                     */
                    public void setByRegistryNo(tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo byRegistryNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo)get_store().find_element_user(BYREGISTRYNO$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo)get_store().add_element_user(BYREGISTRYNO$2);
                        }
                        target.set(byRegistryNo);
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty "ByRegistryNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo addNewByRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo)get_store().add_element_user(BYREGISTRYNO$2);
                        return target;
                      }
                    }
                    
                    /**
                     * Unsets the "ByRegistryNo" element
                     */
                    public void unsetByRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(BYREGISTRYNO$2, 0);
                      }
                    }
                    /**
                     * An XML ByAccountNo(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
                     *
                     * This is a complex type.
                     */
                    public static class ByAccountNoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByAccountNo
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public ByAccountNoImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName MEMBERCODE$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "MemberCode");
                      private static final javax.xml.namespace.QName ACCOUNTNO$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "AccountNo");
                      
                      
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
                       * Gets the "AccountNo" element
                       */
                      public java.lang.String getAccountNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "AccountNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccountNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCOUNTNO$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "AccountNo" element
                       */
                      public void setAccountNo(java.lang.String accountNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTNO$2);
                          }
                          target.setStringValue(accountNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "AccountNo" element
                       */
                      public void xsetAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accountNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCOUNTNO$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(ACCOUNTNO$2);
                          }
                          target.set(accountNo);
                        }
                      }
                    }
                    /**
                     * An XML ByRegistryNo(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
                     *
                     * This is a complex type.
                     */
                    public static class ByRegistryNoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.Key.ByRegistryNo
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public ByRegistryNoImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/webservice/v0_001", "RegistryNo");
                      
                      
                      /**
                       * Gets the "RegistryNo" element
                       */
                      public java.lang.String getRegistryNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "RegistryNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "RegistryNo" element
                       */
                      public void setRegistryNo(java.lang.String registryNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRYNO$0);
                          }
                          target.setStringValue(registryNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "RegistryNo" element
                       */
                      public void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(REGISTRYNO$0);
                          }
                          target.set(registryNo);
                        }
                      }
                    }
                }
                /**
                 * An XML TransactionType(@http://ksp.mkk.com.tr/collateral/message/webservice/v0_001).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument$Collateral$Operations$GetPledgeeLienorInfo$TransactionType.
                 */
                public static class TransactionTypeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.collateral.message.webservice.v0001.CollateralDocument.Collateral.Operations.GetPledgeeLienorInfo.TransactionType
                {
                    private static final long serialVersionUID = 1L;
                    
                    public TransactionTypeImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType, false);
                    }
                    
                    protected TransactionTypeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                    {
                      super(sType, b);
                    }
                }
            }
        }
    }
}
