/*
 * An XML document type.
 * Localname: LoanMessage
 * Namespace: http://ksp.mkk.com.tr/ohsp/message/OD/v0_005
 * Java type: tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.ohsp.message.od.v0005.impl;
/**
 * A document containing one LoanMessage(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005) element.
 *
 * This is a complex type.
 */
public class LoanMessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public LoanMessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANMESSAGE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LoanMessage");
    
    
    /**
     * Gets the "LoanMessage" element
     */
    public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage getLoanMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage target = null;
            target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage)get_store().find_element_user(LOANMESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "LoanMessage" element
     */
    public void setLoanMessage(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage loanMessage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage target = null;
            target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage)get_store().find_element_user(LOANMESSAGE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage)get_store().add_element_user(LOANMESSAGE$0);
            }
            target.set(loanMessage);
        }
    }
    
    /**
     * Appends and returns a new empty "LoanMessage" element
     */
    public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage addNewLoanMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage target = null;
            target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage)get_store().add_element_user(LOANMESSAGE$0);
            return target;
        }
    }
    /**
     * An XML LoanMessage(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
     *
     * This is a complex type.
     */
    public static class LoanMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage
    {
        private static final long serialVersionUID = 1L;
        
        public LoanMessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName LOANBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LoanBody");
        
        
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
         * Gets the "LoanBody" element
         */
        public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody getLoanBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody target = null;
                target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody)get_store().find_element_user(LOANBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "LoanBody" element
         */
        public void setLoanBody(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody loanBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody target = null;
                target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody)get_store().find_element_user(LOANBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody)get_store().add_element_user(LOANBODY$2);
                }
                target.set(loanBody);
            }
        }
        
        /**
         * Appends and returns a new empty "LoanBody" element
         */
        public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody addNewLoanBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody target = null;
                target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody)get_store().add_element_user(LOANBODY$2);
                return target;
            }
        }
        /**
         * An XML LoanBody(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
         *
         * This is a complex type.
         */
        public static class LoanBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody
        {
            private static final long serialVersionUID = 1L;
            
            public LoanBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName MAKECONTRACT$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MakeContract");
            private static final javax.xml.namespace.QName PREOFFER$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "PreOffer");
            private static final javax.xml.namespace.QName MAKECONTRACTCLOSE$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MakeContractClose");
            private static final javax.xml.namespace.QName PREDEMANDCONTROL$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "PreDemandControl");
            private static final javax.xml.namespace.QName CONTRACTINCREASECANCEL$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractIncreaseCancel");
            private static final javax.xml.namespace.QName CONTRACTINCREASE$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractIncrease");
            private static final javax.xml.namespace.QName PREOFFERCANCEL$12 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "PreOfferCancel");
            private static final javax.xml.namespace.QName CONTRACTCANCEL$14 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractCancel");
            private static final javax.xml.namespace.QName ACCOUNTREGISTRYINFOS$16 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "AccountRegistryInfos");
            private static final javax.xml.namespace.QName RENEWALCONTRACT$18 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "RenewalContract");
            
            
            /**
             * Gets array of all "MakeContract" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract[] getMakeContractArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(MAKECONTRACT$0, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "MakeContract" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract getMakeContractArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract)get_store().find_element_user(MAKECONTRACT$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "MakeContract" element
             */
            public int sizeOfMakeContractArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MAKECONTRACT$0);
                }
            }
            
            /**
             * Sets array of all "MakeContract" element
             */
            public void setMakeContractArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract[] makeContractArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(makeContractArray, MAKECONTRACT$0);
                }
            }
            
            /**
             * Sets ith "MakeContract" element
             */
            public void setMakeContractArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract makeContract)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract)get_store().find_element_user(MAKECONTRACT$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(makeContract);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "MakeContract" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract insertNewMakeContract(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract)get_store().insert_element_user(MAKECONTRACT$0, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "MakeContract" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract addNewMakeContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract)get_store().add_element_user(MAKECONTRACT$0);
                    return target;
                }
            }
            
            /**
             * Removes the ith "MakeContract" element
             */
            public void removeMakeContract(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MAKECONTRACT$0, i);
                }
            }
            
            /**
             * Gets array of all "PreOffer" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer[] getPreOfferArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(PREOFFER$2, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "PreOffer" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer getPreOfferArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer)get_store().find_element_user(PREOFFER$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "PreOffer" element
             */
            public int sizeOfPreOfferArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PREOFFER$2);
                }
            }
            
            /**
             * Sets array of all "PreOffer" element
             */
            public void setPreOfferArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer[] preOfferArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(preOfferArray, PREOFFER$2);
                }
            }
            
            /**
             * Sets ith "PreOffer" element
             */
            public void setPreOfferArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer preOffer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer)get_store().find_element_user(PREOFFER$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(preOffer);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "PreOffer" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer insertNewPreOffer(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer)get_store().insert_element_user(PREOFFER$2, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "PreOffer" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer addNewPreOffer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer)get_store().add_element_user(PREOFFER$2);
                    return target;
                }
            }
            
            /**
             * Removes the ith "PreOffer" element
             */
            public void removePreOffer(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PREOFFER$2, i);
                }
            }
            
            /**
             * Gets array of all "MakeContractClose" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose[] getMakeContractCloseArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(MAKECONTRACTCLOSE$4, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "MakeContractClose" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose getMakeContractCloseArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose)get_store().find_element_user(MAKECONTRACTCLOSE$4, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "MakeContractClose" element
             */
            public int sizeOfMakeContractCloseArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MAKECONTRACTCLOSE$4);
                }
            }
            
            /**
             * Sets array of all "MakeContractClose" element
             */
            public void setMakeContractCloseArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose[] makeContractCloseArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(makeContractCloseArray, MAKECONTRACTCLOSE$4);
                }
            }
            
            /**
             * Sets ith "MakeContractClose" element
             */
            public void setMakeContractCloseArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose makeContractClose)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose)get_store().find_element_user(MAKECONTRACTCLOSE$4, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(makeContractClose);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "MakeContractClose" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose insertNewMakeContractClose(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose)get_store().insert_element_user(MAKECONTRACTCLOSE$4, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "MakeContractClose" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose addNewMakeContractClose()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose)get_store().add_element_user(MAKECONTRACTCLOSE$4);
                    return target;
                }
            }
            
            /**
             * Removes the ith "MakeContractClose" element
             */
            public void removeMakeContractClose(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MAKECONTRACTCLOSE$4, i);
                }
            }
            
            /**
             * Gets array of all "PreDemandControl" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl[] getPreDemandControlArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(PREDEMANDCONTROL$6, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "PreDemandControl" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl getPreDemandControlArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl)get_store().find_element_user(PREDEMANDCONTROL$6, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "PreDemandControl" element
             */
            public int sizeOfPreDemandControlArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PREDEMANDCONTROL$6);
                }
            }
            
            /**
             * Sets array of all "PreDemandControl" element
             */
            public void setPreDemandControlArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl[] preDemandControlArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(preDemandControlArray, PREDEMANDCONTROL$6);
                }
            }
            
            /**
             * Sets ith "PreDemandControl" element
             */
            public void setPreDemandControlArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl preDemandControl)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl)get_store().find_element_user(PREDEMANDCONTROL$6, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(preDemandControl);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "PreDemandControl" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl insertNewPreDemandControl(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl)get_store().insert_element_user(PREDEMANDCONTROL$6, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "PreDemandControl" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl addNewPreDemandControl()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl)get_store().add_element_user(PREDEMANDCONTROL$6);
                    return target;
                }
            }
            
            /**
             * Removes the ith "PreDemandControl" element
             */
            public void removePreDemandControl(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PREDEMANDCONTROL$6, i);
                }
            }
            
            /**
             * Gets array of all "ContractIncreaseCancel" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel[] getContractIncreaseCancelArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(CONTRACTINCREASECANCEL$8, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "ContractIncreaseCancel" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel getContractIncreaseCancelArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel)get_store().find_element_user(CONTRACTINCREASECANCEL$8, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "ContractIncreaseCancel" element
             */
            public int sizeOfContractIncreaseCancelArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONTRACTINCREASECANCEL$8);
                }
            }
            
            /**
             * Sets array of all "ContractIncreaseCancel" element
             */
            public void setContractIncreaseCancelArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel[] contractIncreaseCancelArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(contractIncreaseCancelArray, CONTRACTINCREASECANCEL$8);
                }
            }
            
            /**
             * Sets ith "ContractIncreaseCancel" element
             */
            public void setContractIncreaseCancelArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel contractIncreaseCancel)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel)get_store().find_element_user(CONTRACTINCREASECANCEL$8, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(contractIncreaseCancel);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ContractIncreaseCancel" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel insertNewContractIncreaseCancel(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel)get_store().insert_element_user(CONTRACTINCREASECANCEL$8, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ContractIncreaseCancel" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel addNewContractIncreaseCancel()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel)get_store().add_element_user(CONTRACTINCREASECANCEL$8);
                    return target;
                }
            }
            
            /**
             * Removes the ith "ContractIncreaseCancel" element
             */
            public void removeContractIncreaseCancel(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONTRACTINCREASECANCEL$8, i);
                }
            }
            
            /**
             * Gets array of all "ContractIncrease" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease[] getContractIncreaseArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(CONTRACTINCREASE$10, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "ContractIncrease" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease getContractIncreaseArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease)get_store().find_element_user(CONTRACTINCREASE$10, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "ContractIncrease" element
             */
            public int sizeOfContractIncreaseArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONTRACTINCREASE$10);
                }
            }
            
            /**
             * Sets array of all "ContractIncrease" element
             */
            public void setContractIncreaseArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease[] contractIncreaseArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(contractIncreaseArray, CONTRACTINCREASE$10);
                }
            }
            
            /**
             * Sets ith "ContractIncrease" element
             */
            public void setContractIncreaseArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease contractIncrease)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease)get_store().find_element_user(CONTRACTINCREASE$10, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(contractIncrease);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ContractIncrease" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease insertNewContractIncrease(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease)get_store().insert_element_user(CONTRACTINCREASE$10, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ContractIncrease" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease addNewContractIncrease()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease)get_store().add_element_user(CONTRACTINCREASE$10);
                    return target;
                }
            }
            
            /**
             * Removes the ith "ContractIncrease" element
             */
            public void removeContractIncrease(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONTRACTINCREASE$10, i);
                }
            }
            
            /**
             * Gets array of all "PreOfferCancel" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel[] getPreOfferCancelArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(PREOFFERCANCEL$12, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "PreOfferCancel" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel getPreOfferCancelArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel)get_store().find_element_user(PREOFFERCANCEL$12, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "PreOfferCancel" element
             */
            public int sizeOfPreOfferCancelArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PREOFFERCANCEL$12);
                }
            }
            
            /**
             * Sets array of all "PreOfferCancel" element
             */
            public void setPreOfferCancelArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel[] preOfferCancelArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(preOfferCancelArray, PREOFFERCANCEL$12);
                }
            }
            
            /**
             * Sets ith "PreOfferCancel" element
             */
            public void setPreOfferCancelArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel preOfferCancel)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel)get_store().find_element_user(PREOFFERCANCEL$12, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(preOfferCancel);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "PreOfferCancel" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel insertNewPreOfferCancel(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel)get_store().insert_element_user(PREOFFERCANCEL$12, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "PreOfferCancel" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel addNewPreOfferCancel()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel)get_store().add_element_user(PREOFFERCANCEL$12);
                    return target;
                }
            }
            
            /**
             * Removes the ith "PreOfferCancel" element
             */
            public void removePreOfferCancel(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PREOFFERCANCEL$12, i);
                }
            }
            
            /**
             * Gets array of all "ContractCancel" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel[] getContractCancelArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(CONTRACTCANCEL$14, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "ContractCancel" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel getContractCancelArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel)get_store().find_element_user(CONTRACTCANCEL$14, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "ContractCancel" element
             */
            public int sizeOfContractCancelArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONTRACTCANCEL$14);
                }
            }
            
            /**
             * Sets array of all "ContractCancel" element
             */
            public void setContractCancelArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel[] contractCancelArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(contractCancelArray, CONTRACTCANCEL$14);
                }
            }
            
            /**
             * Sets ith "ContractCancel" element
             */
            public void setContractCancelArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel contractCancel)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel)get_store().find_element_user(CONTRACTCANCEL$14, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(contractCancel);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ContractCancel" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel insertNewContractCancel(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel)get_store().insert_element_user(CONTRACTCANCEL$14, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ContractCancel" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel addNewContractCancel()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel)get_store().add_element_user(CONTRACTCANCEL$14);
                    return target;
                }
            }
            
            /**
             * Removes the ith "ContractCancel" element
             */
            public void removeContractCancel(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONTRACTCANCEL$14, i);
                }
            }
            
            /**
             * Gets array of all "AccountRegistryInfos" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos[] getAccountRegistryInfosArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(ACCOUNTREGISTRYINFOS$16, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "AccountRegistryInfos" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos getAccountRegistryInfosArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos)get_store().find_element_user(ACCOUNTREGISTRYINFOS$16, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "AccountRegistryInfos" element
             */
            public int sizeOfAccountRegistryInfosArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(ACCOUNTREGISTRYINFOS$16);
                }
            }
            
            /**
             * Sets array of all "AccountRegistryInfos" element
             */
            public void setAccountRegistryInfosArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos[] accountRegistryInfosArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(accountRegistryInfosArray, ACCOUNTREGISTRYINFOS$16);
                }
            }
            
            /**
             * Sets ith "AccountRegistryInfos" element
             */
            public void setAccountRegistryInfosArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos accountRegistryInfos)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos)get_store().find_element_user(ACCOUNTREGISTRYINFOS$16, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(accountRegistryInfos);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "AccountRegistryInfos" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos insertNewAccountRegistryInfos(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos)get_store().insert_element_user(ACCOUNTREGISTRYINFOS$16, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "AccountRegistryInfos" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos addNewAccountRegistryInfos()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos)get_store().add_element_user(ACCOUNTREGISTRYINFOS$16);
                    return target;
                }
            }
            
            /**
             * Removes the ith "AccountRegistryInfos" element
             */
            public void removeAccountRegistryInfos(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(ACCOUNTREGISTRYINFOS$16, i);
                }
            }
            
            /**
             * Gets array of all "RenewalContract" elements
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract[] getRenewalContractArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(RENEWALCONTRACT$18, targetList);
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract[] result = new tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "RenewalContract" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract getRenewalContractArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract)get_store().find_element_user(RENEWALCONTRACT$18, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "RenewalContract" element
             */
            public int sizeOfRenewalContractArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(RENEWALCONTRACT$18);
                }
            }
            
            /**
             * Sets array of all "RenewalContract" element
             */
            public void setRenewalContractArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract[] renewalContractArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(renewalContractArray, RENEWALCONTRACT$18);
                }
            }
            
            /**
             * Sets ith "RenewalContract" element
             */
            public void setRenewalContractArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract renewalContract)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract)get_store().find_element_user(RENEWALCONTRACT$18, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(renewalContract);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "RenewalContract" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract insertNewRenewalContract(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract)get_store().insert_element_user(RENEWALCONTRACT$18, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "RenewalContract" element
             */
            public tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract addNewRenewalContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract target = null;
                    target = (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract)get_store().add_element_user(RENEWALCONTRACT$18);
                    return target;
                }
            }
            
            /**
             * Removes the ith "RenewalContract" element
             */
            public void removeRenewalContract(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(RENEWALCONTRACT$18, i);
                }
            }
            /**
             * An XML MakeContract(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class MakeContractImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract
            {
                private static final long serialVersionUID = 1L;
                
                public MakeContractImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName ORDERTYPE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderType");
                private static final javax.xml.namespace.QName CONTRACTDATE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractDate");
                private static final javax.xml.namespace.QName CONTRACTNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractNo");
                private static final javax.xml.namespace.QName VALUEDATE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName LENDINSTCODE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInstCode");
                private static final javax.xml.namespace.QName LENDINVSACCNO$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInvsAccNo");
                private static final javax.xml.namespace.QName BORROWINSTCODE$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInstCode");
                private static final javax.xml.namespace.QName BORROWINVSACCNO$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInvsAccNo");
                private static final javax.xml.namespace.QName INVSACCTYPE$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "InvsAccType");
                private static final javax.xml.namespace.QName MIC$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$24 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$26 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "Amount");
                private static final javax.xml.namespace.QName CANCELAMOUNT$28 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "CancelAmount");
                private static final javax.xml.namespace.QName BLOCKAMOUNT$30 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BlockAmount");
                private static final javax.xml.namespace.QName MATURITYDATE$32 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MaturityDate");
                private static final javax.xml.namespace.QName COMMISSIONRATIO$34 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "CommissionRatio");
                
                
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
                 * Gets the "OrderType" element
                 */
                public java.lang.String getOrderType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERTYPE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "OrderType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.OrderType xgetOrderType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.OrderType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.OrderType)get_store().find_element_user(ORDERTYPE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "OrderType" element
                 */
                public void setOrderType(java.lang.String orderType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERTYPE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERTYPE$2);
                      }
                      target.setStringValue(orderType);
                    }
                }
                
                /**
                 * Sets (as xml) the "OrderType" element
                 */
                public void xsetOrderType(tr.com.mkk.ksp.common.message.v0005.OrderType orderType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.OrderType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.OrderType)get_store().find_element_user(ORDERTYPE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.OrderType)get_store().add_element_user(ORDERTYPE$2);
                      }
                      target.set(orderType);
                    }
                }
                
                /**
                 * Gets the "ContractDate" element
                 */
                public java.lang.String getContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "ContractDate" element
                 */
                public boolean isSetContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CONTRACTDATE$4) != 0;
                    }
                }
                
                /**
                 * Sets the "ContractDate" element
                 */
                public void setContractDate(java.lang.String contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTDATE$4);
                      }
                      target.setStringValue(contractDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                public void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(CONTRACTDATE$4);
                      }
                      target.set(contractDate);
                    }
                }
                
                /**
                 * Unsets the "ContractDate" element
                 */
                public void unsetContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CONTRACTDATE$4, 0);
                    }
                }
                
                /**
                 * Gets the "ContractNo" element
                 */
                public java.math.BigDecimal getContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "ContractNo" element
                 */
                public boolean isSetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CONTRACTNO$6) != 0;
                    }
                }
                
                /**
                 * Sets the "ContractNo" element
                 */
                public void setContractNo(java.math.BigDecimal contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTNO$6);
                      }
                      target.setBigDecimalValue(contractNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                public void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(CONTRACTNO$6);
                      }
                      target.set(contractNo);
                    }
                }
                
                /**
                 * Unsets the "ContractNo" element
                 */
                public void unsetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CONTRACTNO$6, 0);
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
                 * Gets the "LendInstCode" element
                 */
                public java.lang.String getLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$10, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "LendInstCode" element
                 */
                public boolean isSetLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(LENDINSTCODE$10) != 0;
                    }
                }
                
                /**
                 * Sets the "LendInstCode" element
                 */
                public void setLendInstCode(java.lang.String lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINSTCODE$10);
                      }
                      target.setStringValue(lendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                public void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(LENDINSTCODE$10);
                      }
                      target.set(lendInstCode);
                    }
                }
                
                /**
                 * Unsets the "LendInstCode" element
                 */
                public void unsetLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(LENDINSTCODE$10, 0);
                    }
                }
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                public java.lang.String getLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$12, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "LendInvsAccNo" element
                 */
                public boolean isSetLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(LENDINVSACCNO$12) != 0;
                    }
                }
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                public void setLendInvsAccNo(java.lang.String lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINVSACCNO$12);
                      }
                      target.setStringValue(lendInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                public void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(LENDINVSACCNO$12);
                      }
                      target.set(lendInvsAccNo);
                    }
                }
                
                /**
                 * Unsets the "LendInvsAccNo" element
                 */
                public void unsetLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(LENDINVSACCNO$12, 0);
                    }
                }
                
                /**
                 * Gets the "BorrowInstCode" element
                 */
                public java.lang.String getBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINSTCODE$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(BORROWINSTCODE$14, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "BorrowInstCode" element
                 */
                public boolean isSetBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(BORROWINSTCODE$14) != 0;
                    }
                }
                
                /**
                 * Sets the "BorrowInstCode" element
                 */
                public void setBorrowInstCode(java.lang.String borrowInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINSTCODE$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINSTCODE$14);
                      }
                      target.setStringValue(borrowInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInstCode" element
                 */
                public void xsetBorrowInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode borrowInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(BORROWINSTCODE$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(BORROWINSTCODE$14);
                      }
                      target.set(borrowInstCode);
                    }
                }
                
                /**
                 * Unsets the "BorrowInstCode" element
                 */
                public void unsetBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(BORROWINSTCODE$14, 0);
                    }
                }
                
                /**
                 * Gets the "BorrowInvsAccNo" element
                 */
                public java.lang.String getBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCNO$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(BORROWINVSACCNO$16, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "BorrowInvsAccNo" element
                 */
                public boolean isSetBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(BORROWINVSACCNO$16) != 0;
                    }
                }
                
                /**
                 * Sets the "BorrowInvsAccNo" element
                 */
                public void setBorrowInvsAccNo(java.lang.String borrowInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCNO$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINVSACCNO$16);
                      }
                      target.setStringValue(borrowInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInvsAccNo" element
                 */
                public void xsetBorrowInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber borrowInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(BORROWINVSACCNO$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(BORROWINVSACCNO$16);
                      }
                      target.set(borrowInvsAccNo);
                    }
                }
                
                /**
                 * Unsets the "BorrowInvsAccNo" element
                 */
                public void unsetBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(BORROWINVSACCNO$16, 0);
                    }
                }
                
                /**
                 * Gets the "InvsAccType" element
                 */
                public java.lang.String getInvsAccType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCTYPE$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsAccType" element
                 */
                public tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend xgetInvsAccType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend target = null;
                      target = (tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend)get_store().find_element_user(INVSACCTYPE$18, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "InvsAccType" element
                 */
                public boolean isSetInvsAccType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVSACCTYPE$18) != 0;
                    }
                }
                
                /**
                 * Sets the "InvsAccType" element
                 */
                public void setInvsAccType(java.lang.String invsAccType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCTYPE$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCTYPE$18);
                      }
                      target.setStringValue(invsAccType);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsAccType" element
                 */
                public void xsetInvsAccType(tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend invsAccType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend target = null;
                      target = (tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend)get_store().find_element_user(INVSACCTYPE$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend)get_store().add_element_user(INVSACCTYPE$18);
                      }
                      target.set(invsAccType);
                    }
                }
                
                /**
                 * Unsets the "InvsAccType" element
                 */
                public void unsetInvsAccType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVSACCTYPE$18, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$20, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$20, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$20);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$20, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$20);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$22, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$22, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$22, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$22);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$22, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$22);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$24, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$24, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$24, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$24);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$24, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$24);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$26, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$26, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "Amount" element
                 */
                public boolean isSetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(AMOUNT$26) != 0;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$26, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$26);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$26, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$26);
                      }
                      target.set(amount);
                    }
                }
                
                /**
                 * Unsets the "Amount" element
                 */
                public void unsetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(AMOUNT$26, 0);
                    }
                }
                
                /**
                 * Gets the "CancelAmount" element
                 */
                public java.math.BigDecimal getCancelAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CANCELAMOUNT$28, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CancelAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetCancelAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CANCELAMOUNT$28, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "CancelAmount" element
                 */
                public boolean isSetCancelAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CANCELAMOUNT$28) != 0;
                    }
                }
                
                /**
                 * Sets the "CancelAmount" element
                 */
                public void setCancelAmount(java.math.BigDecimal cancelAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CANCELAMOUNT$28, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CANCELAMOUNT$28);
                      }
                      target.setBigDecimalValue(cancelAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "CancelAmount" element
                 */
                public void xsetCancelAmount(tr.com.mkk.ksp.common.message.v0005.AmountType cancelAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CANCELAMOUNT$28, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(CANCELAMOUNT$28);
                      }
                      target.set(cancelAmount);
                    }
                }
                
                /**
                 * Unsets the "CancelAmount" element
                 */
                public void unsetCancelAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CANCELAMOUNT$28, 0);
                    }
                }
                
                /**
                 * Gets the "BlockAmount" element
                 */
                public java.math.BigDecimal getBlockAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAMOUNT$30, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BlockAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetBlockAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(BLOCKAMOUNT$30, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "BlockAmount" element
                 */
                public boolean isSetBlockAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(BLOCKAMOUNT$30) != 0;
                    }
                }
                
                /**
                 * Sets the "BlockAmount" element
                 */
                public void setBlockAmount(java.math.BigDecimal blockAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLOCKAMOUNT$30, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLOCKAMOUNT$30);
                      }
                      target.setBigDecimalValue(blockAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "BlockAmount" element
                 */
                public void xsetBlockAmount(tr.com.mkk.ksp.common.message.v0005.AmountType blockAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(BLOCKAMOUNT$30, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(BLOCKAMOUNT$30);
                      }
                      target.set(blockAmount);
                    }
                }
                
                /**
                 * Unsets the "BlockAmount" element
                 */
                public void unsetBlockAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(BLOCKAMOUNT$30, 0);
                    }
                }
                
                /**
                 * Gets the "MaturityDate" element
                 */
                public java.lang.String getMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDATE$32, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MaturityDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITYDATE$32, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MaturityDate" element
                 */
                public boolean isSetMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MATURITYDATE$32) != 0;
                    }
                }
                
                /**
                 * Sets the "MaturityDate" element
                 */
                public void setMaturityDate(java.lang.String maturityDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDATE$32, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATURITYDATE$32);
                      }
                      target.setStringValue(maturityDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "MaturityDate" element
                 */
                public void xsetMaturityDate(tr.com.mkk.ksp.common.message.v0005.DateType maturityDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITYDATE$32, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(MATURITYDATE$32);
                      }
                      target.set(maturityDate);
                    }
                }
                
                /**
                 * Unsets the "MaturityDate" element
                 */
                public void unsetMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MATURITYDATE$32, 0);
                    }
                }
                
                /**
                 * Gets the "CommissionRatio" element
                 */
                public java.math.BigDecimal getCommissionRatio()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATIO$34, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CommissionRatio" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ContractRatioType xgetCommissionRatio()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ContractRatioType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ContractRatioType)get_store().find_element_user(COMMISSIONRATIO$34, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "CommissionRatio" element
                 */
                public boolean isSetCommissionRatio()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(COMMISSIONRATIO$34) != 0;
                    }
                }
                
                /**
                 * Sets the "CommissionRatio" element
                 */
                public void setCommissionRatio(java.math.BigDecimal commissionRatio)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATIO$34, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONRATIO$34);
                      }
                      target.setBigDecimalValue(commissionRatio);
                    }
                }
                
                /**
                 * Sets (as xml) the "CommissionRatio" element
                 */
                public void xsetCommissionRatio(tr.com.mkk.ksp.common.message.v0005.ContractRatioType commissionRatio)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ContractRatioType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ContractRatioType)get_store().find_element_user(COMMISSIONRATIO$34, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ContractRatioType)get_store().add_element_user(COMMISSIONRATIO$34);
                      }
                      target.set(commissionRatio);
                    }
                }
                
                /**
                 * Unsets the "CommissionRatio" element
                 */
                public void unsetCommissionRatio()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(COMMISSIONRATIO$34, 0);
                    }
                }
            }
            /**
             * An XML PreOffer(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class PreOfferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer
            {
                private static final long serialVersionUID = 1L;
                
                public PreOfferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName VALUEDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName LENDINSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInstCode");
                private static final javax.xml.namespace.QName LENDINVSACCNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInvsAccNo");
                private static final javax.xml.namespace.QName LENDINVSACCTYPE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInvsAccType");
                private static final javax.xml.namespace.QName MIC$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "Amount");
                private static final javax.xml.namespace.QName MATURITYDATE$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MaturityDate");
                
                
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
                 * Gets the "LendInstCode" element
                 */
                public java.lang.String getLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LendInstCode" element
                 */
                public void setLendInstCode(java.lang.String lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINSTCODE$4);
                      }
                      target.setStringValue(lendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                public void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(LENDINSTCODE$4);
                      }
                      target.set(lendInstCode);
                    }
                }
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                public java.lang.String getLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                public void setLendInvsAccNo(java.lang.String lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINVSACCNO$6);
                      }
                      target.setStringValue(lendInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                public void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(LENDINVSACCNO$6);
                      }
                      target.set(lendInvsAccNo);
                    }
                }
                
                /**
                 * Gets the "LendInvsAccType" element
                 */
                public java.lang.String getLendInvsAccType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCTYPE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInvsAccType" element
                 */
                public tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend xgetLendInvsAccType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend target = null;
                      target = (tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend)get_store().find_element_user(LENDINVSACCTYPE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LendInvsAccType" element
                 */
                public void setLendInvsAccType(java.lang.String lendInvsAccType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCTYPE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINVSACCTYPE$8);
                      }
                      target.setStringValue(lendInvsAccType);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInvsAccType" element
                 */
                public void xsetLendInvsAccType(tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend lendInvsAccType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend target = null;
                      target = (tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend)get_store().find_element_user(LENDINVSACCTYPE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend)get_store().add_element_user(LENDINVSACCTYPE$8);
                      }
                      target.set(lendInvsAccType);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$10);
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
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$14, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$14);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$16, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$16, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$16);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$16);
                      }
                      target.set(amount);
                    }
                }
                
                /**
                 * Gets the "MaturityDate" element
                 */
                public java.lang.String getMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDATE$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MaturityDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITYDATE$18, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MaturityDate" element
                 */
                public void setMaturityDate(java.lang.String maturityDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDATE$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATURITYDATE$18);
                      }
                      target.setStringValue(maturityDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "MaturityDate" element
                 */
                public void xsetMaturityDate(tr.com.mkk.ksp.common.message.v0005.DateType maturityDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITYDATE$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(MATURITYDATE$18);
                      }
                      target.set(maturityDate);
                    }
                }
            }
            /**
             * An XML MakeContractClose(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class MakeContractCloseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose
            {
                private static final long serialVersionUID = 1L;
                
                public MakeContractCloseImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName CONTRACTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractDate");
                private static final javax.xml.namespace.QName CONTRACTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractNo");
                private static final javax.xml.namespace.QName VALUEDATE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName BORROWINVSSUBACCCODE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInvsSubAccCode");
                private static final javax.xml.namespace.QName BORROWINSTCODE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInstCode");
                private static final javax.xml.namespace.QName BORROWINVSACCNO$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInvsAccNo");
                private static final javax.xml.namespace.QName LENDINSTCODE$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInstCode");
                private static final javax.xml.namespace.QName LENDINVSACCNO$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInvsAccNo");
                private static final javax.xml.namespace.QName MIC$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$24 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "Amount");
                private static final javax.xml.namespace.QName CLOSEINFO$26 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "CloseInfo");
                
                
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
                 * Gets the "ContractDate" element
                 */
                public java.lang.String getContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractDate" element
                 */
                public void setContractDate(java.lang.String contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTDATE$2);
                      }
                      target.setStringValue(contractDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                public void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(CONTRACTDATE$2);
                      }
                      target.set(contractDate);
                    }
                }
                
                /**
                 * Gets the "ContractNo" element
                 */
                public java.math.BigDecimal getContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractNo" element
                 */
                public void setContractNo(java.math.BigDecimal contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTNO$4);
                      }
                      target.setBigDecimalValue(contractNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                public void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(CONTRACTNO$4);
                      }
                      target.set(contractNo);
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
                 * Gets the "BorrowInvsSubAccCode" element
                 */
                public java.lang.String getBorrowInvsSubAccCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSSUBACCCODE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInvsSubAccCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetBorrowInvsSubAccCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(BORROWINVSSUBACCCODE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BorrowInvsSubAccCode" element
                 */
                public void setBorrowInvsSubAccCode(java.lang.String borrowInvsSubAccCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSSUBACCCODE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINVSSUBACCCODE$8);
                      }
                      target.setStringValue(borrowInvsSubAccCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInvsSubAccCode" element
                 */
                public void xsetBorrowInvsSubAccCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode borrowInvsSubAccCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(BORROWINVSSUBACCCODE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(BORROWINVSSUBACCCODE$8);
                      }
                      target.set(borrowInvsSubAccCode);
                    }
                }
                
                /**
                 * Gets the "BorrowInstCode" element
                 */
                public java.lang.String getBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINSTCODE$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(BORROWINSTCODE$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BorrowInstCode" element
                 */
                public void setBorrowInstCode(java.lang.String borrowInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINSTCODE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINSTCODE$10);
                      }
                      target.setStringValue(borrowInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInstCode" element
                 */
                public void xsetBorrowInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode borrowInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(BORROWINSTCODE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(BORROWINSTCODE$10);
                      }
                      target.set(borrowInstCode);
                    }
                }
                
                /**
                 * Gets the "BorrowInvsAccNo" element
                 */
                public java.lang.String getBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCNO$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(BORROWINVSACCNO$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BorrowInvsAccNo" element
                 */
                public void setBorrowInvsAccNo(java.lang.String borrowInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCNO$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINVSACCNO$12);
                      }
                      target.setStringValue(borrowInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInvsAccNo" element
                 */
                public void xsetBorrowInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber borrowInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(BORROWINVSACCNO$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(BORROWINVSACCNO$12);
                      }
                      target.set(borrowInvsAccNo);
                    }
                }
                
                /**
                 * Gets the "LendInstCode" element
                 */
                public java.lang.String getLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LendInstCode" element
                 */
                public void setLendInstCode(java.lang.String lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINSTCODE$14);
                      }
                      target.setStringValue(lendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                public void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(LENDINSTCODE$14);
                      }
                      target.set(lendInstCode);
                    }
                }
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                public java.lang.String getLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                public void setLendInvsAccNo(java.lang.String lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINVSACCNO$16);
                      }
                      target.setStringValue(lendInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                public void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(LENDINVSACCNO$16);
                      }
                      target.set(lendInvsAccNo);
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
                
                /**
                 * Gets the "CloseInfo" element
                 */
                public java.lang.String getCloseInfo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEINFO$26, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CloseInfo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.LoanCloseInfoType xgetCloseInfo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.LoanCloseInfoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.LoanCloseInfoType)get_store().find_element_user(CLOSEINFO$26, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CloseInfo" element
                 */
                public void setCloseInfo(java.lang.String closeInfo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEINFO$26, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSEINFO$26);
                      }
                      target.setStringValue(closeInfo);
                    }
                }
                
                /**
                 * Sets (as xml) the "CloseInfo" element
                 */
                public void xsetCloseInfo(tr.com.mkk.ksp.common.message.v0005.LoanCloseInfoType closeInfo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.LoanCloseInfoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.LoanCloseInfoType)get_store().find_element_user(CLOSEINFO$26, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.LoanCloseInfoType)get_store().add_element_user(CLOSEINFO$26);
                      }
                      target.set(closeInfo);
                    }
                }
            }
            /**
             * An XML PreDemandControl(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class PreDemandControlImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl
            {
                private static final long serialVersionUID = 1L;
                
                public PreDemandControlImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName VALUEDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName BORROWINSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInstCode");
                private static final javax.xml.namespace.QName BORROWINVSACCNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInvsAccNo");
                private static final javax.xml.namespace.QName BORROWINVSACCTYPE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInvsAccType");
                private static final javax.xml.namespace.QName MIC$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "SecAddDef");
                
                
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
                 * Gets the "BorrowInstCode" element
                 */
                public java.lang.String getBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINSTCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(BORROWINSTCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BorrowInstCode" element
                 */
                public void setBorrowInstCode(java.lang.String borrowInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINSTCODE$4);
                      }
                      target.setStringValue(borrowInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInstCode" element
                 */
                public void xsetBorrowInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode borrowInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(BORROWINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(BORROWINSTCODE$4);
                      }
                      target.set(borrowInstCode);
                    }
                }
                
                /**
                 * Gets the "BorrowInvsAccNo" element
                 */
                public java.lang.String getBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(BORROWINVSACCNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BorrowInvsAccNo" element
                 */
                public void setBorrowInvsAccNo(java.lang.String borrowInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINVSACCNO$6);
                      }
                      target.setStringValue(borrowInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInvsAccNo" element
                 */
                public void xsetBorrowInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber borrowInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(BORROWINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(BORROWINVSACCNO$6);
                      }
                      target.set(borrowInvsAccNo);
                    }
                }
                
                /**
                 * Gets the "BorrowInvsAccType" element
                 */
                public java.lang.String getBorrowInvsAccType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCTYPE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInvsAccType" element
                 */
                public tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend xgetBorrowInvsAccType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend target = null;
                      target = (tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend)get_store().find_element_user(BORROWINVSACCTYPE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BorrowInvsAccType" element
                 */
                public void setBorrowInvsAccType(java.lang.String borrowInvsAccType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCTYPE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINVSACCTYPE$8);
                      }
                      target.setStringValue(borrowInvsAccType);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInvsAccType" element
                 */
                public void xsetBorrowInvsAccType(tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend borrowInvsAccType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend target = null;
                      target = (tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend)get_store().find_element_user(BORROWINVSACCTYPE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend)get_store().add_element_user(BORROWINVSACCTYPE$8);
                      }
                      target.set(borrowInvsAccType);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$10);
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
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$14, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$14);
                      }
                      target.set(secAddDef);
                    }
                }
            }
            /**
             * An XML ContractIncreaseCancel(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class ContractIncreaseCancelImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel
            {
                private static final long serialVersionUID = 1L;
                
                public ContractIncreaseCancelImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName CONTRACTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractDate");
                private static final javax.xml.namespace.QName CONTRACTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractNo");
                private static final javax.xml.namespace.QName MIC$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "SecAddDef");
                
                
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
                 * Gets the "ContractDate" element
                 */
                public java.lang.String getContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractDate" element
                 */
                public void setContractDate(java.lang.String contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTDATE$2);
                      }
                      target.setStringValue(contractDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                public void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(CONTRACTDATE$2);
                      }
                      target.set(contractDate);
                    }
                }
                
                /**
                 * Gets the "ContractNo" element
                 */
                public java.math.BigDecimal getContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractNo" element
                 */
                public void setContractNo(java.math.BigDecimal contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTNO$4);
                      }
                      target.setBigDecimalValue(contractNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                public void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(CONTRACTNO$4);
                      }
                      target.set(contractNo);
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
            }
            /**
             * An XML ContractIncrease(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class ContractIncreaseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease
            {
                private static final long serialVersionUID = 1L;
                
                public ContractIncreaseImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName CONTRACTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractDate");
                private static final javax.xml.namespace.QName CONTRACTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractNo");
                private static final javax.xml.namespace.QName VALUEDATE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName LENDINSTCODE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInstCode");
                private static final javax.xml.namespace.QName LENDINVSACCNO$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInvsAccNo");
                private static final javax.xml.namespace.QName BORROWINSTCODE$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInstCode");
                private static final javax.xml.namespace.QName BORROWINVSACCNO$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "BorrowInvsAccNo");
                private static final javax.xml.namespace.QName MIC$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "Amount");
                private static final javax.xml.namespace.QName MATURITYDATE$24 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MaturityDate");
                private static final javax.xml.namespace.QName COMMISSIONRATIO$26 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "CommissionRatio");
                
                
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
                 * Gets the "ContractDate" element
                 */
                public java.lang.String getContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractDate" element
                 */
                public void setContractDate(java.lang.String contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTDATE$2);
                      }
                      target.setStringValue(contractDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                public void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(CONTRACTDATE$2);
                      }
                      target.set(contractDate);
                    }
                }
                
                /**
                 * Gets the "ContractNo" element
                 */
                public java.math.BigDecimal getContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractNo" element
                 */
                public void setContractNo(java.math.BigDecimal contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTNO$4);
                      }
                      target.setBigDecimalValue(contractNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                public void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(CONTRACTNO$4);
                      }
                      target.set(contractNo);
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
                 * Gets the "LendInstCode" element
                 */
                public java.lang.String getLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LendInstCode" element
                 */
                public void setLendInstCode(java.lang.String lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINSTCODE$8);
                      }
                      target.setStringValue(lendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                public void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(LENDINSTCODE$8);
                      }
                      target.set(lendInstCode);
                    }
                }
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                public java.lang.String getLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                public void setLendInvsAccNo(java.lang.String lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINVSACCNO$10);
                      }
                      target.setStringValue(lendInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                public void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(LENDINVSACCNO$10);
                      }
                      target.set(lendInvsAccNo);
                    }
                }
                
                /**
                 * Gets the "BorrowInstCode" element
                 */
                public java.lang.String getBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINSTCODE$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetBorrowInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(BORROWINSTCODE$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BorrowInstCode" element
                 */
                public void setBorrowInstCode(java.lang.String borrowInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINSTCODE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINSTCODE$12);
                      }
                      target.setStringValue(borrowInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInstCode" element
                 */
                public void xsetBorrowInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode borrowInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(BORROWINSTCODE$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(BORROWINSTCODE$12);
                      }
                      target.set(borrowInstCode);
                    }
                }
                
                /**
                 * Gets the "BorrowInvsAccNo" element
                 */
                public java.lang.String getBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCNO$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "BorrowInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetBorrowInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(BORROWINVSACCNO$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "BorrowInvsAccNo" element
                 */
                public void setBorrowInvsAccNo(java.lang.String borrowInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWINVSACCNO$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWINVSACCNO$14);
                      }
                      target.setStringValue(borrowInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "BorrowInvsAccNo" element
                 */
                public void xsetBorrowInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber borrowInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(BORROWINVSACCNO$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(BORROWINVSACCNO$14);
                      }
                      target.set(borrowInvsAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$16, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$16, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$16);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$16);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$18, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$18, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$18);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$18);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$20, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$20, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$20);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$20, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$20);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$22, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$22, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$22, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$22);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$22, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$22);
                      }
                      target.set(amount);
                    }
                }
                
                /**
                 * Gets the "MaturityDate" element
                 */
                public java.lang.String getMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDATE$24, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MaturityDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITYDATE$24, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MaturityDate" element
                 */
                public void setMaturityDate(java.lang.String maturityDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDATE$24, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATURITYDATE$24);
                      }
                      target.setStringValue(maturityDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "MaturityDate" element
                 */
                public void xsetMaturityDate(tr.com.mkk.ksp.common.message.v0005.DateType maturityDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITYDATE$24, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(MATURITYDATE$24);
                      }
                      target.set(maturityDate);
                    }
                }
                
                /**
                 * Gets the "CommissionRatio" element
                 */
                public java.math.BigDecimal getCommissionRatio()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATIO$26, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CommissionRatio" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ContractRatioType xgetCommissionRatio()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ContractRatioType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ContractRatioType)get_store().find_element_user(COMMISSIONRATIO$26, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CommissionRatio" element
                 */
                public void setCommissionRatio(java.math.BigDecimal commissionRatio)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATIO$26, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONRATIO$26);
                      }
                      target.setBigDecimalValue(commissionRatio);
                    }
                }
                
                /**
                 * Sets (as xml) the "CommissionRatio" element
                 */
                public void xsetCommissionRatio(tr.com.mkk.ksp.common.message.v0005.ContractRatioType commissionRatio)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ContractRatioType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ContractRatioType)get_store().find_element_user(COMMISSIONRATIO$26, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ContractRatioType)get_store().add_element_user(COMMISSIONRATIO$26);
                      }
                      target.set(commissionRatio);
                    }
                }
            }
            /**
             * An XML PreOfferCancel(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class PreOfferCancelImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel
            {
                private static final long serialVersionUID = 1L;
                
                public PreOfferCancelImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName VALUEDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName LENDINSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInstCode");
                private static final javax.xml.namespace.QName LENDINVSACCNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "LendInvsAccNo");
                private static final javax.xml.namespace.QName MIC$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "Amount");
                
                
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
                 * Gets the "LendInstCode" element
                 */
                public java.lang.String getLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LendInstCode" element
                 */
                public void setLendInstCode(java.lang.String lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINSTCODE$4);
                      }
                      target.setStringValue(lendInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                public void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(LENDINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(LENDINSTCODE$4);
                      }
                      target.set(lendInstCode);
                    }
                }
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                public java.lang.String getLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                public void setLendInvsAccNo(java.lang.String lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LENDINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LENDINVSACCNO$6);
                      }
                      target.setStringValue(lendInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                public void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(LENDINVSACCNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(LENDINVSACCNO$6);
                      }
                      target.set(lendInvsAccNo);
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
             * An XML ContractCancel(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class ContractCancelImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel
            {
                private static final long serialVersionUID = 1L;
                
                public ContractCancelImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName CONTRACTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractDate");
                private static final javax.xml.namespace.QName CONTRACTNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractNo");
                
                
                /**
                 * Gets the "ContractDate" element
                 */
                public java.lang.String getContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractDate" element
                 */
                public void setContractDate(java.lang.String contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTDATE$0);
                      }
                      target.setStringValue(contractDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                public void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CONTRACTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(CONTRACTDATE$0);
                      }
                      target.set(contractDate);
                    }
                }
                
                /**
                 * Gets the "ContractNo" element
                 */
                public java.math.BigDecimal getContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractNo" element
                 */
                public void setContractNo(java.math.BigDecimal contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTNO$2);
                      }
                      target.setBigDecimalValue(contractNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                public void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(CONTRACTNO$2);
                      }
                      target.set(contractNo);
                    }
                }
            }
            /**
             * An XML AccountRegistryInfos(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class AccountRegistryInfosImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos
            {
                private static final long serialVersionUID = 1L;
                
                public AccountRegistryInfosImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName INSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "InstCode");
                private static final javax.xml.namespace.QName INVSACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "InvsAccNo");
                
                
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
                 * Gets the "InstCode" element
                 */
                public java.lang.String getInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$2, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$2, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$2);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$2);
                      }
                      target.set(instCode);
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
            }
            /**
             * An XML RenewalContract(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public static class RenewalContractImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract
            {
                private static final long serialVersionUID = 1L;
                
                public RenewalContractImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName RENEWEDCONTRACTNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "RenewedContractNo");
                private static final javax.xml.namespace.QName RENEWEDCONTRACTDATE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "RenewedContractDate");
                private static final javax.xml.namespace.QName CONTRACTNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ContractNo");
                private static final javax.xml.namespace.QName VALUEDATE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName MATURITYDATE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "MaturityDate");
                private static final javax.xml.namespace.QName COMMISSIONRATE$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "CommissionRate");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/ohsp/message/OD/v0_005", "Amount");
                
                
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
                 * Gets the "RenewedContractNo" element
                 */
                public java.math.BigDecimal getRenewedContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RENEWEDCONTRACTNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RenewedContractNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRenewedContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RENEWEDCONTRACTNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "RenewedContractNo" element
                 */
                public boolean isSetRenewedContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(RENEWEDCONTRACTNO$2) != 0;
                    }
                }
                
                /**
                 * Sets the "RenewedContractNo" element
                 */
                public void setRenewedContractNo(java.math.BigDecimal renewedContractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RENEWEDCONTRACTNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RENEWEDCONTRACTNO$2);
                      }
                      target.setBigDecimalValue(renewedContractNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RenewedContractNo" element
                 */
                public void xsetRenewedContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber renewedContractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RENEWEDCONTRACTNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RENEWEDCONTRACTNO$2);
                      }
                      target.set(renewedContractNo);
                    }
                }
                
                /**
                 * Unsets the "RenewedContractNo" element
                 */
                public void unsetRenewedContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(RENEWEDCONTRACTNO$2, 0);
                    }
                }
                
                /**
                 * Gets the "RenewedContractDate" element
                 */
                public java.lang.String getRenewedContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RENEWEDCONTRACTDATE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RenewedContractDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetRenewedContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(RENEWEDCONTRACTDATE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "RenewedContractDate" element
                 */
                public boolean isSetRenewedContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(RENEWEDCONTRACTDATE$4) != 0;
                    }
                }
                
                /**
                 * Sets the "RenewedContractDate" element
                 */
                public void setRenewedContractDate(java.lang.String renewedContractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RENEWEDCONTRACTDATE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RENEWEDCONTRACTDATE$4);
                      }
                      target.setStringValue(renewedContractDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "RenewedContractDate" element
                 */
                public void xsetRenewedContractDate(tr.com.mkk.ksp.common.message.v0005.DateType renewedContractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(RENEWEDCONTRACTDATE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(RENEWEDCONTRACTDATE$4);
                      }
                      target.set(renewedContractDate);
                    }
                }
                
                /**
                 * Unsets the "RenewedContractDate" element
                 */
                public void unsetRenewedContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(RENEWEDCONTRACTDATE$4, 0);
                    }
                }
                
                /**
                 * Gets the "ContractNo" element
                 */
                public java.math.BigDecimal getContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "ContractNo" element
                 */
                public boolean isSetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CONTRACTNO$6) != 0;
                    }
                }
                
                /**
                 * Sets the "ContractNo" element
                 */
                public void setContractNo(java.math.BigDecimal contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTNO$6);
                      }
                      target.setBigDecimalValue(contractNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                public void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(CONTRACTNO$6);
                      }
                      target.set(contractNo);
                    }
                }
                
                /**
                 * Unsets the "ContractNo" element
                 */
                public void unsetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CONTRACTNO$6, 0);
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
                 * True if has "ValueDate" element
                 */
                public boolean isSetValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(VALUEDATE$8) != 0;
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
                 * Unsets the "ValueDate" element
                 */
                public void unsetValueDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(VALUEDATE$8, 0);
                    }
                }
                
                /**
                 * Gets the "MaturityDate" element
                 */
                public java.lang.String getMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDATE$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MaturityDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITYDATE$10, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MaturityDate" element
                 */
                public boolean isSetMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MATURITYDATE$10) != 0;
                    }
                }
                
                /**
                 * Sets the "MaturityDate" element
                 */
                public void setMaturityDate(java.lang.String maturityDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDATE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATURITYDATE$10);
                      }
                      target.setStringValue(maturityDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "MaturityDate" element
                 */
                public void xsetMaturityDate(tr.com.mkk.ksp.common.message.v0005.DateType maturityDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITYDATE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(MATURITYDATE$10);
                      }
                      target.set(maturityDate);
                    }
                }
                
                /**
                 * Unsets the "MaturityDate" element
                 */
                public void unsetMaturityDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MATURITYDATE$10, 0);
                    }
                }
                
                /**
                 * Gets the "CommissionRate" element
                 */
                public java.math.BigDecimal getCommissionRate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATE$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CommissionRate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ContractRatioType xgetCommissionRate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ContractRatioType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ContractRatioType)get_store().find_element_user(COMMISSIONRATE$12, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "CommissionRate" element
                 */
                public boolean isSetCommissionRate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(COMMISSIONRATE$12) != 0;
                    }
                }
                
                /**
                 * Sets the "CommissionRate" element
                 */
                public void setCommissionRate(java.math.BigDecimal commissionRate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONRATE$12);
                      }
                      target.setBigDecimalValue(commissionRate);
                    }
                }
                
                /**
                 * Sets (as xml) the "CommissionRate" element
                 */
                public void xsetCommissionRate(tr.com.mkk.ksp.common.message.v0005.ContractRatioType commissionRate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ContractRatioType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ContractRatioType)get_store().find_element_user(COMMISSIONRATE$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ContractRatioType)get_store().add_element_user(COMMISSIONRATE$12);
                      }
                      target.set(commissionRate);
                    }
                }
                
                /**
                 * Unsets the "CommissionRate" element
                 */
                public void unsetCommissionRate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(COMMISSIONRATE$12, 0);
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
                 * True if has "Amount" element
                 */
                public boolean isSetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(AMOUNT$14) != 0;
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
                
                /**
                 * Unsets the "Amount" element
                 */
                public void unsetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(AMOUNT$14, 0);
                    }
                }
            }
        }
    }
}
