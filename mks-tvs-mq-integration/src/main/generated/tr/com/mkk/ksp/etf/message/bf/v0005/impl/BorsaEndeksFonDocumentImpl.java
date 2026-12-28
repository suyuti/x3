/*
 * An XML document type.
 * Localname: BorsaEndeksFon
 * Namespace: http://ksp.mkk.com.tr/etf/message/BF/v0_005
 * Java type: tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.etf.message.bf.v0005.impl;
/**
 * A document containing one BorsaEndeksFon(@http://ksp.mkk.com.tr/etf/message/BF/v0_005) element.
 *
 * This is a complex type.
 */
public class BorsaEndeksFonDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument
{
    private static final long serialVersionUID = 1L;
    
    public BorsaEndeksFonDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BORSAENDEKSFON$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "BorsaEndeksFon");
    
    
    /**
     * Gets the "BorsaEndeksFon" element
     */
    public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon getBorsaEndeksFon()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon target = null;
            target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon)get_store().find_element_user(BORSAENDEKSFON$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "BorsaEndeksFon" element
     */
    public void setBorsaEndeksFon(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon borsaEndeksFon)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon target = null;
            target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon)get_store().find_element_user(BORSAENDEKSFON$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon)get_store().add_element_user(BORSAENDEKSFON$0);
            }
            target.set(borsaEndeksFon);
        }
    }
    
    /**
     * Appends and returns a new empty "BorsaEndeksFon" element
     */
    public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon addNewBorsaEndeksFon()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon target = null;
            target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon)get_store().add_element_user(BORSAENDEKSFON$0);
            return target;
        }
    }
    /**
     * An XML BorsaEndeksFon(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
     *
     * This is a complex type.
     */
    public static class BorsaEndeksFonImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon
    {
        private static final long serialVersionUID = 1L;
        
        public BorsaEndeksFonImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName ENDEXTRADEFUNDBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "EndexTradeFundBody");
        
        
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
         * Gets the "EndexTradeFundBody" element
         */
        public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody getEndexTradeFundBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody target = null;
                target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody)get_store().find_element_user(ENDEXTRADEFUNDBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "EndexTradeFundBody" element
         */
        public void setEndexTradeFundBody(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody endexTradeFundBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody target = null;
                target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody)get_store().find_element_user(ENDEXTRADEFUNDBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody)get_store().add_element_user(ENDEXTRADEFUNDBODY$2);
                }
                target.set(endexTradeFundBody);
            }
        }
        
        /**
         * Appends and returns a new empty "EndexTradeFundBody" element
         */
        public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody addNewEndexTradeFundBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody target = null;
                target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody)get_store().add_element_user(ENDEXTRADEFUNDBODY$2);
                return target;
            }
        }
        /**
         * An XML EndexTradeFundBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
         *
         * This is a complex type.
         */
        public static class EndexTradeFundBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody
        {
            private static final long serialVersionUID = 1L;
            
            public EndexTradeFundBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName BLOKAGEBODY$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "BlokageBody");
            private static final javax.xml.namespace.QName CREATIONREDEMPTIONBODY$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "CreationRedemptionBody");
            
            
            /**
             * Gets the "BlokageBody" element
             */
            public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody getBlokageBody()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody target = null;
                    target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody)get_store().find_element_user(BLOKAGEBODY$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "BlokageBody" element
             */
            public boolean isSetBlokageBody()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(BLOKAGEBODY$0) != 0;
                }
            }
            
            /**
             * Sets the "BlokageBody" element
             */
            public void setBlokageBody(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody blokageBody)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody target = null;
                    target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody)get_store().find_element_user(BLOKAGEBODY$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody)get_store().add_element_user(BLOKAGEBODY$0);
                    }
                    target.set(blokageBody);
                }
            }
            
            /**
             * Appends and returns a new empty "BlokageBody" element
             */
            public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody addNewBlokageBody()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody target = null;
                    target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody)get_store().add_element_user(BLOKAGEBODY$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "BlokageBody" element
             */
            public void unsetBlokageBody()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(BLOKAGEBODY$0, 0);
                }
            }
            
            /**
             * Gets the "CreationRedemptionBody" element
             */
            public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody getCreationRedemptionBody()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody target = null;
                    target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody)get_store().find_element_user(CREATIONREDEMPTIONBODY$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CreationRedemptionBody" element
             */
            public boolean isSetCreationRedemptionBody()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CREATIONREDEMPTIONBODY$2) != 0;
                }
            }
            
            /**
             * Sets the "CreationRedemptionBody" element
             */
            public void setCreationRedemptionBody(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody creationRedemptionBody)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody target = null;
                    target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody)get_store().find_element_user(CREATIONREDEMPTIONBODY$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody)get_store().add_element_user(CREATIONREDEMPTIONBODY$2);
                    }
                    target.set(creationRedemptionBody);
                }
            }
            
            /**
             * Appends and returns a new empty "CreationRedemptionBody" element
             */
            public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody addNewCreationRedemptionBody()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody target = null;
                    target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody)get_store().add_element_user(CREATIONREDEMPTIONBODY$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "CreationRedemptionBody" element
             */
            public void unsetCreationRedemptionBody()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CREATIONREDEMPTIONBODY$2, 0);
                }
            }
            /**
             * An XML BlokageBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
             *
             * This is a complex type.
             */
            public static class BlokageBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody
            {
                private static final long serialVersionUID = 1L;
                
                public BlokageBodyImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REFERENCE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "Reference");
                private static final javax.xml.namespace.QName MEMBERCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "MemberCode");
                private static final javax.xml.namespace.QName ACCOUNTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "AccountNo");
                private static final javax.xml.namespace.QName SUBACCNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "SubAccNo");
                private static final javax.xml.namespace.QName SECURITYBODY$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "SecurityBody");
                
                
                /**
                 * Gets the "Reference" element
                 */
                public java.math.BigDecimal getReference()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Reference" element
                 */
                public org.apache.xmlbeans.XmlDecimal xgetReference()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlDecimal target = null;
                      target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(REFERENCE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Reference" element
                 */
                public void setReference(java.math.BigDecimal reference)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFERENCE$0);
                      }
                      target.setBigDecimalValue(reference);
                    }
                }
                
                /**
                 * Sets (as xml) the "Reference" element
                 */
                public void xsetReference(org.apache.xmlbeans.XmlDecimal reference)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlDecimal target = null;
                      target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(REFERENCE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(REFERENCE$0);
                      }
                      target.set(reference);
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
                 * Gets the "AccountNo" element
                 */
                public java.lang.String getAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCOUNTNO$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTNO$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(ACCOUNTNO$4);
                      }
                      target.set(accountNo);
                    }
                }
                
                /**
                 * Gets the "SubAccNo" element
                 */
                public java.lang.String getSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SubAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SubAccNo" element
                 */
                public void setSubAccNo(java.lang.String subAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACCNO$6);
                      }
                      target.setStringValue(subAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "SubAccNo" element
                 */
                public void xsetSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SUBACCNO$6);
                      }
                      target.set(subAccNo);
                    }
                }
                
                /**
                 * Gets array of all "SecurityBody" elements
                 */
                public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody[] getSecurityBodyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(SECURITYBODY$8, targetList);
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody[] result = new tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "SecurityBody" element
                 */
                public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody getSecurityBodyArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody)get_store().find_element_user(SECURITYBODY$8, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "SecurityBody" element
                 */
                public int sizeOfSecurityBodyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SECURITYBODY$8);
                    }
                }
                
                /**
                 * Sets array of all "SecurityBody" element
                 */
                public void setSecurityBodyArray(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody[] securityBodyArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(securityBodyArray, SECURITYBODY$8);
                    }
                }
                
                /**
                 * Sets ith "SecurityBody" element
                 */
                public void setSecurityBodyArray(int i, tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody securityBody)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody)get_store().find_element_user(SECURITYBODY$8, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(securityBody);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "SecurityBody" element
                 */
                public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody insertNewSecurityBody(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody)get_store().insert_element_user(SECURITYBODY$8, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "SecurityBody" element
                 */
                public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody addNewSecurityBody()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody)get_store().add_element_user(SECURITYBODY$8);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "SecurityBody" element
                 */
                public void removeSecurityBody(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SECURITYBODY$8, i);
                    }
                }
                /**
                 * An XML SecurityBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class SecurityBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody
                {
                    private static final long serialVersionUID = 1L;
                    
                    public SecurityBodyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName MIC$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName AMOUNT$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "Amount");
                    
                    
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
                }
            }
            /**
             * An XML CreationRedemptionBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
             *
             * This is a complex type.
             */
            public static class CreationRedemptionBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody
            {
                private static final long serialVersionUID = 1L;
                
                public CreationRedemptionBodyImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REFERENCE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "Reference");
                private static final javax.xml.namespace.QName MEMBERCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "MemberCode");
                private static final javax.xml.namespace.QName MEMBERACCOUNTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "MemberAccountNo");
                private static final javax.xml.namespace.QName UNISSUEDFUNDSHARESACCOUNTNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "UnissuedFundSharesAccountNo");
                private static final javax.xml.namespace.QName FUNDCUSTODIANACCOUNTNO$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "FundCustodianAccountNo");
                private static final javax.xml.namespace.QName TRANSACTIONTYPE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "TransactionType");
                private static final javax.xml.namespace.QName ETFMIC$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "EtfMIC");
                private static final javax.xml.namespace.QName ETFISIN$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "EtfISIN");
                private static final javax.xml.namespace.QName ETFSECADDDEF$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "EtfSecAddDef");
                private static final javax.xml.namespace.QName ETFAMOUNT$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "EtfAmount");
                private static final javax.xml.namespace.QName SECURITYBODY$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "SecurityBody");
                
                
                /**
                 * Gets the "Reference" element
                 */
                public java.math.BigDecimal getReference()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Reference" element
                 */
                public org.apache.xmlbeans.XmlDecimal xgetReference()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlDecimal target = null;
                      target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(REFERENCE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Reference" element
                 */
                public void setReference(java.math.BigDecimal reference)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFERENCE$0);
                      }
                      target.setBigDecimalValue(reference);
                    }
                }
                
                /**
                 * Sets (as xml) the "Reference" element
                 */
                public void xsetReference(org.apache.xmlbeans.XmlDecimal reference)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlDecimal target = null;
                      target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(REFERENCE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(REFERENCE$0);
                      }
                      target.set(reference);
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
                 * Gets the "UnissuedFundSharesAccountNo" element
                 */
                public java.lang.String getUnissuedFundSharesAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNISSUEDFUNDSHARESACCOUNTNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "UnissuedFundSharesAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetUnissuedFundSharesAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(UNISSUEDFUNDSHARESACCOUNTNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "UnissuedFundSharesAccountNo" element
                 */
                public void setUnissuedFundSharesAccountNo(java.lang.String unissuedFundSharesAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UNISSUEDFUNDSHARESACCOUNTNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UNISSUEDFUNDSHARESACCOUNTNO$6);
                      }
                      target.setStringValue(unissuedFundSharesAccountNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "UnissuedFundSharesAccountNo" element
                 */
                public void xsetUnissuedFundSharesAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber unissuedFundSharesAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(UNISSUEDFUNDSHARESACCOUNTNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(UNISSUEDFUNDSHARESACCOUNTNO$6);
                      }
                      target.set(unissuedFundSharesAccountNo);
                    }
                }
                
                /**
                 * Gets the "FundCustodianAccountNo" element
                 */
                public java.lang.String getFundCustodianAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCUSTODIANACCOUNTNO$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "FundCustodianAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetFundCustodianAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(FUNDCUSTODIANACCOUNTNO$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "FundCustodianAccountNo" element
                 */
                public void setFundCustodianAccountNo(java.lang.String fundCustodianAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCUSTODIANACCOUNTNO$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDCUSTODIANACCOUNTNO$8);
                      }
                      target.setStringValue(fundCustodianAccountNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "FundCustodianAccountNo" element
                 */
                public void xsetFundCustodianAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber fundCustodianAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(FUNDCUSTODIANACCOUNTNO$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(FUNDCUSTODIANACCOUNTNO$8);
                      }
                      target.set(fundCustodianAccountNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONTYPE$10, 0);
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
                public tr.com.mkk.ksp.etf.message.bf.v0005.CreationRedemption xgetTransactionType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.CreationRedemption target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.CreationRedemption)get_store().find_element_user(TRANSACTIONTYPE$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONTYPE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSACTIONTYPE$10);
                      }
                      target.setStringValue(transactionType);
                    }
                }
                
                /**
                 * Sets (as xml) the "TransactionType" element
                 */
                public void xsetTransactionType(tr.com.mkk.ksp.etf.message.bf.v0005.CreationRedemption transactionType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.CreationRedemption target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.CreationRedemption)get_store().find_element_user(TRANSACTIONTYPE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.etf.message.bf.v0005.CreationRedemption)get_store().add_element_user(TRANSACTIONTYPE$10);
                      }
                      target.set(transactionType);
                    }
                }
                
                /**
                 * Gets the "EtfMIC" element
                 */
                public java.lang.String getEtfMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ETFMIC$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "EtfMIC" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MICCode xgetEtfMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(ETFMIC$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "EtfMIC" element
                 */
                public void setEtfMIC(java.lang.String etfMIC)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ETFMIC$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ETFMIC$12);
                      }
                      target.setStringValue(etfMIC);
                    }
                }
                
                /**
                 * Sets (as xml) the "EtfMIC" element
                 */
                public void xsetEtfMIC(tr.com.mkk.ksp.common.message.v0005.MICCode etfMIC)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(ETFMIC$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(ETFMIC$12);
                      }
                      target.set(etfMIC);
                    }
                }
                
                /**
                 * Gets the "EtfISIN" element
                 */
                public java.lang.String getEtfISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ETFISIN$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "EtfISIN" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ISIN xgetEtfISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ETFISIN$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "EtfISIN" element
                 */
                public void setEtfISIN(java.lang.String etfISIN)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ETFISIN$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ETFISIN$14);
                      }
                      target.setStringValue(etfISIN);
                    }
                }
                
                /**
                 * Sets (as xml) the "EtfISIN" element
                 */
                public void xsetEtfISIN(tr.com.mkk.ksp.common.message.v0005.ISIN etfISIN)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ETFISIN$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ETFISIN$14);
                      }
                      target.set(etfISIN);
                    }
                }
                
                /**
                 * Gets the "EtfSecAddDef" element
                 */
                public java.lang.String getEtfSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ETFSECADDDEF$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "EtfSecAddDef" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetEtfSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(ETFSECADDDEF$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "EtfSecAddDef" element
                 */
                public void setEtfSecAddDef(java.lang.String etfSecAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ETFSECADDDEF$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ETFSECADDDEF$16);
                      }
                      target.setStringValue(etfSecAddDef);
                    }
                }
                
                /**
                 * Sets (as xml) the "EtfSecAddDef" element
                 */
                public void xsetEtfSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode etfSecAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(ETFSECADDDEF$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(ETFSECADDDEF$16);
                      }
                      target.set(etfSecAddDef);
                    }
                }
                
                /**
                 * Gets the "EtfAmount" element
                 */
                public java.math.BigDecimal getEtfAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ETFAMOUNT$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "EtfAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetEtfAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(ETFAMOUNT$18, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "EtfAmount" element
                 */
                public void setEtfAmount(java.math.BigDecimal etfAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ETFAMOUNT$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ETFAMOUNT$18);
                      }
                      target.setBigDecimalValue(etfAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "EtfAmount" element
                 */
                public void xsetEtfAmount(tr.com.mkk.ksp.common.message.v0005.AmountType etfAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(ETFAMOUNT$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(ETFAMOUNT$18);
                      }
                      target.set(etfAmount);
                    }
                }
                
                /**
                 * Gets array of all "SecurityBody" elements
                 */
                public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody[] getSecurityBodyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(SECURITYBODY$20, targetList);
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody[] result = new tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "SecurityBody" element
                 */
                public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody getSecurityBodyArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody)get_store().find_element_user(SECURITYBODY$20, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "SecurityBody" element
                 */
                public int sizeOfSecurityBodyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(SECURITYBODY$20);
                    }
                }
                
                /**
                 * Sets array of all "SecurityBody" element
                 */
                public void setSecurityBodyArray(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody[] securityBodyArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(securityBodyArray, SECURITYBODY$20);
                    }
                }
                
                /**
                 * Sets ith "SecurityBody" element
                 */
                public void setSecurityBodyArray(int i, tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody securityBody)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody)get_store().find_element_user(SECURITYBODY$20, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(securityBody);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "SecurityBody" element
                 */
                public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody insertNewSecurityBody(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody)get_store().insert_element_user(SECURITYBODY$20, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "SecurityBody" element
                 */
                public tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody addNewSecurityBody()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody target = null;
                      target = (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody)get_store().add_element_user(SECURITYBODY$20);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "SecurityBody" element
                 */
                public void removeSecurityBody(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(SECURITYBODY$20, i);
                    }
                }
                /**
                 * An XML SecurityBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class SecurityBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody
                {
                    private static final long serialVersionUID = 1L;
                    
                    public SecurityBodyImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName MIC$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName AMOUNT$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/etf/message/BF/v0_005", "Amount");
                    
                    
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
                }
            }
        }
    }
}
