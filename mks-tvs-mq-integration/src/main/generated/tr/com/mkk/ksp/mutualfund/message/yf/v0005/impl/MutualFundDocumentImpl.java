/*
 * An XML document type.
 * Localname: MutualFund
 * Namespace: http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005
 * Java type: tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.mutualfund.message.yf.v0005.impl;
/**
 * A document containing one MutualFund(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005) element.
 *
 * This is a complex type.
 */
public class MutualFundDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument
{
    private static final long serialVersionUID = 1L;
    
    public MutualFundDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MUTUALFUND$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MutualFund");
    
    
    /**
     * Gets the "MutualFund" element
     */
    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund getMutualFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund target = null;
            target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund)get_store().find_element_user(MUTUALFUND$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "MutualFund" element
     */
    public void setMutualFund(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund mutualFund)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund target = null;
            target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund)get_store().find_element_user(MUTUALFUND$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund)get_store().add_element_user(MUTUALFUND$0);
            }
            target.set(mutualFund);
        }
    }
    
    /**
     * Appends and returns a new empty "MutualFund" element
     */
    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund addNewMutualFund()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund target = null;
            target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund)get_store().add_element_user(MUTUALFUND$0);
            return target;
        }
    }
    /**
     * An XML MutualFund(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
     *
     * This is a complex type.
     */
    public static class MutualFundImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund
    {
        private static final long serialVersionUID = 1L;
        
        public MutualFundImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName MUTUALFUNDBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MutualFundBody");
        
        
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
         * Gets the "MutualFundBody" element
         */
        public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody getMutualFundBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody target = null;
                target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody)get_store().find_element_user(MUTUALFUNDBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "MutualFundBody" element
         */
        public void setMutualFundBody(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody mutualFundBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody target = null;
                target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody)get_store().find_element_user(MUTUALFUNDBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody)get_store().add_element_user(MUTUALFUNDBODY$2);
                }
                target.set(mutualFundBody);
            }
        }
        
        /**
         * Appends and returns a new empty "MutualFundBody" element
         */
        public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody addNewMutualFundBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody target = null;
                target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody)get_store().add_element_user(MUTUALFUNDBODY$2);
                return target;
            }
        }
        /**
         * An XML MutualFundBody(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
         *
         * This is a complex type.
         */
        public static class MutualFundBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody
        {
            private static final long serialVersionUID = 1L;
            
            public MutualFundBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName TRADE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Trade");
            private static final javax.xml.namespace.QName CSVCONTENT$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "CSVContent");
            private static final javax.xml.namespace.QName SHARE$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Share");
            private static final javax.xml.namespace.QName PARAM$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Param");
            private static final javax.xml.namespace.QName MFBLOCKAGE$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MFBlockage");
            private static final javax.xml.namespace.QName MFMAKETRADE$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MFMakeTrade");
            private static final javax.xml.namespace.QName MFACCOUNTCONTROL$12 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MFAccountControl");
            private static final javax.xml.namespace.QName TEFASMBR$14 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "TEFASMbr");
            private static final javax.xml.namespace.QName TEFASSEC$16 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "TEFASSec");
            private static final javax.xml.namespace.QName YF48$18 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "YF48");
            
            
            /**
             * Gets the "Trade" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade getTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade)get_store().find_element_user(TRADE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "Trade" element
             */
            public boolean isSetTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(TRADE$0) != 0;
                }
            }
            
            /**
             * Sets the "Trade" element
             */
            public void setTrade(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade trade)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade)get_store().find_element_user(TRADE$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade)get_store().add_element_user(TRADE$0);
                    }
                    target.set(trade);
                }
            }
            
            /**
             * Appends and returns a new empty "Trade" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade addNewTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade)get_store().add_element_user(TRADE$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "Trade" element
             */
            public void unsetTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(TRADE$0, 0);
                }
            }
            
            /**
             * Gets the "CSVContent" element
             */
            public java.lang.String getCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVCONTENT$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "CSVContent" element
             */
            public org.apache.xmlbeans.XmlString xgetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVCONTENT$2, 0);
                    return target;
                }
            }
            
            /**
             * True if has "CSVContent" element
             */
            public boolean isSetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CSVCONTENT$2) != 0;
                }
            }
            
            /**
             * Sets the "CSVContent" element
             */
            public void setCSVContent(java.lang.String csvContent)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVCONTENT$2, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSVCONTENT$2);
                    }
                    target.setStringValue(csvContent);
                }
            }
            
            /**
             * Sets (as xml) the "CSVContent" element
             */
            public void xsetCSVContent(org.apache.xmlbeans.XmlString csvContent)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVCONTENT$2, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CSVCONTENT$2);
                    }
                    target.set(csvContent);
                }
            }
            
            /**
             * Unsets the "CSVContent" element
             */
            public void unsetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CSVCONTENT$2, 0);
                }
            }
            
            /**
             * Gets the "Share" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share getShare()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share)get_store().find_element_user(SHARE$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "Share" element
             */
            public boolean isSetShare()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(SHARE$4) != 0;
                }
            }
            
            /**
             * Sets the "Share" element
             */
            public void setShare(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share share)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share)get_store().find_element_user(SHARE$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share)get_store().add_element_user(SHARE$4);
                    }
                    target.set(share);
                }
            }
            
            /**
             * Appends and returns a new empty "Share" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share addNewShare()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share)get_store().add_element_user(SHARE$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "Share" element
             */
            public void unsetShare()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(SHARE$4, 0);
                }
            }
            
            /**
             * Gets the "Param" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param getParam()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param)get_store().find_element_user(PARAM$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "Param" element
             */
            public boolean isSetParam()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PARAM$6) != 0;
                }
            }
            
            /**
             * Sets the "Param" element
             */
            public void setParam(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param param)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param)get_store().find_element_user(PARAM$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param)get_store().add_element_user(PARAM$6);
                    }
                    target.set(param);
                }
            }
            
            /**
             * Appends and returns a new empty "Param" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param addNewParam()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param)get_store().add_element_user(PARAM$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "Param" element
             */
            public void unsetParam()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PARAM$6, 0);
                }
            }
            
            /**
             * Gets array of all "MFBlockage" elements
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage[] getMFBlockageArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(MFBLOCKAGE$8, targetList);
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage[] result = new tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "MFBlockage" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage getMFBlockageArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage)get_store().find_element_user(MFBLOCKAGE$8, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "MFBlockage" element
             */
            public int sizeOfMFBlockageArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MFBLOCKAGE$8);
                }
            }
            
            /**
             * Sets array of all "MFBlockage" element
             */
            public void setMFBlockageArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage[] mfBlockageArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(mfBlockageArray, MFBLOCKAGE$8);
                }
            }
            
            /**
             * Sets ith "MFBlockage" element
             */
            public void setMFBlockageArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage mfBlockage)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage)get_store().find_element_user(MFBLOCKAGE$8, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(mfBlockage);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "MFBlockage" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage insertNewMFBlockage(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage)get_store().insert_element_user(MFBLOCKAGE$8, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "MFBlockage" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage addNewMFBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage)get_store().add_element_user(MFBLOCKAGE$8);
                    return target;
                }
            }
            
            /**
             * Removes the ith "MFBlockage" element
             */
            public void removeMFBlockage(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MFBLOCKAGE$8, i);
                }
            }
            
            /**
             * Gets the "MFMakeTrade" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade getMFMakeTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade)get_store().find_element_user(MFMAKETRADE$10, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "MFMakeTrade" element
             */
            public boolean isSetMFMakeTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MFMAKETRADE$10) != 0;
                }
            }
            
            /**
             * Sets the "MFMakeTrade" element
             */
            public void setMFMakeTrade(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade mfMakeTrade)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade)get_store().find_element_user(MFMAKETRADE$10, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade)get_store().add_element_user(MFMAKETRADE$10);
                    }
                    target.set(mfMakeTrade);
                }
            }
            
            /**
             * Appends and returns a new empty "MFMakeTrade" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade addNewMFMakeTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade)get_store().add_element_user(MFMAKETRADE$10);
                    return target;
                }
            }
            
            /**
             * Unsets the "MFMakeTrade" element
             */
            public void unsetMFMakeTrade()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MFMAKETRADE$10, 0);
                }
            }
            
            /**
             * Gets the "MFAccountControl" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl getMFAccountControl()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl)get_store().find_element_user(MFACCOUNTCONTROL$12, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "MFAccountControl" element
             */
            public boolean isSetMFAccountControl()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MFACCOUNTCONTROL$12) != 0;
                }
            }
            
            /**
             * Sets the "MFAccountControl" element
             */
            public void setMFAccountControl(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl mfAccountControl)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl)get_store().find_element_user(MFACCOUNTCONTROL$12, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl)get_store().add_element_user(MFACCOUNTCONTROL$12);
                    }
                    target.set(mfAccountControl);
                }
            }
            
            /**
             * Appends and returns a new empty "MFAccountControl" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl addNewMFAccountControl()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl)get_store().add_element_user(MFACCOUNTCONTROL$12);
                    return target;
                }
            }
            
            /**
             * Unsets the "MFAccountControl" element
             */
            public void unsetMFAccountControl()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MFACCOUNTCONTROL$12, 0);
                }
            }
            
            /**
             * Gets array of all "TEFASMbr" elements
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr[] getTEFASMbrArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(TEFASMBR$14, targetList);
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr[] result = new tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "TEFASMbr" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr getTEFASMbrArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr)get_store().find_element_user(TEFASMBR$14, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "TEFASMbr" element
             */
            public int sizeOfTEFASMbrArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(TEFASMBR$14);
                }
            }
            
            /**
             * Sets array of all "TEFASMbr" element
             */
            public void setTEFASMbrArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr[] tefasMbrArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(tefasMbrArray, TEFASMBR$14);
                }
            }
            
            /**
             * Sets ith "TEFASMbr" element
             */
            public void setTEFASMbrArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr tefasMbr)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr)get_store().find_element_user(TEFASMBR$14, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(tefasMbr);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "TEFASMbr" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr insertNewTEFASMbr(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr)get_store().insert_element_user(TEFASMBR$14, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "TEFASMbr" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr addNewTEFASMbr()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr)get_store().add_element_user(TEFASMBR$14);
                    return target;
                }
            }
            
            /**
             * Removes the ith "TEFASMbr" element
             */
            public void removeTEFASMbr(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(TEFASMBR$14, i);
                }
            }
            
            /**
             * Gets array of all "TEFASSec" elements
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec[] getTEFASSecArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(TEFASSEC$16, targetList);
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec[] result = new tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "TEFASSec" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec getTEFASSecArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec)get_store().find_element_user(TEFASSEC$16, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "TEFASSec" element
             */
            public int sizeOfTEFASSecArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(TEFASSEC$16);
                }
            }
            
            /**
             * Sets array of all "TEFASSec" element
             */
            public void setTEFASSecArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec[] tefasSecArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(tefasSecArray, TEFASSEC$16);
                }
            }
            
            /**
             * Sets ith "TEFASSec" element
             */
            public void setTEFASSecArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec tefasSec)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec)get_store().find_element_user(TEFASSEC$16, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(tefasSec);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "TEFASSec" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec insertNewTEFASSec(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec)get_store().insert_element_user(TEFASSEC$16, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "TEFASSec" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec addNewTEFASSec()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec)get_store().add_element_user(TEFASSEC$16);
                    return target;
                }
            }
            
            /**
             * Removes the ith "TEFASSec" element
             */
            public void removeTEFASSec(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(TEFASSEC$16, i);
                }
            }
            
            /**
             * Gets the "YF48" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 getYF48()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48)get_store().find_element_user(YF48$18, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "YF48" element
             */
            public boolean isSetYF48()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(YF48$18) != 0;
                }
            }
            
            /**
             * Sets the "YF48" element
             */
            public void setYF48(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 yf48)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48)get_store().find_element_user(YF48$18, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48)get_store().add_element_user(YF48$18);
                    }
                    target.set(yf48);
                }
            }
            
            /**
             * Appends and returns a new empty "YF48" element
             */
            public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 addNewYF48()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 target = null;
                    target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48)get_store().add_element_user(YF48$18);
                    return target;
                }
            }
            
            /**
             * Unsets the "YF48" element
             */
            public void unsetYF48()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(YF48$18, 0);
                }
            }
            /**
             * An XML Trade(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public static class TradeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade
            {
                private static final long serialVersionUID = 1L;
                
                public TradeImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName BATCHTRADE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "BatchTrade");
                private static final javax.xml.namespace.QName PROCESSTRADE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ProcessTrade");
                private static final javax.xml.namespace.QName TRADEBATCHTRANSFER$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "TradeBatchTransfer");
                private static final javax.xml.namespace.QName TRADEENTRY$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "TradeEntry");
                
                
                /**
                 * Gets the "BatchTrade" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade getBatchTrade()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade)get_store().find_element_user(BATCHTRADE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "BatchTrade" element
                 */
                public boolean isSetBatchTrade()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(BATCHTRADE$0) != 0;
                    }
                }
                
                /**
                 * Sets the "BatchTrade" element
                 */
                public void setBatchTrade(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade batchTrade)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade)get_store().find_element_user(BATCHTRADE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade)get_store().add_element_user(BATCHTRADE$0);
                      }
                      target.set(batchTrade);
                    }
                }
                
                /**
                 * Appends and returns a new empty "BatchTrade" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade addNewBatchTrade()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade)get_store().add_element_user(BATCHTRADE$0);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "BatchTrade" element
                 */
                public void unsetBatchTrade()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(BATCHTRADE$0, 0);
                    }
                }
                
                /**
                 * Gets array of all "ProcessTrade" elements
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade[] getProcessTradeArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(PROCESSTRADE$2, targetList);
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade[] result = new tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "ProcessTrade" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade getProcessTradeArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade)get_store().find_element_user(PROCESSTRADE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "ProcessTrade" element
                 */
                public int sizeOfProcessTradeArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(PROCESSTRADE$2);
                    }
                }
                
                /**
                 * Sets array of all "ProcessTrade" element
                 */
                public void setProcessTradeArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade[] processTradeArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(processTradeArray, PROCESSTRADE$2);
                    }
                }
                
                /**
                 * Sets ith "ProcessTrade" element
                 */
                public void setProcessTradeArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade processTrade)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade)get_store().find_element_user(PROCESSTRADE$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(processTrade);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ProcessTrade" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade insertNewProcessTrade(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade)get_store().insert_element_user(PROCESSTRADE$2, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ProcessTrade" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade addNewProcessTrade()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade)get_store().add_element_user(PROCESSTRADE$2);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "ProcessTrade" element
                 */
                public void removeProcessTrade(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(PROCESSTRADE$2, i);
                    }
                }
                
                /**
                 * Gets the "TradeBatchTransfer" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer getTradeBatchTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer)get_store().find_element_user(TRADEBATCHTRANSFER$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "TradeBatchTransfer" element
                 */
                public boolean isSetTradeBatchTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(TRADEBATCHTRANSFER$4) != 0;
                    }
                }
                
                /**
                 * Sets the "TradeBatchTransfer" element
                 */
                public void setTradeBatchTransfer(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer tradeBatchTransfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer)get_store().find_element_user(TRADEBATCHTRANSFER$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer)get_store().add_element_user(TRADEBATCHTRANSFER$4);
                      }
                      target.set(tradeBatchTransfer);
                    }
                }
                
                /**
                 * Appends and returns a new empty "TradeBatchTransfer" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer addNewTradeBatchTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer)get_store().add_element_user(TRADEBATCHTRANSFER$4);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "TradeBatchTransfer" element
                 */
                public void unsetTradeBatchTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(TRADEBATCHTRANSFER$4, 0);
                    }
                }
                
                /**
                 * Gets the "TradeEntry" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry getTradeEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry)get_store().find_element_user(TRADEENTRY$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "TradeEntry" element
                 */
                public boolean isSetTradeEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(TRADEENTRY$6) != 0;
                    }
                }
                
                /**
                 * Sets the "TradeEntry" element
                 */
                public void setTradeEntry(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry tradeEntry)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry)get_store().find_element_user(TRADEENTRY$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry)get_store().add_element_user(TRADEENTRY$6);
                      }
                      target.set(tradeEntry);
                    }
                }
                
                /**
                 * Appends and returns a new empty "TradeEntry" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry addNewTradeEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry)get_store().add_element_user(TRADEENTRY$6);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "TradeEntry" element
                 */
                public void unsetTradeEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(TRADEENTRY$6, 0);
                    }
                }
                /**
                 * An XML BatchTrade(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class BatchTradeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade
                {
                    private static final long serialVersionUID = 1L;
                    
                    public BatchTradeImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName MBRCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MbrCode");
                    private static final javax.xml.namespace.QName PROCESSDATE$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ProcessDate");
                    private static final javax.xml.namespace.QName MIC$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName INVSACCNO$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InvsAccNo");
                    private static final javax.xml.namespace.QName BUYORSELL$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "BuyOrSell");
                    private static final javax.xml.namespace.QName AMOUNT$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Amount");
                    
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    public java.lang.String getInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$0);
                        }
                        target.set(instCode);
                      }
                    }
                    
                    /**
                     * Gets the "MbrCode" element
                     */
                    public java.lang.String getMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$2, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MBRCODE$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MBRCODE$2);
                        }
                        target.set(mbrCode);
                      }
                    }
                    
                    /**
                     * Gets the "ProcessDate" element
                     */
                    public java.lang.String getProcessDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDATE$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ProcessDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetProcessDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PROCESSDATE$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ProcessDate" element
                     */
                    public void setProcessDate(java.lang.String processDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDATE$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSDATE$4);
                        }
                        target.setStringValue(processDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ProcessDate" element
                     */
                    public void xsetProcessDate(tr.com.mkk.ksp.common.message.v0005.DateType processDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PROCESSDATE$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(PROCESSDATE$4);
                        }
                        target.set(processDate);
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
                     * Gets the "InvsAccNo" element
                     */
                    public java.lang.String getInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$12, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$12, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$12);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$12);
                        }
                        target.set(invsAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "BuyOrSell" element
                     */
                    public java.lang.String getBuyOrSell()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUYORSELL$14, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "BuyOrSell" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.BuyOrSell xgetBuyOrSell()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.BuyOrSell target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.BuyOrSell)get_store().find_element_user(BUYORSELL$14, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "BuyOrSell" element
                     */
                    public void setBuyOrSell(java.lang.String buyOrSell)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUYORSELL$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUYORSELL$14);
                        }
                        target.setStringValue(buyOrSell);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "BuyOrSell" element
                     */
                    public void xsetBuyOrSell(tr.com.mkk.ksp.common.message.v0005.BuyOrSell buyOrSell)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.BuyOrSell target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.BuyOrSell)get_store().find_element_user(BUYORSELL$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.BuyOrSell)get_store().add_element_user(BUYORSELL$14);
                        }
                        target.set(buyOrSell);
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
                }
                /**
                 * An XML ProcessTrade(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ProcessTradeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ProcessTradeImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName RELATEDMSGID$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "RelatedMsgId");
                    private static final javax.xml.namespace.QName RELATEDORDERSEQNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "RelatedOrderSeqNo");
                    
                    
                    /**
                     * Gets the "RelatedMsgId" element
                     */
                    public java.math.BigInteger getRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$0, 0);
                        return target;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$0);
                        }
                        target.set(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Gets the "RelatedOrderSeqNo" element
                     */
                    public java.math.BigDecimal getRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedOrderSeqNo" element
                     */
                    public void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDORDERSEQNO$2);
                        }
                        target.setBigDecimalValue(relatedOrderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedOrderSeqNo" element
                     */
                    public void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RELATEDORDERSEQNO$2);
                        }
                        target.set(relatedOrderSeqNo);
                      }
                    }
                }
                /**
                 * An XML TradeBatchTransfer(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class TradeBatchTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer
                {
                    private static final long serialVersionUID = 1L;
                    
                    public TradeBatchTransferImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName MBRCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MbrCode");
                    private static final javax.xml.namespace.QName PROCESSDATE$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ProcessDate");
                    private static final javax.xml.namespace.QName MIC$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName TRADEBATCHBODY$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "TradeBatchBody");
                    
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    public java.lang.String getInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$0);
                        }
                        target.set(instCode);
                      }
                    }
                    
                    /**
                     * Gets the "MbrCode" element
                     */
                    public java.lang.String getMbrCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$2, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MBRCODE$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MBRCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MBRCODE$2);
                        }
                        target.set(mbrCode);
                      }
                    }
                    
                    /**
                     * Gets the "ProcessDate" element
                     */
                    public java.lang.String getProcessDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDATE$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ProcessDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetProcessDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PROCESSDATE$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ProcessDate" element
                     */
                    public void setProcessDate(java.lang.String processDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDATE$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSDATE$4);
                        }
                        target.setStringValue(processDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ProcessDate" element
                     */
                    public void xsetProcessDate(tr.com.mkk.ksp.common.message.v0005.DateType processDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PROCESSDATE$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(PROCESSDATE$4);
                        }
                        target.set(processDate);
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
                     * Gets the "TradeBatchBody" element
                     */
                    public java.lang.String getTradeBatchBody()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADEBATCHBODY$12, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "TradeBatchBody" element
                     */
                    public org.apache.xmlbeans.XmlString xgetTradeBatchBody()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.XmlString target = null;
                        target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRADEBATCHBODY$12, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "TradeBatchBody" element
                     */
                    public void setTradeBatchBody(java.lang.String tradeBatchBody)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRADEBATCHBODY$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRADEBATCHBODY$12);
                        }
                        target.setStringValue(tradeBatchBody);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "TradeBatchBody" element
                     */
                    public void xsetTradeBatchBody(org.apache.xmlbeans.XmlString tradeBatchBody)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.XmlString target = null;
                        target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRADEBATCHBODY$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRADEBATCHBODY$12);
                        }
                        target.set(tradeBatchBody);
                      }
                    }
                }
                /**
                 * An XML TradeEntry(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class TradeEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry
                {
                    private static final long serialVersionUID = 1L;
                    
                    public TradeEntryImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName TOTALRECORDS$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "TotalRecords");
                    private static final javax.xml.namespace.QName SUMAMOUNT$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SumAmount");
                    private static final javax.xml.namespace.QName TRADEENTRYORDER$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "TradeEntryOrder");
                    
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    public java.lang.String getInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$0);
                        }
                        target.set(instCode);
                      }
                    }
                    
                    /**
                     * Gets the "TotalRecords" element
                     */
                    public java.math.BigDecimal getTotalRecords()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALRECORDS$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "TotalRecords" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotalRecords()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTALRECORDS$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "TotalRecords" element
                     */
                    public void setTotalRecords(java.math.BigDecimal totalRecords)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALRECORDS$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALRECORDS$2);
                        }
                        target.setBigDecimalValue(totalRecords);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "TotalRecords" element
                     */
                    public void xsetTotalRecords(tr.com.mkk.ksp.common.message.v0005.CRINumber totalRecords)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(TOTALRECORDS$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(TOTALRECORDS$2);
                        }
                        target.set(totalRecords);
                      }
                    }
                    
                    /**
                     * Gets the "SumAmount" element
                     */
                    public java.math.BigDecimal getSumAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUMAMOUNT$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SumAmount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetSumAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(SUMAMOUNT$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SumAmount" element
                     */
                    public void setSumAmount(java.math.BigDecimal sumAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUMAMOUNT$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUMAMOUNT$4);
                        }
                        target.setBigDecimalValue(sumAmount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SumAmount" element
                     */
                    public void xsetSumAmount(tr.com.mkk.ksp.common.message.v0005.AmountType sumAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(SUMAMOUNT$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(SUMAMOUNT$4);
                        }
                        target.set(sumAmount);
                      }
                    }
                    
                    /**
                     * Gets array of all "TradeEntryOrder" elements
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder[] getTradeEntryOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(TRADEENTRYORDER$6, targetList);
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder[] result = new tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "TradeEntryOrder" element
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder getTradeEntryOrderArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder)get_store().find_element_user(TRADEENTRYORDER$6, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "TradeEntryOrder" element
                     */
                    public int sizeOfTradeEntryOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(TRADEENTRYORDER$6);
                      }
                    }
                    
                    /**
                     * Sets array of all "TradeEntryOrder" element
                     */
                    public void setTradeEntryOrderArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder[] tradeEntryOrderArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(tradeEntryOrderArray, TRADEENTRYORDER$6);
                      }
                    }
                    
                    /**
                     * Sets ith "TradeEntryOrder" element
                     */
                    public void setTradeEntryOrderArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder tradeEntryOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder)get_store().find_element_user(TRADEENTRYORDER$6, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(tradeEntryOrder);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "TradeEntryOrder" element
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder insertNewTradeEntryOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder)get_store().insert_element_user(TRADEENTRYORDER$6, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "TradeEntryOrder" element
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder addNewTradeEntryOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder)get_store().add_element_user(TRADEENTRYORDER$6);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "TradeEntryOrder" element
                     */
                    public void removeTradeEntryOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(TRADEENTRYORDER$6, i);
                      }
                    }
                    /**
                     * An XML TradeEntryOrder(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class TradeEntryOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public TradeEntryOrderImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "OrderSeqNo");
                      private static final javax.xml.namespace.QName VALUEDATE$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ValueDate");
                      private static final javax.xml.namespace.QName PROCESSDATE$4 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ProcessDate");
                      private static final javax.xml.namespace.QName INVSACCNO$6 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InvsAccNo");
                      private static final javax.xml.namespace.QName INVSSUBACCNO$8 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InvsSubAccNo");
                      private static final javax.xml.namespace.QName MIC$10 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MIC");
                      private static final javax.xml.namespace.QName ISIN$12 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                      private static final javax.xml.namespace.QName SECADDDEF$14 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SecAddDef");
                      private static final javax.xml.namespace.QName BUYORSELL$16 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "BuyOrSell");
                      private static final javax.xml.namespace.QName AMOUNT$18 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Amount");
                      private static final javax.xml.namespace.QName RELATEDMSGID$20 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "RelatedMsgId");
                      private static final javax.xml.namespace.QName RELATEDORDERSEQNO$22 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "RelatedOrderSeqNo");
                      
                      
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
                       * Gets the "ProcessDate" element
                       */
                      public java.lang.String getProcessDate()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDATE$4, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "ProcessDate" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.DateType xgetProcessDate()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PROCESSDATE$4, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "ProcessDate" element
                       */
                      public void setProcessDate(java.lang.String processDate)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDATE$4, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSDATE$4);
                          }
                          target.setStringValue(processDate);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "ProcessDate" element
                       */
                      public void xsetProcessDate(tr.com.mkk.ksp.common.message.v0005.DateType processDate)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PROCESSDATE$4, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(PROCESSDATE$4);
                          }
                          target.set(processDate);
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$6, 0);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$6, 0);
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$6, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$6);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$6, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$6);
                          }
                          target.set(invsAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "InvsSubAccNo" element
                       */
                      public java.lang.String getInvsSubAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$8, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "InvsSubAccNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetInvsSubAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$8, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "InvsSubAccNo" element
                       */
                      public void setInvsSubAccNo(java.lang.String invsSubAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$8, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSSUBACCNO$8);
                          }
                          target.setStringValue(invsSubAccNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "InvsSubAccNo" element
                       */
                      public void xsetInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode invsSubAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$8, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(INVSSUBACCNO$8);
                          }
                          target.set(invsSubAccNo);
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
                       * Gets the "BuyOrSell" element
                       */
                      public java.lang.String getBuyOrSell()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUYORSELL$16, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "BuyOrSell" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.BuyOrSell xgetBuyOrSell()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.BuyOrSell target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.BuyOrSell)get_store().find_element_user(BUYORSELL$16, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "BuyOrSell" element
                       */
                      public void setBuyOrSell(java.lang.String buyOrSell)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUYORSELL$16, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUYORSELL$16);
                          }
                          target.setStringValue(buyOrSell);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "BuyOrSell" element
                       */
                      public void xsetBuyOrSell(tr.com.mkk.ksp.common.message.v0005.BuyOrSell buyOrSell)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.BuyOrSell target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.BuyOrSell)get_store().find_element_user(BUYORSELL$16, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.BuyOrSell)get_store().add_element_user(BUYORSELL$16);
                          }
                          target.set(buyOrSell);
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$18, 0);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$18, 0);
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$18, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$18);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$18, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$18);
                          }
                          target.set(amount);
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$20, 0);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$20, 0);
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
                          return get_store().count_elements(RELATEDMSGID$20) != 0;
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$20, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$20);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$20, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$20);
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
                          get_store().remove_element(RELATEDMSGID$20, 0);
                        }
                      }
                      
                      /**
                       * Gets the "RelatedOrderSeqNo" element
                       */
                      public java.math.BigDecimal getRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$22, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "RelatedOrderSeqNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$22, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "RelatedOrderSeqNo" element
                       */
                      public boolean isSetRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(RELATEDORDERSEQNO$22) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "RelatedOrderSeqNo" element
                       */
                      public void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$22, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDORDERSEQNO$22);
                          }
                          target.setBigDecimalValue(relatedOrderSeqNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "RelatedOrderSeqNo" element
                       */
                      public void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$22, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RELATEDORDERSEQNO$22);
                          }
                          target.set(relatedOrderSeqNo);
                        }
                      }
                      
                      /**
                       * Unsets the "RelatedOrderSeqNo" element
                       */
                      public void unsetRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(RELATEDORDERSEQNO$22, 0);
                        }
                      }
                    }
                }
            }
            /**
             * An XML Share(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public static class ShareImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share
            {
                private static final long serialVersionUID = 1L;
                
                public ShareImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName DATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Date");
                private static final javax.xml.namespace.QName MIC$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Amount");
                
                
                /**
                 * Gets the "Date" element
                 */
                public java.lang.String getDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Date" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Date" element
                 */
                public void setDate(java.lang.String date)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DATE$0);
                      }
                      target.setStringValue(date);
                    }
                }
                
                /**
                 * Sets (as xml) the "Date" element
                 */
                public void xsetDate(tr.com.mkk.ksp.common.message.v0005.DateType date)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(DATE$0);
                      }
                      target.set(date);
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
            /**
             * An XML Param(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public static class ParamImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param
            {
                private static final long serialVersionUID = 1L;
                
                public ParamImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName CANCELPARAM$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "CancelParam");
                private static final javax.xml.namespace.QName NEWPARAM$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "NewParam");
                
                
                /**
                 * Gets the "CancelParam" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam getCancelParam()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam)get_store().find_element_user(CANCELPARAM$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "CancelParam" element
                 */
                public boolean isSetCancelParam()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CANCELPARAM$0) != 0;
                    }
                }
                
                /**
                 * Sets the "CancelParam" element
                 */
                public void setCancelParam(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam cancelParam)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam)get_store().find_element_user(CANCELPARAM$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam)get_store().add_element_user(CANCELPARAM$0);
                      }
                      target.set(cancelParam);
                    }
                }
                
                /**
                 * Appends and returns a new empty "CancelParam" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam addNewCancelParam()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam)get_store().add_element_user(CANCELPARAM$0);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "CancelParam" element
                 */
                public void unsetCancelParam()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CANCELPARAM$0, 0);
                    }
                }
                
                /**
                 * Gets the "NewParam" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam getNewParam()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam)get_store().find_element_user(NEWPARAM$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "NewParam" element
                 */
                public boolean isSetNewParam()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(NEWPARAM$2) != 0;
                    }
                }
                
                /**
                 * Sets the "NewParam" element
                 */
                public void setNewParam(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam newParam)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam)get_store().find_element_user(NEWPARAM$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam)get_store().add_element_user(NEWPARAM$2);
                      }
                      target.set(newParam);
                    }
                }
                
                /**
                 * Appends and returns a new empty "NewParam" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam addNewNewParam()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam)get_store().add_element_user(NEWPARAM$2);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "NewParam" element
                 */
                public void unsetNewParam()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(NEWPARAM$2, 0);
                    }
                }
                /**
                 * An XML CancelParam(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class CancelParamImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam
                {
                    private static final long serialVersionUID = 1L;
                    
                    public CancelParamImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MIC$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName MEMBER$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Member");
                    
                    
                    /**
                     * Gets the "MIC" element
                     */
                    public java.lang.String getMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$0);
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
                     * Gets array of all "Member" elements
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member[] getMemberArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(MEMBER$4, targetList);
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member[] result = new tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "Member" element
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member getMemberArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member)get_store().find_element_user(MEMBER$4, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "Member" element
                     */
                    public int sizeOfMemberArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(MEMBER$4);
                      }
                    }
                    
                    /**
                     * Sets array of all "Member" element
                     */
                    public void setMemberArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member[] memberArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(memberArray, MEMBER$4);
                      }
                    }
                    
                    /**
                     * Sets ith "Member" element
                     */
                    public void setMemberArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member member)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member)get_store().find_element_user(MEMBER$4, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(member);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "Member" element
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member insertNewMember(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member)get_store().insert_element_user(MEMBER$4, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "Member" element
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member addNewMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member)get_store().add_element_user(MEMBER$4);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "Member" element
                     */
                    public void removeMember(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(MEMBER$4, i);
                      }
                    }
                    /**
                     * An XML Member(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class MemberImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public MemberImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName MBRCODE$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MbrCode");
                      private static final javax.xml.namespace.QName NOTICETIME$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "NoticeTime");
                      
                      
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
                       * Gets the "NoticeTime" element
                       */
                      public java.lang.String getNoticeTime()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTICETIME$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "NoticeTime" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetNoticeTime()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(NOTICETIME$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "NoticeTime" element
                       */
                      public void setNoticeTime(java.lang.String noticeTime)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTICETIME$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NOTICETIME$2);
                          }
                          target.setStringValue(noticeTime);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "NoticeTime" element
                       */
                      public void xsetNoticeTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType noticeTime)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(NOTICETIME$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(NOTICETIME$2);
                          }
                          target.set(noticeTime);
                        }
                      }
                    }
                }
                /**
                 * An XML NewParam(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class NewParamImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam
                {
                    private static final long serialVersionUID = 1L;
                    
                    public NewParamImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MIC$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName NOOFDAYSFORNOTIFICATION$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "NoOfDaysForNotification");
                    private static final javax.xml.namespace.QName MEMBER$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Member");
                    
                    
                    /**
                     * Gets the "MIC" element
                     */
                    public java.lang.String getMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$0);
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
                     * Gets the "NoOfDaysForNotification" element
                     */
                    public java.math.BigDecimal getNoOfDaysForNotification()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOOFDAYSFORNOTIFICATION$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "NoOfDaysForNotification" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetNoOfDaysForNotification()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(NOOFDAYSFORNOTIFICATION$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "NoOfDaysForNotification" element
                     */
                    public void setNoOfDaysForNotification(java.math.BigDecimal noOfDaysForNotification)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOOFDAYSFORNOTIFICATION$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NOOFDAYSFORNOTIFICATION$4);
                        }
                        target.setBigDecimalValue(noOfDaysForNotification);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "NoOfDaysForNotification" element
                     */
                    public void xsetNoOfDaysForNotification(tr.com.mkk.ksp.common.message.v0005.CRINumber noOfDaysForNotification)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(NOOFDAYSFORNOTIFICATION$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(NOOFDAYSFORNOTIFICATION$4);
                        }
                        target.set(noOfDaysForNotification);
                      }
                    }
                    
                    /**
                     * Gets array of all "Member" elements
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member[] getMemberArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(MEMBER$6, targetList);
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member[] result = new tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "Member" element
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member getMemberArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member)get_store().find_element_user(MEMBER$6, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "Member" element
                     */
                    public int sizeOfMemberArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(MEMBER$6);
                      }
                    }
                    
                    /**
                     * Sets array of all "Member" element
                     */
                    public void setMemberArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member[] memberArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(memberArray, MEMBER$6);
                      }
                    }
                    
                    /**
                     * Sets ith "Member" element
                     */
                    public void setMemberArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member member)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member)get_store().find_element_user(MEMBER$6, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(member);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "Member" element
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member insertNewMember(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member)get_store().insert_element_user(MEMBER$6, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "Member" element
                     */
                    public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member addNewMember()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member target = null;
                        target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member)get_store().add_element_user(MEMBER$6);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "Member" element
                     */
                    public void removeMember(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(MEMBER$6, i);
                      }
                    }
                    /**
                     * An XML Member(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class MemberImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public MemberImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName MBRCODE$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MbrCode");
                      private static final javax.xml.namespace.QName NOTICETIME$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "NoticeTime");
                      
                      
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
                       * Gets the "NoticeTime" element
                       */
                      public java.lang.String getNoticeTime()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTICETIME$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "NoticeTime" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetNoticeTime()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(NOTICETIME$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "NoticeTime" element
                       */
                      public void setNoticeTime(java.lang.String noticeTime)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOTICETIME$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NOTICETIME$2);
                          }
                          target.setStringValue(noticeTime);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "NoticeTime" element
                       */
                      public void xsetNoticeTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType noticeTime)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(NOTICETIME$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(NOTICETIME$2);
                          }
                          target.set(noticeTime);
                        }
                      }
                    }
                }
            }
            /**
             * An XML MFBlockage(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public static class MFBlockageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage
            {
                private static final long serialVersionUID = 1L;
                
                public MFBlockageImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName VALUEDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName ORDERSEQNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName MIC$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName CHECKAMOUNT$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "CheckAmount");
                private static final javax.xml.namespace.QName INSTCODE$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InstCode");
                private static final javax.xml.namespace.QName INVSACCNO$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName INVSSUBACCNO$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InvsSubAccNo");
                private static final javax.xml.namespace.QName AMOUNT$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Amount");
                
                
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
                 * Gets the "OrderSeqNo" element
                 */
                public java.math.BigDecimal getOrderSeqNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$2, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$2, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$2);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$2);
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
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$6);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$8);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "CheckAmount" element
                 */
                public java.lang.String getCheckAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHECKAMOUNT$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CheckAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.YesNo xgetCheckAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(CHECKAMOUNT$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CheckAmount" element
                 */
                public void setCheckAmount(java.lang.String checkAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHECKAMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHECKAMOUNT$10);
                      }
                      target.setStringValue(checkAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "CheckAmount" element
                 */
                public void xsetCheckAmount(tr.com.mkk.ksp.common.message.v0005.YesNo checkAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(CHECKAMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(CHECKAMOUNT$10);
                      }
                      target.set(checkAmount);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$12, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$12, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$12);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$12);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$14, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$14);
                      }
                      target.set(invsAccNo);
                    }
                }
                
                /**
                 * Gets the "InvsSubAccNo" element
                 */
                public java.lang.String getInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsSubAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InvsSubAccNo" element
                 */
                public void setInvsSubAccNo(java.lang.String invsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSSUBACCNO$16);
                      }
                      target.setStringValue(invsSubAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsSubAccNo" element
                 */
                public void xsetInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode invsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(INVSSUBACCNO$16);
                      }
                      target.set(invsSubAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$18, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$18, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$18);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$18);
                      }
                      target.set(amount);
                    }
                }
            }
            /**
             * An XML MFMakeTrade(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public static class MFMakeTradeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade
            {
                private static final long serialVersionUID = 1L;
                
                public MFMakeTradeImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName VALUEDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName MIC$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName MFTYPE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MFType");
                private static final javax.xml.namespace.QName MFMAKETRADEORDER$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MFMakeTradeOrder");
                
                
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
                 * Gets the "MFType" element
                 */
                public java.lang.String getMFType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MFTYPE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MFType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MFType xgetMFType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MFType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MFType)get_store().find_element_user(MFTYPE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MFType" element
                 */
                public void setMFType(java.lang.String mfType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MFTYPE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MFTYPE$8);
                      }
                      target.setStringValue(mfType);
                    }
                }
                
                /**
                 * Sets (as xml) the "MFType" element
                 */
                public void xsetMFType(tr.com.mkk.ksp.common.message.v0005.MFType mfType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MFType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MFType)get_store().find_element_user(MFTYPE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MFType)get_store().add_element_user(MFTYPE$8);
                      }
                      target.set(mfType);
                    }
                }
                
                /**
                 * Gets array of all "MFMakeTradeOrder" elements
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder[] getMFMakeTradeOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(MFMAKETRADEORDER$10, targetList);
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder[] result = new tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "MFMakeTradeOrder" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder getMFMakeTradeOrderArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder)get_store().find_element_user(MFMAKETRADEORDER$10, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "MFMakeTradeOrder" element
                 */
                public int sizeOfMFMakeTradeOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MFMAKETRADEORDER$10);
                    }
                }
                
                /**
                 * Sets array of all "MFMakeTradeOrder" element
                 */
                public void setMFMakeTradeOrderArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder[] mfMakeTradeOrderArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(mfMakeTradeOrderArray, MFMAKETRADEORDER$10);
                    }
                }
                
                /**
                 * Sets ith "MFMakeTradeOrder" element
                 */
                public void setMFMakeTradeOrderArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder mfMakeTradeOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder)get_store().find_element_user(MFMAKETRADEORDER$10, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(mfMakeTradeOrder);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MFMakeTradeOrder" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder insertNewMFMakeTradeOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder)get_store().insert_element_user(MFMAKETRADEORDER$10, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MFMakeTradeOrder" element
                 */
                public tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder addNewMFMakeTradeOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder target = null;
                      target = (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder)get_store().add_element_user(MFMAKETRADEORDER$10);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "MFMakeTradeOrder" element
                 */
                public void removeMFMakeTradeOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MFMAKETRADEORDER$10, i);
                    }
                }
                /**
                 * An XML MFMakeTradeOrder(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class MFMakeTradeOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public MFMakeTradeOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName SENDINSTCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName SENDINVSACCNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SendInvsAccNo");
                    private static final javax.xml.namespace.QName SENDINVSSUBACCNO$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SendInvsSubAccNo");
                    private static final javax.xml.namespace.QName RCVINSTCODE$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "RcvInstCode");
                    private static final javax.xml.namespace.QName RCVINVSACCNO$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "RcvInvsAccNo");
                    private static final javax.xml.namespace.QName RCVINVSSUBACCNO$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "RcvInvsSubAccNo");
                    private static final javax.xml.namespace.QName INTINSTCODE$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "IntInstCode");
                    private static final javax.xml.namespace.QName INTINVSACCNO$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "IntInvsAccNo");
                    private static final javax.xml.namespace.QName INTSUBACCNO$18 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "IntSubAccNo");
                    private static final javax.xml.namespace.QName AMOUNT$20 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Amount");
                    
                    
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
                     * Gets the "SendInvsAccNo" element
                     */
                    public java.lang.String getSendInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$4, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$4, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSACCNO$4);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(SENDINVSACCNO$4);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$6, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$6, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSSUBACCNO$6);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SENDINVSSUBACCNO$6);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$8, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$8, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$8);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$8);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$10, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$10, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSACCNO$10);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(RCVINVSACCNO$10);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$12, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$12, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSUBACCNO$12);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(RCVINVSSUBACCNO$12);
                        }
                        target.set(rcvInvsSubAccNo);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$14, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$14, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "IntInstCode" element
                     */
                    public boolean isSetIntInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(INTINSTCODE$14) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$14);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$14);
                        }
                        target.set(intInstCode);
                      }
                    }
                    
                    /**
                     * Unsets the "IntInstCode" element
                     */
                    public void unsetIntInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(INTINSTCODE$14, 0);
                      }
                    }
                    
                    /**
                     * Gets the "IntInvsAccNo" element
                     */
                    public java.lang.String getIntInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINVSACCNO$16, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IntInvsAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetIntInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INTINVSACCNO$16, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "IntInvsAccNo" element
                     */
                    public boolean isSetIntInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(INTINVSACCNO$16) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "IntInvsAccNo" element
                     */
                    public void setIntInvsAccNo(java.lang.String intInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINVSACCNO$16, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINVSACCNO$16);
                        }
                        target.setStringValue(intInvsAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IntInvsAccNo" element
                     */
                    public void xsetIntInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber intInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INTINVSACCNO$16, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INTINVSACCNO$16);
                        }
                        target.set(intInvsAccNo);
                      }
                    }
                    
                    /**
                     * Unsets the "IntInvsAccNo" element
                     */
                    public void unsetIntInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(INTINVSACCNO$16, 0);
                      }
                    }
                    
                    /**
                     * Gets the "IntSubAccNo" element
                     */
                    public java.lang.String getIntSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTSUBACCNO$18, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IntSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetIntSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INTSUBACCNO$18, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "IntSubAccNo" element
                     */
                    public boolean isSetIntSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(INTSUBACCNO$18) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "IntSubAccNo" element
                     */
                    public void setIntSubAccNo(java.lang.String intSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTSUBACCNO$18, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTSUBACCNO$18);
                        }
                        target.setStringValue(intSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IntSubAccNo" element
                     */
                    public void xsetIntSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode intSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INTSUBACCNO$18, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(INTSUBACCNO$18);
                        }
                        target.set(intSubAccNo);
                      }
                    }
                    
                    /**
                     * Unsets the "IntSubAccNo" element
                     */
                    public void unsetIntSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(INTSUBACCNO$18, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$20, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$20, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$20, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$20);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$20, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$20);
                        }
                        target.set(amount);
                      }
                    }
                }
            }
            /**
             * An XML MFAccountControl(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public static class MFAccountControlImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl
            {
                private static final long serialVersionUID = 1L;
                
                public MFAccountControlImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName INSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InstCode");
                private static final javax.xml.namespace.QName INVSACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InvsAccNo");
                
                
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
             * An XML TEFASMbr(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public static class TEFASMbrImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr
            {
                private static final long serialVersionUID = 1L;
                
                public TEFASMbrImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName VALUEDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName INSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "InstCode");
                
                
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
                 * Gets the "InstCode" element
                 */
                public java.lang.String getInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$4);
                      }
                      target.set(instCode);
                    }
                }
            }
            /**
             * An XML TEFASSec(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public static class TEFASSecImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec
            {
                private static final long serialVersionUID = 1L;
                
                public TEFASSecImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName VALUEDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName ISIN$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                
                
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
            }
            /**
             * An XML YF48(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public static class YF48Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48
            {
                private static final long serialVersionUID = 1L;
                
                public YF48Impl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName OPDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "OpDate");
                private static final javax.xml.namespace.QName ISIN$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName MFTYPE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "MFType");
                private static final javax.xml.namespace.QName ORDERSEQNO$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName SENDINSTCODE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SendInstCode");
                private static final javax.xml.namespace.QName SENDINVSACCNO$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "SendInvsAccNo");
                private static final javax.xml.namespace.QName RCVINSTCODE$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "RcvInstCode");
                private static final javax.xml.namespace.QName AMOUNT$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005", "Amount");
                
                
                /**
                 * Gets the "OpDate" element
                 */
                public java.lang.String getOpDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "OpDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetOpDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(OPDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "OpDate" element
                 */
                public void setOpDate(java.lang.String opDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPDATE$0);
                      }
                      target.setStringValue(opDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "OpDate" element
                 */
                public void xsetOpDate(tr.com.mkk.ksp.common.message.v0005.DateType opDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(OPDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(OPDATE$0);
                      }
                      target.set(opDate);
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
                 * Gets the "MFType" element
                 */
                public java.lang.String getMFType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MFTYPE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MFType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MFType xgetMFType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MFType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MFType)get_store().find_element_user(MFTYPE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MFType" element
                 */
                public void setMFType(java.lang.String mfType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MFTYPE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MFTYPE$6);
                      }
                      target.setStringValue(mfType);
                    }
                }
                
                /**
                 * Sets (as xml) the "MFType" element
                 */
                public void xsetMFType(tr.com.mkk.ksp.common.message.v0005.MFType mfType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MFType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MFType)get_store().find_element_user(MFTYPE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MFType)get_store().add_element_user(MFTYPE$6);
                      }
                      target.set(mfType);
                    }
                }
                
                /**
                 * Gets the "OrderSeqNo" element
                 */
                public java.math.BigDecimal getOrderSeqNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$8);
                      }
                      target.set(orderSeqNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$10);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$12, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$12, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSACCNO$12);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(SENDINVSACCNO$12);
                      }
                      target.set(sendInvsAccNo);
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
            }
        }
    }
}
