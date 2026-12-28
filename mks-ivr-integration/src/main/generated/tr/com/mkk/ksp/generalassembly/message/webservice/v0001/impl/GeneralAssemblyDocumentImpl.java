/*
 * An XML document type.
 * Localname: GeneralAssembly
 * Namespace: http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.generalassembly.message.webservice.v0001.impl;
/**
 * A document containing one GeneralAssembly(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public class GeneralAssemblyDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument
{
    private static final long serialVersionUID = 1L;
    
    public GeneralAssemblyDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GENERALASSEMBLY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "GeneralAssembly");
    
    
    /**
     * Gets the "GeneralAssembly" element
     */
    public tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly getGeneralAssembly()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly target = null;
            target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly)get_store().find_element_user(GENERALASSEMBLY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "GeneralAssembly" element
     */
    public void setGeneralAssembly(tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly generalAssembly)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly target = null;
            target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly)get_store().find_element_user(GENERALASSEMBLY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly)get_store().add_element_user(GENERALASSEMBLY$0);
            }
            target.set(generalAssembly);
        }
    }
    
    /**
     * Appends and returns a new empty "GeneralAssembly" element
     */
    public tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly addNewGeneralAssembly()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly target = null;
            target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly)get_store().add_element_user(GENERALASSEMBLY$0);
            return target;
        }
    }
    /**
     * An XML GeneralAssembly(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public static class GeneralAssemblyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly
    {
        private static final long serialVersionUID = 1L;
        
        public GeneralAssemblyImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OPERATIONS$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "Operations");
        
        
        /**
         * Gets the "Operations" element
         */
        public tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations getOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations target = null;
                target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations)get_store().find_element_user(OPERATIONS$0, 0);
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
        public void setOperations(tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations operations)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations target = null;
                target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations)get_store().add_element_user(OPERATIONS$0);
                }
                target.set(operations);
            }
        }
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        public tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations addNewOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations target = null;
                target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations)get_store().add_element_user(OPERATIONS$0);
                return target;
            }
        }
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public static class OperationsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations
        {
            private static final long serialVersionUID = 1L;
            
            public OperationsImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName PUTORCANCELBLOCKAGE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "PutOrCancelBlockage");
            private static final javax.xml.namespace.QName GETINFO$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "GetInfo");
            
            
            /**
             * Gets the "PutOrCancelBlockage" element
             */
            public tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage getPutOrCancelBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage)get_store().find_element_user(PUTORCANCELBLOCKAGE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "PutOrCancelBlockage" element
             */
            public boolean isSetPutOrCancelBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PUTORCANCELBLOCKAGE$0) != 0;
                }
            }
            
            /**
             * Sets the "PutOrCancelBlockage" element
             */
            public void setPutOrCancelBlockage(tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage putOrCancelBlockage)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage)get_store().find_element_user(PUTORCANCELBLOCKAGE$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage)get_store().add_element_user(PUTORCANCELBLOCKAGE$0);
                    }
                    target.set(putOrCancelBlockage);
                }
            }
            
            /**
             * Appends and returns a new empty "PutOrCancelBlockage" element
             */
            public tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage addNewPutOrCancelBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage)get_store().add_element_user(PUTORCANCELBLOCKAGE$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "PutOrCancelBlockage" element
             */
            public void unsetPutOrCancelBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PUTORCANCELBLOCKAGE$0, 0);
                }
            }
            
            /**
             * Gets the "GetInfo" element
             */
            public tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo getGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo)get_store().find_element_user(GETINFO$2, 0);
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
                    return get_store().count_elements(GETINFO$2) != 0;
                }
            }
            
            /**
             * Sets the "GetInfo" element
             */
            public void setGetInfo(tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo getInfo)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo)get_store().find_element_user(GETINFO$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo)get_store().add_element_user(GETINFO$2);
                    }
                    target.set(getInfo);
                }
            }
            
            /**
             * Appends and returns a new empty "GetInfo" element
             */
            public tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo addNewGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo)get_store().add_element_user(GETINFO$2);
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
                    get_store().remove_element(GETINFO$2, 0);
                }
            }
            /**
             * An XML PutOrCancelBlockage(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class PutOrCancelBlockageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.PutOrCancelBlockage
            {
                private static final long serialVersionUID = 1L;
                
                public PutOrCancelBlockageImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "RegistryNo");
                private static final javax.xml.namespace.QName PROCESSTYPE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "ProcessType");
                private static final javax.xml.namespace.QName MEMBERCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "MemberCode");
                private static final javax.xml.namespace.QName MEMBERACCOUNTNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "MemberAccountNo");
                private static final javax.xml.namespace.QName SUBACCOUNTCODE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "SubAccountCode");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "Amount");
                
                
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
                public tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetProcessType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(PROCESSTYPE$2, 0);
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
                public void xsetProcessType(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode processType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(PROCESSTYPE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().add_element_user(PROCESSTYPE$2);
                      }
                      target.set(processType);
                    }
                }
                
                /**
                 * Gets the "MemberCode" element
                 */
                public java.lang.String getMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERCODE$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBERCODE$4);
                      }
                      target.set(memberCode);
                    }
                }
                
                /**
                 * Gets the "MemberAccountNo" element
                 */
                public java.lang.String getMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MemberAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MemberAccountNo" element
                 */
                public void setMemberAccountNo(java.lang.String memberAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERACCOUNTNO$6);
                      }
                      target.setStringValue(memberAccountNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "MemberAccountNo" element
                 */
                public void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(MEMBERACCOUNTNO$6);
                      }
                      target.set(memberAccountNo);
                    }
                }
                
                /**
                 * Gets the "SubAccountCode" element
                 */
                public java.lang.String getSubAccountCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNTCODE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SubAccountCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccountCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCOUNTCODE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SubAccountCode" element
                 */
                public void setSubAccountCode(java.lang.String subAccountCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNTCODE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACCOUNTCODE$8);
                      }
                      target.setStringValue(subAccountCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SubAccountCode" element
                 */
                public void xsetSubAccountCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccountCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCOUNTCODE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SUBACCOUNTCODE$8);
                      }
                      target.set(subAccountCode);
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
             * An XML GetInfo(@http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo
            {
                private static final long serialVersionUID = 1L;
                
                public GetInfoImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ISIN$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/webservice/v0_001", "ISIN");
                
                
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
