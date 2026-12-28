/*
 * An XML document type.
 * Localname: CashTransaction
 * Namespace: http://ksp.mkk.com.tr/cash/message/cash/v0_005
 * Java type: tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.cash.message.cash.v0005.impl;
/**
 * A document containing one CashTransaction(@http://ksp.mkk.com.tr/cash/message/cash/v0_005) element.
 *
 * This is a complex type.
 */
public class CashTransactionDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument
{
    private static final long serialVersionUID = 1L;
    
    public CashTransactionDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CASHTRANSACTION$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "CashTransaction");
    
    
    /**
     * Gets the "CashTransaction" element
     */
    public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction getCashTransaction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction target = null;
            target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction)get_store().find_element_user(CASHTRANSACTION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CashTransaction" element
     */
    public void setCashTransaction(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction cashTransaction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction target = null;
            target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction)get_store().find_element_user(CASHTRANSACTION$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction)get_store().add_element_user(CASHTRANSACTION$0);
            }
            target.set(cashTransaction);
        }
    }
    
    /**
     * Appends and returns a new empty "CashTransaction" element
     */
    public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction addNewCashTransaction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction target = null;
            target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction)get_store().add_element_user(CASHTRANSACTION$0);
            return target;
        }
    }
    /**
     * An XML CashTransaction(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
     *
     * This is a complex type.
     */
    public static class CashTransactionImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction
    {
        private static final long serialVersionUID = 1L;
        
        public CashTransactionImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName CASHTRANSACTIONBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "CashTransactionBody");
        
        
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
         * Gets the "CashTransactionBody" element
         */
        public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody getCashTransactionBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody target = null;
                target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody)get_store().find_element_user(CASHTRANSACTIONBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "CashTransactionBody" element
         */
        public void setCashTransactionBody(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody cashTransactionBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody target = null;
                target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody)get_store().find_element_user(CASHTRANSACTIONBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody)get_store().add_element_user(CASHTRANSACTIONBODY$2);
                }
                target.set(cashTransactionBody);
            }
        }
        
        /**
         * Appends and returns a new empty "CashTransactionBody" element
         */
        public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody addNewCashTransactionBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody target = null;
                target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody)get_store().add_element_user(CASHTRANSACTIONBODY$2);
                return target;
            }
        }
        /**
         * An XML CashTransactionBody(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
         *
         * This is a complex type.
         */
        public static class CashTransactionBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody
        {
            private static final long serialVersionUID = 1L;
            
            public CashTransactionBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName DIVIDENDPAYMENTDEPOSIT$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "DividendPaymentDeposit");
            private static final javax.xml.namespace.QName DIVIDENDPAYMENTCONFIRM$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "DividendPaymentConfirm");
            private static final javax.xml.namespace.QName ALLOTMENTRIGHTMBR$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "AllotmentRightMbr");
            private static final javax.xml.namespace.QName CONFIRMALLOTMENTRIGHTENTRY$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ConfirmAllotmentRightEntry");
            private static final javax.xml.namespace.QName CONFIRMMEMBERUNUSEDCASHENTRY$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ConfirmMemberUnusedCashEntry");
            private static final javax.xml.namespace.QName DVPCASHENTRY$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "DVPCashEntry");
            private static final javax.xml.namespace.QName CONFIRMREDEMPTIONPAYMENT$12 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ConfirmRedemptionPayment");
            private static final javax.xml.namespace.QName REDEMPTIONPAYMENTDEPOSIT$14 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "RedemptionPaymentDeposit");
            private static final javax.xml.namespace.QName INFORMCORRBANKACCBALANCE$16 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "InformCorrbankAccBalance");
            private static final javax.xml.namespace.QName CONFIRMNPARREPAYMENTCASHENTRY$18 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ConfirmNparRepaymentCashEntry");
            
            
            /**
             * Gets the "DividendPaymentDeposit" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit getDividendPaymentDeposit()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit)get_store().find_element_user(DIVIDENDPAYMENTDEPOSIT$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "DividendPaymentDeposit" element
             */
            public boolean isSetDividendPaymentDeposit()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(DIVIDENDPAYMENTDEPOSIT$0) != 0;
                }
            }
            
            /**
             * Sets the "DividendPaymentDeposit" element
             */
            public void setDividendPaymentDeposit(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit dividendPaymentDeposit)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit)get_store().find_element_user(DIVIDENDPAYMENTDEPOSIT$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit)get_store().add_element_user(DIVIDENDPAYMENTDEPOSIT$0);
                    }
                    target.set(dividendPaymentDeposit);
                }
            }
            
            /**
             * Appends and returns a new empty "DividendPaymentDeposit" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit addNewDividendPaymentDeposit()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit)get_store().add_element_user(DIVIDENDPAYMENTDEPOSIT$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "DividendPaymentDeposit" element
             */
            public void unsetDividendPaymentDeposit()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(DIVIDENDPAYMENTDEPOSIT$0, 0);
                }
            }
            
            /**
             * Gets the "DividendPaymentConfirm" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm getDividendPaymentConfirm()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm)get_store().find_element_user(DIVIDENDPAYMENTCONFIRM$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "DividendPaymentConfirm" element
             */
            public boolean isSetDividendPaymentConfirm()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(DIVIDENDPAYMENTCONFIRM$2) != 0;
                }
            }
            
            /**
             * Sets the "DividendPaymentConfirm" element
             */
            public void setDividendPaymentConfirm(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm dividendPaymentConfirm)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm)get_store().find_element_user(DIVIDENDPAYMENTCONFIRM$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm)get_store().add_element_user(DIVIDENDPAYMENTCONFIRM$2);
                    }
                    target.set(dividendPaymentConfirm);
                }
            }
            
            /**
             * Appends and returns a new empty "DividendPaymentConfirm" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm addNewDividendPaymentConfirm()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm)get_store().add_element_user(DIVIDENDPAYMENTCONFIRM$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "DividendPaymentConfirm" element
             */
            public void unsetDividendPaymentConfirm()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(DIVIDENDPAYMENTCONFIRM$2, 0);
                }
            }
            
            /**
             * Gets the "AllotmentRightMbr" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr getAllotmentRightMbr()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr)get_store().find_element_user(ALLOTMENTRIGHTMBR$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "AllotmentRightMbr" element
             */
            public boolean isSetAllotmentRightMbr()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(ALLOTMENTRIGHTMBR$4) != 0;
                }
            }
            
            /**
             * Sets the "AllotmentRightMbr" element
             */
            public void setAllotmentRightMbr(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr allotmentRightMbr)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr)get_store().find_element_user(ALLOTMENTRIGHTMBR$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr)get_store().add_element_user(ALLOTMENTRIGHTMBR$4);
                    }
                    target.set(allotmentRightMbr);
                }
            }
            
            /**
             * Appends and returns a new empty "AllotmentRightMbr" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr addNewAllotmentRightMbr()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr)get_store().add_element_user(ALLOTMENTRIGHTMBR$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "AllotmentRightMbr" element
             */
            public void unsetAllotmentRightMbr()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(ALLOTMENTRIGHTMBR$4, 0);
                }
            }
            
            /**
             * Gets the "ConfirmAllotmentRightEntry" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry getConfirmAllotmentRightEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry)get_store().find_element_user(CONFIRMALLOTMENTRIGHTENTRY$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ConfirmAllotmentRightEntry" element
             */
            public boolean isSetConfirmAllotmentRightEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONFIRMALLOTMENTRIGHTENTRY$6) != 0;
                }
            }
            
            /**
             * Sets the "ConfirmAllotmentRightEntry" element
             */
            public void setConfirmAllotmentRightEntry(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry confirmAllotmentRightEntry)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry)get_store().find_element_user(CONFIRMALLOTMENTRIGHTENTRY$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry)get_store().add_element_user(CONFIRMALLOTMENTRIGHTENTRY$6);
                    }
                    target.set(confirmAllotmentRightEntry);
                }
            }
            
            /**
             * Appends and returns a new empty "ConfirmAllotmentRightEntry" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry addNewConfirmAllotmentRightEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry)get_store().add_element_user(CONFIRMALLOTMENTRIGHTENTRY$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "ConfirmAllotmentRightEntry" element
             */
            public void unsetConfirmAllotmentRightEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONFIRMALLOTMENTRIGHTENTRY$6, 0);
                }
            }
            
            /**
             * Gets the "ConfirmMemberUnusedCashEntry" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry getConfirmMemberUnusedCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry)get_store().find_element_user(CONFIRMMEMBERUNUSEDCASHENTRY$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ConfirmMemberUnusedCashEntry" element
             */
            public boolean isSetConfirmMemberUnusedCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONFIRMMEMBERUNUSEDCASHENTRY$8) != 0;
                }
            }
            
            /**
             * Sets the "ConfirmMemberUnusedCashEntry" element
             */
            public void setConfirmMemberUnusedCashEntry(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry confirmMemberUnusedCashEntry)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry)get_store().find_element_user(CONFIRMMEMBERUNUSEDCASHENTRY$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry)get_store().add_element_user(CONFIRMMEMBERUNUSEDCASHENTRY$8);
                    }
                    target.set(confirmMemberUnusedCashEntry);
                }
            }
            
            /**
             * Appends and returns a new empty "ConfirmMemberUnusedCashEntry" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry addNewConfirmMemberUnusedCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry)get_store().add_element_user(CONFIRMMEMBERUNUSEDCASHENTRY$8);
                    return target;
                }
            }
            
            /**
             * Unsets the "ConfirmMemberUnusedCashEntry" element
             */
            public void unsetConfirmMemberUnusedCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONFIRMMEMBERUNUSEDCASHENTRY$8, 0);
                }
            }
            
            /**
             * Gets the "DVPCashEntry" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry getDVPCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry)get_store().find_element_user(DVPCASHENTRY$10, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "DVPCashEntry" element
             */
            public boolean isSetDVPCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(DVPCASHENTRY$10) != 0;
                }
            }
            
            /**
             * Sets the "DVPCashEntry" element
             */
            public void setDVPCashEntry(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry dvpCashEntry)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry)get_store().find_element_user(DVPCASHENTRY$10, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry)get_store().add_element_user(DVPCASHENTRY$10);
                    }
                    target.set(dvpCashEntry);
                }
            }
            
            /**
             * Appends and returns a new empty "DVPCashEntry" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry addNewDVPCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry)get_store().add_element_user(DVPCASHENTRY$10);
                    return target;
                }
            }
            
            /**
             * Unsets the "DVPCashEntry" element
             */
            public void unsetDVPCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(DVPCASHENTRY$10, 0);
                }
            }
            
            /**
             * Gets the "ConfirmRedemptionPayment" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment getConfirmRedemptionPayment()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment)get_store().find_element_user(CONFIRMREDEMPTIONPAYMENT$12, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ConfirmRedemptionPayment" element
             */
            public boolean isSetConfirmRedemptionPayment()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONFIRMREDEMPTIONPAYMENT$12) != 0;
                }
            }
            
            /**
             * Sets the "ConfirmRedemptionPayment" element
             */
            public void setConfirmRedemptionPayment(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment confirmRedemptionPayment)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment)get_store().find_element_user(CONFIRMREDEMPTIONPAYMENT$12, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment)get_store().add_element_user(CONFIRMREDEMPTIONPAYMENT$12);
                    }
                    target.set(confirmRedemptionPayment);
                }
            }
            
            /**
             * Appends and returns a new empty "ConfirmRedemptionPayment" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment addNewConfirmRedemptionPayment()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment)get_store().add_element_user(CONFIRMREDEMPTIONPAYMENT$12);
                    return target;
                }
            }
            
            /**
             * Unsets the "ConfirmRedemptionPayment" element
             */
            public void unsetConfirmRedemptionPayment()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONFIRMREDEMPTIONPAYMENT$12, 0);
                }
            }
            
            /**
             * Gets the "RedemptionPaymentDeposit" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit getRedemptionPaymentDeposit()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit)get_store().find_element_user(REDEMPTIONPAYMENTDEPOSIT$14, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "RedemptionPaymentDeposit" element
             */
            public boolean isSetRedemptionPaymentDeposit()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(REDEMPTIONPAYMENTDEPOSIT$14) != 0;
                }
            }
            
            /**
             * Sets the "RedemptionPaymentDeposit" element
             */
            public void setRedemptionPaymentDeposit(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit redemptionPaymentDeposit)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit)get_store().find_element_user(REDEMPTIONPAYMENTDEPOSIT$14, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit)get_store().add_element_user(REDEMPTIONPAYMENTDEPOSIT$14);
                    }
                    target.set(redemptionPaymentDeposit);
                }
            }
            
            /**
             * Appends and returns a new empty "RedemptionPaymentDeposit" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit addNewRedemptionPaymentDeposit()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit)get_store().add_element_user(REDEMPTIONPAYMENTDEPOSIT$14);
                    return target;
                }
            }
            
            /**
             * Unsets the "RedemptionPaymentDeposit" element
             */
            public void unsetRedemptionPaymentDeposit()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(REDEMPTIONPAYMENTDEPOSIT$14, 0);
                }
            }
            
            /**
             * Gets the "InformCorrbankAccBalance" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance getInformCorrbankAccBalance()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance)get_store().find_element_user(INFORMCORRBANKACCBALANCE$16, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "InformCorrbankAccBalance" element
             */
            public boolean isSetInformCorrbankAccBalance()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(INFORMCORRBANKACCBALANCE$16) != 0;
                }
            }
            
            /**
             * Sets the "InformCorrbankAccBalance" element
             */
            public void setInformCorrbankAccBalance(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance informCorrbankAccBalance)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance)get_store().find_element_user(INFORMCORRBANKACCBALANCE$16, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance)get_store().add_element_user(INFORMCORRBANKACCBALANCE$16);
                    }
                    target.set(informCorrbankAccBalance);
                }
            }
            
            /**
             * Appends and returns a new empty "InformCorrbankAccBalance" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance addNewInformCorrbankAccBalance()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance)get_store().add_element_user(INFORMCORRBANKACCBALANCE$16);
                    return target;
                }
            }
            
            /**
             * Unsets the "InformCorrbankAccBalance" element
             */
            public void unsetInformCorrbankAccBalance()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(INFORMCORRBANKACCBALANCE$16, 0);
                }
            }
            
            /**
             * Gets the "ConfirmNparRepaymentCashEntry" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry getConfirmNparRepaymentCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry)get_store().find_element_user(CONFIRMNPARREPAYMENTCASHENTRY$18, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ConfirmNparRepaymentCashEntry" element
             */
            public boolean isSetConfirmNparRepaymentCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONFIRMNPARREPAYMENTCASHENTRY$18) != 0;
                }
            }
            
            /**
             * Sets the "ConfirmNparRepaymentCashEntry" element
             */
            public void setConfirmNparRepaymentCashEntry(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry confirmNparRepaymentCashEntry)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry)get_store().find_element_user(CONFIRMNPARREPAYMENTCASHENTRY$18, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry)get_store().add_element_user(CONFIRMNPARREPAYMENTCASHENTRY$18);
                    }
                    target.set(confirmNparRepaymentCashEntry);
                }
            }
            
            /**
             * Appends and returns a new empty "ConfirmNparRepaymentCashEntry" element
             */
            public tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry addNewConfirmNparRepaymentCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry target = null;
                    target = (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry)get_store().add_element_user(CONFIRMNPARREPAYMENTCASHENTRY$18);
                    return target;
                }
            }
            
            /**
             * Unsets the "ConfirmNparRepaymentCashEntry" element
             */
            public void unsetConfirmNparRepaymentCashEntry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONFIRMNPARREPAYMENTCASHENTRY$18, 0);
                }
            }
            /**
             * An XML DividendPaymentDeposit(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class DividendPaymentDepositImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit
            {
                private static final long serialVersionUID = 1L;
                
                public DividendPaymentDepositImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName CORRESPONDENTBANKCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "CorrespondentBankCode");
                private static final javax.xml.namespace.QName CORRESPONDENTBANKBRANCHCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "CorrespondentBankBranchCode");
                private static final javax.xml.namespace.QName MKKACCOUNTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "MKKAccountNo");
                private static final javax.xml.namespace.QName VALUEDATE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName CURRENCY$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "Currency");
                private static final javax.xml.namespace.QName AMOUNT$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "Amount");
                private static final javax.xml.namespace.QName TAKASBANKFISNO$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisNo");
                private static final javax.xml.namespace.QName TAKASBANKFISTARIHI$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisTarihi");
                private static final javax.xml.namespace.QName SENDERBANKCODE$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "SenderBankCode");
                private static final javax.xml.namespace.QName SENDERBANKBRANCHCODE$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "SenderBankBranchCode");
                private static final javax.xml.namespace.QName EFTINQUIRYNO$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "EFTInquiryNo");
                private static final javax.xml.namespace.QName EFTEXPLANATION$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "EFTExplanation");
                
                
                /**
                 * Gets the "CorrespondentBankCode" element
                 */
                public java.lang.String getCorrespondentBankCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CorrespondentBankCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetCorrespondentBankCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CorrespondentBankCode" element
                 */
                public void setCorrespondentBankCode(java.lang.String correspondentBankCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORRESPONDENTBANKCODE$0);
                      }
                      target.setStringValue(correspondentBankCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "CorrespondentBankCode" element
                 */
                public void xsetCorrespondentBankCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode correspondentBankCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().add_element_user(CORRESPONDENTBANKCODE$0);
                      }
                      target.set(correspondentBankCode);
                    }
                }
                
                /**
                 * Gets the "CorrespondentBankBranchCode" element
                 */
                public java.lang.String getCorrespondentBankBranchCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CorrespondentBankBranchCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetCorrespondentBankBranchCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CorrespondentBankBranchCode" element
                 */
                public void setCorrespondentBankBranchCode(java.lang.String correspondentBankBranchCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORRESPONDENTBANKBRANCHCODE$2);
                      }
                      target.setStringValue(correspondentBankBranchCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "CorrespondentBankBranchCode" element
                 */
                public void xsetCorrespondentBankBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode correspondentBankBranchCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().add_element_user(CORRESPONDENTBANKBRANCHCODE$2);
                      }
                      target.set(correspondentBankBranchCode);
                    }
                }
                
                /**
                 * Gets the "MKKAccountNo" element
                 */
                public java.lang.String getMKKAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MKKAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MKKAccountNo" element
                 */
                public void setMKKAccountNo(java.lang.String mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKACCOUNTNO$4);
                      }
                      target.setStringValue(mkkAccountNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "MKKAccountNo" element
                 */
                public void xsetMKKAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().add_element_user(MKKACCOUNTNO$4);
                      }
                      target.set(mkkAccountNo);
                    }
                }
                
                /**
                 * Gets the "ValueDate" element
                 */
                public java.lang.String getValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ValueDate" element
                 */
                public void setValueDate(java.lang.String valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$6);
                      }
                      target.setStringValue(valueDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                public void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(VALUEDATE$6);
                      }
                      target.set(valueDate);
                    }
                }
                
                /**
                 * Gets the "Currency" element
                 */
                public java.lang.String getCurrency()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Currency" element
                 */
                public void setCurrency(java.lang.String currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCY$8);
                      }
                      target.setStringValue(currency);
                    }
                }
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                public void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().add_element_user(CURRENCY$8);
                      }
                      target.set(currency);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$10, 0);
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
                public tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(AMOUNT$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$10);
                      }
                      target.setBigDecimalValue(amount);
                    }
                }
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(AMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().add_element_user(AMOUNT$10);
                      }
                      target.set(amount);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                public java.math.BigDecimal getTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                public void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISNO$12);
                      }
                      target.setBigDecimalValue(takasbankFisNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                public void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TAKASBANKFISNO$12);
                      }
                      target.set(takasbankFisNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                public java.lang.String getTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                public void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISTARIHI$14);
                      }
                      target.setStringValue(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                public void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TAKASBANKFISTARIHI$14);
                      }
                      target.set(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Gets the "SenderBankCode" element
                 */
                public java.lang.String getSenderBankCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERBANKCODE$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SenderBankCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetSenderBankCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().find_element_user(SENDERBANKCODE$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SenderBankCode" element
                 */
                public void setSenderBankCode(java.lang.String senderBankCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERBANKCODE$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDERBANKCODE$16);
                      }
                      target.setStringValue(senderBankCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SenderBankCode" element
                 */
                public void xsetSenderBankCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode senderBankCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().find_element_user(SENDERBANKCODE$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().add_element_user(SENDERBANKCODE$16);
                      }
                      target.set(senderBankCode);
                    }
                }
                
                /**
                 * Gets the "SenderBankBranchCode" element
                 */
                public java.lang.String getSenderBankBranchCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERBANKBRANCHCODE$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SenderBankBranchCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetSenderBankBranchCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().find_element_user(SENDERBANKBRANCHCODE$18, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SenderBankBranchCode" element
                 */
                public void setSenderBankBranchCode(java.lang.String senderBankBranchCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERBANKBRANCHCODE$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDERBANKBRANCHCODE$18);
                      }
                      target.setStringValue(senderBankBranchCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SenderBankBranchCode" element
                 */
                public void xsetSenderBankBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode senderBankBranchCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().find_element_user(SENDERBANKBRANCHCODE$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().add_element_user(SENDERBANKBRANCHCODE$18);
                      }
                      target.set(senderBankBranchCode);
                    }
                }
                
                /**
                 * Gets the "EFTInquiryNo" element
                 */
                public java.math.BigDecimal getEFTInquiryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFTINQUIRYNO$20, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "EFTInquiryNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetEFTInquiryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(EFTINQUIRYNO$20, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "EFTInquiryNo" element
                 */
                public boolean isSetEFTInquiryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(EFTINQUIRYNO$20) != 0;
                    }
                }
                
                /**
                 * Sets the "EFTInquiryNo" element
                 */
                public void setEFTInquiryNo(java.math.BigDecimal eftInquiryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFTINQUIRYNO$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EFTINQUIRYNO$20);
                      }
                      target.setBigDecimalValue(eftInquiryNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "EFTInquiryNo" element
                 */
                public void xsetEFTInquiryNo(tr.com.mkk.ksp.common.message.v0005.CRINumber eftInquiryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(EFTINQUIRYNO$20, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(EFTINQUIRYNO$20);
                      }
                      target.set(eftInquiryNo);
                    }
                }
                
                /**
                 * Unsets the "EFTInquiryNo" element
                 */
                public void unsetEFTInquiryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(EFTINQUIRYNO$20, 0);
                    }
                }
                
                /**
                 * Gets the "EFTExplanation" element
                 */
                public java.lang.String getEFTExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFTEXPLANATION$22, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "EFTExplanation" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType xgetEFTExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType)get_store().find_element_user(EFTEXPLANATION$22, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "EFTExplanation" element
                 */
                public void setEFTExplanation(java.lang.String eftExplanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFTEXPLANATION$22, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EFTEXPLANATION$22);
                      }
                      target.setStringValue(eftExplanation);
                    }
                }
                
                /**
                 * Sets (as xml) the "EFTExplanation" element
                 */
                public void xsetEFTExplanation(tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType eftExplanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType)get_store().find_element_user(EFTEXPLANATION$22, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType)get_store().add_element_user(EFTEXPLANATION$22);
                      }
                      target.set(eftExplanation);
                    }
                }
            }
            /**
             * An XML DividendPaymentConfirm(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class DividendPaymentConfirmImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm
            {
                private static final long serialVersionUID = 1L;
                
                public DividendPaymentConfirmImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MKKPAYMENTREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "MKKPaymentRefNo");
                private static final javax.xml.namespace.QName TAKASBANKFISNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisNo");
                private static final javax.xml.namespace.QName TAKASBANKFISTARIHI$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisTarihi");
                private static final javax.xml.namespace.QName HATAKODU$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "HataKodu");
                
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                public java.math.BigDecimal getMKKPaymentRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                public void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKPAYMENTREFNO$0);
                      }
                      target.setBigDecimalValue(mkkPaymentRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                public void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(MKKPAYMENTREFNO$0);
                      }
                      target.set(mkkPaymentRefNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                public java.math.BigDecimal getTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                public void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISNO$2);
                      }
                      target.setBigDecimalValue(takasbankFisNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                public void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TAKASBANKFISNO$2);
                      }
                      target.set(takasbankFisNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                public java.lang.String getTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                public void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISTARIHI$4);
                      }
                      target.setStringValue(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                public void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TAKASBANKFISTARIHI$4);
                      }
                      target.set(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Gets the "HataKodu" element
                 */
                public java.lang.String getHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "HataKodu" element
                 */
                public void setHataKodu(java.lang.String hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HATAKODU$6);
                      }
                      target.setStringValue(hataKodu);
                    }
                }
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                public void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().add_element_user(HATAKODU$6);
                      }
                      target.set(hataKodu);
                    }
                }
            }
            /**
             * An XML AllotmentRightMbr(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class AllotmentRightMbrImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr
            {
                private static final long serialVersionUID = 1L;
                
                public AllotmentRightMbrImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName CORRESPONDENTBANKCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "CorrespondentBankCode");
                private static final javax.xml.namespace.QName CORRESPONDENTBANKBRANCHCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "CorrespondentBankBranchCode");
                private static final javax.xml.namespace.QName MKKACCOUNTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "MKKAccountNo");
                private static final javax.xml.namespace.QName INSTCODE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "InstCode");
                private static final javax.xml.namespace.QName VALUEDATE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName CURRENCY$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "Currency");
                private static final javax.xml.namespace.QName AMOUNT$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "Amount");
                private static final javax.xml.namespace.QName TAKASBANKFISNO$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisNo");
                private static final javax.xml.namespace.QName TAKASBANKFISTARIHI$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisTarihi");
                
                
                /**
                 * Gets the "CorrespondentBankCode" element
                 */
                public java.lang.String getCorrespondentBankCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CorrespondentBankCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetCorrespondentBankCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CorrespondentBankCode" element
                 */
                public void setCorrespondentBankCode(java.lang.String correspondentBankCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORRESPONDENTBANKCODE$0);
                      }
                      target.setStringValue(correspondentBankCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "CorrespondentBankCode" element
                 */
                public void xsetCorrespondentBankCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode correspondentBankCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().add_element_user(CORRESPONDENTBANKCODE$0);
                      }
                      target.set(correspondentBankCode);
                    }
                }
                
                /**
                 * Gets the "CorrespondentBankBranchCode" element
                 */
                public java.lang.String getCorrespondentBankBranchCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CorrespondentBankBranchCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetCorrespondentBankBranchCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CorrespondentBankBranchCode" element
                 */
                public void setCorrespondentBankBranchCode(java.lang.String correspondentBankBranchCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORRESPONDENTBANKBRANCHCODE$2);
                      }
                      target.setStringValue(correspondentBankBranchCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "CorrespondentBankBranchCode" element
                 */
                public void xsetCorrespondentBankBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode correspondentBankBranchCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().add_element_user(CORRESPONDENTBANKBRANCHCODE$2);
                      }
                      target.set(correspondentBankBranchCode);
                    }
                }
                
                /**
                 * Gets the "MKKAccountNo" element
                 */
                public java.lang.String getMKKAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MKKAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MKKAccountNo" element
                 */
                public void setMKKAccountNo(java.lang.String mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKACCOUNTNO$4);
                      }
                      target.setStringValue(mkkAccountNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "MKKAccountNo" element
                 */
                public void xsetMKKAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().add_element_user(MKKACCOUNTNO$4);
                      }
                      target.set(mkkAccountNo);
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
                 * Gets the "ValueDate" element
                 */
                public java.lang.String getValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ValueDate" element
                 */
                public void setValueDate(java.lang.String valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$8);
                      }
                      target.setStringValue(valueDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                public void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(VALUEDATE$8);
                      }
                      target.set(valueDate);
                    }
                }
                
                /**
                 * Gets the "Currency" element
                 */
                public java.lang.String getCurrency()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Currency" element
                 */
                public void setCurrency(java.lang.String currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCY$10);
                      }
                      target.setStringValue(currency);
                    }
                }
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                public void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().add_element_user(CURRENCY$10);
                      }
                      target.set(currency);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$12, 0);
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
                public tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(AMOUNT$12, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$12);
                      }
                      target.setBigDecimalValue(amount);
                    }
                }
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().add_element_user(AMOUNT$12);
                      }
                      target.set(amount);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                public java.math.BigDecimal getTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                public void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISNO$14);
                      }
                      target.setBigDecimalValue(takasbankFisNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                public void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TAKASBANKFISNO$14);
                      }
                      target.set(takasbankFisNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                public java.lang.String getTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                public void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISTARIHI$16);
                      }
                      target.setStringValue(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                public void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TAKASBANKFISTARIHI$16);
                      }
                      target.set(takasbankFisTarihi);
                    }
                }
            }
            /**
             * An XML ConfirmAllotmentRightEntry(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class ConfirmAllotmentRightEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry
            {
                private static final long serialVersionUID = 1L;
                
                public ConfirmAllotmentRightEntryImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MKKPAYMENTREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "MKKPaymentRefNo");
                private static final javax.xml.namespace.QName TAKASBANKFISNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisNo");
                private static final javax.xml.namespace.QName TAKASBANKFISTARIHI$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisTarihi");
                private static final javax.xml.namespace.QName HATAKODU$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "HataKodu");
                
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                public java.math.BigDecimal getMKKPaymentRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                public void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKPAYMENTREFNO$0);
                      }
                      target.setBigDecimalValue(mkkPaymentRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                public void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(MKKPAYMENTREFNO$0);
                      }
                      target.set(mkkPaymentRefNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                public java.math.BigDecimal getTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                public void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISNO$2);
                      }
                      target.setBigDecimalValue(takasbankFisNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                public void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TAKASBANKFISNO$2);
                      }
                      target.set(takasbankFisNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                public java.lang.String getTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                public void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISTARIHI$4);
                      }
                      target.setStringValue(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                public void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TAKASBANKFISTARIHI$4);
                      }
                      target.set(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Gets the "HataKodu" element
                 */
                public java.lang.String getHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "HataKodu" element
                 */
                public void setHataKodu(java.lang.String hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HATAKODU$6);
                      }
                      target.setStringValue(hataKodu);
                    }
                }
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                public void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().add_element_user(HATAKODU$6);
                      }
                      target.set(hataKodu);
                    }
                }
            }
            /**
             * An XML ConfirmMemberUnusedCashEntry(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class ConfirmMemberUnusedCashEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry
            {
                private static final long serialVersionUID = 1L;
                
                public ConfirmMemberUnusedCashEntryImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MKKPAYMENTREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "MKKPaymentRefNo");
                private static final javax.xml.namespace.QName TAKASBANKFISNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisNo");
                private static final javax.xml.namespace.QName TAKASBANKFISTARIHI$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisTarihi");
                private static final javax.xml.namespace.QName HATAKODU$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "HataKodu");
                
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                public java.math.BigDecimal getMKKPaymentRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                public void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKPAYMENTREFNO$0);
                      }
                      target.setBigDecimalValue(mkkPaymentRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                public void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(MKKPAYMENTREFNO$0);
                      }
                      target.set(mkkPaymentRefNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                public java.math.BigDecimal getTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                public void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISNO$2);
                      }
                      target.setBigDecimalValue(takasbankFisNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                public void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TAKASBANKFISNO$2);
                      }
                      target.set(takasbankFisNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                public java.lang.String getTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                public void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISTARIHI$4);
                      }
                      target.setStringValue(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                public void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TAKASBANKFISTARIHI$4);
                      }
                      target.set(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Gets the "HataKodu" element
                 */
                public java.lang.String getHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "HataKodu" element
                 */
                public void setHataKodu(java.lang.String hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HATAKODU$6);
                      }
                      target.setStringValue(hataKodu);
                    }
                }
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                public void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().add_element_user(HATAKODU$6);
                      }
                      target.set(hataKodu);
                    }
                }
            }
            /**
             * An XML DVPCashEntry(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class DVPCashEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry
            {
                private static final long serialVersionUID = 1L;
                
                public DVPCashEntryImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName VALUEDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName DVPCONTRACTNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "DVPContractNo");
                private static final javax.xml.namespace.QName RCVINSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "RcvInstCode");
                private static final javax.xml.namespace.QName CURRENCYCODE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "CurrencyCode");
                private static final javax.xml.namespace.QName AMOUNT$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "Amount");
                private static final javax.xml.namespace.QName TRANSFERDATE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TransferDate");
                private static final javax.xml.namespace.QName TRANSFERTIME$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TransferTime");
                private static final javax.xml.namespace.QName INSTREFNO$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "InstRefNo");
                private static final javax.xml.namespace.QName OPERATIONTYPE$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "OperationType");
                private static final javax.xml.namespace.QName REASONCODE$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ReasonCode");
                
                
                /**
                 * Gets the "ValueDate" element
                 */
                public java.lang.String getValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ValueDate" element
                 */
                public void setValueDate(java.lang.String valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$0);
                      }
                      target.setStringValue(valueDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                public void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(VALUEDATE$0);
                      }
                      target.set(valueDate);
                    }
                }
                
                /**
                 * Gets the "DVPContractNo" element
                 */
                public java.math.BigInteger getDVPContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigIntegerValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "DVPContractNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DVPContractNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "DVPContractNo" element
                 */
                public void setDVPContractNo(java.math.BigInteger dvpContractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DVPCONTRACTNO$2);
                      }
                      target.setBigIntegerValue(dvpContractNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "DVPContractNo" element
                 */
                public void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DVPContractNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().add_element_user(DVPCONTRACTNO$2);
                      }
                      target.set(dvpContractNo);
                    }
                }
                
                /**
                 * Gets the "RcvInstCode" element
                 */
                public java.lang.String getRcvInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RcvInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetRcvInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RcvInstCode" element
                 */
                public void setRcvInstCode(java.lang.String rcvInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$4);
                      }
                      target.setStringValue(rcvInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "RcvInstCode" element
                 */
                public void xsetRcvInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode rcvInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$4);
                      }
                      target.set(rcvInstCode);
                    }
                }
                
                /**
                 * Gets the "CurrencyCode" element
                 */
                public java.lang.String getCurrencyCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYCODE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CurrencyCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrencyCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCYCODE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CurrencyCode" element
                 */
                public void setCurrencyCode(java.lang.String currencyCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYCODE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCYCODE$6);
                      }
                      target.setStringValue(currencyCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "CurrencyCode" element
                 */
                public void xsetCurrencyCode(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currencyCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCYCODE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().add_element_user(CURRENCYCODE$6);
                      }
                      target.set(currencyCode);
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
                public tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(AMOUNT$8, 0);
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
                public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(AMOUNT$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().add_element_user(AMOUNT$8);
                      }
                      target.set(amount);
                    }
                }
                
                /**
                 * Gets the "TransferDate" element
                 */
                public java.lang.String getTransferDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERDATE$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TransferDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetTransferDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TRANSFERDATE$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TransferDate" element
                 */
                public void setTransferDate(java.lang.String transferDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERDATE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERDATE$10);
                      }
                      target.setStringValue(transferDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "TransferDate" element
                 */
                public void xsetTransferDate(tr.com.mkk.ksp.common.message.v0005.DateType transferDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TRANSFERDATE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TRANSFERDATE$10);
                      }
                      target.set(transferDate);
                    }
                }
                
                /**
                 * Gets the "TransferTime" element
                 */
                public java.lang.String getTransferTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERTIME$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TransferTime" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetTransferTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(TRANSFERTIME$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TransferTime" element
                 */
                public void setTransferTime(java.lang.String transferTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERTIME$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERTIME$12);
                      }
                      target.setStringValue(transferTime);
                    }
                }
                
                /**
                 * Sets (as xml) the "TransferTime" element
                 */
                public void xsetTransferTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType transferTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(TRANSFERTIME$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(TRANSFERTIME$12);
                      }
                      target.set(transferTime);
                    }
                }
                
                /**
                 * Gets the "InstRefNo" element
                 */
                public java.lang.String getInstRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTREFNO$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InstRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetInstRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(INSTREFNO$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InstRefNo" element
                 */
                public void setInstRefNo(java.lang.String instRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTREFNO$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTREFNO$14);
                      }
                      target.setStringValue(instRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InstRefNo" element
                 */
                public void xsetInstRefNo(tr.com.mkk.ksp.common.message.v0005.MessageReference instRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(INSTREFNO$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(INSTREFNO$14);
                      }
                      target.set(instRefNo);
                    }
                }
                
                /**
                 * Gets the "OperationType" element
                 */
                public org.apache.xmlbeans.XmlObject getOperationType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlObject target = null;
                      target = (org.apache.xmlbeans.XmlObject)get_store().find_element_user(OPERATIONTYPE$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "OperationType" element
                 */
                public void setOperationType(org.apache.xmlbeans.XmlObject operationType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlObject target = null;
                      target = (org.apache.xmlbeans.XmlObject)get_store().find_element_user(OPERATIONTYPE$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlObject)get_store().add_element_user(OPERATIONTYPE$16);
                      }
                      target.set(operationType);
                    }
                }
                
                /**
                 * Appends and returns a new empty "OperationType" element
                 */
                public org.apache.xmlbeans.XmlObject addNewOperationType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlObject target = null;
                      target = (org.apache.xmlbeans.XmlObject)get_store().add_element_user(OPERATIONTYPE$16);
                      return target;
                    }
                }
                
                /**
                 * Gets the "ReasonCode" element
                 */
                public org.apache.xmlbeans.XmlObject getReasonCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlObject target = null;
                      target = (org.apache.xmlbeans.XmlObject)get_store().find_element_user(REASONCODE$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "ReasonCode" element
                 */
                public void setReasonCode(org.apache.xmlbeans.XmlObject reasonCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlObject target = null;
                      target = (org.apache.xmlbeans.XmlObject)get_store().find_element_user(REASONCODE$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlObject)get_store().add_element_user(REASONCODE$18);
                      }
                      target.set(reasonCode);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ReasonCode" element
                 */
                public org.apache.xmlbeans.XmlObject addNewReasonCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlObject target = null;
                      target = (org.apache.xmlbeans.XmlObject)get_store().add_element_user(REASONCODE$18);
                      return target;
                    }
                }
            }
            /**
             * An XML ConfirmRedemptionPayment(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class ConfirmRedemptionPaymentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment
            {
                private static final long serialVersionUID = 1L;
                
                public ConfirmRedemptionPaymentImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MKKPAYMENTREFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "MKKPaymentRefNo");
                private static final javax.xml.namespace.QName TAKASBANKFISNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisNo");
                private static final javax.xml.namespace.QName TAKASBANKFISTARIHI$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisTarihi");
                private static final javax.xml.namespace.QName HATAKODU$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "HataKodu");
                
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                public java.math.BigDecimal getMKKPaymentRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                public void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKPAYMENTREFNO$0);
                      }
                      target.setBigDecimalValue(mkkPaymentRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                public void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(MKKPAYMENTREFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(MKKPAYMENTREFNO$0);
                      }
                      target.set(mkkPaymentRefNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                public java.math.BigDecimal getTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                public void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISNO$2);
                      }
                      target.setBigDecimalValue(takasbankFisNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                public void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TAKASBANKFISNO$2);
                      }
                      target.set(takasbankFisNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                public java.lang.String getTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                public void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISTARIHI$4);
                      }
                      target.setStringValue(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                public void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TAKASBANKFISTARIHI$4);
                      }
                      target.set(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Gets the "HataKodu" element
                 */
                public java.lang.String getHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "HataKodu" element
                 */
                public void setHataKodu(java.lang.String hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HATAKODU$6);
                      }
                      target.setStringValue(hataKodu);
                    }
                }
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                public void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().add_element_user(HATAKODU$6);
                      }
                      target.set(hataKodu);
                    }
                }
            }
            /**
             * An XML RedemptionPaymentDeposit(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class RedemptionPaymentDepositImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit
            {
                private static final long serialVersionUID = 1L;
                
                public RedemptionPaymentDepositImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName CORRESPONDENTBANKCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "CorrespondentBankCode");
                private static final javax.xml.namespace.QName CORRESPONDENTBANKBRANCHCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "CorrespondentBankBranchCode");
                private static final javax.xml.namespace.QName MKKACCOUNTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "MKKAccountNo");
                private static final javax.xml.namespace.QName VALUEDATE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName ISIN$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ISIN");
                private static final javax.xml.namespace.QName CURRENCY$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "Currency");
                private static final javax.xml.namespace.QName AMOUNT$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "Amount");
                private static final javax.xml.namespace.QName TAKASBANKFISNO$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisNo");
                private static final javax.xml.namespace.QName TAKASBANKFISTARIHI$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TakasbankFisTarihi");
                private static final javax.xml.namespace.QName EFTEXPLANATION$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "EFTExplanation");
                
                
                /**
                 * Gets the "CorrespondentBankCode" element
                 */
                public java.lang.String getCorrespondentBankCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CorrespondentBankCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetCorrespondentBankCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CorrespondentBankCode" element
                 */
                public void setCorrespondentBankCode(java.lang.String correspondentBankCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORRESPONDENTBANKCODE$0);
                      }
                      target.setStringValue(correspondentBankCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "CorrespondentBankCode" element
                 */
                public void xsetCorrespondentBankCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode correspondentBankCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().find_element_user(CORRESPONDENTBANKCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTBankCode)get_store().add_element_user(CORRESPONDENTBANKCODE$0);
                      }
                      target.set(correspondentBankCode);
                    }
                }
                
                /**
                 * Gets the "CorrespondentBankBranchCode" element
                 */
                public java.lang.String getCorrespondentBankBranchCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CorrespondentBankBranchCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetCorrespondentBankBranchCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CorrespondentBankBranchCode" element
                 */
                public void setCorrespondentBankBranchCode(java.lang.String correspondentBankBranchCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORRESPONDENTBANKBRANCHCODE$2);
                      }
                      target.setStringValue(correspondentBankBranchCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "CorrespondentBankBranchCode" element
                 */
                public void xsetCorrespondentBankBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode correspondentBankBranchCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().find_element_user(CORRESPONDENTBANKBRANCHCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode)get_store().add_element_user(CORRESPONDENTBANKBRANCHCODE$2);
                      }
                      target.set(correspondentBankBranchCode);
                    }
                }
                
                /**
                 * Gets the "MKKAccountNo" element
                 */
                public java.lang.String getMKKAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MKKAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MKKAccountNo" element
                 */
                public void setMKKAccountNo(java.lang.String mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKACCOUNTNO$4);
                      }
                      target.setStringValue(mkkAccountNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "MKKAccountNo" element
                 */
                public void xsetMKKAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().find_element_user(MKKACCOUNTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().add_element_user(MKKACCOUNTNO$4);
                      }
                      target.set(mkkAccountNo);
                    }
                }
                
                /**
                 * Gets the "ValueDate" element
                 */
                public java.lang.String getValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ValueDate" element
                 */
                public void setValueDate(java.lang.String valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$6);
                      }
                      target.setStringValue(valueDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                public void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(VALUEDATE$6);
                      }
                      target.set(valueDate);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$8);
                      }
                      target.set(isin);
                    }
                }
                
                /**
                 * Gets the "Currency" element
                 */
                public java.lang.String getCurrency()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Currency" element
                 */
                public void setCurrency(java.lang.String currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCY$10);
                      }
                      target.setStringValue(currency);
                    }
                }
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                public void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().add_element_user(CURRENCY$10);
                      }
                      target.set(currency);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$12, 0);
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
                public tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(AMOUNT$12, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$12);
                      }
                      target.setBigDecimalValue(amount);
                    }
                }
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().add_element_user(AMOUNT$12);
                      }
                      target.set(amount);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                public java.math.BigDecimal getTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                public void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISNO$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISNO$14);
                      }
                      target.setBigDecimalValue(takasbankFisNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                public void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TAKASBANKFISNO$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TAKASBANKFISNO$14);
                      }
                      target.set(takasbankFisNo);
                    }
                }
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                public java.lang.String getTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                public void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAKASBANKFISTARIHI$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAKASBANKFISTARIHI$16);
                      }
                      target.setStringValue(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                public void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TAKASBANKFISTARIHI$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TAKASBANKFISTARIHI$16);
                      }
                      target.set(takasbankFisTarihi);
                    }
                }
                
                /**
                 * Gets the "EFTExplanation" element
                 */
                public java.lang.String getEFTExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFTEXPLANATION$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "EFTExplanation" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType xgetEFTExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType)get_store().find_element_user(EFTEXPLANATION$18, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "EFTExplanation" element
                 */
                public void setEFTExplanation(java.lang.String eftExplanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFTEXPLANATION$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EFTEXPLANATION$18);
                      }
                      target.setStringValue(eftExplanation);
                    }
                }
                
                /**
                 * Sets (as xml) the "EFTExplanation" element
                 */
                public void xsetEFTExplanation(tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType eftExplanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType)get_store().find_element_user(EFTEXPLANATION$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType)get_store().add_element_user(EFTEXPLANATION$18);
                      }
                      target.set(eftExplanation);
                    }
                }
            }
            /**
             * An XML InformCorrbankAccBalance(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class InformCorrbankAccBalanceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance
            {
                private static final long serialVersionUID = 1L;
                
                public InformCorrbankAccBalanceImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MKKACCOUNTNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "MKKAccountNo");
                private static final javax.xml.namespace.QName TOTALBALANCE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "TotalBalance");
                private static final javax.xml.namespace.QName CURRENCY$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "Currency");
                private static final javax.xml.namespace.QName BALANCEDATE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "BalanceDate");
                private static final javax.xml.namespace.QName BALANCETIME$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "BalanceTime");
                
                
                /**
                 * Gets array of all "MKKAccountNo" elements
                 */
                public java.lang.String[] getMKKAccountNoArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(MKKACCOUNTNO$0, targetList);
                      java.lang.String[] result = new java.lang.String[targetList.size()];
                      for (int i = 0, len = targetList.size() ; i < len ; i++)
                          result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
                      return result;
                    }
                }
                
                /**
                 * Gets ith "MKKAccountNo" element
                 */
                public java.lang.String getMKKAccountNoArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKACCOUNTNO$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) array of all "MKKAccountNo" elements
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber[] xgetMKKAccountNoArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(MKKACCOUNTNO$0, targetList);
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber[] result = new tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets (as xml) ith "MKKAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKAccountNoArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().find_element_user(MKKACCOUNTNO$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)target;
                    }
                }
                
                /**
                 * Returns number of "MKKAccountNo" element
                 */
                public int sizeOfMKKAccountNoArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MKKACCOUNTNO$0);
                    }
                }
                
                /**
                 * Sets array of all "MKKAccountNo" element
                 */
                public void setMKKAccountNoArray(java.lang.String[] mkkAccountNoArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(mkkAccountNoArray, MKKACCOUNTNO$0);
                    }
                }
                
                /**
                 * Sets ith "MKKAccountNo" element
                 */
                public void setMKKAccountNoArray(int i, java.lang.String mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKACCOUNTNO$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.setStringValue(mkkAccountNo);
                    }
                }
                
                /**
                 * Sets (as xml) array of all "MKKAccountNo" element
                 */
                public void xsetMKKAccountNoArray(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber[]mkkAccountNoArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(mkkAccountNoArray, MKKACCOUNTNO$0);
                    }
                }
                
                /**
                 * Sets (as xml) ith "MKKAccountNo" element
                 */
                public void xsetMKKAccountNoArray(int i, tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().find_element_user(MKKACCOUNTNO$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(mkkAccountNo);
                    }
                }
                
                /**
                 * Inserts the value as the ith "MKKAccountNo" element
                 */
                public void insertMKKAccountNo(int i, java.lang.String mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = 
                        (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(MKKACCOUNTNO$0, i);
                      target.setStringValue(mkkAccountNo);
                    }
                }
                
                /**
                 * Appends the value as the last "MKKAccountNo" element
                 */
                public void addMKKAccountNo(java.lang.String mkkAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKACCOUNTNO$0);
                      target.setStringValue(mkkAccountNo);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MKKAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber insertNewMKKAccountNo(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().insert_element_user(MKKACCOUNTNO$0, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MKKAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber addNewMKKAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber)get_store().add_element_user(MKKACCOUNTNO$0);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "MKKAccountNo" element
                 */
                public void removeMKKAccountNo(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MKKACCOUNTNO$0, i);
                    }
                }
                
                /**
                 * Gets array of all "TotalBalance" elements
                 */
                public java.math.BigDecimal[] getTotalBalanceArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(TOTALBALANCE$2, targetList);
                      java.math.BigDecimal[] result = new java.math.BigDecimal[targetList.size()];
                      for (int i = 0, len = targetList.size() ; i < len ; i++)
                          result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getBigDecimalValue();
                      return result;
                    }
                }
                
                /**
                 * Gets ith "TotalBalance" element
                 */
                public java.math.BigDecimal getTotalBalanceArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALBALANCE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) array of all "TotalBalance" elements
                 */
                public tr.com.mkk.ksp.common.message.v0005.TLAmountType[] xgetTotalBalanceArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(TOTALBALANCE$2, targetList);
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType[] result = new tr.com.mkk.ksp.common.message.v0005.TLAmountType[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets (as xml) ith "TotalBalance" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetTotalBalanceArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(TOTALBALANCE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return (tr.com.mkk.ksp.common.message.v0005.TLAmountType)target;
                    }
                }
                
                /**
                 * Returns number of "TotalBalance" element
                 */
                public int sizeOfTotalBalanceArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(TOTALBALANCE$2);
                    }
                }
                
                /**
                 * Sets array of all "TotalBalance" element
                 */
                public void setTotalBalanceArray(java.math.BigDecimal[] totalBalanceArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(totalBalanceArray, TOTALBALANCE$2);
                    }
                }
                
                /**
                 * Sets ith "TotalBalance" element
                 */
                public void setTotalBalanceArray(int i, java.math.BigDecimal totalBalance)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALBALANCE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.setBigDecimalValue(totalBalance);
                    }
                }
                
                /**
                 * Sets (as xml) array of all "TotalBalance" element
                 */
                public void xsetTotalBalanceArray(tr.com.mkk.ksp.common.message.v0005.TLAmountType[]totalBalanceArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(totalBalanceArray, TOTALBALANCE$2);
                    }
                }
                
                /**
                 * Sets (as xml) ith "TotalBalance" element
                 */
                public void xsetTotalBalanceArray(int i, tr.com.mkk.ksp.common.message.v0005.TLAmountType totalBalance)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().find_element_user(TOTALBALANCE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(totalBalance);
                    }
                }
                
                /**
                 * Inserts the value as the ith "TotalBalance" element
                 */
                public void insertTotalBalance(int i, java.math.BigDecimal totalBalance)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = 
                        (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(TOTALBALANCE$2, i);
                      target.setBigDecimalValue(totalBalance);
                    }
                }
                
                /**
                 * Appends the value as the last "TotalBalance" element
                 */
                public void addTotalBalance(java.math.BigDecimal totalBalance)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALBALANCE$2);
                      target.setBigDecimalValue(totalBalance);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "TotalBalance" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TLAmountType insertNewTotalBalance(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().insert_element_user(TOTALBALANCE$2, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "TotalBalance" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TLAmountType addNewTotalBalance()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TLAmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TLAmountType)get_store().add_element_user(TOTALBALANCE$2);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "TotalBalance" element
                 */
                public void removeTotalBalance(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(TOTALBALANCE$2, i);
                    }
                }
                
                /**
                 * Gets array of all "Currency" elements
                 */
                public java.lang.String[] getCurrencyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(CURRENCY$4, targetList);
                      java.lang.String[] result = new java.lang.String[targetList.size()];
                      for (int i = 0, len = targetList.size() ; i < len ; i++)
                          result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
                      return result;
                    }
                }
                
                /**
                 * Gets ith "Currency" element
                 */
                public java.lang.String getCurrencyArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) array of all "Currency" elements
                 */
                public tr.com.mkk.ksp.common.message.v0005.CurrencyCode[] xgetCurrencyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(CURRENCY$4, targetList);
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode[] result = new tr.com.mkk.ksp.common.message.v0005.CurrencyCode[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets (as xml) ith "Currency" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrencyArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)target;
                    }
                }
                
                /**
                 * Returns number of "Currency" element
                 */
                public int sizeOfCurrencyArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CURRENCY$4);
                    }
                }
                
                /**
                 * Sets array of all "Currency" element
                 */
                public void setCurrencyArray(java.lang.String[] currencyArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(currencyArray, CURRENCY$4);
                    }
                }
                
                /**
                 * Sets ith "Currency" element
                 */
                public void setCurrencyArray(int i, java.lang.String currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.setStringValue(currency);
                    }
                }
                
                /**
                 * Sets (as xml) array of all "Currency" element
                 */
                public void xsetCurrencyArray(tr.com.mkk.ksp.common.message.v0005.CurrencyCode[]currencyArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(currencyArray, CURRENCY$4);
                    }
                }
                
                /**
                 * Sets (as xml) ith "Currency" element
                 */
                public void xsetCurrencyArray(int i, tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCY$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(currency);
                    }
                }
                
                /**
                 * Inserts the value as the ith "Currency" element
                 */
                public void insertCurrency(int i, java.lang.String currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = 
                        (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(CURRENCY$4, i);
                      target.setStringValue(currency);
                    }
                }
                
                /**
                 * Appends the value as the last "Currency" element
                 */
                public void addCurrency(java.lang.String currency)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCY$4);
                      target.setStringValue(currency);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "Currency" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CurrencyCode insertNewCurrency(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().insert_element_user(CURRENCY$4, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "Currency" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CurrencyCode addNewCurrency()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().add_element_user(CURRENCY$4);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "Currency" element
                 */
                public void removeCurrency(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CURRENCY$4, i);
                    }
                }
                
                /**
                 * Gets array of all "BalanceDate" elements
                 */
                public java.lang.String[] getBalanceDateArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(BALANCEDATE$6, targetList);
                      java.lang.String[] result = new java.lang.String[targetList.size()];
                      for (int i = 0, len = targetList.size() ; i < len ; i++)
                          result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
                      return result;
                    }
                }
                
                /**
                 * Gets ith "BalanceDate" element
                 */
                public java.lang.String getBalanceDateArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCEDATE$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) array of all "BalanceDate" elements
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType[] xgetBalanceDateArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(BALANCEDATE$6, targetList);
                      tr.com.mkk.ksp.common.message.v0005.DateType[] result = new tr.com.mkk.ksp.common.message.v0005.DateType[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets (as xml) ith "BalanceDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetBalanceDateArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BALANCEDATE$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return (tr.com.mkk.ksp.common.message.v0005.DateType)target;
                    }
                }
                
                /**
                 * Returns number of "BalanceDate" element
                 */
                public int sizeOfBalanceDateArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(BALANCEDATE$6);
                    }
                }
                
                /**
                 * Sets array of all "BalanceDate" element
                 */
                public void setBalanceDateArray(java.lang.String[] balanceDateArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(balanceDateArray, BALANCEDATE$6);
                    }
                }
                
                /**
                 * Sets ith "BalanceDate" element
                 */
                public void setBalanceDateArray(int i, java.lang.String balanceDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCEDATE$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.setStringValue(balanceDate);
                    }
                }
                
                /**
                 * Sets (as xml) array of all "BalanceDate" element
                 */
                public void xsetBalanceDateArray(tr.com.mkk.ksp.common.message.v0005.DateType[]balanceDateArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(balanceDateArray, BALANCEDATE$6);
                    }
                }
                
                /**
                 * Sets (as xml) ith "BalanceDate" element
                 */
                public void xsetBalanceDateArray(int i, tr.com.mkk.ksp.common.message.v0005.DateType balanceDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(BALANCEDATE$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(balanceDate);
                    }
                }
                
                /**
                 * Inserts the value as the ith "BalanceDate" element
                 */
                public void insertBalanceDate(int i, java.lang.String balanceDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = 
                        (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(BALANCEDATE$6, i);
                      target.setStringValue(balanceDate);
                    }
                }
                
                /**
                 * Appends the value as the last "BalanceDate" element
                 */
                public void addBalanceDate(java.lang.String balanceDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BALANCEDATE$6);
                      target.setStringValue(balanceDate);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "BalanceDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType insertNewBalanceDate(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().insert_element_user(BALANCEDATE$6, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "BalanceDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType addNewBalanceDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(BALANCEDATE$6);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "BalanceDate" element
                 */
                public void removeBalanceDate(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(BALANCEDATE$6, i);
                    }
                }
                
                /**
                 * Gets array of all "BalanceTime" elements
                 */
                public java.lang.String[] getBalanceTimeArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(BALANCETIME$8, targetList);
                      java.lang.String[] result = new java.lang.String[targetList.size()];
                      for (int i = 0, len = targetList.size() ; i < len ; i++)
                          result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
                      return result;
                    }
                }
                
                /**
                 * Gets ith "BalanceTime" element
                 */
                public java.lang.String getBalanceTimeArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCETIME$8, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) array of all "BalanceTime" elements
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType[] xgetBalanceTimeArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(BALANCETIME$8, targetList);
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType[] result = new tr.com.mkk.ksp.common.message.v0005.DateTimeType[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets (as xml) ith "BalanceTime" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetBalanceTimeArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(BALANCETIME$8, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return (tr.com.mkk.ksp.common.message.v0005.DateTimeType)target;
                    }
                }
                
                /**
                 * Returns number of "BalanceTime" element
                 */
                public int sizeOfBalanceTimeArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(BALANCETIME$8);
                    }
                }
                
                /**
                 * Sets array of all "BalanceTime" element
                 */
                public void setBalanceTimeArray(java.lang.String[] balanceTimeArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(balanceTimeArray, BALANCETIME$8);
                    }
                }
                
                /**
                 * Sets ith "BalanceTime" element
                 */
                public void setBalanceTimeArray(int i, java.lang.String balanceTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCETIME$8, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.setStringValue(balanceTime);
                    }
                }
                
                /**
                 * Sets (as xml) array of all "BalanceTime" element
                 */
                public void xsetBalanceTimeArray(tr.com.mkk.ksp.common.message.v0005.DateTimeType[]balanceTimeArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(balanceTimeArray, BALANCETIME$8);
                    }
                }
                
                /**
                 * Sets (as xml) ith "BalanceTime" element
                 */
                public void xsetBalanceTimeArray(int i, tr.com.mkk.ksp.common.message.v0005.DateTimeType balanceTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(BALANCETIME$8, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(balanceTime);
                    }
                }
                
                /**
                 * Inserts the value as the ith "BalanceTime" element
                 */
                public void insertBalanceTime(int i, java.lang.String balanceTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = 
                        (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(BALANCETIME$8, i);
                      target.setStringValue(balanceTime);
                    }
                }
                
                /**
                 * Appends the value as the last "BalanceTime" element
                 */
                public void addBalanceTime(java.lang.String balanceTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BALANCETIME$8);
                      target.setStringValue(balanceTime);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "BalanceTime" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType insertNewBalanceTime(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().insert_element_user(BALANCETIME$8, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "BalanceTime" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType addNewBalanceTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(BALANCETIME$8);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "BalanceTime" element
                 */
                public void removeBalanceTime(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(BALANCETIME$8, i);
                    }
                }
            }
            /**
             * An XML ConfirmNparRepaymentCashEntry(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public static class ConfirmNparRepaymentCashEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry
            {
                private static final long serialVersionUID = 1L;
                
                public ConfirmNparRepaymentCashEntryImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName EFTINQUIRYNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "EFTInquiryNo");
                private static final javax.xml.namespace.QName VALUEDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName HATAKODU$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/cash/message/cash/v0_005", "HataKodu");
                
                
                /**
                 * Gets the "EFTInquiryNo" element
                 */
                public java.math.BigDecimal getEFTInquiryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFTINQUIRYNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "EFTInquiryNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetEFTInquiryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(EFTINQUIRYNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "EFTInquiryNo" element
                 */
                public void setEFTInquiryNo(java.math.BigDecimal eftInquiryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFTINQUIRYNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EFTINQUIRYNO$0);
                      }
                      target.setBigDecimalValue(eftInquiryNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "EFTInquiryNo" element
                 */
                public void xsetEFTInquiryNo(tr.com.mkk.ksp.common.message.v0005.CRINumber eftInquiryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(EFTINQUIRYNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(EFTINQUIRYNO$0);
                      }
                      target.set(eftInquiryNo);
                    }
                }
                
                /**
                 * Gets the "ValueDate" element
                 */
                public java.lang.String getValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ValueDate" element
                 */
                public void setValueDate(java.lang.String valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$2);
                      }
                      target.setStringValue(valueDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                public void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(VALUEDATE$2);
                      }
                      target.set(valueDate);
                    }
                }
                
                /**
                 * Gets the "HataKodu" element
                 */
                public java.lang.String getHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "HataKodu" element
                 */
                public void setHataKodu(java.lang.String hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HATAKODU$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HATAKODU$4);
                      }
                      target.setStringValue(hataKodu);
                    }
                }
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                public void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_element_user(HATAKODU$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().add_element_user(HATAKODU$4);
                      }
                      target.set(hataKodu);
                    }
                }
            }
        }
    }
}
