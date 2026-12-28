/*
 * An XML document type.
 * Localname: TradeMessage
 * Namespace: http://ksp.mkk.com.tr/trade/message/AS/v0_005
 * Java type: tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.trade.message.as.v0005.impl;
/**
 * A document containing one TradeMessage(@http://ksp.mkk.com.tr/trade/message/AS/v0_005) element.
 *
 * This is a complex type.
 */
public class TradeMessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public TradeMessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRADEMESSAGE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TradeMessage");
    
    
    /**
     * Gets the "TradeMessage" element
     */
    public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage getTradeMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage target = null;
            target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage)get_store().find_element_user(TRADEMESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TradeMessage" element
     */
    public void setTradeMessage(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage tradeMessage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage target = null;
            target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage)get_store().find_element_user(TRADEMESSAGE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage)get_store().add_element_user(TRADEMESSAGE$0);
            }
            target.set(tradeMessage);
        }
    }
    
    /**
     * Appends and returns a new empty "TradeMessage" element
     */
    public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage addNewTradeMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage target = null;
            target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage)get_store().add_element_user(TRADEMESSAGE$0);
            return target;
        }
    }
    /**
     * An XML TradeMessage(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
     *
     * This is a complex type.
     */
    public static class TradeMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage
    {
        private static final long serialVersionUID = 1L;
        
        public TradeMessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName TRADEMESSAGEBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TradeMessageBody");
        
        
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
         * Gets the "TradeMessageBody" element
         */
        public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody getTradeMessageBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody target = null;
                target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody)get_store().find_element_user(TRADEMESSAGEBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "TradeMessageBody" element
         */
        public void setTradeMessageBody(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody tradeMessageBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody target = null;
                target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody)get_store().find_element_user(TRADEMESSAGEBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody)get_store().add_element_user(TRADEMESSAGEBODY$2);
                }
                target.set(tradeMessageBody);
            }
        }
        
        /**
         * Appends and returns a new empty "TradeMessageBody" element
         */
        public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody addNewTradeMessageBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody target = null;
                target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody)get_store().add_element_user(TRADEMESSAGEBODY$2);
                return target;
            }
        }
        /**
         * An XML TradeMessageBody(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
         *
         * This is a complex type.
         */
        public static class TradeMessageBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody
        {
            private static final long serialVersionUID = 1L;
            
            public TradeMessageBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName CUSTODIANTRADE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "CustodianTrade");
            private static final javax.xml.namespace.QName CONFIRMTRADEINSTRUCTIONORDER$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "ConfirmTradeInstructionOrder");
            private static final javax.xml.namespace.QName IICIAUTOTRANSFER$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "IICIAutoTransfer");
            private static final javax.xml.namespace.QName TRADENETCORRECTIONCSV$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TradeNetCorrectionCSV");
            private static final javax.xml.namespace.QName POOLTODEFAULT$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "PoolToDefault");
            private static final javax.xml.namespace.QName RETURNDEBITCLEARING$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "ReturnDebitClearing");
            private static final javax.xml.namespace.QName TRADENETCSV$12 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TradeNetCSV");
            private static final javax.xml.namespace.QName CREDITDISTRIBUTION$14 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "CreditDistribution");
            private static final javax.xml.namespace.QName CREDITDISTRIBUTIONCSV$16 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "CreditDistributionCSV");
            private static final javax.xml.namespace.QName VIPACCOUNTCONTROL$18 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "VIPAccountControl");
            private static final javax.xml.namespace.QName OSBAREFUND$20 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "OSBARefund");
            
            
            /**
             * Gets the "CustodianTrade" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade getCustodianTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade)get_store().find_element_user(CUSTODIANTRADE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CustodianTrade" element
             */
            public boolean isSetCustodianTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CUSTODIANTRADE$0) != 0;
                }
            }
            
            /**
             * Sets the "CustodianTrade" element
             */
            public void setCustodianTrade(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade custodianTrade)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade)get_store().find_element_user(CUSTODIANTRADE$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade)get_store().add_element_user(CUSTODIANTRADE$0);
                    }
                    target.set(custodianTrade);
                }
            }
            
            /**
             * Appends and returns a new empty "CustodianTrade" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade addNewCustodianTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade)get_store().add_element_user(CUSTODIANTRADE$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "CustodianTrade" element
             */
            public void unsetCustodianTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CUSTODIANTRADE$0, 0);
                }
            }
            
            /**
             * Gets array of all "ConfirmTradeInstructionOrder" elements
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder[] getConfirmTradeInstructionOrderArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(CONFIRMTRADEINSTRUCTIONORDER$2, targetList);
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder[] result = new tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "ConfirmTradeInstructionOrder" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder getConfirmTradeInstructionOrderArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder)get_store().find_element_user(CONFIRMTRADEINSTRUCTIONORDER$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "ConfirmTradeInstructionOrder" element
             */
            public int sizeOfConfirmTradeInstructionOrderArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONFIRMTRADEINSTRUCTIONORDER$2);
                }
            }
            
            /**
             * Sets array of all "ConfirmTradeInstructionOrder" element
             */
            public void setConfirmTradeInstructionOrderArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder[] confirmTradeInstructionOrderArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(confirmTradeInstructionOrderArray, CONFIRMTRADEINSTRUCTIONORDER$2);
                }
            }
            
            /**
             * Sets ith "ConfirmTradeInstructionOrder" element
             */
            public void setConfirmTradeInstructionOrderArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder confirmTradeInstructionOrder)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder)get_store().find_element_user(CONFIRMTRADEINSTRUCTIONORDER$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(confirmTradeInstructionOrder);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ConfirmTradeInstructionOrder" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder insertNewConfirmTradeInstructionOrder(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder)get_store().insert_element_user(CONFIRMTRADEINSTRUCTIONORDER$2, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ConfirmTradeInstructionOrder" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder addNewConfirmTradeInstructionOrder()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder)get_store().add_element_user(CONFIRMTRADEINSTRUCTIONORDER$2);
                    return target;
                }
            }
            
            /**
             * Removes the ith "ConfirmTradeInstructionOrder" element
             */
            public void removeConfirmTradeInstructionOrder(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONFIRMTRADEINSTRUCTIONORDER$2, i);
                }
            }
            
            /**
             * Gets the "IICIAutoTransfer" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer getIICIAutoTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer)get_store().find_element_user(IICIAUTOTRANSFER$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "IICIAutoTransfer" element
             */
            public boolean isSetIICIAutoTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(IICIAUTOTRANSFER$4) != 0;
                }
            }
            
            /**
             * Sets the "IICIAutoTransfer" element
             */
            public void setIICIAutoTransfer(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer iiciAutoTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer)get_store().find_element_user(IICIAUTOTRANSFER$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer)get_store().add_element_user(IICIAUTOTRANSFER$4);
                    }
                    target.set(iiciAutoTransfer);
                }
            }
            
            /**
             * Appends and returns a new empty "IICIAutoTransfer" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer addNewIICIAutoTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer)get_store().add_element_user(IICIAUTOTRANSFER$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "IICIAutoTransfer" element
             */
            public void unsetIICIAutoTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(IICIAUTOTRANSFER$4, 0);
                }
            }
            
            /**
             * Gets the "TradeNetCorrectionCSV" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV getTradeNetCorrectionCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV)get_store().find_element_user(TRADENETCORRECTIONCSV$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "TradeNetCorrectionCSV" element
             */
            public boolean isSetTradeNetCorrectionCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(TRADENETCORRECTIONCSV$6) != 0;
                }
            }
            
            /**
             * Sets the "TradeNetCorrectionCSV" element
             */
            public void setTradeNetCorrectionCSV(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV tradeNetCorrectionCSV)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV)get_store().find_element_user(TRADENETCORRECTIONCSV$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV)get_store().add_element_user(TRADENETCORRECTIONCSV$6);
                    }
                    target.set(tradeNetCorrectionCSV);
                }
            }
            
            /**
             * Appends and returns a new empty "TradeNetCorrectionCSV" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV addNewTradeNetCorrectionCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV)get_store().add_element_user(TRADENETCORRECTIONCSV$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "TradeNetCorrectionCSV" element
             */
            public void unsetTradeNetCorrectionCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(TRADENETCORRECTIONCSV$6, 0);
                }
            }
            
            /**
             * Gets the "PoolToDefault" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault getPoolToDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault)get_store().find_element_user(POOLTODEFAULT$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "PoolToDefault" element
             */
            public boolean isSetPoolToDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(POOLTODEFAULT$8) != 0;
                }
            }
            
            /**
             * Sets the "PoolToDefault" element
             */
            public void setPoolToDefault(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault poolToDefault)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault)get_store().find_element_user(POOLTODEFAULT$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault)get_store().add_element_user(POOLTODEFAULT$8);
                    }
                    target.set(poolToDefault);
                }
            }
            
            /**
             * Appends and returns a new empty "PoolToDefault" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault addNewPoolToDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault)get_store().add_element_user(POOLTODEFAULT$8);
                    return target;
                }
            }
            
            /**
             * Unsets the "PoolToDefault" element
             */
            public void unsetPoolToDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(POOLTODEFAULT$8, 0);
                }
            }
            
            /**
             * Gets the "ReturnDebitClearing" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing getReturnDebitClearing()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing)get_store().find_element_user(RETURNDEBITCLEARING$10, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ReturnDebitClearing" element
             */
            public boolean isSetReturnDebitClearing()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(RETURNDEBITCLEARING$10) != 0;
                }
            }
            
            /**
             * Sets the "ReturnDebitClearing" element
             */
            public void setReturnDebitClearing(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing returnDebitClearing)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing)get_store().find_element_user(RETURNDEBITCLEARING$10, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing)get_store().add_element_user(RETURNDEBITCLEARING$10);
                    }
                    target.set(returnDebitClearing);
                }
            }
            
            /**
             * Appends and returns a new empty "ReturnDebitClearing" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing addNewReturnDebitClearing()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing)get_store().add_element_user(RETURNDEBITCLEARING$10);
                    return target;
                }
            }
            
            /**
             * Unsets the "ReturnDebitClearing" element
             */
            public void unsetReturnDebitClearing()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(RETURNDEBITCLEARING$10, 0);
                }
            }
            
            /**
             * Gets the "TradeNetCSV" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV getTradeNetCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV)get_store().find_element_user(TRADENETCSV$12, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "TradeNetCSV" element
             */
            public boolean isSetTradeNetCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(TRADENETCSV$12) != 0;
                }
            }
            
            /**
             * Sets the "TradeNetCSV" element
             */
            public void setTradeNetCSV(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV tradeNetCSV)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV)get_store().find_element_user(TRADENETCSV$12, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV)get_store().add_element_user(TRADENETCSV$12);
                    }
                    target.set(tradeNetCSV);
                }
            }
            
            /**
             * Appends and returns a new empty "TradeNetCSV" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV addNewTradeNetCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV)get_store().add_element_user(TRADENETCSV$12);
                    return target;
                }
            }
            
            /**
             * Unsets the "TradeNetCSV" element
             */
            public void unsetTradeNetCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(TRADENETCSV$12, 0);
                }
            }
            
            /**
             * Gets the "CreditDistribution" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution getCreditDistribution()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution)get_store().find_element_user(CREDITDISTRIBUTION$14, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CreditDistribution" element
             */
            public boolean isSetCreditDistribution()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CREDITDISTRIBUTION$14) != 0;
                }
            }
            
            /**
             * Sets the "CreditDistribution" element
             */
            public void setCreditDistribution(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution creditDistribution)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution)get_store().find_element_user(CREDITDISTRIBUTION$14, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution)get_store().add_element_user(CREDITDISTRIBUTION$14);
                    }
                    target.set(creditDistribution);
                }
            }
            
            /**
             * Appends and returns a new empty "CreditDistribution" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution addNewCreditDistribution()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution)get_store().add_element_user(CREDITDISTRIBUTION$14);
                    return target;
                }
            }
            
            /**
             * Unsets the "CreditDistribution" element
             */
            public void unsetCreditDistribution()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CREDITDISTRIBUTION$14, 0);
                }
            }
            
            /**
             * Gets the "CreditDistributionCSV" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV getCreditDistributionCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV)get_store().find_element_user(CREDITDISTRIBUTIONCSV$16, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CreditDistributionCSV" element
             */
            public boolean isSetCreditDistributionCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CREDITDISTRIBUTIONCSV$16) != 0;
                }
            }
            
            /**
             * Sets the "CreditDistributionCSV" element
             */
            public void setCreditDistributionCSV(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV creditDistributionCSV)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV)get_store().find_element_user(CREDITDISTRIBUTIONCSV$16, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV)get_store().add_element_user(CREDITDISTRIBUTIONCSV$16);
                    }
                    target.set(creditDistributionCSV);
                }
            }
            
            /**
             * Appends and returns a new empty "CreditDistributionCSV" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV addNewCreditDistributionCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV)get_store().add_element_user(CREDITDISTRIBUTIONCSV$16);
                    return target;
                }
            }
            
            /**
             * Unsets the "CreditDistributionCSV" element
             */
            public void unsetCreditDistributionCSV()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CREDITDISTRIBUTIONCSV$16, 0);
                }
            }
            
            /**
             * Gets the "VIPAccountControl" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl getVIPAccountControl()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl)get_store().find_element_user(VIPACCOUNTCONTROL$18, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "VIPAccountControl" element
             */
            public boolean isSetVIPAccountControl()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(VIPACCOUNTCONTROL$18) != 0;
                }
            }
            
            /**
             * Sets the "VIPAccountControl" element
             */
            public void setVIPAccountControl(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl vipAccountControl)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl)get_store().find_element_user(VIPACCOUNTCONTROL$18, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl)get_store().add_element_user(VIPACCOUNTCONTROL$18);
                    }
                    target.set(vipAccountControl);
                }
            }
            
            /**
             * Appends and returns a new empty "VIPAccountControl" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl addNewVIPAccountControl()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl)get_store().add_element_user(VIPACCOUNTCONTROL$18);
                    return target;
                }
            }
            
            /**
             * Unsets the "VIPAccountControl" element
             */
            public void unsetVIPAccountControl()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(VIPACCOUNTCONTROL$18, 0);
                }
            }
            
            /**
             * Gets array of all "OSBARefund" elements
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund[] getOSBARefundArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(OSBAREFUND$20, targetList);
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund[] result = new tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "OSBARefund" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund getOSBARefundArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund)get_store().find_element_user(OSBAREFUND$20, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "OSBARefund" element
             */
            public int sizeOfOSBARefundArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(OSBAREFUND$20);
                }
            }
            
            /**
             * Sets array of all "OSBARefund" element
             */
            public void setOSBARefundArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund[] osbaRefundArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(osbaRefundArray, OSBAREFUND$20);
                }
            }
            
            /**
             * Sets ith "OSBARefund" element
             */
            public void setOSBARefundArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund osbaRefund)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund)get_store().find_element_user(OSBAREFUND$20, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(osbaRefund);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "OSBARefund" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund insertNewOSBARefund(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund)get_store().insert_element_user(OSBAREFUND$20, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "OSBARefund" element
             */
            public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund addNewOSBARefund()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund target = null;
                    target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund)get_store().add_element_user(OSBAREFUND$20);
                    return target;
                }
            }
            
            /**
             * Removes the ith "OSBARefund" element
             */
            public void removeOSBARefund(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(OSBAREFUND$20, i);
                }
            }
            /**
             * An XML CustodianTrade(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class CustodianTradeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade
            {
                private static final long serialVersionUID = 1L;
                
                public CustodianTradeImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SETTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SettDate");
                private static final javax.xml.namespace.QName INTINSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "IntInstCode");
                private static final javax.xml.namespace.QName INVSACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName MIC$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName RELATEDMSGID$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "RelatedMsgId");
                private static final javax.xml.namespace.QName TRADEORDER$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TradeOrder");
                
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$0);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$0);
                      }
                      target.set(settDate);
                    }
                }
                
                /**
                 * Gets the "IntInstCode" element
                 */
                public java.lang.String getIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IntInstCode" element
                 */
                public void setIntInstCode(java.lang.String intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$2);
                      }
                      target.setStringValue(intInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                public void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$2);
                      }
                      target.set(intInstCode);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, 0);
                      return target;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$4);
                      }
                      target.set(invsAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$6);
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
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$10);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "RelatedMsgId" element
                 */
                public java.math.BigInteger getRelatedMsgId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$12, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$12, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "RelatedMsgId" element
                 */
                public boolean isSetRelatedMsgId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(RELATEDMSGID$12) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$12);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$12);
                      }
                      target.set(relatedMsgId);
                    }
                }
                
                /**
                 * Unsets the "RelatedMsgId" element
                 */
                public void unsetRelatedMsgId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(RELATEDMSGID$12, 0);
                    }
                }
                
                /**
                 * Gets array of all "TradeOrder" elements
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder[] getTradeOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(TRADEORDER$14, targetList);
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder[] result = new tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "TradeOrder" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder getTradeOrderArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder)get_store().find_element_user(TRADEORDER$14, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "TradeOrder" element
                 */
                public int sizeOfTradeOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(TRADEORDER$14);
                    }
                }
                
                /**
                 * Sets array of all "TradeOrder" element
                 */
                public void setTradeOrderArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder[] tradeOrderArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(tradeOrderArray, TRADEORDER$14);
                    }
                }
                
                /**
                 * Sets ith "TradeOrder" element
                 */
                public void setTradeOrderArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder tradeOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder)get_store().find_element_user(TRADEORDER$14, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(tradeOrder);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "TradeOrder" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder insertNewTradeOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder)get_store().insert_element_user(TRADEORDER$14, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "TradeOrder" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder addNewTradeOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder)get_store().add_element_user(TRADEORDER$14);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "TradeOrder" element
                 */
                public void removeTradeOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(TRADEORDER$14, i);
                    }
                }
                /**
                 * An XML TradeOrder(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class TradeOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public TradeOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName CSDMBRCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "CsdMbrCode");
                    private static final javax.xml.namespace.QName DEBITORCREDIT$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "DebitOrCredit");
                    private static final javax.xml.namespace.QName AMOUNT$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "Amount");
                    
                    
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
                     * Gets the "CsdMbrCode" element
                     */
                    public java.lang.String getCsdMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDMBRCODE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdMbrCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDMBRCODE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdMbrCode" element
                     */
                    public void setCsdMbrCode(java.lang.String csdMbrCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDMBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDMBRCODE$2);
                        }
                        target.setStringValue(csdMbrCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdMbrCode" element
                     */
                    public void xsetCsdMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdMbrCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDMBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CSDMBRCODE$2);
                        }
                        target.set(csdMbrCode);
                      }
                    }
                    
                    /**
                     * Gets the "DebitOrCredit" element
                     */
                    public java.lang.String getDebitOrCredit()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITORCREDIT$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "DebitOrCredit" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit xgetDebitOrCredit()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit)get_store().find_element_user(DEBITORCREDIT$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "DebitOrCredit" element
                     */
                    public void setDebitOrCredit(java.lang.String debitOrCredit)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITORCREDIT$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITORCREDIT$4);
                        }
                        target.setStringValue(debitOrCredit);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "DebitOrCredit" element
                     */
                    public void xsetDebitOrCredit(tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit debitOrCredit)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit)get_store().find_element_user(DEBITORCREDIT$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit)get_store().add_element_user(DEBITORCREDIT$4);
                        }
                        target.set(debitOrCredit);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$6);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$6);
                        }
                        target.set(amount);
                      }
                    }
                }
            }
            /**
             * An XML ConfirmTradeInstructionOrder(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class ConfirmTradeInstructionOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder
            {
                private static final long serialVersionUID = 1L;
                
                public ConfirmTradeInstructionOrderImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INSTRUCTIONID$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "InstructionId");
                private static final javax.xml.namespace.QName INSTRUCTIONSEQNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "InstructionSeqNo");
                
                
                /**
                 * Gets the "InstructionId" element
                 */
                public java.math.BigDecimal getInstructionId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRUCTIONID$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InstructionId" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.InstructionId xgetInstructionId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InstructionId target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InstructionId)get_store().find_element_user(INSTRUCTIONID$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InstructionId" element
                 */
                public void setInstructionId(java.math.BigDecimal instructionId)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRUCTIONID$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTRUCTIONID$0);
                      }
                      target.setBigDecimalValue(instructionId);
                    }
                }
                
                /**
                 * Sets (as xml) the "InstructionId" element
                 */
                public void xsetInstructionId(tr.com.mkk.ksp.common.message.v0005.InstructionId instructionId)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InstructionId target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InstructionId)get_store().find_element_user(INSTRUCTIONID$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.InstructionId)get_store().add_element_user(INSTRUCTIONID$0);
                      }
                      target.set(instructionId);
                    }
                }
                
                /**
                 * Gets the "InstructionSeqNo" element
                 */
                public java.math.BigDecimal getInstructionSeqNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRUCTIONSEQNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InstructionSeqNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetInstructionSeqNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(INSTRUCTIONSEQNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InstructionSeqNo" element
                 */
                public void setInstructionSeqNo(java.math.BigDecimal instructionSeqNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRUCTIONSEQNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTRUCTIONSEQNO$2);
                      }
                      target.setBigDecimalValue(instructionSeqNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InstructionSeqNo" element
                 */
                public void xsetInstructionSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber instructionSeqNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(INSTRUCTIONSEQNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(INSTRUCTIONSEQNO$2);
                      }
                      target.set(instructionSeqNo);
                    }
                }
            }
            /**
             * An XML IICIAutoTransfer(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class IICIAutoTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public IICIAutoTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MBRCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "MbrCode");
                private static final javax.xml.namespace.QName FORMBRCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "ForMbrCode");
                private static final javax.xml.namespace.QName IICIACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "IICIAccNo");
                private static final javax.xml.namespace.QName AUTOMATICTRANSFER$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "AutomaticTransfer");
                
                
                /**
                 * Gets the "MbrCode" element
                 */
                public java.lang.String getMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MbrCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MbrCode" element
                 */
                public void setMbrCode(java.lang.String mbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MBRCODE$0);
                      }
                      target.setStringValue(mbrCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "MbrCode" element
                 */
                public void xsetMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode mbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MBRCODE$0);
                      }
                      target.set(mbrCode);
                    }
                }
                
                /**
                 * Gets the "ForMbrCode" element
                 */
                public java.lang.String getForMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMBRCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ForMbrCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMBRCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ForMbrCode" element
                 */
                public void setForMbrCode(java.lang.String forMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMBRCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMBRCODE$2);
                      }
                      target.setStringValue(forMbrCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "ForMbrCode" element
                 */
                public void xsetForMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(FORMBRCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(FORMBRCODE$2);
                      }
                      target.set(forMbrCode);
                    }
                }
                
                /**
                 * Gets the "IICIAccNo" element
                 */
                public java.lang.String getIICIAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IICIACCNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IICIAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetIICIAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(IICIACCNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IICIAccNo" element
                 */
                public void setIICIAccNo(java.lang.String iiciAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IICIACCNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IICIACCNO$4);
                      }
                      target.setStringValue(iiciAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "IICIAccNo" element
                 */
                public void xsetIICIAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber iiciAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(IICIACCNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(IICIACCNO$4);
                      }
                      target.set(iiciAccNo);
                    }
                }
                
                /**
                 * Gets the "AutomaticTransfer" element
                 */
                public java.lang.String getAutomaticTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOMATICTRANSFER$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "AutomaticTransfer" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.YesNo xgetAutomaticTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(AUTOMATICTRANSFER$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "AutomaticTransfer" element
                 */
                public void setAutomaticTransfer(java.lang.String automaticTransfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOMATICTRANSFER$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTOMATICTRANSFER$6);
                      }
                      target.setStringValue(automaticTransfer);
                    }
                }
                
                /**
                 * Sets (as xml) the "AutomaticTransfer" element
                 */
                public void xsetAutomaticTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo automaticTransfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(AUTOMATICTRANSFER$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(AUTOMATICTRANSFER$6);
                      }
                      target.set(automaticTransfer);
                    }
                }
            }
            /**
             * An XML TradeNetCorrectionCSV(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class TradeNetCorrectionCSVImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV
            {
                private static final long serialVersionUID = 1L;
                
                public TradeNetCorrectionCSVImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SETTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SettDate");
                private static final javax.xml.namespace.QName MIC$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "MIC");
                private static final javax.xml.namespace.QName TRADECSVCORRECTIONSECTION$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TradeCSVCorrectionSection");
                
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$0);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$0);
                      }
                      target.set(settDate);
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
                 * Gets the "TradeCSVCorrectionSection" element
                 */
                public java.lang.String getTradeCSVCorrectionSection()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADECSVCORRECTIONSECTION$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TradeCSVCorrectionSection" element
                 */
                public org.apache.xmlbeans.XmlString xgetTradeCSVCorrectionSection()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRADECSVCORRECTIONSECTION$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TradeCSVCorrectionSection" element
                 */
                public void setTradeCSVCorrectionSection(java.lang.String tradeCSVCorrectionSection)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADECSVCORRECTIONSECTION$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRADECSVCORRECTIONSECTION$4);
                      }
                      target.setStringValue(tradeCSVCorrectionSection);
                    }
                }
                
                /**
                 * Sets (as xml) the "TradeCSVCorrectionSection" element
                 */
                public void xsetTradeCSVCorrectionSection(org.apache.xmlbeans.XmlString tradeCSVCorrectionSection)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRADECSVCORRECTIONSECTION$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRADECSVCORRECTIONSECTION$4);
                      }
                      target.set(tradeCSVCorrectionSection);
                    }
                }
            }
            /**
             * An XML PoolToDefault(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class PoolToDefaultImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault
            {
                private static final long serialVersionUID = 1L;
                
                public PoolToDefaultImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SETTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SettDate");
                private static final javax.xml.namespace.QName SENDINSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SendInstCode");
                private static final javax.xml.namespace.QName RCVINSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "RcvInstCode");
                private static final javax.xml.namespace.QName MIC$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "MIC");
                private static final javax.xml.namespace.QName TRANSFER$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "Transfer");
                private static final javax.xml.namespace.QName POOLTODEFAULTORDER$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "PoolToDefaultOrder");
                
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$0);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$0);
                      }
                      target.set(settDate);
                    }
                }
                
                /**
                 * Gets the "SendInstCode" element
                 */
                public java.lang.String getSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SendInstCode" element
                 */
                public void setSendInstCode(java.lang.String sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$2);
                      }
                      target.setStringValue(sendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SendInstCode" element
                 */
                public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$2);
                      }
                      target.set(sendInstCode);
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
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$6);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "Transfer" element
                 */
                public java.lang.String getTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFER$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Transfer" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.YesNo xgetTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(TRANSFER$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Transfer" element
                 */
                public void setTransfer(java.lang.String transfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFER$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFER$8);
                      }
                      target.setStringValue(transfer);
                    }
                }
                
                /**
                 * Sets (as xml) the "Transfer" element
                 */
                public void xsetTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo transfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(TRANSFER$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(TRANSFER$8);
                      }
                      target.set(transfer);
                    }
                }
                
                /**
                 * Gets array of all "PoolToDefaultOrder" elements
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder[] getPoolToDefaultOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(POOLTODEFAULTORDER$10, targetList);
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder[] result = new tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "PoolToDefaultOrder" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder getPoolToDefaultOrderArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder)get_store().find_element_user(POOLTODEFAULTORDER$10, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "PoolToDefaultOrder" element
                 */
                public int sizeOfPoolToDefaultOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(POOLTODEFAULTORDER$10);
                    }
                }
                
                /**
                 * Sets array of all "PoolToDefaultOrder" element
                 */
                public void setPoolToDefaultOrderArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder[] poolToDefaultOrderArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(poolToDefaultOrderArray, POOLTODEFAULTORDER$10);
                    }
                }
                
                /**
                 * Sets ith "PoolToDefaultOrder" element
                 */
                public void setPoolToDefaultOrderArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder poolToDefaultOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder)get_store().find_element_user(POOLTODEFAULTORDER$10, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(poolToDefaultOrder);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "PoolToDefaultOrder" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder insertNewPoolToDefaultOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder)get_store().insert_element_user(POOLTODEFAULTORDER$10, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "PoolToDefaultOrder" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder addNewPoolToDefaultOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder)get_store().add_element_user(POOLTODEFAULTORDER$10);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "PoolToDefaultOrder" element
                 */
                public void removePoolToDefaultOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(POOLTODEFAULTORDER$10, i);
                    }
                }
                /**
                 * An XML PoolToDefaultOrder(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class PoolToDefaultOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public PoolToDefaultOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName ISIN$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName AMOUNT$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "Amount");
                    
                    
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
                     * Gets the "ISIN" element
                     */
                    public java.lang.String getISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$2, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$2);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$4, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$4, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$4);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$4);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$6);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$6);
                        }
                        target.set(amount);
                      }
                    }
                }
            }
            /**
             * An XML ReturnDebitClearing(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class ReturnDebitClearingImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing
            {
                private static final long serialVersionUID = 1L;
                
                public ReturnDebitClearingImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SENDINSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SendInstCode");
                private static final javax.xml.namespace.QName SETTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SettDate");
                private static final javax.xml.namespace.QName MIC$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "MIC");
                private static final javax.xml.namespace.QName RETURNDEBITCLEARINGDETAILS$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "ReturnDebitClearingDetails");
                
                
                /**
                 * Gets the "SendInstCode" element
                 */
                public java.lang.String getSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SendInstCode" element
                 */
                public void setSendInstCode(java.lang.String sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$0);
                      }
                      target.setStringValue(sendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SendInstCode" element
                 */
                public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$0);
                      }
                      target.set(sendInstCode);
                    }
                }
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$2);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$2);
                      }
                      target.set(settDate);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$4);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets array of all "ReturnDebitClearingDetails" elements
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails[] getReturnDebitClearingDetailsArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(RETURNDEBITCLEARINGDETAILS$6, targetList);
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails[] result = new tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "ReturnDebitClearingDetails" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails getReturnDebitClearingDetailsArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails)get_store().find_element_user(RETURNDEBITCLEARINGDETAILS$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "ReturnDebitClearingDetails" element
                 */
                public int sizeOfReturnDebitClearingDetailsArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(RETURNDEBITCLEARINGDETAILS$6);
                    }
                }
                
                /**
                 * Sets array of all "ReturnDebitClearingDetails" element
                 */
                public void setReturnDebitClearingDetailsArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails[] returnDebitClearingDetailsArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(returnDebitClearingDetailsArray, RETURNDEBITCLEARINGDETAILS$6);
                    }
                }
                
                /**
                 * Sets ith "ReturnDebitClearingDetails" element
                 */
                public void setReturnDebitClearingDetailsArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails returnDebitClearingDetails)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails)get_store().find_element_user(RETURNDEBITCLEARINGDETAILS$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(returnDebitClearingDetails);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ReturnDebitClearingDetails" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails insertNewReturnDebitClearingDetails(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails)get_store().insert_element_user(RETURNDEBITCLEARINGDETAILS$6, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ReturnDebitClearingDetails" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails addNewReturnDebitClearingDetails()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails)get_store().add_element_user(RETURNDEBITCLEARINGDETAILS$6);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "ReturnDebitClearingDetails" element
                 */
                public void removeReturnDebitClearingDetails(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(RETURNDEBITCLEARINGDETAILS$6, i);
                    }
                }
                /**
                 * An XML ReturnDebitClearingDetails(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ReturnDebitClearingDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ReturnDebitClearingDetailsImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName RCVINSTCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "RcvInstCode");
                    private static final javax.xml.namespace.QName ISIN$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName TRANSFERAMOUNT$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TransferAmount");
                    
                    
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
                     * Gets the "RcvInstCode" element
                     */
                    public java.lang.String getRcvInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$2, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$2);
                        }
                        target.set(rcvInstCode);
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
                     * Gets the "TransferAmount" element
                     */
                    public java.math.BigDecimal getTransferAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERAMOUNT$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "TransferAmount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetTransferAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TRANSFERAMOUNT$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "TransferAmount" element
                     */
                    public void setTransferAmount(java.math.BigDecimal transferAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERAMOUNT$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERAMOUNT$8);
                        }
                        target.setBigDecimalValue(transferAmount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "TransferAmount" element
                     */
                    public void xsetTransferAmount(tr.com.mkk.ksp.common.message.v0005.AmountType transferAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TRANSFERAMOUNT$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(TRANSFERAMOUNT$8);
                        }
                        target.set(transferAmount);
                      }
                    }
                }
            }
            /**
             * An XML TradeNetCSV(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class TradeNetCSVImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV
            {
                private static final long serialVersionUID = 1L;
                
                public TradeNetCSVImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SETTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SettDate");
                private static final javax.xml.namespace.QName TOTINTINST$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TotIntInst");
                private static final javax.xml.namespace.QName TOTSEC$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TotSec");
                private static final javax.xml.namespace.QName TOTSECCREDIT$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TotSecCredit");
                private static final javax.xml.namespace.QName TOTSECCREDITAMOUNT$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TotSecCreditAmount");
                private static final javax.xml.namespace.QName TOTSECDEBIT$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TotSecDebit");
                private static final javax.xml.namespace.QName TOTSECDEBITAMOUNT$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TotSecDebitAmount");
                private static final javax.xml.namespace.QName TOTINVSACCNUMBER$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TotInvsAccNumber");
                private static final javax.xml.namespace.QName TOTRECNUMBER$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TotRecNumber");
                private static final javax.xml.namespace.QName MIC$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "MIC");
                private static final javax.xml.namespace.QName TRADECSVSECTION$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TradeCSVSection");
                
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$0);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$0);
                      }
                      target.set(settDate);
                    }
                }
                
                /**
                 * Gets the "TotIntInst" element
                 */
                public java.math.BigDecimal getTotIntInst()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTINTINST$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TotIntInst" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotIntInst()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTINTINST$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TotIntInst" element
                 */
                public void setTotIntInst(java.math.BigDecimal totIntInst)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTINTINST$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTINTINST$2);
                      }
                      target.setBigDecimalValue(totIntInst);
                    }
                }
                
                /**
                 * Sets (as xml) the "TotIntInst" element
                 */
                public void xsetTotIntInst(tr.com.mkk.ksp.common.message.v0005.CRINumber totIntInst)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTINTINST$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TOTINTINST$2);
                      }
                      target.set(totIntInst);
                    }
                }
                
                /**
                 * Gets the "TotSec" element
                 */
                public java.math.BigDecimal getTotSec()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSEC$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TotSec" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotSec()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTSEC$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TotSec" element
                 */
                public void setTotSec(java.math.BigDecimal totSec)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSEC$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTSEC$4);
                      }
                      target.setBigDecimalValue(totSec);
                    }
                }
                
                /**
                 * Sets (as xml) the "TotSec" element
                 */
                public void xsetTotSec(tr.com.mkk.ksp.common.message.v0005.CRINumber totSec)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTSEC$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TOTSEC$4);
                      }
                      target.set(totSec);
                    }
                }
                
                /**
                 * Gets the "TotSecCredit" element
                 */
                public java.math.BigDecimal getTotSecCredit()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSECCREDIT$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TotSecCredit" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotSecCredit()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTSECCREDIT$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TotSecCredit" element
                 */
                public void setTotSecCredit(java.math.BigDecimal totSecCredit)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSECCREDIT$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTSECCREDIT$6);
                      }
                      target.setBigDecimalValue(totSecCredit);
                    }
                }
                
                /**
                 * Sets (as xml) the "TotSecCredit" element
                 */
                public void xsetTotSecCredit(tr.com.mkk.ksp.common.message.v0005.CRINumber totSecCredit)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTSECCREDIT$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TOTSECCREDIT$6);
                      }
                      target.set(totSecCredit);
                    }
                }
                
                /**
                 * Gets the "TotSecCreditAmount" element
                 */
                public java.math.BigDecimal getTotSecCreditAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSECCREDITAMOUNT$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TotSecCreditAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetTotSecCreditAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TOTSECCREDITAMOUNT$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TotSecCreditAmount" element
                 */
                public void setTotSecCreditAmount(java.math.BigDecimal totSecCreditAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSECCREDITAMOUNT$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTSECCREDITAMOUNT$8);
                      }
                      target.setBigDecimalValue(totSecCreditAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "TotSecCreditAmount" element
                 */
                public void xsetTotSecCreditAmount(tr.com.mkk.ksp.common.message.v0005.AmountType totSecCreditAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TOTSECCREDITAMOUNT$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(TOTSECCREDITAMOUNT$8);
                      }
                      target.set(totSecCreditAmount);
                    }
                }
                
                /**
                 * Gets the "TotSecDebit" element
                 */
                public java.math.BigDecimal getTotSecDebit()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSECDEBIT$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TotSecDebit" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotSecDebit()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTSECDEBIT$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TotSecDebit" element
                 */
                public void setTotSecDebit(java.math.BigDecimal totSecDebit)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSECDEBIT$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTSECDEBIT$10);
                      }
                      target.setBigDecimalValue(totSecDebit);
                    }
                }
                
                /**
                 * Sets (as xml) the "TotSecDebit" element
                 */
                public void xsetTotSecDebit(tr.com.mkk.ksp.common.message.v0005.CRINumber totSecDebit)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTSECDEBIT$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TOTSECDEBIT$10);
                      }
                      target.set(totSecDebit);
                    }
                }
                
                /**
                 * Gets the "TotSecDebitAmount" element
                 */
                public java.math.BigDecimal getTotSecDebitAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSECDEBITAMOUNT$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TotSecDebitAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetTotSecDebitAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TOTSECDEBITAMOUNT$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TotSecDebitAmount" element
                 */
                public void setTotSecDebitAmount(java.math.BigDecimal totSecDebitAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTSECDEBITAMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTSECDEBITAMOUNT$12);
                      }
                      target.setBigDecimalValue(totSecDebitAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "TotSecDebitAmount" element
                 */
                public void xsetTotSecDebitAmount(tr.com.mkk.ksp.common.message.v0005.AmountType totSecDebitAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TOTSECDEBITAMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(TOTSECDEBITAMOUNT$12);
                      }
                      target.set(totSecDebitAmount);
                    }
                }
                
                /**
                 * Gets the "TotInvsAccNumber" element
                 */
                public java.math.BigDecimal getTotInvsAccNumber()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTINVSACCNUMBER$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TotInvsAccNumber" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotInvsAccNumber()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTINVSACCNUMBER$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TotInvsAccNumber" element
                 */
                public void setTotInvsAccNumber(java.math.BigDecimal totInvsAccNumber)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTINVSACCNUMBER$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTINVSACCNUMBER$14);
                      }
                      target.setBigDecimalValue(totInvsAccNumber);
                    }
                }
                
                /**
                 * Sets (as xml) the "TotInvsAccNumber" element
                 */
                public void xsetTotInvsAccNumber(tr.com.mkk.ksp.common.message.v0005.CRINumber totInvsAccNumber)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTINVSACCNUMBER$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TOTINVSACCNUMBER$14);
                      }
                      target.set(totInvsAccNumber);
                    }
                }
                
                /**
                 * Gets the "TotRecNumber" element
                 */
                public java.math.BigDecimal getTotRecNumber()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTRECNUMBER$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TotRecNumber" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotRecNumber()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTRECNUMBER$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TotRecNumber" element
                 */
                public void setTotRecNumber(java.math.BigDecimal totRecNumber)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTRECNUMBER$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTRECNUMBER$16);
                      }
                      target.setBigDecimalValue(totRecNumber);
                    }
                }
                
                /**
                 * Sets (as xml) the "TotRecNumber" element
                 */
                public void xsetTotRecNumber(tr.com.mkk.ksp.common.message.v0005.CRINumber totRecNumber)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTRECNUMBER$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TOTRECNUMBER$16);
                      }
                      target.set(totRecNumber);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$18, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$18, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$18);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$18);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "TradeCSVSection" element
                 */
                public java.lang.String getTradeCSVSection()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADECSVSECTION$20, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TradeCSVSection" element
                 */
                public org.apache.xmlbeans.XmlString xgetTradeCSVSection()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRADECSVSECTION$20, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "TradeCSVSection" element
                 */
                public void setTradeCSVSection(java.lang.String tradeCSVSection)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADECSVSECTION$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRADECSVSECTION$20);
                      }
                      target.setStringValue(tradeCSVSection);
                    }
                }
                
                /**
                 * Sets (as xml) the "TradeCSVSection" element
                 */
                public void xsetTradeCSVSection(org.apache.xmlbeans.XmlString tradeCSVSection)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRADECSVSECTION$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRADECSVSECTION$20);
                      }
                      target.set(tradeCSVSection);
                    }
                }
            }
            /**
             * An XML CreditDistribution(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class CreditDistributionImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution
            {
                private static final long serialVersionUID = 1L;
                
                public CreditDistributionImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SENDINSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SendInstCode");
                private static final javax.xml.namespace.QName SETTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SettDate");
                private static final javax.xml.namespace.QName MIC$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "MIC");
                private static final javax.xml.namespace.QName CREDITDISTRIBUTIONDETAILS$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "CreditDistributionDetails");
                
                
                /**
                 * Gets the "SendInstCode" element
                 */
                public java.lang.String getSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SendInstCode" element
                 */
                public void setSendInstCode(java.lang.String sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$0);
                      }
                      target.setStringValue(sendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SendInstCode" element
                 */
                public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$0);
                      }
                      target.set(sendInstCode);
                    }
                }
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$2);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$2);
                      }
                      target.set(settDate);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$4);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets array of all "CreditDistributionDetails" elements
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails[] getCreditDistributionDetailsArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(CREDITDISTRIBUTIONDETAILS$6, targetList);
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails[] result = new tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "CreditDistributionDetails" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails getCreditDistributionDetailsArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails)get_store().find_element_user(CREDITDISTRIBUTIONDETAILS$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "CreditDistributionDetails" element
                 */
                public int sizeOfCreditDistributionDetailsArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CREDITDISTRIBUTIONDETAILS$6);
                    }
                }
                
                /**
                 * Sets array of all "CreditDistributionDetails" element
                 */
                public void setCreditDistributionDetailsArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails[] creditDistributionDetailsArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(creditDistributionDetailsArray, CREDITDISTRIBUTIONDETAILS$6);
                    }
                }
                
                /**
                 * Sets ith "CreditDistributionDetails" element
                 */
                public void setCreditDistributionDetailsArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails creditDistributionDetails)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails)get_store().find_element_user(CREDITDISTRIBUTIONDETAILS$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(creditDistributionDetails);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "CreditDistributionDetails" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails insertNewCreditDistributionDetails(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails)get_store().insert_element_user(CREDITDISTRIBUTIONDETAILS$6, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "CreditDistributionDetails" element
                 */
                public tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails addNewCreditDistributionDetails()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails target = null;
                      target = (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails)get_store().add_element_user(CREDITDISTRIBUTIONDETAILS$6);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "CreditDistributionDetails" element
                 */
                public void removeCreditDistributionDetails(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CREDITDISTRIBUTIONDETAILS$6, i);
                    }
                }
                /**
                 * An XML CreditDistributionDetails(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class CreditDistributionDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails
                {
                    private static final long serialVersionUID = 1L;
                    
                    public CreditDistributionDetailsImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName RCVINSTCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "RcvInstCode");
                    private static final javax.xml.namespace.QName ISIN$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName TRANSFERAMOUNT$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TransferAmount");
                    
                    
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
                     * Gets the "RcvInstCode" element
                     */
                    public java.lang.String getRcvInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$2, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$2);
                        }
                        target.set(rcvInstCode);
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
                     * Gets the "TransferAmount" element
                     */
                    public java.math.BigDecimal getTransferAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERAMOUNT$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "TransferAmount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetTransferAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TRANSFERAMOUNT$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "TransferAmount" element
                     */
                    public void setTransferAmount(java.math.BigDecimal transferAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERAMOUNT$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERAMOUNT$8);
                        }
                        target.setBigDecimalValue(transferAmount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "TransferAmount" element
                     */
                    public void xsetTransferAmount(tr.com.mkk.ksp.common.message.v0005.AmountType transferAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TRANSFERAMOUNT$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(TRANSFERAMOUNT$8);
                        }
                        target.set(transferAmount);
                      }
                    }
                }
            }
            /**
             * An XML CreditDistributionCSV(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class CreditDistributionCSVImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV
            {
                private static final long serialVersionUID = 1L;
                
                public CreditDistributionCSVImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SENDINSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SendInstCode");
                private static final javax.xml.namespace.QName SETTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SettDate");
                private static final javax.xml.namespace.QName MIC$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "MIC");
                private static final javax.xml.namespace.QName CSVDETAILS$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "CSVDetails");
                
                
                /**
                 * Gets the "SendInstCode" element
                 */
                public java.lang.String getSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SendInstCode" element
                 */
                public void setSendInstCode(java.lang.String sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$0);
                      }
                      target.setStringValue(sendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SendInstCode" element
                 */
                public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$0);
                      }
                      target.set(sendInstCode);
                    }
                }
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$2);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$2);
                      }
                      target.set(settDate);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$4);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "CSVDetails" element
                 */
                public java.lang.String getCSVDetails()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVDETAILS$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CSVDetails" element
                 */
                public org.apache.xmlbeans.XmlString xgetCSVDetails()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVDETAILS$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CSVDetails" element
                 */
                public void setCSVDetails(java.lang.String csvDetails)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVDETAILS$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSVDETAILS$6);
                      }
                      target.setStringValue(csvDetails);
                    }
                }
                
                /**
                 * Sets (as xml) the "CSVDetails" element
                 */
                public void xsetCSVDetails(org.apache.xmlbeans.XmlString csvDetails)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVDETAILS$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CSVDETAILS$6);
                      }
                      target.set(csvDetails);
                    }
                }
            }
            /**
             * An XML VIPAccountControl(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class VIPAccountControlImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl
            {
                private static final long serialVersionUID = 1L;
                
                public VIPAccountControlImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName INSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "InstCode");
                private static final javax.xml.namespace.QName INVSACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "InvsAccNo");
                
                
                /**
                 * Gets array of all "OrderSeqNo" elements
                 */
                public java.math.BigDecimal[] getOrderSeqNoArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(ORDERSEQNO$0, targetList);
                      java.math.BigDecimal[] result = new java.math.BigDecimal[targetList.size()];
                      for (int i = 0, len = targetList.size() ; i < len ; i++)
                          result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getBigDecimalValue();
                      return result;
                    }
                }
                
                /**
                 * Gets ith "OrderSeqNo" element
                 */
                public java.math.BigDecimal getOrderSeqNoArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) array of all "OrderSeqNo" elements
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber[] xgetOrderSeqNoArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(ORDERSEQNO$0, targetList);
                      tr.com.mkk.ksp.common.message.v0005.CRINumber[] result = new tr.com.mkk.ksp.common.message.v0005.CRINumber[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets (as xml) ith "OrderSeqNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNoArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return (tr.com.mkk.ksp.common.message.v0005.CRINumber)target;
                    }
                }
                
                /**
                 * Returns number of "OrderSeqNo" element
                 */
                public int sizeOfOrderSeqNoArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(ORDERSEQNO$0);
                    }
                }
                
                /**
                 * Sets array of all "OrderSeqNo" element
                 */
                public void setOrderSeqNoArray(java.math.BigDecimal[] orderSeqNoArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(orderSeqNoArray, ORDERSEQNO$0);
                    }
                }
                
                /**
                 * Sets ith "OrderSeqNo" element
                 */
                public void setOrderSeqNoArray(int i, java.math.BigDecimal orderSeqNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.setBigDecimalValue(orderSeqNo);
                    }
                }
                
                /**
                 * Sets (as xml) array of all "OrderSeqNo" element
                 */
                public void xsetOrderSeqNoArray(tr.com.mkk.ksp.common.message.v0005.CRINumber[]orderSeqNoArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(orderSeqNoArray, ORDERSEQNO$0);
                    }
                }
                
                /**
                 * Sets (as xml) ith "OrderSeqNo" element
                 */
                public void xsetOrderSeqNoArray(int i, tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(orderSeqNo);
                    }
                }
                
                /**
                 * Inserts the value as the ith "OrderSeqNo" element
                 */
                public void insertOrderSeqNo(int i, java.math.BigDecimal orderSeqNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = 
                        (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ORDERSEQNO$0, i);
                      target.setBigDecimalValue(orderSeqNo);
                    }
                }
                
                /**
                 * Appends the value as the last "OrderSeqNo" element
                 */
                public void addOrderSeqNo(java.math.BigDecimal orderSeqNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                      target.setBigDecimalValue(orderSeqNo);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "OrderSeqNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber insertNewOrderSeqNo(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().insert_element_user(ORDERSEQNO$0, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "OrderSeqNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber addNewOrderSeqNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "OrderSeqNo" element
                 */
                public void removeOrderSeqNo(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(ORDERSEQNO$0, i);
                    }
                }
                
                /**
                 * Gets array of all "InstCode" elements
                 */
                public java.lang.String[] getInstCodeArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(INSTCODE$2, targetList);
                      java.lang.String[] result = new java.lang.String[targetList.size()];
                      for (int i = 0, len = targetList.size() ; i < len ; i++)
                          result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
                      return result;
                    }
                }
                
                /**
                 * Gets ith "InstCode" element
                 */
                public java.lang.String getInstCodeArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) array of all "InstCode" elements
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode[] xgetInstCodeArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(INSTCODE$2, targetList);
                      tr.com.mkk.ksp.common.message.v0005.MemberCode[] result = new tr.com.mkk.ksp.common.message.v0005.MemberCode[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets (as xml) ith "InstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCodeArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return (tr.com.mkk.ksp.common.message.v0005.MemberCode)target;
                    }
                }
                
                /**
                 * Returns number of "InstCode" element
                 */
                public int sizeOfInstCodeArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INSTCODE$2);
                    }
                }
                
                /**
                 * Sets array of all "InstCode" element
                 */
                public void setInstCodeArray(java.lang.String[] instCodeArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(instCodeArray, INSTCODE$2);
                    }
                }
                
                /**
                 * Sets ith "InstCode" element
                 */
                public void setInstCodeArray(int i, java.lang.String instCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.setStringValue(instCode);
                    }
                }
                
                /**
                 * Sets (as xml) array of all "InstCode" element
                 */
                public void xsetInstCodeArray(tr.com.mkk.ksp.common.message.v0005.MemberCode[]instCodeArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(instCodeArray, INSTCODE$2);
                    }
                }
                
                /**
                 * Sets (as xml) ith "InstCode" element
                 */
                public void xsetInstCodeArray(int i, tr.com.mkk.ksp.common.message.v0005.MemberCode instCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(instCode);
                    }
                }
                
                /**
                 * Inserts the value as the ith "InstCode" element
                 */
                public void insertInstCode(int i, java.lang.String instCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = 
                        (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INSTCODE$2, i);
                      target.setStringValue(instCode);
                    }
                }
                
                /**
                 * Appends the value as the last "InstCode" element
                 */
                public void addInstCode(java.lang.String instCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$2);
                      target.setStringValue(instCode);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode insertNewInstCode(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().insert_element_user(INSTCODE$2, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode addNewInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$2);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "InstCode" element
                 */
                public void removeInstCode(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INSTCODE$2, i);
                    }
                }
                
                /**
                 * Gets array of all "InvsAccNo" elements
                 */
                public java.lang.String[] getInvsAccNoArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(INVSACCNO$4, targetList);
                      java.lang.String[] result = new java.lang.String[targetList.size()];
                      for (int i = 0, len = targetList.size() ; i < len ; i++)
                          result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
                      return result;
                    }
                }
                
                /**
                 * Gets ith "InvsAccNo" element
                 */
                public java.lang.String getInvsAccNoArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) array of all "InvsAccNo" elements
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber[] xgetInvsAccNoArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(INVSACCNO$4, targetList);
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber[] result = new tr.com.mkk.ksp.common.message.v0005.AccountNumber[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets (as xml) ith "InvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNoArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return (tr.com.mkk.ksp.common.message.v0005.AccountNumber)target;
                    }
                }
                
                /**
                 * Returns number of "InvsAccNo" element
                 */
                public int sizeOfInvsAccNoArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVSACCNO$4);
                    }
                }
                
                /**
                 * Sets array of all "InvsAccNo" element
                 */
                public void setInvsAccNoArray(java.lang.String[] invsAccNoArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(invsAccNoArray, INVSACCNO$4);
                    }
                }
                
                /**
                 * Sets ith "InvsAccNo" element
                 */
                public void setInvsAccNoArray(int i, java.lang.String invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.setStringValue(invsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) array of all "InvsAccNo" element
                 */
                public void xsetInvsAccNoArray(tr.com.mkk.ksp.common.message.v0005.AccountNumber[]invsAccNoArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(invsAccNoArray, INVSACCNO$4);
                    }
                }
                
                /**
                 * Sets (as xml) ith "InvsAccNo" element
                 */
                public void xsetInvsAccNoArray(int i, tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(invsAccNo);
                    }
                }
                
                /**
                 * Inserts the value as the ith "InvsAccNo" element
                 */
                public void insertInvsAccNo(int i, java.lang.String invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = 
                        (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INVSACCNO$4, i);
                      target.setStringValue(invsAccNo);
                    }
                }
                
                /**
                 * Appends the value as the last "InvsAccNo" element
                 */
                public void addInvsAccNo(java.lang.String invsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$4);
                      target.setStringValue(invsAccNo);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber insertNewInvsAccNo(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().insert_element_user(INVSACCNO$4, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber addNewInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$4);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "InvsAccNo" element
                 */
                public void removeInvsAccNo(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVSACCNO$4, i);
                    }
                }
            }
            /**
             * An XML OSBARefund(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public static class OSBARefundImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund
            {
                private static final long serialVersionUID = 1L;
                
                public OSBARefundImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName TRANSFERDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "TransferDate");
                private static final javax.xml.namespace.QName OSBAOPTYPE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "OSBAOpType");
                private static final javax.xml.namespace.QName INVESTMENTFUNDCHMBRCODE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "InvestmentFundCHMbrCode");
                private static final javax.xml.namespace.QName SENDINSTCODE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SendInstCode");
                private static final javax.xml.namespace.QName SENDINVSACCNO$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SendInvsAccNo");
                private static final javax.xml.namespace.QName SENDINVSSUBACCNO$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SendInvsSubAccNo");
                private static final javax.xml.namespace.QName RCVINSTCODE$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "RcvInstCode");
                private static final javax.xml.namespace.QName RCVINVSACCNO$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "RcvInvsAccNo");
                private static final javax.xml.namespace.QName RCVINVSSUBACCNO$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "RcvInvsSubAccNo");
                private static final javax.xml.namespace.QName ISIN$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$24 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/trade/message/AS/v0_005", "Amount");
                
                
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
                 * Gets the "TransferDate" element
                 */
                public java.lang.String getTransferDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERDATE$2, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TRANSFERDATE$2, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERDATE$2);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(TRANSFERDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(TRANSFERDATE$2);
                      }
                      target.set(transferDate);
                    }
                }
                
                /**
                 * Gets the "OSBAOpType" element
                 */
                public java.lang.String getOSBAOpType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OSBAOPTYPE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "OSBAOpType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.OSBAOpType xgetOSBAOpType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.OSBAOpType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.OSBAOpType)get_store().find_element_user(OSBAOPTYPE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "OSBAOpType" element
                 */
                public void setOSBAOpType(java.lang.String osbaOpType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OSBAOPTYPE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OSBAOPTYPE$4);
                      }
                      target.setStringValue(osbaOpType);
                    }
                }
                
                /**
                 * Sets (as xml) the "OSBAOpType" element
                 */
                public void xsetOSBAOpType(tr.com.mkk.ksp.common.message.v0005.OSBAOpType osbaOpType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.OSBAOpType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.OSBAOpType)get_store().find_element_user(OSBAOPTYPE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.OSBAOpType)get_store().add_element_user(OSBAOPTYPE$4);
                      }
                      target.set(osbaOpType);
                    }
                }
                
                /**
                 * Gets the "InvestmentFundCHMbrCode" element
                 */
                public java.lang.String getInvestmentFundCHMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvestmentFundCHMbrCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CHMemberCode xgetInvestmentFundCHMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CHMemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "InvestmentFundCHMbrCode" element
                 */
                public boolean isSetInvestmentFundCHMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVESTMENTFUNDCHMBRCODE$6) != 0;
                    }
                }
                
                /**
                 * Sets the "InvestmentFundCHMbrCode" element
                 */
                public void setInvestmentFundCHMbrCode(java.lang.String investmentFundCHMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVESTMENTFUNDCHMBRCODE$6);
                      }
                      target.setStringValue(investmentFundCHMbrCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvestmentFundCHMbrCode" element
                 */
                public void xsetInvestmentFundCHMbrCode(tr.com.mkk.ksp.common.message.v0005.CHMemberCode investmentFundCHMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CHMemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().add_element_user(INVESTMENTFUNDCHMBRCODE$6);
                      }
                      target.set(investmentFundCHMbrCode);
                    }
                }
                
                /**
                 * Unsets the "InvestmentFundCHMbrCode" element
                 */
                public void unsetInvestmentFundCHMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVESTMENTFUNDCHMBRCODE$6, 0);
                    }
                }
                
                /**
                 * Gets the "SendInstCode" element
                 */
                public java.lang.String getSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SendInstCode" element
                 */
                public void setSendInstCode(java.lang.String sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$8);
                      }
                      target.setStringValue(sendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SendInstCode" element
                 */
                public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$8);
                      }
                      target.set(sendInstCode);
                    }
                }
                
                /**
                 * Gets the "SendInvsAccNo" element
                 */
                public java.lang.String getSendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SendInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetSendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SendInvsAccNo" element
                 */
                public void setSendInvsAccNo(java.lang.String sendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSACCNO$10);
                      }
                      target.setStringValue(sendInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "SendInvsAccNo" element
                 */
                public void xsetSendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber sendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(SENDINVSACCNO$10);
                      }
                      target.set(sendInvsAccNo);
                    }
                }
                
                /**
                 * Gets the "SendInvsSubAccNo" element
                 */
                public java.lang.String getSendInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SendInvsSubAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSendInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SendInvsSubAccNo" element
                 */
                public void setSendInvsSubAccNo(java.lang.String sendInvsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSSUBACCNO$12);
                      }
                      target.setStringValue(sendInvsSubAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "SendInvsSubAccNo" element
                 */
                public void xsetSendInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode sendInvsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SENDINVSSUBACCNO$12);
                      }
                      target.set(sendInvsSubAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$14, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$14);
                      }
                      target.set(rcvInstCode);
                    }
                }
                
                /**
                 * Gets the "RcvInvsAccNo" element
                 */
                public java.lang.String getRcvInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RcvInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetRcvInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RcvInvsAccNo" element
                 */
                public void setRcvInvsAccNo(java.lang.String rcvInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSACCNO$16);
                      }
                      target.setStringValue(rcvInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RcvInvsAccNo" element
                 */
                public void xsetRcvInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber rcvInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(RCVINVSACCNO$16);
                      }
                      target.set(rcvInvsAccNo);
                    }
                }
                
                /**
                 * Gets the "RcvInvsSubAccNo" element
                 */
                public java.lang.String getRcvInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RcvInvsSubAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetRcvInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$18, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RcvInvsSubAccNo" element
                 */
                public void setRcvInvsSubAccNo(java.lang.String rcvInvsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSUBACCNO$18);
                      }
                      target.setStringValue(rcvInvsSubAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RcvInvsSubAccNo" element
                 */
                public void xsetRcvInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode rcvInvsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(RCVINVSSUBACCNO$18);
                      }
                      target.set(rcvInvsSubAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$20, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$20, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$20);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$20, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$20);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$22, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$22, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$22, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$22);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$22, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$22);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$24, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$24, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$24, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$24);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$24, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$24);
                      }
                      target.set(amount);
                    }
                }
            }
        }
    }
}
