/*
 * An XML document type.
 * Localname: Instruction
 * Namespace: http://ksp.mkk.com.tr/instruction/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.instruction.message.webservice.v0001.impl;
/**
 * A document containing one Instruction(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public class InstructionDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument
{
    private static final long serialVersionUID = 1L;
    
    public InstructionDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INSTRUCTION$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "Instruction");
    
    
    /**
     * Gets the "Instruction" element
     */
    public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction getInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction target = null;
            target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction)get_store().find_element_user(INSTRUCTION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Instruction" element
     */
    public void setInstruction(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction instruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction target = null;
            target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction)get_store().find_element_user(INSTRUCTION$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction)get_store().add_element_user(INSTRUCTION$0);
            }
            target.set(instruction);
        }
    }
    
    /**
     * Appends and returns a new empty "Instruction" element
     */
    public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction addNewInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction target = null;
            target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction)get_store().add_element_user(INSTRUCTION$0);
            return target;
        }
    }
    /**
     * An XML Instruction(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public static class InstructionImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction
    {
        private static final long serialVersionUID = 1L;
        
        public InstructionImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OPERATIONS$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "Operations");
        
        
        /**
         * Gets the "Operations" element
         */
        public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations getOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations target = null;
                target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations)get_store().find_element_user(OPERATIONS$0, 0);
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
        public void setOperations(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations operations)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations target = null;
                target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations)get_store().add_element_user(OPERATIONS$0);
                }
                target.set(operations);
            }
        }
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations addNewOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations target = null;
                target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations)get_store().add_element_user(OPERATIONS$0);
                return target;
            }
        }
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public static class OperationsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations
        {
            private static final long serialVersionUID = 1L;
            
            public OperationsImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName GETINVBALANCES$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "GetInvBalances");
            private static final javax.xml.namespace.QName GETIVRINVBALANCES$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "GetIVRInvBalances");
            private static final javax.xml.namespace.QName GETINVEXTRE$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "GetInvExtre");
            
            
            /**
             * Gets the "GetInvBalances" element
             */
            public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances getGetInvBalances()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances target = null;
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances)get_store().find_element_user(GETINVBALANCES$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetInvBalances" element
             */
            public boolean isSetGetInvBalances()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETINVBALANCES$0) != 0;
                }
            }
            
            /**
             * Sets the "GetInvBalances" element
             */
            public void setGetInvBalances(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances getInvBalances)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances target = null;
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances)get_store().find_element_user(GETINVBALANCES$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances)get_store().add_element_user(GETINVBALANCES$0);
                    }
                    target.set(getInvBalances);
                }
            }
            
            /**
             * Appends and returns a new empty "GetInvBalances" element
             */
            public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances addNewGetInvBalances()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances target = null;
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances)get_store().add_element_user(GETINVBALANCES$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetInvBalances" element
             */
            public void unsetGetInvBalances()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETINVBALANCES$0, 0);
                }
            }
            
            /**
             * Gets the "GetIVRInvBalances" element
             */
            public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances getGetIVRInvBalances()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances target = null;
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances)get_store().find_element_user(GETIVRINVBALANCES$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetIVRInvBalances" element
             */
            public boolean isSetGetIVRInvBalances()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETIVRINVBALANCES$2) != 0;
                }
            }
            
            /**
             * Sets the "GetIVRInvBalances" element
             */
            public void setGetIVRInvBalances(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances getIVRInvBalances)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances target = null;
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances)get_store().find_element_user(GETIVRINVBALANCES$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances)get_store().add_element_user(GETIVRINVBALANCES$2);
                    }
                    target.set(getIVRInvBalances);
                }
            }
            
            /**
             * Appends and returns a new empty "GetIVRInvBalances" element
             */
            public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances addNewGetIVRInvBalances()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances target = null;
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances)get_store().add_element_user(GETIVRINVBALANCES$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetIVRInvBalances" element
             */
            public void unsetGetIVRInvBalances()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETIVRINVBALANCES$2, 0);
                }
            }
            
            /**
             * Gets the "GetInvExtre" element
             */
            public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre getGetInvExtre()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre target = null;
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre)get_store().find_element_user(GETINVEXTRE$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetInvExtre" element
             */
            public boolean isSetGetInvExtre()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETINVEXTRE$4) != 0;
                }
            }
            
            /**
             * Sets the "GetInvExtre" element
             */
            public void setGetInvExtre(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre getInvExtre)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre target = null;
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre)get_store().find_element_user(GETINVEXTRE$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre)get_store().add_element_user(GETINVEXTRE$4);
                    }
                    target.set(getInvExtre);
                }
            }
            
            /**
             * Appends and returns a new empty "GetInvExtre" element
             */
            public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre addNewGetInvExtre()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre target = null;
                    target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre)get_store().add_element_user(GETINVEXTRE$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetInvExtre" element
             */
            public void unsetGetInvExtre()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETINVEXTRE$4, 0);
                }
            }
            /**
             * An XML GetInvBalances(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetInvBalancesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances
            {
                private static final long serialVersionUID = 1L;
                
                public GetInvBalancesImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName KEY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "Key");
                private static final javax.xml.namespace.QName MEMBERCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "MemberCode");
                private static final javax.xml.namespace.QName MEMBERACCOUNTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "MemberAccountNo");
                private static final javax.xml.namespace.QName SUBACCOUNT$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "SubAccount");
                private static final javax.xml.namespace.QName SECURITYTYPE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "SecurityType");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "ISIN");
                
                
                /**
                 * Gets the "Key" element
                 */
                public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key getKey()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key target = null;
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key)get_store().find_element_user(KEY$0, 0);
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
                public void setKey(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key key)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key target = null;
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key)get_store().find_element_user(KEY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key)get_store().add_element_user(KEY$0);
                      }
                      target.set(key);
                    }
                }
                
                /**
                 * Appends and returns a new empty "Key" element
                 */
                public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key addNewKey()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key target = null;
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key)get_store().add_element_user(KEY$0);
                      return target;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$2, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MemberCode" element
                 */
                public boolean isSetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MEMBERCODE$2) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERCODE$2);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBERCODE$2);
                      }
                      target.set(memberCode);
                    }
                }
                
                /**
                 * Unsets the "MemberCode" element
                 */
                public void unsetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MEMBERCODE$2, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MemberAccountNo" element
                 */
                public boolean isSetMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MEMBERACCOUNTNO$4) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERACCOUNTNO$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(MEMBERACCOUNTNO$4);
                      }
                      target.set(memberAccountNo);
                    }
                }
                
                /**
                 * Unsets the "MemberAccountNo" element
                 */
                public void unsetMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MEMBERACCOUNTNO$4, 0);
                    }
                }
                
                /**
                 * Gets the "SubAccount" element
                 */
                public java.lang.String getSubAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNT$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SubAccount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCOUNT$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "SubAccount" element
                 */
                public boolean isSetSubAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SUBACCOUNT$6) != 0;
                    }
                }
                
                /**
                 * Sets the "SubAccount" element
                 */
                public void setSubAccount(java.lang.String subAccount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNT$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACCOUNT$6);
                      }
                      target.setStringValue(subAccount);
                    }
                }
                
                /**
                 * Sets (as xml) the "SubAccount" element
                 */
                public void xsetSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCOUNT$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SUBACCOUNT$6);
                      }
                      target.set(subAccount);
                    }
                }
                
                /**
                 * Unsets the "SubAccount" element
                 */
                public void unsetSubAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SUBACCOUNT$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$8, 0);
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
                      return get_store().count_elements(SECURITYTYPE$8) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECURITYTYPE$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().add_element_user(SECURITYTYPE$8);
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
                      get_store().remove_element(SECURITYTYPE$8, 0);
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
                 * True if has "ISIN" element
                 */
                public boolean isSetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(ISIN$10) != 0;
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
                 * Unsets the "ISIN" element
                 */
                public void unsetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(ISIN$10, 0);
                    }
                }
                /**
                 * An XML Key(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class KeyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key
                {
                    private static final long serialVersionUID = 1L;
                    
                    public KeyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MEMBERACCOUNTNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "MemberAccountNo");
                    private static final javax.xml.namespace.QName REGISTRYNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "RegistryNo");
                    
                    
                    /**
                     * Gets the "MemberAccountNo" element
                     */
                    public java.lang.String getMemberAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "MemberAccountNo" element
                     */
                    public boolean isSetMemberAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(MEMBERACCOUNTNO$0) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERACCOUNTNO$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(MEMBERACCOUNTNO$0);
                        }
                        target.set(memberAccountNo);
                      }
                    }
                    
                    /**
                     * Unsets the "MemberAccountNo" element
                     */
                    public void unsetMemberAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(MEMBERACCOUNTNO$0, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RegistryNo" element
                     */
                    public java.lang.String getRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RegistryNo" element
                     */
                    public boolean isSetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(REGISTRYNO$2) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRYNO$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(REGISTRYNO$2);
                        }
                        target.set(registryNo);
                      }
                    }
                    
                    /**
                     * Unsets the "RegistryNo" element
                     */
                    public void unsetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(REGISTRYNO$2, 0);
                      }
                    }
                }
            }
            /**
             * An XML GetIVRInvBalances(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetIVRInvBalancesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances
            {
                private static final long serialVersionUID = 1L;
                
                public GetIVRInvBalancesImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName KEY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "Key");
                private static final javax.xml.namespace.QName MEMBERCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "MemberCode");
                private static final javax.xml.namespace.QName MEMBERACCOUNTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "MemberAccountNo");
                private static final javax.xml.namespace.QName SUBACCOUNT$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "SubAccount");
                private static final javax.xml.namespace.QName SECURITYTYPE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "SecurityType");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "ISIN");
                
                
                /**
                 * Gets the "Key" element
                 */
                public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key getKey()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key target = null;
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key)get_store().find_element_user(KEY$0, 0);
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
                public void setKey(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key key)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key target = null;
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key)get_store().find_element_user(KEY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key)get_store().add_element_user(KEY$0);
                      }
                      target.set(key);
                    }
                }
                
                /**
                 * Appends and returns a new empty "Key" element
                 */
                public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key addNewKey()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key target = null;
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key)get_store().add_element_user(KEY$0);
                      return target;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$2, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MemberCode" element
                 */
                public boolean isSetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MEMBERCODE$2) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERCODE$2);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBERCODE$2);
                      }
                      target.set(memberCode);
                    }
                }
                
                /**
                 * Unsets the "MemberCode" element
                 */
                public void unsetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MEMBERCODE$2, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MemberAccountNo" element
                 */
                public boolean isSetMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MEMBERACCOUNTNO$4) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERACCOUNTNO$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(MEMBERACCOUNTNO$4);
                      }
                      target.set(memberAccountNo);
                    }
                }
                
                /**
                 * Unsets the "MemberAccountNo" element
                 */
                public void unsetMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MEMBERACCOUNTNO$4, 0);
                    }
                }
                
                /**
                 * Gets the "SubAccount" element
                 */
                public java.lang.String getSubAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNT$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SubAccount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCOUNT$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "SubAccount" element
                 */
                public boolean isSetSubAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SUBACCOUNT$6) != 0;
                    }
                }
                
                /**
                 * Sets the "SubAccount" element
                 */
                public void setSubAccount(java.lang.String subAccount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNT$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACCOUNT$6);
                      }
                      target.setStringValue(subAccount);
                    }
                }
                
                /**
                 * Sets (as xml) the "SubAccount" element
                 */
                public void xsetSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCOUNT$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SUBACCOUNT$6);
                      }
                      target.set(subAccount);
                    }
                }
                
                /**
                 * Unsets the "SubAccount" element
                 */
                public void unsetSubAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SUBACCOUNT$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$8, 0);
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
                      return get_store().count_elements(SECURITYTYPE$8) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECURITYTYPE$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().add_element_user(SECURITYTYPE$8);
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
                      get_store().remove_element(SECURITYTYPE$8, 0);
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
                 * True if has "ISIN" element
                 */
                public boolean isSetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(ISIN$10) != 0;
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
                 * Unsets the "ISIN" element
                 */
                public void unsetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(ISIN$10, 0);
                    }
                }
                /**
                 * An XML Key(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class KeyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key
                {
                    private static final long serialVersionUID = 1L;
                    
                    public KeyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MEMBERACCOUNTNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "MemberAccountNo");
                    private static final javax.xml.namespace.QName REGISTRYNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "RegistryNo");
                    
                    
                    /**
                     * Gets the "MemberAccountNo" element
                     */
                    public java.lang.String getMemberAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "MemberAccountNo" element
                     */
                    public boolean isSetMemberAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(MEMBERACCOUNTNO$0) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERACCOUNTNO$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(MEMBERACCOUNTNO$0);
                        }
                        target.set(memberAccountNo);
                      }
                    }
                    
                    /**
                     * Unsets the "MemberAccountNo" element
                     */
                    public void unsetMemberAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(MEMBERACCOUNTNO$0, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RegistryNo" element
                     */
                    public java.lang.String getRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RegistryNo" element
                     */
                    public boolean isSetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(REGISTRYNO$2) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRYNO$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(REGISTRYNO$2);
                        }
                        target.set(registryNo);
                      }
                    }
                    
                    /**
                     * Unsets the "RegistryNo" element
                     */
                    public void unsetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(REGISTRYNO$2, 0);
                      }
                    }
                }
            }
            /**
             * An XML GetInvExtre(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetInvExtreImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre
            {
                private static final long serialVersionUID = 1L;
                
                public GetInvExtreImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName KEY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "Key");
                private static final javax.xml.namespace.QName BEGINNINGDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "BeginningDate");
                private static final javax.xml.namespace.QName ENDDATE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "EndDate");
                private static final javax.xml.namespace.QName MEMBERCODE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "MemberCode");
                private static final javax.xml.namespace.QName MEMBERACCOUNTNO$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "MemberAccountNo");
                private static final javax.xml.namespace.QName SECURITYTYPE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "SecurityType");
                private static final javax.xml.namespace.QName ISIN$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "ISIN");
                private static final javax.xml.namespace.QName TRANSACTIONTYPECODE$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "TransactionTypeCode");
                private static final javax.xml.namespace.QName LASTNRECORDS$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "LastNRecords");
                
                
                /**
                 * Gets the "Key" element
                 */
                public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key getKey()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key target = null;
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key)get_store().find_element_user(KEY$0, 0);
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
                public void setKey(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key key)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key target = null;
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key)get_store().find_element_user(KEY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key)get_store().add_element_user(KEY$0);
                      }
                      target.set(key);
                    }
                }
                
                /**
                 * Appends and returns a new empty "Key" element
                 */
                public tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key addNewKey()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key target = null;
                      target = (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key)get_store().add_element_user(KEY$0);
                      return target;
                    }
                }
                
                /**
                 * Gets the "BeginningDate" element
                 */
                public java.lang.String getBeginningDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BEGINNINGDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BeginningDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetBeginningDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BEGINNINGDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BeginningDate" element
                 */
                public void setBeginningDate(java.lang.String beginningDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BEGINNINGDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BEGINNINGDATE$2);
                      }
                      target.setStringValue(beginningDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "BeginningDate" element
                 */
                public void xsetBeginningDate(tr.com.mkk.ksp.common.message.v0005.DateType beginningDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BEGINNINGDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(BEGINNINGDATE$2);
                      }
                      target.set(beginningDate);
                    }
                }
                
                /**
                 * Gets the "EndDate" element
                 */
                public java.lang.String getEndDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDATE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "EndDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetEndDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(ENDDATE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "EndDate" element
                 */
                public void setEndDate(java.lang.String endDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDATE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENDDATE$4);
                      }
                      target.setStringValue(endDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "EndDate" element
                 */
                public void xsetEndDate(tr.com.mkk.ksp.common.message.v0005.DateType endDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(ENDDATE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(ENDDATE$4);
                      }
                      target.set(endDate);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MemberCode" element
                 */
                public boolean isSetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MEMBERCODE$6) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERCODE$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBERCODE$6);
                      }
                      target.set(memberCode);
                    }
                }
                
                /**
                 * Unsets the "MemberCode" element
                 */
                public void unsetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MEMBERCODE$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$8, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MemberAccountNo" element
                 */
                public boolean isSetMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MEMBERACCOUNTNO$8) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERACCOUNTNO$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(MEMBERACCOUNTNO$8);
                      }
                      target.set(memberAccountNo);
                    }
                }
                
                /**
                 * Unsets the "MemberAccountNo" element
                 */
                public void unsetMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MEMBERACCOUNTNO$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$10, 0);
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
                      return get_store().count_elements(SECURITYTYPE$10) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECURITYTYPE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECURITYTYPE$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().find_element_user(SECURITYTYPE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityType)get_store().add_element_user(SECURITYTYPE$10);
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
                      get_store().remove_element(SECURITYTYPE$10, 0);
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
                 * Gets the "TransactionTypeCode" element
                 */
                public java.lang.String getTransactionTypeCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONTYPECODE$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TransactionTypeCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TransactionTypeCode xgetTransactionTypeCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TransactionTypeCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TransactionTypeCode)get_store().find_element_user(TRANSACTIONTYPECODE$14, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "TransactionTypeCode" element
                 */
                public boolean isSetTransactionTypeCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(TRANSACTIONTYPECODE$14) != 0;
                    }
                }
                
                /**
                 * Sets the "TransactionTypeCode" element
                 */
                public void setTransactionTypeCode(java.lang.String transactionTypeCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONTYPECODE$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSACTIONTYPECODE$14);
                      }
                      target.setStringValue(transactionTypeCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "TransactionTypeCode" element
                 */
                public void xsetTransactionTypeCode(tr.com.mkk.ksp.common.message.v0005.TransactionTypeCode transactionTypeCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TransactionTypeCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TransactionTypeCode)get_store().find_element_user(TRANSACTIONTYPECODE$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TransactionTypeCode)get_store().add_element_user(TRANSACTIONTYPECODE$14);
                      }
                      target.set(transactionTypeCode);
                    }
                }
                
                /**
                 * Unsets the "TransactionTypeCode" element
                 */
                public void unsetTransactionTypeCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(TRANSACTIONTYPECODE$14, 0);
                    }
                }
                
                /**
                 * Gets the "LastNRecords" element
                 */
                public long getLastNRecords()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNRECORDS$16, 0);
                      if (target == null)
                      {
                        return 0L;
                      }
                      return target.getLongValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LastNRecords" element
                 */
                public org.apache.xmlbeans.XmlLong xgetLastNRecords()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlLong target = null;
                      target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(LASTNRECORDS$16, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "LastNRecords" element
                 */
                public boolean isSetLastNRecords()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(LASTNRECORDS$16) != 0;
                    }
                }
                
                /**
                 * Sets the "LastNRecords" element
                 */
                public void setLastNRecords(long lastNRecords)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNRECORDS$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTNRECORDS$16);
                      }
                      target.setLongValue(lastNRecords);
                    }
                }
                
                /**
                 * Sets (as xml) the "LastNRecords" element
                 */
                public void xsetLastNRecords(org.apache.xmlbeans.XmlLong lastNRecords)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlLong target = null;
                      target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(LASTNRECORDS$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(LASTNRECORDS$16);
                      }
                      target.set(lastNRecords);
                    }
                }
                
                /**
                 * Unsets the "LastNRecords" element
                 */
                public void unsetLastNRecords()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(LASTNRECORDS$16, 0);
                    }
                }
                /**
                 * An XML Key(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class KeyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key
                {
                    private static final long serialVersionUID = 1L;
                    
                    public KeyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MEMBERACCOUNTNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "MemberAccountNo");
                    private static final javax.xml.namespace.QName REGISTRYNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/webservice/v0_001", "RegistryNo");
                    
                    
                    /**
                     * Gets the "MemberAccountNo" element
                     */
                    public java.lang.String getMemberAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "MemberAccountNo" element
                     */
                    public boolean isSetMemberAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(MEMBERACCOUNTNO$0) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERACCOUNTNO$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(MEMBERACCOUNTNO$0);
                        }
                        target.set(memberAccountNo);
                      }
                    }
                    
                    /**
                     * Unsets the "MemberAccountNo" element
                     */
                    public void unsetMemberAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(MEMBERACCOUNTNO$0, 0);
                      }
                    }
                    
                    /**
                     * Gets the "RegistryNo" element
                     */
                    public java.lang.String getRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "RegistryNo" element
                     */
                    public boolean isSetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(REGISTRYNO$2) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRYNO$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(REGISTRYNO$2);
                        }
                        target.set(registryNo);
                      }
                    }
                    
                    /**
                     * Unsets the "RegistryNo" element
                     */
                    public void unsetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(REGISTRYNO$2, 0);
                      }
                    }
                }
            }
        }
    }
}
