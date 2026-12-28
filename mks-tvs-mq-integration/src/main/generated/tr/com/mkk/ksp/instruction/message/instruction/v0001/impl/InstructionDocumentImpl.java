/*
 * An XML document type.
 * Localname: Instruction
 * Namespace: http://ksp.mkk.com.tr/instruction/message/instruction/v0_001
 * Java type: tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.instruction.message.instruction.v0001.impl;
/**
 * A document containing one Instruction(@http://ksp.mkk.com.tr/instruction/message/instruction/v0_001) element.
 *
 * This is a complex type.
 */
public class InstructionDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument
{
    private static final long serialVersionUID = 1L;
    
    public InstructionDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INSTRUCTION$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "Instruction");
    
    
    /**
     * Gets the "Instruction" element
     */
    public tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction getInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction target = null;
            target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction)get_store().find_element_user(INSTRUCTION$0, 0);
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
    public void setInstruction(tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction instruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction target = null;
            target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction)get_store().find_element_user(INSTRUCTION$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction)get_store().add_element_user(INSTRUCTION$0);
            }
            target.set(instruction);
        }
    }
    
    /**
     * Appends and returns a new empty "Instruction" element
     */
    public tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction addNewInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction target = null;
            target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction)get_store().add_element_user(INSTRUCTION$0);
            return target;
        }
    }
    /**
     * An XML Instruction(@http://ksp.mkk.com.tr/instruction/message/instruction/v0_001).
     *
     * This is a complex type.
     */
    public static class InstructionImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction
    {
        private static final long serialVersionUID = 1L;
        
        public InstructionImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "RootMsg");
        private static final javax.xml.namespace.QName INSTRUCTIONBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "InstructionBody");
        
        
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
         * Gets the "InstructionBody" element
         */
        public tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody getInstructionBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody target = null;
                target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody)get_store().find_element_user(INSTRUCTIONBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "InstructionBody" element
         */
        public void setInstructionBody(tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody instructionBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody target = null;
                target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody)get_store().find_element_user(INSTRUCTIONBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody)get_store().add_element_user(INSTRUCTIONBODY$2);
                }
                target.set(instructionBody);
            }
        }
        
        /**
         * Appends and returns a new empty "InstructionBody" element
         */
        public tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody addNewInstructionBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody target = null;
                target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody)get_store().add_element_user(INSTRUCTIONBODY$2);
                return target;
            }
        }
        /**
         * An XML InstructionBody(@http://ksp.mkk.com.tr/instruction/message/instruction/v0_001).
         *
         * This is a complex type.
         */
        public static class InstructionBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody
        {
            private static final long serialVersionUID = 1L;
            
            public InstructionBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName BALANCEREQUEST$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "BalanceRequest");
            
            
            /**
             * Gets the "BalanceRequest" element
             */
            public tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest getBalanceRequest()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest target = null;
                    target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest)get_store().find_element_user(BALANCEREQUEST$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * Sets the "BalanceRequest" element
             */
            public void setBalanceRequest(tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest balanceRequest)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest target = null;
                    target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest)get_store().find_element_user(BALANCEREQUEST$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest)get_store().add_element_user(BALANCEREQUEST$0);
                    }
                    target.set(balanceRequest);
                }
            }
            
            /**
             * Appends and returns a new empty "BalanceRequest" element
             */
            public tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest addNewBalanceRequest()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest target = null;
                    target = (tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest)get_store().add_element_user(BALANCEREQUEST$0);
                    return target;
                }
            }
            /**
             * An XML BalanceRequest(@http://ksp.mkk.com.tr/instruction/message/instruction/v0_001).
             *
             * This is a complex type.
             */
            public static class BalanceRequestImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest
            {
                private static final long serialVersionUID = 1L;
                
                public BalanceRequestImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName BALANCEDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "BalanceDate");
                private static final javax.xml.namespace.QName MEMBERCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "MemberCode");
                private static final javax.xml.namespace.QName INVESTORACCOUNTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "InvestorAccountNo");
                private static final javax.xml.namespace.QName SUBACCOUNT$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "SubAccount");
                private static final javax.xml.namespace.QName MIC$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "MIC");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/instruction/message/instruction/v0_001", "SecAddDef");
                
                
                /**
                 * Gets the "BalanceDate" element
                 */
                public java.lang.String getBalanceDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCEDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BalanceDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetBalanceDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BALANCEDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BalanceDate" element
                 */
                public void setBalanceDate(java.lang.String balanceDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCEDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BALANCEDATE$0);
                      }
                      target.setStringValue(balanceDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "BalanceDate" element
                 */
                public void xsetBalanceDate(tr.com.mkk.ksp.common.message.v0005.DateType balanceDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BALANCEDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(BALANCEDATE$0);
                      }
                      target.set(balanceDate);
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
                 * Gets the "InvestorAccountNo" element
                 */
                public java.lang.String getInvestorAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTORACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvestorAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvestorAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVESTORACCOUNTNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InvestorAccountNo" element
                 */
                public void setInvestorAccountNo(java.lang.String investorAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTORACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVESTORACCOUNTNO$4);
                      }
                      target.setStringValue(investorAccountNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvestorAccountNo" element
                 */
                public void xsetInvestorAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber investorAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVESTORACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVESTORACCOUNTNO$4);
                      }
                      target.set(investorAccountNo);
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
                 * True if has "MIC" element
                 */
                public boolean isSetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MIC$8) != 0;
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
                 * Unsets the "MIC" element
                 */
                public void unsetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MIC$8, 0);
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
                 * True if has "SecAddDef" element
                 */
                public boolean isSetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SECADDDEF$12) != 0;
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
                 * Unsets the "SecAddDef" element
                 */
                public void unsetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SECADDDEF$12, 0);
                    }
                }
            }
        }
    }
}
