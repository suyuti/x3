/*
 * An XML document type.
 * Localname: SecurityPrice
 * Namespace: http://ksp.mkk.com.tr/securities/message/SEC/v0_005
 * Java type: tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.securities.message.sec.v0005.impl;
/**
 * A document containing one SecurityPrice(@http://ksp.mkk.com.tr/securities/message/SEC/v0_005) element.
 *
 * This is a complex type.
 */
public class SecurityPriceDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument
{
    private static final long serialVersionUID = 1L;
    
    public SecurityPriceDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SECURITYPRICE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "SecurityPrice");
    
    
    /**
     * Gets the "SecurityPrice" element
     */
    public tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice getSecurityPrice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice target = null;
            target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice)get_store().find_element_user(SECURITYPRICE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SecurityPrice" element
     */
    public void setSecurityPrice(tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice securityPrice)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice target = null;
            target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice)get_store().find_element_user(SECURITYPRICE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice)get_store().add_element_user(SECURITYPRICE$0);
            }
            target.set(securityPrice);
        }
    }
    
    /**
     * Appends and returns a new empty "SecurityPrice" element
     */
    public tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice addNewSecurityPrice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice target = null;
            target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice)get_store().add_element_user(SECURITYPRICE$0);
            return target;
        }
    }
    /**
     * An XML SecurityPrice(@http://ksp.mkk.com.tr/securities/message/SEC/v0_005).
     *
     * This is a complex type.
     */
    public static class SecurityPriceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice
    {
        private static final long serialVersionUID = 1L;
        
        public SecurityPriceImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName SECURITYPRICEBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "SecurityPriceBody");
        
        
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
         * Gets the "SecurityPriceBody" element
         */
        public tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody getSecurityPriceBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody target = null;
                target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody)get_store().find_element_user(SECURITYPRICEBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "SecurityPriceBody" element
         */
        public void setSecurityPriceBody(tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody securityPriceBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody target = null;
                target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody)get_store().find_element_user(SECURITYPRICEBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody)get_store().add_element_user(SECURITYPRICEBODY$2);
                }
                target.set(securityPriceBody);
            }
        }
        
        /**
         * Appends and returns a new empty "SecurityPriceBody" element
         */
        public tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody addNewSecurityPriceBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody target = null;
                target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody)get_store().add_element_user(SECURITYPRICEBODY$2);
                return target;
            }
        }
        /**
         * An XML SecurityPriceBody(@http://ksp.mkk.com.tr/securities/message/SEC/v0_005).
         *
         * This is a complex type.
         */
        public static class SecurityPriceBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody
        {
            private static final long serialVersionUID = 1L;
            
            public SecurityPriceBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName STOCKPRICEDATE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "StockPriceDate");
            private static final javax.xml.namespace.QName SECURITYPRICEORDER$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "SecurityPriceOrder");
            
            
            /**
             * Gets the "StockPriceDate" element
             */
            public java.lang.String getStockPriceDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOCKPRICEDATE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "StockPriceDate" element
             */
            public tr.com.mkk.ksp.common.message.v0005.DateType xgetStockPriceDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(STOCKPRICEDATE$0, 0);
                    return target;
                }
            }
            
            /**
             * Sets the "StockPriceDate" element
             */
            public void setStockPriceDate(java.lang.String stockPriceDate)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOCKPRICEDATE$0, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOCKPRICEDATE$0);
                    }
                    target.setStringValue(stockPriceDate);
                }
            }
            
            /**
             * Sets (as xml) the "StockPriceDate" element
             */
            public void xsetStockPriceDate(tr.com.mkk.ksp.common.message.v0005.DateType stockPriceDate)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                    target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(STOCKPRICEDATE$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(STOCKPRICEDATE$0);
                    }
                    target.set(stockPriceDate);
                }
            }
            
            /**
             * Gets array of all "SecurityPriceOrder" elements
             */
            public tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder[] getSecurityPriceOrderArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(SECURITYPRICEORDER$2, targetList);
                    tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder[] result = new tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "SecurityPriceOrder" element
             */
            public tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder getSecurityPriceOrderArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder target = null;
                    target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder)get_store().find_element_user(SECURITYPRICEORDER$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "SecurityPriceOrder" element
             */
            public int sizeOfSecurityPriceOrderArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(SECURITYPRICEORDER$2);
                }
            }
            
            /**
             * Sets array of all "SecurityPriceOrder" element
             */
            public void setSecurityPriceOrderArray(tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder[] securityPriceOrderArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(securityPriceOrderArray, SECURITYPRICEORDER$2);
                }
            }
            
            /**
             * Sets ith "SecurityPriceOrder" element
             */
            public void setSecurityPriceOrderArray(int i, tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder securityPriceOrder)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder target = null;
                    target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder)get_store().find_element_user(SECURITYPRICEORDER$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(securityPriceOrder);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "SecurityPriceOrder" element
             */
            public tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder insertNewSecurityPriceOrder(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder target = null;
                    target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder)get_store().insert_element_user(SECURITYPRICEORDER$2, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "SecurityPriceOrder" element
             */
            public tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder addNewSecurityPriceOrder()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder target = null;
                    target = (tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder)get_store().add_element_user(SECURITYPRICEORDER$2);
                    return target;
                }
            }
            
            /**
             * Removes the ith "SecurityPriceOrder" element
             */
            public void removeSecurityPriceOrder(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(SECURITYPRICEORDER$2, i);
                }
            }
            /**
             * An XML SecurityPriceOrder(@http://ksp.mkk.com.tr/securities/message/SEC/v0_005).
             *
             * This is a complex type.
             */
            public static class SecurityPriceOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder
            {
                private static final long serialVersionUID = 1L;
                
                public SecurityPriceOrderImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MIC$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "ISIN");
                private static final javax.xml.namespace.QName CURRENCYCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "CurrencyCode");
                private static final javax.xml.namespace.QName FIRSTSESSIONPRICE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "FirstSessionPrice");
                private static final javax.xml.namespace.QName SECONDSESSIONPRICE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "SecondSessionPrice");
                private static final javax.xml.namespace.QName WEIGHTEDPRICE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/SEC/v0_005", "WeightedPrice");
                
                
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
                 * Gets the "CurrencyCode" element
                 */
                public java.lang.String getCurrencyCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYCODE$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCYCODE$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCYCODE$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_element_user(CURRENCYCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().add_element_user(CURRENCYCODE$4);
                      }
                      target.set(currencyCode);
                    }
                }
                
                /**
                 * Gets the "FirstSessionPrice" element
                 */
                public java.math.BigDecimal getFirstSessionPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTSESSIONPRICE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "FirstSessionPrice" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetFirstSessionPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(FIRSTSESSIONPRICE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "FirstSessionPrice" element
                 */
                public boolean isSetFirstSessionPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(FIRSTSESSIONPRICE$6) != 0;
                    }
                }
                
                /**
                 * Sets the "FirstSessionPrice" element
                 */
                public void setFirstSessionPrice(java.math.BigDecimal firstSessionPrice)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTSESSIONPRICE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIRSTSESSIONPRICE$6);
                      }
                      target.setBigDecimalValue(firstSessionPrice);
                    }
                }
                
                /**
                 * Sets (as xml) the "FirstSessionPrice" element
                 */
                public void xsetFirstSessionPrice(tr.com.mkk.ksp.common.message.v0005.AmountType firstSessionPrice)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(FIRSTSESSIONPRICE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(FIRSTSESSIONPRICE$6);
                      }
                      target.set(firstSessionPrice);
                    }
                }
                
                /**
                 * Unsets the "FirstSessionPrice" element
                 */
                public void unsetFirstSessionPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(FIRSTSESSIONPRICE$6, 0);
                    }
                }
                
                /**
                 * Gets the "SecondSessionPrice" element
                 */
                public java.math.BigDecimal getSecondSessionPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECONDSESSIONPRICE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecondSessionPrice" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetSecondSessionPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(SECONDSESSIONPRICE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecondSessionPrice" element
                 */
                public void setSecondSessionPrice(java.math.BigDecimal secondSessionPrice)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECONDSESSIONPRICE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECONDSESSIONPRICE$8);
                      }
                      target.setBigDecimalValue(secondSessionPrice);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecondSessionPrice" element
                 */
                public void xsetSecondSessionPrice(tr.com.mkk.ksp.common.message.v0005.AmountType secondSessionPrice)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(SECONDSESSIONPRICE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(SECONDSESSIONPRICE$8);
                      }
                      target.set(secondSessionPrice);
                    }
                }
                
                /**
                 * Gets the "WeightedPrice" element
                 */
                public java.math.BigDecimal getWeightedPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WEIGHTEDPRICE$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "WeightedPrice" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetWeightedPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(WEIGHTEDPRICE$10, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "WeightedPrice" element
                 */
                public boolean isSetWeightedPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(WEIGHTEDPRICE$10) != 0;
                    }
                }
                
                /**
                 * Sets the "WeightedPrice" element
                 */
                public void setWeightedPrice(java.math.BigDecimal weightedPrice)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WEIGHTEDPRICE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WEIGHTEDPRICE$10);
                      }
                      target.setBigDecimalValue(weightedPrice);
                    }
                }
                
                /**
                 * Sets (as xml) the "WeightedPrice" element
                 */
                public void xsetWeightedPrice(tr.com.mkk.ksp.common.message.v0005.AmountType weightedPrice)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(WEIGHTEDPRICE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(WEIGHTEDPRICE$10);
                      }
                      target.set(weightedPrice);
                    }
                }
                
                /**
                 * Unsets the "WeightedPrice" element
                 */
                public void unsetWeightedPrice()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(WEIGHTEDPRICE$10, 0);
                    }
                }
            }
        }
    }
}
