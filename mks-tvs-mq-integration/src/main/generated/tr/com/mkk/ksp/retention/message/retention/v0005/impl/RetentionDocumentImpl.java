/*
 * An XML document type.
 * Localname: Retention
 * Namespace: http://ksp.mkk.com.tr/retention/message/retention/v0_005
 * Java type: tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.retention.message.retention.v0005.impl;
/**
 * A document containing one Retention(@http://ksp.mkk.com.tr/retention/message/retention/v0_005) element.
 *
 * This is a complex type.
 */
public class RetentionDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetentionDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETENTION$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "Retention");
    
    
    /**
     * Gets the "Retention" element
     */
    public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention getRetention()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention target = null;
            target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention)get_store().find_element_user(RETENTION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Retention" element
     */
    public void setRetention(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention retention)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention target = null;
            target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention)get_store().find_element_user(RETENTION$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention)get_store().add_element_user(RETENTION$0);
            }
            target.set(retention);
        }
    }
    
    /**
     * Appends and returns a new empty "Retention" element
     */
    public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention addNewRetention()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention target = null;
            target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention)get_store().add_element_user(RETENTION$0);
            return target;
        }
    }
    /**
     * An XML Retention(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
     *
     * This is a complex type.
     */
    public static class RetentionImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention
    {
        private static final long serialVersionUID = 1L;
        
        public RetentionImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName RETENTIONBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "RetentionBody");
        
        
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
         * Gets the "RetentionBody" element
         */
        public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody getRetentionBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody target = null;
                target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody)get_store().find_element_user(RETENTIONBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "RetentionBody" element
         */
        public void setRetentionBody(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody retentionBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody target = null;
                target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody)get_store().find_element_user(RETENTIONBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody)get_store().add_element_user(RETENTIONBODY$2);
                }
                target.set(retentionBody);
            }
        }
        
        /**
         * Appends and returns a new empty "RetentionBody" element
         */
        public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody addNewRetentionBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody target = null;
                target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody)get_store().add_element_user(RETENTIONBODY$2);
                return target;
            }
        }
        /**
         * An XML RetentionBody(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
         *
         * This is a complex type.
         */
        public static class RetentionBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody
        {
            private static final long serialVersionUID = 1L;
            
            public RetentionBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName NEWRETENTION$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "NewRetention");
            private static final javax.xml.namespace.QName NEWRETENTIONRELEASE$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "NewRetentionRelease");
            private static final javax.xml.namespace.QName PROSESSRETENTION$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "ProsessRetention");
            
            
            /**
             * Gets array of all "NewRetention" elements
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention[] getNewRetentionArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(NEWRETENTION$0, targetList);
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention[] result = new tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "NewRetention" element
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention getNewRetentionArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention)get_store().find_element_user(NEWRETENTION$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "NewRetention" element
             */
            public int sizeOfNewRetentionArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NEWRETENTION$0);
                }
            }
            
            /**
             * Sets array of all "NewRetention" element
             */
            public void setNewRetentionArray(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention[] newRetentionArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(newRetentionArray, NEWRETENTION$0);
                }
            }
            
            /**
             * Sets ith "NewRetention" element
             */
            public void setNewRetentionArray(int i, tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention newRetention)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention)get_store().find_element_user(NEWRETENTION$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(newRetention);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "NewRetention" element
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention insertNewNewRetention(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention)get_store().insert_element_user(NEWRETENTION$0, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "NewRetention" element
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention addNewNewRetention()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention)get_store().add_element_user(NEWRETENTION$0);
                    return target;
                }
            }
            
            /**
             * Removes the ith "NewRetention" element
             */
            public void removeNewRetention(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NEWRETENTION$0, i);
                }
            }
            
            /**
             * Gets array of all "NewRetentionRelease" elements
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease[] getNewRetentionReleaseArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(NEWRETENTIONRELEASE$2, targetList);
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease[] result = new tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "NewRetentionRelease" element
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease getNewRetentionReleaseArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease)get_store().find_element_user(NEWRETENTIONRELEASE$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "NewRetentionRelease" element
             */
            public int sizeOfNewRetentionReleaseArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NEWRETENTIONRELEASE$2);
                }
            }
            
            /**
             * Sets array of all "NewRetentionRelease" element
             */
            public void setNewRetentionReleaseArray(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease[] newRetentionReleaseArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(newRetentionReleaseArray, NEWRETENTIONRELEASE$2);
                }
            }
            
            /**
             * Sets ith "NewRetentionRelease" element
             */
            public void setNewRetentionReleaseArray(int i, tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease newRetentionRelease)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease)get_store().find_element_user(NEWRETENTIONRELEASE$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(newRetentionRelease);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "NewRetentionRelease" element
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease insertNewNewRetentionRelease(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease)get_store().insert_element_user(NEWRETENTIONRELEASE$2, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "NewRetentionRelease" element
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease addNewNewRetentionRelease()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease)get_store().add_element_user(NEWRETENTIONRELEASE$2);
                    return target;
                }
            }
            
            /**
             * Removes the ith "NewRetentionRelease" element
             */
            public void removeNewRetentionRelease(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NEWRETENTIONRELEASE$2, i);
                }
            }
            
            /**
             * Gets the "ProsessRetention" element
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention getProsessRetention()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention)get_store().find_element_user(PROSESSRETENTION$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ProsessRetention" element
             */
            public boolean isSetProsessRetention()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PROSESSRETENTION$4) != 0;
                }
            }
            
            /**
             * Sets the "ProsessRetention" element
             */
            public void setProsessRetention(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention prosessRetention)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention)get_store().find_element_user(PROSESSRETENTION$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention)get_store().add_element_user(PROSESSRETENTION$4);
                    }
                    target.set(prosessRetention);
                }
            }
            
            /**
             * Appends and returns a new empty "ProsessRetention" element
             */
            public tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention addNewProsessRetention()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention target = null;
                    target = (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention)get_store().add_element_user(PROSESSRETENTION$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "ProsessRetention" element
             */
            public void unsetProsessRetention()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PROSESSRETENTION$4, 0);
                }
            }
            /**
             * An XML NewRetention(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
             *
             * This is a complex type.
             */
            public static class NewRetentionImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention
            {
                private static final long serialVersionUID = 1L;
                
                public NewRetentionImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName INSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "InstCode");
                private static final javax.xml.namespace.QName INVSACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName INVSSUBACCNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "InvsSubAccNo");
                private static final javax.xml.namespace.QName MIC$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "Amount");
                private static final javax.xml.namespace.QName EXPLANATION$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "Explanation");
                
                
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
                
                /**
                 * Gets the "InvsSubAccNo" element
                 */
                public java.lang.String getInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSSUBACCNO$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(INVSSUBACCNO$6);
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
                
                /**
                 * Gets the "Explanation" element
                 */
                public java.lang.String getExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Explanation" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(EXPLANATION$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Explanation" element
                 */
                public void setExplanation(java.lang.String explanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPLANATION$16);
                      }
                      target.setStringValue(explanation);
                    }
                }
                
                /**
                 * Sets (as xml) the "Explanation" element
                 */
                public void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType explanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(EXPLANATION$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().add_element_user(EXPLANATION$16);
                      }
                      target.set(explanation);
                    }
                }
            }
            /**
             * An XML NewRetentionRelease(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
             *
             * This is a complex type.
             */
            public static class NewRetentionReleaseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease
            {
                private static final long serialVersionUID = 1L;
                
                public NewRetentionReleaseImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName RETENTIONREFNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "RetentionRefNo");
                private static final javax.xml.namespace.QName RETENTIONREASONCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "RetentionReasonCode");
                private static final javax.xml.namespace.QName AMOUNT$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "Amount");
                private static final javax.xml.namespace.QName EXPLANATION$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "Explanation");
                
                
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
                 * Gets the "RetentionRefNo" element
                 */
                public java.lang.String getRetentionRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETENTIONREFNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RetentionRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetRetentionRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(RETENTIONREFNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RetentionRefNo" element
                 */
                public void setRetentionRefNo(java.lang.String retentionRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETENTIONREFNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETENTIONREFNO$2);
                      }
                      target.setStringValue(retentionRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RetentionRefNo" element
                 */
                public void xsetRetentionRefNo(tr.com.mkk.ksp.common.message.v0005.MessageReference retentionRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(RETENTIONREFNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(RETENTIONREFNO$2);
                      }
                      target.set(retentionRefNo);
                    }
                }
                
                /**
                 * Gets the "RetentionReasonCode" element
                 */
                public java.lang.String getRetentionReasonCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETENTIONREASONCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RetentionReasonCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ResaonOfRetentionType xgetRetentionReasonCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ResaonOfRetentionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ResaonOfRetentionType)get_store().find_element_user(RETENTIONREASONCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RetentionReasonCode" element
                 */
                public void setRetentionReasonCode(java.lang.String retentionReasonCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETENTIONREASONCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETENTIONREASONCODE$4);
                      }
                      target.setStringValue(retentionReasonCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "RetentionReasonCode" element
                 */
                public void xsetRetentionReasonCode(tr.com.mkk.ksp.common.message.v0005.ResaonOfRetentionType retentionReasonCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ResaonOfRetentionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ResaonOfRetentionType)get_store().find_element_user(RETENTIONREASONCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ResaonOfRetentionType)get_store().add_element_user(RETENTIONREASONCODE$4);
                      }
                      target.set(retentionReasonCode);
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
                
                /**
                 * Gets the "Explanation" element
                 */
                public java.lang.String getExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Explanation" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(EXPLANATION$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Explanation" element
                 */
                public void setExplanation(java.lang.String explanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPLANATION$8);
                      }
                      target.setStringValue(explanation);
                    }
                }
                
                /**
                 * Sets (as xml) the "Explanation" element
                 */
                public void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType explanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(EXPLANATION$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().add_element_user(EXPLANATION$8);
                      }
                      target.set(explanation);
                    }
                }
            }
            /**
             * An XML ProsessRetention(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
             *
             * This is a complex type.
             */
            public static class ProsessRetentionImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention
            {
                private static final long serialVersionUID = 1L;
                
                public ProsessRetentionImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName RETENTIONREFNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/retention/message/retention/v0_005", "RetentionRefNo");
                
                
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
                 * Gets the "RetentionRefNo" element
                 */
                public java.lang.String getRetentionRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETENTIONREFNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RetentionRefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetRetentionRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(RETENTIONREFNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RetentionRefNo" element
                 */
                public void setRetentionRefNo(java.lang.String retentionRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETENTIONREFNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETENTIONREFNO$2);
                      }
                      target.setStringValue(retentionRefNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RetentionRefNo" element
                 */
                public void xsetRetentionRefNo(tr.com.mkk.ksp.common.message.v0005.MessageReference retentionRefNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(RETENTIONREFNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(RETENTIONREFNO$2);
                      }
                      target.set(retentionRefNo);
                    }
                }
            }
        }
    }
}
